// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.StyleSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.OvershootInterpolator;
import j$.util.Comparator$-CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Stack;
import java.util.regex.Pattern;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class yi3 extends hh0 implements cgb, rle {
    public boolean A0;
    public boolean A1;
    public boolean A2;
    public boolean A3;
    public int A4;
    public boolean B0;
    public ic9 B1;
    public int B2;
    public float B3;
    public int B4;
    public boolean C0;
    public boolean C1;
    public int C2;
    public boolean C3;
    public float C4;
    public boolean D0;
    public boolean D1;
    public StaticLayout D2;
    public boolean D3;
    public boolean D4;
    public boolean E0;
    public float E1;
    public boolean E2;
    public boolean E3;
    public ValueAnimator E4;
    public float F0;
    public float F1;
    public float F2;
    public boolean F3;
    public long F4;
    public um0 G0;
    public float G1;
    public boolean G2;
    public int G3;
    public int G4;
    public boolean H;
    public boolean H0;
    public boolean H1;
    public boolean H2;
    public int H3;
    public final an3 H4;
    public boolean I;
    public final int I0;
    public final m61 I1;
    public Paint I2;
    public int I3;
    public StaticLayout I4;
    public poa J;
    public ti3 J0;
    public final Paint J1;
    public Paint J2;
    public float J3;
    public int J4;
    public byte K;
    public long K0;
    public final RectF K1;
    public boolean K2;
    public boolean K3;
    public int K4;
    public byte L;
    public String L0;
    public mie L1;
    public int L2;
    public boolean L3;
    public int L4;
    public byte M;
    public int M0;
    public boolean M1;
    public int M2;
    public int M3;
    public final vi3 M4;
    public byte N;
    public long N0;
    public fn3 N1;
    public int N2;
    public LayerDrawable N3;
    public final ule N4;
    public final byte O;
    public String O0;
    public boolean O1;
    public int O2;
    public int O3;
    public int O4;
    public final byte P;
    public int P0;
    public int P1;
    public int P2;
    public boolean P3;
    public byte P4;
    public TLRPC.TL_forumTopic Q;
    public boolean Q0;
    public int Q1;
    public int Q2;
    public int Q3;
    public int Q4;
    public boolean R;
    public boolean R0;
    public String R1;
    public StaticLayout R2;
    public int R3;
    public xi3 R4;
    public boolean S;
    public boolean S0;
    public int S1;
    public int S2;
    public int S3;
    public GradientDrawable S4;
    public boolean T;
    public boolean T0;
    public ic9 T1;
    public boolean T2;
    public int T3;
    public int T4;
    public boolean U;
    public int U0;
    public int U1;
    public boolean U2;
    public int U3;
    public int U4;
    public Paint V;
    public int V0;
    public boolean V1;
    public boolean V2;
    public boolean V3;
    public Paint V4;
    public Paint W;
    public boolean W0;
    public Paint W1;
    public boolean W2;
    public final fo0 W3;
    public gv8 W4;
    public int X0;
    public final boolean[] X1;
    public int X2;
    public ValueAnimator X3;
    public Drawable X4;
    public int Y0;
    public final ImageReceiver[] Y1;
    public int Y2;
    public ValueAnimator Y3;
    public int Y4;
    public int Z0;
    public final sy9[] Z1;
    public int Z2;
    public float Z3;
    public Drawable Z4;
    public float a0;
    public boolean a1;
    public final boolean[] a2;
    public int a3;
    public float a4;
    public Drawable a5;
    public boolean b0;
    public int b1;
    public final boolean[] b2;
    public int b3;
    public StaticLayout b4;
    public ColorFilter[] b5;
    public boolean c0;
    public boolean c1;
    public final ImageReceiver c2;
    public int c3;
    public StaticLayout c4;
    public int[] c5;
    public TextPaint d0;
    public boolean d1;
    public fi8 d2;
    public int d3;
    public StaticLayout d4;
    public Runnable d5;
    public boolean e;
    public Paint e0;
    public boolean e1;
    public final sd0 e2;
    public int e3;
    public StaticLayout e4;
    public final boolean f;
    public qc1 f0;
    public float f1;
    public boolean f2;
    public int f3;
    public boolean f4;
    public ui3 g0;
    public boolean g1;
    public float g2;
    public int g3;
    public boolean g4;
    public float h;
    public boolean h0;
    public boolean h1;
    public final si3 h2;
    public int h3;
    public boolean h4;
    public boolean i0;
    public dc7 i1;
    public n89 i2;
    public StaticLayout i3;
    public int i4;
    public boolean j0;
    public ArrayList j1;
    public k2d j2;
    public StaticLayout j3;
    public int j4;
    public Drawable[] k0;
    public boolean k1;
    public bxb k2;
    public int k3;
    public int k4;
    public float l0;
    public CharSequence l1;
    public TLRPC.EncryptedChat l2;
    public StaticLayout l3;
    public int l4;
    public boolean m0;
    public int m1;
    public CharSequence m2;
    public final Stack m3;
    public StaticLayout m4;
    public boolean n;
    public boolean n0;
    public int n1;
    public int n2;
    public final ArrayList n3;
    public boolean n4;
    public int o0;
    public int o1;
    public boolean o2;
    public final Stack o3;
    public boolean o4;
    public float p0;
    public boolean p1;
    public d1c p2;
    public final ArrayList p3;
    public boolean p4;
    public yqe q0;
    public boolean q1;
    public final sn q2;
    public jn q3;
    public final ub q4;
    public ic9 r;
    public Paint r0;
    public float r1;
    public boolean r2;
    public jn r3;
    public final an r4;
    public int s;
    public Paint s0;
    public float s1;
    public final sn s2;
    public jn s3;
    public final an s4;
    public boolean t0;
    public float t1;
    public long t2;
    public jn t3;
    public byte t4;
    public boolean u0;
    public float u1;
    public ab u2;
    public int u3;
    public boolean u4;
    public boolean v0;
    public int v1;
    public final boolean v2;
    public int v3;
    public final RectF v4;
    public boolean w;
    public zia w0;
    public float w1;
    public boolean w2;
    public StaticLayout w3;
    public in3 w4;
    public boolean x;
    public final r92 x0;
    public int x1;
    public boolean x2;
    public boolean x3;
    private Path x4;
    public boolean y;
    private Path y0;
    public int y1;
    public boolean y2;
    public int y3;
    public RectF y4;
    public kza z0;
    public float z1;
    public boolean z2;
    public int z3;
    public int z4;

    /* JADX WARN: Multi-variable type inference failed */
    public yi3(an3 an3Var, Context context, boolean z, int i, ule uleVar) {
        super(context);
        this.f = true;
        this.x = true;
        int i2 = 0;
        this.y = false;
        byte b = 11;
        this.K = (byte) 11;
        this.L = (byte) 72;
        this.M = (byte) 70;
        this.N = (byte) 76;
        this.O = (byte) 3;
        this.P = (byte) 11;
        this.a0 = 42.0f;
        r92 r92Var = new r92((ViewGroup) this, (byte) 1);
        this.x0 = r92Var;
        this.C0 = true;
        this.F0 = 0.0f;
        this.g1 = false;
        this.h1 = false;
        this.I1 = new m61(this);
        this.J1 = new Paint(1);
        this.K1 = new RectF();
        this.O1 = false;
        this.X1 = new boolean[3];
        this.Y1 = new ImageReceiver[3];
        this.Z1 = new sy9[3];
        this.a2 = new boolean[3];
        this.b2 = new boolean[3];
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c2 = imageReceiver;
        this.e2 = new sd0((ule) null);
        this.h2 = new si3(0 == true ? 1 : 0);
        i63 i63Var = i63.h;
        this.q2 = new sn(this, 0L, 350L, i63Var);
        this.s2 = new sn(this, 0L, 350L, i63Var);
        this.m3 = new Stack();
        this.n3 = new ArrayList();
        this.o3 = new Stack();
        this.p3 = new ArrayList();
        this.P3 = true;
        this.W3 = new fo0(320L, this, i63Var);
        this.Z3 = 1.0f;
        this.a4 = 1.0f;
        this.v4 = new RectF();
        this.B4 = -1;
        this.L4 = -1;
        this.M4 = new vi3(this);
        r92Var.I = true;
        this.N4 = uleVar;
        this.H4 = an3Var;
        yle.Q(context);
        this.y = false;
        this.H = false;
        imageReceiver.o0(nm.M(26.0f));
        while (true) {
            ImageReceiver[] imageReceiverArr = this.Y1;
            if (i2 >= imageReceiverArr.length) {
                this.v2 = z;
                this.I0 = i;
                ub ubVar = new ub(b, context, this);
                this.q4 = ubVar;
                addView(ubVar);
                this.r4 = new an(nm.M(22.0f), ubVar);
                this.s4 = new an(nm.M(17.0f), this);
                this.c2.C1 = true;
                return;
            }
            imageReceiverArr[i2] = new ImageReceiver(this);
            ImageReceiver imageReceiver2 = this.Y1[i2];
            imageReceiver2.y = true;
            imageReceiver2.o0(nm.M(2.0f));
            this.Y1[i2].C1 = true;
            i2++;
        }
    }

    public static SpannableStringBuilder N(int i, CharSequence charSequence, CharSequence charSequence2) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (i == 1) {
            spannableStringBuilder.append(charSequence2).append((CharSequence) ": \u2068").append(charSequence).append((CharSequence) "\u2069");
            return spannableStringBuilder;
        }
        if (i == 2) {
            spannableStringBuilder.append((CharSequence) "\u2068").append(charSequence).append((CharSequence) "\u2069");
            return spannableStringBuilder;
        }
        if (i == 3) {
            spannableStringBuilder.append(charSequence2).append((CharSequence) ": ").append(charSequence);
            return spannableStringBuilder;
        }
        if (i != 4) {
            return spannableStringBuilder;
        }
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    private dc7 getCaptionMessage() {
        if (this.j1 == null) {
            dc7 dc7Var = this.i1;
            if (dc7Var == null || (dc7Var.z == null && !dc7.K2(dc7Var.k))) {
                return null;
            }
            return this.i1;
        }
        int i = 0;
        dc7 dc7Var2 = null;
        for (int i2 = 0; i2 < this.j1.size(); i2++) {
            dc7 dc7Var3 = (dc7) this.j1.get(i2);
            if (dc7Var3 != null && (dc7Var3.z != null || dc7.K2(dc7Var3.k))) {
                if (!TextUtils.isEmpty(dc7Var3.z) || dc7.K2(dc7Var3.k)) {
                    i++;
                }
                dc7Var2 = dc7Var3;
            }
        }
        if (i > 1) {
            return null;
        }
        return dc7Var2;
    }

    private int getCollapsedHeight() {
        boolean z = this.v2;
        int M = nm.M((z || apa.l1) ? this.N : this.M) + 1;
        if (this.T) {
            M += nm.M(20.0f);
        }
        if (!R() || ((z || apa.l1) && !X())) {
            return M;
        }
        return nm.M(X() ? this.P : this.O) + M;
    }

    private Paint getPaintReorderGradient() {
        int u0 = yle.u0(yle.X5, this.N4);
        if (this.U4 != u0 || this.V4 == null) {
            this.U4 = u0;
            if (this.V4 == null) {
                this.V4 = new Paint(1);
            }
            this.V4.setShader(new LinearGradient(0.0f, 0.0f, nm.M(24.0f), 0.0f, new int[]{0, u0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        }
        return this.V4;
    }

    private TextPaint getTimeTextPaint() {
        return this.K3 ? S() ? yle.G0 : yle.H0 : yle.F0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTopicId() {
        TLRPC.TL_forumTopic tL_forumTopic = this.Q;
        if (tL_forumTopic == null) {
            return 0;
        }
        return tL_forumTopic.id;
    }

    public static SpannableString n0() {
        SpannableString spannableString = new SpannableString("* ");
        to2 to2Var = new to2(R.drawable.msg_filled_data_voice, 0);
        to2Var.c(nm.M(20.0f));
        to2Var.I = nm.M(13.0f);
        to2Var.r = -nm.M(3.5f);
        spannableString.setSpan(to2Var, 0, 1, 33);
        return spannableString;
    }

    public final void B() {
        ab abVar;
        boolean z = this.o0 > 0 && !this.z2 && !Y() && ((abVar = this.u2) == null || !abVar.a.q) && !this.x0.w;
        this.A2 = z;
        this.p0 = z ? 1.0f : 0.0f;
    }

    public final int C() {
        if (!X() || this.m0 || this.e) {
            return getCollapsedHeight();
        }
        int M = nm.M((this.v2 || apa.l1) ? 86.0f : 91.0f);
        if (this.w2) {
            M++;
        }
        return R() ? nm.M(this.P) + M : M;
    }

    public final void D(int i, int i2) {
        this.C4 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.E4 = ofFloat;
        ofFloat.setDuration(220L);
        this.E4.setInterpolator(i63.f);
        this.A4 = i;
        this.z4 = i2;
        this.E4.addUpdateListener(new pi3(this, (byte) 2));
        this.E4.addListener(new ri3(this, (byte) 2));
        this.D4 = true;
        this.E4.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0225, code lost:
    
        if (r3 > 0) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0721  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x072c  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x063c  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x06c1  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x06ce  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x06f0  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0713  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x06ff  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0321  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean E(Canvas canvas) {
        boolean z;
        float f;
        float M;
        int i;
        float M2;
        float M3;
        float M4;
        float f2;
        float M5;
        float M6;
        float M7;
        float f3;
        float M8;
        float M9;
        float f4;
        float M10;
        float M11;
        float f5;
        float f6;
        float f7;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        float M12;
        ImageReceiver imageReceiver;
        Drawable drawable;
        Drawable drawable2;
        BitmapShader bitmapShader;
        ab abVar;
        BitmapShader bitmapShader2;
        gv8 gv8Var;
        bxb bxbVar = this.k2;
        boolean z6 = false;
        if (bxbVar == null || (bxbVar.flags2 & 2048) == 0) {
            z = false;
        } else {
            float w = this.c2.w();
            float v = this.c2.v();
            ab abVar2 = this.u2;
            float progress = (abVar2 == null || !abVar2.a.q) ? 1.0f : 1.0f - abVar2.getProgress();
            if (this.a5 == null) {
                this.a5 = getContext().getResources().getDrawable(R.drawable.star_small_outline).mutate();
            }
            int v0 = yle.v0(null, yle.X5, false);
            if (this.Y4 != v0) {
                Drawable drawable3 = this.a5;
                this.Y4 = v0;
                drawable3.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            if (this.Z4 == null) {
                this.Z4 = getContext().getResources().getDrawable(R.drawable.star_small_inner).mutate();
            }
            int M13 = nm.M(19.33f);
            Rect rect = nm.Q;
            int i2 = (int) v;
            int i3 = (int) w;
            int i4 = i3 - M13;
            rect.set((nm.M(1.66f) + i2) - M13, i4, nm.M(1.66f) + i2, i3);
            rect.inset(-nm.M(1.0f), -nm.M(1.0f));
            this.a5.setBounds(rect);
            int i5 = (int) (progress * 255.0f);
            this.a5.setAlpha(i5);
            this.a5.draw(canvas);
            rect.set((nm.M(1.66f) + i2) - M13, i4, nm.M(1.66f) + i2, i3);
            this.Z4.setBounds(rect);
            this.Z4.setAlpha(i5);
            this.Z4.draw(canvas);
            z = true;
        }
        float e = this.q2.e(this.r2 && !z);
        float f8 = 10.0f;
        if (e > 0.0f) {
            float r = this.c2.r() + nm.M(18.0f);
            float q = this.c2.q() + nm.M(18.0f);
            canvas.save();
            yle.q0.setColor(yle.u0(yle.X5, this.N4));
            canvas.drawCircle(q, r, nm.M(11.33f) * e, yle.q0);
            gv8 gv8Var2 = this.W4;
            if (gv8Var2 == null) {
                gv8 gv8Var3 = new gv8(yle.uk, yle.vk, -1, -1, this.N4);
                this.W4 = gv8Var3;
                gv8Var = gv8Var3;
            } else {
                gv8Var = gv8Var2;
            }
            gv8Var.d((int) (q - nm.M(10.0f)), 0.0f, (int) (r - nm.M(10.0f)), (int) (nm.M(10.0f) + q), 0.0f, (int) (nm.M(10.0f) + r));
            canvas.drawCircle(q, r, nm.M(10.0f) * e, this.W4.f);
            if (this.X4 == null) {
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock2).mutate();
                this.X4 = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            this.X4.setBounds((int) (q - (((r4.getIntrinsicWidth() / 2.0f) * 0.875f) * e)), (int) (r - (((this.X4.getIntrinsicHeight() / 2.0f) * 0.875f) * e)), (int) (((this.X4.getIntrinsicWidth() / 2.0f) * 0.875f * e) + q), (int) (((this.X4.getIntrinsicHeight() / 2.0f) * 0.875f * e) + r));
            this.X4.setAlpha((int) (e * 255.0f));
            this.X4.draw(canvas);
            canvas.restore();
            return false;
        }
        if (!this.Q0 || this.M0 != 0 || z) {
            return false;
        }
        boolean z7 = (this.o0 <= 0 || Y() || this.z2 || this.x0.w) ? false : true;
        this.A2 = z7;
        if (this.l0 != 1.0f && (z7 || this.p0 > 0.0f)) {
            yqe yqeVar = this.q0;
            if (yqeVar != null) {
                int i6 = yqeVar.f;
                int i7 = this.o0;
                if (i6 != i7) {
                }
                if (this.r0 == null) {
                    this.r0 = new Paint(1);
                    Paint paint = new Paint(1);
                    this.s0 = paint;
                    paint.setColor(838860800);
                }
                int w2 = (int) (this.c2.w() - nm.M(9.0f));
                boolean z8 = fj6.a0;
                r92 r92Var = this.x0;
                int M14 = (int) (!z8 ? r92Var.F.left + nm.M(9.0f) : r92Var.F.right - nm.M(9.0f));
                this.q0.setBounds(0, 0, nm.M(22.0f), nm.M(22.0f));
                this.q0.b(this.o0);
                imageReceiver = this.c2;
                drawable = imageReceiver.e0;
                if (drawable != null || (bitmapShader2 = imageReceiver.f0) == null) {
                    drawable2 = imageReceiver.q0;
                    if (drawable2 != null || (bitmapShader = imageReceiver.g0) == null) {
                        this.r0.setShader(null);
                        if (this.c2.m() == null && !this.c2.m().isRecycled()) {
                            this.r0.setColor(nm.K0(this.c2.m()));
                        } else if (this.c2.s() instanceof ncf) {
                            Paint paint2 = this.r0;
                            sd0 sd0Var = this.e2;
                            boolean z9 = sd0Var.g;
                            int i8 = sd0Var.e;
                            if (z9) {
                                wle i9 = yle.I.i(false);
                                i8 = yle.y(yle.I, i9 != null ? i9.c : 0, i8);
                            }
                            paint2.setColor(i8);
                        } else {
                            this.r0.setColor(((ncf) this.c2.s()).a.a());
                        }
                        canvas.save();
                        float f9 = (1.0f - this.l0) * this.p0;
                        abVar = this.u2;
                        if (abVar != null) {
                            f9 *= 1.0f - abVar.getProgress();
                        }
                        float f10 = M14;
                        float f11 = w2;
                        canvas.scale(f9, f9, f10, f11);
                        canvas.drawCircle(f10, f11, nm.O(11.0f), this.r0);
                        canvas.drawCircle(f10, f11, nm.O(11.0f), this.s0);
                        canvas.save();
                        canvas.translate(f10 - nm.O(11.0f), f11 - nm.O(11.0f));
                        this.q0.draw(canvas);
                        canvas.restore();
                        canvas.restore();
                    } else {
                        imageReceiver.j(null, drawable2, ex7.d4, bitmapShader, 0, 0, 0);
                    }
                } else {
                    imageReceiver.j(null, drawable, ex7.d4, bitmapShader2, 0, 0, 0);
                }
                ImageReceiver imageReceiver2 = this.c2;
                BitmapShader bitmapShader3 = imageReceiver2.f0;
                if (bitmapShader3 != null) {
                    this.r0.setShader(bitmapShader3);
                } else {
                    BitmapShader bitmapShader4 = imageReceiver2.g0;
                    if (bitmapShader4 != null) {
                        this.r0.setShader(bitmapShader4);
                    }
                }
                canvas.save();
                float f92 = (1.0f - this.l0) * this.p0;
                abVar = this.u2;
                if (abVar != null) {
                }
                float f102 = M14;
                float f112 = w2;
                canvas.scale(f92, f92, f102, f112);
                canvas.drawCircle(f102, f112, nm.O(11.0f), this.r0);
                canvas.drawCircle(f102, f112, nm.O(11.0f), this.s0);
                canvas.save();
                canvas.translate(f102 - nm.O(11.0f), f112 - nm.O(11.0f));
                this.q0.draw(canvas);
                canvas.restore();
                canvas.restore();
            }
            int i10 = this.o0;
            yqe yqeVar2 = new yqe(a.b, null);
            yqeVar2.m = true;
            yqeVar2.b(i10);
            this.q0 = yqeVar2;
            if (this.r0 == null) {
            }
            int w22 = (int) (this.c2.w() - nm.M(9.0f));
            boolean z82 = fj6.a0;
            r92 r92Var2 = this.x0;
            int M142 = (int) (!z82 ? r92Var2.F.left + nm.M(9.0f) : r92Var2.F.right - nm.M(9.0f));
            this.q0.setBounds(0, 0, nm.M(22.0f), nm.M(22.0f));
            this.q0.b(this.o0);
            imageReceiver = this.c2;
            drawable = imageReceiver.e0;
            if (drawable != null) {
            }
            drawable2 = imageReceiver.q0;
            if (drawable2 != null) {
            }
            this.r0.setShader(null);
            if (this.c2.m() == null) {
            }
            if (this.c2.s() instanceof ncf) {
            }
            canvas.save();
            float f922 = (1.0f - this.l0) * this.p0;
            abVar = this.u2;
            if (abVar != null) {
            }
            float f1022 = M142;
            float f1122 = w22;
            canvas.scale(f922, f922, f1022, f1122);
            canvas.drawCircle(f1022, f1122, nm.O(11.0f), this.r0);
            canvas.drawCircle(f1022, f1122, nm.O(11.0f), this.s0);
            canvas.save();
            canvas.translate(f1022 - nm.O(11.0f), f1122 - nm.O(11.0f));
            this.q0.draw(canvas);
            canvas.restore();
            canvas.restore();
        }
        k2d k2dVar = this.j2;
        if (k2dVar == null || mk7.O2(k2dVar) || this.j2.bot) {
            bxb bxbVar2 = this.k2;
            if (bxbVar2 != null) {
                boolean z10 = bxbVar2.call_active && bxbVar2.call_not_empty;
                this.z2 = z10;
                if ((z10 || this.t1 != 0.0f) && this.l0 < 1.0f) {
                    ab abVar3 = this.u2;
                    float progress2 = (abVar3 == null || !abVar3.a.q) ? 1.0f : 1.0f - abVar3.getProgress();
                    int M15 = (int) (this.x0.F.bottom - nm.M((this.v2 || apa.l1) ? 6.0f : 8.0f));
                    boolean z11 = fj6.a0;
                    f = 0.10666667f;
                    r92 r92Var3 = this.x0;
                    if (z11) {
                        float f12 = r92Var3.F.left;
                        if (!this.v2 && !apa.l1) {
                            f8 = 6.0f;
                        }
                        M = f12 + nm.M(f8);
                    } else {
                        float f13 = r92Var3.F.right;
                        if (!this.v2 && !apa.l1) {
                            f8 = 6.0f;
                        }
                        M = f13 - nm.M(f8);
                    }
                    int i11 = (int) M;
                    if (this.l0 != 0.0f) {
                        canvas.save();
                        float f14 = 1.0f - this.l0;
                        canvas.scale(f14, f14, i11, M15);
                    }
                    Paint paint3 = yle.q0;
                    int i12 = yle.X5;
                    paint3.setColor(yle.u0(i12, this.N4));
                    float f15 = i11;
                    float f16 = M15;
                    canvas.drawCircle(f15, f16, nm.M(11.0f) * this.t1 * progress2, yle.q0);
                    yle.q0.setColor(yle.u0(yle.N8, this.N4));
                    canvas.drawCircle(f15, f16, nm.M(9.0f) * this.t1 * progress2, yle.q0);
                    yle.q0.setColor(yle.u0(i12, this.N4));
                    if (!tuh.e(360928)) {
                        this.u1 = 0.65f;
                    }
                    int i13 = this.v1;
                    if (i13 != 0) {
                        i = 360928;
                        if (i13 != 1) {
                            if (i13 != 2) {
                                if (i13 == 3) {
                                    M2 = nm.M(3.0f) - (nm.M(2.0f) * this.u1);
                                    M3 = nm.M(1.0f);
                                    M4 = nm.M(2.0f);
                                    f2 = this.u1;
                                } else if (i13 == 4) {
                                    M2 = (nm.M(4.0f) * this.u1) + nm.M(1.0f);
                                    M10 = nm.M(3.0f);
                                    M11 = nm.M(2.0f);
                                    f5 = this.u1;
                                } else if (i13 == 5) {
                                    M5 = nm.M(5.0f) - (nm.M(4.0f) * this.u1);
                                    M8 = nm.M(1.0f);
                                    M9 = nm.M(4.0f);
                                    f4 = this.u1;
                                } else if (i13 == 6) {
                                    M5 = nm.M(1.0f) + (nm.M(4.0f) * this.u1);
                                    M6 = nm.M(5.0f);
                                    M7 = nm.M(4.0f);
                                    f3 = this.u1;
                                } else {
                                    M2 = nm.M(5.0f) - (nm.M(4.0f) * this.u1);
                                    M3 = nm.M(1.0f);
                                    M4 = nm.M(2.0f);
                                    f2 = this.u1;
                                }
                                f6 = M3 + (M4 * f2);
                                if (this.t1 >= 1.0f || progress2 < 1.0f) {
                                    canvas.save();
                                    float f17 = this.t1 * progress2;
                                    canvas.scale(f17, f17, f15, f16);
                                }
                                z2 = true;
                                this.v4.set(i11 - nm.M(1.0f), f16 - M2, nm.M(1.0f) + i11, M2 + f16);
                                canvas.drawRoundRect(this.v4, nm.M(1.0f), nm.M(1.0f), yle.q0);
                                float f18 = f16 - f6;
                                float f19 = f16 + f6;
                                this.v4.set(i11 - nm.M(5.0f), f18, i11 - nm.M(3.0f), f19);
                                canvas.drawRoundRect(this.v4, nm.M(1.0f), nm.M(1.0f), yle.q0);
                                this.v4.set(nm.M(3.0f) + i11, f18, nm.M(5.0f) + i11, f19);
                                canvas.drawRoundRect(this.v4, nm.M(1.0f), nm.M(1.0f), yle.q0);
                                if (this.t1 >= 1.0f || progress2 < 1.0f) {
                                    canvas.restore();
                                }
                                if (tuh.e(i)) {
                                    float f20 = this.u1 + 0.04f;
                                    this.u1 = f20;
                                    if (f20 >= 1.0f) {
                                        this.u1 = 0.0f;
                                        int i14 = this.v1 + 1;
                                        this.v1 = i14;
                                        if (i14 >= 8) {
                                            this.v1 = 0;
                                        }
                                    }
                                    z6 = true;
                                }
                                z3 = this.z2;
                                float f21 = this.t1;
                                if (z3) {
                                    if (f21 > 0.0f) {
                                        float f22 = f21 - 0.10666667f;
                                        this.t1 = f22;
                                        if (f22 < 0.0f) {
                                            this.t1 = 0.0f;
                                        }
                                    }
                                } else if (f21 < 1.0f) {
                                    float f23 = f21 + 0.10666667f;
                                    this.t1 = f23;
                                    if (f23 > 1.0f) {
                                        this.t1 = 1.0f;
                                    }
                                }
                                if (this.l0 != 0.0f) {
                                    canvas.restore();
                                }
                                z4 = this.A2;
                                float f24 = this.p0;
                                if (z4) {
                                    if (f24 < 1.0f) {
                                        f24 += f;
                                        this.p0 = f24;
                                        z5 = z2;
                                    }
                                    z5 = z6;
                                } else {
                                    if (f24 > 0.0f) {
                                        f24 -= f;
                                        this.p0 = f24;
                                        z5 = z2;
                                    }
                                    z5 = z6;
                                }
                                this.p0 = Utilities.i(f24, 1.0f, 0.0f);
                                return z5;
                            }
                            M5 = nm.M(1.0f) + (nm.M(2.0f) * this.u1);
                            M6 = nm.M(5.0f);
                            M7 = nm.M(4.0f);
                            f3 = this.u1;
                            f7 = M6 - (M7 * f3);
                            M2 = M5;
                            f6 = f7;
                            if (this.t1 >= 1.0f) {
                            }
                            canvas.save();
                            float f172 = this.t1 * progress2;
                            canvas.scale(f172, f172, f15, f16);
                            z2 = true;
                            this.v4.set(i11 - nm.M(1.0f), f16 - M2, nm.M(1.0f) + i11, M2 + f16);
                            canvas.drawRoundRect(this.v4, nm.M(1.0f), nm.M(1.0f), yle.q0);
                            float f182 = f16 - f6;
                            float f192 = f16 + f6;
                            this.v4.set(i11 - nm.M(5.0f), f182, i11 - nm.M(3.0f), f192);
                            canvas.drawRoundRect(this.v4, nm.M(1.0f), nm.M(1.0f), yle.q0);
                            this.v4.set(nm.M(3.0f) + i11, f182, nm.M(5.0f) + i11, f192);
                            canvas.drawRoundRect(this.v4, nm.M(1.0f), nm.M(1.0f), yle.q0);
                            if (this.t1 >= 1.0f) {
                            }
                            canvas.restore();
                            if (tuh.e(i)) {
                            }
                            z3 = this.z2;
                            float f212 = this.t1;
                            if (z3) {
                            }
                            if (this.l0 != 0.0f) {
                            }
                            z4 = this.A2;
                            float f242 = this.p0;
                            if (z4) {
                            }
                            this.p0 = Utilities.i(f242, 1.0f, 0.0f);
                            return z5;
                        }
                        M5 = nm.M(5.0f) - (nm.M(4.0f) * this.u1);
                        M8 = nm.M(1.0f);
                        M9 = nm.M(4.0f);
                        f4 = this.u1;
                        f7 = M8 + (M9 * f4);
                        M2 = M5;
                        f6 = f7;
                        if (this.t1 >= 1.0f) {
                        }
                        canvas.save();
                        float f1722 = this.t1 * progress2;
                        canvas.scale(f1722, f1722, f15, f16);
                        z2 = true;
                        this.v4.set(i11 - nm.M(1.0f), f16 - M2, nm.M(1.0f) + i11, M2 + f16);
                        canvas.drawRoundRect(this.v4, nm.M(1.0f), nm.M(1.0f), yle.q0);
                        float f1822 = f16 - f6;
                        float f1922 = f16 + f6;
                        this.v4.set(i11 - nm.M(5.0f), f1822, i11 - nm.M(3.0f), f1922);
                        canvas.drawRoundRect(this.v4, nm.M(1.0f), nm.M(1.0f), yle.q0);
                        this.v4.set(nm.M(3.0f) + i11, f1822, nm.M(5.0f) + i11, f1922);
                        canvas.drawRoundRect(this.v4, nm.M(1.0f), nm.M(1.0f), yle.q0);
                        if (this.t1 >= 1.0f) {
                        }
                        canvas.restore();
                        if (tuh.e(i)) {
                        }
                        z3 = this.z2;
                        float f2122 = this.t1;
                        if (z3) {
                        }
                        if (this.l0 != 0.0f) {
                        }
                        z4 = this.A2;
                        float f2422 = this.p0;
                        if (z4) {
                        }
                        this.p0 = Utilities.i(f2422, 1.0f, 0.0f);
                        return z5;
                    }
                    i = 360928;
                    M2 = (nm.M(4.0f) * this.u1) + nm.M(1.0f);
                    M10 = nm.M(3.0f);
                    M11 = nm.M(2.0f);
                    f5 = this.u1;
                    f6 = M10 - (M11 * f5);
                    if (this.t1 >= 1.0f) {
                    }
                    canvas.save();
                    float f17222 = this.t1 * progress2;
                    canvas.scale(f17222, f17222, f15, f16);
                    z2 = true;
                    this.v4.set(i11 - nm.M(1.0f), f16 - M2, nm.M(1.0f) + i11, M2 + f16);
                    canvas.drawRoundRect(this.v4, nm.M(1.0f), nm.M(1.0f), yle.q0);
                    float f18222 = f16 - f6;
                    float f19222 = f16 + f6;
                    this.v4.set(i11 - nm.M(5.0f), f18222, i11 - nm.M(3.0f), f19222);
                    canvas.drawRoundRect(this.v4, nm.M(1.0f), nm.M(1.0f), yle.q0);
                    this.v4.set(nm.M(3.0f) + i11, f18222, nm.M(5.0f) + i11, f19222);
                    canvas.drawRoundRect(this.v4, nm.M(1.0f), nm.M(1.0f), yle.q0);
                    if (this.t1 >= 1.0f) {
                    }
                    canvas.restore();
                    if (tuh.e(i)) {
                    }
                    z3 = this.z2;
                    float f21222 = this.t1;
                    if (z3) {
                    }
                    if (this.l0 != 0.0f) {
                    }
                    z4 = this.A2;
                    float f24222 = this.p0;
                    if (z4) {
                    }
                    this.p0 = Utilities.i(f24222, 1.0f, 0.0f);
                    return z5;
                }
            }
        } else {
            boolean Y = Y();
            this.E0 = Y;
            if (Y || this.s1 != 0.0f) {
                int M16 = (int) (this.x0.F.bottom - nm.M((this.v2 || apa.l1) ? 6.0f : 8.0f));
                boolean z12 = fj6.a0;
                r92 r92Var4 = this.x0;
                if (z12) {
                    float f25 = r92Var4.F.left;
                    if (!this.v2 && !apa.l1) {
                        f8 = 6.0f;
                    }
                    M12 = f25 + nm.M(f8);
                } else {
                    float f26 = r92Var4.F.right;
                    if (!this.v2 && !apa.l1) {
                        f8 = 6.0f;
                    }
                    M12 = f26 - nm.M(f8);
                }
                int i15 = (int) M12;
                yle.q0.setColor(yle.u0(yle.X5, this.N4));
                float f27 = i15;
                float f28 = M16;
                canvas.drawCircle(f27, f28, nm.M(7.0f) * this.s1, yle.q0);
                yle.q0.setColor(yle.u0(yle.N8, this.N4));
                canvas.drawCircle(f27, f28, nm.M(5.0f) * this.s1, yle.q0);
                float f29 = this.s1;
                if (Y) {
                    if (f29 < 1.0f) {
                        float f30 = f29 + 0.10666667f;
                        this.s1 = f30;
                        if (f30 > 1.0f) {
                            this.s1 = 1.0f;
                        }
                        z6 = true;
                    }
                } else if (f29 > 0.0f) {
                    float f31 = f29 - 0.10666667f;
                    this.s1 = f31;
                    if (f31 < 0.0f) {
                        this.s1 = 0.0f;
                    }
                    z6 = true;
                }
            }
        }
        f = 0.10666667f;
        z2 = true;
        z4 = this.A2;
        float f242222 = this.p0;
        if (z4) {
        }
        this.p0 = Utilities.i(f242222, 1.0f, 0.0f);
        return z5;
    }

    public final void F(Canvas canvas, boolean z, boolean z2, boolean z3, boolean z4, float f) {
        if (f != 0.0f || z4) {
            float f2 = (f * 0.5f) + 0.5f;
            if (z) {
                hh0.r(this.Z2, this.a3, yle.U0);
                if (f != 1.0f) {
                    canvas.save();
                    canvas.scale(f2, f2, yle.U0.getBounds().centerX(), yle.T0.getBounds().centerY());
                    yle.U0.setAlpha((int) (f * 255.0f));
                }
                yle.U0.draw(canvas);
                if (f != 1.0f) {
                    canvas.restore();
                    yle.U0.setAlpha(ex7.d4);
                }
                invalidate();
                return;
            }
            if (z3) {
                if (!z2) {
                    hh0.r(this.Y2, this.a3, yle.Q0);
                    if (f != 1.0f) {
                        canvas.save();
                        canvas.scale(f2, f2, yle.Q0.getBounds().centerX(), yle.T0.getBounds().centerY());
                        yle.Q0.setAlpha((int) (f * 255.0f));
                    }
                    yle.Q0.draw(canvas);
                    if (f != 1.0f) {
                        canvas.restore();
                        yle.Q0.setAlpha(ex7.d4);
                        return;
                    }
                    return;
                }
                hh0.r(this.b3, this.a3, yle.T0);
                if (z4) {
                    canvas.save();
                    canvas.scale(f2, f2, yle.T0.getBounds().centerX(), yle.T0.getBounds().centerY());
                    yle.T0.setAlpha((int) (255.0f * f));
                } else if (f != 0.0f) {
                    canvas.save();
                    canvas.scale(f2, f2, yle.T0.getBounds().centerX(), yle.T0.getBounds().centerY());
                    int i = (int) (255.0f * f);
                    yle.T0.setAlpha(i);
                    yle.S0.setAlpha(i);
                }
                yle.T0.draw(canvas);
                if (z4) {
                    canvas.restore();
                    canvas.save();
                    canvas.translate((1.0f - f) * nm.M(4.0f), 0.0f);
                }
                hh0.r(this.X2, this.a3, yle.S0);
                yle.S0.draw(canvas);
                if (z4) {
                    canvas.restore();
                    yle.T0.setAlpha(ex7.d4);
                } else if (f != 0.0f) {
                    canvas.restore();
                    yle.T0.setAlpha(ex7.d4);
                    yle.S0.setAlpha(ex7.d4);
                }
            }
        }
    }

    public final void I(Canvas canvas, boolean z, int i, int i2, int i3, float f, boolean z2) {
        float f2;
        Paint paint;
        boolean z3;
        RectF rectF;
        RectF rectF2;
        boolean z4 = X() || W();
        if (!(this.K3 && this.P3) && this.Z3 == 1.0f) {
            return;
        }
        float f3 = (this.V0 != 0 || this.W0) ? this.Z3 : 1.0f - this.Z3;
        int i4 = ex7.d4;
        if (z2) {
            if (this.W == null) {
                Paint paint2 = new Paint();
                this.W = paint2;
                paint2.setStyle(Paint.Style.STROKE);
                this.W.setStrokeWidth(nm.M(2.0f));
                this.W.setStrokeJoin(Paint.Join.ROUND);
                this.W.setStrokeCap(Paint.Cap.ROUND);
            }
            f2 = 1.0f;
            this.W.setColor(so2.f(Color.alpha(r14) / 255.0f, yle.v0(null, yle.X5, false), so2.p(yle.v0(null, yle.m9, false), ex7.d4)));
        } else {
            f2 = 1.0f;
        }
        if (this.S && this.Q.read_inbox_max_id == 0) {
            paint = this.V;
            if (paint == null) {
                paint = new Paint();
                this.V = paint;
            }
            int u0 = yle.u0(z ? yle.Nk : yle.Mk, this.N4);
            paint.setColor(u0);
            yle.J0.setColor(u0);
            i4 = z ? 30 : 40;
            z3 = true;
        } else {
            paint = (z || this.M0 != 0) ? yle.v0 : yle.t0;
            z3 = false;
        }
        StaticLayout staticLayout = this.c4;
        RectF rectF3 = this.v4;
        if (staticLayout == null || this.V0 == 0) {
            if (this.V0 != 0) {
                staticLayout = this.b4;
            }
            paint.setAlpha((int) ((f2 - this.B3) * i4));
            yle.J0.setAlpha((int) ((f2 - this.B3) * 255.0f));
            float f4 = i;
            rectF3.set(i2, f4, nm.M(12.666f) + this.S3 + i2, nm.M(20.666f) + i);
            int save = canvas.save();
            if (f != f2) {
                canvas.scale(f, f, rectF3.centerX(), rectF3.centerY());
            }
            if (f3 != f2) {
                canvas.scale(f3, f3, rectF3.centerX(), rectF3.centerY());
            }
            if (z4) {
                if (this.x4 == null || (rectF = this.y4) == null || !rectF.equals(rectF3)) {
                    RectF rectF4 = this.y4;
                    if (rectF4 == null) {
                        this.y4 = new RectF(rectF3);
                    } else {
                        rectF4.set(rectF3);
                    }
                    Path path = this.x4;
                    if (path == null) {
                        path = new Path();
                        this.x4 = path;
                    }
                    qwg.a(path, this.y4, nm.M(10.33f));
                }
                canvas.drawPath(this.x4, paint);
                if (z2) {
                    canvas.drawPath(this.x4, this.W);
                }
            } else {
                canvas.drawRoundRect(rectF3, nm.M(11.5f), nm.M(11.5f), paint);
                if (z2) {
                    canvas.drawRoundRect(rectF3, nm.M(11.5f), nm.M(11.5f), this.W);
                }
            }
            if (staticLayout != null) {
                canvas.save();
                canvas.translate(nm.M(6.333f) + i2, nm.O(3.0f) + f4);
                staticLayout.draw(canvas);
                canvas.restore();
            }
            canvas.restoreToCount(save);
        } else {
            paint.setAlpha((int) ((f2 - this.B3) * i4));
            yle.J0.setAlpha((int) ((f2 - this.B3) * 255.0f));
            float f5 = f3 * 2.0f;
            float f6 = f5 > f2 ? f2 : f5;
            float f7 = f2 - f6;
            float f8 = (i3 * f7) + (i2 * f6);
            float f9 = i;
            rectF3.set(f8, f9, (this.T3 * f7) + (this.S3 * f6) + f8 + nm.M(12.666f), nm.M(20.666f) + i);
            float interpolation = ((f3 <= 0.5f ? i63.g.getInterpolation(f5) : i63.i.getInterpolation(f2 - ((f3 - 0.5f) * 2.0f))) * 0.1f) + f2;
            canvas.save();
            float f10 = interpolation * f;
            canvas.scale(f10, f10, rectF3.centerX(), rectF3.centerY());
            if (z4) {
                if (this.x4 == null || (rectF2 = this.y4) == null || !rectF2.equals(rectF3)) {
                    RectF rectF5 = this.y4;
                    if (rectF5 == null) {
                        this.y4 = new RectF(rectF3);
                    } else {
                        rectF5.set(rectF3);
                    }
                    Path path2 = this.x4;
                    if (path2 == null) {
                        path2 = new Path();
                        this.x4 = path2;
                    }
                    qwg.a(path2, this.y4, nm.M(10.33f));
                }
                canvas.drawPath(this.x4, paint);
                if (z2) {
                    canvas.drawPath(this.x4, this.W);
                }
            } else {
                canvas.drawRoundRect(rectF3, nm.M(11.5f), nm.M(11.5f), paint);
                if (z2) {
                    canvas.drawRoundRect(rectF3, nm.M(11.5f), nm.M(11.5f), this.W);
                }
            }
            if (this.d4 != null) {
                canvas.save();
                canvas.translate(nm.O(6.333f) + f8, nm.O(3.0f) + f9);
                this.d4.draw(canvas);
                canvas.restore();
            }
            int alpha = yle.J0.getAlpha();
            float f11 = alpha;
            yle.J0.setAlpha((int) (f11 * f6));
            if (this.e4 != null) {
                canvas.save();
                canvas.translate(nm.O(6.333f) + f8, nm.O(3.0f) + ((this.V3 ? nm.M(17.0f) : -nm.M(17.0f)) * f7) + f9);
                this.e4.draw(canvas);
                canvas.restore();
            } else if (this.b4 != null) {
                canvas.save();
                canvas.translate(nm.O(6.333f) + f8, nm.O(3.0f) + ((this.V3 ? nm.M(17.0f) : -nm.M(17.0f)) * f7) + f9);
                this.b4.draw(canvas);
                canvas.restore();
            }
            if (this.c4 != null) {
                yle.J0.setAlpha((int) (f11 * f7));
                canvas.save();
                canvas.translate(nm.O(6.333f) + f8, nm.O(3.0f) + ((this.V3 ? -nm.M(17.0f) : nm.M(17.0f)) * f6) + f9);
                this.c4.draw(canvas);
                canvas.restore();
            }
            yle.J0.setAlpha(alpha);
            canvas.restore();
        }
        if (z3) {
            yle.J0.setColor(yle.v0(null, yle.Q8, false));
        }
    }

    public boolean K() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00dd A[EDGE_INSN: B:23:0x00dd->B:24:0x00dd BREAK  A[LOOP:0: B:2:0x001d->B:34:0x00d9], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence L() {
        bxb O0;
        k2d k2dVar;
        k2d b2;
        String M0;
        int i = this.I0;
        mk7 w1 = mk7.w1(i);
        ArrayList Y0 = w1.Y0(this.M0);
        this.P0 = Y0.size();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int size = Y0.size();
        for (int i2 = 0; i2 < size; i2++) {
            g0c g0cVar = (g0c) Y0.get(i2);
            if (!w1.C2(g0cVar.id)) {
                boolean B = gj3.B(g0cVar.id);
                long j = g0cVar.id;
                if (!B) {
                    boolean D = gj3.D(j);
                    long j2 = g0cVar.id;
                    if (!D) {
                        O0 = w1.O0(Long.valueOf(-j2));
                        k2dVar = null;
                        if (O0 == null) {
                            M0 = O0.title.replace('\n', ' ');
                        } else if (k2dVar == null) {
                            continue;
                        } else {
                            M0 = faf.z(k2dVar) ? fj6.M0(2131748970, null) : nm.V(jx2.m(0, k2dVar.first_name, k2dVar.last_name).replace('\n', ' '));
                        }
                        if (spannableStringBuilder.length() > 0) {
                            spannableStringBuilder.append(", ");
                        }
                        int length = spannableStringBuilder.length();
                        int length2 = M0.length() + length;
                        spannableStringBuilder.append((CharSequence) M0);
                        if (g0cVar.unread_count > 0) {
                            spannableStringBuilder.setSpan(new s6f(nm.o(), yle.u0(yle.S8, this.N4)), length, length2, 33);
                        }
                        if (spannableStringBuilder.length() <= 150) {
                            break;
                        }
                    } else {
                        b2 = w1.b2(Long.valueOf(j2));
                    }
                } else {
                    TLRPC.EncryptedChat c1 = w1.c1(Integer.valueOf((int) (j & 4294967295L)));
                    b2 = c1 != null ? w1.b2(Long.valueOf(c1.user_id)) : null;
                }
                k2dVar = b2;
                O0 = null;
                if (O0 == null) {
                }
                if (spannableStringBuilder.length() > 0) {
                }
                int length3 = spannableStringBuilder.length();
                int length22 = M0.length() + length3;
                spannableStringBuilder.append((CharSequence) M0);
                if (g0cVar.unread_count > 0) {
                }
                if (spannableStringBuilder.length() <= 150) {
                }
            }
        }
        if (mk7.w1(i).j0.C(true) > 0) {
            int max = Math.max(1, mk7.w1(i).j0.C(true));
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append(", ");
            }
            spannableStringBuilder.append(fj6.G(max, "Stories", new Object[0]));
        }
        return oz3.m(spannableStringBuilder, yle.C0[this.H0 ? 1 : 0].getFontMetricsInt(), false, null, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e3 A[EDGE_INSN: B:26:0x00e3->B:27:0x00e3 BREAK  A[LOOP:0: B:5:0x0023->B:31:0x00df], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00df A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence M() {
        bxb O0;
        k2d k2dVar;
        k2d b2;
        String M0;
        mk7 w1 = mk7.w1(this.I0);
        ArrayList arrayList = (ArrayList) w1.x.f(-this.K0);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            g0c g0cVar = (g0c) arrayList.get(i);
            if (!w1.C2(g0cVar.id)) {
                boolean B = gj3.B(g0cVar.id);
                long j = g0cVar.id;
                if (!B) {
                    boolean D = gj3.D(j);
                    long j2 = g0cVar.id;
                    if (!D) {
                        O0 = w1.O0(Long.valueOf(-j2));
                        k2dVar = null;
                        if (O0 == null) {
                            M0 = O0.title.replace('\n', ' ');
                        } else if (k2dVar == null) {
                            continue;
                        } else {
                            M0 = faf.z(k2dVar) ? fj6.M0(2131748970, null) : nm.V(jx2.m(0, k2dVar.first_name, k2dVar.last_name).replace('\n', ' '));
                        }
                        if (spannableStringBuilder.length() > 0) {
                            spannableStringBuilder.append(", ");
                        }
                        int length = spannableStringBuilder.length();
                        int length2 = M0.length() + length;
                        spannableStringBuilder.append((CharSequence) M0);
                        if (g0cVar.unread_count > 0) {
                            spannableStringBuilder.setSpan(new s6f(nm.o(), yle.u0(yle.S8, this.N4)), length, length2, 33);
                        }
                        if (spannableStringBuilder.length() <= 150) {
                            break;
                        }
                    } else {
                        b2 = w1.b2(Long.valueOf(j2));
                    }
                } else {
                    TLRPC.EncryptedChat c1 = w1.c1(Integer.valueOf((int) (j & 4294967295L)));
                    b2 = c1 != null ? w1.b2(Long.valueOf(c1.user_id)) : null;
                }
                k2dVar = b2;
                O0 = null;
                if (O0 == null) {
                }
                if (spannableStringBuilder.length() > 0) {
                }
                int length3 = spannableStringBuilder.length();
                int length22 = M0.length() + length3;
                spannableStringBuilder.append((CharSequence) M0);
                if (g0cVar.unread_count > 0) {
                }
                if (spannableStringBuilder.length() <= 150) {
                }
            }
        }
        return oz3.m(spannableStringBuilder, yle.C0[this.H0 ? 1 : 0].getFontMetricsInt(), false, null, 0);
    }

    public final CharSequence O() {
        xi3 xi3Var = this.R4;
        if (xi3Var == null) {
            xi3Var = new xi3(this);
            this.R4 = xi3Var;
        }
        xi3Var.a(this.I0, this.i1, this.k2);
        this.R4.getClass();
        xi3 xi3Var2 = this.R4;
        this.Q4 = xi3Var2.c;
        this.i0 = xi3Var2.d;
        return xi3Var2.g;
    }

    public final ColorFilter P(int i, int i2) {
        ColorFilter[] colorFilterArr = this.b5;
        if (colorFilterArr == null) {
            this.c5 = new int[4];
            colorFilterArr = new ColorFilter[4];
            this.b5 = colorFilterArr;
        }
        if (i2 != this.c5[i] || colorFilterArr[i] == null) {
            this.c5[i] = i2;
            colorFilterArr[i] = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
        }
        return this.b5[i];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [android.view.View, yi3] */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.text.Spannable, android.text.SpannableString, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.CharSequence] */
    public final SpannableStringBuilder Q(int i, CharSequence charSequence, String str, boolean z) {
        CharSequence O2;
        TLRPC.Message message;
        CharSequence charSequence2;
        String G;
        SpannableStringBuilder valueOf;
        dc7 captionMessage = getCaptionMessage();
        dc7 dc7Var = this.i1;
        CharSequence charSequence3 = dc7Var != null ? dc7Var.v : null;
        this.h0 = true;
        if (!TextUtils.isEmpty(str)) {
            return N(i, str, charSequence);
        }
        dc7 dc7Var2 = this.i1;
        TLRPC.Message message2 = dc7Var2.k;
        if (message2 instanceof TLRPC.TL_messageService) {
            CharSequence charSequence4 = dc7Var2.w;
            if (charSequence4 == null || ((message2.action instanceof qhc) && this.S)) {
                charSequence4 = dc7Var2.v;
            }
            if (dc7.R4(dc7Var2)) {
                valueOf = N(i, charSequence4, charSequence);
                if (this.i1.j2[0] instanceof it4) {
                    int i2 = this.I0;
                    TLRPC.TL_forumTopic g = mk7.w1(i2).m4.g(-dc7.E0(this.i1.k), dc7.j2(i2, this.i1.k, true, false));
                    if (g != null) {
                        ((it4) this.i1.j2[0]).b(g.icon_color);
                    }
                }
            } else {
                this.h0 = false;
                valueOf = SpannableStringBuilder.valueOf(charSequence4);
            }
            if (z) {
                v(valueOf);
            }
            return valueOf;
        }
        if (captionMessage != null && (captionMessage.z != null || dc7.K2(captionMessage.k))) {
            CharSequence charSequence5 = captionMessage.z;
            String charSequence6 = charSequence5 != null ? charSequence5.toString() : captionMessage.k.message;
            String n0 = dc7.f5(captionMessage.k) ? n0() : !this.b0 ? "" : dc7.Z4(captionMessage.k) ? "📹 " : dc7.f5(captionMessage.k) ? "🎤 " : captionMessage.W3() ? "🎧 " : dc7.f4(captionMessage.k) ? "🖼 " : "📎 ";
            if (captionMessage.C2() && !TextUtils.isEmpty(captionMessage.k.message)) {
                CharSequence charSequence7 = captionMessage.d2;
                int measuredWidth = getMeasuredWidth() - nm.M(this.L + 47);
                if (this.c0) {
                    if (!TextUtils.isEmpty(charSequence)) {
                        measuredWidth = (int) (measuredWidth - this.d0.measureText(charSequence.toString()));
                    }
                    measuredWidth = (int) (measuredWidth - this.d0.measureText(": "));
                }
                if (measuredWidth > 0 && captionMessage.c2) {
                    charSequence7 = nm.R(charSequence7, (String) captionMessage.b2.get(0), measuredWidth, this.d0);
                }
                return new SpannableStringBuilder(n0).append(charSequence7);
            }
            int length = charSequence6.length();
            CharSequence charSequence8 = charSequence6;
            if (length > 150) {
                charSequence8 = charSequence6.subSequence(0, ex7.f2);
            }
            SpannableString spannableString = new SpannableString(charSequence8);
            captionMessage.k6();
            zz6.j(captionMessage.k.entities, charSequence8, spannableString, ex7.m4);
            TLRPC.Message message3 = captionMessage.k;
            if (message3 != null) {
                ArrayList<TLRPC.MessageEntity> arrayList = message3.entities;
                TextPaint textPaint = this.d0;
                zz6.a(arrayList, spannableString, textPaint != null ? textPaint.getFontMetricsInt() : null);
            }
            CharSequence append = new SpannableStringBuilder(n0).append(nm.O2(spannableString));
            if (z) {
                append = v(append);
            }
            return N(i, append, charSequence);
        }
        dc7 dc7Var3 = this.i1;
        TLRPC.Message message4 = dc7Var3.k;
        qoc qocVar = message4.rich_message;
        ule uleVar = this.N4;
        if (qocVar != null) {
            boolean a3 = qocVar.blocks.size() == 1 ? dc7.a3(this.i1.k.rich_message.blocks.get(0)) : false;
            SpannableStringBuilder N = N(i, this.i1.v, charSequence);
            if (a3 && !X()) {
                try {
                    N.setSpan(new bt4(yle.j9, uleVar), this.c0 ? charSequence.length() + 2 : 0, N.length(), 33);
                    return N;
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            }
            return N;
        }
        if (message4.media == null || dc7Var3.T3()) {
            dc7 dc7Var4 = this.i1;
            String str2 = dc7Var4.k.message;
            if (str2 == null) {
                return new SpannableStringBuilder();
            }
            if (dc7Var4.C2()) {
                CharSequence charSequence9 = this.i1.d2;
                O2 = str2;
                if (charSequence9 != null) {
                    O2 = charSequence9;
                }
                int measuredWidth2 = getMeasuredWidth() - nm.M(this.L + 33);
                if (this.c0) {
                    if (!TextUtils.isEmpty(charSequence)) {
                        measuredWidth2 = (int) (measuredWidth2 - this.d0.measureText(charSequence.toString()));
                    }
                    measuredWidth2 = (int) (measuredWidth2 - this.d0.measureText(": "));
                }
                if (measuredWidth2 > 0) {
                    O2 = nm.R(O2, (String) this.i1.b2.get(0), measuredWidth2, this.d0);
                }
            } else {
                int length2 = str2.length();
                CharSequence charSequence10 = str2;
                if (length2 > 150) {
                    charSequence10 = str2.subSequence(0, ex7.f2);
                }
                O2 = nm.O2(charSequence10);
            }
            ?? spannableString2 = new SpannableString(O2);
            dc7 dc7Var5 = this.i1;
            if (dc7Var5 != null) {
                dc7Var5.k6();
            }
            dc7 dc7Var6 = this.i1;
            Pattern pattern = zz6.X1;
            zz6.j(dc7Var6.k.entities, dc7Var6.v, spannableString2, ex7.m4);
            dc7 dc7Var7 = this.i1;
            if (dc7Var7 != null && (message = dc7Var7.k) != null) {
                ArrayList<TLRPC.MessageEntity> arrayList2 = message.entities;
                TextPaint textPaint2 = this.d0;
                zz6.a(arrayList2, spannableString2, textPaint2 != null ? textPaint2.getFontMetricsInt() : null);
            }
            if (z) {
                spannableString2 = v(spannableString2);
            }
            return N(i, spannableString2, charSequence);
        }
        this.d0 = yle.E0[this.H0 ? 1 : 0];
        int i3 = yle.i9;
        dc7 dc7Var8 = this.i1;
        TLRPC.MessageMedia messageMedia = dc7Var8.k.media;
        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
            TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageMediaPoll.poll.question;
            if (tL_textWithEntities == null || tL_textWithEntities.entities == null) {
                charSequence2 = fj3.a(R.drawable.dialog_media_poll_20, tL_textWithEntities.text, true);
            } else {
                SpannableString spannableString3 = new SpannableString(tL_messageMediaPoll.poll.question.text.replace('\n', ' '));
                TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_messageMediaPoll.poll.question;
                zz6.j(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableString3, -1);
                zz6.a(tL_messageMediaPoll.poll.question.entities, spannableString3, yle.C0[this.H0 ? 1 : 0].getFontMetricsInt());
                charSequence2 = fj3.a(R.drawable.dialog_media_poll_20, spannableString3, true);
            }
        } else if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
            TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_messageMediaToDo.todo.title;
            if (tL_textWithEntities3 == null || tL_textWithEntities3.entities == null) {
                charSequence2 = fj3.a(R.drawable.dialog_media_checklist_20, tL_textWithEntities3.text, true);
            } else {
                SpannableString spannableString4 = new SpannableString(tL_messageMediaToDo.todo.title.text.replace('\n', ' '));
                TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_messageMediaToDo.todo.title;
                zz6.j(tL_textWithEntities4.entities, tL_textWithEntities4.text, spannableString4, -1);
                zz6.a(tL_messageMediaToDo.todo.title.entities, spannableString4, yle.C0[this.H0 ? 1 : 0].getFontMetricsInt());
                charSequence2 = fj3.a(R.drawable.dialog_media_checklist_20, spannableString4, true);
            }
        } else if (messageMedia instanceof TLRPC.TL_messageMediaGame) {
            charSequence2 = fj3.a(R.drawable.dialog_media_game_20, messageMedia.game.title, true);
        } else if (messageMedia instanceof TLRPC.TL_messageMediaInvoice) {
            charSequence2 = messageMedia.title;
        } else if (dc7Var8.D == 14) {
            charSequence2 = h50.j("🎧 \u2068", dc7Var8.B1(true), " - ", this.i1.D1(true), "\u2069");
        } else if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
            int size = ((TLRPC.TL_messageMediaPaidMedia) messageMedia).extended_media.size();
            charSequence2 = l9b.b1(fj6.a0(null, null, 2131753902, this.V1 ? size > 1 ? fj6.G(size, "Media", new Object[0]) : fj6.M0(2131753886, null) : size > 1 ? fj6.G(size, "Photos", new Object[0]) : fj6.M0(2131753901, null)));
            i3 = yle.j9;
        } else if (this.U1 > 1) {
            boolean z2 = this.V1;
            ArrayList arrayList3 = this.j1;
            if (z2) {
                G = fj6.G(arrayList3 == null ? 0 : arrayList3.size(), "Media", new Object[0]);
            } else {
                G = fj6.G(arrayList3 == null ? 0 : arrayList3.size(), "Photos", new Object[0]);
            }
            charSequence2 = G;
            i3 = yle.j9;
        } else {
            charSequence2 = charSequence3.toString();
            i3 = yle.j9;
        }
        if (charSequence2 instanceof String) {
            charSequence2 = ((String) charSequence2).replace('\n', ' ');
        }
        if (dc7.f5(this.i1.k) && TextUtils.isEmpty(this.i1.k.message)) {
            charSequence2 = new SpannableStringBuilder(n0()).append(charSequence2);
        }
        if (z) {
            charSequence2 = v(charSequence2);
        }
        SpannableStringBuilder N2 = N(i, charSequence2, charSequence);
        if (!X()) {
            try {
                N2.setSpan(new bt4(i3, uleVar), this.c0 ? charSequence.length() + 2 : 0, N2.length(), 33);
                return N2;
            } catch (Exception e2) {
                ug4.g(e2, true);
            }
        }
        return N2;
    }

    public final boolean R() {
        zia ziaVar = this.w0;
        return (ziaVar == null || ((ArrayList) ziaVar.d).isEmpty()) ? false : true;
    }

    public final boolean S() {
        if (qe2.Y(this.k2)) {
            return !this.h1;
        }
        if (this.S) {
            return this.d1;
        }
        bxb bxbVar = this.k2;
        return (bxbVar != null && bxbVar.forum && this.Q == null) ? !this.g1 : this.c1;
    }

    public final boolean U() {
        return this.M0 > 0;
    }

    public final boolean W() {
        return this.M0 != 0;
    }

    public boolean X() {
        bxb bxbVar;
        if (U() || this.S0 || (bxbVar = this.k2) == null) {
            return false;
        }
        if (!bxbVar.forum) {
            if (!qe2.p0(bxbVar)) {
                return false;
            }
            if (!qe2.A(this.I0, this.k2, 24)) {
                return false;
            }
        }
        return !this.S;
    }

    public final boolean Y() {
        k2d k2dVar;
        if (X() || this.x0.w || (k2dVar = this.j2) == null || k2dVar.self) {
            return false;
        }
        h3d h3dVar = k2dVar.status;
        int i = this.I0;
        if (h3dVar != null && h3dVar.expires <= 0 && mk7.w1(i).f0.containsKey(Long.valueOf(this.j2.id))) {
            return true;
        }
        h3d h3dVar2 = this.j2.status;
        return h3dVar2 != null && h3dVar2.expires > ConnectionsManager.getInstance(i).getCurrentTime();
    }

    public final boolean Z(float f) {
        return !fj6.a0 ? f >= 0.0f && f < ((float) nm.M(60.0f)) : f >= ((float) (getMeasuredWidth() - nm.M(60.0f))) && f < ((float) getMeasuredWidth());
    }

    public final void a0(boolean z, boolean z2) {
        if ((!getIsPinned() && z) || this.C3 == z) {
            if (getIsPinned()) {
                return;
            }
            this.C3 = false;
        } else {
            this.C3 = z;
            if (z2) {
                this.B3 = z ? 0.0f : 1.0f;
            } else {
                this.B3 = z ? 1.0f : 0.0f;
            }
            invalidate();
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.S8));
        hashSet.add(Integer.valueOf(yle.c9));
        hashSet.add(Integer.valueOf(yle.a9));
        hashSet.add(Integer.valueOf(yle.i9));
        hashSet.add(Integer.valueOf(yle.R8));
        hashSet.add(Integer.valueOf(yle.d9));
        hashSet.add(Integer.valueOf(yle.j9));
        hashSet.add(Integer.valueOf(yle.e9));
        hashSet.add(Integer.valueOf(yle.s6));
        hashSet.add(Integer.valueOf(yle.X5));
        hashSet.add(Integer.valueOf(yle.e7));
        hashSet.add(Integer.valueOf(yle.X8));
        hashSet.add(Integer.valueOf(yle.W8));
        hashSet.add(Integer.valueOf(yle.S5));
        hashSet.add(Integer.valueOf(yle.m9));
        hashSet.add(Integer.valueOf(yle.T8));
        hashSet.add(Integer.valueOf(yle.h9));
        hashSet.add(Integer.valueOf(yle.g9));
        hashSet.add(Integer.valueOf(yle.f9));
        hashSet.add(Integer.valueOf(yle.b9));
        hashSet.add(Integer.valueOf(yle.t9));
        hashSet.add(Integer.valueOf(yle.xi));
        hashSet.add(Integer.valueOf(yle.Bi));
        hashSet.add(Integer.valueOf(yle.P8));
        hashSet.add(Integer.valueOf(yle.O8));
        hashSet.add(Integer.valueOf(yle.uk));
        hashSet.add(Integer.valueOf(yle.vk));
        hashSet.add(Integer.valueOf(yle.N8));
        hashSet.add(Integer.valueOf(yle.Nk));
        hashSet.add(Integer.valueOf(yle.Mk));
        hashSet.add(Integer.valueOf(yle.Q8));
    }

    public final void b0() {
        boolean z = apa.m1;
        this.p1 = z;
        float f = z ? 0.0f : 1.0f;
        this.G1 = f;
        this.e2.o = f;
        this.w1 = 0.0f;
        this.A1 = false;
        this.B3 = (getIsPinned() && this.C3) ? 1.0f : 0.0f;
        this.A3 = true;
        this.r1 = 0.0f;
        setTranslationX(0.0f);
        setTranslationY(0.0f);
        an anVar = this.r4;
        if (anVar != null && this.A3) {
            anVar.a();
        }
        an anVar2 = this.s4;
        if (anVar2 == null || !this.A3) {
            return;
        }
        anVar2.a();
    }

    public final void c0(boolean z, boolean z2) {
        if (this.u2 == null) {
            if (!z) {
                return;
            }
            ab abVar = new ab(this, getContext(), this.N4, (byte) 1);
            this.u2 = abVar;
            abVar.b(-1, yle.X5, yle.e7);
            this.u2.setDrawUnchecked(false);
            this.u2.setDrawBackgroundAsArc(3);
            addView(this.u2);
        }
        this.u2.a(z, z2);
        B();
    }

    public final void d0(long j, dc7 dc7Var, int i, boolean z, boolean z2) {
        if (this.K0 != j) {
            this.B4 = -1;
        }
        this.K0 = j;
        this.F4 = System.currentTimeMillis();
        this.i1 = dc7Var;
        this.y2 = z;
        this.Q0 = false;
        this.U0 = i;
        if (dc7Var != null) {
            int i2 = dc7Var.k.edit_date;
        }
        this.V0 = 0;
        this.W0 = false;
        this.o1 = dc7Var != null ? dc7Var.j1() : 0;
        this.X0 = 0;
        this.Y0 = 0;
        this.Z0 = 0;
        this.a1 = dc7Var != null && dc7Var.T4();
        dc7 dc7Var2 = this.i1;
        if (dc7Var2 != null) {
            this.b1 = dc7Var2.k.send_state;
        }
        j0(0, z2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if ((!this.S && !this.I && motionEvent.getAction() == 1) || motionEvent.getAction() == 3) {
            this.x0.a(this, motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e0(g0c g0cVar, int i, int i2) {
        if (this.K0 != g0cVar.id) {
            ValueAnimator valueAnimator = this.E4;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.E4.cancel();
            }
            this.D4 = false;
            this.B4 = -1;
        }
        this.K0 = g0cVar.id;
        this.F4 = System.currentTimeMillis();
        this.Q0 = true;
        if (g0cVar instanceof r0c) {
            this.N0 = g0cVar.community_id;
        } else {
            this.N0 = 0L;
        }
        if (g0cVar instanceof s0c) {
            this.M0 = ((s0c) g0cVar).folder.id;
            n89 n89Var = this.i2;
            if (n89Var != null) {
                n89Var.H = this;
                n89Var.h();
            }
        } else {
            this.M0 = 0;
        }
        this.m1 = i;
        boolean z = i == 3;
        Runnable runnable = this.d5;
        if (z != (runnable != null)) {
            if (z) {
                this.d5 = ex7.f(this.I0).h(this, ex7.o3, new ng2(this, (byte) 29));
            } else if (runnable != null) {
                runnable.run();
                this.d5 = null;
            }
        }
        if (this.w0 == null) {
            this.w0 = new zia(this);
        }
        this.n1 = i2;
        this.o1 = 0;
        if (j0(0, false)) {
            requestLayout();
        }
        z();
        y();
        x();
        B();
    }

    public final void f0(TLRPC.TL_forumTopic tL_forumTopic, long j, dc7 dc7Var, boolean z, boolean z2) {
        n89 n89Var;
        this.Q = tL_forumTopic;
        this.S = tL_forumTopic != null;
        if (this.K0 != j) {
            this.B4 = -1;
        }
        Drawable drawable = dc7Var.j2[0];
        if (drawable instanceof it4) {
            ((it4) drawable).b(tL_forumTopic.icon_color);
        }
        this.K0 = j;
        this.F4 = System.currentTimeMillis();
        this.i1 = dc7Var;
        this.Q0 = false;
        this.j0 = z;
        this.U0 = dc7Var.k.date;
        this.W0 = false;
        this.o1 = dc7Var.j1();
        this.a1 = dc7Var.T4();
        dc7 dc7Var2 = this.i1;
        if (dc7Var2 != null) {
            this.b1 = dc7Var2.k.send_state;
        }
        if (!z2) {
            this.B4 = -1;
        }
        if (tL_forumTopic != null) {
            this.j1 = tL_forumTopic.groupedMessages;
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = this.Q;
        if (tL_forumTopic2 != null && tL_forumTopic2.id == 1 && (n89Var = this.i2) != null) {
            n89Var.H = this;
            n89Var.h();
        }
        j0(0, z2);
    }

    public final void g0(int i, dc7 dc7Var) {
        TLRPC.MessageMedia messageMedia;
        ArrayList<TLRPC.PhotoSize> arrayList = dc7Var.p0;
        TLObject tLObject = dc7Var.n0;
        if (dc7Var.L4()) {
            TL_stories.StoryItem storyItem = dc7Var.k.media.storyItem;
            if (storyItem == null || (messageMedia = storyItem.media) == null) {
                return;
            }
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                arrayList = document.thumbs;
                tLObject = document;
            } else {
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    arrayList = photo.sizes;
                    tLObject = photo;
                }
            }
        }
        TLRPC.PhotoSize T = pg4.T(arrayList);
        if (T == null) {
            T = pg4.y(arrayList, 40, false, null, false);
        }
        TLRPC.PhotoSize y = pg4.y(arrayList, nm.b1(false), false, null, true);
        TLRPC.PhotoSize photoSize = T != y ? y : null;
        if (photoSize == null || !bu3.q(this.I0).d(dc7Var)) {
            photoSize = T;
        }
        if (T != null) {
            this.V1 = this.V1 || dc7.Z4(dc7Var.k) || dc7Var.u4();
            int i2 = this.U1;
            if (i2 < 3) {
                this.U1 = i2 + 1;
                this.a2[i] = (dc7.Z4(dc7Var.k) || dc7Var.u4()) && !dc7Var.E2();
                this.b2[i] = dc7Var.E2();
                int i3 = (dc7Var.D != 1 || photoSize == null) ? 0 : photoSize.size;
                String str = dc7Var.E2() ? "5_5_b" : "20_20";
                ImageReceiver[] imageReceiverArr = this.Y1;
                imageReceiverArr[i].X(au5.f(photoSize, tLObject), str, au5.f(T, tLObject), str, null, i3, null, dc7Var, 0);
                imageReceiverArr[i].o0(nm.M(dc7Var.u4() ? 18.0f : 2.0f));
                h0(i, dc7Var.W1(30));
                this.b0 = false;
            }
        }
    }

    public float getClipProgress() {
        return this.w1;
    }

    public int getCurrentDialogFolderId() {
        return this.M0;
    }

    public long getDialogId() {
        return this.K0;
    }

    public boolean getHasUnread() {
        return this.V0 != 0 || this.W0;
    }

    public boolean getIsMuted() {
        return this.c1;
    }

    public boolean getIsPinned() {
        return this.E3 || this.F3;
    }

    public dc7 getMessage() {
        return this.i1;
    }

    public int getMessageId() {
        return this.o1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
    
        if (r2 != r9) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getMessageNameString() {
        bxb O0;
        k2d k2dVar;
        String str;
        TLRPC.Message message;
        zhc zhcVar;
        String str2;
        dc7 dc7Var;
        TLRPC.Message message2;
        k2d b2;
        dc7 dc7Var2;
        TLRPC.Message message3;
        zhc zhcVar2;
        TLRPC.Message message4;
        zhc zhcVar3;
        zhc zhcVar4;
        dc7 dc7Var3 = this.i1;
        if (dc7Var3 != null) {
            long d1 = dc7Var3.d1();
            int i = this.I0;
            long e = t9f.h(i).e();
            if (!this.u0 && this.K0 == e) {
                long X1 = this.i1.X1();
                if (X1 != e) {
                    if (X1 != 2666000) {
                        TLRPC.Message message5 = this.i1.k;
                        if (message5 != null && (zhcVar4 = message5.fwd_from) != null) {
                            long n = gj3.n(zhcVar4.saved_from_id);
                            if (n == 0) {
                                n = gj3.n(this.i1.k.fwd_from.from_id);
                            }
                            if (n > 0) {
                            }
                        }
                        d1 = X1;
                    }
                }
            }
            if (this.u0 && (message4 = this.i1.k) != null && (zhcVar3 = message4.fwd_from) != null) {
                d1 = gj3.n(zhcVar3.saved_from_id);
                if (d1 == 0) {
                    d1 = gj3.n(this.i1.k.fwd_from.from_id);
                }
            }
            if (gj3.D(d1)) {
                k2dVar = mk7.w1(i).b2(Long.valueOf(d1));
                O0 = null;
            } else {
                O0 = mk7.w1(i).O0(Long.valueOf(-d1));
                k2dVar = null;
            }
            long j = this.K0;
            if (j != e) {
                if (j == 489000 && (dc7Var2 = this.i1) != null && (message3 = dc7Var2.k) != null && (zhcVar2 = message3.fwd_from) != null) {
                    String str3 = zhcVar2.from_name;
                    if (str3 != null) {
                        return nm.V(str3);
                    }
                    long n2 = gj3.n(zhcVar2.from_id);
                    if (gj3.D(n2)) {
                        return faf.r(mk7.w1(i).b2(Long.valueOf(n2)));
                    }
                    bxb O02 = mk7.w1(i).O0(Long.valueOf(-n2));
                    return O02 == null ? "" : O02.title;
                }
                if (this.i1.c4() && k2dVar != null) {
                    return fj6.M0(2131750383, null);
                }
                if (!this.u0 && (dc7Var = this.i1) != null && (message2 = dc7Var.k) != null && (message2.from_id instanceof llc) && (b2 = mk7.w1(i).b2(Long.valueOf(this.i1.k.from_id.user_id))) != null) {
                    return nm.V(faf.k(b2, true).replace("\n", ""));
                }
                dc7 dc7Var4 = this.i1;
                return (dc7Var4 == null || (message = dc7Var4.k) == null || (zhcVar = message.fwd_from) == null || (str2 = zhcVar.from_name) == null) ? k2dVar != null ? (this.v2 || apa.l1) ? faf.z(k2dVar) ? fj6.M0(2131748970, null) : nm.V(jx2.m(0, k2dVar.first_name, k2dVar.last_name).replace("\n", "")) : nm.V(faf.k(k2dVar, true).replace("\n", "")) : (O0 == null || (str = O0.title) == null) ? "DELETED" : nm.V(str.replace("\n", "")) : nm.V(str2);
            }
            if (k2dVar != null) {
                return nm.V(faf.k(k2dVar, true).replace("\n", ""));
            }
            if (O0 != null) {
                return nm.V(O0.title.replace("\n", ""));
            }
        }
        return null;
    }

    public long getStarsPrice() {
        return this.t2;
    }

    @Override // android.view.View
    public float getTranslationX() {
        return this.z1;
    }

    public final void h0(int i, qz9 qz9Var) {
        ImageReceiver imageReceiver = this.Y1[i];
        if (qz9Var == null) {
            imageReceiver.H1 = null;
            return;
        }
        sy9[] sy9VarArr = this.Z1;
        if (sy9VarArr[i] == null) {
            sy9VarArr[i] = new sy9();
        }
        sy9 sy9Var = sy9VarArr[i];
        sy9Var.f(qz9Var, 0L);
        imageReceiver.H1 = new f92((Object) sy9Var, (Object) imageReceiver, (byte) 24);
    }

    public final void i0() {
        n89 n89Var = this.i2;
        if (n89Var != null) {
            if (this.S) {
                n89Var.K = nm.M(24.0f);
                this.i2.L = nm.M(24.0f);
                this.i2.M = 0.0f;
            } else {
                r92 r92Var = this.x0;
                RectF rectF = r92Var.F;
                RectF rectF2 = r92Var.F;
                n89Var.K = rectF.centerY();
                this.i2.L = rectF2.centerX();
                this.i2.M = rectF2.width() / 2.0f;
                if (!mk7.w1(this.I0).S1().h.isEmpty()) {
                    this.i2.M -= nm.O(3.5f);
                }
                n89 n89Var2 = this.i2;
                this.c2.p();
                n89Var2.getClass();
            }
            n89 n89Var3 = this.i2;
            if (n89Var3.E || n89Var3.I == null) {
                return;
            }
            AnimatorSet animatorSet = n89Var3.B;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
                n89Var3.B.cancel();
            }
            n89Var3.E = true;
            n89Var3.F = true;
            n89Var3.D = 0.0f;
            n89Var3.I.getTranslationY();
            Typeface typeface = nm.a;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new l89(n89Var3, (byte) 3));
            ofFloat.setInterpolator(i63.h);
            ofFloat.setDuration(250L);
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat2.addUpdateListener(new l89(n89Var3, (byte) 4));
            i63 i63Var = i63.j;
            ofFloat2.setInterpolator(i63Var);
            ofFloat2.setDuration(150L);
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat3.addUpdateListener(new l89(n89Var3, (byte) 5));
            ofFloat3.setInterpolator(i63Var);
            ofFloat3.setDuration(135L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            n89Var3.B = animatorSet2;
            animatorSet2.addListener(new by8((Object) n89Var3, (byte) 6));
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playSequentially(ofFloat2, ofFloat3);
            animatorSet3.setStartDelay(180L);
            n89Var3.B.playTogether(ofFloat, animatorSet3);
            n89Var3.B.start();
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        if (lmb.A1) {
            return;
        }
        super.invalidate();
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        if (drawable == this.B1 || drawable == yle.s1) {
            invalidate(drawable.getBounds());
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:252:0x0526, code lost:
    
        if (qe2.A(r6, r5, 24) != false) goto L276;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x066d  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x067d  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0682  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x06db  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x07a3  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0854  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x096d  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x0aa4  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x0aa6  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0ab2  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x0abe  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x0b2a  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x0b2c  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x0ac0  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0ab4  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x0872  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x0747  */
    /* JADX WARN: Removed duplicated region for block: B:602:0x0688  */
    /* JADX WARN: Removed duplicated region for block: B:634:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:642:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01b7  */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r20v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean j0(int i, boolean z) {
        boolean z2;
        int i2;
        sd0 sd0Var;
        int i3;
        boolean z3;
        boolean z4;
        int i4;
        ImageReceiver imageReceiver;
        boolean z5;
        boolean z6;
        boolean z7;
        int i5;
        boolean z8;
        int i6;
        long j;
        ImageReceiver imageReceiver2;
        int i7;
        dc7 dc7Var;
        float f;
        boolean z9;
        int M;
        k2d k2dVar;
        bxb bxbVar;
        int i8;
        ValueAnimator valueAnimator;
        int i9;
        String str;
        bxb O0;
        dc7 dc7Var2;
        ArrayList v3;
        dc7 dc7Var3;
        boolean z10;
        dc7 dc7Var4;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        HashMap hashMap;
        dc7 dc7Var5;
        boolean z11;
        long j2;
        boolean z12;
        int i16;
        sj7 sj7Var;
        int i17;
        sj7 sj7Var2;
        zi3 zi3Var;
        sj7 sj7Var3;
        String str2;
        dc7 dc7Var6;
        int i18;
        dc7 dc7Var7;
        ImageReceiver imageReceiver3;
        boolean X = X();
        boolean z13 = false;
        this.o0 = 0;
        ti3 ti3Var = this.J0;
        ImageReceiver imageReceiver4 = this.c2;
        sd0 sd0Var2 = this.e2;
        int i19 = this.I0;
        if (ti3Var != null) {
            this.U0 = ti3Var.h;
            byte b = ti3Var.d;
            this.a1 = b != 0;
            this.V0 = b;
            this.E3 = ti3Var.e;
            this.c1 = ti3Var.f;
            this.g1 = false;
            this.h1 = false;
            sd0Var2.j(ti3Var.c, ti3Var.a, null, null);
            if (this.I) {
                imageReceiver3 = imageReceiver4;
                imageReceiver3.c0(null, "50_50", this.J, null, 0L);
            } else {
                imageReceiver3 = imageReceiver4;
                imageReceiver3.c0(null, "50_50", sd0Var2, null, 0L);
            }
            int i20 = 0;
            while (true) {
                ImageReceiver[] imageReceiverArr = this.Y1;
                if (i20 >= imageReceiverArr.length) {
                    break;
                }
                imageReceiverArr[i20].e0(null);
                i20++;
            }
            this.y = false;
            this.H = false;
            imageReceiver3.o0(nm.M(26.0f));
            this.e1 = false;
            i5 = i19;
            z3 = X;
            z7 = false;
            z8 = false;
            f = 0.0f;
        } else {
            ImageReceiver imageReceiver5 = imageReceiver4;
            int i21 = this.V0;
            boolean z14 = this.Y0 != 0;
            boolean z15 = this.W0;
            this.g1 = false;
            this.h1 = false;
            this.L4 = -1;
            boolean z16 = this.Q0;
            int[] iArr = wwe.w;
            if (z16) {
                boolean z17 = true;
                sd0Var = sd0Var2;
                i3 = 2;
                g0c g0cVar = (g0c) mk7.w1(i19).W.f(this.K0);
                if (g0cVar != null) {
                    this.L4 = g0cVar.read_outbox_max_id;
                    this.o0 = g0cVar.ttl_period;
                    if (i == 0) {
                        this.k1 = mk7.w1(i19).A0.f(g0cVar.id) != null;
                        ArrayList arrayList = (ArrayList) mk7.w1(i19).X.f(g0cVar.id);
                        this.j1 = arrayList;
                        dc7 dc7Var8 = (arrayList == null || arrayList.size() <= 0) ? null : (dc7) this.j1.get(0);
                        this.i1 = dc7Var8;
                        this.a1 = dc7Var8 != null && dc7Var8.T4();
                        bxb O02 = mk7.w1(i19).O0(Long.valueOf(-g0cVar.id));
                        if (O02 == null || !(O02.forum || (O02.monoforum && qe2.A(i19, O02, 24)))) {
                            i2 = i19;
                            if (g0cVar instanceof s0c) {
                                this.V0 = cn7.c0(i2).P;
                                this.X0 = 0;
                                this.Y0 = 0;
                                this.Z0 = 0;
                            } else {
                                if (g0cVar instanceof r0c) {
                                    imageReceiver5 = imageReceiver5;
                                    fh6 S0 = mk7.w1(i2).S0(-g0cVar.id);
                                    this.V0 = S0.a;
                                    this.X0 = S0.b;
                                    this.Y0 = S0.c;
                                    this.Z0 = S0.d;
                                    this.h1 = S0.e;
                                } else {
                                    imageReceiver5 = imageReceiver5;
                                    this.V0 = g0cVar.unread_count;
                                    this.X0 = g0cVar.unread_mentions_count;
                                    this.Y0 = g0cVar.unread_reactions_count;
                                    this.Z0 = g0cVar.unread_poll_votes_count;
                                }
                                if (qe2.p0(O02)) {
                                    this.X0 = 0;
                                }
                                this.W0 = g0cVar.unread_mark;
                                dc7Var6 = this.i1;
                                if (dc7Var6 != null) {
                                    int i22 = dc7Var6.k.edit_date;
                                }
                                this.U0 = g0cVar.last_message_date;
                                i18 = this.m1;
                                if (i18 != 7 || i18 == 8) {
                                    sj7 sj7Var4 = mk7.w1(i2).Q[this.m1 != 8 ? (char) 1 : (char) 0];
                                    this.E3 = sj7Var4 == null && sj7Var4.j.indexOfKey(g0cVar.id) >= 0;
                                } else {
                                    this.E3 = this.M0 == 0 && g0cVar.pinned;
                                }
                                dc7Var7 = this.i1;
                                if (dc7Var7 != null) {
                                    this.b1 = dc7Var7.k.send_state;
                                }
                            }
                        } else {
                            i2 = i19;
                            mk7.w1(i19).m4.i(O02.id);
                            this.V0 = iArr[0];
                            this.X0 = iArr[1];
                            this.Y0 = iArr[2];
                            this.g1 = iArr[3] != 0;
                            this.Z0 = iArr[4];
                        }
                        imageReceiver5 = imageReceiver5;
                        if (qe2.p0(O02)) {
                        }
                        this.W0 = g0cVar.unread_mark;
                        dc7Var6 = this.i1;
                        if (dc7Var6 != null) {
                        }
                        this.U0 = g0cVar.last_message_date;
                        i18 = this.m1;
                        if (i18 != 7) {
                        }
                        sj7 sj7Var42 = mk7.w1(i2).Q[this.m1 != 8 ? (char) 1 : (char) 0];
                        this.E3 = sj7Var42 == null && sj7Var42.j.indexOfKey(g0cVar.id) >= 0;
                        dc7Var7 = this.i1;
                        if (dc7Var7 != null) {
                        }
                    } else {
                        i2 = i19;
                    }
                } else {
                    i2 = i19;
                    this.V0 = 0;
                    this.X0 = 0;
                    this.Y0 = 0;
                    this.Z0 = 0;
                    this.U0 = 0;
                    this.k1 = false;
                }
                z2 = z17;
                if (this.K0 != 0) {
                    int i23 = iw9.V;
                    z2 = z17;
                }
            } else {
                z2 = 1;
                i2 = i19;
                sd0Var = sd0Var2;
                i3 = 2;
                this.E3 = false;
            }
            TLRPC.TL_forumTopic tL_forumTopic = this.Q;
            if (tL_forumTopic != null) {
                this.V0 = tL_forumTopic.unread_count;
                this.X0 = tL_forumTopic.unread_mentions_count;
                this.Y0 = tL_forumTopic.unread_reactions_count;
                this.Z0 = tL_forumTopic.unread_poll_votes_count;
            }
            if (this.m1 == i3) {
                this.E3 = false;
            }
            zia ziaVar = this.w0;
            if (ziaVar != null) {
                boolean isEmpty = ((ArrayList) ziaVar.d).isEmpty();
                zia ziaVar2 = this.w0;
                int i24 = this.m1;
                i4 = i21;
                long j3 = this.K0;
                yi3 yi3Var = (yi3) ziaVar2.b;
                ArrayList arrayList2 = (ArrayList) ziaVar2.c;
                ArrayList arrayList3 = (ArrayList) ziaVar2.d;
                z4 = false;
                j5 a = j5.a(i2);
                mk7 w1 = mk7.w1(i2);
                imageReceiver = imageReceiver5;
                sj7[] sj7VarArr = w1.Q;
                if (w1.s4 && t9f.h(a.a).p()) {
                    ArrayList arrayList4 = w1.L0;
                    if (i24 == 7) {
                        sj7Var = sj7VarArr[0];
                        i16 = 8;
                    } else {
                        i16 = 8;
                        sj7Var = i24 == 8 ? sj7VarArr[z2] : null;
                    }
                    arrayList2.clear();
                    z3 = X;
                    if (i24 == 0 || i24 == 7 || i24 == i16) {
                        int i25 = 0;
                        while (i25 < arrayList4.size()) {
                            sj7 sj7Var5 = (sj7) arrayList4.get(i25);
                            if (sj7Var5 != null) {
                                sj7Var2 = sj7Var;
                                i17 = i25;
                                if (sj7Var5 != sj7Var2 && sj7Var5.m >= 0 && sj7Var5.a(a, j3)) {
                                    arrayList2.add(sj7Var5);
                                }
                            } else {
                                i17 = i25;
                                sj7Var2 = sj7Var;
                            }
                            i25 = i17 + 1;
                            sj7Var = sj7Var2;
                        }
                    }
                    int i26 = 0;
                    z12 = false;
                    while (i26 < arrayList3.size()) {
                        zi3 zi3Var2 = (zi3) arrayList3.get(i26);
                        int i27 = 0;
                        while (true) {
                            if (i27 >= arrayList2.size()) {
                                sj7Var3 = null;
                                break;
                            }
                            if (((sj7) arrayList2.get(i27)).a == zi3Var2.a) {
                                sj7Var3 = (sj7) arrayList2.get(i27);
                                break;
                            }
                            i27++;
                        }
                        if (sj7Var3 == null) {
                            arrayList3.remove(i26);
                            i26--;
                        } else {
                            if (sj7Var3.m != zi3Var2.b || ((str2 = sj7Var3.b) != null && zi3Var2.c != null && str2.length() != zi3Var2.c.i().length())) {
                                arrayList3.set(i26, zi3.b(yi3Var, sj7Var3));
                            }
                            i26++;
                        }
                        z12 = z2;
                        i26++;
                    }
                    for (int i28 = 0; i28 < arrayList2.size(); i28++) {
                        sj7 sj7Var6 = (sj7) arrayList2.get(i28);
                        int i29 = 0;
                        while (true) {
                            if (i29 >= arrayList3.size()) {
                                zi3Var = null;
                                break;
                            }
                            if (((zi3) arrayList3.get(i29)).a == sj7Var6.a) {
                                zi3Var = (zi3) arrayList3.get(i29);
                                break;
                            }
                            i29++;
                        }
                        if (zi3Var == null) {
                            arrayList3.add(i28, zi3.b(yi3Var, sj7Var6));
                            z12 = z2;
                        }
                    }
                    arrayList2.clear();
                } else {
                    z3 = X;
                    boolean isEmpty2 = arrayList3.isEmpty();
                    arrayList3.clear();
                    z12 = !isEmpty2;
                }
                if (z12) {
                    z5 = isEmpty != ((ArrayList) this.w0.d).isEmpty() ? z2 : false;
                    z7 = z5;
                    z6 = z2;
                    if (i == 0) {
                        k2d k2dVar2 = this.j2;
                        if (k2dVar2 != null && !mk7.O2(k2dVar2) && !this.j2.bot && (i & 4) != 0) {
                            this.j2 = mk7.w1(i2).b2(Long.valueOf(this.j2.id));
                            if (this.E0 != Y()) {
                                z6 = z2;
                            }
                        }
                        int i30 = mk7.A5;
                        if ((524288 & i) != 0) {
                            k2d k2dVar3 = this.j2;
                            an anVar = this.r4;
                            if (k2dVar3 != null) {
                                k2d b2 = mk7.w1(i2).b2(Long.valueOf(this.j2.id));
                                this.j2 = b2;
                                if (b2 == null || gj3.f(b2.emoji_status) == 0) {
                                    this.H2 = true;
                                    anVar.g(hv8.d().e, z);
                                    anVar.m(z4, z);
                                } else {
                                    this.H2 = z2;
                                    anVar.j(gj3.f(this.j2.emoji_status), z);
                                    anVar.m(gj3.A(this.j2.emoji_status), z);
                                }
                                j2 = gj3.c(this.j2);
                                z11 = true;
                            } else {
                                z11 = z6;
                                j2 = 0;
                            }
                            if (this.k2 != null) {
                                bxb O03 = mk7.w1(i2).O0(Long.valueOf(this.k2.id));
                                this.k2 = O03;
                                if (O03 == null || gj3.f(O03.emoji_status) == 0) {
                                    this.H2 = true;
                                    anVar.g(hv8.d().e, z);
                                    anVar.m(false, z);
                                } else {
                                    this.H2 = true;
                                    anVar.j(gj3.f(this.k2.emoji_status), z);
                                    anVar.m(gj3.A(this.k2.emoji_status), z);
                                }
                                j2 = gj3.c(this.k2);
                                z11 = true;
                            }
                            z10 = this.o4;
                            an anVar2 = this.s4;
                            if (j2 != 0) {
                                z10 = !z10;
                                anVar2.j(j2, z);
                            } else {
                                anVar2.g(null, z);
                            }
                            z6 = z11;
                        } else {
                            z10 = false;
                        }
                        if ((this.Q0 || this.S) && (i & 64) != 0) {
                            CharSequence G1 = mk7.w1(i2).G1(this.K0, getTopicId(), true);
                            CharSequence charSequence = this.m2;
                            if (charSequence == null ? G1 != null : !(G1 != null && charSequence.equals(G1))) {
                                z10 = true;
                            }
                        }
                        if (!z10 && (32768 & i) != 0 && (dc7Var5 = this.i1) != null && dc7Var5.v != this.l1) {
                            z10 = true;
                        }
                        if (!z10 && (i & TLObject.FLAG_13) != 0 && this.k2 != null) {
                            bxb O04 = mk7.w1(i2).O0(Long.valueOf(this.k2.id));
                            if ((O04 != null && O04.call_active && O04.call_not_empty) != this.z2) {
                                z10 = true;
                            }
                        }
                        if (!z10 && (i & 2) != 0) {
                            bxb bxbVar2 = this.k2;
                            if (bxbVar2 == null) {
                                i5 = i2;
                            } else if (bxbVar2.monoforum) {
                                i5 = i2;
                            }
                            xi3 xi3Var = this.R4;
                            if (xi3Var != null && (hashMap = xi3Var.f) != null && !hashMap.isEmpty()) {
                                for (Map.Entry entry : xi3Var.f.entrySet()) {
                                    ((fe0) entry.getValue()).c(((Long) entry.getKey()).longValue());
                                }
                            }
                            z10 = true;
                            if (!z10 && (i & 1) != 0 && this.k2 == null) {
                                z10 = true;
                            }
                            if (!z10 && (i & 8) != 0 && this.j2 == null) {
                                z10 = true;
                            }
                            if (!z10 && (i & 16) != 0 && this.j2 == null) {
                                z10 = true;
                            }
                            if (!z10) {
                                dc7 dc7Var9 = this.i1;
                                if (dc7Var9 != null && this.a1 != dc7Var9.T4()) {
                                    this.a1 = this.i1.T4();
                                    z10 = true;
                                }
                                if (this.Q0) {
                                    g0c g0cVar2 = (g0c) mk7.w1(i5).W.f(this.K0);
                                    bxb O05 = g0cVar2 == null ? null : mk7.w1(i5).O0(Long.valueOf(-g0cVar2.id));
                                    if (O05 == null || !(O05.forum || (O05.monoforum && qe2.A(i5, O05, 24)))) {
                                        if (g0cVar2 instanceof s0c) {
                                            i12 = cn7.c0(i5).P;
                                            z8 = z5;
                                        } else if (g0cVar2 instanceof r0c) {
                                            fh6 S02 = mk7.w1(i5).S0(-g0cVar2.id);
                                            int i31 = S02.a;
                                            int i32 = S02.b;
                                            int i33 = S02.c;
                                            z8 = z5;
                                            int i34 = S02.d;
                                            this.h1 = S02.e;
                                            i12 = i31;
                                            i15 = i32;
                                            i14 = i33;
                                            i13 = i34;
                                        } else {
                                            z8 = z5;
                                            if (g0cVar2 != null) {
                                                int i35 = g0cVar2.unread_count;
                                                int i36 = g0cVar2.unread_mentions_count;
                                                int i37 = g0cVar2.unread_reactions_count;
                                                i13 = g0cVar2.unread_poll_votes_count;
                                                i14 = i37;
                                                i15 = i36;
                                                i12 = i35;
                                            } else {
                                                i12 = 0;
                                            }
                                        }
                                        i15 = 0;
                                        i14 = 0;
                                        i13 = 0;
                                    } else {
                                        mk7.w1(i5).m4.i(O05.id);
                                        i12 = iArr[0];
                                        i15 = iArr[1];
                                        i14 = iArr[2];
                                        this.g1 = iArr[3] != 0;
                                        i13 = iArr[4];
                                        z8 = z5;
                                    }
                                    if (qe2.p0(O05)) {
                                        i15 = 0;
                                    }
                                    if (g0cVar2 != null && (this.V0 != i12 || this.W0 != g0cVar2.unread_mark || this.X0 != i15 || this.Y0 != i14)) {
                                        this.V0 = i12;
                                        this.X0 = i15;
                                        this.W0 = g0cVar2.unread_mark;
                                        this.Y0 = i14;
                                        this.Z0 = i13;
                                        z10 = true;
                                    }
                                    if (!z10 && (i & TLObject.FLAG_12) != 0 && (dc7Var4 = this.i1) != null) {
                                        i10 = this.b1;
                                        i11 = dc7Var4.k.send_state;
                                        if (i10 != i11) {
                                            this.b1 = i11;
                                            z10 = true;
                                        }
                                    }
                                    if (!z10) {
                                        invalidate();
                                        return z7;
                                    }
                                }
                            }
                            z8 = z5;
                            if (!z10) {
                                i10 = this.b1;
                                i11 = dc7Var4.k.send_state;
                                if (i10 != i11) {
                                }
                            }
                            if (!z10) {
                            }
                        }
                        i5 = i2;
                        if (!z10) {
                            z10 = true;
                        }
                        if (!z10) {
                            z10 = true;
                        }
                        if (!z10) {
                            z10 = true;
                        }
                        if (!z10) {
                        }
                        z8 = z5;
                        if (!z10) {
                        }
                        if (!z10) {
                        }
                    } else {
                        i5 = i2;
                        z8 = z5;
                    }
                    this.j2 = null;
                    this.k2 = null;
                    this.l2 = null;
                    if (this.N0 != 0) {
                        mk7 w12 = mk7.w1(i5);
                        ArrayList arrayList5 = (ArrayList) w12.x.f(this.N0);
                        if (arrayList5 != null) {
                            int size = arrayList5.size();
                            for (int i38 = 0; i38 < size; i38++) {
                                ArrayList arrayList6 = (ArrayList) w12.X.f(((g0c) arrayList5.get(i38)).id);
                                if (arrayList6 != null && !arrayList6.isEmpty()) {
                                    dc7Var3 = (dc7) arrayList6.get(0);
                                    break;
                                }
                            }
                        }
                        dc7Var3 = null;
                        this.i1 = dc7Var3;
                    }
                    i6 = this.M0;
                    if (i6 == 0) {
                        this.c1 = false;
                        this.e1 = false;
                        an3 an3Var = this.H4;
                        if (an3Var == null || (v3 = an3Var.v3(i5, this.m1, i6, false)) == null || v3.isEmpty()) {
                            dc7Var2 = null;
                        } else {
                            int size2 = v3.size();
                            dc7Var2 = null;
                            for (int i39 = 0; i39 < size2; i39++) {
                                g0c g0cVar3 = (g0c) v3.get(i39);
                                sp6 sp6Var = mk7.w1(i5).X;
                                if (sp6Var != null) {
                                    ArrayList arrayList7 = (ArrayList) sp6Var.f(g0cVar3.id);
                                    dc7 dc7Var10 = (arrayList7 == null || arrayList7.isEmpty()) ? null : (dc7) arrayList7.get(0);
                                    if (dc7Var10 != null && (dc7Var2 == null || dc7Var10.k.date > dc7Var2.k.date)) {
                                        dc7Var2 = dc7Var10;
                                    }
                                    if (g0cVar3.pinnedNum == 0 && dc7Var2 != null) {
                                        break;
                                    }
                                }
                            }
                        }
                        this.i1 = dc7Var2;
                        j = dc7Var2 != null ? dc7.E0(dc7Var2.k) : 0L;
                    } else {
                        this.e1 = false;
                        if (this.Q != null) {
                            boolean t2 = mk7.w1(i5).t2(this.K0, 0L, null);
                            boolean t22 = mk7.w1(i5).t2(this.K0, this.Q.id, null);
                            this.d1 = t22;
                            if (t2 == t22) {
                                this.c1 = false;
                                this.e1 = false;
                            } else {
                                this.c1 = t22;
                                this.e1 = !t22;
                            }
                        } else {
                            this.c1 = this.Q0 && mk7.w1(i5).t2(this.K0, (long) getTopicId(), null);
                        }
                        j = this.K0;
                    }
                    if (j != 0) {
                        if (gj3.B(j)) {
                            TLRPC.EncryptedChat c1 = mk7.w1(i5).c1(Integer.valueOf((int) (j & 4294967295L)));
                            this.l2 = c1;
                            if (c1 != null) {
                                this.j2 = mk7.w1(i5).b2(Long.valueOf(this.l2.user_id));
                            }
                        } else if (gj3.D(j)) {
                            this.j2 = mk7.w1(i5).b2(Long.valueOf(j));
                        } else {
                            bxb O06 = mk7.w1(i5).O0(Long.valueOf(-j));
                            this.k2 = O06;
                            if (!this.Q0 && O06 != null && O06.migrated_to != null && (O0 = mk7.w1(i5).O0(Long.valueOf(this.k2.migrated_to.channel_id))) != null) {
                                this.k2 = O0;
                            }
                        }
                        if (this.y2 && this.j2 != null && this.i1.c4()) {
                            this.j2 = mk7.w1(i5).b2(Long.valueOf(t9f.h(i5).n));
                        }
                    }
                    this.H = this.R0 && qe2.Y(this.k2) && this.Q0;
                    if (this.M0 == 0) {
                        yle.s1.setCallback(this);
                        sd0 sd0Var3 = sd0Var;
                        i7 = 2;
                        sd0Var3.f(2);
                        imageReceiver2 = imageReceiver;
                        imageReceiver2.b0(null, null, sd0Var3, null, this.j2, 0);
                    } else {
                        sd0 sd0Var4 = sd0Var;
                        imageReceiver2 = imageReceiver;
                        i7 = 2;
                        if (!this.R || (dc7Var = this.i1) == null) {
                            k2d k2dVar4 = this.j2;
                            if (k2dVar4 != null) {
                                sd0Var4.p(k2dVar4);
                                if (faf.B(this.j2)) {
                                    sd0Var4.f(12);
                                    imageReceiver2.b0(null, null, sd0Var4, null, this.j2, 0);
                                } else if (faf.u(this.j2)) {
                                    sd0Var4.f(21);
                                    imageReceiver2.b0(null, null, sd0Var4, null, this.j2, 0);
                                } else if (faf.D(this.j2) && this.u0 && !this.t0) {
                                    sd0Var4.f(22);
                                    imageReceiver2.b0(null, null, sd0Var4, null, this.j2, 0);
                                } else if (!faf.D(this.j2) || this.y2 || this.t0) {
                                    imageReceiver2.T(this.j2, sd0Var4, null, true, 1, false);
                                } else {
                                    sd0Var4.f(1);
                                    imageReceiver2.b0(null, null, sd0Var4, null, this.j2, 0);
                                }
                            } else {
                                bxb bxbVar3 = this.k2;
                                if (bxbVar3 != null) {
                                    if (bxbVar3.monoforum) {
                                        lt4.o(i5, bxbVar3, sd0Var4, imageReceiver2);
                                        sd0Var4.p = 1.0f;
                                    } else {
                                        sd0Var4.o(bxbVar3);
                                        imageReceiver2.S(bxbVar3, sd0Var4, null);
                                    }
                                }
                            }
                        } else {
                            sd0Var4.q(dc7Var.f1());
                            imageReceiver2.S(this.i1.f1(), sd0Var4, null);
                        }
                    }
                    boolean z18 = z6;
                    if (z && (((i8 = i4) != this.V0 || z15 != this.W0) && (!this.Q0 || System.currentTimeMillis() - this.F4 > 100))) {
                        valueAnimator = this.X3;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        float[] fArr = new float[i7];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                        this.X3 = ofFloat;
                        ofFloat.addUpdateListener(new pi3(this, (byte) 0));
                        this.X3.addListener(new ri3(this, (byte) 0));
                        if ((i8 != 0 || this.W0) && (this.W0 || !z15)) {
                            this.X3.setDuration(220L);
                            this.X3.setInterpolator(new OvershootInterpolator());
                        } else {
                            int i40 = this.V0;
                            ValueAnimator valueAnimator2 = this.X3;
                            if (i40 == 0) {
                                valueAnimator2.setDuration(150L);
                                this.X3.setInterpolator(i63.f);
                            } else {
                                valueAnimator2.setDuration(430L);
                                this.X3.setInterpolator(i63.f);
                            }
                        }
                        if (this.K3 || !this.P3 || this.b4 == null) {
                            i9 = i8;
                        } else {
                            String format = String.format("%d", Integer.valueOf(i8));
                            String format2 = String.format("%d", Integer.valueOf(this.V0));
                            if (format.length() == format2.length()) {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(format2);
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(format2);
                                int i41 = 0;
                                while (i41 < format.length()) {
                                    if (format.charAt(i41) == format2.charAt(i41)) {
                                        int i42 = i41 + 1;
                                        spannableStringBuilder.setSpan(new c03((byte) 1), i41, i42, 0);
                                        str = format2;
                                        spannableStringBuilder2.setSpan(new c03((byte) 1), i41, i42, 0);
                                    } else {
                                        str = format2;
                                        spannableStringBuilder3.setSpan(new c03((byte) 1), i41, i41 + 1, 0);
                                    }
                                    i41++;
                                    format2 = str;
                                }
                                i9 = i8;
                                int max = Math.max(nm.M(8.0f), (int) Math.ceil(yle.J0.measureText(format)));
                                TextPaint textPaint = yle.J0;
                                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                                this.c4 = new StaticLayout(spannableStringBuilder, textPaint, max, alignment, 1.0f, 0.0f, false);
                                this.d4 = new StaticLayout(spannableStringBuilder3, yle.J0, max, alignment, 1.0f, 0.0f, false);
                                this.e4 = new StaticLayout(spannableStringBuilder2, yle.J0, max, alignment, 1.0f, 0.0f, false);
                            } else {
                                i9 = i8;
                                this.c4 = this.b4;
                            }
                        }
                        this.T3 = this.S3;
                        this.U3 = this.R3;
                        this.V3 = this.V0 <= i9;
                        this.X3.start();
                    }
                    this.W3.a(this.Z0 == 0, z);
                    boolean z19 = this.Y0 == 0;
                    if (z || z19 == z14) {
                        f = 0.0f;
                    } else {
                        ValueAnimator valueAnimator3 = this.Y3;
                        if (valueAnimator3 != null) {
                            valueAnimator3.cancel();
                        }
                        f = 0.0f;
                        this.a4 = 0.0f;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.Y3 = ofFloat2;
                        ofFloat2.addUpdateListener(new pi3(this, (byte) 1));
                        this.Y3.addListener(new ri3(this, (byte) 1));
                        ValueAnimator valueAnimator4 = this.Y3;
                        if (z19) {
                            valueAnimator4.setDuration(220L);
                            this.Y3.setInterpolator(new OvershootInterpolator());
                        } else {
                            valueAnimator4.setDuration(150L);
                            this.Y3.setInterpolator(i63.f);
                        }
                        this.Y3.start();
                    }
                    z9 = W() && (bxbVar = this.k2) != null && bxbVar.monoforum;
                    this.y = z9;
                    if (!z9) {
                        M = 1;
                    } else if (this.H) {
                        M = nm.M(12.0f);
                    } else {
                        bxb bxbVar4 = this.k2;
                        M = ((bxbVar4 == null || !bxbVar4.forum || this.M0 != 0 || this.R) && (this.u0 || (k2dVar = this.j2) == null || !k2dVar.self || !mk7.w1(i5).V3)) ? nm.M(28.0f) : nm.M(16.0f);
                    }
                    imageReceiver2.o0(M);
                    z13 = z18;
                }
            } else {
                z3 = X;
                z4 = false;
                i4 = i21;
                imageReceiver = imageReceiver5;
            }
            z5 = z4;
            z6 = z5;
            z7 = z6;
            if (i == 0) {
            }
            this.j2 = null;
            this.k2 = null;
            this.l2 = null;
            if (this.N0 != 0) {
            }
            i6 = this.M0;
            if (i6 == 0) {
            }
            if (j != 0) {
            }
            this.H = this.R0 && qe2.Y(this.k2) && this.Q0;
            if (this.M0 == 0) {
            }
            boolean z182 = z6;
            if (z) {
                valueAnimator = this.X3;
                if (valueAnimator != null) {
                }
                float[] fArr2 = new float[i7];
                // fill-array-data instruction
                fArr2[0] = 0.0f;
                fArr2[1] = 1.0f;
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(fArr2);
                this.X3 = ofFloat3;
                ofFloat3.addUpdateListener(new pi3(this, (byte) 0));
                this.X3.addListener(new ri3(this, (byte) 0));
                if (i8 != 0) {
                }
                this.X3.setDuration(220L);
                this.X3.setInterpolator(new OvershootInterpolator());
                if (this.K3) {
                }
                i9 = i8;
                this.T3 = this.S3;
                this.U3 = this.R3;
                this.V3 = this.V0 <= i9;
                this.X3.start();
            }
            this.W3.a(this.Z0 == 0, z);
            if (this.Y0 == 0) {
            }
            if (z) {
            }
            f = 0.0f;
            if (W()) {
            }
            this.y = z9;
            if (!z9) {
            }
            imageReceiver2.o0(M);
            z13 = z182;
        }
        if (!this.S && (getMeasuredWidth() != 0 || getMeasuredHeight() != 0)) {
            z8 = true;
        }
        if (!z13) {
            int i43 = this.x0.y;
            mgb.r(mk7.w1(i5).S1(), getDialogId());
        }
        if (!z) {
            this.f1 = (this.c1 || this.e1) ? 1.0f : f;
            ValueAnimator valueAnimator5 = this.X3;
            if (valueAnimator5 != null) {
                valueAnimator5.cancel();
            }
        }
        invalidate();
        if (X() != z3) {
            z7 = true;
        }
        if (z8) {
            if (this.A3) {
                w();
            } else {
                this.D0 = true;
            }
        }
        l0(z);
        return z7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f5  */
    /* JADX WARN: Type inference failed for: r32v0, types: [yi3] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [int] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v3, types: [org.telegram.tgnet.TLRPC$PhotoSize, qz9] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r8v11, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r8v13, types: [org.telegram.tgnet.TLRPC$Photo] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k0() {
        TLRPC.Message message;
        int i;
        ArrayList<TLRPC.PhotoSize> arrayList;
        boolean z;
        ?? r8;
        TLRPC.PhotoSize T;
        TLRPC.PhotoSize photoSize;
        TLRPC.PhotoSize y;
        boolean z2;
        TLRPC.PhotoSize photoSize2;
        ArrayList<TLRPC.PhotoSize> arrayList2;
        dc7 dc7Var = this.i1;
        if (dc7Var != null) {
            String I1 = mk7.w1(dc7Var.K1).I1(this.i1.k.restriction_reason);
            dc7 dc7Var2 = this.i1;
            ?? r3 = 0;
            int i2 = 3;
            boolean z3 = false;
            if (dc7Var2 != null && (message = dc7Var2.k) != null) {
                TLRPC.MessageMedia messageMedia = message.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
                    this.U1 = 0;
                    this.V1 = false;
                    TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) messageMedia;
                    int i3 = 0;
                    int i4 = 0;
                    while (i3 < tL_messageMediaPaidMedia.extended_media.size() && this.U1 < i2) {
                        whc whcVar = tL_messageMediaPaidMedia.extended_media.get(i3);
                        boolean z4 = whcVar instanceof yhc;
                        boolean[] zArr = this.b2;
                        boolean[] zArr2 = this.a2;
                        ImageReceiver[] imageReceiverArr = this.Y1;
                        if (z4) {
                            i = i4 + 1;
                            TLRPC.PhotoSize photoSize3 = ((yhc) whcVar).thumb;
                            r3 = r3;
                            r3 = r3;
                            if (i4 < i2 && photoSize3 != null) {
                                this.V1 = z3;
                                int i5 = this.U1;
                                r3 = r3;
                                if (i5 < i2) {
                                    this.U1 = i5 + 1;
                                    zArr2[i4] = z3;
                                    zArr[i4] = true;
                                    imageReceiverArr[i4].X(au5.f(photoSize3, this.i1.k), "2_2_b", null, null, null, 0L, null, this.i1, 0);
                                    imageReceiverArr[i4].o0(nm.M(2.0f));
                                    h0(i4, r3);
                                    this.b0 = z3;
                                    r3 = r3;
                                }
                            }
                        } else if (whcVar instanceof xhc) {
                            i = i4 + 1;
                            TLRPC.MessageMedia messageMedia2 = ((xhc) whcVar).media;
                            if (messageMedia2 instanceof TLRPC.TL_messageMediaPhoto) {
                                ?? r82 = messageMedia2.photo;
                                arrayList = r82.sizes;
                                arrayList2 = r82;
                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaDocument) {
                                boolean Y4 = dc7.Y4(messageMedia2.document);
                                TLRPC.Document document = messageMedia2.document;
                                z = Y4;
                                arrayList = document.thumbs;
                                r8 = document;
                                T = pg4.T(arrayList);
                                if (T == null) {
                                    T = pg4.y(arrayList, 40, z3, r3, z3);
                                }
                                photoSize = T;
                                y = pg4.y(arrayList, nm.b1(z3), z3, r3, true);
                                if (photoSize == y) {
                                    y = r3;
                                }
                                if (y == null) {
                                    z2 = z3;
                                    TLRPC.PhotoSize photoSize4 = y;
                                    if (bu3.q(this.I0).c(1, y.size)) {
                                        photoSize2 = photoSize4;
                                        if (photoSize != null) {
                                            this.V1 = (this.V1 || z) ? true : z2;
                                            int i6 = this.U1;
                                            if (i6 < 3) {
                                                this.U1 = i6 + 1;
                                                zArr2[i4] = z;
                                                zArr[i4] = z2;
                                                imageReceiverArr[i4].X(au5.f(photoSize2, r8), "20_20", au5.f(photoSize, r8), "20_20", null, (long) ((z || photoSize2 == null) ? z2 : photoSize2.size), null, this.i1, 0);
                                                imageReceiverArr[i4].o0(nm.M(2.0f));
                                                r3 = 0;
                                                h0(i4, null);
                                                this.b0 = z2;
                                            }
                                        }
                                        r3 = 0;
                                    }
                                } else {
                                    z2 = z3;
                                }
                                photoSize2 = photoSize;
                                if (photoSize != null) {
                                }
                                r3 = 0;
                            } else {
                                ArrayList<TLRPC.PhotoSize> arrayList3 = r3;
                                arrayList = arrayList3;
                                arrayList2 = arrayList3;
                            }
                            z = z3;
                            r8 = arrayList2;
                            T = pg4.T(arrayList);
                            if (T == null) {
                            }
                            photoSize = T;
                            y = pg4.y(arrayList, nm.b1(z3), z3, r3, true);
                            if (photoSize == y) {
                            }
                            if (y == null) {
                            }
                            photoSize2 = photoSize;
                            if (photoSize != null) {
                            }
                            r3 = 0;
                        } else {
                            i3++;
                            i2 = 3;
                            z3 = false;
                            r3 = r3;
                        }
                        i4 = i;
                        i3++;
                        i2 = 3;
                        z3 = false;
                        r3 = r3;
                    }
                    return;
                }
            }
            ArrayList arrayList4 = this.j1;
            if (arrayList4 != null && arrayList4.size() > 1 && TextUtils.isEmpty(I1) && this.M0 == 0 && this.l2 == null) {
                this.U1 = 0;
                this.V1 = false;
                Collections.sort(this.j1, Comparator$-CC.comparingInt(new tn((byte) 3)));
                for (int i7 = 0; i7 < Math.min(3, this.j1.size()); i7++) {
                    dc7 dc7Var3 = (dc7) this.j1.get(i7);
                    if (dc7Var3 != null && !dc7Var3.C5() && (dc7.f4(dc7Var3.k) || dc7Var3.Z3() || dc7.Z4(dc7Var3.k) || dc7Var3.u4() || dc7Var3.L4())) {
                        String str = dc7Var3.n5() ? dc7Var3.k.media.webpage.type : null;
                        if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && (str == null || !str.startsWith("telegram_"))) {
                            g0(i7, dc7Var3);
                        }
                    }
                }
                return;
            }
            dc7 dc7Var4 = this.i1;
            if (dc7Var4 == null || this.M0 != 0) {
                return;
            }
            this.U1 = 0;
            this.V1 = false;
            if (dc7Var4.C5()) {
                return;
            }
            if (dc7.f4(this.i1.k) || this.i1.Z3() || dc7.Z4(this.i1.k) || this.i1.u4() || this.i1.L4()) {
                String str2 = this.i1.n5() ? this.i1.k.media.webpage.type : null;
                if ("app".equals(str2) || "profile".equals(str2) || "article".equals(str2)) {
                    return;
                }
                if (str2 == null || !str2.startsWith("telegram_")) {
                    g0(0, this.i1);
                }
            }
        }
    }

    public final void l0(boolean z) {
        koc R2 = (this.d5 == null || this.j2 == null) ? null : mk7.w1(this.I0).R2(this.j2.id);
        boolean z2 = R2 instanceof noc;
        if (this.r2 == z2 && this.t2 == gj3.j(R2)) {
            return;
        }
        this.r2 = z2;
        this.t2 = gj3.j(R2);
        if (!z) {
            this.q2.g(this.r2, true);
            this.s2.g(this.t2 > 0, true);
        }
        invalidate();
    }

    public final void m0() {
        if (this.U1 > 0) {
            StaticLayout staticLayout = X() ? this.l3 : this.i3;
            int i = X() ? this.g3 : this.f3;
            if (staticLayout != null) {
                try {
                    CharSequence text = staticLayout.getText();
                    if (text instanceof Spanned) {
                        wi3[] wi3VarArr = (wi3[]) ((Spanned) text).getSpans(0, text.length(), wi3.class);
                        boolean[] zArr = this.X1;
                        if (wi3VarArr == null || wi3VarArr.length <= 0) {
                            for (int i2 = 0; i2 < 3; i2++) {
                                zArr[i2] = false;
                            }
                            return;
                        }
                        int spanStart = ((Spanned) text).getSpanStart(wi3VarArr[0]);
                        if (spanStart < 0) {
                            spanStart = 0;
                        }
                        int ceil = (int) Math.ceil(Math.min(staticLayout.getPrimaryHorizontal(spanStart), staticLayout.getPrimaryHorizontal(spanStart + 1)));
                        if (ceil != 0 && !this.A0 && !this.B0) {
                            ceil += nm.M(3.0f);
                        }
                        for (int i3 = 0; i3 < this.U1; i3++) {
                            this.Y1[i3].O0 = i + ceil + nm.M((this.P4 + 2) * i3);
                            zArr[i3] = true;
                        }
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c2.H();
        int i = 0;
        while (true) {
            ImageReceiver[] imageReceiverArr = this.Y1;
            if (i >= imageReceiverArr.length) {
                break;
            }
            imageReceiverArr[i].H();
            i++;
        }
        b0();
        this.q3 = nn.update(0, this, this.q3, this.i3);
        this.r3 = nn.update(0, this, this.r3, this.w3);
        this.s3 = nn.update(0, this, this.s3, this.l3);
        this.t3 = nn.update(0, this, this.t3, this.D2);
        an anVar = this.r4;
        if (anVar != null) {
            anVar.a();
        }
        an anVar2 = this.s4;
        if (anVar2 != null) {
            anVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A1 = false;
        this.D1 = false;
        this.E1 = 0.0f;
        this.A3 = false;
        this.B3 = (getIsPinned() && this.C3) ? 1.0f : 0.0f;
        this.c2.J();
        int i = 0;
        while (true) {
            ImageReceiver[] imageReceiverArr = this.Y1;
            if (i >= imageReceiverArr.length) {
                break;
            }
            imageReceiverArr[i].J();
            i++;
        }
        ic9 ic9Var = this.B1;
        if (ic9Var != null) {
            ic9Var.stop();
            this.B1.P(true, 0.0f);
            this.B1.setCallback(null);
            this.B1 = null;
            this.C1 = false;
        }
        in3 in3Var = this.w4;
        if (in3Var != null) {
            in3Var.d.remove(Long.valueOf(this.K0));
        }
        an anVar = this.r4;
        if (anVar != null) {
            anVar.b();
        }
        an anVar2 = this.s4;
        if (anVar2 != null) {
            anVar2.b();
        }
        nn.release(this, this.q3);
        nn.release(this, this.r3);
        nn.release(this, this.s3);
        nn.release(this, this.t3);
        this.x0.g();
        this.f0 = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1025:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:1035:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:1052:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:1058:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:1061:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:1064:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:1065:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0cb5  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0cc2  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0cd8  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0cdb  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0ced  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0d20  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0d57  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0d7a  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0d7d  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0d88  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0da7  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0dac  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0d5d  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0dca  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0fcf  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x108c  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x10f0  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x1100 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:453:0x1248  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x1390  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x13f9  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x1638  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x16ac  */
    /* JADX WARN: Removed duplicated region for block: B:530:0x17e9  */
    /* JADX WARN: Removed duplicated region for block: B:535:0x181a  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x1835  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x1854  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x1871  */
    /* JADX WARN: Removed duplicated region for block: B:573:0x194d  */
    /* JADX WARN: Removed duplicated region for block: B:579:0x18ac  */
    /* JADX WARN: Removed duplicated region for block: B:597:0x1986  */
    /* JADX WARN: Removed duplicated region for block: B:600:0x198d  */
    /* JADX WARN: Removed duplicated region for block: B:605:0x199d  */
    /* JADX WARN: Removed duplicated region for block: B:610:0x19f3  */
    /* JADX WARN: Removed duplicated region for block: B:613:0x19fc  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x1a01  */
    /* JADX WARN: Removed duplicated region for block: B:630:0x1a54  */
    /* JADX WARN: Removed duplicated region for block: B:650:0x1ad1  */
    /* JADX WARN: Removed duplicated region for block: B:655:0x1b1f  */
    /* JADX WARN: Removed duplicated region for block: B:664:0x1b7f  */
    /* JADX WARN: Removed duplicated region for block: B:669:0x1bb4  */
    /* JADX WARN: Removed duplicated region for block: B:680:0x1c00  */
    /* JADX WARN: Removed duplicated region for block: B:686:0x1c19  */
    /* JADX WARN: Removed duplicated region for block: B:697:0x1c5b  */
    /* JADX WARN: Removed duplicated region for block: B:700:0x1c64  */
    /* JADX WARN: Removed duplicated region for block: B:702:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:703:0x1c5d  */
    /* JADX WARN: Removed duplicated region for block: B:705:0x1c3b  */
    /* JADX WARN: Removed duplicated region for block: B:713:0x1bd6  */
    /* JADX WARN: Removed duplicated region for block: B:723:0x1b8b  */
    /* JADX WARN: Removed duplicated region for block: B:729:0x1b9e  */
    /* JADX WARN: Removed duplicated region for block: B:740:0x1447  */
    /* JADX WARN: Removed duplicated region for block: B:803:0x139c  */
    /* JADX WARN: Removed duplicated region for block: B:808:0x1298  */
    /* JADX WARN: Removed duplicated region for block: B:901:0x107f  */
    /* JADX WARN: Removed duplicated region for block: B:919:0x0fc9  */
    /* JADX WARN: Removed duplicated region for block: B:922:0x0cbb  */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v61 */
    /* JADX WARN: Type inference failed for: r12v62 */
    /* JADX WARN: Type inference failed for: r12v7, types: [boolean, int] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDraw(Canvas canvas) {
        float f;
        boolean z;
        int u0;
        int u02;
        int i;
        String L0;
        ic9 ic9Var;
        String str;
        ic9 ic9Var2;
        int i2;
        int i3;
        float f2;
        int i4;
        ule uleVar;
        boolean z2;
        ub ubVar;
        si3 si3Var;
        String str2;
        float f3;
        int i5;
        String str3;
        float f4;
        si3 si3Var2;
        float f5;
        si3 si3Var3;
        String str4;
        int ceil;
        int i6;
        StaticLayout staticLayout;
        float f6;
        boolean z3;
        ic9 ic9Var3;
        float f7;
        float f8;
        ule uleVar2;
        float f9;
        yi3 yi3Var;
        int i7;
        ule uleVar3;
        si3 si3Var4;
        ub ubVar2;
        ?? r12;
        float f10;
        int i8;
        boolean z4;
        int i9;
        boolean z5;
        ImageReceiver imageReceiver;
        boolean z6;
        r92 r92Var;
        yi3 yi3Var2;
        float f11;
        int i10;
        Canvas canvas2;
        boolean z7;
        float f12;
        boolean z8;
        boolean z9;
        TLRPC.TL_forumTopic tL_forumTopic;
        bxb bxbVar;
        k2d k2dVar;
        um0 um0Var;
        TLRPC.TL_forumTopic tL_forumTopic2;
        n89 n89Var;
        vi3 vi3Var;
        float f13;
        float f14;
        int i11;
        int i12;
        float f15;
        int i13;
        boolean z10;
        vi3 vi3Var2;
        int i14;
        RectF rectF;
        ule uleVar4;
        vi3 vi3Var3;
        float f16;
        boolean z11;
        byte b;
        yi3 yi3Var3;
        boolean z12;
        float f17;
        zia ziaVar;
        int i15;
        float M;
        float f18;
        byte b2;
        boolean z13;
        boolean z14;
        boolean z15;
        StaticLayout staticLayout2;
        int i16;
        float f19;
        float z16;
        StaticLayout staticLayout3;
        int i17;
        xbb s0;
        float z17;
        int i18;
        ti3 ti3Var;
        an3 an3Var;
        ul3 ul3Var;
        TLRPC.TL_forumTopic tL_forumTopic3;
        n89 n89Var2;
        TLRPC.TL_forumTopic tL_forumTopic4;
        Canvas canvas3 = canvas;
        if ((this.K0 == 0 && this.J0 == null) || !this.C0) {
            return;
        }
        boolean z18 = this.f;
        ub ubVar3 = this.q4;
        if (z18 && ((this.M0 != 0 || (this.S && (tL_forumTopic4 = this.Q) != null && tL_forumTopic4.id == 1)) && (n89Var2 = this.i2) != null && n89Var2.C == 0.0f && this.z1 == 0.0f)) {
            canvas3.save();
            canvas3.translate(0.0f, (-this.I3) - this.h);
            canvas3.clipRect(0.0f, (1.0f - this.i2.J) * getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
            this.i2.c(canvas3, false);
            canvas3.restore();
            ubVar3.setVisibility(4);
            return;
        }
        boolean z19 = z18 && (this.M0 != 0 || (this.S && (tL_forumTopic3 = this.Q) != null && tL_forumTopic3.id == 1)) && this.i2 != null && this.z1 == 0.0f && (an3Var = this.H4) != null && an3Var.F3() && ((ul3Var = an3Var.K3) == null || !ul3Var.c());
        n89 n89Var3 = this.i2;
        float f20 = n89Var3 != null ? n89Var3.J : 1.0f;
        if (z19) {
            canvas3.save();
            canvas3.clipRect(0.0f, (1.0f - f20) * getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        }
        if (this.w1 != 0.0f && Build.VERSION.SDK_INT != 24) {
            canvas3.save();
            canvas3.clipRect(0.0f, this.x1 * this.w1, getMeasuredWidth(), getMeasuredHeight() - ((int) (this.y1 * this.w1)));
        }
        float f21 = this.z1;
        si3 si3Var5 = this.h2;
        ule uleVar5 = this.N4;
        if (f21 == 0.0f && this.r1 == 0.0f) {
            ic9 ic9Var4 = this.B1;
            if (ic9Var4 != null) {
                ic9Var4.stop();
                this.B1.P(true, 0.0f);
                this.B1.setCallback(null);
                this.B1 = null;
                this.C1 = false;
            }
            f = 1.0f;
            uleVar = uleVar5;
            z2 = z18;
            ubVar = ubVar3;
            f6 = 2.0f;
            si3Var3 = si3Var5;
        } else {
            canvas3.save();
            canvas3.translate(0.0f, -this.I3);
            if (this.O1) {
                u0 = yle.u0(this.P1, uleVar5);
                u02 = yle.u0(this.Q1, uleVar5);
                String str5 = this.R1;
                f = 1.0f;
                i = this.S1;
                L0 = fj6.M0(i, str5);
                z = false;
                ic9Var = this.T1;
                this.B1 = ic9Var;
            } else {
                f = 1.0f;
                z = false;
                if (this.M0 != 0) {
                    if (this.p1) {
                        u0 = yle.u0(yle.X8, uleVar5);
                        u02 = yle.u0(yle.W8, uleVar5);
                        i = 2131743298;
                        L0 = fj6.L0(2131743298);
                        ic9Var = yle.w1;
                        this.B1 = ic9Var;
                    } else {
                        u0 = yle.u0(yle.W8, uleVar5);
                        u02 = yle.u0(yle.X8, uleVar5);
                        i = 2131748958;
                        L0 = fj6.L0(2131748958);
                        ic9Var = yle.v1;
                        this.B1 = ic9Var;
                    }
                } else if (this.T2) {
                    u0 = yle.u0(yle.W8, uleVar5);
                    u02 = yle.u0(yle.X8, uleVar5);
                    i = 2131746130;
                    L0 = fj6.L0(2131746130);
                    ic9Var = yle.x1;
                    this.B1 = ic9Var;
                } else if (this.n1 == 0) {
                    u0 = yle.u0(yle.W8, uleVar5);
                    u02 = yle.u0(yle.X8, uleVar5);
                    if (qe2.Y(this.k2)) {
                        String L02 = fj6.L0(2131743719);
                        u0 = yle.u0(yle.S5, uleVar5);
                        ic9 ic9Var5 = yle.I1;
                        this.B1 = ic9Var5;
                        str = L02;
                        ic9Var2 = ic9Var5;
                        i2 = 2131743719;
                        i3 = u0;
                        if (this.w || (ic9Var3 = this.r) == null) {
                            this.r = ic9Var2;
                            this.s = i2;
                        } else {
                            this.B1 = ic9Var3;
                            i2 = this.s;
                        }
                        if (!this.C1 && Math.abs(this.z1) > nm.M(43.0f)) {
                            this.C1 = true;
                            this.B1.P(true, 0.0f);
                            this.B1.setCallback(this);
                            this.B1.start();
                        }
                        float measuredWidth = getMeasuredWidth() + this.z1;
                        if (this.E1 >= f) {
                            yle.s0.setColor(u0);
                            uleVar = uleVar5;
                            z2 = z18;
                            ubVar = ubVar3;
                            si3Var = si3Var5;
                            str2 = "Arrow";
                            f2 = 0.0f;
                            f3 = measuredWidth;
                            i4 = i2;
                            canvas3.drawRect(measuredWidth - nm.M(8.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight(), yle.s0);
                            if (this.E1 == 0.0f) {
                                if (yle.y1) {
                                    yle.t1.M(yle.F0(yle.W8), str2);
                                    yle.y1 = z;
                                }
                                if (yle.z1) {
                                    ic9 ic9Var6 = yle.x1;
                                    ic9Var6.d0 = true;
                                    int i19 = yle.W8;
                                    ic9Var6.M(yle.F0(i19), "Line 1");
                                    yle.x1.M(yle.F0(i19), "Line 2");
                                    yle.x1.M(yle.F0(i19), "Line 3");
                                    yle.x1.j();
                                    yle.z1 = z;
                                }
                            }
                        } else {
                            f2 = 0.0f;
                            i4 = i2;
                            uleVar = uleVar5;
                            z2 = z18;
                            ubVar = ubVar3;
                            si3Var = si3Var5;
                            str2 = "Arrow";
                            f3 = measuredWidth;
                        }
                        int measuredWidth2 = (getMeasuredWidth() - nm.M(43.0f)) - (this.B1.getIntrinsicWidth() / 2);
                        int E = nu8.E(52.0f, getMeasuredHeight(), 2);
                        int intrinsicWidth = (this.B1.getIntrinsicWidth() / 2) + measuredWidth2;
                        int intrinsicHeight = (this.B1.getIntrinsicHeight() / 2) + E;
                        if (this.E1 <= f2) {
                            canvas3.save();
                            i5 = i4;
                            str3 = str;
                            f4 = f3;
                            canvas3.clipRect(f3 - nm.M(8.0f), f2, getMeasuredWidth(), getMeasuredHeight());
                            yle.s0.setColor(i3);
                            si3Var2 = si3Var;
                            canvas3.drawCircle(intrinsicWidth, intrinsicHeight, nm.G.getInterpolation(this.E1) * ((float) Math.sqrt(((intrinsicHeight - getMeasuredHeight()) * (intrinsicHeight - getMeasuredHeight())) + (intrinsicWidth * intrinsicWidth))), yle.s0);
                            canvas3.restore();
                            if (yle.y1) {
                                z3 = true;
                            } else {
                                yle.t1.M(yle.F0(yle.X8), str2);
                                z3 = true;
                                yle.y1 = true;
                            }
                            if (!yle.z1) {
                                ic9 ic9Var7 = yle.x1;
                                ic9Var7.d0 = z3;
                                int i20 = yle.X8;
                                ic9Var7.M(yle.F0(i20), "Line 1");
                                yle.x1.M(yle.F0(i20), "Line 2");
                                yle.x1.M(yle.F0(i20), "Line 3");
                                yle.x1.j();
                                yle.z1 = true;
                            }
                        } else {
                            i5 = i4;
                            str3 = str;
                            f4 = f3;
                            si3Var2 = si3Var;
                        }
                        canvas3.save();
                        canvas3.translate(measuredWidth2, E);
                        f5 = this.F1;
                        if (f5 != 0.0f || f5 == f) {
                            si3Var3 = si3Var2;
                        } else {
                            si3Var3 = si3Var2;
                            float interpolation = si3Var3.getInterpolation(f5) + f;
                            canvas3.scale(interpolation, interpolation, this.B1.getIntrinsicWidth() / 2, this.B1.getIntrinsicHeight() / 2);
                        }
                        boolean z20 = z;
                        hh0.r(z20 ? 1 : 0, z20 ? 1 : 0, this.B1);
                        this.B1.draw(canvas3);
                        canvas3.restore();
                        canvas3.clipRect(f4, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        str4 = str3;
                        ceil = (int) Math.ceil(yle.J0.measureText(str4));
                        i6 = i5;
                        if (this.J4 == i6 || this.K4 != getMeasuredWidth()) {
                            this.J4 = i6;
                            this.K4 = getMeasuredWidth();
                            TextPaint textPaint = yle.K0;
                            int min = Math.min(nm.M(80.0f), ceil);
                            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                            staticLayout = new StaticLayout(str4, textPaint, min, alignment, 1.0f, 0.0f, false);
                            this.I4 = staticLayout;
                            if (staticLayout.getLineCount() > 1) {
                                this.I4 = new StaticLayout(str4, yle.L0, Math.min(nm.M(82.0f), ceil), alignment, 1.0f, 0.0f, false);
                            }
                        }
                        if (this.I4 == null) {
                            canvas3.save();
                            f6 = 2.0f;
                            canvas3.translate((getMeasuredWidth() - nm.M(43.0f)) - (this.I4.getWidth() / 2.0f), nm.M(36.0f) + E + (this.I4.getLineCount() > 1 ? -nm.M(4.0f) : 0.0f));
                            this.I4.draw(canvas3);
                            canvas3.restore();
                        } else {
                            f6 = 2.0f;
                        }
                        canvas3.restore();
                    } else {
                        int i21 = this.I0;
                        if (apa.m(i21) == 3) {
                            if (this.c1) {
                                i = 2131743718;
                                L0 = fj6.L0(2131743718);
                                ic9Var = yle.G1;
                                this.B1 = ic9Var;
                            } else {
                                i = 2131743736;
                                L0 = fj6.L0(2131743736);
                                ic9Var = yle.F1;
                                this.B1 = ic9Var;
                            }
                        } else if (apa.m(i21) == 4) {
                            i = 2131743739;
                            L0 = fj6.L0(2131743739);
                            u0 = yle.u0(yle.S5, uleVar5);
                            ic9Var = yle.H1;
                            this.B1 = ic9Var;
                        } else if (apa.m(i21) == 1) {
                            if (this.V0 > 0 || this.W0) {
                                i = 2131743738;
                                L0 = fj6.L0(2131743738);
                                ic9Var = yle.J1;
                                this.B1 = ic9Var;
                            } else {
                                i = 2131743737;
                                L0 = fj6.L0(2131743737);
                                ic9Var = yle.K1;
                                this.B1 = ic9Var;
                            }
                        } else if (apa.m(i21) != 0) {
                            i = 2131754125;
                            L0 = fj6.L0(2131754125);
                            ic9Var = yle.t1;
                            this.B1 = ic9Var;
                        } else if (getIsPinned()) {
                            i = 2131743717;
                            L0 = fj6.L0(2131743717);
                            ic9Var = yle.M1;
                            this.B1 = ic9Var;
                        } else {
                            i = 2131743735;
                            L0 = fj6.L0(2131743735);
                            ic9Var = yle.L1;
                            this.B1 = ic9Var;
                        }
                    }
                } else {
                    u0 = yle.u0(yle.X8, uleVar5);
                    u02 = yle.u0(yle.W8, uleVar5);
                    i = 2131743330;
                    L0 = fj6.L0(2131743330);
                    ic9Var = yle.u1;
                    this.B1 = ic9Var;
                }
            }
            int i22 = i;
            i3 = u02;
            i2 = i22;
            ic9 ic9Var8 = ic9Var;
            str = L0;
            ic9Var2 = ic9Var8;
            if (this.w) {
            }
            this.r = ic9Var2;
            this.s = i2;
            if (!this.C1) {
                this.C1 = true;
                this.B1.P(true, 0.0f);
                this.B1.setCallback(this);
                this.B1.start();
            }
            float measuredWidth3 = getMeasuredWidth() + this.z1;
            if (this.E1 >= f) {
            }
            int measuredWidth22 = (getMeasuredWidth() - nm.M(43.0f)) - (this.B1.getIntrinsicWidth() / 2);
            int E2 = nu8.E(52.0f, getMeasuredHeight(), 2);
            int intrinsicWidth2 = (this.B1.getIntrinsicWidth() / 2) + measuredWidth22;
            int intrinsicHeight2 = (this.B1.getIntrinsicHeight() / 2) + E2;
            if (this.E1 <= f2) {
            }
            canvas3.save();
            canvas3.translate(measuredWidth22, E2);
            f5 = this.F1;
            if (f5 != 0.0f) {
            }
            si3Var3 = si3Var2;
            boolean z202 = z;
            hh0.r(z202 ? 1 : 0, z202 ? 1 : 0, this.B1);
            this.B1.draw(canvas3);
            canvas3.restore();
            canvas3.clipRect(f4, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            str4 = str3;
            ceil = (int) Math.ceil(yle.J0.measureText(str4));
            i6 = i5;
            if (this.J4 == i6) {
            }
            this.J4 = i6;
            this.K4 = getMeasuredWidth();
            TextPaint textPaint2 = yle.K0;
            int min2 = Math.min(nm.M(80.0f), ceil);
            Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
            staticLayout = new StaticLayout(str4, textPaint2, min2, alignment2, 1.0f, 0.0f, false);
            this.I4 = staticLayout;
            if (staticLayout.getLineCount() > 1) {
            }
            if (this.I4 == null) {
            }
            canvas3.restore();
        }
        if (this.z1 != 0.0f) {
            canvas3.save();
            canvas3.translate(this.z1, 0.0f);
            f7 = 0.0f + this.z1;
        } else {
            f7 = 0.0f;
        }
        float M2 = nm.M(8.0f) * this.r1;
        boolean z21 = this.u4;
        RectF rectF2 = this.v4;
        if (z21) {
            f8 = 0.0f;
            rectF2.set(0.0f, 0.0f, getMeasuredWidth(), nm.Y1(this.l0, getMeasuredHeight(), getCollapsedHeight()));
            rectF2.offset(0.0f, (-this.I3) + this.F0);
            canvas3.drawRoundRect(rectF2, M2, M2, yle.r0);
        } else {
            f8 = 0.0f;
        }
        canvas3.save();
        canvas3.translate(f8, (-this.h) * this.l0);
        if (this.M0 == 0 || (apa.m1 && this.G1 == f8)) {
            uleVar2 = uleVar;
            if (getIsPinned() || this.D3) {
                yle.s0.setColor(yle.u0(yle.m9, uleVar2));
                yle.s0.setAlpha((int) ((1.0f - this.l0) * r3.getAlpha()));
            }
        } else {
            uleVar2 = uleVar;
            float f22 = f;
            yle.s0.setColor(nm.U0(this.G1, f22, 0, yle.u0(yle.m9, uleVar2)));
            yle.s0.setAlpha((int) ((f22 - this.l0) * r3.getAlpha()));
        }
        canvas3.restore();
        vi3 vi3Var4 = this.M4;
        vi3Var4.b();
        if (this.F0 != 0.0f) {
            canvas3.save();
            canvas3.translate(0.0f, this.F0);
            f9 = this.F0 + 0.0f;
        } else {
            f9 = 0.0f;
        }
        float f23 = this.l0;
        if (f23 != 1.0f) {
            int i23 = -1;
            if (f23 != 0.0f) {
                float i24 = Utilities.i(f23 / 0.4f, 1.0f, 0.0f);
                if (apa.o() >= 2) {
                    vi3Var = vi3Var4;
                    f14 = 1.0f;
                    f13 = f6;
                    i12 = -1;
                    i23 = canvas3.saveLayerAlpha(y69.d(1.0f, i24, nm.M(8.0f), nm.M(iw9.getRightPaddingSize() + 1)), 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) ((1.0f - this.l0) * 255.0f), 31);
                    i11 = 1;
                } else {
                    vi3Var = vi3Var4;
                    f13 = f6;
                    i12 = -1;
                    f14 = 1.0f;
                    int save = canvas3.save();
                    i11 = 1;
                    canvas3.clipRect(y69.d(1.0f, i24, nm.M(8.0f), nm.M(iw9.getRightPaddingSize() + 1)), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    i23 = save;
                }
                canvas3.translate((-(getMeasuredWidth() - nm.M(74.0f))) * 0.7f * this.l0, 0.0f);
                f7 += (-(getMeasuredWidth() - nm.M(74.0f))) * 0.7f * this.l0;
            } else {
                vi3Var = vi3Var4;
                f13 = f6;
                f14 = 1.0f;
                i11 = 1;
                i12 = -1;
            }
            float f24 = f7;
            if (this.z1 != 0.0f || this.r1 != 0.0f) {
                canvas3.save();
                yle.s0.setColor(yle.u0(yle.X5, uleVar2));
                rectF2.set(getMeasuredWidth() - nm.M(64.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rectF2.offset(0.0f, -this.I3);
                canvas3.drawRoundRect(rectF2, M2, M2, yle.s0);
                if (this.u4) {
                    canvas3.drawRoundRect(rectF2, M2, M2, yle.r0);
                }
                if (this.M0 != 0 && (!apa.m1 || this.G1 != 0.0f)) {
                    yle.s0.setColor(nm.U0(this.G1, f14, 0, yle.u0(yle.m9, uleVar2)));
                    yle.s0.setAlpha((int) ((f14 - this.l0) * r0.getAlpha()));
                } else if (getIsPinned() || this.D3) {
                    yle.s0.setColor(yle.u0(yle.m9, uleVar2));
                    yle.s0.setAlpha((int) ((f14 - this.l0) * r0.getAlpha()));
                }
                canvas3.restore();
            }
            float f25 = this.z1;
            float f26 = this.r1;
            if (f25 != 0.0f) {
                if (f26 < f14) {
                    float f27 = f26 + 0.10666667f;
                    this.r1 = f27;
                    if (f27 > f14) {
                        this.r1 = f14;
                    }
                    i9 = i11;
                }
                i9 = 0;
            } else {
                if (f26 > 0.0f) {
                    float f28 = f26 - 0.10666667f;
                    this.r1 = f28;
                    if (f28 < 0.0f) {
                        this.r1 = 0.0f;
                    }
                    i9 = i11;
                }
                i9 = 0;
            }
            if (this.K2) {
                hh0.r(this.N2, this.O2, yle.X0);
                yle.X0.draw(canvas3);
            }
            boolean z22 = this.v2;
            int M3 = nm.M((z22 || apa.l1) ? 10.0f : 14.0f);
            if (((!z22 && !apa.l1) || X()) && R()) {
                M3 -= nm.M(X() ? 8.0f : 9.0f);
            }
            if (this.D2 != null) {
                if (!this.H2 || this.E2) {
                    f15 = 24.0f;
                    i13 = i23;
                } else {
                    if (this.G2 && this.I2 == null) {
                        Paint paint = new Paint();
                        this.I2 = paint;
                        paint.setShader(new LinearGradient(0.0f, 0.0f, nm.M(24.0f), 0.0f, new int[]{i12, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        this.I2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    } else if (this.J2 == null) {
                        Paint paint2 = new Paint();
                        this.J2 = paint2;
                        paint2.setShader(new LinearGradient(0.0f, 0.0f, nm.M(24.0f), 0.0f, new int[]{0, i12}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        this.J2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    f15 = 24.0f;
                    i13 = i23;
                    canvas3.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ex7.d4, 31);
                    int i25 = this.B2;
                    canvas3.clipRect(i25, 0, this.C2 + i25, getMeasuredHeight());
                }
                if (this.M0 != 0) {
                    TextPaint textPaint3 = yle.y0[this.H0 ? 1 : 0];
                    int u03 = yle.u0(yle.S8, uleVar2);
                    textPaint3.linkColor = u03;
                    textPaint3.setColor(u03);
                } else if (this.l2 != null || ((ti3Var = this.J0) != null && ti3Var.g == 2)) {
                    TextPaint textPaint4 = yle.y0[this.H0 ? 1 : 0];
                    int u04 = yle.u0(yle.T8, uleVar2);
                    textPaint4.linkColor = u04;
                    textPaint4.setColor(u04);
                } else {
                    TextPaint textPaint5 = yle.y0[this.H0 ? 1 : 0];
                    int u05 = yle.u0(yle.R8, uleVar2);
                    textPaint5.linkColor = u05;
                    textPaint5.setColor(u05);
                }
                canvas3.save();
                canvas3.translate(this.B2 + this.F2, M3);
                this.D2.draw(canvas3);
                StaticLayout staticLayout4 = this.D2;
                z10 = z22;
                vi3Var2 = vi3Var;
                i14 = i11;
                nn.drawAnimatedEmojis(canvas3, staticLayout4, this.t3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, P(0, staticLayout4.getPaint().getColor()));
                canvas3.restore();
                if (this.H2 && !this.E2) {
                    canvas3.save();
                    boolean z23 = this.G2;
                    int i26 = this.B2;
                    if (z23) {
                        canvas3.translate(i26, 0.0f);
                        canvas3.drawRect(0.0f, 0.0f, nm.M(f15), getMeasuredHeight(), this.I2);
                    } else {
                        canvas3.translate((i26 + this.C2) - nm.M(f15), 0.0f);
                        canvas3.drawRect(0.0f, 0.0f, nm.M(f15), getMeasuredHeight(), this.J2);
                    }
                    canvas3.restore();
                    canvas3.restore();
                }
            } else {
                f15 = 24.0f;
                i13 = i23;
                z10 = z22;
                vi3Var2 = vi3Var;
                i14 = i11;
            }
            if (this.R2 != null && this.M0 == 0) {
                canvas3.save();
                canvas3.translate(this.P2, this.Q2);
                TextPaint timeTextPaint = getTimeTextPaint();
                if (getIsPinned()) {
                    canvas3.translate(nm.M(20.0f), 0.0f);
                    float height = (this.R2.getHeight() / f13) - nm.M(8.5f);
                    float f29 = -nm.M(20.0f);
                    float M4 = nm.M(6.0f) + this.R2.getWidth();
                    Drawable drawable = (!this.K3 || S()) ? yle.i1 : yle.j1;
                    int M5 = (int) (((nm.M(17.0f) - drawable.getIntrinsicHeight()) / f13) + height);
                    int M6 = nm.M(4.0f) + ((int) f29);
                    drawable.setBounds(M6, M5, drawable.getIntrinsicWidth() + M6, drawable.getIntrinsicHeight() + M5);
                    int alpha = timeTextPaint.getAlpha();
                    timeTextPaint.setAlpha(27);
                    canvas3.drawRoundRect(f29, height, M4, height + nm.M(17.0f), nm.M(8.5f), nm.M(8.5f), timeTextPaint);
                    timeTextPaint.setAlpha(alpha);
                    drawable.draw(canvas3);
                }
                int color = this.R2.getPaint().getColor();
                int color2 = (timeTextPaint != yle.F0 || uleVar2 == null) ? timeTextPaint.getColor() : yle.u0(yle.k9, uleVar2);
                int i27 = color != color2 ? i14 : 0;
                if (i27 != 0) {
                    this.R2.getPaint().setColor(color2);
                }
                this.R2.draw(canvas3);
                if (i27 != 0) {
                    this.R2.getPaint().setColor(color);
                }
                canvas3.restore();
            }
            if (K()) {
                yle.Y0.setBounds(this.S2, ((this.R2.getHeight() - yle.Y0.getIntrinsicHeight()) / 2) + this.Q2, yle.Y0.getIntrinsicWidth() + this.S2, yle.Y0.getIntrinsicHeight() + ((this.R2.getHeight() - yle.Y0.getIntrinsicHeight()) / 2) + this.Q2);
                yle.Y0.draw(canvas3);
            }
            if (this.w3 != null && !X()) {
                if (this.M0 != 0) {
                    TextPaint textPaint6 = yle.D0;
                    int u06 = yle.u0(yle.h9, uleVar2);
                    textPaint6.linkColor = u06;
                    textPaint6.setColor(u06);
                } else if (this.p2 != null) {
                    TextPaint textPaint7 = yle.D0;
                    int u07 = yle.u0(yle.d9, uleVar2);
                    textPaint7.linkColor = u07;
                    textPaint7.setColor(u07);
                } else {
                    TextPaint textPaint8 = yle.D0;
                    int u08 = yle.u0(yle.g9, uleVar2);
                    textPaint8.linkColor = u08;
                    textPaint8.setColor(u08);
                }
                canvas3.save();
                canvas3.translate(this.v3, this.u3);
                try {
                    this.w3.draw(canvas3);
                    StaticLayout staticLayout5 = this.w3;
                    nn.drawAnimatedEmojis(canvas3, staticLayout5, this.r3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, P(i14, staticLayout5.getPaint().getColor()));
                } catch (Exception e) {
                    ug4.f(e);
                }
                canvas3.restore();
            }
            if (this.i3 != null) {
                if (this.M0 == 0) {
                    TextPaint textPaint9 = yle.C0[this.H0 ? 1 : 0];
                    int u09 = yle.u0(yle.a9, uleVar2);
                    textPaint9.linkColor = u09;
                    textPaint9.setColor(u09);
                } else if (this.k2 != null) {
                    TextPaint textPaint10 = yle.C0[this.H0 ? 1 : 0];
                    int u010 = yle.u0(yle.f9, uleVar2);
                    textPaint10.linkColor = u010;
                    textPaint10.setColor(u010);
                } else {
                    TextPaint textPaint11 = yle.C0[this.H0 ? 1 : 0];
                    int u011 = yle.u0(yle.b9, uleVar2);
                    textPaint11.linkColor = u011;
                    textPaint11.setColor(u011);
                }
                float M7 = nm.M(14.0f);
                vi3 vi3Var5 = vi3Var2;
                boolean z24 = vi3Var5.m;
                int i28 = this.e3;
                float f30 = vi3Var5.l;
                float f31 = z24 ? i28 - (f30 * M7) : i28 + (f30 * M7);
                if (((!z10 && !apa.l1) || X()) && R()) {
                    f31 -= nm.M(X() ? 10.0f : 11.0f);
                }
                if (vi3Var5.l != 1.0f) {
                    canvas3.save();
                    canvas3.translate(this.f3, f31);
                    int alpha2 = this.i3.getPaint().getAlpha();
                    this.i3.getPaint().setAlpha((int) ((1.0f - vi3Var5.l) * alpha2));
                    ArrayList arrayList = this.n3;
                    if (arrayList.isEmpty()) {
                        f19 = M7;
                        rectF = rectF2;
                        uleVar4 = uleVar2;
                        si3Var4 = si3Var3;
                        vi3Var3 = vi3Var5;
                        i18 = alpha2;
                        f16 = 1.0f;
                        this.i3.draw(canvas3);
                        StaticLayout staticLayout6 = this.i3;
                        nn.drawAnimatedEmojis(canvas3, staticLayout6, this.q3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, P(2, staticLayout6.getPaint().getColor()));
                    } else {
                        try {
                            canvas3.save();
                            kza.d(canvas3, arrayList);
                            this.i3.draw(canvas3);
                            try {
                                StaticLayout staticLayout7 = this.i3;
                                try {
                                    si3Var4 = si3Var3;
                                    i18 = alpha2;
                                    f19 = M7;
                                    uleVar4 = uleVar2;
                                    f16 = 1.0f;
                                    rectF = rectF2;
                                    vi3Var3 = vi3Var5;
                                } catch (Exception e2) {
                                    e = e2;
                                    f19 = M7;
                                    rectF = rectF2;
                                    uleVar4 = uleVar2;
                                    si3Var4 = si3Var3;
                                    vi3Var3 = vi3Var5;
                                    i18 = alpha2;
                                    f16 = 1.0f;
                                    ug4.f(e);
                                    this.i3.getPaint().setAlpha(i18);
                                    canvas3.restore();
                                    canvas3.save();
                                    boolean z25 = vi3Var3.m;
                                    int i29 = this.e3;
                                    float f32 = vi3Var3.l;
                                    if (!z25) {
                                    }
                                    if (!z10) {
                                        z16 -= nm.M(X() ? 10.0f : 11.0f);
                                        canvas3.translate(this.h3, z16);
                                        staticLayout3 = this.j3;
                                        if (staticLayout3 != null) {
                                            int alpha3 = staticLayout3.getPaint().getAlpha();
                                            this.j3.getPaint().setAlpha((int) (alpha3 * vi3Var3.l));
                                            this.j3.draw(canvas3);
                                            this.j3.getPaint().setAlpha(alpha3);
                                        }
                                        canvas3.restore();
                                        if (this.j3 != null) {
                                            canvas3.save();
                                            s0.b(so2.p(yle.t0(yle.j9), (int) (Color.alpha(r4) * vi3Var3.l)));
                                            boolean z26 = vi3Var3.m;
                                            int i30 = this.e3;
                                            float f33 = vi3Var3.l;
                                            if (!z26) {
                                            }
                                            if (!z10) {
                                                z17 -= nm.M(X() ? 10.0f : 11.0f);
                                                if (i17 != 1) {
                                                }
                                                canvas3.translate(this.G4, z17 + (i17 == 1 ? nm.M(f16) : 0));
                                                s0.draw(canvas3);
                                                invalidate();
                                                canvas3.restore();
                                            }
                                            z17 -= nm.M(X() ? 10.0f : 11.0f);
                                            if (i17 != 1) {
                                            }
                                            canvas3.translate(this.G4, z17 + (i17 == 1 ? nm.M(f16) : 0));
                                            s0.draw(canvas3);
                                            invalidate();
                                            canvas3.restore();
                                        }
                                        if (this.l3 != null) {
                                        }
                                        if (this.M0 != 0) {
                                        }
                                        float f34 = 12.5f;
                                        if (yi3Var3.o4) {
                                        }
                                        uleVar3 = uleVar4;
                                        if (yi3Var3.e1) {
                                        }
                                        if (yi3Var3.m1 != 2) {
                                        }
                                        i7 = 17;
                                        if (yi3Var3.n4) {
                                        }
                                        z4 = z11 ? 1 : 0;
                                        if (!yi3Var3.C3) {
                                        }
                                        if (!fj6.a0) {
                                        }
                                        yle.W0.setAlpha((int) (yi3Var3.B3 * 255.0f));
                                        hh0.r(yi3Var3.H3, yi3Var3.G3, yle.W0);
                                        yle.W0.draw(canvas3);
                                        float f35 = yi3Var3.W3.e;
                                        if (yi3Var3.x3) {
                                        }
                                        yi3Var = yi3Var3;
                                        f10 = f16;
                                        if (yi3Var.L3) {
                                        }
                                        if (yi3Var.U1 > 0) {
                                        }
                                        ziaVar = yi3Var.w0;
                                        if (ziaVar != null) {
                                        }
                                        i15 = i13;
                                        r12 = z11;
                                        if (i15 != -1) {
                                        }
                                        z5 = yi3Var.f2;
                                        imageReceiver = yi3Var.c2;
                                        if (z5) {
                                        }
                                        z6 = yi3Var.x;
                                        r92Var = yi3Var.x0;
                                        if (z6) {
                                        }
                                        if (yi3Var.f2) {
                                        }
                                        if (imageReceiver.U0) {
                                        }
                                        if (yi3Var.l0 > 0.0f) {
                                        }
                                        yi3Var2 = yi3Var;
                                        if (yi3Var2.F0 != 0.0f) {
                                        }
                                        if (yi3Var2.z1 != 0.0f) {
                                        }
                                        if (z2) {
                                        }
                                        if (yi3Var2.w2) {
                                        }
                                        f11 = 0.0f;
                                        i10 = 1;
                                        if (yi3Var2.w1 != f11) {
                                        }
                                        canvas2 = canvas;
                                        if (z19) {
                                        }
                                        z7 = yi3Var2.C3;
                                        if (!z7) {
                                        }
                                        float f36 = yi3Var2.B3;
                                        if (z7) {
                                        }
                                    }
                                    z16 -= nm.M(X() ? 10.0f : 11.0f);
                                    canvas3.translate(this.h3, z16);
                                    staticLayout3 = this.j3;
                                    if (staticLayout3 != null) {
                                    }
                                    canvas3.restore();
                                    if (this.j3 != null) {
                                    }
                                    if (this.l3 != null) {
                                    }
                                    if (this.M0 != 0) {
                                    }
                                    float f342 = 12.5f;
                                    if (yi3Var3.o4) {
                                    }
                                    uleVar3 = uleVar4;
                                    if (yi3Var3.e1) {
                                    }
                                    if (yi3Var3.m1 != 2) {
                                    }
                                    i7 = 17;
                                    if (yi3Var3.n4) {
                                    }
                                    z4 = z11 ? 1 : 0;
                                    if (!yi3Var3.C3) {
                                    }
                                    if (!fj6.a0) {
                                    }
                                    yle.W0.setAlpha((int) (yi3Var3.B3 * 255.0f));
                                    hh0.r(yi3Var3.H3, yi3Var3.G3, yle.W0);
                                    yle.W0.draw(canvas3);
                                    float f352 = yi3Var3.W3.e;
                                    if (yi3Var3.x3) {
                                    }
                                    yi3Var = yi3Var3;
                                    f10 = f16;
                                    if (yi3Var.L3) {
                                    }
                                    if (yi3Var.U1 > 0) {
                                    }
                                    ziaVar = yi3Var.w0;
                                    if (ziaVar != null) {
                                    }
                                    i15 = i13;
                                    r12 = z11;
                                    if (i15 != -1) {
                                    }
                                    z5 = yi3Var.f2;
                                    imageReceiver = yi3Var.c2;
                                    if (z5) {
                                    }
                                    z6 = yi3Var.x;
                                    r92Var = yi3Var.x0;
                                    if (z6) {
                                    }
                                    if (yi3Var.f2) {
                                    }
                                    if (imageReceiver.U0) {
                                    }
                                    if (yi3Var.l0 > 0.0f) {
                                    }
                                    yi3Var2 = yi3Var;
                                    if (yi3Var2.F0 != 0.0f) {
                                    }
                                    if (yi3Var2.z1 != 0.0f) {
                                    }
                                    if (z2) {
                                    }
                                    if (yi3Var2.w2) {
                                    }
                                    f11 = 0.0f;
                                    i10 = 1;
                                    if (yi3Var2.w1 != f11) {
                                    }
                                    canvas2 = canvas;
                                    if (z19) {
                                    }
                                    z7 = yi3Var2.C3;
                                    if (!z7) {
                                    }
                                    float f362 = yi3Var2.B3;
                                    if (z7) {
                                    }
                                }
                                try {
                                    nn.drawAnimatedEmojis(canvas3, staticLayout7, this.q3, -0.075f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, P(2, staticLayout7.getPaint().getColor()));
                                    canvas3.restore();
                                    for (int i31 = 0; i31 < arrayList.size(); i31++) {
                                        kza kzaVar = (kza) arrayList.get(i31);
                                        kzaVar.h(this.i3.getPaint().getColor());
                                        kzaVar.draw(canvas3);
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    ug4.f(e);
                                    this.i3.getPaint().setAlpha(i18);
                                    canvas3.restore();
                                    canvas3.save();
                                    boolean z252 = vi3Var3.m;
                                    int i292 = this.e3;
                                    float f322 = vi3Var3.l;
                                    if (!z252) {
                                    }
                                    if (!z10) {
                                    }
                                    z16 -= nm.M(X() ? 10.0f : 11.0f);
                                    canvas3.translate(this.h3, z16);
                                    staticLayout3 = this.j3;
                                    if (staticLayout3 != null) {
                                    }
                                    canvas3.restore();
                                    if (this.j3 != null) {
                                    }
                                    if (this.l3 != null) {
                                    }
                                    if (this.M0 != 0) {
                                    }
                                    float f3422 = 12.5f;
                                    if (yi3Var3.o4) {
                                    }
                                    uleVar3 = uleVar4;
                                    if (yi3Var3.e1) {
                                    }
                                    if (yi3Var3.m1 != 2) {
                                    }
                                    i7 = 17;
                                    if (yi3Var3.n4) {
                                    }
                                    z4 = z11 ? 1 : 0;
                                    if (!yi3Var3.C3) {
                                    }
                                    if (!fj6.a0) {
                                    }
                                    yle.W0.setAlpha((int) (yi3Var3.B3 * 255.0f));
                                    hh0.r(yi3Var3.H3, yi3Var3.G3, yle.W0);
                                    yle.W0.draw(canvas3);
                                    float f3522 = yi3Var3.W3.e;
                                    if (yi3Var3.x3) {
                                    }
                                    yi3Var = yi3Var3;
                                    f10 = f16;
                                    if (yi3Var.L3) {
                                    }
                                    if (yi3Var.U1 > 0) {
                                    }
                                    ziaVar = yi3Var.w0;
                                    if (ziaVar != null) {
                                    }
                                    i15 = i13;
                                    r12 = z11;
                                    if (i15 != -1) {
                                    }
                                    z5 = yi3Var.f2;
                                    imageReceiver = yi3Var.c2;
                                    if (z5) {
                                    }
                                    z6 = yi3Var.x;
                                    r92Var = yi3Var.x0;
                                    if (z6) {
                                    }
                                    if (yi3Var.f2) {
                                    }
                                    if (imageReceiver.U0) {
                                    }
                                    if (yi3Var.l0 > 0.0f) {
                                    }
                                    yi3Var2 = yi3Var;
                                    if (yi3Var2.F0 != 0.0f) {
                                    }
                                    if (yi3Var2.z1 != 0.0f) {
                                    }
                                    if (z2) {
                                    }
                                    if (yi3Var2.w2) {
                                    }
                                    f11 = 0.0f;
                                    i10 = 1;
                                    if (yi3Var2.w1 != f11) {
                                    }
                                    canvas2 = canvas;
                                    if (z19) {
                                    }
                                    z7 = yi3Var2.C3;
                                    if (!z7) {
                                    }
                                    float f3622 = yi3Var2.B3;
                                    if (z7) {
                                    }
                                }
                            } catch (Exception e4) {
                                e = e4;
                                f19 = M7;
                                rectF = rectF2;
                                uleVar4 = uleVar2;
                                si3Var4 = si3Var3;
                                vi3Var3 = vi3Var5;
                                i18 = alpha2;
                                f16 = 1.0f;
                                ug4.f(e);
                                this.i3.getPaint().setAlpha(i18);
                                canvas3.restore();
                                canvas3.save();
                                boolean z2522 = vi3Var3.m;
                                int i2922 = this.e3;
                                float f3222 = vi3Var3.l;
                                if (!z2522) {
                                }
                                if (!z10) {
                                }
                                z16 -= nm.M(X() ? 10.0f : 11.0f);
                                canvas3.translate(this.h3, z16);
                                staticLayout3 = this.j3;
                                if (staticLayout3 != null) {
                                }
                                canvas3.restore();
                                if (this.j3 != null) {
                                }
                                if (this.l3 != null) {
                                }
                                if (this.M0 != 0) {
                                }
                                float f34222 = 12.5f;
                                if (yi3Var3.o4) {
                                }
                                uleVar3 = uleVar4;
                                if (yi3Var3.e1) {
                                }
                                if (yi3Var3.m1 != 2) {
                                }
                                i7 = 17;
                                if (yi3Var3.n4) {
                                }
                                z4 = z11 ? 1 : 0;
                                if (!yi3Var3.C3) {
                                }
                                if (!fj6.a0) {
                                }
                                yle.W0.setAlpha((int) (yi3Var3.B3 * 255.0f));
                                hh0.r(yi3Var3.H3, yi3Var3.G3, yle.W0);
                                yle.W0.draw(canvas3);
                                float f35222 = yi3Var3.W3.e;
                                if (yi3Var3.x3) {
                                }
                                yi3Var = yi3Var3;
                                f10 = f16;
                                if (yi3Var.L3) {
                                }
                                if (yi3Var.U1 > 0) {
                                }
                                ziaVar = yi3Var.w0;
                                if (ziaVar != null) {
                                }
                                i15 = i13;
                                r12 = z11;
                                if (i15 != -1) {
                                }
                                z5 = yi3Var.f2;
                                imageReceiver = yi3Var.c2;
                                if (z5) {
                                }
                                z6 = yi3Var.x;
                                r92Var = yi3Var.x0;
                                if (z6) {
                                }
                                if (yi3Var.f2) {
                                }
                                if (imageReceiver.U0) {
                                }
                                if (yi3Var.l0 > 0.0f) {
                                }
                                yi3Var2 = yi3Var;
                                if (yi3Var2.F0 != 0.0f) {
                                }
                                if (yi3Var2.z1 != 0.0f) {
                                }
                                if (z2) {
                                }
                                if (yi3Var2.w2) {
                                }
                                f11 = 0.0f;
                                i10 = 1;
                                if (yi3Var2.w1 != f11) {
                                }
                                canvas2 = canvas;
                                if (z19) {
                                }
                                z7 = yi3Var2.C3;
                                if (!z7) {
                                }
                                float f36222 = yi3Var2.B3;
                                if (z7) {
                                }
                            }
                        } catch (Exception e5) {
                            e = e5;
                            f19 = M7;
                        }
                    }
                    this.i3.getPaint().setAlpha(i18);
                    canvas3.restore();
                } else {
                    f19 = M7;
                    rectF = rectF2;
                    uleVar4 = uleVar2;
                    si3Var4 = si3Var3;
                    vi3Var3 = vi3Var5;
                    f16 = 1.0f;
                }
                canvas3.save();
                boolean z25222 = vi3Var3.m;
                int i29222 = this.e3;
                float f32222 = vi3Var3.l;
                z16 = !z25222 ? sh4.z(f16, f32222, f19, i29222) : y69.d(f16, f32222, f19, i29222);
                if (((!z10 && !apa.l1) || X()) && R()) {
                    z16 -= nm.M(X() ? 10.0f : 11.0f);
                }
                canvas3.translate(this.h3, z16);
                staticLayout3 = this.j3;
                if (staticLayout3 != null && vi3Var3.l > 0.0f) {
                    int alpha32 = staticLayout3.getPaint().getAlpha();
                    this.j3.getPaint().setAlpha((int) (alpha32 * vi3Var3.l));
                    this.j3.draw(canvas3);
                    this.j3.getPaint().setAlpha(alpha32);
                }
                canvas3.restore();
                if (this.j3 != null && (((i17 = this.n2) >= 0 || (vi3Var3.l > 0.0f && (i17 = vi3Var3.n) >= 0)) && (s0 = yle.s0(i17)) != null)) {
                    canvas3.save();
                    s0.b(so2.p(yle.t0(yle.j9), (int) (Color.alpha(r4) * vi3Var3.l)));
                    boolean z262 = vi3Var3.m;
                    int i302 = this.e3;
                    float f332 = vi3Var3.l;
                    z17 = !z262 ? sh4.z(f16, f332, f19, i302) : y69.d(f16, f332, f19, i302);
                    if (((!z10 && !apa.l1) || X()) && R()) {
                        z17 -= nm.M(X() ? 10.0f : 11.0f);
                    }
                    if (i17 != 1 || i17 == 4) {
                        canvas3.translate(this.G4, z17 + (i17 == 1 ? nm.M(f16) : 0));
                    } else {
                        canvas3.translate(this.G4, ((nm.M(18.0f) - s0.getIntrinsicHeight()) / f13) + z17);
                    }
                    s0.draw(canvas3);
                    invalidate();
                    canvas3.restore();
                }
            } else {
                rectF = rectF2;
                uleVar4 = uleVar2;
                si3Var4 = si3Var3;
                vi3Var3 = vi3Var2;
                f16 = 1.0f;
            }
            if (this.l3 != null) {
                canvas3.save();
                if (this.e0 == null) {
                    this.e0 = new Paint(1);
                }
                qc1 qc1Var = this.f0;
                if (qc1Var == null) {
                    qc1Var = new qc1(this);
                    this.f0 = qc1Var;
                    z15 = false;
                    final boolean z27 = false ? 1 : 0;
                    qc1Var.h = new Runnable(this) { // from class: qi3
                        public final /* synthetic */ yi3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = z27;
                            yi3 yi3Var4 = this.b;
                            switch (b3) {
                                case 0:
                                    ui3 ui3Var = yi3Var4.g0;
                                    if (ui3Var != null) {
                                        ui3Var.o(yi3Var4);
                                        break;
                                    }
                                    break;
                                default:
                                    ui3 ui3Var2 = yi3Var4.g0;
                                    if (ui3Var2 != null) {
                                        ui3Var2.v(yi3Var4);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    final byte b3 = 1;
                    Runnable runnable = new Runnable(this) { // from class: qi3
                        public final /* synthetic */ yi3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            yi3 yi3Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    ui3 ui3Var = yi3Var4.g0;
                                    if (ui3Var != null) {
                                        ui3Var.o(yi3Var4);
                                        break;
                                    }
                                    break;
                                default:
                                    ui3 ui3Var2 = yi3Var4.g0;
                                    if (ui3Var2 != null) {
                                        ui3Var2.v(yi3Var4);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    qc1Var.l = true;
                    qc1Var.j = runnable;
                } else {
                    z15 = false;
                }
                if (this.i0 && this.Q4 != 0 && ((i16 = this.m1) == 0 || i16 == 7 || i16 == 8)) {
                    int p = so2.p(this.d0.getColor(), yle.i1() ? 36 : 26);
                    qc1Var.g.setColor(p);
                    qw9 qw9Var = qc1Var.e;
                    if (qw9Var != null) {
                        yle.G1(qw9Var, p, true);
                    }
                    qc1 qc1Var2 = this.f0;
                    qc1Var2.i = z15;
                    qc1Var2.c = z15 ? 1 : 0;
                    int i32 = this.Q4;
                    if (i32 != 0 && i32 > 0) {
                        float f37 = this.e3;
                        if (((!z10 && !apa.l1) || X()) && R()) {
                            f37 -= nm.M(X() ? 10.0f : 11.0f);
                        }
                        RectF rectF3 = nm.P;
                        float primaryHorizontal = this.i3.getPrimaryHorizontal(z15 ? 1 : 0) + nm.M(f13) + this.f3;
                        float f38 = this.f3;
                        StaticLayout staticLayout8 = this.i3;
                        rectF3.set(primaryHorizontal, f37, (staticLayout8.getPrimaryHorizontal(Math.min(staticLayout8.getText().length(), this.Q4)) + f38) - nm.M(3.0f), this.k3 - nm.M(4.0f));
                        rectF3.inset(-nm.M(8.0f), -nm.M(4.0f));
                        if (rectF3.right > rectF3.left) {
                            this.f0.a(rectF3);
                        }
                    }
                    float lineLeft = this.l3.getLineLeft(z15 ? 1 : 0);
                    RectF rectF4 = nm.P;
                    rectF4.set(this.g3 + lineLeft + nm.M(f13), nm.M(f13) + this.k3, this.l3.getLineWidth(z15 ? 1 : 0) + this.g3 + lineLeft + nm.M(12.0f), this.l3.getHeight() + this.k3);
                    rectF4.inset(-nm.M(8.0f), -nm.M(3.0f));
                    this.f0.a(rectF4);
                    qc1 qc1Var3 = this.f0;
                    qc1Var3.c(canvas3, qc1Var3.g);
                    qw9 qw9Var2 = qc1Var3.e;
                    if (qw9Var2 != null) {
                        qw9Var2.draw(canvas3);
                    }
                    yle.r1.setAlpha(ex7.I1);
                    hh0.s(yle.r1, rectF4.right - nm.M(18.0f), oq1.x(rectF4.height(), yle.r1.getIntrinsicHeight(), f13, rectF4.top));
                    yle.r1.draw(canvas3);
                }
                canvas3.translate(this.g3, this.k3);
                ArrayList arrayList2 = this.p3;
                if (arrayList2.isEmpty()) {
                    b = 3;
                    this.l3.draw(canvas3);
                    StaticLayout staticLayout9 = this.l3;
                    nn.drawAnimatedEmojis(canvas3, staticLayout9, this.s3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, P(3, staticLayout9.getPaint().getColor()));
                } else {
                    try {
                        canvas3.save();
                        kza.d(canvas3, arrayList2);
                        this.l3.draw(canvas3);
                        staticLayout2 = this.l3;
                        b = 3;
                    } catch (Exception e6) {
                        e = e6;
                        b = 3;
                    }
                    try {
                        nn.drawAnimatedEmojis(canvas3, staticLayout2, this.s3, -0.075f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, P(3, staticLayout2.getPaint().getColor()));
                        canvas3.restore();
                        for (int i33 = z15 ? 1 : 0; i33 < arrayList2.size(); i33++) {
                            kza kzaVar2 = (kza) arrayList2.get(i33);
                            kzaVar2.h(this.l3.getPaint().getColor());
                            kzaVar2.draw(canvas3);
                        }
                    } catch (Exception e7) {
                        e = e7;
                        ug4.f(e);
                        canvas.restore();
                        z11 = z15;
                        if (this.M0 != 0) {
                        }
                        float f342222 = 12.5f;
                        if (yi3Var3.o4) {
                        }
                        uleVar3 = uleVar4;
                        if (yi3Var3.e1) {
                        }
                        if (yi3Var3.m1 != 2) {
                        }
                        i7 = 17;
                        if (yi3Var3.n4) {
                        }
                        z4 = z11 ? 1 : 0;
                        if (!yi3Var3.C3) {
                        }
                        if (!fj6.a0) {
                        }
                        yle.W0.setAlpha((int) (yi3Var3.B3 * 255.0f));
                        hh0.r(yi3Var3.H3, yi3Var3.G3, yle.W0);
                        yle.W0.draw(canvas3);
                        float f352222 = yi3Var3.W3.e;
                        if (yi3Var3.x3) {
                        }
                        yi3Var = yi3Var3;
                        f10 = f16;
                        if (yi3Var.L3) {
                        }
                        if (yi3Var.U1 > 0) {
                        }
                        ziaVar = yi3Var.w0;
                        if (ziaVar != null) {
                        }
                        i15 = i13;
                        r12 = z11;
                        if (i15 != -1) {
                        }
                        z5 = yi3Var.f2;
                        imageReceiver = yi3Var.c2;
                        if (z5) {
                        }
                        z6 = yi3Var.x;
                        r92Var = yi3Var.x0;
                        if (z6) {
                            if (!yi3Var.y) {
                            }
                            if (!yi3Var.R0) {
                                float centerX = r92Var.F.centerX() + nm.M(20.33f);
                                float centerY = r92Var.F.centerY() + nm.M(19.0f);
                                um0Var = yi3Var.G0;
                                if (um0Var == null) {
                                }
                                su3.d(um0Var, centerX, centerY, i7);
                                canvas3.drawCircle(yi3Var.G0.getBounds().exactCenterX(), yi3Var.G0.getBounds().exactCenterY(), nm.M(8.0f), yle.k0(yle.u0(yle.X5, uleVar3)));
                                yi3Var.G0.draw(canvas3);
                            }
                        }
                        if (yi3Var.f2) {
                        }
                        if (imageReceiver.U0) {
                            i9 = 1;
                        }
                        if (yi3Var.l0 > 0.0f) {
                        }
                        yi3Var2 = yi3Var;
                        if (yi3Var2.F0 != 0.0f) {
                        }
                        if (yi3Var2.z1 != 0.0f) {
                        }
                        if (z2) {
                            canvas3.save();
                            canvas3.translate(0.0f, (-yi3Var2.I3) - (yi3Var2.h * yi3Var2.l0));
                            canvas3.clipRect(0.0f, (f10 - yi3Var2.i2.J) * yi3Var2.getMeasuredHeight(), yi3Var2.getMeasuredWidth(), yi3Var2.getMeasuredHeight());
                            yi3Var2.i2.c(canvas3, r12);
                            canvas3.restore();
                        }
                        if (yi3Var2.w2) {
                        }
                        f11 = 0.0f;
                        i10 = 1;
                        if (yi3Var2.w1 != f11) {
                        }
                        canvas2 = canvas;
                        if (z19) {
                        }
                        z7 = yi3Var2.C3;
                        if (!z7) {
                        }
                        float f362222 = yi3Var2.B3;
                        if (z7) {
                        }
                    }
                }
                canvas.restore();
                z11 = z15;
            } else {
                z11 = false;
                b = 3;
            }
            if (this.M0 != 0) {
                int i34 = (this.W2 ? 1 : 0) + (this.U2 ? 2 : z11 ? 1 : 0) + (this.V2 ? 4 : z11 ? 1 : 0);
                int i35 = this.B4;
                if (i35 >= 0 && i35 != i34 && !this.D4) {
                    D(i35, i34);
                }
                boolean z28 = this.D4;
                if (z28) {
                    i34 = this.z4;
                }
                boolean z29 = (i34 & 1) != 0 ? true : z11 ? 1 : 0;
                boolean z30 = (i34 & 2) != 0 ? true : z11 ? 1 : 0;
                boolean z31 = (i34 & 4) != 0 ? true : z11 ? 1 : 0;
                if (z28) {
                    int i36 = this.A4;
                    boolean z32 = (i36 & 1) != 0 ? true : z11 ? 1 : 0;
                    boolean z33 = (i36 & 2) != 0 ? true : z11 ? 1 : 0;
                    i8 = 4;
                    if ((i36 & 4) != 0) {
                        z13 = z31;
                        z14 = true;
                    } else {
                        z13 = z31;
                        z14 = z11 ? 1 : 0;
                    }
                    if (z29 || z32 || !z14 || z33 || !z30 || !z13) {
                        F(canvas, z32, z33, z14, false, f16 - this.C4);
                        F(canvas, z29, z30, z13, false, this.C4);
                    } else {
                        F(canvas, z29, z30, z13, true, this.C4);
                    }
                    yi3Var3 = this;
                    canvas3 = canvas;
                } else {
                    i8 = 4;
                    canvas3 = canvas;
                    F(canvas3, z29, z30, z31, false, 1.0f);
                    yi3Var3 = this;
                }
                yi3Var3.B4 = (yi3Var3.W2 ? 1 : 0) + (yi3Var3.U2 ? 2 : z11 ? 1 : 0) + (yi3Var3.V2 ? i8 : z11 ? 1 : 0);
            } else {
                canvas3 = canvas;
                yi3Var3 = this;
                i8 = 4;
            }
            float f3422222 = 12.5f;
            if (yi3Var3.o4) {
                int M8 = nm.M((z10 || apa.l1) ? 12.5f : 15.5f);
                if (((!z10 && !apa.l1) || yi3Var3.X()) && yi3Var3.R()) {
                    M8 -= nm.M(9.0f);
                }
                an anVar = yi3Var3.s4;
                if (anVar != null) {
                    anVar.setBounds(yi3Var3.B2 - nm.M(19.0f), nm.M(-1.0f) + M8, yi3Var3.B2 - nm.M(2.0f), nm.M(16.0f) + M8);
                    uleVar3 = uleVar4;
                    anVar.k(Integer.valueOf(yle.u0(yle.t9, uleVar3)));
                    anVar.draw(canvas3);
                    boolean z34 = (!yi3Var3.e1 || yi3Var3.c1 || yi3Var3.T0) ? true : z11 ? 1 : 0;
                    if (yi3Var3.m1 != 2 || ((!z34 && yi3Var3.f1 <= 0.0f) || yi3Var3.n4 || !((b2 = yi3Var3.t4) == 0 || b2 == b))) {
                        i7 = 17;
                    } else {
                        float f39 = yi3Var3.f1;
                        if (z34) {
                            if (f39 != f16) {
                                float f40 = f39 + 0.10666667f;
                                yi3Var3.f1 = f40;
                                if (f40 > f16) {
                                    yi3Var3.f1 = f16;
                                } else {
                                    yi3Var3.invalidate();
                                }
                            }
                        } else if (f39 != 0.0f) {
                            float f41 = f39 - 0.10666667f;
                            yi3Var3.f1 = f41;
                            if (f41 < 0.0f) {
                                yi3Var3.f1 = 0.0f;
                            } else {
                                yi3Var3.invalidate();
                            }
                        }
                        float M9 = ((yi3Var3.p4 || yi3Var3.t4 == b) ? yi3Var3.M2 : yi3Var3.L2) - nm.M((z10 || apa.l1) ? 0.0f : f16);
                        float M10 = nm.M(apa.l1 ? 13.5f : 17.5f);
                        if (((!z10 && !apa.l1) || yi3Var3.X()) && yi3Var3.R()) {
                            M10 -= nm.M(yi3Var3.X() ? 8.0f : 9.0f);
                        }
                        hh0.s(yle.Z0, M9, M10);
                        hh0.s(yle.a1, M9, M10);
                        i7 = 17;
                        su3.d(yle.b1, yle.Z0.getBounds().exactCenterX() + nm.M(2.0f), yle.Z0.getBounds().exactCenterY(), 17);
                        if (yi3Var3.f1 != f16) {
                            canvas3.save();
                            float f42 = yi3Var3.f1;
                            canvas3.scale(f42, f42, yle.Z0.getBounds().centerX(), yle.Z0.getBounds().centerY());
                            if (yi3Var3.T0) {
                                yle.b1.setAlpha((int) (yi3Var3.f1 * 255.0f));
                                yle.b1.draw(canvas3);
                                yle.b1.setAlpha(ex7.d4);
                            } else if (yi3Var3.e1) {
                                yle.a1.setAlpha((int) (yi3Var3.f1 * 255.0f));
                                yle.a1.draw(canvas3);
                                yle.a1.setAlpha(ex7.d4);
                            } else {
                                yle.Z0.setAlpha((int) (yi3Var3.f1 * 255.0f));
                                yle.Z0.draw(canvas3);
                                yle.Z0.setAlpha(ex7.d4);
                            }
                            canvas3.restore();
                        } else if (yi3Var3.T0) {
                            yle.b1.draw(canvas3);
                        } else if (yi3Var3.e1) {
                            yle.a1.draw(canvas3);
                        } else {
                            yle.Z0.draw(canvas3);
                        }
                    }
                    if (yi3Var3.n4) {
                        float M11 = nm.M((z10 || apa.l1) ? 13.5f : 16.5f);
                        if (((!z10 && !apa.l1) || yi3Var3.X()) && yi3Var3.R()) {
                            M11 -= nm.M(9.0f);
                        }
                        hh0.s(yle.c1, yi3Var3.L2 - nm.M(f16), M11);
                        hh0.s(yle.g1, yi3Var3.L2 - nm.M(f16), M11);
                        yle.c1.draw(canvas3);
                        yle.g1.draw(canvas3);
                        ubVar2 = ubVar;
                    } else if (yi3Var3.p4) {
                        int M12 = nm.M((z10 || apa.l1) ? 12.5f : 15.5f);
                        if (((!z10 && !apa.l1) || yi3Var3.X()) && yi3Var3.R()) {
                            M12 -= nm.M(9.0f);
                        }
                        an anVar2 = yi3Var3.r4;
                        if (anVar2 != null) {
                            ubVar2 = ubVar;
                            ubVar2.setTranslationX((f24 + yi3Var3.L2) - nm.M(2.0f));
                            ubVar2.setTranslationY((f9 + M12) - nm.M(4.0f));
                            if (yi3Var3.l0 > 0.0f) {
                                anVar2.setBounds(yi3Var3.L2 - nm.M(2.0f), M12 - nm.M(4.0f), nm.M(20.0f) + yi3Var3.L2, nm.M(22.0f) + (M12 - nm.M(4.0f)));
                                anVar2.draw(canvas3);
                                z12 = z11 ? 1 : 0;
                            } else {
                                z12 = true;
                            }
                            anVar2.k(Integer.valueOf(yle.u0(yle.t9, uleVar3)));
                        } else {
                            ubVar2 = ubVar;
                            Drawable drawable2 = hv8.d().e;
                            int M13 = yi3Var3.L2 - nm.M(f16);
                            if (!z10 && !apa.l1) {
                                f3422222 = 15.5f;
                            }
                            hh0.r(M13, nm.M(f3422222), drawable2);
                            drawable2.draw(canvas3);
                            z12 = z11 ? 1 : 0;
                        }
                        z4 = z12;
                        if (!yi3Var3.C3 || yi3Var3.B3 != 0.0f) {
                            if (!fj6.a0) {
                                Paint paintReorderGradient = yi3Var3.getPaintReorderGradient();
                                paintReorderGradient.setAlpha((int) (yi3Var3.B3 * 255.0f));
                                canvas3.save();
                                canvas3.translate(yi3Var3.H3 - nm.M(f15), yi3Var3.G3);
                                float f43 = f15;
                                canvas.drawRect(0.0f, 0.0f, y69.f(f43, yi3Var3.H3, yi3Var3.getMeasuredWidth()), nm.M(f43), paintReorderGradient);
                                canvas3 = canvas;
                                canvas3.restore();
                            }
                            yle.W0.setAlpha((int) (yi3Var3.B3 * 255.0f));
                            hh0.r(yi3Var3.H3, yi3Var3.G3, yle.W0);
                            yle.W0.draw(canvas3);
                        }
                        float f3522222 = yi3Var3.W3.e;
                        if (yi3Var3.x3) {
                            RectF rectF5 = rectF;
                            if (((yi3Var3.K3 || yi3Var3.f4) && yi3Var3.P3) || yi3Var3.Z3 != f16 || yi3Var3.g4 || yi3Var3.a4 != f16 || yi3Var3.h4 || f3522222 > 0.0f) {
                                boolean S = yi3Var3.S();
                                canvas3 = canvas;
                                f10 = f16;
                                I(canvas3, S, yi3Var3.Q3, yi3Var3.R3, yi3Var3.U3, 1.0f, false);
                                yi3Var = this;
                                if (yi3Var.f4) {
                                    yle.t0.setAlpha((int) ((f10 - yi3Var.B3) * 255.0f));
                                    if (yi3Var.m4 != null) {
                                        rectF5.set(yi3Var.i4, yi3Var.Q3, nm.M(12.666f) + r1 + yi3Var.l4, nm.M(20.666f) + yi3Var.Q3);
                                        canvas3.drawRoundRect(rectF5, rectF5.height() / 2.0f, rectF5.height() / 2.0f, (!S || yi3Var.n1 == 0) ? yle.t0 : yle.v0);
                                        yle.J0.setAlpha((int) ((f10 - yi3Var.B3) * 255.0f));
                                        canvas3.save();
                                        canvas3.translate(nm.M(6.333f) + yi3Var.i4, nm.M(4.0f) + yi3Var.Q3);
                                        yi3Var.m4.draw(canvas3);
                                        canvas3.restore();
                                    } else {
                                        Drawable drawable3 = yle.k1;
                                        drawable3.setAlpha((int) ((f10 - yi3Var.B3) * 255.0f));
                                        su3.d(drawable3, nm.M(10.333f) + yi3Var.i4, nm.M(10.333f) + yi3Var.Q3, i7);
                                        drawable3.draw(canvas3);
                                    }
                                }
                                if (yi3Var.g4 || yi3Var.a4 != f10) {
                                    f17 = 10.333f;
                                    rectF5.set(yi3Var.j4, yi3Var.Q3, nm.M(20.666f) + r1, nm.M(20.666f) + yi3Var.Q3);
                                    float f44 = yi3Var.a4;
                                    if (f44 == f10) {
                                        f44 = f10;
                                    } else if (!yi3Var.g4) {
                                        f44 = f10 - f44;
                                    }
                                    Drawable drawable4 = S ? yle.o1 : yle.l1;
                                    drawable4.setAlpha((int) ((f10 - yi3Var.B3) * 255.0f));
                                    su3.d(drawable4, nm.M(10.333f) + r1, nm.M(10.333f) + yi3Var.Q3, i7);
                                    su3.b(canvas3, drawable4, f44);
                                } else {
                                    f17 = 10.333f;
                                }
                                if ((yi3Var.h4 || f3522222 > 0.0f) && f3522222 != 0.0f) {
                                    rectF5.set(yi3Var.k4, yi3Var.Q3, nm.M(20.666f) + r1, nm.M(20.666f) + yi3Var.Q3);
                                    Drawable drawable5 = S ? yle.p1 : yle.m1;
                                    drawable5.setAlpha((int) ((f10 - yi3Var.B3) * 255.0f));
                                    su3.d(drawable5, nm.M(f17) + r1, nm.M(f17) + yi3Var.Q3, i7);
                                    su3.b(canvas3, drawable5, f3522222);
                                }
                                if (yi3Var.L3) {
                                    if (yi3Var.N3 == null) {
                                        yi3Var.N3 = (LayerDrawable) yi3Var.getContext().getDrawable(R.drawable.dialog_gram_transfer).mutate();
                                    }
                                    int u012 = yle.u0(yi3Var.S() ? yle.P8 : yle.O8, uleVar3);
                                    if (yi3Var.O3 != u012) {
                                        Drawable drawable6 = yi3Var.N3.getDrawable(z11 ? 1 : 0);
                                        yi3Var.O3 = u012;
                                        drawable6.setColorFilter(new PorterDuffColorFilter(u012, PorterDuff.Mode.SRC_IN));
                                    }
                                    int M14 = ((nm.M(20.666f) - nm.M(28.0f)) / 2) + yi3Var.Q3;
                                    LayerDrawable layerDrawable = yi3Var.N3;
                                    int i37 = yi3Var.M3;
                                    layerDrawable.setBounds(i37, M14, nm.M(28.0f) + i37, nm.M(28.0f) + M14);
                                    yi3Var.N3.setAlpha((int) ((f10 - yi3Var.B3) * 255.0f));
                                    yi3Var.N3.draw(canvas3);
                                }
                                if (yi3Var.U1 > 0) {
                                    float f45 = vi3Var3.l;
                                    if (f45 != f10) {
                                        if (f45 > 0.0f) {
                                            canvas.saveLayerAlpha(0.0f, 0.0f, yi3Var.getWidth(), yi3Var.getHeight(), (int) ((f10 - f45) * 255.0f), 31);
                                            canvas3 = canvas;
                                            if (vi3Var3.m) {
                                                M = -nm.M(14.0f);
                                                f18 = vi3Var3.l;
                                            } else {
                                                M = nm.M(14.0f);
                                                f18 = vi3Var3.l;
                                            }
                                            canvas3.translate(0.0f, M * f18);
                                        }
                                        for (int i38 = z11 ? 1 : 0; i38 < yi3Var.U1; i38++) {
                                            if (yi3Var.X1[i38]) {
                                                if (yi3Var.W1 == null) {
                                                    Paint paint3 = new Paint(1);
                                                    yi3Var.W1 = paint3;
                                                    paint3.setShadowLayer(nm.M(1.34f), 0.0f, nm.M(0.34f), 402653184);
                                                    yi3Var.W1.setColor(z11 ? 1 : 0);
                                                }
                                                RectF rectF6 = nm.P;
                                                ImageReceiver[] imageReceiverArr = yi3Var.Y1;
                                                ImageReceiver imageReceiver2 = imageReceiverArr[i38];
                                                rectF6.set(imageReceiver2.O0, imageReceiver2.P0, imageReceiver2.v(), imageReceiverArr[i38].w());
                                                imageReceiverArr[i38].g(canvas3);
                                                if (yi3Var.b2[i38]) {
                                                    Path path = yi3Var.y0;
                                                    if (path == null) {
                                                        yi3Var.y0 = new Path();
                                                    } else {
                                                        path.rewind();
                                                    }
                                                    Path path2 = yi3Var.y0;
                                                    int[] iArr = imageReceiverArr[i38].a1;
                                                    path2.addRoundRect(rectF6, iArr[z11 ? 1 : 0], iArr[1], Path.Direction.CW);
                                                    canvas3.save();
                                                    canvas3.clipPath(yi3Var.y0);
                                                    kza kzaVar3 = yi3Var.z0;
                                                    if (kzaVar3 == null) {
                                                        kzaVar3 = new kza();
                                                        yi3Var.z0 = kzaVar3;
                                                    }
                                                    kzaVar3.h(so2.p(-1, 82));
                                                    kza kzaVar4 = yi3Var.z0;
                                                    ImageReceiver imageReceiver3 = imageReceiverArr[i38];
                                                    kzaVar4.setBounds((int) imageReceiver3.O0, (int) imageReceiver3.P0, (int) imageReceiver3.v(), (int) imageReceiverArr[i38].w());
                                                    yi3Var.z0.draw(canvas3);
                                                    yi3Var.invalidate();
                                                    canvas3.restore();
                                                }
                                                if (yi3Var.a2[i38]) {
                                                    hh0.r((int) (imageReceiverArr[i38].q() - (yle.R0.getIntrinsicWidth() / 2)), (int) (imageReceiverArr[i38].r() - (yle.R0.getIntrinsicHeight() / 2)), yle.R0);
                                                    yle.R0.draw(canvas3);
                                                }
                                            }
                                        }
                                        if (vi3Var3.l > 0.0f) {
                                            canvas3.restore();
                                        }
                                    }
                                }
                                ziaVar = yi3Var.w0;
                                if (ziaVar != null && !ziaVar.C()) {
                                    canvas3.save();
                                    canvas3.translate(yi3Var.c3, (yi3Var.getMeasuredHeight() - nm.M(21.66f)) - (yi3Var.w2 ? 1 : 0));
                                    yi3Var.w0.m(canvas3, yi3Var.d3 - yi3Var.c3);
                                    canvas3.restore();
                                }
                                i15 = i13;
                                r12 = z11;
                                if (i15 != -1) {
                                    canvas3.restoreToCount(i15);
                                    r12 = z11;
                                }
                            } else {
                                if (yi3Var3.H1) {
                                    canvas3.save();
                                    float a = yi3Var3.I1.a(0.05f);
                                    RectF rectF7 = yi3Var3.K1;
                                    canvas3.scale(a, a, rectF7.centerX(), rectF7.centerY());
                                    yi3Var3.J1.setColor(yle.u0(yle.xi, uleVar3));
                                    canvas3.drawRoundRect(rectF7, rectF7.height() / 2.0f, rectF7.height() / 2.0f, yi3Var3.J1);
                                    mie mieVar = yi3Var3.L1;
                                    if (mieVar != null) {
                                        mieVar.c(rectF7.left + nm.M(13.0f), rectF7.centerY(), 1.0f, yle.u0(yle.Bi, uleVar3), canvas);
                                    }
                                    canvas.restore();
                                }
                                canvas3 = canvas;
                            }
                        } else {
                            yle.V0.setAlpha((int) ((f16 - yi3Var3.B3) * 255.0f));
                            RectF rectF8 = rectF;
                            rectF8.set(yi3Var3.z3, yi3Var3.y3, nm.M(20.666f) + r0, nm.M(20.666f) + yi3Var3.y3);
                            float f46 = nm.p * 10.5f;
                            canvas3.drawRoundRect(rectF8, f46, f46, yle.u0);
                            hh0.r(nm.M(4.5f) + yi3Var3.z3, nm.M(5.0f) + yi3Var3.y3, yle.V0);
                            yle.V0.draw(canvas3);
                        }
                        yi3Var = yi3Var3;
                        f10 = f16;
                        if (yi3Var.L3) {
                        }
                        if (yi3Var.U1 > 0) {
                        }
                        ziaVar = yi3Var.w0;
                        if (ziaVar != null) {
                            canvas3.save();
                            canvas3.translate(yi3Var.c3, (yi3Var.getMeasuredHeight() - nm.M(21.66f)) - (yi3Var.w2 ? 1 : 0));
                            yi3Var.w0.m(canvas3, yi3Var.d3 - yi3Var.c3);
                            canvas3.restore();
                        }
                        i15 = i13;
                        r12 = z11;
                        if (i15 != -1) {
                        }
                    } else {
                        ubVar2 = ubVar;
                        if (yi3Var3.t4 != 0) {
                            int M15 = nm.M((z10 || apa.l1) ? 12.0f : 15.0f);
                            if (((!z10 && !apa.l1) || yi3Var3.X()) && yi3Var3.R()) {
                                M15 -= nm.M(9.0f);
                            }
                            byte b4 = yi3Var3.t4;
                            z3a z3aVar = b4 != 1 ? b4 != b ? yle.e1 : yle.f1 : yle.d1;
                            hh0.r(yi3Var3.L2, M15, z3aVar);
                            z3aVar.draw(canvas3);
                        }
                    }
                    z4 = z11 ? 1 : 0;
                    if (!yi3Var3.C3) {
                    }
                    if (!fj6.a0) {
                    }
                    yle.W0.setAlpha((int) (yi3Var3.B3 * 255.0f));
                    hh0.r(yi3Var3.H3, yi3Var3.G3, yle.W0);
                    yle.W0.draw(canvas3);
                    float f35222222 = yi3Var3.W3.e;
                    if (yi3Var3.x3) {
                    }
                    yi3Var = yi3Var3;
                    f10 = f16;
                    if (yi3Var.L3) {
                    }
                    if (yi3Var.U1 > 0) {
                    }
                    ziaVar = yi3Var.w0;
                    if (ziaVar != null) {
                    }
                    i15 = i13;
                    r12 = z11;
                    if (i15 != -1) {
                    }
                }
            }
            uleVar3 = uleVar4;
            if (yi3Var3.e1) {
            }
            if (yi3Var3.m1 != 2) {
            }
            i7 = 17;
            if (yi3Var3.n4) {
            }
            z4 = z11 ? 1 : 0;
            if (!yi3Var3.C3) {
            }
            if (!fj6.a0) {
            }
            yle.W0.setAlpha((int) (yi3Var3.B3 * 255.0f));
            hh0.r(yi3Var3.H3, yi3Var3.G3, yle.W0);
            yle.W0.draw(canvas3);
            float f352222222 = yi3Var3.W3.e;
            if (yi3Var3.x3) {
            }
            yi3Var = yi3Var3;
            f10 = f16;
            if (yi3Var.L3) {
            }
            if (yi3Var.U1 > 0) {
            }
            ziaVar = yi3Var.w0;
            if (ziaVar != null) {
            }
            i15 = i13;
            r12 = z11;
            if (i15 != -1) {
            }
        } else {
            yi3Var = this;
            i7 = 17;
            uleVar3 = uleVar2;
            si3Var4 = si3Var3;
            ubVar2 = ubVar;
            r12 = 0;
            f10 = 1.0f;
            i8 = 4;
            z4 = false;
            i9 = 0;
        }
        z5 = yi3Var.f2;
        imageReceiver = yi3Var.c2;
        if (z5) {
            canvas3.save();
            float interpolation2 = si3Var4.getInterpolation(yi3Var.g2 / 170.0f) + f10;
            canvas3.scale(interpolation2, interpolation2, imageReceiver.q(), imageReceiver.r());
        }
        z6 = yi3Var.x;
        r92Var = yi3Var.x0;
        if (z6 && (!yi3Var.S || (tL_forumTopic2 = yi3Var.Q) == null || tL_forumTopic2.id != 1 || (n89Var = yi3Var.i2) == null || !n89Var.X || n89Var.Y)) {
            if (!yi3Var.y) {
                fi8 fi8Var = yi3Var.d2;
                if (fi8Var == null) {
                    fi8Var = new fi8();
                    yi3Var.d2 = fi8Var;
                }
                fi8Var.a((int) r92Var.F.centerX(), (int) r92Var.F.centerY(), (int) (r92Var.F.width() / 2.0f));
                canvas3.save();
                canvas3.clipPath(yi3Var.d2);
                imageReceiver.i0(r92Var.F);
                imageReceiver.g(canvas3);
                canvas3.restore();
            } else if (yi3Var.H) {
                su3.f(imageReceiver, nm.O(f10) + r92Var.F.centerX(), r92Var.F.centerY(), nm.M(48.0f), nm.M(48.0f));
                su3.a(canvas3, yle.P0, imageReceiver.q(), imageReceiver.r(), nm.M(48.0f));
                imageReceiver.g(canvas3);
            } else {
                boolean z35 = yi3Var.I;
                r92Var.r = (z35 || yi3Var.M0 != 0) ? true : r12;
                int i39 = r92Var.z;
                if (z35) {
                    r92Var.z = 1;
                }
                mgb.h(yi3Var.K0, canvas3, imageReceiver, r92Var);
                if (r92Var.w) {
                    yi3Var.B();
                }
                r92Var.z = i39;
            }
            if (!yi3Var.R0 && ((((bxbVar = yi3Var.k2) != null && bxbVar.linked_community_id != 0) || ((k2dVar = yi3Var.j2) != null && k2dVar.linked_community_id != 0)) && !yi3Var.H && yi3Var.Q0 && !yi3Var.U())) {
                float centerX2 = r92Var.F.centerX() + nm.M(20.33f);
                float centerY2 = r92Var.F.centerY() + nm.M(19.0f);
                um0Var = yi3Var.G0;
                if (um0Var == null) {
                    um0Var = new um0();
                    yi3Var.G0 = um0Var;
                }
                su3.d(um0Var, centerX2, centerY2, i7);
                canvas3.drawCircle(yi3Var.G0.getBounds().exactCenterX(), yi3Var.G0.getBounds().exactCenterY(), nm.M(8.0f), yle.k0(yle.u0(yle.X5, uleVar3)));
                yi3Var.G0.draw(canvas3);
            }
        }
        if (yi3Var.f2) {
            canvas3.restore();
        }
        if (imageReceiver.U0 && E(canvas)) {
            i9 = 1;
        }
        if (yi3Var.l0 > 0.0f || yi3Var.M0 != 0) {
            yi3Var2 = yi3Var;
        } else {
            boolean S2 = yi3Var.S();
            RectF rectF9 = r92Var.F;
            int width = (int) (((rectF9.width() + rectF9.left) - yi3Var.S3) - nm.M(5.0f));
            RectF rectF10 = r92Var.F;
            I(canvas3, S2, (int) ((r92Var.F.height() + imageReceiver.P0) - nm.M(22.0f)), width, (int) (((rectF10.width() + rectF10.left) - yi3Var.T3) - nm.M(5.0f)), yi3Var.l0, true);
            yi3Var2 = this;
        }
        if (yi3Var2.F0 != 0.0f) {
            canvas3.restore();
        }
        if (yi3Var2.z1 != 0.0f) {
            canvas3.restore();
        }
        if (z2 && ((yi3Var2.M0 != 0 || (yi3Var2.S && (tL_forumTopic = yi3Var2.Q) != null && tL_forumTopic.id == 1)) && yi3Var2.z1 == 0.0f && yi3Var2.i2 != null)) {
            canvas3.save();
            canvas3.translate(0.0f, (-yi3Var2.I3) - (yi3Var2.h * yi3Var2.l0));
            canvas3.clipRect(0.0f, (f10 - yi3Var2.i2.J) * yi3Var2.getMeasuredHeight(), yi3Var2.getMeasuredWidth(), yi3Var2.getMeasuredHeight());
            yi3Var2.i2.c(canvas3, r12);
            canvas3.restore();
        }
        if (yi3Var2.w2) {
            int M16 = (yi3Var2.x2 || (yi3Var2.M0 != 0 && yi3Var2.p1)) ? r12 : nm.M(yi3Var2.L);
            if (yi3Var2.l0 != f10) {
                int alpha4 = yle.h0.getAlpha();
                float f47 = yi3Var2.l0;
                if (f47 != 0.0f) {
                    yle.h0.setAlpha((int) ((f10 - f47) * alpha4));
                }
                i10 = 1;
                float measuredHeight = (yi3Var2.getMeasuredHeight() - 1) - (yi3Var2.h * yi3Var2.l0);
                if (fj6.a0) {
                    canvas.drawLine(0.0f, measuredHeight, yi3Var2.getMeasuredWidth() - M16, measuredHeight, yle.h0);
                } else {
                    canvas.drawLine(M16, measuredHeight, yi3Var2.getMeasuredWidth(), measuredHeight, yle.h0);
                }
                f11 = 0.0f;
                if (yi3Var2.l0 != 0.0f) {
                    yle.h0.setAlpha(alpha4);
                }
                if (yi3Var2.w1 != f11) {
                    if (Build.VERSION.SDK_INT != 24) {
                        canvas.restore();
                    } else {
                        yle.s0.setColor(yle.u0(yle.X5, uleVar3));
                        canvas.drawRect(0.0f, 0.0f, yi3Var2.getMeasuredWidth(), yi3Var2.x1 * yi3Var2.w1, yle.s0);
                        canvas.drawRect(0.0f, yi3Var2.getMeasuredHeight() - ((int) (yi3Var2.y1 * yi3Var2.w1)), yi3Var2.getMeasuredWidth(), yi3Var2.getMeasuredHeight(), yle.s0);
                        canvas2 = canvas;
                        if (z19) {
                            float f48 = f10 - f20;
                            int measuredHeight2 = (int) (yi3Var2.getMeasuredHeight() * f48);
                            int t0 = yle.t0(yle.X5);
                            GradientDrawable gradientDrawable = yi3Var2.S4;
                            if (gradientDrawable == null) {
                                gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, null);
                                yi3Var2.S4 = gradientDrawable;
                            }
                            if (yi3Var2.T4 != t0) {
                                yi3Var2.T4 = t0;
                                gradientDrawable.setColors(new int[]{t0, 16777215 & t0});
                            }
                            float a2 = mvh.a((f48 - 0.05f) * 10.0f, 0.0f, f10);
                            yi3Var2.S4.setBounds(r12, measuredHeight2, yi3Var2.getMeasuredWidth(), nm.M(6.0f) + measuredHeight2);
                            yi3Var2.S4.setAlpha((int) (a2 * 255.0f));
                            yi3Var2.S4.draw(canvas2);
                            canvas2.restore();
                        }
                        z7 = yi3Var2.C3;
                        if (!z7 || yi3Var2.B3 != 0.0f) {
                            float f3622222 = yi3Var2.B3;
                            if (z7) {
                                f12 = 0.0f;
                                if (f3622222 > 0.0f) {
                                    float f49 = f3622222 - 0.09411765f;
                                    yi3Var2.B3 = f49;
                                    if (f49 < 0.0f) {
                                        yi3Var2.B3 = 0.0f;
                                    }
                                    i9 = i10;
                                }
                                z8 = yi3Var2.p1;
                                float f50 = yi3Var2.G1;
                                if (!z8) {
                                    if (f50 > f12) {
                                        float f51 = f50 - 0.069565214f;
                                        yi3Var2.G1 = f51;
                                        if (f51 < f12) {
                                            yi3Var2.G1 = f12;
                                            f51 = 0.0f;
                                        }
                                        sd0 sd0Var = yi3Var2.e2;
                                        if (sd0Var.n == 2) {
                                            sd0Var.o = i63.h.getInterpolation(f51);
                                        }
                                        i9 = i10;
                                    }
                                    if (yi3Var2.f2) {
                                        float f52 = yi3Var2.g2 + 16.0f;
                                        yi3Var2.g2 = f52;
                                        if (f52 >= 170.0f) {
                                            yi3Var2.g2 = 170.0f;
                                            yi3Var2.f2 = r12;
                                        }
                                        i9 = i10;
                                    }
                                    z9 = yi3Var2.D1;
                                    float f53 = yi3Var2.F1;
                                    if (z9) {
                                        if (f53 == 1.0f) {
                                            yi3Var2.F1 = 0.0f;
                                            i9 = i10;
                                        }
                                        float f54 = yi3Var2.E1;
                                        if (f54 > 0.0f) {
                                            float f55 = f54 - 0.053333335f;
                                            yi3Var2.E1 = f55;
                                            if (f55 < 0.0f) {
                                                yi3Var2.E1 = 0.0f;
                                            }
                                        }
                                        i10 = i9;
                                    } else {
                                        if (f53 < 1.0f) {
                                            float f56 = f53 + 0.09411765f;
                                            yi3Var2.F1 = f56;
                                            if (f56 > 1.0f) {
                                                yi3Var2.F1 = 1.0f;
                                                i9 = i10;
                                            }
                                        }
                                        float f57 = yi3Var2.E1;
                                        if (f57 < 1.0f) {
                                            float f58 = f57 + 0.053333335f;
                                            yi3Var2.E1 = f58;
                                            if (f58 > 1.0f) {
                                                yi3Var2.E1 = 1.0f;
                                            }
                                        }
                                        i10 = i9;
                                    }
                                    ubVar2.setVisibility(!z4 ? r12 : i8);
                                    if (i10 == 0) {
                                        yi3Var2.invalidate();
                                        return;
                                    }
                                    return;
                                }
                                if (f50 < 1.0f) {
                                    float f59 = f50 + 0.069565214f;
                                    yi3Var2.G1 = f59;
                                    if (f59 > 1.0f) {
                                        yi3Var2.G1 = 1.0f;
                                        f59 = 1.0f;
                                    }
                                    sd0 sd0Var2 = yi3Var2.e2;
                                    if (sd0Var2.n == 2) {
                                        sd0Var2.o = i63.h.getInterpolation(f59);
                                    }
                                    i9 = i10;
                                }
                                if (yi3Var2.f2) {
                                }
                                z9 = yi3Var2.D1;
                                float f532 = yi3Var2.F1;
                                if (z9) {
                                }
                                ubVar2.setVisibility(!z4 ? r12 : i8);
                                if (i10 == 0) {
                                }
                            } else if (f3622222 < 1.0f) {
                                float f60 = f3622222 + 0.09411765f;
                                yi3Var2.B3 = f60;
                                if (f60 > 1.0f) {
                                    yi3Var2.B3 = 1.0f;
                                }
                                i9 = i10;
                            }
                        }
                        f12 = 0.0f;
                        z8 = yi3Var2.p1;
                        float f502 = yi3Var2.G1;
                        if (!z8) {
                        }
                    }
                }
                canvas2 = canvas;
                if (z19) {
                }
                z7 = yi3Var2.C3;
                if (!z7) {
                }
                float f36222222 = yi3Var2.B3;
                if (z7) {
                }
            }
        }
        f11 = 0.0f;
        i10 = 1;
        if (yi3Var2.w1 != f11) {
        }
        canvas2 = canvas;
        if (z19) {
        }
        z7 = yi3Var2.C3;
        if (!z7) {
        }
        float f362222222 = yi3Var2.B3;
        if (z7) {
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        n89 n89Var;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (W() && (n89Var = this.i2) != null && apa.m1 && n89Var.J == 0.0f) {
            accessibilityNodeInfo.setVisibleToUser(false);
        } else {
            accessibilityNodeInfo.addAction(16);
            accessibilityNodeInfo.addAction(32);
            if (!W() && this.H4 != null) {
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_chat_preview, fj6.M0(2131754936, null)));
            }
        }
        ab abVar = this.u2;
        if (abVar == null || !abVar.a.q) {
            return;
        }
        accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(true);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.l0 != 0.0f || this.S || this.I || !this.x0.a(this, motionEvent)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5;
        if (this.K0 == 0 && this.J0 == null) {
            return;
        }
        ub ubVar = this.q4;
        if (ubVar != null) {
            ubVar.layout(0, 0, nm.M(22.0f), nm.M(22.0f));
        }
        if (this.u2 != null) {
            byte b = this.L;
            boolean z2 = this.v2;
            int M2 = nm.M(b - ((z2 || apa.l1) ? (byte) 29 : (byte) 27));
            if (this.n0) {
                i5 = nm.M(8.0f);
                M = (getMeasuredHeight() - this.u2.getMeasuredHeight()) >> 1;
            } else {
                if (fj6.a0) {
                    M2 = (i3 - i) - M2;
                }
                int i6 = M2;
                M = nm.M(this.a0 + ((z2 || apa.l1) ? 6 : 0));
                i5 = i6;
            }
            ab abVar = this.u2;
            abVar.layout(i5, M, abVar.getMeasuredWidth() + i5, this.u2.getMeasuredHeight() + M);
        }
        int measuredWidth = (getMeasuredWidth() + getMeasuredHeight()) << 16;
        if (measuredWidth != this.O4 || this.D0) {
            this.D0 = false;
            this.O4 = measuredWidth;
            try {
                w();
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ub ubVar = this.q4;
        if (ubVar != null) {
            ubVar.measure(View.MeasureSpec.makeMeasureSpec(nm.M(22.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(22.0f), TLObject.FLAG_30));
        }
        ab abVar = this.u2;
        if (abVar != null) {
            abVar.measure(View.MeasureSpec.makeMeasureSpec(nm.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(24.0f), TLObject.FLAG_30));
        }
        if (this.S) {
            int size = View.MeasureSpec.getSize(i);
            boolean z = this.v2;
            setMeasuredDimension(size, nm.M(((z || apa.l1) ? this.N : this.M) + ((!R() || ((z || apa.l1) && !X())) ? (byte) 0 : X() ? this.P : this.O)) + (this.w2 ? 1 : 0));
            this.T = false;
            if (this.S && !R()) {
                w();
                if (this.U) {
                    this.T = true;
                    w();
                }
            }
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), C());
        this.x1 = 0;
        this.y1 = getMeasuredHeight();
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        dc7 captionMessage;
        k2d b2;
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        StringBuilder sb = new StringBuilder();
        String str = this.O0;
        if (str != null) {
            sb.append(str);
            sb.append(". ");
        } else if (this.M0 == 1) {
            sb.append(fj6.M0(2131754089, null));
            sb.append(". ");
        } else {
            if (this.l2 != null) {
                sb.append(fj6.M0(2131754772, null));
                sb.append(". ");
            }
            if (!this.S || this.Q == null) {
                k2d k2dVar = this.j2;
                if (k2dVar != null) {
                    if (faf.B(k2dVar)) {
                        sb.append(fj6.M0(2131745795, null));
                    } else if (faf.u(this.j2)) {
                        sb.append(fj6.M0(2131754205, null));
                    } else {
                        if (this.j2.bot) {
                            sb.append(fj6.M0(2131753111, null));
                            sb.append(". ");
                        }
                        k2d k2dVar2 = this.j2;
                        if (k2dVar2.self) {
                            sb.append(fj6.M0(2131745430, null));
                        } else {
                            sb.append(jx2.m(0, k2dVar2.first_name, k2dVar2.last_name));
                        }
                    }
                    sb.append(". ");
                } else {
                    bxb bxbVar = this.k2;
                    if (bxbVar != null) {
                        if (bxbVar.broadcast) {
                            sb.append(fj6.M0(2131754900, null));
                        } else {
                            sb.append(fj6.M0(2131754872, null));
                        }
                        sb.append(". ");
                        sb.append(this.k2.title);
                        sb.append(". ");
                    }
                }
            } else {
                sb.append(fj6.M0(2131754741, null));
                sb.append(". ");
                sb.append(this.Q.title);
                sb.append(". ");
            }
        }
        if (this.n4) {
            sb.append(fj6.M0(2131754734, null));
            sb.append(". ");
        }
        if (this.c1) {
            sb.append(fj6.M0(2131754824, null));
            sb.append(". ");
        }
        if (Y()) {
            sb.append(fj6.M0(2131754736, null));
            sb.append(". ");
        }
        int i = this.V0;
        if (i > 0) {
            sb.append(fj6.G(i, "NewMessages", new Object[0]));
            sb.append(". ");
        }
        int i2 = this.X0;
        if (i2 > 0) {
            sb.append(fj6.G(i2, "AccDescrMentionCount", new Object[0]));
            sb.append(". ");
        }
        if (this.Y0 > 0) {
            sb.append(fj6.M0(2131754836, null));
            sb.append(". ");
        }
        dc7 dc7Var = this.i1;
        if (dc7Var == null || this.M0 != 0) {
            accessibilityEvent.setContentDescription(sb);
            setContentDescription(sb);
            return;
        }
        int i3 = this.U0;
        if (i3 == 0) {
            i3 = dc7Var.k.date;
        }
        String s = fj6.s(i3, true);
        if (this.i1.b4()) {
            sb.append(fj6.a0("AccDescrSentDate", null, 2131754760, s));
        } else {
            sb.append(fj6.a0("AccDescrReceivedDate", null, 2131754784, s));
        }
        sb.append(". ");
        if (this.k2 != null && !this.i1.b4() && this.i1.D3() && this.i1.k.action == null && (b2 = mk7.w1(this.I0).b2(Long.valueOf(this.i1.k.from_id.user_id))) != null) {
            sb.append(jx2.m(0, b2.first_name, b2.last_name));
            sb.append(". ");
        }
        if (this.l2 == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.i1.v);
            if (!this.i1.T3() && (captionMessage = getCaptionMessage()) != null && !TextUtils.isEmpty(captionMessage.z)) {
                if (sb2.length() > 0) {
                    sb2.append(". ");
                }
                sb2.append(captionMessage.z);
            }
            StaticLayout staticLayout = this.i3;
            int length = staticLayout == null ? -1 : staticLayout.getText().length();
            if (length > 0) {
                int length2 = sb2.length();
                int indexOf = sb2.indexOf("\n", length);
                if (indexOf < length2 && indexOf >= 0) {
                    length2 = indexOf;
                }
                int indexOf2 = sb2.indexOf("\t", length);
                if (indexOf2 < length2 && indexOf2 >= 0) {
                    length2 = indexOf2;
                }
                int indexOf3 = sb2.indexOf(" ", length);
                if (indexOf3 < length2 && indexOf3 >= 0) {
                    length2 = indexOf3;
                }
                sb.append(sb2.substring(0, length2));
            } else {
                sb.append((CharSequence) sb2);
            }
        }
        accessibilityEvent.setContentDescription(sb);
        setContentDescription(sb);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x006d, code lost:
    
        if (r0 == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0084, code lost:
    
        if (r2 == 8) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x008a, code lost:
    
        if (r0.b(r7) != false) goto L51;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.l0 != 0.0f || this.S || this.I || !this.x0.a(this, motionEvent)) {
            ui3 ui3Var = this.g0;
            if (ui3Var == null || ui3Var.l()) {
                if (this.H1) {
                    boolean contains = this.K1.contains(motionEvent.getX(), motionEvent.getY());
                    int action = motionEvent.getAction();
                    m61 m61Var = this.I1;
                    if (action == 0 || motionEvent.getAction() == 2) {
                        m61Var.c(contains);
                    } else {
                        if (m61Var.i && motionEvent.getAction() == 1) {
                            fn3 fn3Var = this.N1;
                            if (fn3Var != null) {
                                fn3Var.a(this.j2);
                            }
                            m61Var.c(false);
                            return true;
                        }
                        if (m61Var.i && motionEvent.getAction() == 3) {
                            m61Var.c(false);
                            return true;
                        }
                    }
                }
                if (this.i0) {
                    qc1 qc1Var = this.f0;
                    if (qc1Var != null) {
                        if (this.l3 != null) {
                            int i = this.m1;
                            if (i != 0) {
                                if (i != 7) {
                                }
                            }
                        }
                    }
                }
            }
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        an3 an3Var;
        if (i != R.id.acc_action_chat_preview || (an3Var = this.H4) == null) {
            return super.performAccessibilityAction(i, bundle);
        }
        an3Var.k5(this);
        return true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (getParent() != null && getParent().isLayoutRequested()) {
            getParent().requestLayout();
        }
        super.requestLayout();
    }

    public void setArchivedPullAnimation(n89 n89Var) {
        this.i2 = n89Var;
    }

    public void setBottomClip(int i) {
        this.y1 = i;
    }

    public void setClipProgress(float f) {
        this.w1 = f;
        invalidate();
    }

    public void setCurrentDialogId(long j) {
        this.K0 = j;
    }

    public void setCustomMessage(String str) {
        if (TextUtils.equals(this.L0, str)) {
            return;
        }
        this.L0 = str;
        w();
        requestLayout();
    }

    public void setCustomMessageWithoutRebuild(String str) {
        this.L0 = str;
    }

    public void setDialog(ti3 ti3Var) {
        this.J0 = ti3Var;
        this.o1 = 0;
        j0(0, true);
        z();
        y();
        x();
        B();
    }

    public void setDialogCellDelegate(ui3 ui3Var) {
        this.g0 = ui3Var;
    }

    public void setDialogSelected(boolean z) {
        if (this.u4 != z) {
            invalidate();
        }
        this.u4 = z;
    }

    public void setIsTransitionSupport(boolean z) {
        this.m0 = z;
    }

    public void setMoving(boolean z) {
        this.n = z;
    }

    public void setOpenBotButton(boolean z) {
        if (this.H1 == z) {
            return;
        }
        if (this.L1 == null) {
            this.L1 = new mie(fj6.M0(2131752966, null), 14.0f, nm.o());
        }
        this.H1 = z;
        this.I1.c(false);
    }

    public void setPinForced(boolean z) {
        this.F3 = z;
        if (getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
            w();
        }
        invalidate();
    }

    public void setPreloader(in3 in3Var) {
        this.w4 = in3Var;
    }

    public void setRightFragmentOpenedProgress(float f) {
        if (this.l0 != f) {
            this.l0 = f;
            invalidate();
        }
    }

    public void setSliding(boolean z) {
        this.A1 = z;
    }

    public void setTitleOverride(String str) {
        this.O0 = str;
    }

    public void setTopClip(int i) {
        this.x1 = i;
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        if (f == this.z1) {
            return;
        }
        this.z1 = f;
        ic9 ic9Var = this.B1;
        if (ic9Var != null && f == 0.0f) {
            ic9Var.P(true, 0.0f);
            this.C1 = false;
            this.p1 = apa.m1;
            this.E1 = 0.0f;
            this.A1 = false;
        }
        float f2 = this.z1;
        if (f2 != 0.0f) {
            this.A1 = true;
        } else {
            this.F1 = 0.0f;
            this.E1 = 0.0f;
            this.D1 = false;
        }
        if (this.A1 && !this.w) {
            boolean z = this.D1;
            boolean z2 = Math.abs(f2) >= ((float) getMeasuredWidth()) * 0.45f;
            this.D1 = z2;
            if (z != z2 && this.p1 == apa.m1) {
                try {
                    performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
            }
        }
        invalidate();
    }

    public void setVisible(boolean z) {
        if (this.C0 != z) {
            this.C0 = z;
            if (z) {
                invalidate();
            }
        }
    }

    public void updateColors() {
        try {
            if (isAttachedToWindow()) {
                if (this.K0 == 0 && this.J0 == null) {
                    return;
                }
                j0(0, true);
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final CharSequence v(CharSequence charSequence) {
        if (this.U1 <= 0) {
            return charSequence;
        }
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
        valueOf.insert(0, (CharSequence) " ");
        valueOf.setSpan(new wi3(nm.M(((this.P4 + 2) * this.U1) + 3)), 0, 1, 33);
        return valueOf;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(143:15|(1:17)|18|(1:2028)(1:24)|25|(1:2027)(1:29)|30|(1:32)|33|(1:2026)(1:37)|38|(1:40)|41|(1:43)(1:2019)|44|(7:46|(1:48)|49|50|(1:52)|53|54)(1:2018)|55|(1:57)(1:2017)|58|(9:60|(2:62|(2:974|(1:976)(1:977))(2:66|(1:68)(1:973)))(4:978|(1:995)(1:982)|983|(2:991|(1:993)(1:994))(2:987|(1:989)(1:990)))|69|(3:71|(1:73)(4:960|(1:962)|963|(1:968)(1:967))|74)(3:969|(1:971)|972)|75|(1:77)(1:959)|78|(1:80)(1:(1:957)(1:958))|81)(38:996|(2:2013|(1:2015)(1:2016))(2:1000|(1:1002)(1:2012))|1003|(1:(2:1006|(2:1014|(1:1016)(1:1017))(2:1010|(1:1012)(1:1013))))(1:(37:1932|(3:1934|(1:1936)(2:1943|(1:1945)(2:1946|(1:1948)(5:1949|(1:1961)(1:1953)|1954|(1:1960)(1:1958)|1959)))|1937)(2:1962|(8:1964|(1:1966)(2:1984|(1:1986)(12:1987|(2:1989|(2:1991|(6:1993|1968|(2:1970|(2:1972|(3:1976|1977|(2:1979|(1:1981)(1:1982)))))|1983|1977|(0)))(1:2009))(1:2010)|1994|(1:2008)(1:1998)|1999|(1:2007)(1:2005)|2006|1968|(0)|1983|1977|(0)))|1967|1968|(0)|1983|1977|(0))(1:2011))|1938|(1:1942)|1019|(1:1023)|1024|(6:1026|(1:1028)(1:1914)|1029|(1:1031)(1:1913)|1032|(1:1036))(2:1915|(5:1920|(1:1922)(1:1928)|1923|(1:1925)(1:1927)|1926)(1:1919))|1037|(27:1039|(1:(2:1044|(22:1046|(1:1048)|1050|1051|(11:1053|(1:1055)(1:1297)|1056|(3:(1:1059)|1060|(1:1062))|1063|(1:1065)(1:1296)|1066|(1:1068)(1:1295)|1069|(2:1071|(1:1074))|1075)(2:1298|(1:1300)(3:(6:1302|(1:1304)(1:1885)|1305|(1:1307)(1:1884)|(1:1309)(1:1883)|1310)(1:1886)|1311|(4:1832|(7:1847|(2:1875|(1:1877)(1:(2:1879|(1:1881))(1:1882)))(1:1851)|1852|(2:1854|(3:1858|(1:1860)(1:1862)|1861))(2:1872|(1:1874))|1863|(1:1871)(1:1867)|1868)(2:1838|(2:1846|1346)(1:1842))|1843|1319)(4:1315|(1:1317)(2:1320|(2:1322|(1:1324)(2:1325|(1:1327)(4:1328|(2:1330|(1:1332)(2:1333|(1:1335)(2:1336|(1:1338)(2:1339|(2:1341|(1:1343)(1:1344))))))(2:1347|(3:1351|(1:1357)(1:1355)|1356))|1345|1346)))(13:1358|(1:1360)(1:1831)|1361|(2:1375|(2:1377|(10:1379|(9:1381|(1:1383)(3:1824|(1:1826)(1:1828)|1827)|(1:1385)(8:1396|(4:1398|(4:1400|(2:1402|(2:1404|(1:1406)(2:1410|(1:1412)(1:1413))))|1414|(1:1416)(2:1417|(1:1419)(2:1420|(1:1422)(1:1423))))(1:1424)|1407|1408)(2:1425|(9:1436|(1:(2:1451|(23:1482|(1:1823)(1:1490)|1491|(6:1566|(2:1568|(5:1570|(1:1572)|1816|(1:1818)|1820))|1822|1574|(8:1583|(2:1585|(5:1587|(4:1589|(1:1591)|1593|(2:1595|(1:1597)))|1598|1593|(0))(2:1599|(4:1606|(2:1608|(2:1613|(1:1615)(2:1616|(1:1618)(1:1619))))|1620|(2:1665|(3:1667|(2:1669|(1:1671)(1:1673))(2:1674|(1:1676)(1:1677))|1672)(2:1678|(3:1680|(3:(1:1683)(1:1687)|1684|1685)(3:1688|(1:1690)(1:1692)|1691)|1686)(5:1693|(5:1695|(2:1697|(3:1699|(1:1701)(1:1714)|1702))|1715|(0)(0)|1702)(2:1716|(1:1718)(2:1719|(2:1721|(1:1726)(1:1725))(2:1727|(2:1729|(1:1734)(1:1733))(2:1735|(1:1737)(2:1738|(1:1740)(2:1741|(1:1743)(2:1744|(3:1759|(6:1767|(1:1769)|1770|(3:1774|(1:1776)(1:1778)|1777)|1779|(2:1781|(1:1783)))(2:1763|(1:1765))|1766)(2:1748|(4:1750|(2:1752|(1:1754))(1:1757)|1755|1756)(1:1758)))))))))|1703|(2:1708|(2:1710|(1:1712)))|1707)))(6:1624|(1:1626)|1627|(1:1629)(2:1650|(1:1652)(2:1653|(1:1655)(2:1656|(1:1658)(2:1659|(2:1661|(1:1663)(1:1664))))))|1630|(3:1642|(3:1644|(1:1646)(1:1648)|1647)|1649)(4:1634|(1:1636)|(1:1640)|1641)))(1:1605)))|1784|(1:1786)(1:1815)|1787|(7:1789|(3:1806|(1:1808)|1809)(2:1793|(1:1795))|1796|(1:1798)(1:1805)|1799|(2:1801|(1:1803))|1804)|1810|(2:1812|(1:1814)))|1582)|(1:1502)|1503|(2:1511|(17:1513|(1:1557)(1:1517)|1518|1519|1520|(1:1556)(5:1526|1527|1528|1529|1530)|1531|(1:1535)|1536|(4:1538|(1:1540)|1541|(1:1543)(1:1544))|1545|1444|1387|(1:1389)(2:1392|(1:1394)(3:1395|1391|1319))|1390|1391|1319))|1558|1519|1520|(2:1522|1552)|1556|1531|(2:1533|1535)|1536|(0)|1545|1444|1387|(0)(0)|1390|1391|1319)(4:1457|(2:1459|(3:(1:1462)(1:1468)|1463|1464)(3:1469|(1:1471)(1:1473)|1472))(2:1474|(2:1479|(1:1481))(1:1478))|1465|(1:1467)))(1:1450))(1:1442)|1443|1444|1387|(0)(0)|1390|1391|1319)(3:1429|(1:1435)(1:1433)|1434))|1409|1387|(0)(0)|1390|1391|1319)|1386|1387|(0)(0)|1390|1391|1319)|1829|(0)(0)|1386|1387|(0)(0)|1390|1391|1319)))|1830|1829|(0)(0)|1386|1387|(0)(0)|1390|1391|1319))|1318|1319)))|1076|(3:1092|(1:1096)|1097)|1098|(10:1100|(1:1102)(2:1288|(1:1290)(2:1291|(1:1293)))|1103|(3:1279|(1:1287)(1:1285)|1286)(6:1107|(3:1109|(1:(1:1112)(1:1254))(1:1255)|1113)(9:1256|(1:1258)(2:1272|(1:1274)(2:1275|(1:1277)(1:1278)))|1259|(1:1261)(1:1271)|1262|(1:1264)(1:1270)|1265|(1:1267)(1:1269)|1268)|1114|(2:1119|(3:1121|(1:1123)(2:1214|(1:1216)(2:1217|(4:1219|(3:1221|(1:1223)(1:1227)|1224)(2:1228|(3:1230|(1:1242)(1:1234)|1235)(3:1243|(1:1251)(1:1249)|1250))|1225|1226)(1:1252)))|1124))|1253|1124)|1125|(2:1129|(1:1131)(1:(4:1133|(1:1135)|1136|(1:1138))))|1139|1140|(2:1143|(1:1145)(88:1146|(5:1148|(4:1150|(1:1152)|1153|(4:1155|1156|(1:1160)|1161))(2:1163|(4:1165|(1:1167)|1168|(1:1170)(1:1171))(4:1172|(1:1181)(3:1176|(1:1178)(1:1180)|1179)|(2:1158|1160)|1161))|1162|(0)|1161)(5:1182|(4:1184|(1:1186)(2:1187|(1:1189)(2:1190|(2:1204|(4:1206|(1:1208)|1209|(1:1211)(1:1212))(1:1213))(2:1194|(1:1196)(2:1197|(1:1199)(3:1200|(1:1202)|1203)))))|(0)|1161)|1156|(0)|1161)|83|(4:85|(1:87)(1:954)|88|(1:90)(1:953))(1:955)|91|(3:93|(1:95)(1:951)|96)(1:952)|97|(1:99)(1:950)|100|(3:102|(1:104)(1:106)|105)|107|(2:109|(1:111)(1:937))(2:938|(2:940|(2:942|(1:944)(1:945))(2:946|(1:948)(1:949))))|112|(1:936)(1:120)|121|(1:(4:899|(1:901)(2:905|(1:907))|902|(1:904))(2:908|(2:910|(1:912))(2:913|(2:915|(1:917))(2:918|(4:920|(2:922|(1:924)(1:928))(1:929)|925|(1:927))))))(4:125|(1:127)|128|(1:130))|131|(1:133)|134|135|136|(1:138)|139|(1:141)|142|(6:144|145|146|147|(1:149)(1:891)|150)(1:895)|151|(1:153)(1:890)|154|(1:156)|157|(1:889)(1:163)|164|(1:166)(1:888)|167|(1:887)(1:171)|172|173|(5:860|(1:862)(1:885)|863|(2:864|(5:866|(1:868)(1:882)|869|(2:880|881)(2:877|878)|879)(1:883))|884)(9:177|(1:179)(1:859)|180|181|(1:183)(1:858)|184|(1:186)(1:857)|187|(2:188|(5:190|(1:192)(1:206)|193|(2:204|205)(2:201|202)|203)(1:207)))|208|(1:210)(1:856)|211|(1:213)|214|(1:222)|223|(2:225|(1:227)(1:228))|229|(3:231|(1:233)(1:718)|234)(1:(7:753|(4:755|(1:757)(1:852)|758|759)(1:853)|(6:761|(1:763)(1:850)|764|(3:766|(1:768)(1:844)|769)(3:845|(1:847)(1:849)|848)|770|771)(1:851)|772|(2:774|(4:776|(3:778|(1:780)(1:782)|781)|783|(3:785|(1:787)(1:789)|788))(5:790|(3:792|(1:794)(1:796)|795)|797|(3:799|(1:801)(1:803)|802)|804))|805|(2:807|(6:809|(1:811)|812|(3:814|(1:816)(1:818)|817)|819|(3:821|(1:823)(1:825)|824))(7:826|(1:828)|829|(3:831|(1:833)(1:835)|834)|836|(3:838|(1:840)(1:842)|841)|843)))(2:725|(1:752)(6:737|(1:751)(2:741|(1:743)(1:750))|744|(1:746)(1:749)|747|748)))|235|(1:717)(1:255)|256|(14:258|(1:284)(1:262)|263|(1:267)|268|(1:270)|271|(1:273)|274|(1:276)|277|(1:279)(1:283)|280|(1:282))|(7:(1:287)|288|(1:290)|291|(1:304)(1:295)|296|(1:300))|305|(1:716)(1:309)|310|(3:316|(1:318)(1:320)|319)|321|(3:(1:651)(1:326)|327|(2:328|(1:330)(1:331)))(1:(16:678|679|(2:683|(12:685|686|687|688|689|690|691|692|693|(1:703)(1:697)|698|(2:699|(1:701)(1:702))))|712|686|687|688|689|690|691|692|693|(1:695)|703|698|(3:699|(0)(0)|701))(2:655|(4:660|(1:670)(1:664)|665|(2:666|(1:668)(1:669)))(1:659)))|332|(1:334)|335|336|337|(1:339)(1:649)|340|341|342|343|(2:345|(1:361)(6:349|350|351|352|353|354))|362|363|(4:615|616|(3:618|(2:641|642)|639)|643)|365|(2:613|614)(5:369|(3:603|(1:605)|380)|373|(1:599)(1:379)|380)|381|(8:582|(2:585|586)|587|588|589|(1:591)(1:595)|592|593)(6:385|(2:387|(1:391))|392|393|394|395)|396|397|398|399|400|(9:(8:405|(1:407)|408|(1:410)|411|(1:453)(1:(2:447|(1:449)(1:450))(2:422|(1:424)(2:430|(1:432)(2:433|(3:435|(1:(1:438)(1:440))(1:441)|439)(1:442)))))|425|(2:427|(1:429)))|454|(3:458|(1:(1:467)(2:460|(1:462)(2:463|464)))|(1:466))|468|(3:472|(1:(1:481)(2:474|(1:476)(2:477|478)))|(1:480))|482|(2:488|(1:490))|491|(4:495|(1:497)|498|499))(9:(8:520|(1:522)|523|(4:525|(1:527)|528|(1:530))|531|(1:533)|534|(1:536)(2:537|(1:539)))|540|(4:544|(1:546)|547|548)|549|(4:553|(1:555)|556|557)|558|(4:562|(1:564)|565|566)|567|(1:571))|500|(3:(1:514)(1:509)|510|(1:512)(1:513))|515|516))|1142)|1294|1103|(1:1105)|1279|(1:1281)|1287|1286|1125|(3:1127|1129|(0)(0))|1139|1140|(0)|1142)))|1887|(2:1889|(2:1891|(22:1893|(1:1895)|1050|1051|(0)(0)|1076|(10:1078|1080|1082|1084|1086|1088|1090|1092|(2:1094|1096)|1097)|1098|(0)|1294|1103|(0)|1279|(0)|1287|1286|1125|(0)|1139|1140|(0)|1142)))|1897|(22:1899|(1:1901)|1050|1051|(0)(0)|1076|(0)|1098|(0)|1294|1103|(0)|1279|(0)|1287|1286|1125|(0)|1139|1140|(0)|1142)|1903|(1:1905)|1051|(0)(0)|1076|(0)|1098|(0)|1294|1103|(0)|1279|(0)|1287|1286|1125|(0)|1139|1140|(0)|1142)|1907|(2:1909|(1:1911))|1887|(0)|1897|(0)|1903|(0)|1051|(0)(0)|1076|(0)|1098|(0)|1294|1103|(0)|1279|(0)|1287|1286|1125|(0)|1139|1140|(0)|1142))|1018|1019|(2:1021|1023)|1024|(0)(0)|1037|(0)|1907|(0)|1887|(0)|1897|(0)|1903|(0)|1051|(0)(0)|1076|(0)|1098|(0)|1294|1103|(0)|1279|(0)|1287|1286|1125|(0)|1139|1140|(0)|1142)|82|83|(0)(0)|91|(0)(0)|97|(0)(0)|100|(0)|107|(0)(0)|112|(1:114)|930|932|936|121|(1:123)|(0)(0)|131|(0)|134|135|136|(0)|139|(0)|142|(0)(0)|151|(0)(0)|154|(0)|157|(1:159)|889|164|(0)(0)|167|(1:169)|887|172|173|(1:175)|860|(0)(0)|863|(3:864|(0)(0)|879)|884|208|(0)(0)|211|(0)|214|(68:216|218|220|222|223|(0)|229|(0)(0)|235|(1:237)|717|256|(0)|(0)|305|(1:307)|716|310|(49:312|314|316|(0)(0)|319|321|(0)(0)|332|(0)|335|336|337|(0)(0)|340|341|342|343|(0)|362|363|(0)|365|(1:367)|607|609|611|613|614|381|(1:383)|580|582|(2:585|586)|587|588|589|(0)(0)|592|593|396|397|398|399|400|(0)(0)|500|(6:502|504|(1:507)|514|510|(0)(0))|515|516)|714|314|316|(0)(0)|319|321|(0)(0)|332|(0)|335|336|337|(0)(0)|340|341|342|343|(0)|362|363|(0)|365|(0)|607|609|611|613|614|381|(0)|580|582|(0)|587|588|589|(0)(0)|592|593|396|397|398|399|400|(0)(0)|500|(0)|515|516)|854|218|220|222|223|(0)|229|(0)(0)|235|(0)|717|256|(0)|(0)|305|(0)|716|310|(0)|714|314|316|(0)(0)|319|321|(0)(0)|332|(0)|335|336|337|(0)(0)|340|341|342|343|(0)|362|363|(0)|365|(0)|607|609|611|613|614|381|(0)|580|582|(0)|587|588|589|(0)(0)|592|593|396|397|398|399|400|(0)(0)|500|(0)|515|516) */
    /* JADX WARN: Can't wrap try/catch for region: R(15:(2:678|679)|(2:683|(12:685|686|687|688|689|690|691|692|693|(1:703)(1:697)|698|(2:699|(1:701)(1:702))))|712|686|687|688|689|690|691|692|693|(1:695)|703|698|(3:699|(0)(0)|701)) */
    /* JADX WARN: Can't wrap try/catch for region: R(16:678|679|(2:683|(12:685|686|687|688|689|690|691|692|693|(1:703)(1:697)|698|(2:699|(1:701)(1:702))))|712|686|687|688|689|690|691|692|693|(1:695)|703|698|(3:699|(0)(0)|701)) */
    /* JADX WARN: Code restructure failed: missing block: B:1049:0x062d, code lost:
    
        if (r3.reply_to_msg_id == 0) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1573:0x0b2b, code lost:
    
        if (r42.id == r14) goto L576;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1592:0x0b7f, code lost:
    
        if (r51.S != false) goto L595;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1713:0x0f8b, code lost:
    
        if (dc7.a3(r51.i1.k.rich_message.blocks.get(0)) != false) goto L785;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1819:0x0b39, code lost:
    
        if (qe2.n0(r51.k2) == false) goto L576;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1821:0x0b41, code lost:
    
        if (lt4.k(r51.i1) != false) goto L576;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1896:0x0653, code lost:
    
        if (r2.post_messages == false) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1902:0x065f, code lost:
    
        if (r2.kicked != false) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1906:0x0669, code lost:
    
        if (r51.S == false) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1912:0x0639, code lost:
    
        if (r51.V0 != 0) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:573:0x250d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:596:0x24a3, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:597:0x24a4, code lost:
    
        r8 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:606:0x2418, code lost:
    
        if (qe2.g(r51.I0, r51.k2) != false) goto L1768;
     */
    /* JADX WARN: Code restructure failed: missing block: B:645:0x2515, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:646:0x2516, code lost:
    
        r14 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:647:0x237f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:706:0x222e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:707:0x222f, code lost:
    
        r8 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:708:0x2231, code lost:
    
        r2 = r42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:709:0x2237, code lost:
    
        ug4.f(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:710:0x2234, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:896:0x1a6a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:897:0x1a6b, code lost:
    
        r32 = 36.0f;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1026:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x17c2  */
    /* JADX WARN: Removed duplicated region for block: B:1039:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:1053:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:1078:0x12f5  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x17df  */
    /* JADX WARN: Removed duplicated region for block: B:1100:0x1370  */
    /* JADX WARN: Removed duplicated region for block: B:1105:0x139a  */
    /* JADX WARN: Removed duplicated region for block: B:1127:0x1531  */
    /* JADX WARN: Removed duplicated region for block: B:1131:0x1542  */
    /* JADX WARN: Removed duplicated region for block: B:1132:0x154b  */
    /* JADX WARN: Removed duplicated region for block: B:1143:0x1589  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x187e  */
    /* JADX WARN: Removed duplicated region for block: B:1158:0x16ea  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x18a2  */
    /* JADX WARN: Removed duplicated region for block: B:1281:0x14fc  */
    /* JADX WARN: Removed duplicated region for block: B:1298:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x1969  */
    /* JADX WARN: Removed duplicated region for block: B:1385:0x097d  */
    /* JADX WARN: Removed duplicated region for block: B:1389:0x11e3  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x197d  */
    /* JADX WARN: Removed duplicated region for block: B:1392:0x11ee  */
    /* JADX WARN: Removed duplicated region for block: B:1396:0x0982  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x1982 A[Catch: Exception -> 0x1a6a, TryCatch #4 {Exception -> 0x1a6a, blocks: (B:136:0x1974, B:139:0x197e, B:141:0x1982, B:142:0x198c, B:144:0x1990), top: B:135:0x1974 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x1990 A[Catch: Exception -> 0x1a6a, TRY_LEAVE, TryCatch #4 {Exception -> 0x1a6a, blocks: (B:136:0x1974, B:139:0x197e, B:141:0x1982, B:142:0x198c, B:144:0x1990), top: B:135:0x1974 }] */
    /* JADX WARN: Removed duplicated region for block: B:1533:0x116f  */
    /* JADX WARN: Removed duplicated region for block: B:1538:0x1180  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x19cb  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x19d4 A[Catch: Exception -> 0x1a68, TryCatch #13 {Exception -> 0x1a68, blocks: (B:147:0x1998, B:150:0x19ac, B:151:0x19b8, B:154:0x19ce, B:156:0x19d4, B:157:0x19e0, B:159:0x19f3, B:161:0x19f9, B:164:0x1a0a, B:166:0x1a0e, B:167:0x1a48, B:169:0x1a4c, B:171:0x1a53, B:172:0x1a5c, B:888:0x1a27), top: B:146:0x1998 }] */
    /* JADX WARN: Removed duplicated region for block: B:1595:0x0b8d  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x19f3 A[Catch: Exception -> 0x1a68, TryCatch #13 {Exception -> 0x1a68, blocks: (B:147:0x1998, B:150:0x19ac, B:151:0x19b8, B:154:0x19ce, B:156:0x19d4, B:157:0x19e0, B:159:0x19f3, B:161:0x19f9, B:164:0x1a0a, B:166:0x1a0e, B:167:0x1a48, B:169:0x1a4c, B:171:0x1a53, B:172:0x1a5c, B:888:0x1a27), top: B:146:0x1998 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x1a0e A[Catch: Exception -> 0x1a68, TryCatch #13 {Exception -> 0x1a68, blocks: (B:147:0x1998, B:150:0x19ac, B:151:0x19b8, B:154:0x19ce, B:156:0x19d4, B:157:0x19e0, B:159:0x19f3, B:161:0x19f9, B:164:0x1a0a, B:166:0x1a0e, B:167:0x1a48, B:169:0x1a4c, B:171:0x1a53, B:172:0x1a5c, B:888:0x1a27), top: B:146:0x1998 }] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x1a4c A[Catch: Exception -> 0x1a68, TryCatch #13 {Exception -> 0x1a68, blocks: (B:147:0x1998, B:150:0x19ac, B:151:0x19b8, B:154:0x19ce, B:156:0x19d4, B:157:0x19e0, B:159:0x19f3, B:161:0x19f9, B:164:0x1a0a, B:166:0x1a0e, B:167:0x1a48, B:169:0x1a4c, B:171:0x1a53, B:172:0x1a5c, B:888:0x1a27), top: B:146:0x1998 }] */
    /* JADX WARN: Removed duplicated region for block: B:1701:0x0d8e  */
    /* JADX WARN: Removed duplicated region for block: B:1714:0x0d92  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x1a8e  */
    /* JADX WARN: Removed duplicated region for block: B:1889:0x0643  */
    /* JADX WARN: Removed duplicated region for block: B:1899:0x0659  */
    /* JADX WARN: Removed duplicated region for block: B:1905:0x0667  */
    /* JADX WARN: Removed duplicated region for block: B:1909:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:1915:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:1970:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:1979:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x1cb7  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x1ce3  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x1cf0  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x1d1c  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x1d44  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x206e  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x20a7  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x2131  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x2185  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x2198  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x21b0  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x21b3  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x21c4  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x22a6  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x22c5 A[Catch: Exception -> 0x2314, TryCatch #8 {Exception -> 0x2314, blocks: (B:337:0x22bf, B:339:0x22c5, B:649:0x2311), top: B:336:0x22bf }] */
    /* JADX WARN: Removed duplicated region for block: B:345:0x232a A[Catch: Exception -> 0x237f, TryCatch #10 {Exception -> 0x237f, blocks: (B:343:0x2324, B:345:0x232a, B:347:0x232e, B:349:0x2352, B:354:0x2378, B:359:0x2332, B:361:0x2338), top: B:342:0x2324 }] */
    /* JADX WARN: Removed duplicated region for block: B:367:0x23d9 A[Catch: Exception -> 0x24d9, TRY_ENTER, TRY_LEAVE, TryCatch #12 {Exception -> 0x24d9, blocks: (B:616:0x2387, B:618:0x2399, B:620:0x239f, B:622:0x23a3, B:624:0x23ab, B:626:0x23b1, B:628:0x23b5, B:630:0x23b9, B:632:0x23bd, B:634:0x23c1, B:636:0x23c5, B:641:0x23cf, B:367:0x23d9, B:371:0x23fc, B:375:0x2420, B:377:0x2424, B:379:0x2437, B:383:0x246b, B:387:0x24ae, B:389:0x24bf, B:391:0x24c5, B:582:0x2475, B:585:0x247b, B:603:0x2408, B:605:0x2410, B:609:0x23e3, B:611:0x23e7, B:613:0x23ec), top: B:615:0x2387 }] */
    /* JADX WARN: Removed duplicated region for block: B:383:0x246b A[Catch: Exception -> 0x24d9, TRY_ENTER, TRY_LEAVE, TryCatch #12 {Exception -> 0x24d9, blocks: (B:616:0x2387, B:618:0x2399, B:620:0x239f, B:622:0x23a3, B:624:0x23ab, B:626:0x23b1, B:628:0x23b5, B:630:0x23b9, B:632:0x23bd, B:634:0x23c1, B:636:0x23c5, B:641:0x23cf, B:367:0x23d9, B:371:0x23fc, B:375:0x2420, B:377:0x2424, B:379:0x2437, B:383:0x246b, B:387:0x24ae, B:389:0x24bf, B:391:0x24c5, B:582:0x2475, B:585:0x247b, B:603:0x2408, B:605:0x2410, B:609:0x23e3, B:611:0x23e7, B:613:0x23ec), top: B:615:0x2387 }] */
    /* JADX WARN: Removed duplicated region for block: B:402:0x2533  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x2858  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x2897  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x289d  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x2754  */
    /* JADX WARN: Removed duplicated region for block: B:584:0x2479 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:591:0x248f  */
    /* JADX WARN: Removed duplicated region for block: B:595:0x2492  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x2387 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:649:0x2311 A[Catch: Exception -> 0x2314, TRY_LEAVE, TryCatch #8 {Exception -> 0x2314, blocks: (B:337:0x22bf, B:339:0x22c5, B:649:0x2311), top: B:336:0x22bf }] */
    /* JADX WARN: Removed duplicated region for block: B:652:0x21e5  */
    /* JADX WARN: Removed duplicated region for block: B:695:0x2246  */
    /* JADX WARN: Removed duplicated region for block: B:701:0x2256 A[LOOP:12: B:699:0x2251->B:701:0x2256, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:702:0x22a2 A[EDGE_INSN: B:702:0x22a2->B:332:0x22a2 BREAK  A[LOOP:12: B:699:0x2251->B:701:0x2256], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:719:0x1d7c  */
    /* JADX WARN: Removed duplicated region for block: B:856:0x1cce  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x1704  */
    /* JADX WARN: Removed duplicated region for block: B:862:0x1c03  */
    /* JADX WARN: Removed duplicated region for block: B:866:0x1c68  */
    /* JADX WARN: Removed duplicated region for block: B:883:0x1cb0 A[EDGE_INSN: B:883:0x1cb0->B:884:0x1cb0 BREAK  A[LOOP:13: B:864:0x1c63->B:879:0x1c9c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:885:0x1c24  */
    /* JADX WARN: Removed duplicated region for block: B:888:0x1a27 A[Catch: Exception -> 0x1a68, TryCatch #13 {Exception -> 0x1a68, blocks: (B:147:0x1998, B:150:0x19ac, B:151:0x19b8, B:154:0x19ce, B:156:0x19d4, B:157:0x19e0, B:159:0x19f3, B:161:0x19f9, B:164:0x1a0a, B:166:0x1a0e, B:167:0x1a48, B:169:0x1a4c, B:171:0x1a53, B:172:0x1a5c, B:888:0x1a27), top: B:146:0x1998 }] */
    /* JADX WARN: Removed duplicated region for block: B:890:0x19cd  */
    /* JADX WARN: Removed duplicated region for block: B:895:0x19b6  */
    /* JADX WARN: Removed duplicated region for block: B:899:0x18ce  */
    /* JADX WARN: Removed duplicated region for block: B:908:0x1903  */
    /* JADX WARN: Removed duplicated region for block: B:938:0x1809  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x1764  */
    /* JADX WARN: Removed duplicated region for block: B:950:0x17a3  */
    /* JADX WARN: Removed duplicated region for block: B:952:0x178e  */
    /* JADX WARN: Removed duplicated region for block: B:955:0x1754  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x1793  */
    /* JADX WARN: Type inference failed for: r0v100, types: [android.graphics.drawable.Drawable[]] */
    /* JADX WARN: Type inference failed for: r0v690 */
    /* JADX WARN: Type inference failed for: r0v691 */
    /* JADX WARN: Type inference failed for: r12v31, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r4v282, types: [android.text.StaticLayout] */
    /* JADX WARN: Type inference failed for: r51v0, types: [android.view.View, yi3] */
    /* JADX WARN: Type inference failed for: r5v250, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r5v251, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r6v119, types: [android.graphics.drawable.Drawable[]] */
    /* JADX WARN: Type inference failed for: r6v126 */
    /* JADX WARN: Type inference failed for: r6v231 */
    /* JADX WARN: Type inference failed for: r6v232 */
    /* JADX WARN: Type inference failed for: r6v233 */
    /* JADX WARN: Type inference failed for: r6v234 */
    /* JADX WARN: Type inference failed for: r7v122, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r7v124, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v58, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r9v67, types: [android.text.SpannableStringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void w() {
        int i;
        float f;
        float f2;
        boolean z;
        char c;
        String str;
        CharSequence charSequence;
        long j;
        boolean z2;
        int i2;
        d1c d1cVar;
        bxb bxbVar;
        String str2;
        int i3;
        boolean z3;
        CharSequence charSequence2;
        String str3;
        String L0;
        CharSequence charSequence3;
        boolean z4;
        ArrayList<TLRPC.MessageEntity> arrayList;
        qoc qocVar;
        CharSequence charSequence4;
        int i4;
        boolean z5;
        CharSequence charSequence5;
        CharSequence charSequence6;
        CharSequence charSequence7;
        bxb O0;
        bxb bxbVar2;
        String str4;
        boolean z6;
        dc7 dc7Var;
        String str5;
        CharSequence charSequence8;
        CharSequence charSequence9;
        CharSequence O2;
        TLRPC.Message message;
        CharSequence charSequence10;
        char c2;
        String str6;
        CharSequence charSequence11;
        boolean V;
        char c3;
        int i5;
        String G;
        CharSequence charSequence12;
        dc7 dc7Var2;
        TLRPC.Message message2;
        String str7;
        int i6;
        CharSequence l;
        CharSequence charSequence13;
        CharSequence z1;
        k2d k2dVar;
        dc7 dc7Var3;
        k2d k2dVar2;
        CharSequence charSequence14;
        CharSequence L;
        String str8;
        String str9;
        String str10;
        String str11;
        CharSequence charSequence15;
        String str12;
        iic iicVar;
        ArrayList<cic> arrayList2;
        CharSequence charSequence16;
        String str13;
        dc7 dc7Var4;
        boolean z7;
        String str14;
        String str15;
        mk7 w1;
        String str16;
        String str17;
        String str18;
        CharSequence V2;
        CharSequence charSequence17;
        String str19;
        int i7;
        CharSequence charSequence18;
        CharSequence charSequence19;
        CharSequence charSequence20;
        String str20;
        String str21;
        CharSequence j2;
        CharSequence charSequence21;
        int i8;
        boolean z8;
        String str22;
        String str23;
        String str24;
        String str25;
        boolean z9;
        boolean z10;
        dc7 dc7Var5;
        TLRPC.Message message3;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        dc7 dc7Var6;
        int i9;
        int i10;
        int A;
        byte b;
        boolean z11;
        float f3;
        float f4;
        float f5;
        float f6;
        int M;
        int M2;
        int M3;
        int i11;
        ImageReceiver[] imageReceiverArr;
        int i12;
        int i13;
        zia ziaVar;
        float f7;
        boolean z12;
        int max;
        boolean X;
        int M4;
        int i14;
        ImageReceiver[] imageReceiverArr2;
        dc7 dc7Var7;
        CharSequence charSequence22;
        byte b2;
        StaticLayout staticLayout;
        boolean z13;
        int lineCount;
        int lineCount2;
        int lineCount3;
        StaticLayout staticLayout2;
        float primaryHorizontal;
        float primaryHorizontal2;
        int i15;
        int lineCount4;
        int lineCount5;
        int lineCount6;
        CharSequence charSequence23;
        CharSequence charSequence24;
        CharSequence charSequence25;
        CharSequence z14;
        dc7 dc7Var8;
        zia ziaVar2;
        float f8;
        int M5;
        int M6;
        zia ziaVar3;
        int M7;
        StaticLayout staticLayout3;
        CharSequence z15;
        boolean z16;
        CharSequence charSequence26;
        String str26;
        SpannableStringBuilder N;
        if (this.m0) {
            return;
        }
        if (this.Q0 && !this.M4.a() && this.M0 == 0 && this.N0 == 0 && this.l2 == null) {
            return;
        }
        if (!this.v2) {
            boolean z17 = apa.a;
        }
        yle.y0[0].setTextSize(nm.M(17.0f));
        yle.z0[0].setTextSize(nm.M(17.0f));
        yle.C0[0].setTextSize(nm.M(16.0f));
        yle.E0[0].setTextSize(nm.M(16.0f));
        boolean z18 = true;
        yle.y0[1].setTextSize(nm.M(16.0f));
        yle.z0[1].setTextSize(nm.M(16.0f));
        yle.C0[1].setTextSize(nm.M(15.0f));
        yle.E0[1].setTextSize(nm.M(15.0f));
        TextPaint textPaint = yle.C0[1];
        int u0 = yle.u0(yle.c9, this.N4);
        textPaint.linkColor = u0;
        textPaint.setColor(u0);
        this.H0 = true;
        this.P4 = (byte) 18;
        this.P0 = 0;
        String str27 = null;
        CharSequence G1 = (X() || !(this.Q0 || this.S)) ? null : mk7.w1(this.I0).G1(this.K0, getTopicId(), true);
        this.d0 = yle.C0[this.H0 ? 1 : 0];
        this.K2 = false;
        this.n4 = false;
        this.o4 = false;
        this.p4 = false;
        this.A0 = false;
        this.B0 = false;
        this.t4 = (byte) 0;
        this.D3 = false;
        this.U1 = 0;
        this.V1 = false;
        this.H2 = false;
        boolean z19 = (faf.D(this.j2) || this.y2) ? false : true;
        this.n2 = -1;
        if (!X()) {
            this.l3 = null;
        }
        setOpenBotButton(false);
        if ((this.v2 || apa.l1) && this.M0 == 0 && !X() && !R()) {
            this.c0 = false;
            i = 2;
        } else {
            this.c0 = true;
            i = 1;
        }
        dc7 dc7Var9 = this.i1;
        if (dc7Var9 != null) {
            dc7Var9.w6(false);
        }
        dc7 dc7Var10 = this.i1;
        CharSequence charSequence27 = dc7Var10 != null ? dc7Var10.v : null;
        if (charSequence27 instanceof Spannable) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence27);
            f2 = 16.0f;
            f = 17.0f;
            for (a7f a7fVar : (a7f[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), a7f.class)) {
                spannableStringBuilder.removeSpan(a7fVar);
            }
            for (z6f z6fVar : (z6f[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), z6f.class)) {
                spannableStringBuilder.removeSpan(z6fVar);
            }
            charSequence27 = spannableStringBuilder;
        } else {
            f = 17.0f;
            f2 = 16.0f;
        }
        this.l1 = charSequence27;
        if (this.I) {
            this.D3 = true;
            z = false;
            z19 = false;
        } else {
            z = true;
        }
        ti3 ti3Var = this.J0;
        boolean z20 = z;
        if (ti3Var != null) {
            if (ti3Var.g == 2) {
                this.K2 = true;
                if (this.v2 || apa.l1) {
                    this.O2 = nm.M(12.5f);
                    if (fj6.a0) {
                        this.N2 = (getMeasuredWidth() - nm.M(this.L + 6)) - yle.X0.getIntrinsicWidth();
                        this.B2 = nm.M(22.0f);
                    } else {
                        this.N2 = nm.M(this.L + 6);
                        this.B2 = yle.X0.getIntrinsicWidth() + nm.M(this.L + 10);
                    }
                } else {
                    this.O2 = nm.M(16.5f);
                    if (fj6.a0) {
                        this.N2 = (getMeasuredWidth() - nm.M(this.L + 4)) - yle.X0.getIntrinsicWidth();
                        this.B2 = nm.M(18.0f);
                    } else {
                        this.N2 = nm.M(this.L + 4);
                        this.B2 = yle.X0.getIntrinsicWidth() + nm.M(this.L + 8);
                    }
                }
            } else {
                this.n4 = !this.q1 && ti3Var.i;
                if (this.v2 || apa.l1) {
                    if (fj6.a0) {
                        this.B2 = nm.M(22.0f);
                    } else {
                        this.B2 = nm.M(this.L + 6);
                    }
                } else if (fj6.a0) {
                    this.B2 = nm.M(18.0f);
                } else {
                    this.B2 = nm.M(this.L + 4);
                }
            }
            ti3 ti3Var2 = this.J0;
            if (ti3Var2.g == 1) {
                L0 = fj6.L0(2131750383);
                ti3 ti3Var3 = this.J0;
                if (ti3Var3.j) {
                    this.d0 = yle.E0[this.H0 ? 1 : 0];
                    N = N(i, this.i1.v, null);
                    N.setSpan(new bt4(yle.i9, this.N4), 0, N.length(), 33);
                } else {
                    String str28 = ti3Var3.b;
                    if (str28.length() > 150) {
                        str28 = str28.substring(0, ex7.f2);
                    }
                    N = (this.v2 || apa.l1) ? N(i, str28, L0) : N(i, str28.replace('\n', ' '), L0);
                }
                CharSequence l2 = oz3.l(N, yle.C0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
                z16 = false;
                charSequence26 = l2;
            } else {
                String str29 = ti3Var2.b;
                if (ti3Var2.j) {
                    this.d0 = yle.E0[this.H0 ? 1 : 0];
                }
                z16 = true;
                L0 = null;
                charSequence26 = str29;
            }
            c = '\n';
            str16 = fj6.e1(this.J0.h);
            byte b3 = this.J0.d;
            if (b3 != 0) {
                this.K3 = true;
                str26 = String.format("%d", Integer.valueOf(b3));
            } else {
                this.K3 = false;
                str26 = null;
            }
            ti3 ti3Var4 = this.J0;
            int i16 = ti3Var4.k;
            if (i16 == 2) {
                this.U2 = true;
                this.V2 = true;
                this.W2 = false;
            } else if (i16 == 1) {
                this.U2 = false;
                this.V2 = true;
                this.W2 = false;
            } else {
                this.W2 = false;
                this.U2 = false;
                this.V2 = false;
            }
            this.x3 = false;
            charSequence18 = ti3Var4.a;
            charSequence21 = charSequence26;
            z18 = z16;
            str20 = str26;
            str19 = null;
            str3 = null;
            z5 = z20;
            charSequence17 = "";
            i7 = -1;
        } else {
            c = '\n';
            if (this.v2 || apa.l1) {
                if (fj6.a0) {
                    this.B2 = nm.M(22.0f);
                } else {
                    this.B2 = nm.M(this.L + 6);
                }
            } else if (fj6.a0) {
                this.B2 = nm.M(18.0f);
            } else {
                this.B2 = nm.M(this.L + 4);
            }
            TLRPC.EncryptedChat encryptedChat = this.l2;
            int i17 = this.M0;
            if (encryptedChat != null) {
                if (i17 == 0) {
                    this.K2 = true;
                    if (this.v2 || apa.l1) {
                        this.O2 = nm.M(12.5f);
                        if (fj6.a0) {
                            this.N2 = (getMeasuredWidth() - nm.M(this.L + 6)) - yle.X0.getIntrinsicWidth();
                            this.B2 = nm.M(22.0f);
                        } else {
                            this.N2 = nm.M(this.L + 6);
                            this.B2 = yle.X0.getIntrinsicWidth() + nm.M(this.L + 10);
                        }
                    } else {
                        this.O2 = nm.M(16.5f);
                        if (fj6.a0) {
                            this.N2 = (getMeasuredWidth() - nm.M(this.L + 4)) - yle.X0.getIntrinsicWidth();
                            this.B2 = nm.M(18.0f);
                        } else {
                            this.N2 = nm.M(this.L + 4);
                            this.B2 = yle.X0.getIntrinsicWidth() + nm.M(this.L + 8);
                        }
                    }
                }
            } else if (i17 == 0 && !this.S) {
                bxb bxbVar3 = this.k2;
                if (bxbVar3 != null) {
                    long c4 = gj3.c(bxbVar3);
                    bxb bxbVar4 = this.k2;
                    if (bxbVar4.scam) {
                        this.t4 = (byte) 1;
                        yle.d1.a();
                    } else if (bxbVar4.fake) {
                        this.t4 = (byte) 2;
                        yle.e1.a();
                    } else if (gj3.f(bxbVar4.emoji_status) != 0) {
                        this.p4 = true;
                        this.H2 = true;
                        an anVar = this.r4;
                        anVar.a = fj6.a0;
                        anVar.j(gj3.f(this.k2.emoji_status), false);
                        this.r4.m(gj3.A(this.k2.emoji_status), false);
                    } else {
                        boolean z21 = this.q1;
                        this.n4 = !z21 && this.k2.verified;
                        this.o4 = (z21 || this.k2.bot_verification_icon == 0) ? false : true;
                    }
                    charSequence = charSequence27;
                    j = c4;
                    str = "%d";
                } else {
                    k2d k2dVar3 = this.j2;
                    if (k2dVar3 != null) {
                        j = gj3.c(k2dVar3);
                        k2d k2dVar4 = this.j2;
                        if (k2dVar4.scam) {
                            this.t4 = (byte) 1;
                            yle.d1.a();
                        } else if (k2dVar4.fake) {
                            this.t4 = (byte) 2;
                            yle.e1.a();
                        } else {
                            if (this.l2 == null) {
                                charSequence = charSequence27;
                                if (gj3.B(this.K0)) {
                                    str = "%d";
                                } else {
                                    str = "%d";
                                    if (mk7.w1(this.I0).v2(this.j2.id)) {
                                        this.t4 = (byte) 3;
                                        yle.f1.a();
                                        if (this.t4 != 3) {
                                            mk7.w1(this.I0);
                                            if (mk7.J2(this.j2)) {
                                                long j3 = t9f.h(this.I0).n;
                                                long j4 = this.j2.id;
                                                if (j3 != j4 && j4 != 0) {
                                                    z2 = true;
                                                    this.p4 = z2;
                                                    if (z2) {
                                                        Long h = faf.h(this.j2);
                                                        an anVar2 = this.r4;
                                                        anVar2.a = fj6.a0;
                                                        if (h != null) {
                                                            this.H2 = true;
                                                            anVar2.j(h.longValue(), false);
                                                            this.r4.m(gj3.A(this.j2.emoji_status), false);
                                                        } else {
                                                            this.H2 = true;
                                                            anVar2.g(hv8.d().e, false);
                                                            this.r4.m(false, false);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        z2 = false;
                                        this.p4 = z2;
                                        if (z2) {
                                        }
                                    }
                                }
                            } else {
                                str = "%d";
                                charSequence = charSequence27;
                            }
                            boolean z22 = this.q1;
                            this.n4 = !z22 && this.j2.verified;
                            this.o4 = (z22 || faf.D(this.j2) || this.j2.bot_verification_icon == 0) ? false : true;
                            if (this.t4 != 3) {
                            }
                            z2 = false;
                            this.p4 = z2;
                            if (z2) {
                            }
                        }
                        str = "%d";
                        charSequence = charSequence27;
                        if (this.t4 != 3) {
                        }
                        z2 = false;
                        this.p4 = z2;
                        if (z2) {
                        }
                    } else {
                        str = "%d";
                        charSequence = charSequence27;
                        j = 0;
                    }
                }
                if (j != 0 && this.o4) {
                    this.s4.j(j, false);
                }
                i2 = this.U0;
                if (i2 == 0 && (dc7Var6 = this.i1) != null) {
                    i2 = dc7Var6.k.date;
                }
                if (!this.S) {
                    boolean z23 = zz6.e0(this.I0).V(this.K0, (long) getTopicId()) != null;
                    this.o2 = z23;
                    d1c U = !z23 ? zz6.e0(this.I0).U(this.K0, getTopicId()) : null;
                    this.p2 = U;
                    if (U != null && TextUtils.isEmpty(U.message)) {
                        this.p2 = null;
                    }
                } else if (this.Q0 || this.v0) {
                    boolean z24 = zz6.e0(this.I0).V(this.K0, (long) getTopicId()) != null;
                    this.o2 = z24;
                    this.p2 = !z24 ? zz6.e0(this.I0).U(this.K0, 0L) : null;
                } else {
                    this.o2 = false;
                    this.p2 = null;
                }
                if (!this.o2) {
                    d1c d1cVar2 = this.p2;
                    if (d1cVar2 != null) {
                        if (d1cVar2 != null && TextUtils.isEmpty(d1cVar2.message)) {
                            d1c d1cVar3 = this.p2;
                            if (d1cVar3.rich_message == null) {
                                k9c k9cVar = d1cVar3.reply_to;
                                if (k9cVar != null) {
                                }
                                this.p2 = null;
                                this.o2 = false;
                                str2 = "d ";
                                if (!X()) {
                                    this.p2 = null;
                                    this.o2 = false;
                                    this.b0 = true;
                                    k0();
                                    L0 = qe2.p0(this.k2) ? null : nm.V(getMessageNameString());
                                    if (qe2.p0(this.k2)) {
                                        if (i == 1) {
                                            i = 2;
                                        }
                                        L0 = null;
                                        if (i == 3) {
                                            i = 4;
                                        }
                                    }
                                    charSequence6 = O();
                                    dc7 dc7Var11 = this.i1;
                                    String Q = this.i1 != null ? Q(i, L0, dc7Var11 != null ? mk7.w1(dc7Var11.K1).I1(this.i1.k.restriction_reason) : null, true) : "";
                                    String str30 = Q;
                                    if (this.h0) {
                                        int length = Q.length();
                                        str30 = Q;
                                        str30 = Q;
                                        if (length >= 0 && L0 != null) {
                                            ?? valueOf = SpannableStringBuilder.valueOf(Q);
                                            valueOf.setSpan(new bt4(yle.R8, this.N4), 0, Math.min(valueOf.length(), L0.length() + 1), 0);
                                            str30 = valueOf;
                                        }
                                    }
                                    this.d0 = yle.C0[this.H0 ? 1 : 0];
                                    str3 = null;
                                    z5 = z20;
                                    charSequence5 = "";
                                    i4 = -1;
                                    str27 = str30;
                                } else if (TextUtils.isEmpty(this.L0)) {
                                    if (G1 != null) {
                                        this.m2 = G1;
                                        int intValue = mk7.w1(this.I0).H1(this.K0, getTopicId()).intValue();
                                        this.n2 = intValue;
                                        xbb s0 = yle.s0(intValue);
                                        int M8 = s0 != null ? nm.M(3.0f) + s0.getIntrinsicWidth() : 0;
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                        CharSequence replace = TextUtils.replace(G1, new String[]{"..."}, new String[]{""});
                                        int indexOf = this.n2 == 5 ? replace.toString().indexOf("**oo**") : -1;
                                        if (indexOf >= 0) {
                                            spannableStringBuilder2.append(replace).setSpan(new wi3(yle.s0(this.n2).getIntrinsicWidth()), indexOf, indexOf + 6, 0);
                                        } else {
                                            spannableStringBuilder2.append((CharSequence) " ").append(replace).setSpan(new wi3(M8), 0, 1, 0);
                                        }
                                        i3 = indexOf;
                                        z3 = false;
                                        charSequence2 = spannableStringBuilder2;
                                    } else {
                                        this.m2 = null;
                                        this.n2 = -1;
                                        i3 = -1;
                                        z3 = true;
                                        charSequence2 = "";
                                    }
                                    if (this.o2 || this.p2 != null) {
                                        str3 = null;
                                        L0 = fj6.L0(2131751265);
                                        d1c d1cVar4 = this.p2;
                                        if (d1cVar4 == null || !TextUtils.isEmpty(d1cVar4.message) || this.p2.rich_message != null) {
                                            d1c d1cVar5 = this.p2;
                                            if (d1cVar5 != null && (qocVar = d1cVar5.rich_message) != null) {
                                                charSequence3 = dc7.f0(qocVar, ex7.f2);
                                            } else if (this.o2) {
                                                charSequence3 = fj6.L0(2131753935);
                                            } else if (d1cVar5 != null) {
                                                String str31 = d1cVar5.message;
                                                int length2 = str31.length();
                                                charSequence3 = str31;
                                                if (length2 > 150) {
                                                    charSequence3 = str31.subSequence(0, ex7.f2);
                                                }
                                            } else {
                                                charSequence3 = "";
                                            }
                                            SpannableString spannableString = new SpannableString(charSequence3);
                                            d1c d1cVar6 = this.p2;
                                            if (d1cVar6 != null) {
                                                zz6.h(d1cVar6, spannableString);
                                                d1c d1cVar7 = this.p2;
                                                if (d1cVar7 != null && (arrayList = d1cVar7.entities) != null) {
                                                    TextPaint textPaint2 = this.d0;
                                                    zz6.a(arrayList, spannableString, textPaint2 == null ? null : textPaint2.getFontMetricsInt());
                                                }
                                            } else if (this.o2) {
                                                spannableString.setSpan(new bt4(yle.j9, this.N4), 0, spannableString.length(), 33);
                                            }
                                            SpannableStringBuilder N2 = N(i, nm.O2(spannableString), L0);
                                            if ((this.v2 || apa.l1) && !R()) {
                                                z4 = false;
                                            } else {
                                                z4 = false;
                                                N2.setSpan(new bt4(yle.d9, this.N4), 0, L0.length() + 1, 33);
                                            }
                                            charSequence4 = oz3.l(N2, yle.C0[this.H0 ? 1 : 0].getFontMetricsInt(), z4);
                                        } else if ((this.v2 || apa.l1) && !R()) {
                                            i4 = i3;
                                            z5 = z20;
                                            str27 = null;
                                            z18 = false;
                                            charSequence5 = charSequence2;
                                            charSequence6 = "";
                                        } else {
                                            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(L0);
                                            valueOf2.setSpan(new bt4(yle.d9, this.N4), 0, L0.length(), 33);
                                            charSequence4 = valueOf2;
                                        }
                                        i4 = i3;
                                        str27 = null;
                                        z18 = false;
                                        charSequence7 = charSequence4;
                                        charSequence5 = charSequence2;
                                        charSequence6 = charSequence7;
                                        z5 = z20;
                                    } else {
                                        if (this.k1) {
                                            this.d0 = yle.E0[this.H0 ? 1 : 0];
                                            charSequence16 = fj6.L0(2131748936);
                                        } else {
                                            dc7 dc7Var12 = this.i1;
                                            if (dc7Var12 != null) {
                                                String I1 = mk7.w1(dc7Var12.K1).I1(this.i1.k.restriction_reason);
                                                long d1 = this.i1.d1();
                                                boolean D = gj3.D(d1);
                                                str3 = null;
                                                int i18 = this.I0;
                                                if (D) {
                                                    mk7.w1(i18).b2(Long.valueOf(d1));
                                                    O0 = null;
                                                } else {
                                                    O0 = mk7.w1(i18).O0(Long.valueOf(-d1));
                                                }
                                                this.P3 = true;
                                                if (this.m1 == 0 && this.K0 > 0 && this.i1.c4() && (iicVar = this.i1.k.reactions) != null && (arrayList2 = iicVar.recent_reactions) != null && !arrayList2.isEmpty() && this.Y0 > 0) {
                                                    cic cicVar = this.i1.k.reactions.recent_reactions.get(0);
                                                    if (cicVar.unread) {
                                                        long j5 = cicVar.peer_id.user_id;
                                                        if (j5 != 0) {
                                                            bxbVar2 = O0;
                                                            if (j5 != t9f.h(this.I0).n) {
                                                                af9 e = af9.e(cicVar.reaction);
                                                                this.d0 = yle.E0[this.H0 ? 1 : 0];
                                                                String str32 = e.f;
                                                                z6 = true;
                                                                if (str32 != null) {
                                                                    str4 = fj6.Z(2131745934, str32);
                                                                } else {
                                                                    String Z = fj6.Z(2131745934, "**reaction**");
                                                                    int indexOf2 = Z.indexOf("**reaction**");
                                                                    ?? spannableStringBuilder3 = new SpannableStringBuilder(Z.replace("**reaction**", "d"));
                                                                    long j6 = e.g;
                                                                    TextPaint textPaint3 = this.d0;
                                                                    spannableStringBuilder3.setSpan(new nn(j6, textPaint3 == null ? null : textPaint3.getFontMetricsInt()), indexOf2, indexOf2 + 1, 0);
                                                                    str4 = spannableStringBuilder3;
                                                                    z6 = true;
                                                                }
                                                                if (z6) {
                                                                    charSequence9 = str4;
                                                                } else {
                                                                    int i19 = this.m1;
                                                                    if (i19 == 2) {
                                                                        bxb bxbVar5 = this.k2;
                                                                        if (bxbVar5 != null) {
                                                                            if (qe2.T(bxbVar5)) {
                                                                                bxb bxbVar6 = this.k2;
                                                                                if (!bxbVar6.megagroup) {
                                                                                    int i20 = bxbVar6.participants_count;
                                                                                    str11 = i20 != 0 ? fj6.I(i20, "Subscribers") : !qe2.t0(bxbVar6) ? fj6.L0(2131752258).toLowerCase() : fj6.L0(2131752247).toLowerCase();
                                                                                }
                                                                            }
                                                                            bxb bxbVar7 = this.k2;
                                                                            int i21 = bxbVar7.participants_count;
                                                                            str11 = i21 != 0 ? fj6.I(i21, "Members") : bxbVar7.has_geo ? fj6.L0(2131748248) : !qe2.t0(bxbVar7) ? fj6.L0(2131748247).toLowerCase() : fj6.L0(2131748244).toLowerCase();
                                                                        } else {
                                                                            str11 = "";
                                                                        }
                                                                        this.P3 = false;
                                                                        str9 = str11;
                                                                    } else if (i19 == 3 && faf.D(this.j2)) {
                                                                        an3 an3Var = this.H4;
                                                                        str9 = fj6.L0((an3Var == null || !an3Var.S0) ? 2131745425 : 2131745424);
                                                                    } else {
                                                                        boolean z25 = this.v2;
                                                                        if (!z25 && !apa.l1 && this.N0 != 0) {
                                                                            L = M();
                                                                        } else if (z25 || apa.l1 || this.M0 == 0) {
                                                                            dc7 dc7Var13 = this.i1;
                                                                            if (!(dc7Var13.k instanceof TLRPC.TL_messageService) || (dc7.R4(dc7Var13) && !(this.i1.k.action instanceof qhc))) {
                                                                                this.b0 = true;
                                                                                k0();
                                                                                String V3 = (this.u0 || (k2dVar2 = this.j2) == null || !k2dVar2.self || this.i1.c4()) ? null : nm.V(getMessageNameString());
                                                                                if ((!this.u0 || (k2dVar = this.j2) == null || k2dVar.self || (dc7Var3 = this.i1) == null || !dc7Var3.c4()) && V3 == null && ((dc7Var = this.i1) == null || (message2 = dc7Var.k) == null || message2.guestchat_via_from == null)) {
                                                                                    bxb bxbVar8 = this.k2;
                                                                                    if (bxbVar8 != null) {
                                                                                        long j7 = bxbVar8.id;
                                                                                        if (j7 > 0) {
                                                                                            str5 = "d ";
                                                                                            if (bxbVar2 != null) {
                                                                                            }
                                                                                            if (qe2.T(bxbVar8)) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    str5 = "d ";
                                                                                    k2d k2dVar5 = this.j2;
                                                                                    if (k2dVar5 == null || k2dVar5.id != 489000 || (dc7Var2 = this.i1) == null || dc7Var2.a1() == null) {
                                                                                        boolean isEmpty = TextUtils.isEmpty(I1);
                                                                                        CharSequence charSequence28 = I1;
                                                                                        if (isEmpty) {
                                                                                            boolean R4 = dc7.R4(this.i1);
                                                                                            dc7 dc7Var14 = this.i1;
                                                                                            if (R4) {
                                                                                                CharSequence charSequence29 = dc7Var14.w;
                                                                                                if (charSequence29 != null) {
                                                                                                    charSequence12 = charSequence29;
                                                                                                    if (dc7Var14.k.action instanceof qhc) {
                                                                                                        charSequence12 = charSequence29;
                                                                                                    }
                                                                                                    charSequence28 = charSequence12;
                                                                                                    if (dc7Var14.j2[0] instanceof it4) {
                                                                                                        TLRPC.TL_forumTopic g = mk7.w1(this.I0).m4.g(-this.i1.D0(), dc7.i2(this.I0, this.i1.k, true));
                                                                                                        charSequence28 = charSequence12;
                                                                                                        if (g != null) {
                                                                                                            ((it4) this.i1.j2[0]).b(g.icon_color);
                                                                                                            charSequence28 = charSequence12;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                charSequence12 = dc7Var14.v;
                                                                                                charSequence28 = charSequence12;
                                                                                                if (dc7Var14.j2[0] instanceof it4) {
                                                                                                }
                                                                                            } else {
                                                                                                TLRPC.MessageMedia messageMedia = dc7Var14.k.media;
                                                                                                if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && (messageMedia.photo instanceof TLRPC.TL_photoEmpty) && messageMedia.ttl_seconds != 0) {
                                                                                                    charSequence28 = fj6.L0(2131753900);
                                                                                                } else {
                                                                                                    if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                                                                                        TLRPC.Document document = messageMedia.document;
                                                                                                        if (((document instanceof TLRPC.TL_documentEmpty) || document == null) && messageMedia.ttl_seconds != 0) {
                                                                                                            charSequence28 = messageMedia.voice ? fj6.L0(2131753882) : messageMedia.round ? fj6.L0(2131753893) : fj6.L0(2131753885);
                                                                                                        }
                                                                                                    }
                                                                                                    String str33 = "🎧 ";
                                                                                                    if (getCaptionMessage() == null || (this.i1.k.media instanceof TLRPC.TL_messageMediaPoll)) {
                                                                                                        dc7 dc7Var15 = this.i1;
                                                                                                        TLRPC.Message message4 = dc7Var15.k;
                                                                                                        TLRPC.MessageMedia messageMedia2 = message4.media;
                                                                                                        if (messageMedia2 instanceof TLRPC.TL_messageMediaPaidMedia) {
                                                                                                            int size = ((TLRPC.TL_messageMediaPaidMedia) messageMedia2).extended_media.size();
                                                                                                            if (this.V1) {
                                                                                                                i5 = 1;
                                                                                                                c3 = 0;
                                                                                                                G = size > 1 ? fj6.G(size, "Media", new Object[0]) : fj6.L0(2131753886);
                                                                                                            } else {
                                                                                                                c3 = 0;
                                                                                                                i5 = 1;
                                                                                                                G = size > 1 ? fj6.G(size, "Photos", new Object[0]) : fj6.L0(2131753901);
                                                                                                            }
                                                                                                            Object[] objArr = new Object[i5];
                                                                                                            objArr[c3] = G;
                                                                                                            SpannableStringBuilder b1 = l9b.b1(fj6.Z(2131753902, objArr));
                                                                                                            this.d0 = yle.E0[this.H0 ? 1 : 0];
                                                                                                            charSequence28 = b1;
                                                                                                        } else if (this.U1 > 1) {
                                                                                                            boolean z26 = this.V1;
                                                                                                            ArrayList arrayList3 = this.j1;
                                                                                                            String G2 = z26 ? fj6.G(arrayList3 == null ? 0 : arrayList3.size(), "Media", new Object[0]) : fj6.G(arrayList3 == null ? 0 : arrayList3.size(), "Photos", new Object[0]);
                                                                                                            this.d0 = yle.E0[this.H0 ? 1 : 0];
                                                                                                            charSequence28 = G2;
                                                                                                        } else {
                                                                                                            if (messageMedia2 instanceof TLRPC.TL_messageMediaGiveaway) {
                                                                                                                zhc zhcVar = message4.fwd_from;
                                                                                                                if (zhcVar != null) {
                                                                                                                    ukc ukcVar = zhcVar.from_id;
                                                                                                                    if (ukcVar instanceof hlc) {
                                                                                                                        V = qe2.U(this.I0, ukcVar.channel_id);
                                                                                                                        charSequence11 = fj6.L0(!V ? 2131753437 : 2131753431);
                                                                                                                    }
                                                                                                                }
                                                                                                                V = qe2.V(this.k2);
                                                                                                                charSequence11 = fj6.L0(!V ? 2131753437 : 2131753431);
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaGiveawayResults) {
                                                                                                                charSequence11 = fj6.L0(2131753347);
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaPoll) {
                                                                                                                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia2;
                                                                                                                TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_messageMediaPoll.poll.question;
                                                                                                                if (tL_textWithEntities2 == null || tL_textWithEntities2.entities == null) {
                                                                                                                    charSequence11 = fj3.a(R.drawable.dialog_media_poll_20, tL_textWithEntities2.text, false);
                                                                                                                } else {
                                                                                                                    SpannableString spannableString2 = new SpannableString(tL_messageMediaPoll.poll.question.text);
                                                                                                                    TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_messageMediaPoll.poll.question;
                                                                                                                    zz6.i(tL_textWithEntities3.entities, tL_textWithEntities3.text, spannableString2);
                                                                                                                    zz6.a(tL_messageMediaPoll.poll.question.entities, spannableString2, yle.C0[this.H0 ? 1 : 0].getFontMetricsInt());
                                                                                                                    charSequence11 = fj3.a(R.drawable.dialog_media_poll_20, spannableString2, false);
                                                                                                                }
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                                                                                                                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia2;
                                                                                                                TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_messageMediaToDo.todo.title;
                                                                                                                if (tL_textWithEntities4 == null || tL_textWithEntities4.entities == null) {
                                                                                                                    charSequence11 = fj3.a(R.drawable.dialog_media_checklist_20, tL_textWithEntities4.text, false);
                                                                                                                } else {
                                                                                                                    SpannableString spannableString3 = new SpannableString(tL_messageMediaToDo.todo.title.text);
                                                                                                                    TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_messageMediaToDo.todo.title;
                                                                                                                    zz6.i(tL_textWithEntities5.entities, tL_textWithEntities5.text, spannableString3);
                                                                                                                    zz6.a(tL_messageMediaToDo.todo.title.entities, spannableString3, yle.C0[this.H0 ? 1 : 0].getFontMetricsInt());
                                                                                                                    charSequence11 = fj3.a(R.drawable.dialog_media_checklist_20, spannableString3, false);
                                                                                                                }
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaGame) {
                                                                                                                charSequence11 = fj3.a(R.drawable.dialog_media_game_20, messageMedia2.game.title, false);
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaInvoice) {
                                                                                                                charSequence11 = messageMedia2.title;
                                                                                                            } else if (dc7Var15.D == 14) {
                                                                                                                charSequence11 = zt6.p("🎧 ", dc7Var15.B1(true), " - ", this.i1.D1(true));
                                                                                                            } else if (!(messageMedia2 instanceof TLRPC.TL_messageMediaStory) || !messageMedia2.via_mention) {
                                                                                                                if (!dc7Var15.C2() || TextUtils.isEmpty(this.i1.k.message)) {
                                                                                                                    SpannableString spannableString4 = new SpannableString(charSequence);
                                                                                                                    dc7 dc7Var16 = this.i1;
                                                                                                                    if (dc7Var16 != null) {
                                                                                                                        dc7Var16.k6();
                                                                                                                    }
                                                                                                                    dc7 dc7Var17 = this.i1;
                                                                                                                    Pattern pattern = zz6.X1;
                                                                                                                    zz6.j(dc7Var17.k.entities, dc7Var17.v, spannableString4, ex7.m4);
                                                                                                                    dc7 dc7Var18 = this.i1;
                                                                                                                    if (dc7Var18 != null && (message = dc7Var18.k) != null) {
                                                                                                                        ArrayList<TLRPC.MessageEntity> arrayList4 = message.entities;
                                                                                                                        TextPaint textPaint4 = this.d0;
                                                                                                                        zz6.a(arrayList4, spannableString4, textPaint4 == null ? null : textPaint4.getFontMetricsInt());
                                                                                                                    }
                                                                                                                    charSequence10 = spannableString4;
                                                                                                                    if (this.i1.d5()) {
                                                                                                                        charSequence10 = spannableString4;
                                                                                                                        if (TextUtils.isEmpty(this.i1.k.message)) {
                                                                                                                            charSequence10 = new SpannableStringBuilder(n0()).append((CharSequence) spannableString4);
                                                                                                                        }
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    CharSequence charSequence30 = this.i1.d2;
                                                                                                                    int measuredWidth = getMeasuredWidth() - nm.M(this.L + 23);
                                                                                                                    dc7 dc7Var19 = this.i1;
                                                                                                                    charSequence10 = charSequence30;
                                                                                                                    if (dc7Var19.c2) {
                                                                                                                        charSequence10 = nm.R(charSequence30, (String) dc7Var19.b2.get(0), measuredWidth, this.d0);
                                                                                                                    }
                                                                                                                }
                                                                                                                nm.z1(charSequence10, this.i1.b2, this.N4);
                                                                                                                charSequence11 = charSequence10;
                                                                                                            } else if (dc7Var15.b4()) {
                                                                                                                k2d b22 = mk7.w1(this.I0).b2(Long.valueOf(this.i1.D0()));
                                                                                                                if (b22 != null) {
                                                                                                                    str6 = faf.j(b22);
                                                                                                                    int indexOf3 = str6.indexOf(32);
                                                                                                                    c2 = 0;
                                                                                                                    if (indexOf3 >= 0) {
                                                                                                                        str6 = str6.substring(0, indexOf3);
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    c2 = 0;
                                                                                                                    str6 = "";
                                                                                                                }
                                                                                                                Object[] objArr2 = new Object[1];
                                                                                                                objArr2[c2] = str6;
                                                                                                                charSequence11 = fj6.Z(2131743855, objArr2);
                                                                                                            } else {
                                                                                                                charSequence11 = fj6.L0(2131744032);
                                                                                                            }
                                                                                                            dc7 dc7Var20 = this.i1;
                                                                                                            if (dc7Var20.k.media == null || dc7Var20.T3()) {
                                                                                                                qoc qocVar2 = this.i1.k.rich_message;
                                                                                                                charSequence28 = charSequence11;
                                                                                                                if (qocVar2 != null) {
                                                                                                                    charSequence28 = charSequence11;
                                                                                                                    if (qocVar2.blocks.size() == 1) {
                                                                                                                        charSequence28 = charSequence11;
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                            this.d0 = yle.E0[this.H0 ? 1 : 0];
                                                                                                            charSequence28 = charSequence11;
                                                                                                        }
                                                                                                    } else {
                                                                                                        dc7 captionMessage = getCaptionMessage();
                                                                                                        CharSequence charSequence31 = captionMessage.z;
                                                                                                        if (charSequence31 == null) {
                                                                                                            charSequence31 = captionMessage.k.message;
                                                                                                        }
                                                                                                        if (captionMessage.d5()) {
                                                                                                            str33 = n0();
                                                                                                        } else if (!this.b0) {
                                                                                                            str33 = "";
                                                                                                        } else if (captionMessage.V4()) {
                                                                                                            str33 = "📹 ";
                                                                                                        } else if (captionMessage.d5()) {
                                                                                                            str33 = "🎤 ";
                                                                                                        } else if (!captionMessage.W3()) {
                                                                                                            str33 = captionMessage.e4() ? "🖼 " : "📎 ";
                                                                                                        }
                                                                                                        if (!captionMessage.C2() || TextUtils.isEmpty(captionMessage.k.message)) {
                                                                                                            SpannableString spannableString5 = new SpannableString(charSequence31);
                                                                                                            if (captionMessage.k != null) {
                                                                                                                captionMessage.k6();
                                                                                                                zz6.j(captionMessage.k.entities, charSequence31, spannableString5, ex7.m4);
                                                                                                                ArrayList<TLRPC.MessageEntity> arrayList5 = captionMessage.k.entities;
                                                                                                                TextPaint textPaint5 = this.d0;
                                                                                                                zz6.a(arrayList5, spannableString5, textPaint5 == null ? null : textPaint5.getFontMetricsInt());
                                                                                                            }
                                                                                                            charSequence28 = new SpannableStringBuilder(str33).append((CharSequence) spannableString5);
                                                                                                        } else {
                                                                                                            CharSequence charSequence32 = captionMessage.d2;
                                                                                                            int measuredWidth2 = getMeasuredWidth() - nm.M(this.L + 47);
                                                                                                            if (this.c0) {
                                                                                                                measuredWidth2 = (int) (measuredWidth2 - this.d0.measureText(": "));
                                                                                                            }
                                                                                                            if (measuredWidth2 > 0 && captionMessage.c2) {
                                                                                                                charSequence32 = nm.R(charSequence32, (String) captionMessage.b2.get(0), measuredWidth2, this.d0);
                                                                                                            }
                                                                                                            charSequence28 = new SpannableStringBuilder(str33).append(charSequence32);
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        if (this.i1.s4()) {
                                                                                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(charSequence28);
                                                                                            str2 = str5;
                                                                                            spannableStringBuilder4.insert(0, (CharSequence) str2);
                                                                                            spannableStringBuilder4.setSpan(new to2(getContext().getDrawable(R.drawable.msg_mini_replystory).mutate()), 0, 1, 0);
                                                                                            charSequence8 = spannableStringBuilder4;
                                                                                        } else {
                                                                                            str2 = str5;
                                                                                            charSequence8 = charSequence28;
                                                                                        }
                                                                                        CharSequence charSequence33 = charSequence8;
                                                                                        if (this.U1 > 0) {
                                                                                            if (!this.i1.C2() || TextUtils.isEmpty(this.i1.k.message)) {
                                                                                                int length3 = charSequence8.length();
                                                                                                CharSequence charSequence34 = charSequence8;
                                                                                                if (length3 > 150) {
                                                                                                    charSequence34 = charSequence8.subSequence(0, ex7.f2);
                                                                                                }
                                                                                                O2 = nm.O2(charSequence34);
                                                                                            } else {
                                                                                                O2 = this.i1.d2;
                                                                                                int measuredWidth3 = getMeasuredWidth() - nm.M((((this.P4 + 2) * this.U1) + (this.L + 23)) + 3);
                                                                                                dc7 dc7Var21 = this.i1;
                                                                                                if (dc7Var21.c2) {
                                                                                                    O2 = nm.R(O2, (String) dc7Var21.b2.get(0), measuredWidth3, this.d0);
                                                                                                }
                                                                                            }
                                                                                            CharSequence spannableStringBuilder5 = !(O2 instanceof SpannableStringBuilder) ? new SpannableStringBuilder(O2) : O2;
                                                                                            SpannableStringBuilder spannableStringBuilder6 = (SpannableStringBuilder) spannableStringBuilder5;
                                                                                            spannableStringBuilder6.insert(0, (CharSequence) " ");
                                                                                            spannableStringBuilder6.setSpan(new wi3(nm.M(((this.P4 + 2) * this.U1) + 3)), 0, 1, 33);
                                                                                            oz3.l(spannableStringBuilder6, yle.C0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                            CharSequence charSequence35 = spannableStringBuilder5;
                                                                                            if (this.i1.C2()) {
                                                                                                CharSequence z110 = nm.z1(spannableStringBuilder6, this.i1.b2, this.N4);
                                                                                                charSequence35 = spannableStringBuilder5;
                                                                                                if (z110 != null) {
                                                                                                    charSequence35 = z110;
                                                                                                }
                                                                                            }
                                                                                            z3 = false;
                                                                                            charSequence33 = charSequence35;
                                                                                        }
                                                                                        charSequence9 = charSequence33;
                                                                                        if (this.i1.x3()) {
                                                                                            charSequence9 = charSequence33;
                                                                                            if (this.i1.D5()) {
                                                                                                this.A0 = true;
                                                                                                SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder(charSequence33);
                                                                                                spannableStringBuilder7.insert(0, (CharSequence) str2);
                                                                                                to2 to2Var = new to2(getContext().getDrawable(R.drawable.mini_forwarded).mutate());
                                                                                                to2Var.x = 0.9f;
                                                                                                spannableStringBuilder7.setSpan(to2Var, 0, 1, 0);
                                                                                                charSequence9 = spannableStringBuilder7;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    str2 = str5;
                                                                                }
                                                                                if (V3 == null) {
                                                                                    V3 = getMessageNameString();
                                                                                }
                                                                                String V4 = nm.V(V3);
                                                                                bxb bxbVar9 = this.k2;
                                                                                if (bxbVar9 != null && bxbVar9.forum && !this.S && !this.R) {
                                                                                    CharSequence j8 = mk7.w1(this.I0).m4.j(this.k2, this.i1, this.d0);
                                                                                    if (!TextUtils.isEmpty(j8)) {
                                                                                        SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder("-");
                                                                                        to2 to2Var2 = new to2(a.b.getDrawable(R.drawable.msg_mini_forumarrow).mutate());
                                                                                        to2Var2.a((this.v2 || apa.l1) ? -1 : yle.e9);
                                                                                        spannableStringBuilder8.setSpan(to2Var2, 0, 1, 0);
                                                                                        ?? spannableStringBuilder9 = new SpannableStringBuilder();
                                                                                        spannableStringBuilder9.append(V4).append((CharSequence) spannableStringBuilder8).append(j8);
                                                                                        str7 = spannableStringBuilder9;
                                                                                        SpannableStringBuilder Q2 = Q(i, str7, I1, false);
                                                                                        if (!this.R || ((this.v2 || apa.l1) && (this.M0 == 0 || Q2.length() <= 0))) {
                                                                                            i6 = 0;
                                                                                        } else {
                                                                                            try {
                                                                                                bt4 bt4Var = new bt4(yle.e9, this.N4);
                                                                                                i6 = str7.length() + 1;
                                                                                                try {
                                                                                                    Q2.setSpan(bt4Var, 0, i6, 33);
                                                                                                } catch (Exception e2) {
                                                                                                    e = e2;
                                                                                                    ug4.f(e);
                                                                                                    l = oz3.l(Q2, yle.C0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                                    if (this.i1.C2()) {
                                                                                                    }
                                                                                                    if (this.U1 > 0) {
                                                                                                    }
                                                                                                    charSequence13 = l;
                                                                                                    str8 = str7;
                                                                                                    z3 = false;
                                                                                                    charSequence15 = charSequence13;
                                                                                                    str10 = str8;
                                                                                                    if (this.N0 == 0) {
                                                                                                    }
                                                                                                    z18 = z3;
                                                                                                    i4 = i3;
                                                                                                    L0 = str12;
                                                                                                    str27 = null;
                                                                                                    charSequence7 = charSequence15;
                                                                                                    charSequence5 = charSequence2;
                                                                                                    charSequence6 = charSequence7;
                                                                                                    z5 = z20;
                                                                                                    if (!this.A0) {
                                                                                                    }
                                                                                                    if (TextUtils.isEmpty(this.L0)) {
                                                                                                    }
                                                                                                    str13 = "";
                                                                                                    dc7Var4 = this.i1;
                                                                                                    if (dc7Var4 != null) {
                                                                                                    }
                                                                                                    this.U2 = false;
                                                                                                    this.V2 = false;
                                                                                                    this.W2 = dc7Var4 == null && dc7Var4.B4() && this.K0 == t9f.h(this.I0).e();
                                                                                                    z7 = false;
                                                                                                    this.K3 = false;
                                                                                                    this.f4 = false;
                                                                                                    this.g4 = false;
                                                                                                    this.h4 = false;
                                                                                                    this.x3 = false;
                                                                                                    str14 = str3;
                                                                                                    str15 = str14;
                                                                                                    this.T2 = z7;
                                                                                                    w1 = mk7.w1(this.I0);
                                                                                                    if (this.m1 == 0) {
                                                                                                    }
                                                                                                    str16 = str13;
                                                                                                    str17 = this.O0;
                                                                                                    if (str17 == null) {
                                                                                                    }
                                                                                                    str19 = str27;
                                                                                                    i7 = i4;
                                                                                                    charSequence18 = str17;
                                                                                                    str27 = str15;
                                                                                                    charSequence17 = charSequence5;
                                                                                                    str20 = str14;
                                                                                                    charSequence21 = charSequence6;
                                                                                                    charSequence20 = L0;
                                                                                                    charSequence19 = charSequence21;
                                                                                                    if (z5) {
                                                                                                    }
                                                                                                    if (K()) {
                                                                                                    }
                                                                                                    if (fj6.a0) {
                                                                                                    }
                                                                                                    if (this.K2) {
                                                                                                    }
                                                                                                    if (this.W2) {
                                                                                                    }
                                                                                                    if (this.c1) {
                                                                                                    }
                                                                                                    if (!this.p4) {
                                                                                                    }
                                                                                                    if (z11) {
                                                                                                    }
                                                                                                    if (this.o4) {
                                                                                                    }
                                                                                                    M7 = this.C2 - nm.M(12.0f);
                                                                                                    if (M7 < 0) {
                                                                                                    }
                                                                                                    if (charSequence18 instanceof String) {
                                                                                                    }
                                                                                                    if (this.H2) {
                                                                                                    }
                                                                                                    float f9 = M7;
                                                                                                    this.U = yle.y0[this.H0 ? 1 : 0].measureText(charSequence18.toString()) > f9;
                                                                                                    if (!this.T) {
                                                                                                    }
                                                                                                    CharSequence l3 = oz3.l(charSequence18, yle.y0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                                    dc7 dc7Var22 = this.i1;
                                                                                                    if (dc7Var22 == null) {
                                                                                                    }
                                                                                                    if (this.T) {
                                                                                                    }
                                                                                                    this.F2 = (this.H2 || !staticLayout3.isRtlCharAt(0)) ? 0.0f : -nm.M(f3);
                                                                                                    this.G2 = this.D2.isRtlCharAt(0);
                                                                                                    this.t3 = nn.update(0, (View) this, this.t3, this.D2);
                                                                                                    if (this.v2) {
                                                                                                    }
                                                                                                    f4 = 39.0f;
                                                                                                    f5 = 8.0f;
                                                                                                    f6 = 13.0f;
                                                                                                    M = nm.M(11.0f);
                                                                                                    this.u3 = nm.M(32.0f);
                                                                                                    this.Q2 = nm.M(13.0f);
                                                                                                    this.y3 = nm.M(42.33f);
                                                                                                    this.G3 = nm.M(43.0f);
                                                                                                    this.Q3 = nm.M(42.33f);
                                                                                                    this.a3 = nm.M(13.0f);
                                                                                                    int measuredWidth4 = getMeasuredWidth() - nm.M(this.L + 21);
                                                                                                    if (fj6.a0) {
                                                                                                    }
                                                                                                    this.x0.F.set(M2, M, nm.M(56.0f) + M2, nm.M(56.0f) + M);
                                                                                                    i11 = 0;
                                                                                                    while (true) {
                                                                                                        imageReceiverArr = this.Y1;
                                                                                                        if (i11 < imageReceiverArr.length) {
                                                                                                        }
                                                                                                        imageReceiverArr[i11].g0(((this.P4 + 2) * i11) + M3, ((nm.M(31.0f) + M) + (this.T ? nm.M(20.0f) : 0)) - ((this.v2 || apa.l1 || (ziaVar = this.w0) == null || ziaVar.C()) ? 0 : nm.M(9.0f)), nm.M(18.0f), nm.M(18.0f));
                                                                                                        i11++;
                                                                                                    }
                                                                                                    i12 = measuredWidth4;
                                                                                                    i13 = M;
                                                                                                    if (fj6.a0) {
                                                                                                    }
                                                                                                    if (this.T) {
                                                                                                    }
                                                                                                    if (!this.v2) {
                                                                                                    }
                                                                                                    this.Q2 -= nm.M(6.0f);
                                                                                                    this.a3 -= nm.M(6.0f);
                                                                                                    if (getIsPinned()) {
                                                                                                    }
                                                                                                    if (this.x3) {
                                                                                                    }
                                                                                                    if (this.x3) {
                                                                                                    }
                                                                                                    this.L3 = z12;
                                                                                                    if (z12) {
                                                                                                    }
                                                                                                    if (z18) {
                                                                                                    }
                                                                                                    max = Math.max(nm.M(12.0f), i12);
                                                                                                    this.k3 = nm.M((!this.v2 || apa.l1) ? 58.0f : 62.0f);
                                                                                                    if (!this.v2) {
                                                                                                    }
                                                                                                    this.k3 -= nm.M(!X() ? 10.0f : 12.0f);
                                                                                                    X = X();
                                                                                                    boolean z27 = this.v2;
                                                                                                    if (!X) {
                                                                                                    }
                                                                                                    if (this.T) {
                                                                                                    }
                                                                                                    this.r3 = nn.update(0, (View) this, this.r3, this.w3);
                                                                                                    if (TextUtils.isEmpty(str19)) {
                                                                                                    }
                                                                                                    this.s3 = nn.update(0, (View) this, this.s3, this.l3);
                                                                                                    if (!TextUtils.isEmpty(charSequence17)) {
                                                                                                    }
                                                                                                    if (charSequence19 instanceof Spannable) {
                                                                                                    }
                                                                                                    if (this.v2) {
                                                                                                    }
                                                                                                    this.d0 = yle.C0[this.H0 ? 1 : 0];
                                                                                                    charSequence23 = charSequence20;
                                                                                                    charSequence24 = null;
                                                                                                    Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                                                                                                    if (this.v2) {
                                                                                                    }
                                                                                                    if (this.U1 > 0) {
                                                                                                    }
                                                                                                    int i22 = max;
                                                                                                    TextPaint textPaint6 = this.d0;
                                                                                                    float M9 = nm.M(1.0f);
                                                                                                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                                                                                    this.i3 = mab.b(charSequence23, textPaint6, i22, M9, i22, charSequence24 == null ? 1 : 2);
                                                                                                    max = i22;
                                                                                                    this.m3.addAll(this.n3);
                                                                                                    this.n3.clear();
                                                                                                    b2 = 3;
                                                                                                    kza.b(this, this.i3, -2, -2, this.m3, this.n3);
                                                                                                    this.q3 = nn.update(0, (View) this, this.q3, this.i3);
                                                                                                    z13 = fj6.a0;
                                                                                                    StaticLayout staticLayout4 = this.D2;
                                                                                                    if (z13) {
                                                                                                    }
                                                                                                    staticLayout2 = this.j3;
                                                                                                    if (staticLayout2 != null) {
                                                                                                    }
                                                                                                    m0();
                                                                                                }
                                                                                            } catch (Exception e3) {
                                                                                                e = e3;
                                                                                                i6 = 0;
                                                                                            }
                                                                                        }
                                                                                        l = oz3.l(Q2, yle.C0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                        if (this.i1.C2() && (z1 = nm.z1(l, this.i1.b2, this.N4)) != null) {
                                                                                            l = z1;
                                                                                        }
                                                                                        if (this.U1 > 0) {
                                                                                            if (!(l instanceof SpannableStringBuilder)) {
                                                                                                l = new SpannableStringBuilder(l);
                                                                                            }
                                                                                            SpannableStringBuilder spannableStringBuilder10 = (SpannableStringBuilder) l;
                                                                                            if (i6 >= spannableStringBuilder10.length()) {
                                                                                                spannableStringBuilder10.append((CharSequence) " ");
                                                                                                spannableStringBuilder10.setSpan(new wi3(nm.M(((this.P4 + 2) * this.U1) + 3)), spannableStringBuilder10.length() - 1, spannableStringBuilder10.length(), 33);
                                                                                            } else {
                                                                                                spannableStringBuilder10.insert(i6, (CharSequence) " ");
                                                                                                spannableStringBuilder10.setSpan(new wi3(nm.M(((this.P4 + 2) * this.U1) + 3)), i6, i6 + 1, 33);
                                                                                            }
                                                                                        }
                                                                                        charSequence13 = l;
                                                                                        str8 = str7;
                                                                                        z3 = false;
                                                                                        charSequence15 = charSequence13;
                                                                                        str10 = str8;
                                                                                        if (this.N0 == 0) {
                                                                                            str12 = M();
                                                                                        } else if (this.M0 != 0) {
                                                                                            str12 = L();
                                                                                        } else {
                                                                                            z18 = z3;
                                                                                            i4 = i3;
                                                                                            L0 = str10;
                                                                                            str27 = null;
                                                                                            charSequence7 = charSequence15;
                                                                                            charSequence5 = charSequence2;
                                                                                            charSequence6 = charSequence7;
                                                                                            z5 = z20;
                                                                                        }
                                                                                        z18 = z3;
                                                                                        i4 = i3;
                                                                                        L0 = str12;
                                                                                        str27 = null;
                                                                                        charSequence7 = charSequence15;
                                                                                        charSequence5 = charSequence2;
                                                                                        charSequence6 = charSequence7;
                                                                                        z5 = z20;
                                                                                    }
                                                                                }
                                                                                str7 = V4;
                                                                                SpannableStringBuilder Q22 = Q(i, str7, I1, false);
                                                                                if (this.R) {
                                                                                }
                                                                                i6 = 0;
                                                                                l = oz3.l(Q22, yle.C0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                if (this.i1.C2()) {
                                                                                    l = z1;
                                                                                }
                                                                                if (this.U1 > 0) {
                                                                                }
                                                                                charSequence13 = l;
                                                                                str8 = str7;
                                                                                z3 = false;
                                                                                charSequence15 = charSequence13;
                                                                                str10 = str8;
                                                                                if (this.N0 == 0) {
                                                                                }
                                                                                z18 = z3;
                                                                                i4 = i3;
                                                                                L0 = str12;
                                                                                str27 = null;
                                                                                charSequence7 = charSequence15;
                                                                                charSequence5 = charSequence2;
                                                                                charSequence6 = charSequence7;
                                                                                z5 = z20;
                                                                            } else {
                                                                                dc7 dc7Var23 = this.i1;
                                                                                aec aecVar = dc7Var23.k.action;
                                                                                if (aecVar instanceof ggc) {
                                                                                    boolean c42 = dc7Var23.c4();
                                                                                    boolean z28 = ((ggc) aecVar).video;
                                                                                    charSequence14 = c42 ? fj3.a(z28 ? R.drawable.dialog_media_outgoing_video_call_20 : R.drawable.dialog_media_outgoing_call_20, charSequence, false) : fj3.a(z28 ? R.drawable.dialog_media_incoming_video_call_20 : R.drawable.dialog_media_incoming_call_20, charSequence, false);
                                                                                } else if (qe2.V(this.k2) && (this.i1.k.action instanceof hec)) {
                                                                                    charSequence14 = "";
                                                                                    z19 = false;
                                                                                } else {
                                                                                    CharSequence charSequence36 = this.i1.w;
                                                                                    charSequence14 = charSequence36;
                                                                                    if (charSequence36 == null) {
                                                                                        charSequence14 = charSequence;
                                                                                    }
                                                                                }
                                                                                this.d0 = yle.E0[this.H0 ? 1 : 0];
                                                                                charSequence9 = charSequence14;
                                                                                if (this.i1.D == 21) {
                                                                                    k0();
                                                                                    charSequence9 = v(charSequence14);
                                                                                }
                                                                            }
                                                                        } else {
                                                                            L = L();
                                                                        }
                                                                        charSequence13 = L;
                                                                        str8 = null;
                                                                        z3 = false;
                                                                        charSequence15 = charSequence13;
                                                                        str10 = str8;
                                                                        if (this.N0 == 0) {
                                                                        }
                                                                        z18 = z3;
                                                                        i4 = i3;
                                                                        L0 = str12;
                                                                        str27 = null;
                                                                        charSequence7 = charSequence15;
                                                                        charSequence5 = charSequence2;
                                                                        charSequence6 = charSequence7;
                                                                        z5 = z20;
                                                                    }
                                                                    str10 = null;
                                                                    z19 = false;
                                                                    z20 = false;
                                                                    charSequence15 = str9;
                                                                    if (this.N0 == 0) {
                                                                    }
                                                                    z18 = z3;
                                                                    i4 = i3;
                                                                    L0 = str12;
                                                                    str27 = null;
                                                                    charSequence7 = charSequence15;
                                                                    charSequence5 = charSequence2;
                                                                    charSequence6 = charSequence7;
                                                                    z5 = z20;
                                                                }
                                                                str10 = null;
                                                                charSequence15 = charSequence9;
                                                                if (this.N0 == 0) {
                                                                }
                                                                z18 = z3;
                                                                i4 = i3;
                                                                L0 = str12;
                                                                str27 = null;
                                                                charSequence7 = charSequence15;
                                                                charSequence5 = charSequence2;
                                                                charSequence6 = charSequence7;
                                                                z5 = z20;
                                                            }
                                                            str4 = "";
                                                            z6 = false;
                                                            if (z6) {
                                                            }
                                                            str10 = null;
                                                            charSequence15 = charSequence9;
                                                            if (this.N0 == 0) {
                                                            }
                                                            z18 = z3;
                                                            i4 = i3;
                                                            L0 = str12;
                                                            str27 = null;
                                                            charSequence7 = charSequence15;
                                                            charSequence5 = charSequence2;
                                                            charSequence6 = charSequence7;
                                                            z5 = z20;
                                                        }
                                                    }
                                                }
                                                bxbVar2 = O0;
                                                str4 = "";
                                                z6 = false;
                                                if (z6) {
                                                }
                                                str10 = null;
                                                charSequence15 = charSequence9;
                                                if (this.N0 == 0) {
                                                }
                                                z18 = z3;
                                                i4 = i3;
                                                L0 = str12;
                                                str27 = null;
                                                charSequence7 = charSequence15;
                                                charSequence5 = charSequence2;
                                                charSequence6 = charSequence7;
                                                z5 = z20;
                                            } else if (this.N0 != 0) {
                                                charSequence16 = M();
                                            } else if (this.M0 != 0) {
                                                charSequence16 = L();
                                            } else {
                                                TLRPC.EncryptedChat encryptedChat2 = this.l2;
                                                if (encryptedChat2 != null) {
                                                    this.d0 = yle.E0[this.H0 ? 1 : 0];
                                                    if (encryptedChat2 instanceof TLRPC.TL_encryptedChatRequested) {
                                                        charSequence16 = fj6.L0(2131751052);
                                                    } else if (encryptedChat2 instanceof TLRPC.TL_encryptedChatWaiting) {
                                                        charSequence16 = fj6.Z(2131753711, faf.j(this.j2));
                                                    } else if (encryptedChat2 instanceof TLRPC.TL_encryptedChatDiscarded) {
                                                        charSequence16 = fj6.L0(2131751051);
                                                    } else if (encryptedChat2 instanceof TLRPC.TL_encryptedChat) {
                                                        charSequence16 = encryptedChat2.admin_id == t9f.h(this.I0).e() ? fj6.Z(2131751063, faf.j(this.j2)) : fj6.L0(2131751064);
                                                    }
                                                } else if (this.m1 == 3 && faf.D(this.j2)) {
                                                    an3 an3Var2 = this.H4;
                                                    z18 = z3;
                                                    i4 = i3;
                                                    z19 = false;
                                                    L0 = null;
                                                    str3 = null;
                                                    charSequence5 = charSequence2;
                                                    charSequence6 = fj6.L0((an3Var2 == null || !an3Var2.S0) ? 2131745425 : 2131745424);
                                                    z5 = false;
                                                }
                                                z18 = z3;
                                                i4 = i3;
                                                L0 = null;
                                                str3 = null;
                                                z5 = z20;
                                                charSequence5 = charSequence2;
                                                charSequence6 = "";
                                            }
                                        }
                                        z18 = z3;
                                        i4 = i3;
                                        L0 = null;
                                        str3 = null;
                                        charSequence7 = charSequence16;
                                        charSequence5 = charSequence2;
                                        charSequence6 = charSequence7;
                                        z5 = z20;
                                    }
                                } else {
                                    this.p2 = null;
                                    this.o2 = false;
                                    charSequence6 = this.L0;
                                    this.d0 = yle.C0[this.H0 ? 1 : 0];
                                    L0 = null;
                                    str3 = null;
                                    z5 = z20;
                                    charSequence5 = "";
                                    i4 = -1;
                                }
                                if (!this.A0 && !W() && !X() && !U() && this.p2 == null && (dc7Var5 = this.i1) != null && (message3 = dc7Var5.k) != null && (message3.action instanceof ugc)) {
                                    this.B0 = true;
                                    SpannableStringBuilder spannableStringBuilder11 = new SpannableStringBuilder(charSequence6);
                                    spannableStringBuilder11.insert(0, (CharSequence) str2);
                                    to2 to2Var3 = new to2(getContext().getDrawable(R.drawable.mini_gift).mutate());
                                    to2Var3.L = 1.25f;
                                    to2Var3.M = 1.25f;
                                    to2Var3.K = 0.9f;
                                    to2Var3.x = 0.9f;
                                    spannableStringBuilder11.setSpan(to2Var3, 0, 1, 0);
                                    tL_textWithEntities = ((ugc) this.i1.k.action).message;
                                    if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                                        this.d0 = yle.C0[this.H0 ? 1 : 0];
                                    }
                                    charSequence6 = spannableStringBuilder11;
                                }
                                if (TextUtils.isEmpty(this.L0)) {
                                    if (this.p2 != null) {
                                        str13 = fj6.e1(r6.date);
                                    } else {
                                        int i23 = this.U0;
                                        if (i23 != 0) {
                                            str13 = fj6.e1(i23);
                                        } else {
                                            if (this.i1 != null) {
                                                str13 = fj6.e1(r6.k.date);
                                            }
                                        }
                                    }
                                    dc7Var4 = this.i1;
                                    if (dc7Var4 != null || this.u0) {
                                        this.U2 = false;
                                        this.V2 = false;
                                        this.W2 = dc7Var4 == null && dc7Var4.B4() && this.K0 == t9f.h(this.I0).e();
                                        z7 = false;
                                        this.K3 = false;
                                        this.f4 = false;
                                        this.g4 = false;
                                        this.h4 = false;
                                        this.x3 = false;
                                        str14 = str3;
                                        str15 = str14;
                                    } else {
                                        if (this.M0 != 0) {
                                            int i24 = this.V0;
                                            int i25 = this.X0;
                                            int i26 = i24 + i25;
                                            if (i26 <= 0) {
                                                z10 = false;
                                                this.K3 = false;
                                                this.f4 = false;
                                                str25 = str3;
                                                str24 = str25;
                                            } else if (i24 > i25) {
                                                this.K3 = true;
                                                z10 = false;
                                                this.f4 = false;
                                                str24 = String.format(str, Integer.valueOf(i26));
                                                str25 = str3;
                                            } else {
                                                z10 = false;
                                                this.K3 = false;
                                                this.f4 = true;
                                                str25 = String.format(str, Integer.valueOf(i26));
                                                str24 = str3;
                                            }
                                            this.g4 = z10;
                                            this.h4 = z10;
                                        } else {
                                            String str34 = str;
                                            if (this.k1) {
                                                this.K3 = false;
                                                z19 = false;
                                                str22 = str3;
                                                z8 = true;
                                            } else {
                                                int i27 = this.V0;
                                                z8 = true;
                                                if (i27 != 0) {
                                                    this.K3 = true;
                                                    str22 = String.format(str34, Integer.valueOf(i27));
                                                } else if (this.W0) {
                                                    this.K3 = true;
                                                    str22 = "";
                                                } else {
                                                    this.K3 = false;
                                                    str22 = str3;
                                                }
                                            }
                                            if (this.X0 != 0) {
                                                this.f4 = z8;
                                                str23 = "@";
                                            } else {
                                                this.f4 = false;
                                                str23 = str3;
                                            }
                                            this.g4 = this.Y0 > 0;
                                            this.h4 = this.Z0 > 0;
                                            str24 = str22;
                                            str25 = str23;
                                        }
                                        if (this.i1.b4() && this.p2 == null && z19) {
                                            dc7 dc7Var24 = this.i1;
                                            if (!(dc7Var24.k.action instanceof qfc)) {
                                                if (dc7Var24.B4()) {
                                                    z9 = false;
                                                    this.U2 = false;
                                                    this.V2 = false;
                                                    this.W2 = true;
                                                    this.x3 = false;
                                                } else {
                                                    z9 = false;
                                                    if (this.i1.A4()) {
                                                        this.U2 = false;
                                                        this.V2 = false;
                                                        this.W2 = false;
                                                        this.x3 = true;
                                                        this.K3 = false;
                                                        this.f4 = false;
                                                    } else if (this.i1.D4()) {
                                                        TLRPC.TL_forumTopic tL_forumTopic = this.Q;
                                                        if (tL_forumTopic != null) {
                                                            this.U2 = tL_forumTopic.read_outbox_max_id >= this.i1.j1();
                                                        } else if (this.Q0) {
                                                            int i28 = this.L4;
                                                            this.U2 = (i28 > 0 && i28 >= this.i1.j1()) || !this.i1.T4() || (qe2.T(this.k2) && !this.k2.megagroup);
                                                        } else {
                                                            this.U2 = !this.i1.T4() || (qe2.T(this.k2) && !this.k2.megagroup);
                                                        }
                                                        this.V2 = true;
                                                        z9 = false;
                                                        this.W2 = false;
                                                        this.x3 = false;
                                                    } else {
                                                        z9 = false;
                                                    }
                                                }
                                                str15 = str25;
                                                str14 = str24;
                                                z7 = z9;
                                            }
                                        }
                                        z9 = false;
                                        this.U2 = false;
                                        this.V2 = false;
                                        this.W2 = false;
                                        this.x3 = false;
                                        str15 = str25;
                                        str14 = str24;
                                        z7 = z9;
                                    }
                                    this.T2 = z7;
                                    w1 = mk7.w1(this.I0);
                                    if (this.m1 == 0 && w1.K2(this.K0, true)) {
                                        this.D3 = true;
                                        this.T2 = true;
                                        i8 = w1.y2;
                                        if (i8 != 0) {
                                            str13 = fj6.L0(2131743196);
                                        } else if (i8 == 1) {
                                            str13 = fj6.N0("PsaType_" + w1.A2);
                                            if (TextUtils.isEmpty(str13)) {
                                                str13 = fj6.L0(2131746124);
                                            }
                                            if (!TextUtils.isEmpty(w1.z2)) {
                                                charSequence6 = w1.z2;
                                                this.U1 = 0;
                                            }
                                        }
                                    }
                                    str16 = str13;
                                    str17 = this.O0;
                                    if (str17 == null) {
                                        if (this.M0 == 0) {
                                            bxb bxbVar10 = this.k2;
                                            if (bxbVar10 != null) {
                                                if (this.R) {
                                                    Drawable[] drawableArr = this.k0;
                                                    ?? r6 = drawableArr;
                                                    if (drawableArr == null) {
                                                        Drawable[] drawableArr2 = new Drawable[1];
                                                        this.k0 = drawableArr2;
                                                        r6 = drawableArr2;
                                                    }
                                                    r6[0] = str3;
                                                    j2 = mk7.w1(this.I0).m4.k(this.k2, this.i1, this.d0, this.k0);
                                                    if (j2 == null) {
                                                        str18 = L0;
                                                        V2 = "";
                                                        if (V2 != null && V2.length() == 0) {
                                                            V2 = fj6.L0(2131748970);
                                                        }
                                                        charSequence17 = charSequence5;
                                                        str19 = str27;
                                                        i7 = i4;
                                                        charSequence18 = V2;
                                                        charSequence19 = charSequence6;
                                                        str27 = str15;
                                                        charSequence20 = str18;
                                                        str20 = str14;
                                                    }
                                                } else if (this.S) {
                                                    Drawable[] drawableArr3 = this.k0;
                                                    ?? r62 = drawableArr3;
                                                    if (drawableArr3 == null) {
                                                        Drawable[] drawableArr4 = new Drawable[1];
                                                        this.k0 = drawableArr4;
                                                        r62 = drawableArr4;
                                                    }
                                                    r62[0] = str3;
                                                    boolean z29 = this.j0;
                                                    TLRPC.TL_forumTopic tL_forumTopic2 = this.Q;
                                                    j2 = z29 ? lt4.j(tL_forumTopic2, yle.y0[this.H0 ? 1 : 0], r62) : nm.V(tL_forumTopic2.title);
                                                } else {
                                                    if (!bxbVar10.monoforum || bxbVar10.linked_monoforum_id == 0) {
                                                        str18 = L0;
                                                        V2 = nm.V(bxbVar10.title);
                                                    } else {
                                                        bxb O02 = mk7.w1(this.I0).O0(Long.valueOf(this.k2.linked_monoforum_id));
                                                        if (O02 != null) {
                                                            ?? spannableStringBuilder12 = new SpannableStringBuilder(nm.V(O02.title));
                                                            spannableStringBuilder12.append(" ");
                                                            int length4 = spannableStringBuilder12.length();
                                                            spannableStringBuilder12.append(fj6.L0(2131747948));
                                                            str18 = L0;
                                                            spannableStringBuilder12.setSpan(new hk4(fj6.L0(2131747948), yle.s6, this.N4), length4, spannableStringBuilder12.length(), 33);
                                                            str21 = spannableStringBuilder12;
                                                        } else {
                                                            str18 = L0;
                                                            str21 = nm.V(this.k2.title);
                                                        }
                                                        V2 = str21;
                                                    }
                                                    if (V2 != null) {
                                                        V2 = fj6.L0(2131748970);
                                                    }
                                                    charSequence17 = charSequence5;
                                                    str19 = str27;
                                                    i7 = i4;
                                                    charSequence18 = V2;
                                                    charSequence19 = charSequence6;
                                                    str27 = str15;
                                                    charSequence20 = str18;
                                                    str20 = str14;
                                                }
                                                str18 = L0;
                                                V2 = j2;
                                                if (V2 != null) {
                                                }
                                                charSequence17 = charSequence5;
                                                str19 = str27;
                                                i7 = i4;
                                                charSequence18 = V2;
                                                charSequence19 = charSequence6;
                                                str27 = str15;
                                                charSequence20 = str18;
                                                str20 = str14;
                                            } else {
                                                str18 = L0;
                                                k2d k2dVar6 = this.j2;
                                                if (k2dVar6 != null) {
                                                    if (faf.B(k2dVar6)) {
                                                        V2 = fj6.L0(2131745795);
                                                    } else if (faf.u(this.j2)) {
                                                        V2 = fj6.L0(2131754205);
                                                    } else if (!faf.D(this.j2) || this.t0) {
                                                        if (this.S) {
                                                            Drawable[] drawableArr5 = this.k0;
                                                            ?? r0 = drawableArr5;
                                                            if (drawableArr5 == null) {
                                                                Drawable[] drawableArr6 = new Drawable[1];
                                                                this.k0 = drawableArr6;
                                                                r0 = drawableArr6;
                                                            }
                                                            r0[0] = str3;
                                                            boolean z30 = this.j0;
                                                            TLRPC.TL_forumTopic tL_forumTopic3 = this.Q;
                                                            V2 = z30 ? lt4.j(tL_forumTopic3, yle.y0[this.H0 ? 1 : 0], r0) : nm.V(tL_forumTopic3.title);
                                                        } else {
                                                            V2 = nm.V(faf.r(this.j2));
                                                        }
                                                    } else if (this.u0) {
                                                        V2 = fj6.L0(2131747904);
                                                    } else if (this.y2) {
                                                        V2 = fj6.L0(2131750383);
                                                    } else {
                                                        if (this.m1 == 3) {
                                                            this.D3 = true;
                                                        }
                                                        V2 = fj6.L0(2131745430);
                                                    }
                                                    if (V2 != null) {
                                                    }
                                                    charSequence17 = charSequence5;
                                                    str19 = str27;
                                                    i7 = i4;
                                                    charSequence18 = V2;
                                                    charSequence19 = charSequence6;
                                                    str27 = str15;
                                                    charSequence20 = str18;
                                                    str20 = str14;
                                                }
                                                V2 = "";
                                                if (V2 != null) {
                                                }
                                                charSequence17 = charSequence5;
                                                str19 = str27;
                                                i7 = i4;
                                                charSequence18 = V2;
                                                charSequence19 = charSequence6;
                                                str27 = str15;
                                                charSequence20 = str18;
                                                str20 = str14;
                                            }
                                            if (z5) {
                                                TextPaint timeTextPaint = getTimeTextPaint();
                                                int ceil = (int) Math.ceil(timeTextPaint.measureText(str16));
                                                this.R2 = new StaticLayout(str16, timeTextPaint, ceil, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                i9 = nm.M(getIsPinned() ? 24.0f : 0.0f) + ceil;
                                                if (fj6.a0) {
                                                    this.P2 = nm.M(15.0f);
                                                } else {
                                                    this.P2 = zt6.A(15.0f, getMeasuredWidth(), i9);
                                                }
                                            } else {
                                                this.R2 = str3;
                                                this.P2 = 0;
                                                i9 = 0;
                                            }
                                            if (K()) {
                                                boolean z31 = fj6.a0;
                                                int i29 = this.P2;
                                                if (z31) {
                                                    this.S2 = nm.M(4.0f) + i29 + i9;
                                                } else {
                                                    this.S2 = (i29 - yle.Y0.getIntrinsicWidth()) - nm.M(4.0f);
                                                }
                                                i10 = yle.Y0.getIntrinsicWidth() + nm.M(4.0f);
                                                i9 += i10;
                                            } else {
                                                i10 = 0;
                                            }
                                            if (fj6.a0) {
                                                A = zt6.A(this.L + 13, getMeasuredWidth() - this.B2, i9);
                                                this.C2 = A;
                                                this.B2 += i9;
                                            } else {
                                                A = zt6.A(22.0f, getMeasuredWidth() - this.B2, i9);
                                                this.C2 = A;
                                            }
                                            if (this.K2) {
                                                this.C2 = A - (yle.X0.getIntrinsicWidth() + nm.M(fj6.a0 ? 8.0f : 4.0f));
                                            }
                                            if (this.W2) {
                                                int M10 = nm.M(5.0f) + yle.U0.getIntrinsicWidth();
                                                this.C2 -= M10;
                                                boolean z32 = fj6.a0;
                                                int i30 = this.P2;
                                                if (z32) {
                                                    this.Z2 = nm.M(5.0f) + i30 + i9;
                                                    this.B2 += M10;
                                                } else {
                                                    this.Z2 = (i30 - i10) - M10;
                                                }
                                            } else if (this.V2) {
                                                int M11 = nm.M(5.0f) + yle.Q0.getIntrinsicWidth();
                                                int i31 = this.C2 - M11;
                                                this.C2 = i31;
                                                if (this.U2) {
                                                    this.C2 = y69.f(8.0f, yle.T0.getIntrinsicWidth(), i31);
                                                    boolean z33 = fj6.a0;
                                                    int i32 = this.P2;
                                                    if (z33) {
                                                        int M12 = nm.M(5.0f) + i32 + i9;
                                                        this.X2 = M12;
                                                        this.b3 = nm.M(5.5f) + M12;
                                                        this.B2 = oq1.h(8.0f, yle.T0.getIntrinsicWidth() + M11, this.B2);
                                                    } else {
                                                        int i33 = (i32 - i10) - M11;
                                                        this.b3 = i33;
                                                        this.X2 = i33 - nm.M(5.5f);
                                                    }
                                                } else {
                                                    boolean z34 = fj6.a0;
                                                    int i34 = this.P2;
                                                    if (z34) {
                                                        this.Y2 = nm.M(5.0f) + i34 + i9;
                                                        this.B2 += M11;
                                                    } else {
                                                        this.Y2 = (i34 - i10) - M11;
                                                    }
                                                }
                                            }
                                            z11 = (!this.c1 || this.T0 || this.e1 || this.f1 > 0.0f) && !this.n4 && ((b = this.t4) == 0 || b == 3);
                                            if (!this.p4 && this.r4.c() != null) {
                                                int M13 = nm.M(36.0f);
                                                if (z11) {
                                                    M13 += yle.Z0.getIntrinsicWidth() + nm.M(6.0f);
                                                }
                                                this.C2 -= M13;
                                                if (fj6.a0) {
                                                    this.B2 += M13;
                                                }
                                            } else if (z11) {
                                                int intrinsicWidth = yle.Z0.getIntrinsicWidth() + nm.M(6.0f);
                                                if (this.p4) {
                                                    intrinsicWidth += nm.M(36.0f);
                                                } else if (this.t4 == 3) {
                                                    intrinsicWidth += yle.f1.getIntrinsicWidth() + nm.M(6.0f);
                                                }
                                                this.C2 -= intrinsicWidth;
                                                if (fj6.a0) {
                                                    this.B2 += intrinsicWidth;
                                                }
                                            } else if (this.n4) {
                                                int intrinsicWidth2 = yle.c1.getIntrinsicWidth() + nm.M(6.0f);
                                                this.C2 -= intrinsicWidth2;
                                                if (fj6.a0) {
                                                    this.B2 += intrinsicWidth2;
                                                }
                                            } else if (this.p4) {
                                                int M14 = nm.M(36.0f);
                                                this.C2 -= M14;
                                                if (fj6.a0) {
                                                    this.B2 += M14;
                                                }
                                            } else if (this.t4 != 0) {
                                                int M15 = nm.M(6.0f);
                                                byte b4 = this.t4;
                                                int intrinsicWidth3 = (b4 != 1 ? b4 != 3 ? yle.e1 : yle.f1 : yle.d1).getIntrinsicWidth() + M15;
                                                this.C2 -= intrinsicWidth3;
                                                if (fj6.a0) {
                                                    this.B2 += intrinsicWidth3;
                                                }
                                            }
                                            if (this.o4) {
                                                this.C2 -= nm.M(21.0f);
                                            }
                                            M7 = this.C2 - nm.M(12.0f);
                                            if (M7 < 0) {
                                                M7 = 0;
                                            }
                                            if (charSequence18 instanceof String) {
                                                charSequence18 = ((String) charSequence18).replace(c, ' ');
                                            }
                                            if (this.H2) {
                                                f3 = 36.0f;
                                                try {
                                                    this.E2 = charSequence18.length() == TextUtils.ellipsize(charSequence18, yle.y0[this.H0 ? 1 : 0], (float) M7, TextUtils.TruncateAt.END).length();
                                                    M7 += nm.M(48.0f);
                                                } catch (Exception e4) {
                                                    e = e4;
                                                    ug4.f(e);
                                                    this.t3 = nn.update(0, (View) this, this.t3, this.D2);
                                                    if (this.v2) {
                                                    }
                                                    f4 = 39.0f;
                                                    f5 = 8.0f;
                                                    f6 = 13.0f;
                                                    M = nm.M(11.0f);
                                                    this.u3 = nm.M(32.0f);
                                                    this.Q2 = nm.M(13.0f);
                                                    this.y3 = nm.M(42.33f);
                                                    this.G3 = nm.M(43.0f);
                                                    this.Q3 = nm.M(42.33f);
                                                    this.a3 = nm.M(13.0f);
                                                    int measuredWidth42 = getMeasuredWidth() - nm.M(this.L + 21);
                                                    if (fj6.a0) {
                                                    }
                                                    this.x0.F.set(M2, M, nm.M(56.0f) + M2, nm.M(56.0f) + M);
                                                    i11 = 0;
                                                    while (true) {
                                                        imageReceiverArr = this.Y1;
                                                        if (i11 < imageReceiverArr.length) {
                                                        }
                                                        imageReceiverArr[i11].g0(((this.P4 + 2) * i11) + M3, ((nm.M(31.0f) + M) + (this.T ? nm.M(20.0f) : 0)) - ((this.v2 || apa.l1 || (ziaVar = this.w0) == null || ziaVar.C()) ? 0 : nm.M(9.0f)), nm.M(18.0f), nm.M(18.0f));
                                                        i11++;
                                                    }
                                                    i12 = measuredWidth42;
                                                    i13 = M;
                                                    if (fj6.a0) {
                                                    }
                                                    if (this.T) {
                                                    }
                                                    if (!this.v2) {
                                                    }
                                                    this.Q2 -= nm.M(6.0f);
                                                    this.a3 -= nm.M(6.0f);
                                                    if (getIsPinned()) {
                                                    }
                                                    if (this.x3) {
                                                    }
                                                    if (this.x3) {
                                                    }
                                                    this.L3 = z12;
                                                    if (z12) {
                                                    }
                                                    if (z18) {
                                                    }
                                                    max = Math.max(nm.M(12.0f), i12);
                                                    this.k3 = nm.M((!this.v2 || apa.l1) ? 58.0f : 62.0f);
                                                    if (!this.v2) {
                                                    }
                                                    this.k3 -= nm.M(!X() ? 10.0f : 12.0f);
                                                    X = X();
                                                    boolean z272 = this.v2;
                                                    if (!X) {
                                                    }
                                                    if (this.T) {
                                                    }
                                                    this.r3 = nn.update(0, (View) this, this.r3, this.w3);
                                                    if (TextUtils.isEmpty(str19)) {
                                                    }
                                                    this.s3 = nn.update(0, (View) this, this.s3, this.l3);
                                                    if (!TextUtils.isEmpty(charSequence17)) {
                                                    }
                                                    if (charSequence19 instanceof Spannable) {
                                                    }
                                                    if (this.v2) {
                                                    }
                                                    this.d0 = yle.C0[this.H0 ? 1 : 0];
                                                    charSequence23 = charSequence20;
                                                    charSequence24 = null;
                                                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                                                    if (this.v2) {
                                                    }
                                                    if (this.U1 > 0) {
                                                    }
                                                    int i222 = max;
                                                    TextPaint textPaint62 = this.d0;
                                                    float M92 = nm.M(1.0f);
                                                    TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                                                    this.i3 = mab.b(charSequence23, textPaint62, i222, M92, i222, charSequence24 == null ? 1 : 2);
                                                    max = i222;
                                                    this.m3.addAll(this.n3);
                                                    this.n3.clear();
                                                    b2 = 3;
                                                    kza.b(this, this.i3, -2, -2, this.m3, this.n3);
                                                    this.q3 = nn.update(0, (View) this, this.q3, this.i3);
                                                    z13 = fj6.a0;
                                                    StaticLayout staticLayout42 = this.D2;
                                                    if (z13) {
                                                    }
                                                    staticLayout2 = this.j3;
                                                    if (staticLayout2 != null) {
                                                    }
                                                    m0();
                                                }
                                            } else {
                                                f3 = 36.0f;
                                            }
                                            float f92 = M7;
                                            this.U = yle.y0[this.H0 ? 1 : 0].measureText(charSequence18.toString()) > f92;
                                            if (!this.T) {
                                                charSequence18 = TextUtils.ellipsize(charSequence18, yle.y0[this.H0 ? 1 : 0], f92, TextUtils.TruncateAt.END);
                                            }
                                            CharSequence l32 = oz3.l(charSequence18, yle.y0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
                                            dc7 dc7Var222 = this.i1;
                                            CharSequence charSequence37 = (dc7Var222 == null && dc7Var222.C2() && (z15 = nm.z1(l32, this.i1.b2, this.N4)) != null) ? z15 : l32;
                                            if (this.T) {
                                                TextPaint textPaint7 = yle.y0[this.H0 ? 1 : 0];
                                                Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
                                                TextUtils.TruncateAt truncateAt3 = TextUtils.TruncateAt.END;
                                                staticLayout3 = mab.b(charSequence37, textPaint7, M7, 0.0f, M7, 2);
                                                this.D2 = staticLayout3;
                                            } else {
                                                staticLayout3 = new StaticLayout(charSequence37, yle.y0[this.H0 ? 1 : 0], Math.max(M7, this.C2), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                this.D2 = staticLayout3;
                                            }
                                            this.F2 = (this.H2 || !staticLayout3.isRtlCharAt(0)) ? 0.0f : -nm.M(f3);
                                            this.G2 = this.D2.isRtlCharAt(0);
                                            this.t3 = nn.update(0, (View) this, this.t3, this.D2);
                                            if (this.v2 && !apa.l1) {
                                                int M16 = nm.M(9.0f);
                                                this.u3 = nm.M(31.0f);
                                                this.Q2 = nm.M(f2);
                                                this.y3 = nm.M(38.0f);
                                                this.G3 = nm.M(39.0f);
                                                this.Q3 = nm.M(this.S ? 35.0f : 38.0f);
                                                this.a3 = nm.M(f);
                                                i12 = getMeasuredWidth() - nm.M((this.L + 20) - (fj6.a0 ? 0 : 12));
                                                if (fj6.a0) {
                                                    int M17 = nm.M(22.0f);
                                                    this.v3 = M17;
                                                    this.f3 = M17;
                                                    this.h3 = M17;
                                                    this.g3 = M17;
                                                    f4 = 39.0f;
                                                    M5 = getMeasuredWidth() - nm.M(this.K + 52);
                                                    f8 = 9.0f;
                                                    M6 = M5 - nm.M(((this.P4 + 2) * this.U1) + 9);
                                                } else {
                                                    f4 = 39.0f;
                                                    f8 = 9.0f;
                                                    int M18 = nm.M(this.L + 4);
                                                    this.v3 = M18;
                                                    this.f3 = M18;
                                                    this.h3 = M18;
                                                    this.g3 = M18;
                                                    M5 = nm.M(this.K);
                                                    M6 = nm.M(67.0f) + M5;
                                                }
                                                f6 = 13.0f;
                                                f5 = 8.0f;
                                                i13 = M16;
                                                this.x0.F.set(M5, M16, nm.M(52.0f) + M5, nm.M(52.0f) + i13);
                                                int i35 = 0;
                                                while (true) {
                                                    ImageReceiver[] imageReceiverArr3 = this.Y1;
                                                    if (i35 >= imageReceiverArr3.length) {
                                                        break;
                                                    }
                                                    imageReceiverArr3[i35].g0(((this.P4 + 2) * i35) + M6, ((nm.M(30.0f) + i13) + (this.T ? nm.M(20.0f) : 0)) - ((this.v2 || apa.l1 || (ziaVar3 = this.w0) == null || ziaVar3.C()) ? 0 : nm.M(f8)), nm.M(this.P4), nm.M(this.P4));
                                                    i35++;
                                                }
                                            } else {
                                                f4 = 39.0f;
                                                f5 = 8.0f;
                                                f6 = 13.0f;
                                                M = nm.M(11.0f);
                                                this.u3 = nm.M(32.0f);
                                                this.Q2 = nm.M(13.0f);
                                                this.y3 = nm.M(42.33f);
                                                this.G3 = nm.M(43.0f);
                                                this.Q3 = nm.M(42.33f);
                                                this.a3 = nm.M(13.0f);
                                                int measuredWidth422 = getMeasuredWidth() - nm.M(this.L + 21);
                                                if (fj6.a0) {
                                                    int M19 = nm.M(this.L + 6);
                                                    this.v3 = M19;
                                                    this.f3 = M19;
                                                    this.h3 = M19;
                                                    this.g3 = M19;
                                                    M2 = nm.M(this.K);
                                                    M3 = nm.M(69.0f) + M2;
                                                } else {
                                                    int M20 = nm.M(f2);
                                                    this.v3 = M20;
                                                    this.f3 = M20;
                                                    this.h3 = M20;
                                                    this.g3 = M20;
                                                    M2 = getMeasuredWidth() - nm.M(this.K + 56);
                                                    M3 = M2 - nm.M(31.0f);
                                                }
                                                this.x0.F.set(M2, M, nm.M(56.0f) + M2, nm.M(56.0f) + M);
                                                i11 = 0;
                                                while (true) {
                                                    imageReceiverArr = this.Y1;
                                                    if (i11 < imageReceiverArr.length) {
                                                        break;
                                                    }
                                                    imageReceiverArr[i11].g0(((this.P4 + 2) * i11) + M3, ((nm.M(31.0f) + M) + (this.T ? nm.M(20.0f) : 0)) - ((this.v2 || apa.l1 || (ziaVar = this.w0) == null || ziaVar.C()) ? 0 : nm.M(9.0f)), nm.M(18.0f), nm.M(18.0f));
                                                    i11++;
                                                }
                                                i12 = measuredWidth422;
                                                i13 = M;
                                            }
                                            if (fj6.a0) {
                                                this.c3 = this.f3;
                                                this.d3 = getMeasuredWidth() - nm.M(64.0f);
                                            } else {
                                                this.d3 = getMeasuredWidth() - nm.M(this.L);
                                                this.c3 = nm.M(64.0f);
                                            }
                                            if (this.T) {
                                                this.u3 = nm.M(20.0f) + this.u3;
                                            }
                                            if (((!this.v2 && !apa.l1) || X()) && (ziaVar2 = this.w0) != null && !ziaVar2.C()) {
                                                this.Q2 -= nm.M(6.0f);
                                                this.a3 -= nm.M(6.0f);
                                            }
                                            if (getIsPinned()) {
                                                if (fj6.a0) {
                                                    this.H3 = nm.M(14.0f);
                                                } else {
                                                    this.H3 = (getMeasuredWidth() - yle.h1.getIntrinsicWidth()) - nm.M(14.0f);
                                                }
                                            }
                                            if (this.x3) {
                                                int M21 = nm.M(29.0f);
                                                i12 -= M21;
                                                if (fj6.a0) {
                                                    this.z3 = nm.M(15.666f);
                                                    this.f3 += M21;
                                                    this.h3 += M21;
                                                    this.g3 += M21;
                                                    this.v3 += M21;
                                                } else {
                                                    this.z3 = getMeasuredWidth() - nm.M(36.3333f);
                                                }
                                                f7 = 25.0f;
                                            } else if (str20 != null || str27 != null || this.g4 || this.h4) {
                                                f7 = 25.0f;
                                                if (str20 != null) {
                                                    this.S3 = Math.max(nm.M(f5), (int) Math.ceil(yle.J0.measureText(str20)));
                                                    this.b4 = new StaticLayout(str20, yle.J0, this.S3, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                                    int M22 = nm.M(f) + this.S3;
                                                    i12 -= M22;
                                                    if (fj6.a0) {
                                                        this.R3 = nm.M(15.666f);
                                                        this.f3 += M22;
                                                        this.h3 += M22;
                                                        this.g3 += M22;
                                                        this.v3 += M22;
                                                    } else {
                                                        this.R3 = nu8.C(12.666f, this.S3, getMeasuredWidth() - nm.M(15.666f));
                                                    }
                                                    this.K3 = true;
                                                } else {
                                                    this.S3 = 0;
                                                }
                                                if (str27 != null) {
                                                    if (this.M0 != 0) {
                                                        this.l4 = Math.max(nm.M(f5), (int) Math.ceil(yle.J0.measureText(str27)));
                                                        this.m4 = new StaticLayout(str27, yle.J0, this.l4, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                                    } else {
                                                        this.l4 = nm.M(f5);
                                                    }
                                                    int M23 = nm.M(f) + this.l4;
                                                    i12 -= M23;
                                                    if (fj6.a0) {
                                                        int M24 = nm.M(15.666f);
                                                        int i36 = this.S3;
                                                        this.i4 = M24 + (i36 != 0 ? i36 + nm.M(f) : 0);
                                                        this.f3 += M23;
                                                        this.h3 += M23;
                                                        this.g3 += M23;
                                                        this.v3 += M23;
                                                    } else {
                                                        int C = nu8.C(12.666f, this.l4, getMeasuredWidth()) - nm.M(15.666f);
                                                        int i37 = this.S3;
                                                        this.i4 = C - (i37 != 0 ? i37 + nm.M(f) : 0);
                                                    }
                                                    this.f4 = true;
                                                } else {
                                                    this.l4 = 0;
                                                }
                                                if (this.g4) {
                                                    int M25 = nm.M(25.0f);
                                                    i12 -= M25;
                                                    if (fj6.a0) {
                                                        int M26 = nm.M(15.666f);
                                                        this.j4 = M26;
                                                        if (this.f4) {
                                                            int i38 = this.l4;
                                                            M26 += i38 != 0 ? i38 + nm.M(f) : 0;
                                                            this.j4 = M26;
                                                        }
                                                        if (this.K3) {
                                                            int i39 = this.S3;
                                                            this.j4 = M26 + (i39 != 0 ? i39 + nm.M(f) : 0);
                                                        }
                                                        this.f3 += M25;
                                                        this.h3 += M25;
                                                        this.g3 += M25;
                                                        this.v3 += M25;
                                                    } else {
                                                        int measuredWidth5 = getMeasuredWidth() - nm.M(36.332f);
                                                        this.j4 = measuredWidth5;
                                                        if (this.f4) {
                                                            int i40 = this.l4;
                                                            measuredWidth5 -= i40 != 0 ? i40 + nm.M(f) : 0;
                                                            this.j4 = measuredWidth5;
                                                        }
                                                        if (this.K3) {
                                                            int i41 = this.S3;
                                                            this.j4 = measuredWidth5 - (i41 != 0 ? i41 + nm.M(f) : 0);
                                                        }
                                                    }
                                                }
                                                if (this.h4) {
                                                    int M27 = nm.M(25.0f);
                                                    i12 -= M27;
                                                    if (fj6.a0) {
                                                        int M28 = nm.M(15.666f);
                                                        this.k4 = M28;
                                                        if (this.g4) {
                                                            M28 += nm.M(25.0f);
                                                            this.k4 = M28;
                                                        }
                                                        if (this.f4) {
                                                            int i42 = this.l4;
                                                            M28 += i42 != 0 ? i42 + nm.M(f) : 0;
                                                            this.k4 = M28;
                                                        }
                                                        if (this.K3) {
                                                            int i43 = this.S3;
                                                            this.k4 = M28 + (i43 != 0 ? i43 + nm.M(f) : 0);
                                                        }
                                                        this.f3 += M27;
                                                        this.h3 += M27;
                                                        this.g3 += M27;
                                                        this.v3 += M27;
                                                    } else {
                                                        int measuredWidth6 = getMeasuredWidth() - nm.M(36.332f);
                                                        this.k4 = measuredWidth6;
                                                        if (this.g4) {
                                                            measuredWidth6 -= nm.M(25.0f);
                                                            this.k4 = measuredWidth6;
                                                        }
                                                        if (this.f4) {
                                                            int i44 = this.l4;
                                                            measuredWidth6 -= i44 != 0 ? i44 + nm.M(f) : 0;
                                                            this.k4 = measuredWidth6;
                                                        }
                                                        if (this.K3) {
                                                            int i45 = this.S3;
                                                            this.k4 = measuredWidth6 - (i45 != 0 ? i45 + nm.M(f) : 0);
                                                        }
                                                    }
                                                }
                                            } else if (!this.M1 || W() || X() || U() || !faf.v(this.j2) || !this.j2.bot_has_main_app) {
                                                f7 = 25.0f;
                                                this.K3 = false;
                                                this.f4 = false;
                                            } else {
                                                setOpenBotButton(true);
                                                int M29 = (int) (nm.M(26.0f) + this.L1.c);
                                                int M30 = nm.M(f6);
                                                i12 -= M29;
                                                int M31 = (this.v2 || apa.l1) ? nm.M(40.0f) : this.S ? nm.M(33.0f) : nm.M(f3);
                                                boolean z35 = fj6.a0;
                                                RectF rectF = this.K1;
                                                if (z35) {
                                                    int M32 = nm.M(f6);
                                                    f7 = 25.0f;
                                                    rectF.set(nm.M(f6), M31, M32 + M29, nm.M(28.0f) + M31);
                                                    int i46 = M29 + M30;
                                                    this.f3 += i46;
                                                    this.h3 += i46;
                                                    this.g3 += i46;
                                                    this.v3 += i46;
                                                } else {
                                                    rectF.set((getMeasuredWidth() - M29) - nm.M(f6), M31, getMeasuredWidth() - nm.M(f6), nm.M(28.0f) + M31);
                                                    f7 = 25.0f;
                                                }
                                                this.K3 = false;
                                                this.f4 = false;
                                            }
                                            z12 = this.x3 && this.J0 == null && !W() && !X() && !U() && (this.V0 > 0 || this.W0) && (dc7Var8 = this.i1) != null && !dc7Var8.c4() && (this.i1.k.action instanceof mfc);
                                            this.L3 = z12;
                                            if (z12) {
                                                int M33 = (this.K3 && this.P3) ? this.S3 + nm.M(f) : 0;
                                                if (this.f4 && this.P3) {
                                                    M33 = y69.v(f, this.l4, M33);
                                                }
                                                if (this.g4) {
                                                    M33 += nm.M(f7);
                                                }
                                                if (this.h4) {
                                                    M33 += nm.M(f7);
                                                }
                                                if (this.H1) {
                                                    M33 = y69.v(4.0f, (int) this.K1.width(), M33);
                                                }
                                                this.M3 = fj6.a0 ? nm.M(15.666f) + M33 : zt6.A(43.666f, getMeasuredWidth(), M33);
                                                i12 -= nm.M(32.0f);
                                                if (fj6.a0) {
                                                    this.f3 = nm.M(32.0f) + this.f3;
                                                    this.h3 = nm.M(32.0f) + this.h3;
                                                    this.g3 = nm.M(32.0f) + this.g3;
                                                    this.v3 = nm.M(32.0f) + this.v3;
                                                }
                                            }
                                            if (z18) {
                                                if (charSequence19 == null) {
                                                    charSequence19 = "";
                                                }
                                                int length5 = charSequence19.length();
                                                CharSequence charSequence38 = charSequence19;
                                                if (length5 > 150) {
                                                    charSequence38 = charSequence19.subSequence(0, ex7.f2);
                                                }
                                                charSequence19 = oz3.l(((this.v2 || apa.l1) && !R() && charSequence20 == null) ? nm.Y2(charSequence38) : nm.O2(charSequence38), yle.C0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
                                                dc7 dc7Var25 = this.i1;
                                                if (dc7Var25 != null && (z14 = nm.z1(charSequence19, dc7Var25.b2, this.N4)) != null) {
                                                    charSequence19 = z14;
                                                }
                                            }
                                            max = Math.max(nm.M(12.0f), i12);
                                            this.k3 = nm.M((!this.v2 || apa.l1) ? 58.0f : 62.0f);
                                            if (((!this.v2 && !apa.l1) || X()) && R()) {
                                                this.k3 -= nm.M(!X() ? 10.0f : 12.0f);
                                            }
                                            X = X();
                                            boolean z2722 = this.v2;
                                            if (!X) {
                                                this.e3 = nm.M((z2722 || apa.l1) ? 34.0f : f4);
                                                int i47 = 0;
                                                while (true) {
                                                    ImageReceiver[] imageReceiverArr4 = this.Y1;
                                                    if (i47 >= imageReceiverArr4.length) {
                                                        break;
                                                    }
                                                    imageReceiverArr4[i47].P0 = this.k3;
                                                    i47++;
                                                }
                                            } else if ((z2722 || apa.l1) && !R() && charSequence20 != null && (this.M0 == 0 || this.P0 == 1)) {
                                                try {
                                                    dc7Var7 = this.i1;
                                                } catch (Exception e5) {
                                                    e = e5;
                                                }
                                                if (dc7Var7 != null && dc7Var7.C2()) {
                                                    CharSequence z111 = nm.z1(charSequence20, this.i1.b2, this.N4);
                                                    if (z111 != null) {
                                                        charSequence22 = z111;
                                                        TextPaint textPaint8 = yle.D0;
                                                        Layout.Alignment alignment4 = Layout.Alignment.ALIGN_NORMAL;
                                                        TextUtils.TruncateAt truncateAt4 = TextUtils.TruncateAt.END;
                                                        this.w3 = mab.b(charSequence22, textPaint8, max, 0.0f, max, 1);
                                                        charSequence20 = charSequence22;
                                                        this.e3 = nm.M(51.0f);
                                                        M4 = (this.U || !this.S) ? 0 : nm.M(20.0f);
                                                        i14 = 0;
                                                        while (true) {
                                                            imageReceiverArr2 = this.Y1;
                                                            if (i14 >= imageReceiverArr2.length) {
                                                                break;
                                                            }
                                                            imageReceiverArr2[i14].P0 = nm.M(40.0f) + i13 + M4;
                                                            i14++;
                                                        }
                                                    }
                                                }
                                                charSequence22 = charSequence20;
                                                TextPaint textPaint82 = yle.D0;
                                                Layout.Alignment alignment42 = Layout.Alignment.ALIGN_NORMAL;
                                                TextUtils.TruncateAt truncateAt42 = TextUtils.TruncateAt.END;
                                                this.w3 = mab.b(charSequence22, textPaint82, max, 0.0f, max, 1);
                                                charSequence20 = charSequence22;
                                                this.e3 = nm.M(51.0f);
                                                if (this.U) {
                                                }
                                                i14 = 0;
                                                while (true) {
                                                    imageReceiverArr2 = this.Y1;
                                                    if (i14 >= imageReceiverArr2.length) {
                                                    }
                                                    imageReceiverArr2[i14].P0 = nm.M(40.0f) + i13 + M4;
                                                    i14++;
                                                }
                                            } else {
                                                this.w3 = null;
                                                if (this.v2 || apa.l1) {
                                                    this.e3 = nm.M(32.0f);
                                                    int M34 = (this.U && this.S) ? nm.M(20.0f) : 0;
                                                    int i48 = 0;
                                                    while (true) {
                                                        ImageReceiver[] imageReceiverArr5 = this.Y1;
                                                        if (i48 >= imageReceiverArr5.length) {
                                                            break;
                                                        }
                                                        imageReceiverArr5[i48].P0 = nm.M(21.0f) + i13 + M34;
                                                        i48++;
                                                    }
                                                } else {
                                                    this.e3 = nm.M(f4);
                                                }
                                            }
                                            if (this.T) {
                                                this.e3 = nm.M(20.0f) + this.e3;
                                            }
                                            this.r3 = nn.update(0, (View) this, this.r3, this.w3);
                                            if (TextUtils.isEmpty(str19)) {
                                                this.l3 = null;
                                            } else {
                                                this.l3 = new StaticLayout(TextUtils.ellipsize(oz3.l(str19, this.d0.getFontMetricsInt(), false), this.d0, max - nm.M(26.0f), TextUtils.TruncateAt.END), this.d0, max - nm.M(20.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                this.o3.addAll(this.p3);
                                                this.p3.clear();
                                                kza.c(this, this.l3, this.o3, this.p3);
                                            }
                                            this.s3 = nn.update(0, (View) this, this.s3, this.l3);
                                            if (!TextUtils.isEmpty(charSequence17)) {
                                                if ((this.v2 || apa.l1) && !R()) {
                                                    TextPaint textPaint9 = yle.E0[this.H0 ? 1 : 0];
                                                    Layout.Alignment alignment5 = Layout.Alignment.ALIGN_NORMAL;
                                                    float M35 = nm.M(1.0f);
                                                    TextUtils.TruncateAt truncateAt5 = TextUtils.TruncateAt.END;
                                                    this.j3 = mab.b(charSequence17, textPaint9, max, M35, max, 1);
                                                } else {
                                                    int i49 = max;
                                                    try {
                                                        this.j3 = new StaticLayout(TextUtils.ellipsize(charSequence17, this.d0, max - nm.M(12.0f), TextUtils.TruncateAt.END), yle.E0[this.H0 ? 1 : 0], i49, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                    } catch (Exception e6) {
                                                        e = e6;
                                                        max = i49;
                                                        ug4.f(e);
                                                        if (charSequence19 instanceof Spannable) {
                                                        }
                                                        if (this.v2) {
                                                        }
                                                        this.d0 = yle.C0[this.H0 ? 1 : 0];
                                                        charSequence23 = charSequence20;
                                                        charSequence24 = null;
                                                        Layout.Alignment alignment22 = Layout.Alignment.ALIGN_NORMAL;
                                                        if (this.v2) {
                                                        }
                                                        if (this.U1 > 0) {
                                                        }
                                                        int i2222 = max;
                                                        TextPaint textPaint622 = this.d0;
                                                        float M922 = nm.M(1.0f);
                                                        TextUtils.TruncateAt truncateAt22 = TextUtils.TruncateAt.END;
                                                        this.i3 = mab.b(charSequence23, textPaint622, i2222, M922, i2222, charSequence24 == null ? 1 : 2);
                                                        max = i2222;
                                                        this.m3.addAll(this.n3);
                                                        this.n3.clear();
                                                        b2 = 3;
                                                        kza.b(this, this.i3, -2, -2, this.m3, this.n3);
                                                        this.q3 = nn.update(0, (View) this, this.q3, this.i3);
                                                        z13 = fj6.a0;
                                                        StaticLayout staticLayout422 = this.D2;
                                                        if (z13) {
                                                        }
                                                        staticLayout2 = this.j3;
                                                        if (staticLayout2 != null) {
                                                        }
                                                        m0();
                                                    }
                                                }
                                            }
                                            if (charSequence19 instanceof Spannable) {
                                                try {
                                                    Spannable spannable = (Spannable) charSequence19;
                                                    for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
                                                        if ((obj instanceof ClickableSpan) || (obj instanceof dm2) || ((this.N0 == 0 && !W() && (obj instanceof s6f)) || (obj instanceof zl2) || (obj instanceof yb9) || (obj instanceof xb9) || ((obj instanceof StyleSpan) && ((StyleSpan) obj).getStyle() == 1))) {
                                                            spannable.removeSpan(obj);
                                                        }
                                                    }
                                                } catch (Exception e7) {
                                                    e = e7;
                                                    staticLayout = null;
                                                    b2 = 3;
                                                    this.i3 = staticLayout;
                                                    ug4.f(e);
                                                    this.q3 = nn.update(0, (View) this, this.q3, this.i3);
                                                    z13 = fj6.a0;
                                                    StaticLayout staticLayout4222 = this.D2;
                                                    if (z13) {
                                                    }
                                                    staticLayout2 = this.j3;
                                                    if (staticLayout2 != null) {
                                                    }
                                                    m0();
                                                }
                                            }
                                            if ((!this.v2 || apa.l1) && !R() && this.M0 != 0 && this.P0 > 1) {
                                                this.d0 = yle.C0[this.H0 ? 1 : 0];
                                                charSequence23 = charSequence20;
                                                charSequence24 = null;
                                            } else {
                                                if ((this.v2 || apa.l1) && !R() && charSequence20 == null) {
                                                    charSequence25 = charSequence19;
                                                    if (qe2.p0(this.k2)) {
                                                        charSequence25 = charSequence19;
                                                    }
                                                    charSequence24 = charSequence20;
                                                    charSequence23 = charSequence25;
                                                }
                                                charSequence25 = (X() || !(charSequence19 instanceof Spanned) || ((wi3[]) ((Spanned) charSequence19).getSpans(0, charSequence19.length(), wi3.class)).length > 0) ? TextUtils.ellipsize(charSequence19, this.d0, max - nm.M(12.0f), TextUtils.TruncateAt.END) : TextUtils.ellipsize(charSequence19, this.d0, max - nm.M(((this.P4 + 2) * this.U1) + 15), TextUtils.TruncateAt.END);
                                                charSequence24 = charSequence20;
                                                charSequence23 = charSequence25;
                                            }
                                            Layout.Alignment alignment222 = Layout.Alignment.ALIGN_NORMAL;
                                            if ((!this.v2 || apa.l1) && !R()) {
                                                if (this.U1 > 0 && charSequence24 != null) {
                                                    max += nm.M(5.0f);
                                                }
                                                int i22222 = max;
                                                TextPaint textPaint6222 = this.d0;
                                                float M9222 = nm.M(1.0f);
                                                TextUtils.TruncateAt truncateAt222 = TextUtils.TruncateAt.END;
                                                this.i3 = mab.b(charSequence23, textPaint6222, i22222, M9222, i22222, charSequence24 == null ? 1 : 2);
                                                max = i22222;
                                            } else {
                                                if (this.U1 > 0) {
                                                    max += nm.M(((this.P4 + 2) * r0) + 3);
                                                    if (fj6.a0 && !X()) {
                                                        this.f3 -= nm.M(((this.P4 + 2) * this.U1) + 3);
                                                    }
                                                }
                                                int i50 = max;
                                                try {
                                                    this.i3 = new StaticLayout(charSequence23, this.d0, i50, alignment222, 1.0f, 0.0f, false);
                                                    max = i50;
                                                } catch (Exception e8) {
                                                    e = e8;
                                                    b2 = 3;
                                                    max = i50;
                                                    staticLayout = null;
                                                    this.i3 = staticLayout;
                                                    ug4.f(e);
                                                    this.q3 = nn.update(0, (View) this, this.q3, this.i3);
                                                    z13 = fj6.a0;
                                                    StaticLayout staticLayout42222 = this.D2;
                                                    if (z13) {
                                                    }
                                                    staticLayout2 = this.j3;
                                                    if (staticLayout2 != null) {
                                                    }
                                                    m0();
                                                }
                                            }
                                            this.m3.addAll(this.n3);
                                            this.n3.clear();
                                            b2 = 3;
                                            kza.b(this, this.i3, -2, -2, this.m3, this.n3);
                                            this.q3 = nn.update(0, (View) this, this.q3, this.i3);
                                            z13 = fj6.a0;
                                            StaticLayout staticLayout422222 = this.D2;
                                            if (z13) {
                                                if (staticLayout422222 != null && staticLayout422222.getLineCount() > 0) {
                                                    float lineRight = this.D2.getLineRight(0);
                                                    if (this.H2) {
                                                        lineRight = Math.min(this.C2, lineRight);
                                                    }
                                                    if (lineRight == this.C2) {
                                                        double ceil2 = Math.ceil(this.D2.getLineWidth(0));
                                                        if (this.H2) {
                                                            ceil2 = Math.min(this.C2, ceil2);
                                                        }
                                                        double d = this.C2;
                                                        if (ceil2 < d) {
                                                            this.B2 = (int) (this.B2 - (d - ceil2));
                                                        }
                                                    }
                                                    if (this.o4) {
                                                        this.B2 = nm.M(21.0f) + this.B2;
                                                    }
                                                    int M36 = (int) (this.B2 + lineRight + nm.M(6.0f));
                                                    this.L2 = M36;
                                                    if (this.p4) {
                                                        this.M2 = nm.M(30.0f) + M36;
                                                    } else if (this.t4 == b2) {
                                                        this.M2 = nm.M(6.0f) + yle.f1.getIntrinsicWidth() + M36;
                                                    }
                                                }
                                                StaticLayout staticLayout5 = this.i3;
                                                float f10 = 2.1474836E9f;
                                                if (staticLayout5 != null && (lineCount3 = staticLayout5.getLineCount()) > 0) {
                                                    float f11 = 2.1474836E9f;
                                                    for (int i51 = 0; i51 < lineCount3; i51++) {
                                                        f11 = Math.min(f11, this.i3.getLineLeft(i51));
                                                    }
                                                    this.f3 = (int) (this.f3 - f11);
                                                }
                                                StaticLayout staticLayout6 = this.l3;
                                                if (staticLayout6 != null && (lineCount2 = staticLayout6.getLineCount()) > 0) {
                                                    float f12 = 2.1474836E9f;
                                                    for (int i52 = 0; i52 < lineCount2; i52++) {
                                                        f12 = Math.min(f12, this.l3.getLineLeft(i52));
                                                    }
                                                    this.g3 = (int) (this.g3 - f12);
                                                }
                                                StaticLayout staticLayout7 = this.j3;
                                                if (staticLayout7 != null && (lineCount = staticLayout7.getLineCount()) > 0) {
                                                    for (int i53 = 0; i53 < lineCount; i53++) {
                                                        f10 = Math.min(f10, this.j3.getLineLeft(i53));
                                                    }
                                                    this.h3 = (int) (this.h3 - f10);
                                                }
                                                StaticLayout staticLayout8 = this.w3;
                                                if (staticLayout8 != null && staticLayout8.getLineCount() > 0) {
                                                    this.v3 = (int) (this.v3 - this.w3.getLineLeft(0));
                                                }
                                            } else {
                                                if (staticLayout422222 != null && staticLayout422222.getLineCount() > 0) {
                                                    float lineLeft = this.D2.getLineLeft(0);
                                                    double ceil3 = Math.ceil(this.D2.getLineWidth(0));
                                                    int M37 = nm.M(12.0f) + this.B2;
                                                    this.B2 = M37;
                                                    if (this.o4) {
                                                        this.B2 = nm.M(21.0f) + M37;
                                                    }
                                                    if (this.H2) {
                                                        ceil3 = Math.min(this.C2, ceil3);
                                                    }
                                                    boolean z36 = this.c1;
                                                    if ((z36 || this.e1 || this.f1 > 0.0f) && this.t4 == b2) {
                                                        int M38 = (int) ((((this.C2 - ceil3) + this.B2) - nm.M(6.0f)) - yle.f1.getIntrinsicWidth());
                                                        this.L2 = M38;
                                                        this.M2 = (M38 - nm.M(6.0f)) - yle.Z0.getIntrinsicWidth();
                                                    } else if ((z36 || this.e1 || this.f1 > 0.0f) && !this.n4 && this.t4 == 0) {
                                                        boolean z37 = this.p4;
                                                        int i54 = this.B2;
                                                        int i55 = this.C2;
                                                        if (z37) {
                                                            int M39 = (int) ((((i55 - ceil3) - lineLeft) + i54) - nm.M(24.0f));
                                                            this.L2 = M39;
                                                            this.M2 = (M39 - nm.M(6.0f)) - yle.Z0.getIntrinsicWidth();
                                                        } else {
                                                            this.L2 = (int) ((((i55 - ceil3) + i54) - nm.M(6.0f)) - yle.Z0.getIntrinsicWidth());
                                                        }
                                                    } else if (this.n4) {
                                                        this.L2 = (int) ((((this.C2 - ceil3) + this.B2) - nm.M(6.0f)) - yle.c1.getIntrinsicWidth());
                                                    } else if (this.p4) {
                                                        int M40 = (int) ((((this.C2 - ceil3) - lineLeft) + this.B2) - nm.M(24.0f));
                                                        this.L2 = M40;
                                                        this.M2 = (M40 - nm.M(6.0f)) - yle.Z0.getIntrinsicWidth();
                                                    } else {
                                                        byte b5 = this.t4;
                                                        int i56 = this.B2;
                                                        int i57 = this.C2;
                                                        if (b5 != 0) {
                                                            double M41 = ((i57 - ceil3) + i56) - nm.M(6.0f);
                                                            byte b6 = this.t4;
                                                            this.L2 = (int) (M41 - (b6 != 1 ? b6 != b2 ? yle.e1 : yle.f1 : yle.d1).getIntrinsicWidth());
                                                        } else {
                                                            this.L2 = (int) ((((i57 - ceil3) + i56) - nm.M(6.0f)) - yle.Z0.getIntrinsicWidth());
                                                        }
                                                    }
                                                    if (lineLeft == 0.0f) {
                                                        double d2 = this.C2;
                                                        if (ceil3 < d2) {
                                                            this.B2 = (int) ((d2 - ceil3) + this.B2);
                                                        }
                                                    }
                                                }
                                                StaticLayout staticLayout9 = this.i3;
                                                int i58 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                if (staticLayout9 != null && (lineCount6 = staticLayout9.getLineCount()) > 0) {
                                                    int i59 = Integer.MAX_VALUE;
                                                    int i60 = 0;
                                                    while (true) {
                                                        if (i60 >= lineCount6) {
                                                            break;
                                                        }
                                                        if (this.i3.getLineLeft(i60) != 0.0f) {
                                                            i59 = 0;
                                                            break;
                                                        } else {
                                                            i59 = Math.min(i59, (int) (max - Math.ceil(this.i3.getLineWidth(i60))));
                                                            i60++;
                                                        }
                                                    }
                                                    if (i59 != Integer.MAX_VALUE) {
                                                        this.f3 += i59;
                                                    }
                                                }
                                                StaticLayout staticLayout10 = this.j3;
                                                if (staticLayout10 != null && (lineCount5 = staticLayout10.getLineCount()) > 0) {
                                                    int i61 = Integer.MAX_VALUE;
                                                    int i62 = 0;
                                                    while (true) {
                                                        if (i62 >= lineCount5) {
                                                            break;
                                                        }
                                                        if (this.j3.getLineLeft(i62) != 0.0f) {
                                                            i61 = 0;
                                                            break;
                                                        } else {
                                                            i61 = Math.min(i61, (int) (max - Math.ceil(this.j3.getLineWidth(i62))));
                                                            i62++;
                                                        }
                                                    }
                                                    if (i61 != Integer.MAX_VALUE) {
                                                        this.h3 += i61;
                                                    }
                                                }
                                                StaticLayout staticLayout11 = this.w3;
                                                if (staticLayout11 != null && staticLayout11.getLineCount() > 0 && this.w3.getLineLeft(0) == 0.0f) {
                                                    double ceil4 = Math.ceil(this.w3.getLineWidth(0));
                                                    double d3 = max;
                                                    if (ceil4 < d3) {
                                                        this.v3 = (int) ((d3 - ceil4) + this.v3);
                                                    }
                                                }
                                                StaticLayout staticLayout12 = this.l3;
                                                if (staticLayout12 != null && (lineCount4 = staticLayout12.getLineCount()) > 0) {
                                                    for (int i63 = 0; i63 < lineCount4; i63++) {
                                                        i58 = (int) Math.min(i58, this.l3.getWidth() - this.l3.getLineRight(i63));
                                                    }
                                                    this.g3 += i58;
                                                }
                                            }
                                            staticLayout2 = this.j3;
                                            if (staticLayout2 != null && this.n2 >= 0 && staticLayout2.getText().length() > 0) {
                                                if (i7 >= 0 || (i15 = i7 + 1) >= this.j3.getText().length()) {
                                                    primaryHorizontal = this.j3.getPrimaryHorizontal(0);
                                                    primaryHorizontal2 = this.j3.getPrimaryHorizontal(1);
                                                } else {
                                                    primaryHorizontal = this.j3.getPrimaryHorizontal(i7);
                                                    primaryHorizontal2 = this.j3.getPrimaryHorizontal(i15);
                                                }
                                                int i64 = this.h3;
                                                if (primaryHorizontal >= primaryHorizontal2) {
                                                    this.G4 = (int) (i64 + primaryHorizontal);
                                                } else {
                                                    this.G4 = (int) (i64 + primaryHorizontal2 + nm.M(3.0f));
                                                }
                                            }
                                            m0();
                                        }
                                        str17 = fj6.L0(2131754089);
                                    }
                                    str19 = str27;
                                    i7 = i4;
                                    charSequence18 = str17;
                                    str27 = str15;
                                    charSequence17 = charSequence5;
                                    str20 = str14;
                                    charSequence21 = charSequence6;
                                }
                                str13 = "";
                                dc7Var4 = this.i1;
                                if (dc7Var4 != null) {
                                }
                                this.U2 = false;
                                this.V2 = false;
                                this.W2 = dc7Var4 == null && dc7Var4.B4() && this.K0 == t9f.h(this.I0).e();
                                z7 = false;
                                this.K3 = false;
                                this.f4 = false;
                                this.g4 = false;
                                this.h4 = false;
                                this.x3 = false;
                                str14 = str3;
                                str15 = str14;
                                this.T2 = z7;
                                w1 = mk7.w1(this.I0);
                                if (this.m1 == 0) {
                                    this.D3 = true;
                                    this.T2 = true;
                                    i8 = w1.y2;
                                    if (i8 != 0) {
                                    }
                                }
                                str16 = str13;
                                str17 = this.O0;
                                if (str17 == null) {
                                }
                                str19 = str27;
                                i7 = i4;
                                charSequence18 = str17;
                                str27 = str15;
                                charSequence17 = charSequence5;
                                str20 = str14;
                                charSequence21 = charSequence6;
                            }
                        }
                    }
                    if (qe2.T(this.k2)) {
                        bxb bxbVar11 = this.k2;
                        if (!bxbVar11.megagroup) {
                            if (!bxbVar11.creator) {
                                TLRPC.TL_chatAdminRights tL_chatAdminRights = bxbVar11.admin_rights;
                                if (tL_chatAdminRights != null) {
                                }
                                this.p2 = null;
                                this.o2 = false;
                                str2 = "d ";
                                if (!X()) {
                                }
                                if (!this.A0) {
                                    this.B0 = true;
                                    SpannableStringBuilder spannableStringBuilder112 = new SpannableStringBuilder(charSequence6);
                                    spannableStringBuilder112.insert(0, (CharSequence) str2);
                                    to2 to2Var32 = new to2(getContext().getDrawable(R.drawable.mini_gift).mutate());
                                    to2Var32.L = 1.25f;
                                    to2Var32.M = 1.25f;
                                    to2Var32.K = 0.9f;
                                    to2Var32.x = 0.9f;
                                    spannableStringBuilder112.setSpan(to2Var32, 0, 1, 0);
                                    tL_textWithEntities = ((ugc) this.i1.k.action).message;
                                    if (tL_textWithEntities != null) {
                                        this.d0 = yle.C0[this.H0 ? 1 : 0];
                                    }
                                    charSequence6 = spannableStringBuilder112;
                                }
                                if (TextUtils.isEmpty(this.L0)) {
                                }
                                str13 = "";
                                dc7Var4 = this.i1;
                                if (dc7Var4 != null) {
                                }
                                this.U2 = false;
                                this.V2 = false;
                                this.W2 = dc7Var4 == null && dc7Var4.B4() && this.K0 == t9f.h(this.I0).e();
                                z7 = false;
                                this.K3 = false;
                                this.f4 = false;
                                this.g4 = false;
                                this.h4 = false;
                                this.x3 = false;
                                str14 = str3;
                                str15 = str14;
                                this.T2 = z7;
                                w1 = mk7.w1(this.I0);
                                if (this.m1 == 0) {
                                }
                                str16 = str13;
                                str17 = this.O0;
                                if (str17 == null) {
                                }
                                str19 = str27;
                                i7 = i4;
                                charSequence18 = str17;
                                str27 = str15;
                                charSequence17 = charSequence5;
                                str20 = str14;
                                charSequence21 = charSequence6;
                            }
                        }
                    }
                    bxbVar = this.k2;
                    if (bxbVar != null) {
                        if (bxbVar.left) {
                        }
                        this.p2 = null;
                        this.o2 = false;
                        str2 = "d ";
                        if (!X()) {
                        }
                        if (!this.A0) {
                        }
                        if (TextUtils.isEmpty(this.L0)) {
                        }
                        str13 = "";
                        dc7Var4 = this.i1;
                        if (dc7Var4 != null) {
                        }
                        this.U2 = false;
                        this.V2 = false;
                        this.W2 = dc7Var4 == null && dc7Var4.B4() && this.K0 == t9f.h(this.I0).e();
                        z7 = false;
                        this.K3 = false;
                        this.f4 = false;
                        this.g4 = false;
                        this.h4 = false;
                        this.x3 = false;
                        str14 = str3;
                        str15 = str14;
                        this.T2 = z7;
                        w1 = mk7.w1(this.I0);
                        if (this.m1 == 0) {
                        }
                        str16 = str13;
                        str17 = this.O0;
                        if (str17 == null) {
                        }
                        str19 = str27;
                        i7 = i4;
                        charSequence18 = str17;
                        str27 = str15;
                        charSequence17 = charSequence5;
                        str20 = str14;
                        charSequence21 = charSequence6;
                    }
                    if (qe2.c0(bxbVar)) {
                    }
                    str2 = "d ";
                    if (!X()) {
                    }
                    if (!this.A0) {
                    }
                    if (TextUtils.isEmpty(this.L0)) {
                    }
                    str13 = "";
                    dc7Var4 = this.i1;
                    if (dc7Var4 != null) {
                    }
                    this.U2 = false;
                    this.V2 = false;
                    this.W2 = dc7Var4 == null && dc7Var4.B4() && this.K0 == t9f.h(this.I0).e();
                    z7 = false;
                    this.K3 = false;
                    this.f4 = false;
                    this.g4 = false;
                    this.h4 = false;
                    this.x3 = false;
                    str14 = str3;
                    str15 = str14;
                    this.T2 = z7;
                    w1 = mk7.w1(this.I0);
                    if (this.m1 == 0) {
                    }
                    str16 = str13;
                    str17 = this.O0;
                    if (str17 == null) {
                    }
                    str19 = str27;
                    i7 = i4;
                    charSequence18 = str17;
                    str27 = str15;
                    charSequence17 = charSequence5;
                    str20 = str14;
                    charSequence21 = charSequence6;
                }
                d1cVar = this.p2;
                if (d1cVar != null) {
                    if (i2 > d1cVar.date) {
                    }
                }
                if (qe2.T(this.k2)) {
                }
                bxbVar = this.k2;
                if (bxbVar != null) {
                }
                if (qe2.c0(bxbVar)) {
                }
                str2 = "d ";
                if (!X()) {
                }
                if (!this.A0) {
                }
                if (TextUtils.isEmpty(this.L0)) {
                }
                str13 = "";
                dc7Var4 = this.i1;
                if (dc7Var4 != null) {
                }
                this.U2 = false;
                this.V2 = false;
                this.W2 = dc7Var4 == null && dc7Var4.B4() && this.K0 == t9f.h(this.I0).e();
                z7 = false;
                this.K3 = false;
                this.f4 = false;
                this.g4 = false;
                this.h4 = false;
                this.x3 = false;
                str14 = str3;
                str15 = str14;
                this.T2 = z7;
                w1 = mk7.w1(this.I0);
                if (this.m1 == 0) {
                }
                str16 = str13;
                str17 = this.O0;
                if (str17 == null) {
                }
                str19 = str27;
                i7 = i4;
                charSequence18 = str17;
                str27 = str15;
                charSequence17 = charSequence5;
                str20 = str14;
                charSequence21 = charSequence6;
            }
            str = "%d";
            charSequence = charSequence27;
            i2 = this.U0;
            if (i2 == 0) {
                i2 = dc7Var6.k.date;
            }
            if (!this.S) {
            }
            if (!this.o2) {
            }
            d1cVar = this.p2;
            if (d1cVar != null) {
            }
            if (qe2.T(this.k2)) {
            }
            bxbVar = this.k2;
            if (bxbVar != null) {
            }
            if (qe2.c0(bxbVar)) {
            }
            str2 = "d ";
            if (!X()) {
            }
            if (!this.A0) {
            }
            if (TextUtils.isEmpty(this.L0)) {
            }
            str13 = "";
            dc7Var4 = this.i1;
            if (dc7Var4 != null) {
            }
            this.U2 = false;
            this.V2 = false;
            this.W2 = dc7Var4 == null && dc7Var4.B4() && this.K0 == t9f.h(this.I0).e();
            z7 = false;
            this.K3 = false;
            this.f4 = false;
            this.g4 = false;
            this.h4 = false;
            this.x3 = false;
            str14 = str3;
            str15 = str14;
            this.T2 = z7;
            w1 = mk7.w1(this.I0);
            if (this.m1 == 0) {
            }
            str16 = str13;
            str17 = this.O0;
            if (str17 == null) {
            }
            str19 = str27;
            i7 = i4;
            charSequence18 = str17;
            str27 = str15;
            charSequence17 = charSequence5;
            str20 = str14;
            charSequence21 = charSequence6;
        }
        charSequence20 = L0;
        charSequence19 = charSequence21;
        if (z5) {
        }
        if (K()) {
        }
        if (fj6.a0) {
        }
        if (this.K2) {
        }
        if (this.W2) {
        }
        if (this.c1) {
        }
        if (!this.p4) {
        }
        if (z11) {
        }
        if (this.o4) {
        }
        M7 = this.C2 - nm.M(12.0f);
        if (M7 < 0) {
        }
        if (charSequence18 instanceof String) {
        }
        if (this.H2) {
        }
        float f922 = M7;
        this.U = yle.y0[this.H0 ? 1 : 0].measureText(charSequence18.toString()) > f922;
        if (!this.T) {
        }
        CharSequence l322 = oz3.l(charSequence18, yle.y0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
        dc7 dc7Var2222 = this.i1;
        if (dc7Var2222 == null) {
        }
        if (this.T) {
        }
        this.F2 = (this.H2 || !staticLayout3.isRtlCharAt(0)) ? 0.0f : -nm.M(f3);
        this.G2 = this.D2.isRtlCharAt(0);
        this.t3 = nn.update(0, (View) this, this.t3, this.D2);
        if (this.v2) {
        }
        f4 = 39.0f;
        f5 = 8.0f;
        f6 = 13.0f;
        M = nm.M(11.0f);
        this.u3 = nm.M(32.0f);
        this.Q2 = nm.M(13.0f);
        this.y3 = nm.M(42.33f);
        this.G3 = nm.M(43.0f);
        this.Q3 = nm.M(42.33f);
        this.a3 = nm.M(13.0f);
        int measuredWidth4222 = getMeasuredWidth() - nm.M(this.L + 21);
        if (fj6.a0) {
        }
        this.x0.F.set(M2, M, nm.M(56.0f) + M2, nm.M(56.0f) + M);
        i11 = 0;
        while (true) {
            imageReceiverArr = this.Y1;
            if (i11 < imageReceiverArr.length) {
            }
            imageReceiverArr[i11].g0(((this.P4 + 2) * i11) + M3, ((nm.M(31.0f) + M) + (this.T ? nm.M(20.0f) : 0)) - ((this.v2 || apa.l1 || (ziaVar = this.w0) == null || ziaVar.C()) ? 0 : nm.M(9.0f)), nm.M(18.0f), nm.M(18.0f));
            i11++;
        }
        i12 = measuredWidth4222;
        i13 = M;
        if (fj6.a0) {
        }
        if (this.T) {
        }
        if (!this.v2) {
            this.Q2 -= nm.M(6.0f);
            this.a3 -= nm.M(6.0f);
            if (getIsPinned()) {
            }
            if (this.x3) {
            }
            if (this.x3) {
            }
            this.L3 = z12;
            if (z12) {
            }
            if (z18) {
            }
            max = Math.max(nm.M(12.0f), i12);
            this.k3 = nm.M((!this.v2 || apa.l1) ? 58.0f : 62.0f);
            if (!this.v2) {
                this.k3 -= nm.M(!X() ? 10.0f : 12.0f);
                X = X();
                boolean z27222 = this.v2;
                if (!X) {
                }
                if (this.T) {
                }
                this.r3 = nn.update(0, (View) this, this.r3, this.w3);
                if (TextUtils.isEmpty(str19)) {
                }
                this.s3 = nn.update(0, (View) this, this.s3, this.l3);
                if (!TextUtils.isEmpty(charSequence17)) {
                }
                if (charSequence19 instanceof Spannable) {
                }
                if (this.v2) {
                }
                this.d0 = yle.C0[this.H0 ? 1 : 0];
                charSequence23 = charSequence20;
                charSequence24 = null;
                Layout.Alignment alignment2222 = Layout.Alignment.ALIGN_NORMAL;
                if (this.v2) {
                }
                if (this.U1 > 0) {
                    max += nm.M(5.0f);
                }
                int i222222 = max;
                TextPaint textPaint62222 = this.d0;
                float M92222 = nm.M(1.0f);
                TextUtils.TruncateAt truncateAt2222 = TextUtils.TruncateAt.END;
                this.i3 = mab.b(charSequence23, textPaint62222, i222222, M92222, i222222, charSequence24 == null ? 1 : 2);
                max = i222222;
                this.m3.addAll(this.n3);
                this.n3.clear();
                b2 = 3;
                kza.b(this, this.i3, -2, -2, this.m3, this.n3);
                this.q3 = nn.update(0, (View) this, this.q3, this.i3);
                z13 = fj6.a0;
                StaticLayout staticLayout4222222 = this.D2;
                if (z13) {
                }
                staticLayout2 = this.j3;
                if (staticLayout2 != null) {
                    if (i7 >= 0) {
                    }
                    primaryHorizontal = this.j3.getPrimaryHorizontal(0);
                    primaryHorizontal2 = this.j3.getPrimaryHorizontal(1);
                    int i642 = this.h3;
                    if (primaryHorizontal >= primaryHorizontal2) {
                    }
                }
                m0();
            }
            this.k3 -= nm.M(!X() ? 10.0f : 12.0f);
            X = X();
            boolean z272222 = this.v2;
            if (!X) {
            }
            if (this.T) {
            }
            this.r3 = nn.update(0, (View) this, this.r3, this.w3);
            if (TextUtils.isEmpty(str19)) {
            }
            this.s3 = nn.update(0, (View) this, this.s3, this.l3);
            if (!TextUtils.isEmpty(charSequence17)) {
            }
            if (charSequence19 instanceof Spannable) {
            }
            if (this.v2) {
            }
            this.d0 = yle.C0[this.H0 ? 1 : 0];
            charSequence23 = charSequence20;
            charSequence24 = null;
            Layout.Alignment alignment22222 = Layout.Alignment.ALIGN_NORMAL;
            if (this.v2) {
            }
            if (this.U1 > 0) {
            }
            int i2222222 = max;
            TextPaint textPaint622222 = this.d0;
            float M922222 = nm.M(1.0f);
            TextUtils.TruncateAt truncateAt22222 = TextUtils.TruncateAt.END;
            this.i3 = mab.b(charSequence23, textPaint622222, i2222222, M922222, i2222222, charSequence24 == null ? 1 : 2);
            max = i2222222;
            this.m3.addAll(this.n3);
            this.n3.clear();
            b2 = 3;
            kza.b(this, this.i3, -2, -2, this.m3, this.n3);
            this.q3 = nn.update(0, (View) this, this.q3, this.i3);
            z13 = fj6.a0;
            StaticLayout staticLayout42222222 = this.D2;
            if (z13) {
            }
            staticLayout2 = this.j3;
            if (staticLayout2 != null) {
            }
            m0();
        }
        this.Q2 -= nm.M(6.0f);
        this.a3 -= nm.M(6.0f);
        if (getIsPinned()) {
        }
        if (this.x3) {
        }
        if (this.x3) {
        }
        this.L3 = z12;
        if (z12) {
        }
        if (z18) {
        }
        max = Math.max(nm.M(12.0f), i12);
        this.k3 = nm.M((!this.v2 || apa.l1) ? 58.0f : 62.0f);
        if (!this.v2) {
        }
        this.k3 -= nm.M(!X() ? 10.0f : 12.0f);
        X = X();
        boolean z2722222 = this.v2;
        if (!X) {
        }
        if (this.T) {
        }
        this.r3 = nn.update(0, (View) this, this.r3, this.w3);
        if (TextUtils.isEmpty(str19)) {
        }
        this.s3 = nn.update(0, (View) this, this.s3, this.l3);
        if (!TextUtils.isEmpty(charSequence17)) {
        }
        if (charSequence19 instanceof Spannable) {
        }
        if (this.v2) {
        }
        this.d0 = yle.C0[this.H0 ? 1 : 0];
        charSequence23 = charSequence20;
        charSequence24 = null;
        Layout.Alignment alignment222222 = Layout.Alignment.ALIGN_NORMAL;
        if (this.v2) {
        }
        if (this.U1 > 0) {
        }
        int i22222222 = max;
        TextPaint textPaint6222222 = this.d0;
        float M9222222 = nm.M(1.0f);
        TextUtils.TruncateAt truncateAt222222 = TextUtils.TruncateAt.END;
        this.i3 = mab.b(charSequence23, textPaint6222222, i22222222, M9222222, i22222222, charSequence24 == null ? 1 : 2);
        max = i22222222;
        this.m3.addAll(this.n3);
        this.n3.clear();
        b2 = 3;
        kza.b(this, this.i3, -2, -2, this.m3, this.n3);
        this.q3 = nn.update(0, (View) this, this.q3, this.i3);
        z13 = fj6.a0;
        StaticLayout staticLayout422222222 = this.D2;
        if (z13) {
        }
        staticLayout2 = this.j3;
        if (staticLayout2 != null) {
        }
        m0();
    }

    public final void x() {
        TLRPC.Message message;
        dc7 dc7Var = this.i1;
        if (dc7Var == null || (message = dc7Var.k) == null) {
            return;
        }
        aec aecVar = message.action;
        if ((aecVar instanceof ogc) && this.a1) {
            tg2 e = tg2.e(this.I0);
            long j = this.K0;
            czb czbVar = ((ogc) aecVar).theme;
            e.q(j, fne.c(czbVar), czbVar, false);
        }
    }

    public final void y() {
        bxb bxbVar = this.k2;
        boolean z = bxbVar != null && bxbVar.call_active && bxbVar.call_not_empty;
        this.z2 = z;
        this.t1 = z ? 1.0f : 0.0f;
    }

    public final void z() {
        k2d b2;
        if (this.j2 != null && (b2 = mk7.w1(this.I0).b2(Long.valueOf(this.j2.id))) != null) {
            this.j2 = b2;
        }
        this.s1 = Y() ? 1.0f : 0.0f;
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (lmb.A1) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    public yi3(Context context, boolean z) {
        this(null, context, z, t9f.w0, null);
    }
}
