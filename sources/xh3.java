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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class xh3 extends rg0 implements reb, bwb {
    public boolean A0;
    public boolean A1;
    public boolean A2;
    public boolean A3;
    public ValueAnimator A4;
    public boolean B0;
    public float B1;
    public float B2;
    public boolean B3;
    public long B4;
    public float C0;
    public float C1;
    public boolean C2;
    public int C3;
    public int C4;
    public dm0 D0;
    public float D1;
    public boolean D2;
    public int D3;
    public final am3 D4;
    public boolean E;
    public boolean E0;
    public boolean E1;
    public Paint E2;
    public int E3;
    public StaticLayout E4;
    public boolean F;
    public final int F0;
    public final e61 F1;
    public Paint F2;
    public float F3;
    public int F4;
    public ima G;
    public sh3 G0;
    public final Paint G1;
    public boolean G2;
    public boolean G3;
    public int G4;
    public byte H;
    public long H0;
    public final RectF H1;
    public int H2;
    public boolean H3;
    public int H4;
    public byte I;
    public String I0;
    public ysb I1;
    public int I2;
    public int I3;
    public final uh3 I4;
    public byte J;
    public int J0;
    public boolean J1;
    public int J2;
    public LayerDrawable J3;
    public final ewb J4;
    public byte K;
    public long K0;
    public fm3 K1;
    public int K2;
    public int K3;
    public int K4;
    public final byte L;
    public String L0;
    public boolean L1;
    public int L2;
    public boolean L3;
    public byte L4;
    public final byte M;
    public int M0;
    public int M1;
    public int M2;
    public int M3;
    public int M4;
    public TLRPC.TL_forumTopic N;
    public boolean N0;
    public int N1;
    public StaticLayout N2;
    public int N3;
    public wh3 N4;
    public boolean O;
    public boolean O0;
    public String O1;
    public int O2;
    public int O3;
    public GradientDrawable O4;
    public boolean P;
    public boolean P0;
    public int P1;
    public boolean P2;
    public int P3;
    public int P4;
    public boolean Q;
    public boolean Q0;
    public z99 Q1;
    public boolean Q2;
    public int Q3;
    public int Q4;
    public boolean R;
    public int R0;
    public int R1;
    public boolean R2;
    public boolean R3;
    public Paint R4;
    public Paint S;
    public int S0;
    public boolean S1;
    public boolean S2;
    public final on0 S3;
    public rs8 S4;
    public Paint T;
    public boolean T0;
    public Paint T1;
    public int T2;
    public ValueAnimator T3;
    public Drawable T4;
    public float U;
    public int U0;
    public final boolean[] U1;
    public int U2;
    public ValueAnimator U3;
    public int U4;
    public boolean V;
    public int V0;
    public final ImageReceiver[] V1;
    public int V2;
    public float V3;
    public Drawable V4;
    public boolean W;
    public int W0;
    public final boolean[] W1;
    public int W2;
    public float W3;
    public Drawable W4;
    public boolean X0;
    public final boolean[] X1;
    public int X2;
    public StaticLayout X3;
    public ColorFilter[] X4;
    public int Y0;
    public final ImageReceiver Y1;
    public int Y2;
    public StaticLayout Y3;
    public int[] Y4;
    public boolean Z0;
    public pf8 Z1;
    public int Z2;
    public StaticLayout Z3;
    public Runnable Z4;
    public TextPaint a0;
    public boolean a1;
    public final zc0 a2;
    public int a3;
    public StaticLayout a4;
    public Paint b0;
    public boolean b1;
    public boolean b2;
    public int b3;
    public boolean b4;
    public kc1 c0;
    public float c1;
    public float c2;
    public int c3;
    public boolean c4;
    public th3 d0;
    public boolean d1;
    public final rh3 d2;
    public int d3;
    public boolean d4;
    public boolean e;
    public boolean e0;
    public boolean e1;
    public g69 e2;
    public StaticLayout e3;
    public int e4;
    public final boolean f;
    public boolean f0;
    public ca7 f1;
    public TLRPC.User f2;
    public StaticLayout f3;
    public int f4;
    public boolean g0;
    public ArrayList g1;
    public TLRPC.Chat g2;
    public int g3;
    public int g4;
    public float h;
    public Drawable[] h0;
    public boolean h1;
    public TLRPC.EncryptedChat h2;
    public StaticLayout h3;
    public int h4;
    public float i0;
    public CharSequence i1;
    public CharSequence i2;
    public final Stack i3;
    public StaticLayout i4;
    public boolean j0;
    public int j1;
    public int j2;
    public final ArrayList j3;
    public boolean j4;
    public boolean k0;
    public int k1;
    public boolean k2;
    public final Stack k3;
    public boolean k4;
    public int l0;
    public int l1;
    public TLRPC.DraftMessage l2;
    public final ArrayList l3;
    public boolean l4;
    public float m0;
    public boolean m1;
    public final fn m2;
    public wm m3;
    public final vb m4;
    public boolean n;
    public a1c n0;
    public boolean n1;
    public boolean n2;
    public wm n3;
    public final nm n4;
    public Paint o0;
    public float o1;
    public final fn o2;
    public wm o3;
    public final nm o4;
    public Paint p0;
    public float p1;
    public long p2;
    public wm p3;
    public byte p4;
    public boolean q0;
    public float q1;
    public bb q2;
    public int q3;
    public boolean q4;
    public z99 r;
    public boolean r0;
    public float r1;
    public final boolean r2;
    public int r3;
    public final RectF r4;
    public int s;
    public boolean s0;
    public int s1;
    public boolean s2;
    public StaticLayout s3;
    public im3 s4;
    public k7d t0;
    public float t1;
    public boolean t2;
    public boolean t3;
    private Path t4;
    public final ph3 u0;
    public int u1;
    public boolean u2;
    public int u3;
    public RectF u4;
    private Path v0;
    public int v1;
    public boolean v2;
    public int v3;
    public int v4;
    public boolean w;
    public qxa w0;
    public float w1;
    public boolean w2;
    public boolean w3;
    public int w4;
    public boolean x;
    public boolean x0;
    public boolean x1;
    public int x2;
    public float x3;
    public int x4;
    public boolean y;
    public boolean y0;
    public z99 y1;
    public int y2;
    public boolean y3;
    public float y4;
    public boolean z0;
    public boolean z1;
    public StaticLayout z2;
    public boolean z3;
    public boolean z4;

    /* JADX WARN: Multi-variable type inference failed */
    public xh3(am3 am3Var, Context context, boolean z, int i, ewb ewbVar) {
        super(context);
        this.f = true;
        this.x = true;
        int i2 = 0;
        this.y = false;
        byte b = 11;
        this.H = (byte) 11;
        this.I = (byte) 72;
        this.J = (byte) 70;
        this.K = (byte) 76;
        this.L = (byte) 3;
        this.M = (byte) 11;
        this.U = 42.0f;
        ph3 ph3Var = new ph3(this);
        this.u0 = ph3Var;
        this.z0 = true;
        this.C0 = 0.0f;
        this.d1 = false;
        this.e1 = false;
        this.F1 = new e61(this);
        this.G1 = new Paint(1);
        this.H1 = new RectF();
        this.L1 = false;
        this.U1 = new boolean[3];
        this.V1 = new ImageReceiver[3];
        this.W1 = new boolean[3];
        this.X1 = new boolean[3];
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.Y1 = imageReceiver;
        this.a2 = new zc0((ewb) null);
        this.d2 = new rh3(0 == true ? 1 : 0);
        r63 r63Var = r63.h;
        this.m2 = new fn(this, 0L, 350L, r63Var);
        this.o2 = new fn(this, 0L, 350L, r63Var);
        this.i3 = new Stack();
        this.j3 = new ArrayList();
        this.k3 = new Stack();
        this.l3 = new ArrayList();
        this.L3 = true;
        this.S3 = new on0(320L, this, r63Var);
        this.V3 = 1.0f;
        this.W3 = 1.0f;
        this.r4 = new RectF();
        this.x4 = -1;
        this.H4 = -1;
        this.I4 = new uh3(this);
        ph3Var.I = true;
        this.J4 = ewbVar;
        this.D4 = am3Var;
        jwb.S(context);
        this.y = false;
        this.E = false;
        imageReceiver.q0(am.M(26.0f));
        while (true) {
            ImageReceiver[] imageReceiverArr = this.V1;
            if (i2 >= imageReceiverArr.length) {
                this.r2 = z;
                this.F0 = i;
                vb vbVar = new vb(b, context, this);
                this.m4 = vbVar;
                addView(vbVar);
                this.n4 = new nm(am.M(22.0f), vbVar);
                this.o4 = new nm(am.M(17.0f), this);
                this.Y1.A1 = true;
                return;
            }
            imageReceiverArr[i2] = new ImageReceiver(this);
            ImageReceiver imageReceiver2 = this.V1[i2];
            imageReceiver2.y = true;
            imageReceiver2.q0(am.M(2.0f));
            this.V1[i2].A1 = true;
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

    private ca7 getCaptionMessage() {
        CharSequence charSequence;
        if (this.g1 == null) {
            ca7 ca7Var = this.f1;
            if (ca7Var == null || ca7Var.z == null) {
                return null;
            }
            return ca7Var;
        }
        int i = 0;
        ca7 ca7Var2 = null;
        for (int i2 = 0; i2 < this.g1.size(); i2++) {
            ca7 ca7Var3 = (ca7) this.g1.get(i2);
            if (ca7Var3 != null && (charSequence = ca7Var3.z) != null) {
                if (!TextUtils.isEmpty(charSequence)) {
                    i++;
                }
                ca7Var2 = ca7Var3;
            }
        }
        if (i > 1) {
            return null;
        }
        return ca7Var2;
    }

    private int getCollapsedHeight() {
        boolean z = this.r2;
        int M = am.M((z || uma.k1) ? this.K : this.J) + 1;
        if (this.Q) {
            M += am.M(20.0f);
        }
        if (!S() || ((z || uma.k1) && !W())) {
            return M;
        }
        return am.M(W() ? this.M : this.L) + M;
    }

    private Paint getPaintReorderGradient() {
        int w0 = jwb.w0(jwb.d6, this.J4);
        if (this.Q4 != w0 || this.R4 == null) {
            this.Q4 = w0;
            if (this.R4 == null) {
                this.R4 = new Paint(1);
            }
            this.R4.setShader(new LinearGradient(0.0f, 0.0f, am.M(24.0f), 0.0f, new int[]{0, w0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        }
        return this.R4;
    }

    private TextPaint getTimeTextPaint() {
        return this.G3 ? T() ? jwb.I0 : jwb.J0 : jwb.H0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTopicId() {
        TLRPC.TL_forumTopic tL_forumTopic = this.N;
        if (tL_forumTopic == null) {
            return 0;
        }
        return tL_forumTopic.id;
    }

    public final void A() {
        TLRPC.User X1;
        if (this.f2 != null && (X1 = li7.s1(this.F0).X1(Long.valueOf(this.f2.id))) != null) {
            this.f2 = X1;
        }
        this.p1 = X() ? 1.0f : 0.0f;
    }

    public final void B() {
        bb bbVar;
        boolean z = this.l0 > 0 && !this.v2 && !X() && ((bbVar = this.q2) == null || !bbVar.a.q) && !this.u0.w;
        this.w2 = z;
        this.m0 = z ? 1.0f : 0.0f;
    }

    public final int D() {
        if (!W() || this.j0 || this.e) {
            return getCollapsedHeight();
        }
        int M = am.M((this.r2 || uma.k1) ? 86.0f : 91.0f);
        if (this.s2) {
            M++;
        }
        return S() ? am.M(this.M) + M : M;
    }

    public final void E(int i, int i2) {
        this.y4 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.A4 = ofFloat;
        ofFloat.setDuration(220L);
        this.A4.setInterpolator(r63.f);
        this.w4 = i;
        this.v4 = i2;
        this.A4.addUpdateListener(new nh3(this, (byte) 2));
        this.A4.addListener(new qh3(this, (byte) 2));
        this.z4 = true;
        this.A4.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0225, code lost:
    
        if (r3 > 0) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0725  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0730  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0640  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x06c5  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x06d2  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x06f4  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0717  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0703  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0325  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean F(Canvas canvas) {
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
        bb bbVar;
        BitmapShader bitmapShader2;
        rs8 rs8Var;
        TLRPC.Chat chat = this.g2;
        boolean z6 = false;
        if (chat == null || (chat.flags2 & 2048) == 0) {
            z = false;
        } else {
            float x = this.Y1.x();
            float w = this.Y1.w();
            bb bbVar2 = this.q2;
            float progress = (bbVar2 == null || !bbVar2.a.q) ? 1.0f : 1.0f - bbVar2.getProgress();
            if (this.W4 == null) {
                this.W4 = getContext().getResources().getDrawable(R.drawable.star_small_outline).mutate();
            }
            int x0 = jwb.x0(null, jwb.d6, false);
            if (this.U4 != x0) {
                Drawable drawable3 = this.W4;
                this.U4 = x0;
                drawable3.setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.SRC_IN));
            }
            if (this.V4 == null) {
                this.V4 = getContext().getResources().getDrawable(R.drawable.star_small_inner).mutate();
            }
            int M13 = am.M(19.33f);
            Rect rect = am.Q;
            int i2 = (int) w;
            int i3 = (int) x;
            int i4 = i3 - M13;
            rect.set((am.M(1.66f) + i2) - M13, i4, am.M(1.66f) + i2, i3);
            rect.inset(-am.M(1.0f), -am.M(1.0f));
            this.W4.setBounds(rect);
            int i5 = (int) (progress * 255.0f);
            this.W4.setAlpha(i5);
            this.W4.draw(canvas);
            rect.set((am.M(1.66f) + i2) - M13, i4, am.M(1.66f) + i2, i3);
            this.V4.setBounds(rect);
            this.V4.setAlpha(i5);
            this.V4.draw(canvas);
            z = true;
        }
        float d = this.m2.d(this.n2 && !z);
        float f8 = 10.0f;
        if (d > 0.0f) {
            float s = this.Y1.s() + am.M(18.0f);
            float r = this.Y1.r() + am.M(18.0f);
            canvas.save();
            jwb.s0.setColor(jwb.w0(jwb.d6, this.J4));
            canvas.drawCircle(r, s, am.M(11.33f) * d, jwb.s0);
            rs8 rs8Var2 = this.S4;
            if (rs8Var2 == null) {
                rs8 rs8Var3 = new rs8(jwb.Ak, jwb.Bk, -1, -1, this.J4);
                this.S4 = rs8Var3;
                rs8Var = rs8Var3;
            } else {
                rs8Var = rs8Var2;
            }
            rs8Var.d((int) (r - am.M(10.0f)), 0.0f, (int) (s - am.M(10.0f)), (int) (am.M(10.0f) + r), 0.0f, (int) (am.M(10.0f) + s));
            canvas.drawCircle(r, s, am.M(10.0f) * d, this.S4.f);
            if (this.T4 == null) {
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock2).mutate();
                this.T4 = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            this.T4.setBounds((int) (r - (((r4.getIntrinsicWidth() / 2.0f) * 0.875f) * d)), (int) (s - (((this.T4.getIntrinsicHeight() / 2.0f) * 0.875f) * d)), (int) (((this.T4.getIntrinsicWidth() / 2.0f) * 0.875f * d) + r), (int) (((this.T4.getIntrinsicHeight() / 2.0f) * 0.875f * d) + s));
            this.T4.setAlpha((int) (d * 255.0f));
            this.T4.draw(canvas);
            canvas.restore();
            return false;
        }
        if (!this.N0 || this.J0 != 0 || z) {
            return false;
        }
        boolean z7 = (this.l0 <= 0 || X() || this.v2 || this.u0.w) ? false : true;
        this.w2 = z7;
        if (this.i0 != 1.0f && (z7 || this.m0 > 0.0f)) {
            a1c a1cVar = this.n0;
            if (a1cVar != null) {
                int i6 = a1cVar.f;
                int i7 = this.l0;
                if (i6 != i7) {
                }
                if (this.o0 == null) {
                    this.o0 = new Paint(1);
                    Paint paint = new Paint(1);
                    this.p0 = paint;
                    paint.setColor(838860800);
                }
                int x2 = (int) (this.Y1.x() - am.M(9.0f));
                boolean z8 = jh6.a0;
                ph3 ph3Var = this.u0;
                int M14 = (int) (!z8 ? ph3Var.F.left + am.M(9.0f) : ph3Var.F.right - am.M(9.0f));
                this.n0.setBounds(0, 0, am.M(22.0f), am.M(22.0f));
                this.n0.b(this.l0);
                imageReceiver = this.Y1;
                drawable = imageReceiver.b0;
                if (drawable != null || (bitmapShader2 = imageReceiver.c0) == null) {
                    drawable2 = imageReceiver.n0;
                    if (drawable2 != null || (bitmapShader = imageReceiver.d0) == null) {
                        this.o0.setShader(null);
                        if (this.Y1.n() == null && !this.Y1.n().isRecycled()) {
                            this.o0.setColor(am.J0(this.Y1.n()));
                        } else if (this.Y1.t() instanceof qlc) {
                            Paint paint2 = this.o0;
                            zc0 zc0Var = this.a2;
                            boolean z9 = zc0Var.g;
                            int i8 = zc0Var.e;
                            if (z9) {
                                hwb i9 = jwb.I.i(false);
                                i8 = jwb.B(jwb.I, i9 != null ? i9.c : 0, i8);
                            }
                            paint2.setColor(i8);
                        } else {
                            this.o0.setColor(((qlc) this.Y1.t()).a.a());
                        }
                        canvas.save();
                        float f9 = (1.0f - this.i0) * this.m0;
                        bbVar = this.q2;
                        if (bbVar != null) {
                            f9 *= 1.0f - bbVar.getProgress();
                        }
                        float f10 = M14;
                        float f11 = x2;
                        canvas.scale(f9, f9, f10, f11);
                        canvas.drawCircle(f10, f11, am.O(11.0f), this.o0);
                        canvas.drawCircle(f10, f11, am.O(11.0f), this.p0);
                        canvas.save();
                        canvas.translate(f10 - am.O(11.0f), f11 - am.O(11.0f));
                        this.n0.draw(canvas);
                        canvas.restore();
                        canvas.restore();
                    } else {
                        imageReceiver.j(null, drawable2, ru7.d4, bitmapShader, 0, 0, 0, null);
                    }
                } else {
                    imageReceiver.j(null, drawable, ru7.d4, bitmapShader2, 0, 0, 0, null);
                }
                ImageReceiver imageReceiver2 = this.Y1;
                BitmapShader bitmapShader3 = imageReceiver2.c0;
                if (bitmapShader3 != null) {
                    this.o0.setShader(bitmapShader3);
                } else {
                    BitmapShader bitmapShader4 = imageReceiver2.d0;
                    if (bitmapShader4 != null) {
                        this.o0.setShader(bitmapShader4);
                    }
                }
                canvas.save();
                float f92 = (1.0f - this.i0) * this.m0;
                bbVar = this.q2;
                if (bbVar != null) {
                }
                float f102 = M14;
                float f112 = x2;
                canvas.scale(f92, f92, f102, f112);
                canvas.drawCircle(f102, f112, am.O(11.0f), this.o0);
                canvas.drawCircle(f102, f112, am.O(11.0f), this.p0);
                canvas.save();
                canvas.translate(f102 - am.O(11.0f), f112 - am.O(11.0f));
                this.n0.draw(canvas);
                canvas.restore();
                canvas.restore();
            }
            int i10 = this.l0;
            a1c a1cVar2 = new a1c(a.b, null);
            a1cVar2.m = true;
            a1cVar2.b(i10);
            this.n0 = a1cVar2;
            if (this.o0 == null) {
            }
            int x22 = (int) (this.Y1.x() - am.M(9.0f));
            boolean z82 = jh6.a0;
            ph3 ph3Var2 = this.u0;
            int M142 = (int) (!z82 ? ph3Var2.F.left + am.M(9.0f) : ph3Var2.F.right - am.M(9.0f));
            this.n0.setBounds(0, 0, am.M(22.0f), am.M(22.0f));
            this.n0.b(this.l0);
            imageReceiver = this.Y1;
            drawable = imageReceiver.b0;
            if (drawable != null) {
            }
            drawable2 = imageReceiver.n0;
            if (drawable2 != null) {
            }
            this.o0.setShader(null);
            if (this.Y1.n() == null) {
            }
            if (this.Y1.t() instanceof qlc) {
            }
            canvas.save();
            float f922 = (1.0f - this.i0) * this.m0;
            bbVar = this.q2;
            if (bbVar != null) {
            }
            float f1022 = M142;
            float f1122 = x22;
            canvas.scale(f922, f922, f1022, f1122);
            canvas.drawCircle(f1022, f1122, am.O(11.0f), this.o0);
            canvas.drawCircle(f1022, f1122, am.O(11.0f), this.p0);
            canvas.save();
            canvas.translate(f1022 - am.O(11.0f), f1122 - am.O(11.0f));
            this.n0.draw(canvas);
            canvas.restore();
            canvas.restore();
        }
        TLRPC.User user = this.f2;
        if (user == null || li7.K2(user) || this.f2.bot) {
            TLRPC.Chat chat2 = this.g2;
            if (chat2 != null) {
                boolean z10 = chat2.call_active && chat2.call_not_empty;
                this.v2 = z10;
                if ((z10 || this.q1 != 0.0f) && this.i0 < 1.0f) {
                    bb bbVar3 = this.q2;
                    float progress2 = (bbVar3 == null || !bbVar3.a.q) ? 1.0f : 1.0f - bbVar3.getProgress();
                    int M15 = (int) (this.u0.F.bottom - am.M((this.r2 || uma.k1) ? 6.0f : 8.0f));
                    boolean z11 = jh6.a0;
                    f = 0.10666667f;
                    ph3 ph3Var3 = this.u0;
                    if (z11) {
                        float f12 = ph3Var3.F.left;
                        if (!this.r2 && !uma.k1) {
                            f8 = 6.0f;
                        }
                        M = f12 + am.M(f8);
                    } else {
                        float f13 = ph3Var3.F.right;
                        if (!this.r2 && !uma.k1) {
                            f8 = 6.0f;
                        }
                        M = f13 - am.M(f8);
                    }
                    int i11 = (int) M;
                    if (this.i0 != 0.0f) {
                        canvas.save();
                        float f14 = 1.0f - this.i0;
                        canvas.scale(f14, f14, i11, M15);
                    }
                    Paint paint3 = jwb.s0;
                    int i12 = jwb.d6;
                    paint3.setColor(jwb.w0(i12, this.J4));
                    float f15 = i11;
                    float f16 = M15;
                    canvas.drawCircle(f15, f16, am.M(11.0f) * this.q1 * progress2, jwb.s0);
                    jwb.s0.setColor(jwb.w0(jwb.T8, this.J4));
                    canvas.drawCircle(f15, f16, am.M(9.0f) * this.q1 * progress2, jwb.s0);
                    jwb.s0.setColor(jwb.w0(i12, this.J4));
                    if (!ae6.e(360928)) {
                        this.r1 = 0.65f;
                    }
                    int i13 = this.s1;
                    if (i13 != 0) {
                        i = 360928;
                        if (i13 != 1) {
                            if (i13 != 2) {
                                if (i13 == 3) {
                                    M2 = am.M(3.0f) - (am.M(2.0f) * this.r1);
                                    M3 = am.M(1.0f);
                                    M4 = am.M(2.0f);
                                    f2 = this.r1;
                                } else if (i13 == 4) {
                                    M2 = (am.M(4.0f) * this.r1) + am.M(1.0f);
                                    M10 = am.M(3.0f);
                                    M11 = am.M(2.0f);
                                    f5 = this.r1;
                                } else if (i13 == 5) {
                                    M5 = am.M(5.0f) - (am.M(4.0f) * this.r1);
                                    M8 = am.M(1.0f);
                                    M9 = am.M(4.0f);
                                    f4 = this.r1;
                                } else if (i13 == 6) {
                                    M5 = am.M(1.0f) + (am.M(4.0f) * this.r1);
                                    M6 = am.M(5.0f);
                                    M7 = am.M(4.0f);
                                    f3 = this.r1;
                                } else {
                                    M2 = am.M(5.0f) - (am.M(4.0f) * this.r1);
                                    M3 = am.M(1.0f);
                                    M4 = am.M(2.0f);
                                    f2 = this.r1;
                                }
                                f6 = M3 + (M4 * f2);
                                if (this.q1 >= 1.0f || progress2 < 1.0f) {
                                    canvas.save();
                                    float f17 = this.q1 * progress2;
                                    canvas.scale(f17, f17, f15, f16);
                                }
                                z2 = true;
                                this.r4.set(i11 - am.M(1.0f), f16 - M2, am.M(1.0f) + i11, M2 + f16);
                                canvas.drawRoundRect(this.r4, am.M(1.0f), am.M(1.0f), jwb.s0);
                                float f18 = f16 - f6;
                                float f19 = f16 + f6;
                                this.r4.set(i11 - am.M(5.0f), f18, i11 - am.M(3.0f), f19);
                                canvas.drawRoundRect(this.r4, am.M(1.0f), am.M(1.0f), jwb.s0);
                                this.r4.set(am.M(3.0f) + i11, f18, am.M(5.0f) + i11, f19);
                                canvas.drawRoundRect(this.r4, am.M(1.0f), am.M(1.0f), jwb.s0);
                                if (this.q1 >= 1.0f || progress2 < 1.0f) {
                                    canvas.restore();
                                }
                                if (ae6.e(i)) {
                                    float f20 = this.r1 + 0.04f;
                                    this.r1 = f20;
                                    if (f20 >= 1.0f) {
                                        this.r1 = 0.0f;
                                        int i14 = this.s1 + 1;
                                        this.s1 = i14;
                                        if (i14 >= 8) {
                                            this.s1 = 0;
                                        }
                                    }
                                    z6 = true;
                                }
                                z3 = this.v2;
                                float f21 = this.q1;
                                if (z3) {
                                    if (f21 > 0.0f) {
                                        float f22 = f21 - 0.10666667f;
                                        this.q1 = f22;
                                        if (f22 < 0.0f) {
                                            this.q1 = 0.0f;
                                        }
                                    }
                                } else if (f21 < 1.0f) {
                                    float f23 = f21 + 0.10666667f;
                                    this.q1 = f23;
                                    if (f23 > 1.0f) {
                                        this.q1 = 1.0f;
                                    }
                                }
                                if (this.i0 != 0.0f) {
                                    canvas.restore();
                                }
                                z4 = this.w2;
                                float f24 = this.m0;
                                if (z4) {
                                    if (f24 < 1.0f) {
                                        f24 += f;
                                        this.m0 = f24;
                                        z5 = z2;
                                    }
                                    z5 = z6;
                                } else {
                                    if (f24 > 0.0f) {
                                        f24 -= f;
                                        this.m0 = f24;
                                        z5 = z2;
                                    }
                                    z5 = z6;
                                }
                                this.m0 = Utilities.i(f24, 1.0f, 0.0f);
                                return z5;
                            }
                            M5 = am.M(1.0f) + (am.M(2.0f) * this.r1);
                            M6 = am.M(5.0f);
                            M7 = am.M(4.0f);
                            f3 = this.r1;
                            f7 = M6 - (M7 * f3);
                            M2 = M5;
                            f6 = f7;
                            if (this.q1 >= 1.0f) {
                            }
                            canvas.save();
                            float f172 = this.q1 * progress2;
                            canvas.scale(f172, f172, f15, f16);
                            z2 = true;
                            this.r4.set(i11 - am.M(1.0f), f16 - M2, am.M(1.0f) + i11, M2 + f16);
                            canvas.drawRoundRect(this.r4, am.M(1.0f), am.M(1.0f), jwb.s0);
                            float f182 = f16 - f6;
                            float f192 = f16 + f6;
                            this.r4.set(i11 - am.M(5.0f), f182, i11 - am.M(3.0f), f192);
                            canvas.drawRoundRect(this.r4, am.M(1.0f), am.M(1.0f), jwb.s0);
                            this.r4.set(am.M(3.0f) + i11, f182, am.M(5.0f) + i11, f192);
                            canvas.drawRoundRect(this.r4, am.M(1.0f), am.M(1.0f), jwb.s0);
                            if (this.q1 >= 1.0f) {
                            }
                            canvas.restore();
                            if (ae6.e(i)) {
                            }
                            z3 = this.v2;
                            float f212 = this.q1;
                            if (z3) {
                            }
                            if (this.i0 != 0.0f) {
                            }
                            z4 = this.w2;
                            float f242 = this.m0;
                            if (z4) {
                            }
                            this.m0 = Utilities.i(f242, 1.0f, 0.0f);
                            return z5;
                        }
                        M5 = am.M(5.0f) - (am.M(4.0f) * this.r1);
                        M8 = am.M(1.0f);
                        M9 = am.M(4.0f);
                        f4 = this.r1;
                        f7 = M8 + (M9 * f4);
                        M2 = M5;
                        f6 = f7;
                        if (this.q1 >= 1.0f) {
                        }
                        canvas.save();
                        float f1722 = this.q1 * progress2;
                        canvas.scale(f1722, f1722, f15, f16);
                        z2 = true;
                        this.r4.set(i11 - am.M(1.0f), f16 - M2, am.M(1.0f) + i11, M2 + f16);
                        canvas.drawRoundRect(this.r4, am.M(1.0f), am.M(1.0f), jwb.s0);
                        float f1822 = f16 - f6;
                        float f1922 = f16 + f6;
                        this.r4.set(i11 - am.M(5.0f), f1822, i11 - am.M(3.0f), f1922);
                        canvas.drawRoundRect(this.r4, am.M(1.0f), am.M(1.0f), jwb.s0);
                        this.r4.set(am.M(3.0f) + i11, f1822, am.M(5.0f) + i11, f1922);
                        canvas.drawRoundRect(this.r4, am.M(1.0f), am.M(1.0f), jwb.s0);
                        if (this.q1 >= 1.0f) {
                        }
                        canvas.restore();
                        if (ae6.e(i)) {
                        }
                        z3 = this.v2;
                        float f2122 = this.q1;
                        if (z3) {
                        }
                        if (this.i0 != 0.0f) {
                        }
                        z4 = this.w2;
                        float f2422 = this.m0;
                        if (z4) {
                        }
                        this.m0 = Utilities.i(f2422, 1.0f, 0.0f);
                        return z5;
                    }
                    i = 360928;
                    M2 = (am.M(4.0f) * this.r1) + am.M(1.0f);
                    M10 = am.M(3.0f);
                    M11 = am.M(2.0f);
                    f5 = this.r1;
                    f6 = M10 - (M11 * f5);
                    if (this.q1 >= 1.0f) {
                    }
                    canvas.save();
                    float f17222 = this.q1 * progress2;
                    canvas.scale(f17222, f17222, f15, f16);
                    z2 = true;
                    this.r4.set(i11 - am.M(1.0f), f16 - M2, am.M(1.0f) + i11, M2 + f16);
                    canvas.drawRoundRect(this.r4, am.M(1.0f), am.M(1.0f), jwb.s0);
                    float f18222 = f16 - f6;
                    float f19222 = f16 + f6;
                    this.r4.set(i11 - am.M(5.0f), f18222, i11 - am.M(3.0f), f19222);
                    canvas.drawRoundRect(this.r4, am.M(1.0f), am.M(1.0f), jwb.s0);
                    this.r4.set(am.M(3.0f) + i11, f18222, am.M(5.0f) + i11, f19222);
                    canvas.drawRoundRect(this.r4, am.M(1.0f), am.M(1.0f), jwb.s0);
                    if (this.q1 >= 1.0f) {
                    }
                    canvas.restore();
                    if (ae6.e(i)) {
                    }
                    z3 = this.v2;
                    float f21222 = this.q1;
                    if (z3) {
                    }
                    if (this.i0 != 0.0f) {
                    }
                    z4 = this.w2;
                    float f24222 = this.m0;
                    if (z4) {
                    }
                    this.m0 = Utilities.i(f24222, 1.0f, 0.0f);
                    return z5;
                }
            }
        } else {
            boolean X = X();
            this.B0 = X;
            if (X || this.p1 != 0.0f) {
                int M16 = (int) (this.u0.F.bottom - am.M((this.r2 || uma.k1) ? 6.0f : 8.0f));
                boolean z12 = jh6.a0;
                ph3 ph3Var4 = this.u0;
                if (z12) {
                    float f25 = ph3Var4.F.left;
                    if (!this.r2 && !uma.k1) {
                        f8 = 6.0f;
                    }
                    M12 = f25 + am.M(f8);
                } else {
                    float f26 = ph3Var4.F.right;
                    if (!this.r2 && !uma.k1) {
                        f8 = 6.0f;
                    }
                    M12 = f26 - am.M(f8);
                }
                int i15 = (int) M12;
                jwb.s0.setColor(jwb.w0(jwb.d6, this.J4));
                float f27 = i15;
                float f28 = M16;
                canvas.drawCircle(f27, f28, am.M(7.0f) * this.p1, jwb.s0);
                jwb.s0.setColor(jwb.w0(jwb.T8, this.J4));
                canvas.drawCircle(f27, f28, am.M(5.0f) * this.p1, jwb.s0);
                float f29 = this.p1;
                if (X) {
                    if (f29 < 1.0f) {
                        float f30 = f29 + 0.10666667f;
                        this.p1 = f30;
                        if (f30 > 1.0f) {
                            this.p1 = 1.0f;
                        }
                        z6 = true;
                    }
                } else if (f29 > 0.0f) {
                    float f31 = f29 - 0.10666667f;
                    this.p1 = f31;
                    if (f31 < 0.0f) {
                        this.p1 = 0.0f;
                    }
                    z6 = true;
                }
            }
        }
        f = 0.10666667f;
        z2 = true;
        z4 = this.w2;
        float f242222 = this.m0;
        if (z4) {
        }
        this.m0 = Utilities.i(f242222, 1.0f, 0.0f);
        return z5;
    }

    public final void G(Canvas canvas, boolean z, boolean z2, boolean z3, boolean z4, float f) {
        if (f != 0.0f || z4) {
            float f2 = (f * 0.5f) + 0.5f;
            if (z) {
                rg0.s(this.V2, this.W2, jwb.W0);
                if (f != 1.0f) {
                    canvas.save();
                    canvas.scale(f2, f2, jwb.W0.getBounds().centerX(), jwb.V0.getBounds().centerY());
                    jwb.W0.setAlpha((int) (f * 255.0f));
                }
                jwb.W0.draw(canvas);
                if (f != 1.0f) {
                    canvas.restore();
                    jwb.W0.setAlpha(ru7.d4);
                }
                invalidate();
                return;
            }
            if (z3) {
                if (!z2) {
                    rg0.s(this.U2, this.W2, jwb.S0);
                    if (f != 1.0f) {
                        canvas.save();
                        canvas.scale(f2, f2, jwb.S0.getBounds().centerX(), jwb.V0.getBounds().centerY());
                        jwb.S0.setAlpha((int) (f * 255.0f));
                    }
                    jwb.S0.draw(canvas);
                    if (f != 1.0f) {
                        canvas.restore();
                        jwb.S0.setAlpha(ru7.d4);
                        return;
                    }
                    return;
                }
                rg0.s(this.X2, this.W2, jwb.V0);
                if (z4) {
                    canvas.save();
                    canvas.scale(f2, f2, jwb.V0.getBounds().centerX(), jwb.V0.getBounds().centerY());
                    jwb.V0.setAlpha((int) (255.0f * f));
                } else if (f != 0.0f) {
                    canvas.save();
                    canvas.scale(f2, f2, jwb.V0.getBounds().centerX(), jwb.V0.getBounds().centerY());
                    int i = (int) (255.0f * f);
                    jwb.V0.setAlpha(i);
                    jwb.U0.setAlpha(i);
                }
                jwb.V0.draw(canvas);
                if (z4) {
                    canvas.restore();
                    canvas.save();
                    canvas.translate((1.0f - f) * am.M(4.0f), 0.0f);
                }
                rg0.s(this.T2, this.W2, jwb.U0);
                jwb.U0.draw(canvas);
                if (z4) {
                    canvas.restore();
                    jwb.V0.setAlpha(ru7.d4);
                } else if (f != 0.0f) {
                    canvas.restore();
                    jwb.V0.setAlpha(ru7.d4);
                    jwb.U0.setAlpha(ru7.d4);
                }
            }
        }
    }

    public final void H(Canvas canvas, boolean z, int i, int i2, int i3, float f, boolean z2) {
        float f2;
        Paint paint;
        boolean z3;
        RectF rectF;
        RectF rectF2;
        boolean z4 = W() || V();
        if (!(this.G3 && this.L3) && this.V3 == 1.0f) {
            return;
        }
        float f3 = (this.S0 != 0 || this.T0) ? this.V3 : 1.0f - this.V3;
        int i4 = ru7.d4;
        if (z2) {
            if (this.T == null) {
                Paint paint2 = new Paint();
                this.T = paint2;
                paint2.setStyle(Paint.Style.STROKE);
                this.T.setStrokeWidth(am.M(2.0f));
                this.T.setStrokeJoin(Paint.Join.ROUND);
                this.T.setStrokeCap(Paint.Cap.ROUND);
            }
            f2 = 1.0f;
            this.T.setColor(vo2.f(Color.alpha(r14) / 255.0f, jwb.x0(null, jwb.d6, false), vo2.o(jwb.x0(null, jwb.s9, false), ru7.d4)));
        } else {
            f2 = 1.0f;
        }
        if (this.P && this.N.read_inbox_max_id == 0) {
            paint = this.S;
            if (paint == null) {
                paint = new Paint();
                this.S = paint;
            }
            int w0 = jwb.w0(z ? jwb.Tk : jwb.Sk, this.J4);
            paint.setColor(w0);
            jwb.L0.setColor(w0);
            i4 = z ? 30 : 40;
            z3 = true;
        } else {
            paint = (z || this.J0 != 0) ? jwb.x0 : jwb.v0;
            z3 = false;
        }
        StaticLayout staticLayout = this.Y3;
        RectF rectF3 = this.r4;
        if (staticLayout == null || this.S0 == 0) {
            if (this.S0 != 0) {
                staticLayout = this.X3;
            }
            paint.setAlpha((int) ((f2 - this.x3) * i4));
            jwb.L0.setAlpha((int) ((f2 - this.x3) * 255.0f));
            float f4 = i;
            rectF3.set(i2, f4, am.M(12.666f) + this.O3 + i2, am.M(20.666f) + i);
            int save = canvas.save();
            if (f != f2) {
                canvas.scale(f, f, rectF3.centerX(), rectF3.centerY());
            }
            if (f3 != f2) {
                canvas.scale(f3, f3, rectF3.centerX(), rectF3.centerY());
            }
            if (z4) {
                if (this.t4 == null || (rectF = this.u4) == null || !rectF.equals(rectF3)) {
                    RectF rectF4 = this.u4;
                    if (rectF4 == null) {
                        this.u4 = new RectF(rectF3);
                    } else {
                        rectF4.set(rectF3);
                    }
                    Path path = this.t4;
                    if (path == null) {
                        path = new Path();
                        this.t4 = path;
                    }
                    k3e.a(path, this.u4, am.M(10.33f));
                }
                canvas.drawPath(this.t4, paint);
                if (z2) {
                    canvas.drawPath(this.t4, this.T);
                }
            } else {
                canvas.drawRoundRect(rectF3, am.M(11.5f), am.M(11.5f), paint);
                if (z2) {
                    canvas.drawRoundRect(rectF3, am.M(11.5f), am.M(11.5f), this.T);
                }
            }
            if (staticLayout != null) {
                canvas.save();
                canvas.translate(am.M(6.333f) + i2, am.O(3.0f) + f4);
                staticLayout.draw(canvas);
                canvas.restore();
            }
            canvas.restoreToCount(save);
        } else {
            paint.setAlpha((int) ((f2 - this.x3) * i4));
            jwb.L0.setAlpha((int) ((f2 - this.x3) * 255.0f));
            float f5 = f3 * 2.0f;
            float f6 = f5 > f2 ? f2 : f5;
            float f7 = f2 - f6;
            float f8 = (i3 * f7) + (i2 * f6);
            float f9 = i;
            rectF3.set(f8, f9, (this.P3 * f7) + (this.O3 * f6) + f8 + am.M(12.666f), am.M(20.666f) + i);
            float interpolation = ((f3 <= 0.5f ? r63.g.getInterpolation(f5) : r63.i.getInterpolation(f2 - ((f3 - 0.5f) * 2.0f))) * 0.1f) + f2;
            canvas.save();
            float f10 = interpolation * f;
            canvas.scale(f10, f10, rectF3.centerX(), rectF3.centerY());
            if (z4) {
                if (this.t4 == null || (rectF2 = this.u4) == null || !rectF2.equals(rectF3)) {
                    RectF rectF5 = this.u4;
                    if (rectF5 == null) {
                        this.u4 = new RectF(rectF3);
                    } else {
                        rectF5.set(rectF3);
                    }
                    Path path2 = this.t4;
                    if (path2 == null) {
                        path2 = new Path();
                        this.t4 = path2;
                    }
                    k3e.a(path2, this.u4, am.M(10.33f));
                }
                canvas.drawPath(this.t4, paint);
                if (z2) {
                    canvas.drawPath(this.t4, this.T);
                }
            } else {
                canvas.drawRoundRect(rectF3, am.M(11.5f), am.M(11.5f), paint);
                if (z2) {
                    canvas.drawRoundRect(rectF3, am.M(11.5f), am.M(11.5f), this.T);
                }
            }
            if (this.Z3 != null) {
                canvas.save();
                canvas.translate(am.O(6.333f) + f8, am.O(3.0f) + f9);
                this.Z3.draw(canvas);
                canvas.restore();
            }
            int alpha = jwb.L0.getAlpha();
            float f11 = alpha;
            jwb.L0.setAlpha((int) (f11 * f6));
            if (this.a4 != null) {
                canvas.save();
                canvas.translate(am.O(6.333f) + f8, am.O(3.0f) + ((this.R3 ? am.M(17.0f) : -am.M(17.0f)) * f7) + f9);
                this.a4.draw(canvas);
                canvas.restore();
            } else if (this.X3 != null) {
                canvas.save();
                canvas.translate(am.O(6.333f) + f8, am.O(3.0f) + ((this.R3 ? am.M(17.0f) : -am.M(17.0f)) * f7) + f9);
                this.X3.draw(canvas);
                canvas.restore();
            }
            if (this.Y3 != null) {
                jwb.L0.setAlpha((int) (f11 * f7));
                canvas.save();
                canvas.translate(am.O(6.333f) + f8, am.O(3.0f) + ((this.R3 ? -am.M(17.0f) : am.M(17.0f)) * f6) + f9);
                this.Y3.draw(canvas);
                canvas.restore();
            }
            jwb.L0.setAlpha(alpha);
            canvas.restore();
        }
        if (z3) {
            jwb.L0.setColor(jwb.x0(null, jwb.W8, false));
        }
    }

    public boolean J() {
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
        TLRPC.Chat M0;
        TLRPC.User user;
        TLRPC.User X1;
        String M02;
        int i = this.F0;
        li7 s1 = li7.s1(i);
        ArrayList W0 = s1.W0(this.J0);
        this.M0 = W0.size();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int size = W0.size();
        for (int i2 = 0; i2 < size; i2++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) W0.get(i2);
            if (!s1.y2(dialog.id)) {
                boolean B = fi3.B(dialog.id);
                long j = dialog.id;
                if (!B) {
                    boolean D = fi3.D(j);
                    long j2 = dialog.id;
                    if (!D) {
                        M0 = s1.M0(Long.valueOf(-j2));
                        user = null;
                        if (M0 == null) {
                            M02 = M0.title.replace('\n', ' ');
                        } else if (user == null) {
                            continue;
                        } else {
                            M02 = rjc.z(user) ? jh6.M0(2131749058, null) : am.V(px2.m(0, user.first_name, user.last_name).replace('\n', ' '));
                        }
                        if (spannableStringBuilder.length() > 0) {
                            spannableStringBuilder.append(", ");
                        }
                        int length = spannableStringBuilder.length();
                        int length2 = M02.length() + length;
                        spannableStringBuilder.append((CharSequence) M02);
                        if (dialog.unread_count > 0) {
                            spannableStringBuilder.setSpan(new dgc(am.o(), jwb.w0(jwb.Y8, this.J4)), length, length2, 33);
                        }
                        if (spannableStringBuilder.length() <= 150) {
                            break;
                        }
                    } else {
                        X1 = s1.X1(Long.valueOf(j2));
                    }
                } else {
                    TLRPC.EncryptedChat a1 = s1.a1(Integer.valueOf((int) (j & 4294967295L)));
                    X1 = a1 != null ? s1.X1(Long.valueOf(a1.user_id)) : null;
                }
                user = X1;
                M0 = null;
                if (M0 == null) {
                }
                if (spannableStringBuilder.length() > 0) {
                }
                int length3 = spannableStringBuilder.length();
                int length22 = M02.length() + length3;
                spannableStringBuilder.append((CharSequence) M02);
                if (dialog.unread_count > 0) {
                }
                if (spannableStringBuilder.length() <= 150) {
                }
            }
        }
        if (li7.s1(i).g0.C(true) > 0) {
            int max = Math.max(1, li7.s1(i).g0.C(true));
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append(", ");
            }
            spannableStringBuilder.append(jh6.G(max, "Stories", new Object[0]));
        }
        return ay3.m(spannableStringBuilder, jwb.E0[this.E0 ? 1 : 0].getFontMetricsInt(), false, null, 0);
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
        TLRPC.Chat M0;
        TLRPC.User user;
        TLRPC.User X1;
        String M02;
        li7 s1 = li7.s1(this.F0);
        ArrayList arrayList = (ArrayList) s1.x.f(-this.H0);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
            if (!s1.y2(dialog.id)) {
                boolean B = fi3.B(dialog.id);
                long j = dialog.id;
                if (!B) {
                    boolean D = fi3.D(j);
                    long j2 = dialog.id;
                    if (!D) {
                        M0 = s1.M0(Long.valueOf(-j2));
                        user = null;
                        if (M0 == null) {
                            M02 = M0.title.replace('\n', ' ');
                        } else if (user == null) {
                            continue;
                        } else {
                            M02 = rjc.z(user) ? jh6.M0(2131749058, null) : am.V(px2.m(0, user.first_name, user.last_name).replace('\n', ' '));
                        }
                        if (spannableStringBuilder.length() > 0) {
                            spannableStringBuilder.append(", ");
                        }
                        int length = spannableStringBuilder.length();
                        int length2 = M02.length() + length;
                        spannableStringBuilder.append((CharSequence) M02);
                        if (dialog.unread_count > 0) {
                            spannableStringBuilder.setSpan(new dgc(am.o(), jwb.w0(jwb.Y8, this.J4)), length, length2, 33);
                        }
                        if (spannableStringBuilder.length() <= 150) {
                            break;
                        }
                    } else {
                        X1 = s1.X1(Long.valueOf(j2));
                    }
                } else {
                    TLRPC.EncryptedChat a1 = s1.a1(Integer.valueOf((int) (j & 4294967295L)));
                    X1 = a1 != null ? s1.X1(Long.valueOf(a1.user_id)) : null;
                }
                user = X1;
                M0 = null;
                if (M0 == null) {
                }
                if (spannableStringBuilder.length() > 0) {
                }
                int length3 = spannableStringBuilder.length();
                int length22 = M02.length() + length3;
                spannableStringBuilder.append((CharSequence) M02);
                if (dialog.unread_count > 0) {
                }
                if (spannableStringBuilder.length() <= 150) {
                }
            }
        }
        return ay3.m(spannableStringBuilder, jwb.E0[this.E0 ? 1 : 0].getFontMetricsInt(), false, null, 0);
    }

    public final CharSequence P() {
        wh3 wh3Var = this.N4;
        if (wh3Var == null) {
            wh3Var = new wh3(this);
            this.N4 = wh3Var;
        }
        wh3Var.a(this.F0, this.f1, this.g2);
        this.N4.getClass();
        wh3 wh3Var2 = this.N4;
        this.M4 = wh3Var2.c;
        this.f0 = wh3Var2.d;
        return wh3Var2.g;
    }

    public final ColorFilter Q(int i, int i2) {
        ColorFilter[] colorFilterArr = this.X4;
        if (colorFilterArr == null) {
            this.Y4 = new int[4];
            colorFilterArr = new ColorFilter[4];
            this.X4 = colorFilterArr;
        }
        if (i2 != this.Y4[i] || colorFilterArr[i] == null) {
            this.Y4[i] = i2;
            colorFilterArr[i] = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
        }
        return this.X4[i];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [android.view.View, xh3] */
    /* JADX WARN: Type inference failed for: r3v6, types: [android.text.Spannable, android.text.SpannableString, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.CharSequence] */
    public final SpannableStringBuilder R(int i, CharSequence charSequence, String str, boolean z) {
        CharSequence M2;
        TLRPC.Message message;
        CharSequence charSequence2;
        String G;
        CharSequence charSequence3;
        SpannableStringBuilder valueOf;
        ca7 captionMessage = getCaptionMessage();
        ca7 ca7Var = this.f1;
        CharSequence charSequence4 = ca7Var != null ? ca7Var.v : null;
        this.e0 = true;
        if (!TextUtils.isEmpty(str)) {
            return N(i, str, charSequence);
        }
        ca7 ca7Var2 = this.f1;
        TLRPC.Message message2 = ca7Var2.k;
        if (message2 instanceof TLRPC.TL_messageService) {
            CharSequence charSequence5 = ca7Var2.w;
            if (charSequence5 == null || ((message2.action instanceof TLRPC.TL_messageActionTopicCreate) && this.P)) {
                charSequence5 = ca7Var2.v;
            }
            if (ca7.E4(ca7Var2)) {
                valueOf = N(i, charSequence5, charSequence);
                if (this.f1.i2[0] instanceof wr4) {
                    int i2 = this.F0;
                    TLRPC.TL_forumTopic f = li7.s1(i2).j4.f(-ca7.B0(this.f1.k), ca7.c2(i2, this.f1.k, true, false));
                    if (f != null) {
                        ((wr4) this.f1.i2[0]).b(f.icon_color);
                    }
                }
            } else {
                this.e0 = false;
                valueOf = SpannableStringBuilder.valueOf(charSequence5);
            }
            if (z) {
                w(valueOf);
            }
            return valueOf;
        }
        if (captionMessage != null && (charSequence3 = captionMessage.z) != null) {
            String charSequence6 = charSequence3.toString();
            String str2 = !this.V ? "" : ca7.L4(captionMessage.k) ? "📹 " : ca7.R4(captionMessage.k) ? "🎤 " : captionMessage.J3() ? "🎧 " : ca7.S3(captionMessage.k) ? "🖼 " : "📎 ";
            if (captionMessage.s2() && !TextUtils.isEmpty(captionMessage.k.message)) {
                CharSequence charSequence7 = captionMessage.c2;
                int measuredWidth = getMeasuredWidth() - am.M(this.I + 47);
                if (this.W) {
                    if (!TextUtils.isEmpty(charSequence)) {
                        measuredWidth = (int) (measuredWidth - this.a0.measureText(charSequence.toString()));
                    }
                    measuredWidth = (int) (measuredWidth - this.a0.measureText(": "));
                }
                if (measuredWidth > 0 && captionMessage.b2) {
                    charSequence7 = am.R(charSequence7, (String) captionMessage.a2.get(0), measuredWidth, this.a0);
                }
                return new SpannableStringBuilder(str2).append(charSequence7);
            }
            int length = charSequence6.length();
            CharSequence charSequence8 = charSequence6;
            if (length > 150) {
                charSequence8 = charSequence6.subSequence(0, ru7.f2);
            }
            SpannableString spannableString = new SpannableString(charSequence8);
            captionMessage.W5();
            rx6.h(captionMessage.k.entities, charSequence8, spannableString, ru7.m4);
            TLRPC.Message message3 = captionMessage.k;
            if (message3 != null) {
                ArrayList<TLRPC.MessageEntity> arrayList = message3.entities;
                TextPaint textPaint = this.a0;
                rx6.a(textPaint != null ? textPaint.getFontMetricsInt() : null, spannableString, arrayList);
            }
            CharSequence append = new SpannableStringBuilder(str2).append(am.M2(spannableString));
            if (z) {
                append = w(append);
            }
            return N(i, append, charSequence);
        }
        TL_iv.RichMessage richMessage = message2.rich_message;
        ewb ewbVar = this.J4;
        if (richMessage != null) {
            boolean P2 = richMessage.blocks.size() == 1 ? ca7.P2(this.f1.k.rich_message.blocks.get(0)) : false;
            SpannableStringBuilder N = N(i, this.f1.v, charSequence);
            if (P2 && !W()) {
                try {
                    N.setSpan(new pr4(jwb.p9, ewbVar), this.W ? charSequence.length() + 2 : 0, N.length(), 33);
                    return N;
                } catch (Exception e) {
                    lf4.g(e, true);
                }
            }
            return N;
        }
        if (message2.media == null || ca7Var2.G3()) {
            ca7 ca7Var3 = this.f1;
            String str3 = ca7Var3.k.message;
            if (str3 == null) {
                return new SpannableStringBuilder();
            }
            if (ca7Var3.s2()) {
                CharSequence charSequence9 = this.f1.c2;
                M2 = str3;
                if (charSequence9 != null) {
                    M2 = charSequence9;
                }
                int measuredWidth2 = getMeasuredWidth() - am.M(this.I + 33);
                if (this.W) {
                    if (!TextUtils.isEmpty(charSequence)) {
                        measuredWidth2 = (int) (measuredWidth2 - this.a0.measureText(charSequence.toString()));
                    }
                    measuredWidth2 = (int) (measuredWidth2 - this.a0.measureText(": "));
                }
                if (measuredWidth2 > 0) {
                    M2 = am.R(M2, (String) this.f1.a2.get(0), measuredWidth2, this.a0);
                }
            } else {
                int length2 = str3.length();
                CharSequence charSequence10 = str3;
                if (length2 > 150) {
                    charSequence10 = str3.subSequence(0, ru7.f2);
                }
                M2 = am.M2(charSequence10);
            }
            ?? spannableString2 = new SpannableString(M2);
            ca7 ca7Var4 = this.f1;
            if (ca7Var4 != null) {
                ca7Var4.W5();
            }
            ca7 ca7Var5 = this.f1;
            Pattern pattern = rx6.U1;
            rx6.h(ca7Var5.k.entities, ca7Var5.v, spannableString2, ru7.m4);
            ca7 ca7Var6 = this.f1;
            if (ca7Var6 != null && (message = ca7Var6.k) != null) {
                ArrayList<TLRPC.MessageEntity> arrayList2 = message.entities;
                TextPaint textPaint2 = this.a0;
                rx6.a(textPaint2 != null ? textPaint2.getFontMetricsInt() : null, spannableString2, arrayList2);
            }
            if (z) {
                spannableString2 = w(spannableString2);
            }
            return N(i, spannableString2, charSequence);
        }
        this.a0 = jwb.G0[this.E0 ? 1 : 0];
        int i3 = jwb.o9;
        ca7 ca7Var7 = this.f1;
        TLRPC.MessageMedia messageMedia = ca7Var7.k.media;
        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
            TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageMediaPoll.poll.question;
            if (tL_textWithEntities == null || tL_textWithEntities.entities == null) {
                charSequence2 = ei3.a(R.drawable.dialog_media_poll_20, tL_textWithEntities.text, true);
            } else {
                SpannableString spannableString3 = new SpannableString(tL_messageMediaPoll.poll.question.text.replace('\n', ' '));
                TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_messageMediaPoll.poll.question;
                rx6.h(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableString3, -1);
                rx6.a(jwb.E0[this.E0 ? 1 : 0].getFontMetricsInt(), spannableString3, tL_messageMediaPoll.poll.question.entities);
                charSequence2 = ei3.a(R.drawable.dialog_media_poll_20, spannableString3, true);
            }
        } else if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
            TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_messageMediaToDo.todo.title;
            if (tL_textWithEntities3 == null || tL_textWithEntities3.entities == null) {
                charSequence2 = ei3.a(R.drawable.dialog_media_checklist_20, tL_textWithEntities3.text, true);
            } else {
                SpannableString spannableString4 = new SpannableString(tL_messageMediaToDo.todo.title.text.replace('\n', ' '));
                TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_messageMediaToDo.todo.title;
                rx6.h(tL_textWithEntities4.entities, tL_textWithEntities4.text, spannableString4, -1);
                rx6.a(jwb.E0[this.E0 ? 1 : 0].getFontMetricsInt(), spannableString4, tL_messageMediaToDo.todo.title.entities);
                charSequence2 = ei3.a(R.drawable.dialog_media_checklist_20, spannableString4, true);
            }
        } else if (messageMedia instanceof TLRPC.TL_messageMediaGame) {
            charSequence2 = ei3.a(R.drawable.dialog_media_game_20, messageMedia.game.title, true);
        } else if (messageMedia instanceof TLRPC.TL_messageMediaInvoice) {
            charSequence2 = messageMedia.title;
        } else if (ca7Var7.D == 14) {
            charSequence2 = j10.j("🎧 \u2068", ca7Var7.x1(true), " - ", this.f1.z1(true), "\u2069");
        } else if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
            int size = ((TLRPC.TL_messageMediaPaidMedia) messageMedia).extended_media.size();
            charSequence2 = t7b.U0(jh6.a0(null, null, 2131753934, this.S1 ? size > 1 ? jh6.G(size, "Media", new Object[0]) : jh6.M0(2131753918, null) : size > 1 ? jh6.G(size, "Photos", new Object[0]) : jh6.M0(2131753933, null)));
            i3 = jwb.p9;
        } else if (this.R1 > 1) {
            boolean z2 = this.S1;
            ArrayList arrayList3 = this.g1;
            if (z2) {
                G = jh6.G(arrayList3 == null ? 0 : arrayList3.size(), "Media", new Object[0]);
            } else {
                G = jh6.G(arrayList3 == null ? 0 : arrayList3.size(), "Photos", new Object[0]);
            }
            charSequence2 = G;
            i3 = jwb.p9;
        } else {
            charSequence2 = charSequence4.toString();
            i3 = jwb.p9;
        }
        if (charSequence2 instanceof String) {
            charSequence2 = ((String) charSequence2).replace('\n', ' ');
        }
        if (z) {
            charSequence2 = w(charSequence2);
        }
        SpannableStringBuilder N2 = N(i, charSequence2, charSequence);
        if (!W()) {
            try {
                N2.setSpan(new pr4(i3, ewbVar), this.W ? charSequence.length() + 2 : 0, N2.length(), 33);
                return N2;
            } catch (Exception e2) {
                lf4.g(e2, true);
            }
        }
        return N2;
    }

    public final boolean S() {
        k7d k7dVar = this.t0;
        return (k7dVar == null || ((ArrayList) k7dVar.c).isEmpty()) ? false : true;
    }

    public final boolean T() {
        if (ve2.Y(this.g2)) {
            return !this.e1;
        }
        if (this.P) {
            return this.a1;
        }
        TLRPC.Chat chat = this.g2;
        return (chat != null && chat.forum && this.N == null) ? !this.d1 : this.Z0;
    }

    public final boolean U() {
        return this.J0 > 0;
    }

    public final boolean V() {
        return this.J0 != 0;
    }

    public boolean W() {
        TLRPC.Chat chat;
        if (U() || this.P0 || (chat = this.g2) == null) {
            return false;
        }
        if (!chat.forum) {
            if (!ve2.p0(chat)) {
                return false;
            }
            if (!ve2.A(this.F0, this.g2, 24)) {
                return false;
            }
        }
        return !this.P;
    }

    public final boolean X() {
        TLRPC.User user;
        if (W() || this.u0.w || (user = this.f2) == null || user.self) {
            return false;
        }
        TLRPC.UserStatus userStatus = user.status;
        int i = this.F0;
        if (userStatus != null && userStatus.expires <= 0 && li7.s1(i).c0.containsKey(Long.valueOf(this.f2.id))) {
            return true;
        }
        TLRPC.UserStatus userStatus2 = this.f2.status;
        return userStatus2 != null && userStatus2.expires > ConnectionsManager.getInstance(i).getCurrentTime();
    }

    public final boolean Y(float f) {
        return !jh6.a0 ? f >= 0.0f && f < ((float) am.M(60.0f)) : f >= ((float) (getMeasuredWidth() - am.M(60.0f))) && f < ((float) getMeasuredWidth());
    }

    public final void Z(boolean z, boolean z2) {
        if ((!getIsPinned() && z) || this.y3 == z) {
            if (getIsPinned()) {
                return;
            }
            this.y3 = false;
        } else {
            this.y3 = z;
            if (z2) {
                this.x3 = z ? 0.0f : 1.0f;
            } else {
                this.x3 = z ? 1.0f : 0.0f;
            }
            invalidate();
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.Y8));
        hashSet.add(Integer.valueOf(jwb.i9));
        hashSet.add(Integer.valueOf(jwb.g9));
        hashSet.add(Integer.valueOf(jwb.o9));
        hashSet.add(Integer.valueOf(jwb.X8));
        hashSet.add(Integer.valueOf(jwb.j9));
        hashSet.add(Integer.valueOf(jwb.p9));
        hashSet.add(Integer.valueOf(jwb.k9));
        hashSet.add(Integer.valueOf(jwb.y6));
        hashSet.add(Integer.valueOf(jwb.d6));
        hashSet.add(Integer.valueOf(jwb.k7));
        hashSet.add(Integer.valueOf(jwb.d9));
        hashSet.add(Integer.valueOf(jwb.c9));
        hashSet.add(Integer.valueOf(jwb.Y5));
        hashSet.add(Integer.valueOf(jwb.s9));
        hashSet.add(Integer.valueOf(jwb.Z8));
        hashSet.add(Integer.valueOf(jwb.n9));
        hashSet.add(Integer.valueOf(jwb.m9));
        hashSet.add(Integer.valueOf(jwb.l9));
        hashSet.add(Integer.valueOf(jwb.h9));
        hashSet.add(Integer.valueOf(jwb.z9));
        hashSet.add(Integer.valueOf(jwb.Di));
        hashSet.add(Integer.valueOf(jwb.Hi));
        hashSet.add(Integer.valueOf(jwb.V8));
        hashSet.add(Integer.valueOf(jwb.U8));
        hashSet.add(Integer.valueOf(jwb.Ak));
        hashSet.add(Integer.valueOf(jwb.Bk));
        hashSet.add(Integer.valueOf(jwb.T8));
        hashSet.add(Integer.valueOf(jwb.Tk));
        hashSet.add(Integer.valueOf(jwb.Sk));
        hashSet.add(Integer.valueOf(jwb.W8));
    }

    public final void b0() {
        boolean z = uma.l1;
        this.m1 = z;
        float f = z ? 0.0f : 1.0f;
        this.D1 = f;
        this.a2.o = f;
        this.t1 = 0.0f;
        this.x1 = false;
        this.x3 = (getIsPinned() && this.y3) ? 1.0f : 0.0f;
        this.w3 = true;
        this.o1 = 0.0f;
        setTranslationX(0.0f);
        setTranslationY(0.0f);
        nm nmVar = this.n4;
        if (nmVar != null && this.w3) {
            nmVar.a();
        }
        nm nmVar2 = this.o4;
        if (nmVar2 == null || !this.w3) {
            return;
        }
        nmVar2.a();
    }

    public final void c0(boolean z, boolean z2) {
        if (this.q2 == null) {
            if (!z) {
                return;
            }
            bb bbVar = new bb(this, getContext(), this.J4, (byte) 1);
            this.q2 = bbVar;
            bbVar.b(-1, jwb.d6, jwb.k7);
            this.q2.setDrawUnchecked(false);
            this.q2.setDrawBackgroundAsArc(3);
            addView(this.q2);
        }
        this.q2.a(z, z2);
        B();
    }

    public final void d0(long j, ca7 ca7Var, int i, boolean z, boolean z2) {
        if (this.H0 != j) {
            this.x4 = -1;
        }
        this.H0 = j;
        this.B4 = System.currentTimeMillis();
        this.f1 = ca7Var;
        this.u2 = z;
        this.N0 = false;
        this.R0 = i;
        if (ca7Var != null) {
            int i2 = ca7Var.k.edit_date;
        }
        this.S0 = 0;
        this.T0 = false;
        this.l1 = ca7Var != null ? ca7Var.f1() : 0;
        this.U0 = 0;
        this.V0 = 0;
        this.W0 = 0;
        this.X0 = ca7Var != null && ca7Var.F4();
        ca7 ca7Var2 = this.f1;
        if (ca7Var2 != null) {
            this.Y0 = ca7Var2.k.send_state;
        }
        i0(0, z2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if ((!this.P && !this.F && motionEvent.getAction() == 1) || motionEvent.getAction() == 3) {
            this.u0.a(this, motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e0(TLRPC.Dialog dialog, int i, int i2) {
        if (this.H0 != dialog.id) {
            ValueAnimator valueAnimator = this.A4;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.A4.cancel();
            }
            this.z4 = false;
            this.x4 = -1;
        }
        this.H0 = dialog.id;
        this.B4 = System.currentTimeMillis();
        this.N0 = true;
        if (dialog instanceof TLRPC.TL_dialogCommunity) {
            this.K0 = dialog.community_id;
        } else {
            this.K0 = 0L;
        }
        if (dialog instanceof TLRPC.TL_dialogFolder) {
            this.J0 = ((TLRPC.TL_dialogFolder) dialog).folder.id;
            g69 g69Var = this.e2;
            if (g69Var != null) {
                g69Var.H = this;
                g69Var.h();
            }
        } else {
            this.J0 = 0;
        }
        this.j1 = i;
        boolean z = i == 3;
        Runnable runnable = this.Z4;
        if (z != (runnable != null)) {
            if (z) {
                this.Z4 = ru7.f(this.F0).h(this, ru7.l3, new rbd(this, (byte) 1));
            } else if (runnable != null) {
                runnable.run();
                this.Z4 = null;
            }
        }
        if (this.t0 == null) {
            k7d k7dVar = new k7d();
            k7dVar.b = new ArrayList();
            k7dVar.c = new ArrayList();
            k7dVar.d = null;
            k7dVar.a = this;
            this.t0 = k7dVar;
        }
        this.k1 = i2;
        this.l1 = 0;
        if (i0(0, false)) {
            requestLayout();
        }
        A();
        z();
        y();
        B();
    }

    public final void f0(TLRPC.TL_forumTopic tL_forumTopic, long j, ca7 ca7Var, boolean z, boolean z2) {
        g69 g69Var;
        this.N = tL_forumTopic;
        this.P = tL_forumTopic != null;
        if (this.H0 != j) {
            this.x4 = -1;
        }
        Drawable drawable = ca7Var.i2[0];
        if (drawable instanceof wr4) {
            ((wr4) drawable).b(tL_forumTopic.icon_color);
        }
        this.H0 = j;
        this.B4 = System.currentTimeMillis();
        this.f1 = ca7Var;
        this.N0 = false;
        this.g0 = z;
        this.R0 = ca7Var.k.date;
        this.T0 = false;
        this.l1 = ca7Var.f1();
        this.X0 = ca7Var.F4();
        ca7 ca7Var2 = this.f1;
        if (ca7Var2 != null) {
            this.Y0 = ca7Var2.k.send_state;
        }
        if (!z2) {
            this.x4 = -1;
        }
        if (tL_forumTopic != null) {
            this.g1 = tL_forumTopic.groupedMessages;
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = this.N;
        if (tL_forumTopic2 != null && tL_forumTopic2.id == 1 && (g69Var = this.e2) != null) {
            g69Var.H = this;
            g69Var.h();
        }
        i0(0, z2);
    }

    public final void g0(int i, ca7 ca7Var) {
        TLRPC.MessageMedia messageMedia;
        ArrayList<TLRPC.PhotoSize> arrayList = ca7Var.p0;
        TLObject tLObject = ca7Var.n0;
        if (ca7Var.y4()) {
            TL_stories.StoryItem storyItem = ca7Var.k.media.storyItem;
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
        TLRPC.PhotoSize S = gf4.S(arrayList);
        if (S == null) {
            S = gf4.x(arrayList, 40, false, null, false);
        }
        TLRPC.PhotoSize x = gf4.x(arrayList, am.a1(false), false, null, true);
        TLRPC.PhotoSize photoSize = S != x ? x : null;
        if (photoSize == null || !us3.q(this.F0).d(ca7Var)) {
            photoSize = S;
        }
        if (S != null) {
            this.S1 = this.S1 || ca7.L4(ca7Var.k) || ca7Var.h4();
            int i2 = this.R1;
            if (i2 < 3) {
                this.R1 = i2 + 1;
                this.W1[i] = (ca7.L4(ca7Var.k) || ca7Var.h4()) && !ca7Var.u2();
                this.X1[i] = ca7Var.u2();
                int i3 = (ca7Var.D != 1 || photoSize == null) ? 0 : photoSize.size;
                String str = ca7Var.u2() ? "5_5_b" : "20_20";
                ImageReceiver[] imageReceiverArr = this.V1;
                imageReceiverArr[i].Z(vs5.f(photoSize, tLObject), str, vs5.f(S, tLObject), str, null, i3, null, ca7Var, 0);
                imageReceiverArr[i].q0(am.M(ca7Var.h4() ? 18.0f : 2.0f));
                this.V = false;
            }
        }
    }

    public float getClipProgress() {
        return this.t1;
    }

    public int getCurrentDialogFolderId() {
        return this.J0;
    }

    public long getDialogId() {
        return this.H0;
    }

    public boolean getHasUnread() {
        return this.S0 != 0 || this.T0;
    }

    public boolean getIsMuted() {
        return this.Z0;
    }

    public boolean getIsPinned() {
        return this.A3 || this.B3;
    }

    public ca7 getMessage() {
        return this.f1;
    }

    public int getMessageId() {
        return this.l1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
    
        if (r2 != r9) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getMessageNameString() {
        TLRPC.Chat M0;
        TLRPC.User user;
        String str;
        TLRPC.Message message;
        TLRPC.MessageFwdHeader messageFwdHeader;
        String str2;
        ca7 ca7Var;
        TLRPC.Message message2;
        TLRPC.User X1;
        ca7 ca7Var2;
        TLRPC.Message message3;
        TLRPC.MessageFwdHeader messageFwdHeader2;
        TLRPC.Message message4;
        TLRPC.MessageFwdHeader messageFwdHeader3;
        TLRPC.MessageFwdHeader messageFwdHeader4;
        ca7 ca7Var3 = this.f1;
        if (ca7Var3 != null) {
            long a1 = ca7Var3.a1();
            int i = this.F0;
            long e = djc.h(i).e();
            if (!this.r0 && this.H0 == e) {
                long Q1 = this.f1.Q1();
                if (Q1 != e) {
                    if (Q1 != 2666000) {
                        TLRPC.Message message5 = this.f1.k;
                        if (message5 != null && (messageFwdHeader4 = message5.fwd_from) != null) {
                            long n = fi3.n(messageFwdHeader4.saved_from_id);
                            if (n == 0) {
                                n = fi3.n(this.f1.k.fwd_from.from_id);
                            }
                            if (n > 0) {
                            }
                        }
                        a1 = Q1;
                    }
                }
            }
            if (this.r0 && (message4 = this.f1.k) != null && (messageFwdHeader3 = message4.fwd_from) != null) {
                a1 = fi3.n(messageFwdHeader3.saved_from_id);
                if (a1 == 0) {
                    a1 = fi3.n(this.f1.k.fwd_from.from_id);
                }
            }
            if (fi3.D(a1)) {
                user = li7.s1(i).X1(Long.valueOf(a1));
                M0 = null;
            } else {
                M0 = li7.s1(i).M0(Long.valueOf(-a1));
                user = null;
            }
            long j = this.H0;
            if (j != e) {
                if (j == 489000 && (ca7Var2 = this.f1) != null && (message3 = ca7Var2.k) != null && (messageFwdHeader2 = message3.fwd_from) != null) {
                    String str3 = messageFwdHeader2.from_name;
                    if (str3 != null) {
                        return am.V(str3);
                    }
                    long n2 = fi3.n(messageFwdHeader2.from_id);
                    if (fi3.D(n2)) {
                        return rjc.r(li7.s1(i).X1(Long.valueOf(n2)));
                    }
                    TLRPC.Chat M02 = li7.s1(i).M0(Long.valueOf(-n2));
                    return M02 == null ? "" : M02.title;
                }
                if (this.f1.P3() && user != null) {
                    return jh6.M0(2131750458, null);
                }
                if (!this.r0 && (ca7Var = this.f1) != null && (message2 = ca7Var.k) != null && (message2.from_id instanceof TLRPC.TL_peerUser) && (X1 = li7.s1(i).X1(Long.valueOf(this.f1.k.from_id.user_id))) != null) {
                    return am.V(rjc.k(X1, true).replace("\n", ""));
                }
                ca7 ca7Var4 = this.f1;
                return (ca7Var4 == null || (message = ca7Var4.k) == null || (messageFwdHeader = message.fwd_from) == null || (str2 = messageFwdHeader.from_name) == null) ? user != null ? (this.r2 || uma.k1) ? rjc.z(user) ? jh6.M0(2131749058, null) : am.V(px2.m(0, user.first_name, user.last_name).replace("\n", "")) : am.V(rjc.k(user, true).replace("\n", "")) : (M0 == null || (str = M0.title) == null) ? "DELETED" : am.V(str.replace("\n", "")) : am.V(str2);
            }
            if (user != null) {
                return am.V(rjc.k(user, true).replace("\n", ""));
            }
            if (M0 != null) {
                return am.V(M0.title.replace("\n", ""));
            }
        }
        return null;
    }

    public long getStarsPrice() {
        return this.p2;
    }

    @Override // android.view.View
    public float getTranslationX() {
        return this.w1;
    }

    public final void h0() {
        g69 g69Var = this.e2;
        if (g69Var != null) {
            if (this.P) {
                g69Var.K = am.M(24.0f);
                this.e2.L = am.M(24.0f);
                this.e2.M = 0.0f;
            } else {
                ph3 ph3Var = this.u0;
                RectF rectF = ph3Var.F;
                RectF rectF2 = ph3Var.F;
                g69Var.K = rectF.centerY();
                this.e2.L = rectF2.centerX();
                this.e2.M = rectF2.width() / 2.0f;
                if (!li7.s1(this.F0).O1().h.isEmpty()) {
                    this.e2.M -= am.O(3.5f);
                }
                g69 g69Var2 = this.e2;
                this.Y1.q();
                g69Var2.getClass();
            }
            g69 g69Var3 = this.e2;
            if (g69Var3.E || g69Var3.I == null) {
                return;
            }
            AnimatorSet animatorSet = g69Var3.B;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
                g69Var3.B.cancel();
            }
            g69Var3.E = true;
            g69Var3.F = true;
            g69Var3.D = 0.0f;
            g69Var3.I.getTranslationY();
            Typeface typeface = am.a;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new e69(g69Var3, (byte) 3));
            ofFloat.setInterpolator(r63.h);
            ofFloat.setDuration(250L);
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat2.addUpdateListener(new e69(g69Var3, (byte) 4));
            r63 r63Var = r63.j;
            ofFloat2.setInterpolator(r63Var);
            ofFloat2.setDuration(150L);
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat3.addUpdateListener(new e69(g69Var3, (byte) 5));
            ofFloat3.setInterpolator(r63Var);
            ofFloat3.setDuration(135L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            g69Var3.B = animatorSet2;
            animatorSet2.addListener(new w29((Object) g69Var3, (byte) 2));
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playSequentially(ofFloat2, ofFloat3);
            animatorSet3.setStartDelay(180L);
            g69Var3.B.playTogether(ofFloat, animatorSet3);
            g69Var3.B.start();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:252:0x0526, code lost:
    
        if (ve2.A(r6, r5, 24) != false) goto L276;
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
    public final boolean i0(int i, boolean z) {
        boolean z2;
        int i2;
        zc0 zc0Var;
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
        ca7 ca7Var;
        float f;
        boolean z9;
        int M;
        TLRPC.User user;
        TLRPC.Chat chat;
        int i8;
        ValueAnimator valueAnimator;
        int i9;
        String str;
        TLRPC.Chat M0;
        ca7 ca7Var2;
        ArrayList o3;
        ca7 ca7Var3;
        boolean z10;
        ca7 ca7Var4;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        HashMap hashMap;
        ca7 ca7Var5;
        boolean z11;
        long j2;
        boolean z12;
        int i16;
        qh7 qh7Var;
        int i17;
        qh7 qh7Var2;
        yh3 yh3Var;
        qh7 qh7Var3;
        String str2;
        ca7 ca7Var6;
        int i18;
        ca7 ca7Var7;
        ImageReceiver imageReceiver3;
        boolean W = W();
        boolean z13 = false;
        this.l0 = 0;
        sh3 sh3Var = this.G0;
        ImageReceiver imageReceiver4 = this.Y1;
        zc0 zc0Var2 = this.a2;
        int i19 = this.F0;
        if (sh3Var != null) {
            this.R0 = sh3Var.h;
            byte b = sh3Var.d;
            this.X0 = b != 0;
            this.S0 = b;
            this.A3 = sh3Var.e;
            this.Z0 = sh3Var.f;
            this.d1 = false;
            this.e1 = false;
            zc0Var2.j(sh3Var.c, sh3Var.a, null, null);
            if (this.F) {
                imageReceiver3 = imageReceiver4;
                imageReceiver3.e0(null, "50_50", this.G, null, 0L);
            } else {
                imageReceiver3 = imageReceiver4;
                imageReceiver3.e0(null, "50_50", zc0Var2, null, 0L);
            }
            int i20 = 0;
            while (true) {
                ImageReceiver[] imageReceiverArr = this.V1;
                if (i20 >= imageReceiverArr.length) {
                    break;
                }
                imageReceiverArr[i20].g0(null);
                i20++;
            }
            this.y = false;
            this.E = false;
            imageReceiver3.q0(am.M(26.0f));
            this.b1 = false;
            i5 = i19;
            z3 = W;
            z7 = false;
            z8 = false;
            f = 0.0f;
        } else {
            ImageReceiver imageReceiver5 = imageReceiver4;
            int i21 = this.S0;
            boolean z14 = this.V0 != 0;
            boolean z15 = this.T0;
            this.d1 = false;
            this.e1 = false;
            this.H4 = -1;
            boolean z16 = this.N0;
            int[] iArr = z6c.w;
            if (z16) {
                boolean z17 = true;
                zc0Var = zc0Var2;
                i3 = 2;
                TLRPC.Dialog dialog = (TLRPC.Dialog) li7.s1(i19).T.f(this.H0);
                if (dialog != null) {
                    this.H4 = dialog.read_outbox_max_id;
                    this.l0 = dialog.ttl_period;
                    if (i == 0) {
                        this.h1 = li7.s1(i19).x0.f(dialog.id) != null;
                        ArrayList arrayList = (ArrayList) li7.s1(i19).U.f(dialog.id);
                        this.g1 = arrayList;
                        ca7 ca7Var8 = (arrayList == null || arrayList.size() <= 0) ? null : (ca7) this.g1.get(0);
                        this.f1 = ca7Var8;
                        this.X0 = ca7Var8 != null && ca7Var8.F4();
                        TLRPC.Chat M02 = li7.s1(i19).M0(Long.valueOf(-dialog.id));
                        if (M02 == null || !(M02.forum || (M02.monoforum && ve2.A(i19, M02, 24)))) {
                            i2 = i19;
                            if (dialog instanceof TLRPC.TL_dialogFolder) {
                                this.S0 = zk7.a0(i2).M;
                                this.U0 = 0;
                                this.V0 = 0;
                                this.W0 = 0;
                            } else {
                                if (dialog instanceof TLRPC.TL_dialogCommunity) {
                                    imageReceiver5 = imageReceiver5;
                                    ag6 Q0 = li7.s1(i2).Q0(-dialog.id);
                                    this.S0 = Q0.a;
                                    this.U0 = Q0.b;
                                    this.V0 = Q0.c;
                                    this.W0 = Q0.d;
                                    this.e1 = Q0.e;
                                } else {
                                    imageReceiver5 = imageReceiver5;
                                    this.S0 = dialog.unread_count;
                                    this.U0 = dialog.unread_mentions_count;
                                    this.V0 = dialog.unread_reactions_count;
                                    this.W0 = dialog.unread_poll_votes_count;
                                }
                                if (ve2.p0(M02)) {
                                    this.U0 = 0;
                                }
                                this.T0 = dialog.unread_mark;
                                ca7Var6 = this.f1;
                                if (ca7Var6 != null) {
                                    int i22 = ca7Var6.k.edit_date;
                                }
                                this.R0 = dialog.last_message_date;
                                i18 = this.j1;
                                if (i18 != 7 || i18 == 8) {
                                    qh7 qh7Var4 = li7.s1(i2).N[this.j1 != 8 ? (char) 1 : (char) 0];
                                    this.A3 = qh7Var4 == null && qh7Var4.j.indexOfKey(dialog.id) >= 0;
                                } else {
                                    this.A3 = this.J0 == 0 && dialog.pinned;
                                }
                                ca7Var7 = this.f1;
                                if (ca7Var7 != null) {
                                    this.Y0 = ca7Var7.k.send_state;
                                }
                            }
                        } else {
                            i2 = i19;
                            li7.s1(i19).j4.h(M02.id);
                            this.S0 = iArr[0];
                            this.U0 = iArr[1];
                            this.V0 = iArr[2];
                            this.d1 = iArr[3] != 0;
                            this.W0 = iArr[4];
                        }
                        imageReceiver5 = imageReceiver5;
                        if (ve2.p0(M02)) {
                        }
                        this.T0 = dialog.unread_mark;
                        ca7Var6 = this.f1;
                        if (ca7Var6 != null) {
                        }
                        this.R0 = dialog.last_message_date;
                        i18 = this.j1;
                        if (i18 != 7) {
                        }
                        qh7 qh7Var42 = li7.s1(i2).N[this.j1 != 8 ? (char) 1 : (char) 0];
                        this.A3 = qh7Var42 == null && qh7Var42.j.indexOfKey(dialog.id) >= 0;
                        ca7Var7 = this.f1;
                        if (ca7Var7 != null) {
                        }
                    } else {
                        i2 = i19;
                    }
                } else {
                    i2 = i19;
                    this.S0 = 0;
                    this.U0 = 0;
                    this.V0 = 0;
                    this.W0 = 0;
                    this.R0 = 0;
                    this.h1 = false;
                }
                z2 = z17;
                if (this.H0 != 0) {
                    int i23 = eu9.S;
                    z2 = z17;
                }
            } else {
                z2 = 1;
                i2 = i19;
                zc0Var = zc0Var2;
                i3 = 2;
                this.A3 = false;
            }
            TLRPC.TL_forumTopic tL_forumTopic = this.N;
            if (tL_forumTopic != null) {
                this.S0 = tL_forumTopic.unread_count;
                this.U0 = tL_forumTopic.unread_mentions_count;
                this.V0 = tL_forumTopic.unread_reactions_count;
                this.W0 = tL_forumTopic.unread_poll_votes_count;
            }
            if (this.j1 == i3) {
                this.A3 = false;
            }
            k7d k7dVar = this.t0;
            if (k7dVar != null) {
                boolean isEmpty = ((ArrayList) k7dVar.c).isEmpty();
                k7d k7dVar2 = this.t0;
                int i24 = this.j1;
                i4 = i21;
                long j3 = this.H0;
                xh3 xh3Var = (xh3) k7dVar2.a;
                ArrayList arrayList2 = (ArrayList) k7dVar2.b;
                ArrayList arrayList3 = (ArrayList) k7dVar2.c;
                z4 = false;
                k5 a = k5.a(i2);
                li7 s1 = li7.s1(i2);
                imageReceiver = imageReceiver5;
                qh7[] qh7VarArr = s1.N;
                if (s1.o4 && djc.h(a.a).p()) {
                    ArrayList arrayList4 = s1.I0;
                    if (i24 == 7) {
                        qh7Var = qh7VarArr[0];
                        i16 = 8;
                    } else {
                        i16 = 8;
                        qh7Var = i24 == 8 ? qh7VarArr[z2] : null;
                    }
                    arrayList2.clear();
                    z3 = W;
                    if (i24 == 0 || i24 == 7 || i24 == i16) {
                        int i25 = 0;
                        while (i25 < arrayList4.size()) {
                            qh7 qh7Var5 = (qh7) arrayList4.get(i25);
                            if (qh7Var5 != null) {
                                qh7Var2 = qh7Var;
                                i17 = i25;
                                if (qh7Var5 != qh7Var2 && qh7Var5.m >= 0 && qh7Var5.a(a, j3)) {
                                    arrayList2.add(qh7Var5);
                                }
                            } else {
                                i17 = i25;
                                qh7Var2 = qh7Var;
                            }
                            i25 = i17 + 1;
                            qh7Var = qh7Var2;
                        }
                    }
                    int i26 = 0;
                    z12 = false;
                    while (i26 < arrayList3.size()) {
                        yh3 yh3Var2 = (yh3) arrayList3.get(i26);
                        int i27 = 0;
                        while (true) {
                            if (i27 >= arrayList2.size()) {
                                qh7Var3 = null;
                                break;
                            }
                            if (((qh7) arrayList2.get(i27)).a == yh3Var2.a) {
                                qh7Var3 = (qh7) arrayList2.get(i27);
                                break;
                            }
                            i27++;
                        }
                        if (qh7Var3 == null) {
                            arrayList3.remove(i26);
                            i26--;
                        } else {
                            if (qh7Var3.m != yh3Var2.b || ((str2 = qh7Var3.b) != null && yh3Var2.c != null && str2.length() != yh3Var2.c.i().length())) {
                                arrayList3.set(i26, yh3.b(xh3Var, qh7Var3));
                            }
                            i26++;
                        }
                        z12 = z2;
                        i26++;
                    }
                    for (int i28 = 0; i28 < arrayList2.size(); i28++) {
                        qh7 qh7Var6 = (qh7) arrayList2.get(i28);
                        int i29 = 0;
                        while (true) {
                            if (i29 >= arrayList3.size()) {
                                yh3Var = null;
                                break;
                            }
                            if (((yh3) arrayList3.get(i29)).a == qh7Var6.a) {
                                yh3Var = (yh3) arrayList3.get(i29);
                                break;
                            }
                            i29++;
                        }
                        if (yh3Var == null) {
                            arrayList3.add(i28, yh3.b(xh3Var, qh7Var6));
                            z12 = z2;
                        }
                    }
                    arrayList2.clear();
                } else {
                    z3 = W;
                    boolean isEmpty2 = arrayList3.isEmpty();
                    arrayList3.clear();
                    z12 = !isEmpty2;
                }
                if (z12) {
                    z5 = isEmpty != ((ArrayList) this.t0.c).isEmpty() ? z2 : false;
                    z7 = z5;
                    z6 = z2;
                    if (i == 0) {
                        TLRPC.User user2 = this.f2;
                        if (user2 != null && !li7.K2(user2) && !this.f2.bot && (i & 4) != 0) {
                            this.f2 = li7.s1(i2).X1(Long.valueOf(this.f2.id));
                            if (this.B0 != X()) {
                                z6 = z2;
                            }
                        }
                        int i30 = li7.w5;
                        if ((524288 & i) != 0) {
                            TLRPC.User user3 = this.f2;
                            nm nmVar = this.n4;
                            if (user3 != null) {
                                TLRPC.User X1 = li7.s1(i2).X1(Long.valueOf(this.f2.id));
                                this.f2 = X1;
                                if (X1 == null || fi3.f(X1.emoji_status) == 0) {
                                    this.D2 = true;
                                    nmVar.g(ss8.d().e, z);
                                    nmVar.m(z4, z);
                                } else {
                                    this.D2 = z2;
                                    nmVar.j(fi3.f(this.f2.emoji_status), z);
                                    nmVar.m(fi3.A(this.f2.emoji_status), z);
                                }
                                j2 = fi3.c(this.f2);
                                z11 = true;
                            } else {
                                z11 = z6;
                                j2 = 0;
                            }
                            if (this.g2 != null) {
                                TLRPC.Chat M03 = li7.s1(i2).M0(Long.valueOf(this.g2.id));
                                this.g2 = M03;
                                if (M03 == null || fi3.f(M03.emoji_status) == 0) {
                                    this.D2 = true;
                                    nmVar.g(ss8.d().e, z);
                                    nmVar.m(false, z);
                                } else {
                                    this.D2 = true;
                                    nmVar.j(fi3.f(this.g2.emoji_status), z);
                                    nmVar.m(fi3.A(this.g2.emoji_status), z);
                                }
                                j2 = fi3.c(this.g2);
                                z11 = true;
                            }
                            z10 = this.k4;
                            nm nmVar2 = this.o4;
                            if (j2 != 0) {
                                z10 = !z10;
                                nmVar2.j(j2, z);
                            } else {
                                nmVar2.g(null, z);
                            }
                            z6 = z11;
                        } else {
                            z10 = false;
                        }
                        if ((this.N0 || this.P) && (i & 64) != 0) {
                            CharSequence C1 = li7.s1(i2).C1(this.H0, getTopicId(), true);
                            CharSequence charSequence = this.i2;
                            if (charSequence == null ? C1 != null : !(C1 != null && charSequence.equals(C1))) {
                                z10 = true;
                            }
                        }
                        if (!z10 && (32768 & i) != 0 && (ca7Var5 = this.f1) != null && ca7Var5.v != this.i1) {
                            z10 = true;
                        }
                        if (!z10 && (i & TLObject.FLAG_13) != 0 && this.g2 != null) {
                            TLRPC.Chat M04 = li7.s1(i2).M0(Long.valueOf(this.g2.id));
                            if ((M04 != null && M04.call_active && M04.call_not_empty) != this.v2) {
                                z10 = true;
                            }
                        }
                        if (!z10 && (i & 2) != 0) {
                            TLRPC.Chat chat2 = this.g2;
                            if (chat2 == null) {
                                i5 = i2;
                            } else if (chat2.monoforum) {
                                i5 = i2;
                            }
                            wh3 wh3Var = this.N4;
                            if (wh3Var != null && (hashMap = wh3Var.f) != null && !hashMap.isEmpty()) {
                                for (Map.Entry entry : wh3Var.f.entrySet()) {
                                    ((od0) entry.getValue()).c(((Long) entry.getKey()).longValue());
                                }
                            }
                            z10 = true;
                            if (!z10 && (i & 1) != 0 && this.g2 == null) {
                                z10 = true;
                            }
                            if (!z10 && (i & 8) != 0 && this.f2 == null) {
                                z10 = true;
                            }
                            if (!z10 && (i & 16) != 0 && this.f2 == null) {
                                z10 = true;
                            }
                            if (!z10) {
                                ca7 ca7Var9 = this.f1;
                                if (ca7Var9 != null && this.X0 != ca7Var9.F4()) {
                                    this.X0 = this.f1.F4();
                                    z10 = true;
                                }
                                if (this.N0) {
                                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) li7.s1(i5).T.f(this.H0);
                                    TLRPC.Chat M05 = dialog2 == null ? null : li7.s1(i5).M0(Long.valueOf(-dialog2.id));
                                    if (M05 == null || !(M05.forum || (M05.monoforum && ve2.A(i5, M05, 24)))) {
                                        if (dialog2 instanceof TLRPC.TL_dialogFolder) {
                                            i12 = zk7.a0(i5).M;
                                            z8 = z5;
                                        } else if (dialog2 instanceof TLRPC.TL_dialogCommunity) {
                                            ag6 Q02 = li7.s1(i5).Q0(-dialog2.id);
                                            int i31 = Q02.a;
                                            int i32 = Q02.b;
                                            int i33 = Q02.c;
                                            z8 = z5;
                                            int i34 = Q02.d;
                                            this.e1 = Q02.e;
                                            i12 = i31;
                                            i15 = i32;
                                            i14 = i33;
                                            i13 = i34;
                                        } else {
                                            z8 = z5;
                                            if (dialog2 != null) {
                                                int i35 = dialog2.unread_count;
                                                int i36 = dialog2.unread_mentions_count;
                                                int i37 = dialog2.unread_reactions_count;
                                                i13 = dialog2.unread_poll_votes_count;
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
                                        li7.s1(i5).j4.h(M05.id);
                                        i12 = iArr[0];
                                        i15 = iArr[1];
                                        i14 = iArr[2];
                                        this.d1 = iArr[3] != 0;
                                        i13 = iArr[4];
                                        z8 = z5;
                                    }
                                    if (ve2.p0(M05)) {
                                        i15 = 0;
                                    }
                                    if (dialog2 != null && (this.S0 != i12 || this.T0 != dialog2.unread_mark || this.U0 != i15 || this.V0 != i14)) {
                                        this.S0 = i12;
                                        this.U0 = i15;
                                        this.T0 = dialog2.unread_mark;
                                        this.V0 = i14;
                                        this.W0 = i13;
                                        z10 = true;
                                    }
                                    if (!z10 && (i & TLObject.FLAG_12) != 0 && (ca7Var4 = this.f1) != null) {
                                        i10 = this.Y0;
                                        i11 = ca7Var4.k.send_state;
                                        if (i10 != i11) {
                                            this.Y0 = i11;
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
                                i10 = this.Y0;
                                i11 = ca7Var4.k.send_state;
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
                    this.f2 = null;
                    this.g2 = null;
                    this.h2 = null;
                    if (this.K0 != 0) {
                        li7 s12 = li7.s1(i5);
                        ArrayList arrayList5 = (ArrayList) s12.x.f(this.K0);
                        if (arrayList5 != null) {
                            int size = arrayList5.size();
                            for (int i38 = 0; i38 < size; i38++) {
                                ArrayList arrayList6 = (ArrayList) s12.U.f(((TLRPC.Dialog) arrayList5.get(i38)).id);
                                if (arrayList6 != null && !arrayList6.isEmpty()) {
                                    ca7Var3 = (ca7) arrayList6.get(0);
                                    break;
                                }
                            }
                        }
                        ca7Var3 = null;
                        this.f1 = ca7Var3;
                    }
                    i6 = this.J0;
                    if (i6 == 0) {
                        this.Z0 = false;
                        this.b1 = false;
                        am3 am3Var = this.D4;
                        if (am3Var == null || (o3 = am3Var.o3(i5, this.j1, i6, false)) == null || o3.isEmpty()) {
                            ca7Var2 = null;
                        } else {
                            int size2 = o3.size();
                            ca7Var2 = null;
                            for (int i39 = 0; i39 < size2; i39++) {
                                TLRPC.Dialog dialog3 = (TLRPC.Dialog) o3.get(i39);
                                vn6 vn6Var = li7.s1(i5).U;
                                if (vn6Var != null) {
                                    ArrayList arrayList7 = (ArrayList) vn6Var.f(dialog3.id);
                                    ca7 ca7Var10 = (arrayList7 == null || arrayList7.isEmpty()) ? null : (ca7) arrayList7.get(0);
                                    if (ca7Var10 != null && (ca7Var2 == null || ca7Var10.k.date > ca7Var2.k.date)) {
                                        ca7Var2 = ca7Var10;
                                    }
                                    if (dialog3.pinnedNum == 0 && ca7Var2 != null) {
                                        break;
                                    }
                                }
                            }
                        }
                        this.f1 = ca7Var2;
                        j = ca7Var2 != null ? ca7.B0(ca7Var2.k) : 0L;
                    } else {
                        this.b1 = false;
                        if (this.N != null) {
                            boolean p2 = li7.s1(i5).p2(this.H0, 0L, null);
                            boolean p22 = li7.s1(i5).p2(this.H0, this.N.id, null);
                            this.a1 = p22;
                            if (p2 == p22) {
                                this.Z0 = false;
                                this.b1 = false;
                            } else {
                                this.Z0 = p22;
                                this.b1 = !p22;
                            }
                        } else {
                            this.Z0 = this.N0 && li7.s1(i5).p2(this.H0, (long) getTopicId(), null);
                        }
                        j = this.H0;
                    }
                    if (j != 0) {
                        if (fi3.B(j)) {
                            TLRPC.EncryptedChat a1 = li7.s1(i5).a1(Integer.valueOf((int) (j & 4294967295L)));
                            this.h2 = a1;
                            if (a1 != null) {
                                this.f2 = li7.s1(i5).X1(Long.valueOf(this.h2.user_id));
                            }
                        } else if (fi3.D(j)) {
                            this.f2 = li7.s1(i5).X1(Long.valueOf(j));
                        } else {
                            TLRPC.Chat M06 = li7.s1(i5).M0(Long.valueOf(-j));
                            this.g2 = M06;
                            if (!this.N0 && M06 != null && M06.migrated_to != null && (M0 = li7.s1(i5).M0(Long.valueOf(this.g2.migrated_to.channel_id))) != null) {
                                this.g2 = M0;
                            }
                        }
                        if (this.u2 && this.f2 != null && this.f1.P3()) {
                            this.f2 = li7.s1(i5).X1(Long.valueOf(djc.h(i5).n));
                        }
                    }
                    this.E = this.O0 && ve2.Y(this.g2) && this.N0;
                    if (this.J0 == 0) {
                        jwb.u1.setCallback(this);
                        zc0 zc0Var3 = zc0Var;
                        i7 = 2;
                        zc0Var3.f(2);
                        imageReceiver2 = imageReceiver;
                        imageReceiver2.d0(null, null, zc0Var3, null, this.f2, 0);
                    } else {
                        zc0 zc0Var4 = zc0Var;
                        imageReceiver2 = imageReceiver;
                        i7 = 2;
                        if (!this.O || (ca7Var = this.f1) == null) {
                            TLRPC.User user4 = this.f2;
                            if (user4 != null) {
                                zc0Var4.q(user4);
                                if (rjc.B(this.f2)) {
                                    zc0Var4.f(12);
                                    imageReceiver2.d0(null, null, zc0Var4, null, this.f2, 0);
                                } else if (rjc.u(this.f2)) {
                                    zc0Var4.f(21);
                                    imageReceiver2.d0(null, null, zc0Var4, null, this.f2, 0);
                                } else if (rjc.D(this.f2) && this.r0 && !this.q0) {
                                    zc0Var4.f(22);
                                    imageReceiver2.d0(null, null, zc0Var4, null, this.f2, 0);
                                } else if (!rjc.D(this.f2) || this.u2 || this.q0) {
                                    imageReceiver2.V(this.f2, zc0Var4, null, true, 1, false);
                                } else {
                                    zc0Var4.f(1);
                                    imageReceiver2.d0(null, null, zc0Var4, null, this.f2, 0);
                                }
                            } else {
                                TLRPC.Chat chat3 = this.g2;
                                if (chat3 != null) {
                                    if (chat3.monoforum) {
                                        zr4.p(i5, chat3, zc0Var4, imageReceiver2);
                                        zc0Var4.p = 1.0f;
                                    } else {
                                        zc0Var4.p(chat3);
                                        imageReceiver2.U(chat3, zc0Var4, null);
                                    }
                                }
                            }
                        } else {
                            zc0Var4.o(ca7Var.c1());
                            imageReceiver2.U(this.f1.c1(), zc0Var4, null);
                        }
                    }
                    boolean z18 = z6;
                    if (z && (((i8 = i4) != this.S0 || z15 != this.T0) && (!this.N0 || System.currentTimeMillis() - this.B4 > 100))) {
                        valueAnimator = this.T3;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        float[] fArr = new float[i7];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                        this.T3 = ofFloat;
                        ofFloat.addUpdateListener(new nh3(this, (byte) 0));
                        this.T3.addListener(new qh3(this, (byte) 0));
                        if ((i8 != 0 || this.T0) && (this.T0 || !z15)) {
                            this.T3.setDuration(220L);
                            this.T3.setInterpolator(new OvershootInterpolator());
                        } else {
                            int i40 = this.S0;
                            ValueAnimator valueAnimator2 = this.T3;
                            if (i40 == 0) {
                                valueAnimator2.setDuration(150L);
                                this.T3.setInterpolator(r63.f);
                            } else {
                                valueAnimator2.setDuration(430L);
                                this.T3.setInterpolator(r63.f);
                            }
                        }
                        if (this.G3 || !this.L3 || this.X3 == null) {
                            i9 = i8;
                        } else {
                            String format = String.format("%d", Integer.valueOf(i8));
                            String format2 = String.format("%d", Integer.valueOf(this.S0));
                            if (format.length() == format2.length()) {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(format2);
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(format2);
                                int i41 = 0;
                                while (i41 < format.length()) {
                                    if (format.charAt(i41) == format2.charAt(i41)) {
                                        int i42 = i41 + 1;
                                        spannableStringBuilder.setSpan(new j03((byte) 1), i41, i42, 0);
                                        str = format2;
                                        spannableStringBuilder2.setSpan(new j03((byte) 1), i41, i42, 0);
                                    } else {
                                        str = format2;
                                        spannableStringBuilder3.setSpan(new j03((byte) 1), i41, i41 + 1, 0);
                                    }
                                    i41++;
                                    format2 = str;
                                }
                                i9 = i8;
                                int max = Math.max(am.M(8.0f), (int) Math.ceil(jwb.L0.measureText(format)));
                                TextPaint textPaint = jwb.L0;
                                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                                this.Y3 = new StaticLayout(spannableStringBuilder, textPaint, max, alignment, 1.0f, 0.0f, false);
                                this.Z3 = new StaticLayout(spannableStringBuilder3, jwb.L0, max, alignment, 1.0f, 0.0f, false);
                                this.a4 = new StaticLayout(spannableStringBuilder2, jwb.L0, max, alignment, 1.0f, 0.0f, false);
                            } else {
                                i9 = i8;
                                this.Y3 = this.X3;
                            }
                        }
                        this.P3 = this.O3;
                        this.Q3 = this.N3;
                        this.R3 = this.S0 <= i9;
                        this.T3.start();
                    }
                    this.S3.a(this.W0 == 0, z);
                    boolean z19 = this.V0 == 0;
                    if (z || z19 == z14) {
                        f = 0.0f;
                    } else {
                        ValueAnimator valueAnimator3 = this.U3;
                        if (valueAnimator3 != null) {
                            valueAnimator3.cancel();
                        }
                        f = 0.0f;
                        this.W3 = 0.0f;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.U3 = ofFloat2;
                        ofFloat2.addUpdateListener(new nh3(this, (byte) 1));
                        this.U3.addListener(new qh3(this, (byte) 1));
                        ValueAnimator valueAnimator4 = this.U3;
                        if (z19) {
                            valueAnimator4.setDuration(220L);
                            this.U3.setInterpolator(new OvershootInterpolator());
                        } else {
                            valueAnimator4.setDuration(150L);
                            this.U3.setInterpolator(r63.f);
                        }
                        this.U3.start();
                    }
                    z9 = V() && (chat = this.g2) != null && chat.monoforum;
                    this.y = z9;
                    if (!z9) {
                        M = 1;
                    } else if (this.E) {
                        M = am.M(12.0f);
                    } else {
                        TLRPC.Chat chat4 = this.g2;
                        M = ((chat4 == null || !chat4.forum || this.J0 != 0 || this.O) && (this.r0 || (user = this.f2) == null || !user.self || !li7.s1(i5).S3)) ? am.M(28.0f) : am.M(16.0f);
                    }
                    imageReceiver2.q0(M);
                    z13 = z18;
                }
            } else {
                z3 = W;
                z4 = false;
                i4 = i21;
                imageReceiver = imageReceiver5;
            }
            z5 = z4;
            z6 = z5;
            z7 = z6;
            if (i == 0) {
            }
            this.f2 = null;
            this.g2 = null;
            this.h2 = null;
            if (this.K0 != 0) {
            }
            i6 = this.J0;
            if (i6 == 0) {
            }
            if (j != 0) {
            }
            this.E = this.O0 && ve2.Y(this.g2) && this.N0;
            if (this.J0 == 0) {
            }
            boolean z182 = z6;
            if (z) {
                valueAnimator = this.T3;
                if (valueAnimator != null) {
                }
                float[] fArr2 = new float[i7];
                // fill-array-data instruction
                fArr2[0] = 0.0f;
                fArr2[1] = 1.0f;
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(fArr2);
                this.T3 = ofFloat3;
                ofFloat3.addUpdateListener(new nh3(this, (byte) 0));
                this.T3.addListener(new qh3(this, (byte) 0));
                if (i8 != 0) {
                }
                this.T3.setDuration(220L);
                this.T3.setInterpolator(new OvershootInterpolator());
                if (this.G3) {
                }
                i9 = i8;
                this.P3 = this.O3;
                this.Q3 = this.N3;
                this.R3 = this.S0 <= i9;
                this.T3.start();
            }
            this.S3.a(this.W0 == 0, z);
            if (this.V0 == 0) {
            }
            if (z) {
            }
            f = 0.0f;
            if (V()) {
            }
            this.y = z9;
            if (!z9) {
            }
            imageReceiver2.q0(M);
            z13 = z182;
        }
        if (!this.P && (getMeasuredWidth() != 0 || getMeasuredHeight() != 0)) {
            z8 = true;
        }
        if (!z13) {
            int i43 = this.u0.y;
            cfb.r(li7.s1(i5).O1(), getDialogId());
        }
        if (!z) {
            this.c1 = (this.Z0 || this.b1) ? 1.0f : f;
            ValueAnimator valueAnimator5 = this.T3;
            if (valueAnimator5 != null) {
                valueAnimator5.cancel();
            }
        }
        invalidate();
        if (W() != z3) {
            z7 = true;
        }
        if (z8) {
            if (this.w3) {
                x();
            } else {
                this.A0 = true;
            }
        }
        k0(z);
        return z7;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (ukb.x1) {
            return;
        }
        super.invalidate();
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        if (drawable == this.y1 || drawable == jwb.u1) {
            invalidate(drawable.getBounds());
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ed, code lost:
    
        if (us3.q(r33.F0).c(1, r4.size) == false) goto L44;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f0  */
    /* JADX WARN: Type inference failed for: r14v10, types: [java.util.ArrayList<org.telegram.tgnet.TLRPC$PhotoSize>] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [int] */
    /* JADX WARN: Type inference failed for: r8v25, types: [org.telegram.tgnet.TLRPC$Document] */
    /* JADX WARN: Type inference failed for: r8v28, types: [org.telegram.tgnet.TLRPC$Photo] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j0() {
        TLRPC.Message message;
        int i;
        ?? r14;
        boolean z;
        TLRPC.PhotoSize photoSize;
        TLRPC.PhotoSize S;
        TLRPC.PhotoSize photoSize2;
        TLRPC.PhotoSize x;
        boolean z2;
        int i2;
        TLRPC.PhotoSize photoSize3;
        ca7 ca7Var = this.f1;
        if (ca7Var != null) {
            String E1 = li7.s1(ca7Var.K1).E1(this.f1.k.restriction_reason);
            ca7 ca7Var2 = this.f1;
            TLRPC.PhotoSize photoSize4 = null;
            int i3 = 3;
            boolean z3 = false;
            if (ca7Var2 != null && (message = ca7Var2.k) != null) {
                TLRPC.MessageMedia messageMedia = message.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
                    this.R1 = 0;
                    this.S1 = false;
                    TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) messageMedia;
                    int i4 = 0;
                    int i5 = 0;
                    while (i4 < tL_messageMediaPaidMedia.extended_media.size() && this.R1 < i3) {
                        TLRPC.MessageExtendedMedia messageExtendedMedia = tL_messageMediaPaidMedia.extended_media.get(i4);
                        boolean z4 = messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview;
                        boolean[] zArr = this.X1;
                        boolean[] zArr2 = this.W1;
                        ImageReceiver[] imageReceiverArr = this.V1;
                        if (z4) {
                            i = i5 + 1;
                            TLRPC.PhotoSize photoSize5 = ((TLRPC.TL_messageExtendedMediaPreview) messageExtendedMedia).thumb;
                            if (i5 < i3 && photoSize5 != null) {
                                this.S1 = z3;
                                int i6 = this.R1;
                                if (i6 < i3) {
                                    this.R1 = i6 + 1;
                                    zArr2[i5] = z3;
                                    zArr[i5] = true;
                                    imageReceiverArr[i5].Z(vs5.f(photoSize5, this.f1.k), "2_2_b", null, null, null, 0L, null, this.f1, 0);
                                    imageReceiverArr[i5].q0(am.M(2.0f));
                                    this.V = z3;
                                }
                            }
                        } else if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMedia) {
                            i = i5 + 1;
                            TLRPC.MessageMedia messageMedia2 = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia).media;
                            if (messageMedia2 instanceof TLRPC.TL_messageMediaPhoto) {
                                ?? r8 = messageMedia2.photo;
                                r14 = r8.sizes;
                                photoSize3 = r8;
                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaDocument) {
                                boolean K4 = ca7.K4(messageMedia2.document);
                                ?? r82 = messageMedia2.document;
                                z = K4;
                                r14 = r82.thumbs;
                                photoSize = r82;
                                S = gf4.S(r14);
                                if (S == null) {
                                    S = gf4.x(r14, 40, z3, photoSize4, z3);
                                }
                                photoSize2 = S;
                                x = gf4.x(r14, am.a1(z3), z3, photoSize4, true);
                                if (photoSize2 == x) {
                                    x = photoSize4;
                                }
                                if (x == null) {
                                    z2 = z3;
                                    i2 = i5;
                                } else {
                                    z2 = z3;
                                    i2 = i5;
                                }
                                x = photoSize2;
                                if (photoSize2 != null) {
                                    this.S1 = (this.S1 || z) ? true : z2;
                                    int i7 = this.R1;
                                    if (i7 < 3) {
                                        this.R1 = i7 + 1;
                                        zArr2[i2] = z;
                                        zArr[i2] = z2;
                                        imageReceiverArr[i2].Z(vs5.f(x, photoSize), "20_20", vs5.f(photoSize2, photoSize), "20_20", null, (long) ((z || x == null) ? z2 : x.size), null, this.f1, 0);
                                        imageReceiverArr[i2].q0(am.M(2.0f));
                                        this.V = z2;
                                    }
                                }
                            } else {
                                TLRPC.PhotoSize photoSize6 = photoSize4;
                                r14 = photoSize6;
                                photoSize3 = photoSize6;
                            }
                            z = z3;
                            photoSize = photoSize3;
                            S = gf4.S(r14);
                            if (S == null) {
                            }
                            photoSize2 = S;
                            x = gf4.x(r14, am.a1(z3), z3, photoSize4, true);
                            if (photoSize2 == x) {
                            }
                            if (x == null) {
                            }
                            x = photoSize2;
                            if (photoSize2 != null) {
                            }
                        } else {
                            i4++;
                            photoSize4 = null;
                            i3 = 3;
                            z3 = false;
                        }
                        i5 = i;
                        i4++;
                        photoSize4 = null;
                        i3 = 3;
                        z3 = false;
                    }
                    return;
                }
            }
            ArrayList arrayList = this.g1;
            if (arrayList != null && arrayList.size() > 1 && TextUtils.isEmpty(E1) && this.J0 == 0 && this.h2 == null) {
                this.R1 = 0;
                this.S1 = false;
                Collections.sort(this.g1, Comparator$-CC.comparingInt(new gn((byte) 3)));
                for (int i8 = 0; i8 < Math.min(3, this.g1.size()); i8++) {
                    ca7 ca7Var3 = (ca7) this.g1.get(i8);
                    if (ca7Var3 != null && !ca7Var3.o5() && (ca7.S3(ca7Var3.k) || ca7Var3.M3() || ca7.L4(ca7Var3.k) || ca7Var3.h4() || ca7Var3.y4())) {
                        String str = ca7Var3.Z4() ? ca7Var3.k.media.webpage.type : null;
                        if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && (str == null || !str.startsWith("telegram_"))) {
                            g0(i8, ca7Var3);
                        }
                    }
                }
                return;
            }
            ca7 ca7Var4 = this.f1;
            if (ca7Var4 == null || this.J0 != 0) {
                return;
            }
            this.R1 = 0;
            this.S1 = false;
            if (ca7Var4.o5()) {
                return;
            }
            if (ca7.S3(this.f1.k) || this.f1.M3() || ca7.L4(this.f1.k) || this.f1.h4() || this.f1.y4()) {
                String str2 = this.f1.Z4() ? this.f1.k.media.webpage.type : null;
                if ("app".equals(str2) || "profile".equals(str2) || "article".equals(str2)) {
                    return;
                }
                if (str2 == null || !str2.startsWith("telegram_")) {
                    g0(0, this.f1);
                }
            }
        }
    }

    public final void k0(boolean z) {
        TL_account.RequirementToContact P2 = (this.Z4 == null || this.f2 == null) ? null : li7.s1(this.F0).P2(this.f2.id);
        boolean z2 = P2 instanceof TL_account.requirementToContactPremium;
        if (this.n2 == z2 && this.p2 == fi3.j(P2)) {
            return;
        }
        this.n2 = z2;
        this.p2 = fi3.j(P2);
        if (!z) {
            this.m2.f(this.n2, true);
            this.o2.f(this.p2 > 0, true);
        }
        invalidate();
    }

    public final void l0() {
        if (this.R1 > 0) {
            StaticLayout staticLayout = W() ? this.h3 : this.e3;
            int i = W() ? this.c3 : this.b3;
            if (staticLayout != null) {
                try {
                    CharSequence text = staticLayout.getText();
                    if (text instanceof Spanned) {
                        vh3[] vh3VarArr = (vh3[]) ((Spanned) text).getSpans(0, text.length(), vh3.class);
                        boolean[] zArr = this.U1;
                        if (vh3VarArr == null || vh3VarArr.length <= 0) {
                            for (int i2 = 0; i2 < 3; i2++) {
                                zArr[i2] = false;
                            }
                            return;
                        }
                        int spanStart = ((Spanned) text).getSpanStart(vh3VarArr[0]);
                        if (spanStart < 0) {
                            spanStart = 0;
                        }
                        int ceil = (int) Math.ceil(Math.min(staticLayout.getPrimaryHorizontal(spanStart), staticLayout.getPrimaryHorizontal(spanStart + 1)));
                        if (ceil != 0 && !this.x0 && !this.y0) {
                            ceil += am.M(3.0f);
                        }
                        for (int i3 = 0; i3 < this.R1; i3++) {
                            this.V1[i3].L0 = i + ceil + am.M((this.L4 + 2) * i3);
                            zArr[i3] = true;
                        }
                    }
                } catch (Exception e) {
                    lf4.g(e, true);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.Y1.I();
        int i = 0;
        while (true) {
            ImageReceiver[] imageReceiverArr = this.V1;
            if (i >= imageReceiverArr.length) {
                break;
            }
            imageReceiverArr[i].I();
            i++;
        }
        b0();
        this.m3 = an.update(0, this, this.m3, this.e3);
        this.n3 = an.update(0, this, this.n3, this.s3);
        this.o3 = an.update(0, this, this.o3, this.h3);
        this.p3 = an.update(0, this, this.p3, this.z2);
        nm nmVar = this.n4;
        if (nmVar != null) {
            nmVar.a();
        }
        nm nmVar2 = this.o4;
        if (nmVar2 != null) {
            nmVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.x1 = false;
        this.A1 = false;
        this.B1 = 0.0f;
        this.w3 = false;
        this.x3 = (getIsPinned() && this.y3) ? 1.0f : 0.0f;
        this.Y1.K();
        int i = 0;
        while (true) {
            ImageReceiver[] imageReceiverArr = this.V1;
            if (i >= imageReceiverArr.length) {
                break;
            }
            imageReceiverArr[i].K();
            i++;
        }
        z99 z99Var = this.y1;
        if (z99Var != null) {
            z99Var.stop();
            this.y1.P(true, 0.0f);
            this.y1.setCallback(null);
            this.y1 = null;
            this.z1 = false;
        }
        im3 im3Var = this.s4;
        if (im3Var != null) {
            im3Var.d.remove(Long.valueOf(this.H0));
        }
        nm nmVar = this.n4;
        if (nmVar != null) {
            nmVar.b();
        }
        nm nmVar2 = this.o4;
        if (nmVar2 != null) {
            nmVar2.b();
        }
        an.release(this, this.m3);
        an.release(this, this.n3);
        an.release(this, this.o3);
        an.release(this, this.p3);
        this.u0.g();
        this.c0 = null;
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
        int w0;
        int w02;
        int i;
        String L0;
        z99 z99Var;
        String str;
        z99 z99Var2;
        int i2;
        int i3;
        float f2;
        int i4;
        ewb ewbVar;
        boolean z2;
        vb vbVar;
        rh3 rh3Var;
        String str2;
        float f3;
        int i5;
        String str3;
        float f4;
        rh3 rh3Var2;
        float f5;
        rh3 rh3Var3;
        String str4;
        int ceil;
        int i6;
        StaticLayout staticLayout;
        float f6;
        boolean z3;
        z99 z99Var3;
        float f7;
        float f8;
        ewb ewbVar2;
        float f9;
        xh3 xh3Var;
        int i7;
        ewb ewbVar3;
        rh3 rh3Var4;
        vb vbVar2;
        ?? r12;
        float f10;
        int i8;
        boolean z4;
        int i9;
        boolean z5;
        ImageReceiver imageReceiver;
        boolean z6;
        ph3 ph3Var;
        xh3 xh3Var2;
        float f11;
        int i10;
        Canvas canvas2;
        boolean z7;
        float f12;
        boolean z8;
        boolean z9;
        TLRPC.TL_forumTopic tL_forumTopic;
        TLRPC.Chat chat;
        TLRPC.User user;
        dm0 dm0Var;
        TLRPC.TL_forumTopic tL_forumTopic2;
        g69 g69Var;
        uh3 uh3Var;
        float f13;
        float f14;
        int i11;
        int i12;
        float f15;
        int i13;
        boolean z10;
        uh3 uh3Var2;
        int i14;
        RectF rectF;
        ewb ewbVar4;
        uh3 uh3Var3;
        float f16;
        boolean z11;
        byte b;
        xh3 xh3Var3;
        boolean z12;
        float f17;
        k7d k7dVar;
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
        float A;
        StaticLayout staticLayout3;
        int i17;
        jab u0;
        float A2;
        int i18;
        sh3 sh3Var;
        am3 am3Var;
        sk3 sk3Var;
        TLRPC.TL_forumTopic tL_forumTopic3;
        g69 g69Var2;
        TLRPC.TL_forumTopic tL_forumTopic4;
        Canvas canvas3 = canvas;
        if ((this.H0 == 0 && this.G0 == null) || !this.z0) {
            return;
        }
        boolean z16 = this.f;
        vb vbVar3 = this.m4;
        if (z16 && ((this.J0 != 0 || (this.P && (tL_forumTopic4 = this.N) != null && tL_forumTopic4.id == 1)) && (g69Var2 = this.e2) != null && g69Var2.C == 0.0f && this.w1 == 0.0f)) {
            canvas3.save();
            canvas3.translate(0.0f, (-this.E3) - this.h);
            canvas3.clipRect(0.0f, (1.0f - this.e2.J) * getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
            this.e2.c(canvas3, false);
            canvas3.restore();
            vbVar3.setVisibility(4);
            return;
        }
        boolean z17 = z16 && (this.J0 != 0 || (this.P && (tL_forumTopic3 = this.N) != null && tL_forumTopic3.id == 1)) && this.e2 != null && this.w1 == 0.0f && (am3Var = this.D4) != null && am3Var.y3() && ((sk3Var = am3Var.H3) == null || !sk3Var.c());
        g69 g69Var3 = this.e2;
        float f20 = g69Var3 != null ? g69Var3.J : 1.0f;
        if (z17) {
            canvas3.save();
            canvas3.clipRect(0.0f, (1.0f - f20) * getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        }
        if (this.t1 != 0.0f && Build.VERSION.SDK_INT != 24) {
            canvas3.save();
            canvas3.clipRect(0.0f, this.u1 * this.t1, getMeasuredWidth(), getMeasuredHeight() - ((int) (this.v1 * this.t1)));
        }
        float f21 = this.w1;
        rh3 rh3Var5 = this.d2;
        ewb ewbVar5 = this.J4;
        if (f21 == 0.0f && this.o1 == 0.0f) {
            z99 z99Var4 = this.y1;
            if (z99Var4 != null) {
                z99Var4.stop();
                this.y1.P(true, 0.0f);
                this.y1.setCallback(null);
                this.y1 = null;
                this.z1 = false;
            }
            f = 1.0f;
            ewbVar = ewbVar5;
            z2 = z16;
            vbVar = vbVar3;
            f6 = 2.0f;
            rh3Var3 = rh3Var5;
        } else {
            canvas3.save();
            canvas3.translate(0.0f, -this.E3);
            if (this.L1) {
                w0 = jwb.w0(this.M1, ewbVar5);
                w02 = jwb.w0(this.N1, ewbVar5);
                String str5 = this.O1;
                f = 1.0f;
                i = this.P1;
                L0 = jh6.M0(i, str5);
                z = false;
                z99Var = this.Q1;
                this.y1 = z99Var;
            } else {
                f = 1.0f;
                z = false;
                if (this.J0 != 0) {
                    if (this.m1) {
                        w0 = jwb.w0(jwb.d9, ewbVar5);
                        w02 = jwb.w0(jwb.c9, ewbVar5);
                        i = 2131743457;
                        L0 = jh6.L0(2131743457);
                        z99Var = jwb.y1;
                        this.y1 = z99Var;
                    } else {
                        w0 = jwb.w0(jwb.c9, ewbVar5);
                        w02 = jwb.w0(jwb.d9, ewbVar5);
                        i = 2131749046;
                        L0 = jh6.L0(2131749046);
                        z99Var = jwb.x1;
                        this.y1 = z99Var;
                    }
                } else if (this.P2) {
                    w0 = jwb.w0(jwb.c9, ewbVar5);
                    w02 = jwb.w0(jwb.d9, ewbVar5);
                    i = 2131746257;
                    L0 = jh6.L0(2131746257);
                    z99Var = jwb.z1;
                    this.y1 = z99Var;
                } else if (this.k1 == 0) {
                    w0 = jwb.w0(jwb.c9, ewbVar5);
                    w02 = jwb.w0(jwb.d9, ewbVar5);
                    if (ve2.Y(this.g2)) {
                        String L02 = jh6.L0(2131743876);
                        w0 = jwb.w0(jwb.Y5, ewbVar5);
                        z99 z99Var5 = jwb.K1;
                        this.y1 = z99Var5;
                        str = L02;
                        z99Var2 = z99Var5;
                        i2 = 2131743876;
                        i3 = w0;
                        if (this.w || (z99Var3 = this.r) == null) {
                            this.r = z99Var2;
                            this.s = i2;
                        } else {
                            this.y1 = z99Var3;
                            i2 = this.s;
                        }
                        if (!this.z1 && Math.abs(this.w1) > am.M(43.0f)) {
                            this.z1 = true;
                            this.y1.P(true, 0.0f);
                            this.y1.setCallback(this);
                            this.y1.start();
                        }
                        float measuredWidth = getMeasuredWidth() + this.w1;
                        if (this.B1 >= f) {
                            jwb.u0.setColor(w0);
                            ewbVar = ewbVar5;
                            z2 = z16;
                            vbVar = vbVar3;
                            rh3Var = rh3Var5;
                            str2 = "Arrow";
                            f2 = 0.0f;
                            f3 = measuredWidth;
                            i4 = i2;
                            canvas3.drawRect(measuredWidth - am.M(8.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight(), jwb.u0);
                            if (this.B1 == 0.0f) {
                                if (jwb.A1) {
                                    jwb.v1.M(jwb.G0(jwb.c9), str2);
                                    jwb.A1 = z;
                                }
                                if (jwb.B1) {
                                    z99 z99Var6 = jwb.z1;
                                    z99Var6.a0 = true;
                                    int i19 = jwb.c9;
                                    z99Var6.M(jwb.G0(i19), "Line 1");
                                    jwb.z1.M(jwb.G0(i19), "Line 2");
                                    jwb.z1.M(jwb.G0(i19), "Line 3");
                                    jwb.z1.j();
                                    jwb.B1 = z;
                                }
                            }
                        } else {
                            f2 = 0.0f;
                            i4 = i2;
                            ewbVar = ewbVar5;
                            z2 = z16;
                            vbVar = vbVar3;
                            rh3Var = rh3Var5;
                            str2 = "Arrow";
                            f3 = measuredWidth;
                        }
                        int measuredWidth2 = (getMeasuredWidth() - am.M(43.0f)) - (this.y1.getIntrinsicWidth() / 2);
                        int E = zr8.E(52.0f, getMeasuredHeight(), 2);
                        int intrinsicWidth = (this.y1.getIntrinsicWidth() / 2) + measuredWidth2;
                        int intrinsicHeight = (this.y1.getIntrinsicHeight() / 2) + E;
                        if (this.B1 <= f2) {
                            canvas3.save();
                            i5 = i4;
                            str3 = str;
                            f4 = f3;
                            canvas3.clipRect(f3 - am.M(8.0f), f2, getMeasuredWidth(), getMeasuredHeight());
                            jwb.u0.setColor(i3);
                            rh3Var2 = rh3Var;
                            canvas3.drawCircle(intrinsicWidth, intrinsicHeight, am.G.getInterpolation(this.B1) * ((float) Math.sqrt(((intrinsicHeight - getMeasuredHeight()) * (intrinsicHeight - getMeasuredHeight())) + (intrinsicWidth * intrinsicWidth))), jwb.u0);
                            canvas3.restore();
                            if (jwb.A1) {
                                z3 = true;
                            } else {
                                jwb.v1.M(jwb.G0(jwb.d9), str2);
                                z3 = true;
                                jwb.A1 = true;
                            }
                            if (!jwb.B1) {
                                z99 z99Var7 = jwb.z1;
                                z99Var7.a0 = z3;
                                int i20 = jwb.d9;
                                z99Var7.M(jwb.G0(i20), "Line 1");
                                jwb.z1.M(jwb.G0(i20), "Line 2");
                                jwb.z1.M(jwb.G0(i20), "Line 3");
                                jwb.z1.j();
                                jwb.B1 = true;
                            }
                        } else {
                            i5 = i4;
                            str3 = str;
                            f4 = f3;
                            rh3Var2 = rh3Var;
                        }
                        canvas3.save();
                        canvas3.translate(measuredWidth2, E);
                        f5 = this.C1;
                        if (f5 != 0.0f || f5 == f) {
                            rh3Var3 = rh3Var2;
                        } else {
                            rh3Var3 = rh3Var2;
                            float interpolation = rh3Var3.getInterpolation(f5) + f;
                            canvas3.scale(interpolation, interpolation, this.y1.getIntrinsicWidth() / 2, this.y1.getIntrinsicHeight() / 2);
                        }
                        boolean z18 = z;
                        rg0.s(z18 ? 1 : 0, z18 ? 1 : 0, this.y1);
                        this.y1.draw(canvas3);
                        canvas3.restore();
                        canvas3.clipRect(f4, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        str4 = str3;
                        ceil = (int) Math.ceil(jwb.L0.measureText(str4));
                        i6 = i5;
                        if (this.F4 == i6 || this.G4 != getMeasuredWidth()) {
                            this.F4 = i6;
                            this.G4 = getMeasuredWidth();
                            TextPaint textPaint = jwb.M0;
                            int min = Math.min(am.M(80.0f), ceil);
                            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                            staticLayout = new StaticLayout(str4, textPaint, min, alignment, 1.0f, 0.0f, false);
                            this.E4 = staticLayout;
                            if (staticLayout.getLineCount() > 1) {
                                this.E4 = new StaticLayout(str4, jwb.N0, Math.min(am.M(82.0f), ceil), alignment, 1.0f, 0.0f, false);
                            }
                        }
                        if (this.E4 == null) {
                            canvas3.save();
                            f6 = 2.0f;
                            canvas3.translate((getMeasuredWidth() - am.M(43.0f)) - (this.E4.getWidth() / 2.0f), am.M(36.0f) + E + (this.E4.getLineCount() > 1 ? -am.M(4.0f) : 0.0f));
                            this.E4.draw(canvas3);
                            canvas3.restore();
                        } else {
                            f6 = 2.0f;
                        }
                        canvas3.restore();
                    } else {
                        int i21 = this.F0;
                        if (uma.m(i21) == 3) {
                            if (this.Z0) {
                                i = 2131743875;
                                L0 = jh6.L0(2131743875);
                                z99Var = jwb.I1;
                                this.y1 = z99Var;
                            } else {
                                i = 2131743893;
                                L0 = jh6.L0(2131743893);
                                z99Var = jwb.H1;
                                this.y1 = z99Var;
                            }
                        } else if (uma.m(i21) == 4) {
                            i = 2131743896;
                            L0 = jh6.L0(2131743896);
                            w0 = jwb.w0(jwb.Y5, ewbVar5);
                            z99Var = jwb.J1;
                            this.y1 = z99Var;
                        } else if (uma.m(i21) == 1) {
                            if (this.S0 > 0 || this.T0) {
                                i = 2131743895;
                                L0 = jh6.L0(2131743895);
                                z99Var = jwb.L1;
                                this.y1 = z99Var;
                            } else {
                                i = 2131743894;
                                L0 = jh6.L0(2131743894);
                                z99Var = jwb.M1;
                                this.y1 = z99Var;
                            }
                        } else if (uma.m(i21) != 0) {
                            i = 2131754157;
                            L0 = jh6.L0(2131754157);
                            z99Var = jwb.v1;
                            this.y1 = z99Var;
                        } else if (getIsPinned()) {
                            i = 2131743874;
                            L0 = jh6.L0(2131743874);
                            z99Var = jwb.O1;
                            this.y1 = z99Var;
                        } else {
                            i = 2131743892;
                            L0 = jh6.L0(2131743892);
                            z99Var = jwb.N1;
                            this.y1 = z99Var;
                        }
                    }
                } else {
                    w0 = jwb.w0(jwb.d9, ewbVar5);
                    w02 = jwb.w0(jwb.c9, ewbVar5);
                    i = 2131743489;
                    L0 = jh6.L0(2131743489);
                    z99Var = jwb.w1;
                    this.y1 = z99Var;
                }
            }
            int i22 = i;
            i3 = w02;
            i2 = i22;
            z99 z99Var8 = z99Var;
            str = L0;
            z99Var2 = z99Var8;
            if (this.w) {
            }
            this.r = z99Var2;
            this.s = i2;
            if (!this.z1) {
                this.z1 = true;
                this.y1.P(true, 0.0f);
                this.y1.setCallback(this);
                this.y1.start();
            }
            float measuredWidth3 = getMeasuredWidth() + this.w1;
            if (this.B1 >= f) {
            }
            int measuredWidth22 = (getMeasuredWidth() - am.M(43.0f)) - (this.y1.getIntrinsicWidth() / 2);
            int E2 = zr8.E(52.0f, getMeasuredHeight(), 2);
            int intrinsicWidth2 = (this.y1.getIntrinsicWidth() / 2) + measuredWidth22;
            int intrinsicHeight2 = (this.y1.getIntrinsicHeight() / 2) + E2;
            if (this.B1 <= f2) {
            }
            canvas3.save();
            canvas3.translate(measuredWidth22, E2);
            f5 = this.C1;
            if (f5 != 0.0f) {
            }
            rh3Var3 = rh3Var2;
            boolean z182 = z;
            rg0.s(z182 ? 1 : 0, z182 ? 1 : 0, this.y1);
            this.y1.draw(canvas3);
            canvas3.restore();
            canvas3.clipRect(f4, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            str4 = str3;
            ceil = (int) Math.ceil(jwb.L0.measureText(str4));
            i6 = i5;
            if (this.F4 == i6) {
            }
            this.F4 = i6;
            this.G4 = getMeasuredWidth();
            TextPaint textPaint2 = jwb.M0;
            int min2 = Math.min(am.M(80.0f), ceil);
            Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
            staticLayout = new StaticLayout(str4, textPaint2, min2, alignment2, 1.0f, 0.0f, false);
            this.E4 = staticLayout;
            if (staticLayout.getLineCount() > 1) {
            }
            if (this.E4 == null) {
            }
            canvas3.restore();
        }
        if (this.w1 != 0.0f) {
            canvas3.save();
            canvas3.translate(this.w1, 0.0f);
            f7 = 0.0f + this.w1;
        } else {
            f7 = 0.0f;
        }
        float M2 = am.M(8.0f) * this.o1;
        boolean z19 = this.q4;
        RectF rectF2 = this.r4;
        if (z19) {
            f8 = 0.0f;
            rectF2.set(0.0f, 0.0f, getMeasuredWidth(), am.X1(this.i0, getMeasuredHeight(), getCollapsedHeight()));
            rectF2.offset(0.0f, (-this.E3) + this.C0);
            canvas3.drawRoundRect(rectF2, M2, M2, jwb.t0);
        } else {
            f8 = 0.0f;
        }
        canvas3.save();
        canvas3.translate(f8, (-this.h) * this.i0);
        if (this.J0 == 0 || (uma.l1 && this.D1 == f8)) {
            ewbVar2 = ewbVar;
            if (getIsPinned() || this.z3) {
                jwb.u0.setColor(jwb.w0(jwb.s9, ewbVar2));
                jwb.u0.setAlpha((int) ((1.0f - this.i0) * r3.getAlpha()));
            }
        } else {
            ewbVar2 = ewbVar;
            float f22 = f;
            jwb.u0.setColor(am.T0(this.D1, f22, 0, jwb.w0(jwb.s9, ewbVar2)));
            jwb.u0.setAlpha((int) ((f22 - this.i0) * r3.getAlpha()));
        }
        canvas3.restore();
        uh3 uh3Var4 = this.I4;
        uh3Var4.b();
        if (this.C0 != 0.0f) {
            canvas3.save();
            canvas3.translate(0.0f, this.C0);
            f9 = this.C0 + 0.0f;
        } else {
            f9 = 0.0f;
        }
        float f23 = this.i0;
        if (f23 != 1.0f) {
            int i23 = -1;
            if (f23 != 0.0f) {
                float i24 = Utilities.i(f23 / 0.4f, 1.0f, 0.0f);
                if (uma.o() >= 2) {
                    uh3Var = uh3Var4;
                    f14 = 1.0f;
                    f13 = f6;
                    i12 = -1;
                    i23 = canvas3.saveLayerAlpha(xz6.B(1.0f, i24, am.M(8.0f), am.M(eu9.getRightPaddingSize() + 1)), 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) ((1.0f - this.i0) * 255.0f), 31);
                    i11 = 1;
                } else {
                    uh3Var = uh3Var4;
                    f13 = f6;
                    i12 = -1;
                    f14 = 1.0f;
                    int save = canvas3.save();
                    i11 = 1;
                    canvas3.clipRect(xz6.B(1.0f, i24, am.M(8.0f), am.M(eu9.getRightPaddingSize() + 1)), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    i23 = save;
                }
                canvas3.translate((-(getMeasuredWidth() - am.M(74.0f))) * 0.7f * this.i0, 0.0f);
                f7 += (-(getMeasuredWidth() - am.M(74.0f))) * 0.7f * this.i0;
            } else {
                uh3Var = uh3Var4;
                f13 = f6;
                f14 = 1.0f;
                i11 = 1;
                i12 = -1;
            }
            float f24 = f7;
            if (this.w1 != 0.0f || this.o1 != 0.0f) {
                canvas3.save();
                jwb.u0.setColor(jwb.w0(jwb.d6, ewbVar2));
                rectF2.set(getMeasuredWidth() - am.M(64.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rectF2.offset(0.0f, -this.E3);
                canvas3.drawRoundRect(rectF2, M2, M2, jwb.u0);
                if (this.q4) {
                    canvas3.drawRoundRect(rectF2, M2, M2, jwb.t0);
                }
                if (this.J0 != 0 && (!uma.l1 || this.D1 != 0.0f)) {
                    jwb.u0.setColor(am.T0(this.D1, f14, 0, jwb.w0(jwb.s9, ewbVar2)));
                    jwb.u0.setAlpha((int) ((f14 - this.i0) * r0.getAlpha()));
                } else if (getIsPinned() || this.z3) {
                    jwb.u0.setColor(jwb.w0(jwb.s9, ewbVar2));
                    jwb.u0.setAlpha((int) ((f14 - this.i0) * r0.getAlpha()));
                }
                canvas3.restore();
            }
            float f25 = this.w1;
            float f26 = this.o1;
            if (f25 != 0.0f) {
                if (f26 < f14) {
                    float f27 = f26 + 0.10666667f;
                    this.o1 = f27;
                    if (f27 > f14) {
                        this.o1 = f14;
                    }
                    i9 = i11;
                }
                i9 = 0;
            } else {
                if (f26 > 0.0f) {
                    float f28 = f26 - 0.10666667f;
                    this.o1 = f28;
                    if (f28 < 0.0f) {
                        this.o1 = 0.0f;
                    }
                    i9 = i11;
                }
                i9 = 0;
            }
            if (this.G2) {
                rg0.s(this.J2, this.K2, jwb.Z0);
                jwb.Z0.draw(canvas3);
            }
            boolean z20 = this.r2;
            int M3 = am.M((z20 || uma.k1) ? 10.0f : 14.0f);
            if (((!z20 && !uma.k1) || W()) && S()) {
                M3 -= am.M(W() ? 8.0f : 9.0f);
            }
            if (this.z2 != null) {
                if (!this.D2 || this.A2) {
                    f15 = 24.0f;
                    i13 = i23;
                } else {
                    if (this.C2 && this.E2 == null) {
                        Paint paint = new Paint();
                        this.E2 = paint;
                        paint.setShader(new LinearGradient(0.0f, 0.0f, am.M(24.0f), 0.0f, new int[]{i12, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        this.E2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    } else if (this.F2 == null) {
                        Paint paint2 = new Paint();
                        this.F2 = paint2;
                        paint2.setShader(new LinearGradient(0.0f, 0.0f, am.M(24.0f), 0.0f, new int[]{0, i12}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        this.F2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    f15 = 24.0f;
                    i13 = i23;
                    canvas3.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ru7.d4, 31);
                    int i25 = this.x2;
                    canvas3.clipRect(i25, 0, this.y2 + i25, getMeasuredHeight());
                }
                if (this.J0 != 0) {
                    TextPaint textPaint3 = jwb.A0[this.E0 ? 1 : 0];
                    int w03 = jwb.w0(jwb.Y8, ewbVar2);
                    textPaint3.linkColor = w03;
                    textPaint3.setColor(w03);
                } else if (this.h2 != null || ((sh3Var = this.G0) != null && sh3Var.g == 2)) {
                    TextPaint textPaint4 = jwb.A0[this.E0 ? 1 : 0];
                    int w04 = jwb.w0(jwb.Z8, ewbVar2);
                    textPaint4.linkColor = w04;
                    textPaint4.setColor(w04);
                } else {
                    TextPaint textPaint5 = jwb.A0[this.E0 ? 1 : 0];
                    int w05 = jwb.w0(jwb.X8, ewbVar2);
                    textPaint5.linkColor = w05;
                    textPaint5.setColor(w05);
                }
                canvas3.save();
                canvas3.translate(this.x2 + this.B2, M3);
                this.z2.draw(canvas3);
                StaticLayout staticLayout4 = this.z2;
                z10 = z20;
                uh3Var2 = uh3Var;
                i14 = i11;
                an.drawAnimatedEmojis(canvas3, staticLayout4, this.p3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, Q(0, staticLayout4.getPaint().getColor()));
                canvas3.restore();
                if (this.D2 && !this.A2) {
                    canvas3.save();
                    boolean z21 = this.C2;
                    int i26 = this.x2;
                    if (z21) {
                        canvas3.translate(i26, 0.0f);
                        canvas3.drawRect(0.0f, 0.0f, am.M(f15), getMeasuredHeight(), this.E2);
                    } else {
                        canvas3.translate((i26 + this.y2) - am.M(f15), 0.0f);
                        canvas3.drawRect(0.0f, 0.0f, am.M(f15), getMeasuredHeight(), this.F2);
                    }
                    canvas3.restore();
                    canvas3.restore();
                }
            } else {
                f15 = 24.0f;
                i13 = i23;
                z10 = z20;
                uh3Var2 = uh3Var;
                i14 = i11;
            }
            if (this.N2 != null && this.J0 == 0) {
                canvas3.save();
                canvas3.translate(this.L2, this.M2);
                TextPaint timeTextPaint = getTimeTextPaint();
                if (getIsPinned()) {
                    canvas3.translate(am.M(20.0f), 0.0f);
                    float height = (this.N2.getHeight() / f13) - am.M(8.5f);
                    float f29 = -am.M(20.0f);
                    float M4 = am.M(6.0f) + this.N2.getWidth();
                    Drawable drawable = (!this.G3 || T()) ? jwb.k1 : jwb.l1;
                    int M5 = (int) (((am.M(17.0f) - drawable.getIntrinsicHeight()) / f13) + height);
                    int M6 = am.M(4.0f) + ((int) f29);
                    drawable.setBounds(M6, M5, drawable.getIntrinsicWidth() + M6, drawable.getIntrinsicHeight() + M5);
                    int alpha = timeTextPaint.getAlpha();
                    timeTextPaint.setAlpha(27);
                    canvas3.drawRoundRect(f29, height, M4, height + am.M(17.0f), am.M(8.5f), am.M(8.5f), timeTextPaint);
                    timeTextPaint.setAlpha(alpha);
                    drawable.draw(canvas3);
                }
                int color = this.N2.getPaint().getColor();
                int color2 = (timeTextPaint != jwb.H0 || ewbVar2 == null) ? timeTextPaint.getColor() : jwb.w0(jwb.q9, ewbVar2);
                int i27 = color != color2 ? i14 : 0;
                if (i27 != 0) {
                    this.N2.getPaint().setColor(color2);
                }
                this.N2.draw(canvas3);
                if (i27 != 0) {
                    this.N2.getPaint().setColor(color);
                }
                canvas3.restore();
            }
            if (J()) {
                jwb.a1.setBounds(this.O2, ((this.N2.getHeight() - jwb.a1.getIntrinsicHeight()) / 2) + this.M2, jwb.a1.getIntrinsicWidth() + this.O2, jwb.a1.getIntrinsicHeight() + ((this.N2.getHeight() - jwb.a1.getIntrinsicHeight()) / 2) + this.M2);
                jwb.a1.draw(canvas3);
            }
            if (this.s3 != null && !W()) {
                if (this.J0 != 0) {
                    TextPaint textPaint6 = jwb.F0;
                    int w06 = jwb.w0(jwb.n9, ewbVar2);
                    textPaint6.linkColor = w06;
                    textPaint6.setColor(w06);
                } else if (this.l2 != null) {
                    TextPaint textPaint7 = jwb.F0;
                    int w07 = jwb.w0(jwb.j9, ewbVar2);
                    textPaint7.linkColor = w07;
                    textPaint7.setColor(w07);
                } else {
                    TextPaint textPaint8 = jwb.F0;
                    int w08 = jwb.w0(jwb.m9, ewbVar2);
                    textPaint8.linkColor = w08;
                    textPaint8.setColor(w08);
                }
                canvas3.save();
                canvas3.translate(this.r3, this.q3);
                try {
                    this.s3.draw(canvas3);
                    StaticLayout staticLayout5 = this.s3;
                    an.drawAnimatedEmojis(canvas3, staticLayout5, this.n3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, Q(i14, staticLayout5.getPaint().getColor()));
                } catch (Exception e) {
                    lf4.f(e);
                }
                canvas3.restore();
            }
            if (this.e3 != null) {
                if (this.J0 == 0) {
                    TextPaint textPaint9 = jwb.E0[this.E0 ? 1 : 0];
                    int w09 = jwb.w0(jwb.g9, ewbVar2);
                    textPaint9.linkColor = w09;
                    textPaint9.setColor(w09);
                } else if (this.g2 != null) {
                    TextPaint textPaint10 = jwb.E0[this.E0 ? 1 : 0];
                    int w010 = jwb.w0(jwb.l9, ewbVar2);
                    textPaint10.linkColor = w010;
                    textPaint10.setColor(w010);
                } else {
                    TextPaint textPaint11 = jwb.E0[this.E0 ? 1 : 0];
                    int w011 = jwb.w0(jwb.h9, ewbVar2);
                    textPaint11.linkColor = w011;
                    textPaint11.setColor(w011);
                }
                float M7 = am.M(14.0f);
                uh3 uh3Var5 = uh3Var2;
                boolean z22 = uh3Var5.m;
                int i28 = this.a3;
                float f30 = uh3Var5.l;
                float f31 = z22 ? i28 - (f30 * M7) : i28 + (f30 * M7);
                if (((!z10 && !uma.k1) || W()) && S()) {
                    f31 -= am.M(W() ? 10.0f : 11.0f);
                }
                if (uh3Var5.l != 1.0f) {
                    canvas3.save();
                    canvas3.translate(this.b3, f31);
                    int alpha2 = this.e3.getPaint().getAlpha();
                    this.e3.getPaint().setAlpha((int) ((1.0f - uh3Var5.l) * alpha2));
                    ArrayList arrayList = this.j3;
                    if (arrayList.isEmpty()) {
                        f19 = M7;
                        rectF = rectF2;
                        ewbVar4 = ewbVar2;
                        rh3Var4 = rh3Var3;
                        uh3Var3 = uh3Var5;
                        i18 = alpha2;
                        f16 = 1.0f;
                        this.e3.draw(canvas3);
                        StaticLayout staticLayout6 = this.e3;
                        an.drawAnimatedEmojis(canvas3, staticLayout6, this.m3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, Q(2, staticLayout6.getPaint().getColor()));
                    } else {
                        try {
                            canvas3.save();
                            qxa.d(canvas3, arrayList);
                            this.e3.draw(canvas3);
                            try {
                                StaticLayout staticLayout7 = this.e3;
                                try {
                                    rh3Var4 = rh3Var3;
                                    i18 = alpha2;
                                    f19 = M7;
                                    ewbVar4 = ewbVar2;
                                    f16 = 1.0f;
                                    rectF = rectF2;
                                    uh3Var3 = uh3Var5;
                                } catch (Exception e2) {
                                    e = e2;
                                    f19 = M7;
                                    rectF = rectF2;
                                    ewbVar4 = ewbVar2;
                                    rh3Var4 = rh3Var3;
                                    uh3Var3 = uh3Var5;
                                    i18 = alpha2;
                                    f16 = 1.0f;
                                    lf4.f(e);
                                    this.e3.getPaint().setAlpha(i18);
                                    canvas3.restore();
                                    canvas3.save();
                                    boolean z23 = uh3Var3.m;
                                    int i29 = this.a3;
                                    float f32 = uh3Var3.l;
                                    if (!z23) {
                                    }
                                    if (!z10) {
                                        A -= am.M(W() ? 10.0f : 11.0f);
                                        canvas3.translate(this.d3, A);
                                        staticLayout3 = this.f3;
                                        if (staticLayout3 != null) {
                                            int alpha3 = staticLayout3.getPaint().getAlpha();
                                            this.f3.getPaint().setAlpha((int) (alpha3 * uh3Var3.l));
                                            this.f3.draw(canvas3);
                                            this.f3.getPaint().setAlpha(alpha3);
                                        }
                                        canvas3.restore();
                                        if (this.f3 != null) {
                                            canvas3.save();
                                            u0.b(vo2.o(jwb.v0(jwb.p9), (int) (Color.alpha(r4) * uh3Var3.l)));
                                            boolean z24 = uh3Var3.m;
                                            int i30 = this.a3;
                                            float f33 = uh3Var3.l;
                                            if (!z24) {
                                            }
                                            if (!z10) {
                                                A2 -= am.M(W() ? 10.0f : 11.0f);
                                                if (i17 != 1) {
                                                }
                                                canvas3.translate(this.C4, A2 + (i17 == 1 ? am.M(f16) : 0));
                                                u0.draw(canvas3);
                                                invalidate();
                                                canvas3.restore();
                                            }
                                            A2 -= am.M(W() ? 10.0f : 11.0f);
                                            if (i17 != 1) {
                                            }
                                            canvas3.translate(this.C4, A2 + (i17 == 1 ? am.M(f16) : 0));
                                            u0.draw(canvas3);
                                            invalidate();
                                            canvas3.restore();
                                        }
                                        if (this.h3 != null) {
                                        }
                                        if (this.J0 != 0) {
                                        }
                                        float f34 = 12.5f;
                                        if (xh3Var3.k4) {
                                        }
                                        ewbVar3 = ewbVar4;
                                        if (xh3Var3.b1) {
                                        }
                                        if (xh3Var3.j1 != 2) {
                                        }
                                        i7 = 17;
                                        if (xh3Var3.j4) {
                                        }
                                        z4 = z11 ? 1 : 0;
                                        if (!xh3Var3.y3) {
                                        }
                                        if (!jh6.a0) {
                                        }
                                        jwb.Y0.setAlpha((int) (xh3Var3.x3 * 255.0f));
                                        rg0.s(xh3Var3.D3, xh3Var3.C3, jwb.Y0);
                                        jwb.Y0.draw(canvas3);
                                        float f35 = xh3Var3.S3.e;
                                        if (xh3Var3.t3) {
                                        }
                                        xh3Var = xh3Var3;
                                        f10 = f16;
                                        if (xh3Var.H3) {
                                        }
                                        if (xh3Var.R1 > 0) {
                                        }
                                        k7dVar = xh3Var.t0;
                                        if (k7dVar != null) {
                                        }
                                        i15 = i13;
                                        r12 = z11;
                                        if (i15 != -1) {
                                        }
                                        z5 = xh3Var.b2;
                                        imageReceiver = xh3Var.Y1;
                                        if (z5) {
                                        }
                                        z6 = xh3Var.x;
                                        ph3Var = xh3Var.u0;
                                        if (z6) {
                                        }
                                        if (xh3Var.b2) {
                                        }
                                        if (imageReceiver.R0) {
                                        }
                                        if (xh3Var.i0 > 0.0f) {
                                        }
                                        xh3Var2 = xh3Var;
                                        if (xh3Var2.C0 != 0.0f) {
                                        }
                                        if (xh3Var2.w1 != 0.0f) {
                                        }
                                        if (z2) {
                                        }
                                        if (xh3Var2.s2) {
                                        }
                                        f11 = 0.0f;
                                        i10 = 1;
                                        if (xh3Var2.t1 != f11) {
                                        }
                                        canvas2 = canvas;
                                        if (z17) {
                                        }
                                        z7 = xh3Var2.y3;
                                        if (!z7) {
                                        }
                                        float f36 = xh3Var2.x3;
                                        if (z7) {
                                        }
                                    }
                                    A -= am.M(W() ? 10.0f : 11.0f);
                                    canvas3.translate(this.d3, A);
                                    staticLayout3 = this.f3;
                                    if (staticLayout3 != null) {
                                    }
                                    canvas3.restore();
                                    if (this.f3 != null) {
                                    }
                                    if (this.h3 != null) {
                                    }
                                    if (this.J0 != 0) {
                                    }
                                    float f342 = 12.5f;
                                    if (xh3Var3.k4) {
                                    }
                                    ewbVar3 = ewbVar4;
                                    if (xh3Var3.b1) {
                                    }
                                    if (xh3Var3.j1 != 2) {
                                    }
                                    i7 = 17;
                                    if (xh3Var3.j4) {
                                    }
                                    z4 = z11 ? 1 : 0;
                                    if (!xh3Var3.y3) {
                                    }
                                    if (!jh6.a0) {
                                    }
                                    jwb.Y0.setAlpha((int) (xh3Var3.x3 * 255.0f));
                                    rg0.s(xh3Var3.D3, xh3Var3.C3, jwb.Y0);
                                    jwb.Y0.draw(canvas3);
                                    float f352 = xh3Var3.S3.e;
                                    if (xh3Var3.t3) {
                                    }
                                    xh3Var = xh3Var3;
                                    f10 = f16;
                                    if (xh3Var.H3) {
                                    }
                                    if (xh3Var.R1 > 0) {
                                    }
                                    k7dVar = xh3Var.t0;
                                    if (k7dVar != null) {
                                    }
                                    i15 = i13;
                                    r12 = z11;
                                    if (i15 != -1) {
                                    }
                                    z5 = xh3Var.b2;
                                    imageReceiver = xh3Var.Y1;
                                    if (z5) {
                                    }
                                    z6 = xh3Var.x;
                                    ph3Var = xh3Var.u0;
                                    if (z6) {
                                    }
                                    if (xh3Var.b2) {
                                    }
                                    if (imageReceiver.R0) {
                                    }
                                    if (xh3Var.i0 > 0.0f) {
                                    }
                                    xh3Var2 = xh3Var;
                                    if (xh3Var2.C0 != 0.0f) {
                                    }
                                    if (xh3Var2.w1 != 0.0f) {
                                    }
                                    if (z2) {
                                    }
                                    if (xh3Var2.s2) {
                                    }
                                    f11 = 0.0f;
                                    i10 = 1;
                                    if (xh3Var2.t1 != f11) {
                                    }
                                    canvas2 = canvas;
                                    if (z17) {
                                    }
                                    z7 = xh3Var2.y3;
                                    if (!z7) {
                                    }
                                    float f362 = xh3Var2.x3;
                                    if (z7) {
                                    }
                                }
                                try {
                                    an.drawAnimatedEmojis(canvas3, staticLayout7, this.m3, -0.075f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, Q(2, staticLayout7.getPaint().getColor()));
                                    canvas3.restore();
                                    for (int i31 = 0; i31 < arrayList.size(); i31++) {
                                        qxa qxaVar = (qxa) arrayList.get(i31);
                                        qxaVar.h(this.e3.getPaint().getColor());
                                        qxaVar.draw(canvas3);
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    lf4.f(e);
                                    this.e3.getPaint().setAlpha(i18);
                                    canvas3.restore();
                                    canvas3.save();
                                    boolean z232 = uh3Var3.m;
                                    int i292 = this.a3;
                                    float f322 = uh3Var3.l;
                                    if (!z232) {
                                    }
                                    if (!z10) {
                                    }
                                    A -= am.M(W() ? 10.0f : 11.0f);
                                    canvas3.translate(this.d3, A);
                                    staticLayout3 = this.f3;
                                    if (staticLayout3 != null) {
                                    }
                                    canvas3.restore();
                                    if (this.f3 != null) {
                                    }
                                    if (this.h3 != null) {
                                    }
                                    if (this.J0 != 0) {
                                    }
                                    float f3422 = 12.5f;
                                    if (xh3Var3.k4) {
                                    }
                                    ewbVar3 = ewbVar4;
                                    if (xh3Var3.b1) {
                                    }
                                    if (xh3Var3.j1 != 2) {
                                    }
                                    i7 = 17;
                                    if (xh3Var3.j4) {
                                    }
                                    z4 = z11 ? 1 : 0;
                                    if (!xh3Var3.y3) {
                                    }
                                    if (!jh6.a0) {
                                    }
                                    jwb.Y0.setAlpha((int) (xh3Var3.x3 * 255.0f));
                                    rg0.s(xh3Var3.D3, xh3Var3.C3, jwb.Y0);
                                    jwb.Y0.draw(canvas3);
                                    float f3522 = xh3Var3.S3.e;
                                    if (xh3Var3.t3) {
                                    }
                                    xh3Var = xh3Var3;
                                    f10 = f16;
                                    if (xh3Var.H3) {
                                    }
                                    if (xh3Var.R1 > 0) {
                                    }
                                    k7dVar = xh3Var.t0;
                                    if (k7dVar != null) {
                                    }
                                    i15 = i13;
                                    r12 = z11;
                                    if (i15 != -1) {
                                    }
                                    z5 = xh3Var.b2;
                                    imageReceiver = xh3Var.Y1;
                                    if (z5) {
                                    }
                                    z6 = xh3Var.x;
                                    ph3Var = xh3Var.u0;
                                    if (z6) {
                                    }
                                    if (xh3Var.b2) {
                                    }
                                    if (imageReceiver.R0) {
                                    }
                                    if (xh3Var.i0 > 0.0f) {
                                    }
                                    xh3Var2 = xh3Var;
                                    if (xh3Var2.C0 != 0.0f) {
                                    }
                                    if (xh3Var2.w1 != 0.0f) {
                                    }
                                    if (z2) {
                                    }
                                    if (xh3Var2.s2) {
                                    }
                                    f11 = 0.0f;
                                    i10 = 1;
                                    if (xh3Var2.t1 != f11) {
                                    }
                                    canvas2 = canvas;
                                    if (z17) {
                                    }
                                    z7 = xh3Var2.y3;
                                    if (!z7) {
                                    }
                                    float f3622 = xh3Var2.x3;
                                    if (z7) {
                                    }
                                }
                            } catch (Exception e4) {
                                e = e4;
                                f19 = M7;
                                rectF = rectF2;
                                ewbVar4 = ewbVar2;
                                rh3Var4 = rh3Var3;
                                uh3Var3 = uh3Var5;
                                i18 = alpha2;
                                f16 = 1.0f;
                                lf4.f(e);
                                this.e3.getPaint().setAlpha(i18);
                                canvas3.restore();
                                canvas3.save();
                                boolean z2322 = uh3Var3.m;
                                int i2922 = this.a3;
                                float f3222 = uh3Var3.l;
                                if (!z2322) {
                                }
                                if (!z10) {
                                }
                                A -= am.M(W() ? 10.0f : 11.0f);
                                canvas3.translate(this.d3, A);
                                staticLayout3 = this.f3;
                                if (staticLayout3 != null) {
                                }
                                canvas3.restore();
                                if (this.f3 != null) {
                                }
                                if (this.h3 != null) {
                                }
                                if (this.J0 != 0) {
                                }
                                float f34222 = 12.5f;
                                if (xh3Var3.k4) {
                                }
                                ewbVar3 = ewbVar4;
                                if (xh3Var3.b1) {
                                }
                                if (xh3Var3.j1 != 2) {
                                }
                                i7 = 17;
                                if (xh3Var3.j4) {
                                }
                                z4 = z11 ? 1 : 0;
                                if (!xh3Var3.y3) {
                                }
                                if (!jh6.a0) {
                                }
                                jwb.Y0.setAlpha((int) (xh3Var3.x3 * 255.0f));
                                rg0.s(xh3Var3.D3, xh3Var3.C3, jwb.Y0);
                                jwb.Y0.draw(canvas3);
                                float f35222 = xh3Var3.S3.e;
                                if (xh3Var3.t3) {
                                }
                                xh3Var = xh3Var3;
                                f10 = f16;
                                if (xh3Var.H3) {
                                }
                                if (xh3Var.R1 > 0) {
                                }
                                k7dVar = xh3Var.t0;
                                if (k7dVar != null) {
                                }
                                i15 = i13;
                                r12 = z11;
                                if (i15 != -1) {
                                }
                                z5 = xh3Var.b2;
                                imageReceiver = xh3Var.Y1;
                                if (z5) {
                                }
                                z6 = xh3Var.x;
                                ph3Var = xh3Var.u0;
                                if (z6) {
                                }
                                if (xh3Var.b2) {
                                }
                                if (imageReceiver.R0) {
                                }
                                if (xh3Var.i0 > 0.0f) {
                                }
                                xh3Var2 = xh3Var;
                                if (xh3Var2.C0 != 0.0f) {
                                }
                                if (xh3Var2.w1 != 0.0f) {
                                }
                                if (z2) {
                                }
                                if (xh3Var2.s2) {
                                }
                                f11 = 0.0f;
                                i10 = 1;
                                if (xh3Var2.t1 != f11) {
                                }
                                canvas2 = canvas;
                                if (z17) {
                                }
                                z7 = xh3Var2.y3;
                                if (!z7) {
                                }
                                float f36222 = xh3Var2.x3;
                                if (z7) {
                                }
                            }
                        } catch (Exception e5) {
                            e = e5;
                            f19 = M7;
                        }
                    }
                    this.e3.getPaint().setAlpha(i18);
                    canvas3.restore();
                } else {
                    f19 = M7;
                    rectF = rectF2;
                    ewbVar4 = ewbVar2;
                    rh3Var4 = rh3Var3;
                    uh3Var3 = uh3Var5;
                    f16 = 1.0f;
                }
                canvas3.save();
                boolean z23222 = uh3Var3.m;
                int i29222 = this.a3;
                float f32222 = uh3Var3.l;
                A = !z23222 ? ah4.A(f16, f32222, f19, i29222) : xz6.B(f16, f32222, f19, i29222);
                if (((!z10 && !uma.k1) || W()) && S()) {
                    A -= am.M(W() ? 10.0f : 11.0f);
                }
                canvas3.translate(this.d3, A);
                staticLayout3 = this.f3;
                if (staticLayout3 != null && uh3Var3.l > 0.0f) {
                    int alpha32 = staticLayout3.getPaint().getAlpha();
                    this.f3.getPaint().setAlpha((int) (alpha32 * uh3Var3.l));
                    this.f3.draw(canvas3);
                    this.f3.getPaint().setAlpha(alpha32);
                }
                canvas3.restore();
                if (this.f3 != null && (((i17 = this.j2) >= 0 || (uh3Var3.l > 0.0f && (i17 = uh3Var3.n) >= 0)) && (u0 = jwb.u0(i17)) != null)) {
                    canvas3.save();
                    u0.b(vo2.o(jwb.v0(jwb.p9), (int) (Color.alpha(r4) * uh3Var3.l)));
                    boolean z242 = uh3Var3.m;
                    int i302 = this.a3;
                    float f332 = uh3Var3.l;
                    A2 = !z242 ? ah4.A(f16, f332, f19, i302) : xz6.B(f16, f332, f19, i302);
                    if (((!z10 && !uma.k1) || W()) && S()) {
                        A2 -= am.M(W() ? 10.0f : 11.0f);
                    }
                    if (i17 != 1 || i17 == 4) {
                        canvas3.translate(this.C4, A2 + (i17 == 1 ? am.M(f16) : 0));
                    } else {
                        canvas3.translate(this.C4, ((am.M(18.0f) - u0.getIntrinsicHeight()) / f13) + A2);
                    }
                    u0.draw(canvas3);
                    invalidate();
                    canvas3.restore();
                }
            } else {
                rectF = rectF2;
                ewbVar4 = ewbVar2;
                rh3Var4 = rh3Var3;
                uh3Var3 = uh3Var2;
                f16 = 1.0f;
            }
            if (this.h3 != null) {
                canvas3.save();
                if (this.b0 == null) {
                    this.b0 = new Paint(1);
                }
                kc1 kc1Var = this.c0;
                if (kc1Var == null) {
                    kc1Var = new kc1(this);
                    this.c0 = kc1Var;
                    z15 = false;
                    final boolean z25 = false ? 1 : 0;
                    kc1Var.h = new Runnable(this) { // from class: oh3
                        public final /* synthetic */ xh3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = z25;
                            xh3 xh3Var4 = this.b;
                            switch (b3) {
                                case 0:
                                    th3 th3Var = xh3Var4.d0;
                                    if (th3Var != null) {
                                        th3Var.o(xh3Var4);
                                        break;
                                    }
                                    break;
                                default:
                                    th3 th3Var2 = xh3Var4.d0;
                                    if (th3Var2 != null) {
                                        th3Var2.w(xh3Var4);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    final byte b3 = 1;
                    Runnable runnable = new Runnable(this) { // from class: oh3
                        public final /* synthetic */ xh3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            xh3 xh3Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    th3 th3Var = xh3Var4.d0;
                                    if (th3Var != null) {
                                        th3Var.o(xh3Var4);
                                        break;
                                    }
                                    break;
                                default:
                                    th3 th3Var2 = xh3Var4.d0;
                                    if (th3Var2 != null) {
                                        th3Var2.w(xh3Var4);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    kc1Var.l = true;
                    kc1Var.j = runnable;
                } else {
                    z15 = false;
                }
                if (this.f0 && this.M4 != 0 && ((i16 = this.j1) == 0 || i16 == 7 || i16 == 8)) {
                    int o = vo2.o(this.a0.getColor(), jwb.j1() ? 36 : 26);
                    kc1Var.g.setColor(o);
                    pg0 pg0Var = kc1Var.e;
                    if (pg0Var != null) {
                        jwb.H1(pg0Var, o, true);
                    }
                    kc1 kc1Var2 = this.c0;
                    kc1Var2.i = z15;
                    kc1Var2.c = z15 ? 1 : 0;
                    int i32 = this.M4;
                    if (i32 != 0 && i32 > 0) {
                        float f37 = this.a3;
                        if (((!z10 && !uma.k1) || W()) && S()) {
                            f37 -= am.M(W() ? 10.0f : 11.0f);
                        }
                        RectF rectF3 = am.P;
                        float primaryHorizontal = this.e3.getPrimaryHorizontal(z15 ? 1 : 0) + am.M(f13) + this.b3;
                        float f38 = this.b3;
                        StaticLayout staticLayout8 = this.e3;
                        rectF3.set(primaryHorizontal, f37, (staticLayout8.getPrimaryHorizontal(Math.min(staticLayout8.getText().length(), this.M4)) + f38) - am.M(3.0f), this.g3 - am.M(4.0f));
                        rectF3.inset(-am.M(8.0f), -am.M(4.0f));
                        if (rectF3.right > rectF3.left) {
                            this.c0.a(rectF3);
                        }
                    }
                    float lineLeft = this.h3.getLineLeft(z15 ? 1 : 0);
                    RectF rectF4 = am.P;
                    rectF4.set(this.c3 + lineLeft + am.M(f13), am.M(f13) + this.g3, this.h3.getLineWidth(z15 ? 1 : 0) + this.c3 + lineLeft + am.M(12.0f), this.h3.getHeight() + this.g3);
                    rectF4.inset(-am.M(8.0f), -am.M(3.0f));
                    this.c0.a(rectF4);
                    kc1 kc1Var3 = this.c0;
                    kc1Var3.c(canvas3, kc1Var3.g);
                    pg0 pg0Var2 = kc1Var3.e;
                    if (pg0Var2 != null) {
                        pg0Var2.draw(canvas3);
                    }
                    jwb.t1.setAlpha(ru7.I1);
                    rg0.t(jwb.t1, rectF4.right - am.M(18.0f), kq1.y(rectF4.height(), jwb.t1.getIntrinsicHeight(), f13, rectF4.top));
                    jwb.t1.draw(canvas3);
                }
                canvas3.translate(this.c3, this.g3);
                ArrayList arrayList2 = this.l3;
                if (arrayList2.isEmpty()) {
                    b = 3;
                    this.h3.draw(canvas3);
                    StaticLayout staticLayout9 = this.h3;
                    an.drawAnimatedEmojis(canvas3, staticLayout9, this.o3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, Q(3, staticLayout9.getPaint().getColor()));
                } else {
                    try {
                        canvas3.save();
                        qxa.d(canvas3, arrayList2);
                        this.h3.draw(canvas3);
                        staticLayout2 = this.h3;
                        b = 3;
                    } catch (Exception e6) {
                        e = e6;
                        b = 3;
                    }
                    try {
                        an.drawAnimatedEmojis(canvas3, staticLayout2, this.o3, -0.075f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, Q(3, staticLayout2.getPaint().getColor()));
                        canvas3.restore();
                        for (int i33 = z15 ? 1 : 0; i33 < arrayList2.size(); i33++) {
                            qxa qxaVar2 = (qxa) arrayList2.get(i33);
                            qxaVar2.h(this.h3.getPaint().getColor());
                            qxaVar2.draw(canvas3);
                        }
                    } catch (Exception e7) {
                        e = e7;
                        lf4.f(e);
                        canvas.restore();
                        z11 = z15;
                        if (this.J0 != 0) {
                        }
                        float f342222 = 12.5f;
                        if (xh3Var3.k4) {
                        }
                        ewbVar3 = ewbVar4;
                        if (xh3Var3.b1) {
                        }
                        if (xh3Var3.j1 != 2) {
                        }
                        i7 = 17;
                        if (xh3Var3.j4) {
                        }
                        z4 = z11 ? 1 : 0;
                        if (!xh3Var3.y3) {
                        }
                        if (!jh6.a0) {
                        }
                        jwb.Y0.setAlpha((int) (xh3Var3.x3 * 255.0f));
                        rg0.s(xh3Var3.D3, xh3Var3.C3, jwb.Y0);
                        jwb.Y0.draw(canvas3);
                        float f352222 = xh3Var3.S3.e;
                        if (xh3Var3.t3) {
                        }
                        xh3Var = xh3Var3;
                        f10 = f16;
                        if (xh3Var.H3) {
                        }
                        if (xh3Var.R1 > 0) {
                        }
                        k7dVar = xh3Var.t0;
                        if (k7dVar != null) {
                        }
                        i15 = i13;
                        r12 = z11;
                        if (i15 != -1) {
                        }
                        z5 = xh3Var.b2;
                        imageReceiver = xh3Var.Y1;
                        if (z5) {
                        }
                        z6 = xh3Var.x;
                        ph3Var = xh3Var.u0;
                        if (z6) {
                            if (!xh3Var.y) {
                            }
                            if (!xh3Var.O0) {
                                float centerX = ph3Var.F.centerX() + am.M(20.33f);
                                float centerY = ph3Var.F.centerY() + am.M(19.0f);
                                dm0Var = xh3Var.D0;
                                if (dm0Var == null) {
                                }
                                kt3.d(dm0Var, centerX, centerY, i7);
                                canvas3.drawCircle(xh3Var.D0.getBounds().exactCenterX(), xh3Var.D0.getBounds().exactCenterY(), am.M(8.0f), jwb.l0(jwb.w0(jwb.d6, ewbVar3)));
                                xh3Var.D0.draw(canvas3);
                            }
                        }
                        if (xh3Var.b2) {
                        }
                        if (imageReceiver.R0) {
                            i9 = 1;
                        }
                        if (xh3Var.i0 > 0.0f) {
                        }
                        xh3Var2 = xh3Var;
                        if (xh3Var2.C0 != 0.0f) {
                        }
                        if (xh3Var2.w1 != 0.0f) {
                        }
                        if (z2) {
                            canvas3.save();
                            canvas3.translate(0.0f, (-xh3Var2.E3) - (xh3Var2.h * xh3Var2.i0));
                            canvas3.clipRect(0.0f, (f10 - xh3Var2.e2.J) * xh3Var2.getMeasuredHeight(), xh3Var2.getMeasuredWidth(), xh3Var2.getMeasuredHeight());
                            xh3Var2.e2.c(canvas3, r12);
                            canvas3.restore();
                        }
                        if (xh3Var2.s2) {
                        }
                        f11 = 0.0f;
                        i10 = 1;
                        if (xh3Var2.t1 != f11) {
                        }
                        canvas2 = canvas;
                        if (z17) {
                        }
                        z7 = xh3Var2.y3;
                        if (!z7) {
                        }
                        float f362222 = xh3Var2.x3;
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
            if (this.J0 != 0) {
                int i34 = (this.S2 ? 1 : 0) + (this.Q2 ? 2 : z11 ? 1 : 0) + (this.R2 ? 4 : z11 ? 1 : 0);
                int i35 = this.x4;
                if (i35 >= 0 && i35 != i34 && !this.z4) {
                    E(i35, i34);
                }
                boolean z26 = this.z4;
                if (z26) {
                    i34 = this.v4;
                }
                boolean z27 = (i34 & 1) != 0 ? true : z11 ? 1 : 0;
                boolean z28 = (i34 & 2) != 0 ? true : z11 ? 1 : 0;
                boolean z29 = (i34 & 4) != 0 ? true : z11 ? 1 : 0;
                if (z26) {
                    int i36 = this.w4;
                    boolean z30 = (i36 & 1) != 0 ? true : z11 ? 1 : 0;
                    boolean z31 = (i36 & 2) != 0 ? true : z11 ? 1 : 0;
                    i8 = 4;
                    if ((i36 & 4) != 0) {
                        z13 = z29;
                        z14 = true;
                    } else {
                        z13 = z29;
                        z14 = z11 ? 1 : 0;
                    }
                    if (z27 || z30 || !z14 || z31 || !z28 || !z13) {
                        G(canvas, z30, z31, z14, false, f16 - this.y4);
                        G(canvas, z27, z28, z13, false, this.y4);
                    } else {
                        G(canvas, z27, z28, z13, true, this.y4);
                    }
                    xh3Var3 = this;
                    canvas3 = canvas;
                } else {
                    i8 = 4;
                    canvas3 = canvas;
                    G(canvas3, z27, z28, z29, false, 1.0f);
                    xh3Var3 = this;
                }
                xh3Var3.x4 = (xh3Var3.S2 ? 1 : 0) + (xh3Var3.Q2 ? 2 : z11 ? 1 : 0) + (xh3Var3.R2 ? i8 : z11 ? 1 : 0);
            } else {
                canvas3 = canvas;
                xh3Var3 = this;
                i8 = 4;
            }
            float f3422222 = 12.5f;
            if (xh3Var3.k4) {
                int M8 = am.M((z10 || uma.k1) ? 12.5f : 15.5f);
                if (((!z10 && !uma.k1) || xh3Var3.W()) && xh3Var3.S()) {
                    M8 -= am.M(9.0f);
                }
                nm nmVar = xh3Var3.o4;
                if (nmVar != null) {
                    nmVar.setBounds(xh3Var3.x2 - am.M(19.0f), am.M(-1.0f) + M8, xh3Var3.x2 - am.M(2.0f), am.M(16.0f) + M8);
                    ewbVar3 = ewbVar4;
                    nmVar.k(Integer.valueOf(jwb.w0(jwb.z9, ewbVar3)));
                    nmVar.draw(canvas3);
                    boolean z32 = (!xh3Var3.b1 || xh3Var3.Z0 || xh3Var3.Q0) ? true : z11 ? 1 : 0;
                    if (xh3Var3.j1 != 2 || ((!z32 && xh3Var3.c1 <= 0.0f) || xh3Var3.j4 || !((b2 = xh3Var3.p4) == 0 || b2 == b))) {
                        i7 = 17;
                    } else {
                        float f39 = xh3Var3.c1;
                        if (z32) {
                            if (f39 != f16) {
                                float f40 = f39 + 0.10666667f;
                                xh3Var3.c1 = f40;
                                if (f40 > f16) {
                                    xh3Var3.c1 = f16;
                                } else {
                                    xh3Var3.invalidate();
                                }
                            }
                        } else if (f39 != 0.0f) {
                            float f41 = f39 - 0.10666667f;
                            xh3Var3.c1 = f41;
                            if (f41 < 0.0f) {
                                xh3Var3.c1 = 0.0f;
                            } else {
                                xh3Var3.invalidate();
                            }
                        }
                        float M9 = ((xh3Var3.l4 || xh3Var3.p4 == b) ? xh3Var3.I2 : xh3Var3.H2) - am.M((z10 || uma.k1) ? 0.0f : f16);
                        float M10 = am.M(uma.k1 ? 13.5f : 17.5f);
                        if (((!z10 && !uma.k1) || xh3Var3.W()) && xh3Var3.S()) {
                            M10 -= am.M(xh3Var3.W() ? 8.0f : 9.0f);
                        }
                        rg0.t(jwb.b1, M9, M10);
                        rg0.t(jwb.c1, M9, M10);
                        i7 = 17;
                        kt3.d(jwb.d1, jwb.b1.getBounds().exactCenterX() + am.M(2.0f), jwb.b1.getBounds().exactCenterY(), 17);
                        if (xh3Var3.c1 != f16) {
                            canvas3.save();
                            float f42 = xh3Var3.c1;
                            canvas3.scale(f42, f42, jwb.b1.getBounds().centerX(), jwb.b1.getBounds().centerY());
                            if (xh3Var3.Q0) {
                                jwb.d1.setAlpha((int) (xh3Var3.c1 * 255.0f));
                                jwb.d1.draw(canvas3);
                                jwb.d1.setAlpha(ru7.d4);
                            } else if (xh3Var3.b1) {
                                jwb.c1.setAlpha((int) (xh3Var3.c1 * 255.0f));
                                jwb.c1.draw(canvas3);
                                jwb.c1.setAlpha(ru7.d4);
                            } else {
                                jwb.b1.setAlpha((int) (xh3Var3.c1 * 255.0f));
                                jwb.b1.draw(canvas3);
                                jwb.b1.setAlpha(ru7.d4);
                            }
                            canvas3.restore();
                        } else if (xh3Var3.Q0) {
                            jwb.d1.draw(canvas3);
                        } else if (xh3Var3.b1) {
                            jwb.c1.draw(canvas3);
                        } else {
                            jwb.b1.draw(canvas3);
                        }
                    }
                    if (xh3Var3.j4) {
                        float M11 = am.M((z10 || uma.k1) ? 13.5f : 16.5f);
                        if (((!z10 && !uma.k1) || xh3Var3.W()) && xh3Var3.S()) {
                            M11 -= am.M(9.0f);
                        }
                        rg0.t(jwb.e1, xh3Var3.H2 - am.M(f16), M11);
                        rg0.t(jwb.i1, xh3Var3.H2 - am.M(f16), M11);
                        jwb.e1.draw(canvas3);
                        jwb.i1.draw(canvas3);
                        vbVar2 = vbVar;
                    } else if (xh3Var3.l4) {
                        int M12 = am.M((z10 || uma.k1) ? 12.5f : 15.5f);
                        if (((!z10 && !uma.k1) || xh3Var3.W()) && xh3Var3.S()) {
                            M12 -= am.M(9.0f);
                        }
                        nm nmVar2 = xh3Var3.n4;
                        if (nmVar2 != null) {
                            vbVar2 = vbVar;
                            vbVar2.setTranslationX((f24 + xh3Var3.H2) - am.M(2.0f));
                            vbVar2.setTranslationY((f9 + M12) - am.M(4.0f));
                            if (xh3Var3.i0 > 0.0f) {
                                nmVar2.setBounds(xh3Var3.H2 - am.M(2.0f), M12 - am.M(4.0f), am.M(20.0f) + xh3Var3.H2, am.M(22.0f) + (M12 - am.M(4.0f)));
                                nmVar2.draw(canvas3);
                                z12 = z11 ? 1 : 0;
                            } else {
                                z12 = true;
                            }
                            nmVar2.k(Integer.valueOf(jwb.w0(jwb.z9, ewbVar3)));
                        } else {
                            vbVar2 = vbVar;
                            Drawable drawable2 = ss8.d().e;
                            int M13 = xh3Var3.H2 - am.M(f16);
                            if (!z10 && !uma.k1) {
                                f3422222 = 15.5f;
                            }
                            rg0.s(M13, am.M(f3422222), drawable2);
                            drawable2.draw(canvas3);
                            z12 = z11 ? 1 : 0;
                        }
                        z4 = z12;
                        if (!xh3Var3.y3 || xh3Var3.x3 != 0.0f) {
                            if (!jh6.a0) {
                                Paint paintReorderGradient = xh3Var3.getPaintReorderGradient();
                                paintReorderGradient.setAlpha((int) (xh3Var3.x3 * 255.0f));
                                canvas3.save();
                                canvas3.translate(xh3Var3.D3 - am.M(f15), xh3Var3.C3);
                                float f43 = f15;
                                canvas.drawRect(0.0f, 0.0f, gp9.f(f43, xh3Var3.D3, xh3Var3.getMeasuredWidth()), am.M(f43), paintReorderGradient);
                                canvas3 = canvas;
                                canvas3.restore();
                            }
                            jwb.Y0.setAlpha((int) (xh3Var3.x3 * 255.0f));
                            rg0.s(xh3Var3.D3, xh3Var3.C3, jwb.Y0);
                            jwb.Y0.draw(canvas3);
                        }
                        float f3522222 = xh3Var3.S3.e;
                        if (xh3Var3.t3) {
                            RectF rectF5 = rectF;
                            if (((xh3Var3.G3 || xh3Var3.b4) && xh3Var3.L3) || xh3Var3.V3 != f16 || xh3Var3.c4 || xh3Var3.W3 != f16 || xh3Var3.d4 || f3522222 > 0.0f) {
                                boolean T = xh3Var3.T();
                                canvas3 = canvas;
                                f10 = f16;
                                H(canvas3, T, xh3Var3.M3, xh3Var3.N3, xh3Var3.Q3, 1.0f, false);
                                xh3Var = this;
                                if (xh3Var.b4) {
                                    jwb.v0.setAlpha((int) ((f10 - xh3Var.x3) * 255.0f));
                                    if (xh3Var.i4 != null) {
                                        rectF5.set(xh3Var.e4, xh3Var.M3, am.M(12.666f) + r1 + xh3Var.h4, am.M(20.666f) + xh3Var.M3);
                                        canvas3.drawRoundRect(rectF5, rectF5.height() / 2.0f, rectF5.height() / 2.0f, (!T || xh3Var.k1 == 0) ? jwb.v0 : jwb.x0);
                                        jwb.L0.setAlpha((int) ((f10 - xh3Var.x3) * 255.0f));
                                        canvas3.save();
                                        canvas3.translate(am.M(6.333f) + xh3Var.e4, am.M(4.0f) + xh3Var.M3);
                                        xh3Var.i4.draw(canvas3);
                                        canvas3.restore();
                                    } else {
                                        Drawable drawable3 = jwb.m1;
                                        drawable3.setAlpha((int) ((f10 - xh3Var.x3) * 255.0f));
                                        kt3.d(drawable3, am.M(10.333f) + xh3Var.e4, am.M(10.333f) + xh3Var.M3, i7);
                                        drawable3.draw(canvas3);
                                    }
                                }
                                if (xh3Var.c4 || xh3Var.W3 != f10) {
                                    f17 = 10.333f;
                                    rectF5.set(xh3Var.f4, xh3Var.M3, am.M(20.666f) + r1, am.M(20.666f) + xh3Var.M3);
                                    float f44 = xh3Var.W3;
                                    if (f44 == f10) {
                                        f44 = f10;
                                    } else if (!xh3Var.c4) {
                                        f44 = f10 - f44;
                                    }
                                    Drawable drawable4 = T ? jwb.q1 : jwb.n1;
                                    drawable4.setAlpha((int) ((f10 - xh3Var.x3) * 255.0f));
                                    kt3.d(drawable4, am.M(10.333f) + r1, am.M(10.333f) + xh3Var.M3, i7);
                                    kt3.b(canvas3, drawable4, f44);
                                } else {
                                    f17 = 10.333f;
                                }
                                if ((xh3Var.d4 || f3522222 > 0.0f) && f3522222 != 0.0f) {
                                    rectF5.set(xh3Var.g4, xh3Var.M3, am.M(20.666f) + r1, am.M(20.666f) + xh3Var.M3);
                                    Drawable drawable5 = T ? jwb.r1 : jwb.o1;
                                    drawable5.setAlpha((int) ((f10 - xh3Var.x3) * 255.0f));
                                    kt3.d(drawable5, am.M(f17) + r1, am.M(f17) + xh3Var.M3, i7);
                                    kt3.b(canvas3, drawable5, f3522222);
                                }
                                if (xh3Var.H3) {
                                    if (xh3Var.J3 == null) {
                                        xh3Var.J3 = (LayerDrawable) xh3Var.getContext().getDrawable(R.drawable.dialog_gram_transfer).mutate();
                                    }
                                    int w012 = jwb.w0(xh3Var.T() ? jwb.V8 : jwb.U8, ewbVar3);
                                    if (xh3Var.K3 != w012) {
                                        Drawable drawable6 = xh3Var.J3.getDrawable(z11 ? 1 : 0);
                                        xh3Var.K3 = w012;
                                        drawable6.setColorFilter(new PorterDuffColorFilter(w012, PorterDuff.Mode.SRC_IN));
                                    }
                                    int M14 = ((am.M(20.666f) - am.M(28.0f)) / 2) + xh3Var.M3;
                                    LayerDrawable layerDrawable = xh3Var.J3;
                                    int i37 = xh3Var.I3;
                                    layerDrawable.setBounds(i37, M14, am.M(28.0f) + i37, am.M(28.0f) + M14);
                                    xh3Var.J3.setAlpha((int) ((f10 - xh3Var.x3) * 255.0f));
                                    xh3Var.J3.draw(canvas3);
                                }
                                if (xh3Var.R1 > 0) {
                                    float f45 = uh3Var3.l;
                                    if (f45 != f10) {
                                        if (f45 > 0.0f) {
                                            canvas.saveLayerAlpha(0.0f, 0.0f, xh3Var.getWidth(), xh3Var.getHeight(), (int) ((f10 - f45) * 255.0f), 31);
                                            canvas3 = canvas;
                                            if (uh3Var3.m) {
                                                M = -am.M(14.0f);
                                                f18 = uh3Var3.l;
                                            } else {
                                                M = am.M(14.0f);
                                                f18 = uh3Var3.l;
                                            }
                                            canvas3.translate(0.0f, M * f18);
                                        }
                                        for (int i38 = z11 ? 1 : 0; i38 < xh3Var.R1; i38++) {
                                            if (xh3Var.U1[i38]) {
                                                if (xh3Var.T1 == null) {
                                                    Paint paint3 = new Paint(1);
                                                    xh3Var.T1 = paint3;
                                                    paint3.setShadowLayer(am.M(1.34f), 0.0f, am.M(0.34f), 402653184);
                                                    xh3Var.T1.setColor(z11 ? 1 : 0);
                                                }
                                                RectF rectF6 = am.P;
                                                ImageReceiver[] imageReceiverArr = xh3Var.V1;
                                                ImageReceiver imageReceiver2 = imageReceiverArr[i38];
                                                rectF6.set(imageReceiver2.L0, imageReceiver2.M0, imageReceiver2.w(), imageReceiverArr[i38].x());
                                                imageReceiverArr[i38].g(canvas3);
                                                if (xh3Var.X1[i38]) {
                                                    Path path = xh3Var.v0;
                                                    if (path == null) {
                                                        xh3Var.v0 = new Path();
                                                    } else {
                                                        path.rewind();
                                                    }
                                                    Path path2 = xh3Var.v0;
                                                    int[] iArr = imageReceiverArr[i38].X0;
                                                    path2.addRoundRect(rectF6, iArr[z11 ? 1 : 0], iArr[1], Path.Direction.CW);
                                                    canvas3.save();
                                                    canvas3.clipPath(xh3Var.v0);
                                                    qxa qxaVar3 = xh3Var.w0;
                                                    if (qxaVar3 == null) {
                                                        qxaVar3 = new qxa();
                                                        xh3Var.w0 = qxaVar3;
                                                    }
                                                    qxaVar3.h(vo2.o(-1, 82));
                                                    qxa qxaVar4 = xh3Var.w0;
                                                    ImageReceiver imageReceiver3 = imageReceiverArr[i38];
                                                    qxaVar4.setBounds((int) imageReceiver3.L0, (int) imageReceiver3.M0, (int) imageReceiver3.w(), (int) imageReceiverArr[i38].x());
                                                    xh3Var.w0.draw(canvas3);
                                                    xh3Var.invalidate();
                                                    canvas3.restore();
                                                }
                                                if (xh3Var.W1[i38]) {
                                                    rg0.s((int) (imageReceiverArr[i38].r() - (jwb.T0.getIntrinsicWidth() / 2)), (int) (imageReceiverArr[i38].s() - (jwb.T0.getIntrinsicHeight() / 2)), jwb.T0);
                                                    jwb.T0.draw(canvas3);
                                                }
                                            }
                                        }
                                        if (uh3Var3.l > 0.0f) {
                                            canvas3.restore();
                                        }
                                    }
                                }
                                k7dVar = xh3Var.t0;
                                if (k7dVar != null && !k7dVar.l()) {
                                    canvas3.save();
                                    canvas3.translate(xh3Var.Y2, (xh3Var.getMeasuredHeight() - am.M(21.66f)) - (xh3Var.s2 ? 1 : 0));
                                    xh3Var.t0.e(canvas3, xh3Var.Z2 - xh3Var.Y2);
                                    canvas3.restore();
                                }
                                i15 = i13;
                                r12 = z11;
                                if (i15 != -1) {
                                    canvas3.restoreToCount(i15);
                                    r12 = z11;
                                }
                            } else {
                                if (xh3Var3.E1) {
                                    canvas3.save();
                                    float a = xh3Var3.F1.a(0.05f);
                                    RectF rectF7 = xh3Var3.H1;
                                    canvas3.scale(a, a, rectF7.centerX(), rectF7.centerY());
                                    xh3Var3.G1.setColor(jwb.w0(jwb.Di, ewbVar3));
                                    canvas3.drawRoundRect(rectF7, rectF7.height() / 2.0f, rectF7.height() / 2.0f, xh3Var3.G1);
                                    ysb ysbVar = xh3Var3.I1;
                                    if (ysbVar != null) {
                                        ysbVar.c(rectF7.left + am.M(13.0f), rectF7.centerY(), 1.0f, jwb.w0(jwb.Hi, ewbVar3), canvas);
                                    }
                                    canvas.restore();
                                }
                                canvas3 = canvas;
                            }
                        } else {
                            jwb.X0.setAlpha((int) ((f16 - xh3Var3.x3) * 255.0f));
                            RectF rectF8 = rectF;
                            rectF8.set(xh3Var3.v3, xh3Var3.u3, am.M(20.666f) + r0, am.M(20.666f) + xh3Var3.u3);
                            float f46 = am.p * 10.5f;
                            canvas3.drawRoundRect(rectF8, f46, f46, jwb.w0);
                            rg0.s(am.M(4.5f) + xh3Var3.v3, am.M(5.0f) + xh3Var3.u3, jwb.X0);
                            jwb.X0.draw(canvas3);
                        }
                        xh3Var = xh3Var3;
                        f10 = f16;
                        if (xh3Var.H3) {
                        }
                        if (xh3Var.R1 > 0) {
                        }
                        k7dVar = xh3Var.t0;
                        if (k7dVar != null) {
                            canvas3.save();
                            canvas3.translate(xh3Var.Y2, (xh3Var.getMeasuredHeight() - am.M(21.66f)) - (xh3Var.s2 ? 1 : 0));
                            xh3Var.t0.e(canvas3, xh3Var.Z2 - xh3Var.Y2);
                            canvas3.restore();
                        }
                        i15 = i13;
                        r12 = z11;
                        if (i15 != -1) {
                        }
                    } else {
                        vbVar2 = vbVar;
                        if (xh3Var3.p4 != 0) {
                            int M15 = am.M((z10 || uma.k1) ? 12.0f : 15.0f);
                            if (((!z10 && !uma.k1) || xh3Var3.W()) && xh3Var3.S()) {
                                M15 -= am.M(9.0f);
                            }
                            byte b4 = xh3Var3.p4;
                            m1a m1aVar = b4 != 1 ? b4 != b ? jwb.g1 : jwb.h1 : jwb.f1;
                            rg0.s(xh3Var3.H2, M15, m1aVar);
                            m1aVar.draw(canvas3);
                        }
                    }
                    z4 = z11 ? 1 : 0;
                    if (!xh3Var3.y3) {
                    }
                    if (!jh6.a0) {
                    }
                    jwb.Y0.setAlpha((int) (xh3Var3.x3 * 255.0f));
                    rg0.s(xh3Var3.D3, xh3Var3.C3, jwb.Y0);
                    jwb.Y0.draw(canvas3);
                    float f35222222 = xh3Var3.S3.e;
                    if (xh3Var3.t3) {
                    }
                    xh3Var = xh3Var3;
                    f10 = f16;
                    if (xh3Var.H3) {
                    }
                    if (xh3Var.R1 > 0) {
                    }
                    k7dVar = xh3Var.t0;
                    if (k7dVar != null) {
                    }
                    i15 = i13;
                    r12 = z11;
                    if (i15 != -1) {
                    }
                }
            }
            ewbVar3 = ewbVar4;
            if (xh3Var3.b1) {
            }
            if (xh3Var3.j1 != 2) {
            }
            i7 = 17;
            if (xh3Var3.j4) {
            }
            z4 = z11 ? 1 : 0;
            if (!xh3Var3.y3) {
            }
            if (!jh6.a0) {
            }
            jwb.Y0.setAlpha((int) (xh3Var3.x3 * 255.0f));
            rg0.s(xh3Var3.D3, xh3Var3.C3, jwb.Y0);
            jwb.Y0.draw(canvas3);
            float f352222222 = xh3Var3.S3.e;
            if (xh3Var3.t3) {
            }
            xh3Var = xh3Var3;
            f10 = f16;
            if (xh3Var.H3) {
            }
            if (xh3Var.R1 > 0) {
            }
            k7dVar = xh3Var.t0;
            if (k7dVar != null) {
            }
            i15 = i13;
            r12 = z11;
            if (i15 != -1) {
            }
        } else {
            xh3Var = this;
            i7 = 17;
            ewbVar3 = ewbVar2;
            rh3Var4 = rh3Var3;
            vbVar2 = vbVar;
            r12 = 0;
            f10 = 1.0f;
            i8 = 4;
            z4 = false;
            i9 = 0;
        }
        z5 = xh3Var.b2;
        imageReceiver = xh3Var.Y1;
        if (z5) {
            canvas3.save();
            float interpolation2 = rh3Var4.getInterpolation(xh3Var.c2 / 170.0f) + f10;
            canvas3.scale(interpolation2, interpolation2, imageReceiver.r(), imageReceiver.s());
        }
        z6 = xh3Var.x;
        ph3Var = xh3Var.u0;
        if (z6 && (!xh3Var.P || (tL_forumTopic2 = xh3Var.N) == null || tL_forumTopic2.id != 1 || (g69Var = xh3Var.e2) == null || !g69Var.X || g69Var.Y)) {
            if (!xh3Var.y) {
                pf8 pf8Var = xh3Var.Z1;
                if (pf8Var == null) {
                    pf8Var = new pf8();
                    xh3Var.Z1 = pf8Var;
                }
                pf8Var.a((int) ph3Var.F.centerX(), (int) ph3Var.F.centerY(), (int) (ph3Var.F.width() / 2.0f));
                canvas3.save();
                canvas3.clipPath(xh3Var.Z1);
                imageReceiver.k0(ph3Var.F);
                imageReceiver.g(canvas3);
                canvas3.restore();
            } else if (xh3Var.E) {
                kt3.f(imageReceiver, am.O(f10) + ph3Var.F.centerX(), ph3Var.F.centerY(), am.M(48.0f), am.M(48.0f));
                kt3.a(canvas3, jwb.R0, imageReceiver.r(), imageReceiver.s(), am.M(48.0f));
                imageReceiver.g(canvas3);
            } else {
                boolean z33 = xh3Var.F;
                ph3Var.r = (z33 || xh3Var.J0 != 0) ? true : r12;
                int i39 = ph3Var.z;
                if (z33) {
                    ph3Var.z = 1;
                }
                cfb.h(xh3Var.H0, canvas3, imageReceiver, ph3Var);
                if (ph3Var.w) {
                    xh3Var.B();
                }
                ph3Var.z = i39;
            }
            if (!xh3Var.O0 && ((((chat = xh3Var.g2) != null && chat.linked_community_id != 0) || ((user = xh3Var.f2) != null && user.linked_community_id != 0)) && !xh3Var.E && xh3Var.N0 && !xh3Var.U())) {
                float centerX2 = ph3Var.F.centerX() + am.M(20.33f);
                float centerY2 = ph3Var.F.centerY() + am.M(19.0f);
                dm0Var = xh3Var.D0;
                if (dm0Var == null) {
                    dm0Var = new dm0();
                    xh3Var.D0 = dm0Var;
                }
                kt3.d(dm0Var, centerX2, centerY2, i7);
                canvas3.drawCircle(xh3Var.D0.getBounds().exactCenterX(), xh3Var.D0.getBounds().exactCenterY(), am.M(8.0f), jwb.l0(jwb.w0(jwb.d6, ewbVar3)));
                xh3Var.D0.draw(canvas3);
            }
        }
        if (xh3Var.b2) {
            canvas3.restore();
        }
        if (imageReceiver.R0 && F(canvas)) {
            i9 = 1;
        }
        if (xh3Var.i0 > 0.0f || xh3Var.J0 != 0) {
            xh3Var2 = xh3Var;
        } else {
            boolean T2 = xh3Var.T();
            RectF rectF9 = ph3Var.F;
            int width = (int) (((rectF9.width() + rectF9.left) - xh3Var.O3) - am.M(5.0f));
            RectF rectF10 = ph3Var.F;
            H(canvas3, T2, (int) ((ph3Var.F.height() + imageReceiver.M0) - am.M(22.0f)), width, (int) (((rectF10.width() + rectF10.left) - xh3Var.P3) - am.M(5.0f)), xh3Var.i0, true);
            xh3Var2 = this;
        }
        if (xh3Var2.C0 != 0.0f) {
            canvas3.restore();
        }
        if (xh3Var2.w1 != 0.0f) {
            canvas3.restore();
        }
        if (z2 && ((xh3Var2.J0 != 0 || (xh3Var2.P && (tL_forumTopic = xh3Var2.N) != null && tL_forumTopic.id == 1)) && xh3Var2.w1 == 0.0f && xh3Var2.e2 != null)) {
            canvas3.save();
            canvas3.translate(0.0f, (-xh3Var2.E3) - (xh3Var2.h * xh3Var2.i0));
            canvas3.clipRect(0.0f, (f10 - xh3Var2.e2.J) * xh3Var2.getMeasuredHeight(), xh3Var2.getMeasuredWidth(), xh3Var2.getMeasuredHeight());
            xh3Var2.e2.c(canvas3, r12);
            canvas3.restore();
        }
        if (xh3Var2.s2) {
            int M16 = (xh3Var2.t2 || (xh3Var2.J0 != 0 && xh3Var2.m1)) ? r12 : am.M(xh3Var2.I);
            if (xh3Var2.i0 != f10) {
                int alpha4 = jwb.j0.getAlpha();
                float f47 = xh3Var2.i0;
                if (f47 != 0.0f) {
                    jwb.j0.setAlpha((int) ((f10 - f47) * alpha4));
                }
                i10 = 1;
                float measuredHeight = (xh3Var2.getMeasuredHeight() - 1) - (xh3Var2.h * xh3Var2.i0);
                if (jh6.a0) {
                    canvas.drawLine(0.0f, measuredHeight, xh3Var2.getMeasuredWidth() - M16, measuredHeight, jwb.j0);
                } else {
                    canvas.drawLine(M16, measuredHeight, xh3Var2.getMeasuredWidth(), measuredHeight, jwb.j0);
                }
                f11 = 0.0f;
                if (xh3Var2.i0 != 0.0f) {
                    jwb.j0.setAlpha(alpha4);
                }
                if (xh3Var2.t1 != f11) {
                    if (Build.VERSION.SDK_INT != 24) {
                        canvas.restore();
                    } else {
                        jwb.u0.setColor(jwb.w0(jwb.d6, ewbVar3));
                        canvas.drawRect(0.0f, 0.0f, xh3Var2.getMeasuredWidth(), xh3Var2.u1 * xh3Var2.t1, jwb.u0);
                        canvas.drawRect(0.0f, xh3Var2.getMeasuredHeight() - ((int) (xh3Var2.v1 * xh3Var2.t1)), xh3Var2.getMeasuredWidth(), xh3Var2.getMeasuredHeight(), jwb.u0);
                        canvas2 = canvas;
                        if (z17) {
                            float f48 = f10 - f20;
                            int measuredHeight2 = (int) (xh3Var2.getMeasuredHeight() * f48);
                            int v0 = jwb.v0(jwb.d6);
                            GradientDrawable gradientDrawable = xh3Var2.O4;
                            if (gradientDrawable == null) {
                                gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, null);
                                xh3Var2.O4 = gradientDrawable;
                            }
                            if (xh3Var2.P4 != v0) {
                                xh3Var2.P4 = v0;
                                gradientDrawable.setColors(new int[]{v0, 16777215 & v0});
                            }
                            float a2 = i2f.a((f48 - 0.05f) * 10.0f, 0.0f, f10);
                            xh3Var2.O4.setBounds(r12, measuredHeight2, xh3Var2.getMeasuredWidth(), am.M(6.0f) + measuredHeight2);
                            xh3Var2.O4.setAlpha((int) (a2 * 255.0f));
                            xh3Var2.O4.draw(canvas2);
                            canvas2.restore();
                        }
                        z7 = xh3Var2.y3;
                        if (!z7 || xh3Var2.x3 != 0.0f) {
                            float f3622222 = xh3Var2.x3;
                            if (z7) {
                                f12 = 0.0f;
                                if (f3622222 > 0.0f) {
                                    float f49 = f3622222 - 0.09411765f;
                                    xh3Var2.x3 = f49;
                                    if (f49 < 0.0f) {
                                        xh3Var2.x3 = 0.0f;
                                    }
                                    i9 = i10;
                                }
                                z8 = xh3Var2.m1;
                                float f50 = xh3Var2.D1;
                                if (!z8) {
                                    if (f50 > f12) {
                                        float f51 = f50 - 0.069565214f;
                                        xh3Var2.D1 = f51;
                                        if (f51 < f12) {
                                            xh3Var2.D1 = f12;
                                            f51 = 0.0f;
                                        }
                                        zc0 zc0Var = xh3Var2.a2;
                                        if (zc0Var.n == 2) {
                                            zc0Var.o = r63.h.getInterpolation(f51);
                                        }
                                        i9 = i10;
                                    }
                                    if (xh3Var2.b2) {
                                        float f52 = xh3Var2.c2 + 16.0f;
                                        xh3Var2.c2 = f52;
                                        if (f52 >= 170.0f) {
                                            xh3Var2.c2 = 170.0f;
                                            xh3Var2.b2 = r12;
                                        }
                                        i9 = i10;
                                    }
                                    z9 = xh3Var2.A1;
                                    float f53 = xh3Var2.C1;
                                    if (z9) {
                                        if (f53 == 1.0f) {
                                            xh3Var2.C1 = 0.0f;
                                            i9 = i10;
                                        }
                                        float f54 = xh3Var2.B1;
                                        if (f54 > 0.0f) {
                                            float f55 = f54 - 0.053333335f;
                                            xh3Var2.B1 = f55;
                                            if (f55 < 0.0f) {
                                                xh3Var2.B1 = 0.0f;
                                            }
                                        }
                                        i10 = i9;
                                    } else {
                                        if (f53 < 1.0f) {
                                            float f56 = f53 + 0.09411765f;
                                            xh3Var2.C1 = f56;
                                            if (f56 > 1.0f) {
                                                xh3Var2.C1 = 1.0f;
                                                i9 = i10;
                                            }
                                        }
                                        float f57 = xh3Var2.B1;
                                        if (f57 < 1.0f) {
                                            float f58 = f57 + 0.053333335f;
                                            xh3Var2.B1 = f58;
                                            if (f58 > 1.0f) {
                                                xh3Var2.B1 = 1.0f;
                                            }
                                        }
                                        i10 = i9;
                                    }
                                    vbVar2.setVisibility(!z4 ? r12 : i8);
                                    if (i10 == 0) {
                                        xh3Var2.invalidate();
                                        return;
                                    }
                                    return;
                                }
                                if (f50 < 1.0f) {
                                    float f59 = f50 + 0.069565214f;
                                    xh3Var2.D1 = f59;
                                    if (f59 > 1.0f) {
                                        xh3Var2.D1 = 1.0f;
                                        f59 = 1.0f;
                                    }
                                    zc0 zc0Var2 = xh3Var2.a2;
                                    if (zc0Var2.n == 2) {
                                        zc0Var2.o = r63.h.getInterpolation(f59);
                                    }
                                    i9 = i10;
                                }
                                if (xh3Var2.b2) {
                                }
                                z9 = xh3Var2.A1;
                                float f532 = xh3Var2.C1;
                                if (z9) {
                                }
                                vbVar2.setVisibility(!z4 ? r12 : i8);
                                if (i10 == 0) {
                                }
                            } else if (f3622222 < 1.0f) {
                                float f60 = f3622222 + 0.09411765f;
                                xh3Var2.x3 = f60;
                                if (f60 > 1.0f) {
                                    xh3Var2.x3 = 1.0f;
                                }
                                i9 = i10;
                            }
                        }
                        f12 = 0.0f;
                        z8 = xh3Var2.m1;
                        float f502 = xh3Var2.D1;
                        if (!z8) {
                        }
                    }
                }
                canvas2 = canvas;
                if (z17) {
                }
                z7 = xh3Var2.y3;
                if (!z7) {
                }
                float f36222222 = xh3Var2.x3;
                if (z7) {
                }
            }
        }
        f11 = 0.0f;
        i10 = 1;
        if (xh3Var2.t1 != f11) {
        }
        canvas2 = canvas;
        if (z17) {
        }
        z7 = xh3Var2.y3;
        if (!z7) {
        }
        float f362222222 = xh3Var2.x3;
        if (z7) {
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        g69 g69Var;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (V() && (g69Var = this.e2) != null && uma.l1 && g69Var.J == 0.0f) {
            accessibilityNodeInfo.setVisibleToUser(false);
        } else {
            accessibilityNodeInfo.addAction(16);
            accessibilityNodeInfo.addAction(32);
            if (!V() && this.D4 != null) {
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_chat_preview, jh6.M0(2131754936, null)));
            }
        }
        bb bbVar = this.q2;
        if (bbVar == null || !bbVar.a.q) {
            return;
        }
        accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(true);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.i0 != 0.0f || this.P || this.F || !this.u0.a(this, motionEvent)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5;
        if (this.H0 == 0 && this.G0 == null) {
            return;
        }
        vb vbVar = this.m4;
        if (vbVar != null) {
            vbVar.layout(0, 0, am.M(22.0f), am.M(22.0f));
        }
        if (this.q2 != null) {
            byte b = this.I;
            boolean z2 = this.r2;
            int M2 = am.M(b - ((z2 || uma.k1) ? (byte) 29 : (byte) 27));
            if (this.k0) {
                i5 = am.M(8.0f);
                M = (getMeasuredHeight() - this.q2.getMeasuredHeight()) >> 1;
            } else {
                if (jh6.a0) {
                    M2 = (i3 - i) - M2;
                }
                int i6 = M2;
                M = am.M(this.U + ((z2 || uma.k1) ? 6 : 0));
                i5 = i6;
            }
            bb bbVar = this.q2;
            bbVar.layout(i5, M, bbVar.getMeasuredWidth() + i5, this.q2.getMeasuredHeight() + M);
        }
        int measuredWidth = (getMeasuredWidth() + getMeasuredHeight()) << 16;
        if (measuredWidth != this.K4 || this.A0) {
            this.A0 = false;
            this.K4 = measuredWidth;
            try {
                x();
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        vb vbVar = this.m4;
        if (vbVar != null) {
            vbVar.measure(View.MeasureSpec.makeMeasureSpec(am.M(22.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(22.0f), TLObject.FLAG_30));
        }
        bb bbVar = this.q2;
        if (bbVar != null) {
            bbVar.measure(View.MeasureSpec.makeMeasureSpec(am.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(24.0f), TLObject.FLAG_30));
        }
        if (this.P) {
            int size = View.MeasureSpec.getSize(i);
            boolean z = this.r2;
            setMeasuredDimension(size, am.M(((z || uma.k1) ? this.K : this.J) + ((!S() || ((z || uma.k1) && !W())) ? (byte) 0 : W() ? this.M : this.L)) + (this.s2 ? 1 : 0));
            this.Q = false;
            if (this.P && !S()) {
                x();
                if (this.R) {
                    this.Q = true;
                    x();
                }
            }
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), D());
        this.u1 = 0;
        this.v1 = getMeasuredHeight();
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        ca7 captionMessage;
        TLRPC.User X1;
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        StringBuilder sb = new StringBuilder();
        String str = this.L0;
        if (str != null) {
            sb.append(str);
            sb.append(". ");
        } else if (this.J0 == 1) {
            sb.append(jh6.M0(2131754121, null));
            sb.append(". ");
        } else {
            if (this.h2 != null) {
                sb.append(jh6.M0(2131754772, null));
                sb.append(". ");
            }
            if (!this.P || this.N == null) {
                TLRPC.User user = this.f2;
                if (user != null) {
                    if (rjc.B(user)) {
                        sb.append(jh6.M0(2131745922, null));
                    } else if (rjc.u(this.f2)) {
                        sb.append(jh6.M0(2131754237, null));
                    } else {
                        if (this.f2.bot) {
                            sb.append(jh6.M0(2131753143, null));
                            sb.append(". ");
                        }
                        TLRPC.User user2 = this.f2;
                        if (user2.self) {
                            sb.append(jh6.M0(2131745557, null));
                        } else {
                            sb.append(px2.m(0, user2.first_name, user2.last_name));
                        }
                    }
                    sb.append(". ");
                } else {
                    TLRPC.Chat chat = this.g2;
                    if (chat != null) {
                        if (chat.broadcast) {
                            sb.append(jh6.M0(2131754900, null));
                        } else {
                            sb.append(jh6.M0(2131754872, null));
                        }
                        sb.append(". ");
                        sb.append(this.g2.title);
                        sb.append(". ");
                    }
                }
            } else {
                sb.append(jh6.M0(2131754741, null));
                sb.append(". ");
                sb.append(this.N.title);
                sb.append(". ");
            }
        }
        if (this.j4) {
            sb.append(jh6.M0(2131754734, null));
            sb.append(". ");
        }
        if (this.Z0) {
            sb.append(jh6.M0(2131754824, null));
            sb.append(". ");
        }
        if (X()) {
            sb.append(jh6.M0(2131754736, null));
            sb.append(". ");
        }
        int i = this.S0;
        if (i > 0) {
            sb.append(jh6.G(i, "NewMessages", new Object[0]));
            sb.append(". ");
        }
        int i2 = this.U0;
        if (i2 > 0) {
            sb.append(jh6.G(i2, "AccDescrMentionCount", new Object[0]));
            sb.append(". ");
        }
        if (this.V0 > 0) {
            sb.append(jh6.M0(2131754836, null));
            sb.append(". ");
        }
        ca7 ca7Var = this.f1;
        if (ca7Var == null || this.J0 != 0) {
            accessibilityEvent.setContentDescription(sb);
            setContentDescription(sb);
            return;
        }
        int i3 = this.R0;
        if (i3 == 0) {
            i3 = ca7Var.k.date;
        }
        String s = jh6.s(i3, true);
        if (this.f1.O3()) {
            sb.append(jh6.a0("AccDescrSentDate", null, 2131754760, s));
        } else {
            sb.append(jh6.a0("AccDescrReceivedDate", null, 2131754784, s));
        }
        sb.append(". ");
        if (this.g2 != null && !this.f1.O3() && this.f1.q3() && this.f1.k.action == null && (X1 = li7.s1(this.F0).X1(Long.valueOf(this.f1.k.from_id.user_id))) != null) {
            sb.append(px2.m(0, X1.first_name, X1.last_name));
            sb.append(". ");
        }
        if (this.h2 == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f1.v);
            if (!this.f1.G3() && (captionMessage = getCaptionMessage()) != null && !TextUtils.isEmpty(captionMessage.z)) {
                if (sb2.length() > 0) {
                    sb2.append(". ");
                }
                sb2.append(captionMessage.z);
            }
            StaticLayout staticLayout = this.e3;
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
        if (this.i0 != 0.0f || this.P || this.F || !this.u0.a(this, motionEvent)) {
            th3 th3Var = this.d0;
            if (th3Var == null || th3Var.l()) {
                if (this.E1) {
                    boolean contains = this.H1.contains(motionEvent.getX(), motionEvent.getY());
                    int action = motionEvent.getAction();
                    e61 e61Var = this.F1;
                    if (action == 0 || motionEvent.getAction() == 2) {
                        e61Var.c(contains);
                    } else {
                        if (e61Var.i && motionEvent.getAction() == 1) {
                            fm3 fm3Var = this.K1;
                            if (fm3Var != null) {
                                fm3Var.a(this.f2);
                            }
                            e61Var.c(false);
                            return true;
                        }
                        if (e61Var.i && motionEvent.getAction() == 3) {
                            e61Var.c(false);
                            return true;
                        }
                    }
                }
                if (this.f0) {
                    kc1 kc1Var = this.c0;
                    if (kc1Var != null) {
                        if (this.h3 != null) {
                            int i = this.j1;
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
        am3 am3Var;
        if (i != R.id.acc_action_chat_preview || (am3Var = this.D4) == null) {
            return super.performAccessibilityAction(i, bundle);
        }
        am3Var.d5(this);
        return true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (getParent() != null && getParent().isLayoutRequested()) {
            getParent().requestLayout();
        }
        super.requestLayout();
    }

    public void setArchivedPullAnimation(g69 g69Var) {
        this.e2 = g69Var;
    }

    public void setBottomClip(int i) {
        this.v1 = i;
    }

    public void setClipProgress(float f) {
        this.t1 = f;
        invalidate();
    }

    public void setCurrentDialogId(long j) {
        this.H0 = j;
    }

    public void setCustomMessage(String str) {
        if (TextUtils.equals(this.I0, str)) {
            return;
        }
        this.I0 = str;
        x();
        requestLayout();
    }

    public void setCustomMessageWithoutRebuild(String str) {
        this.I0 = str;
    }

    public void setDialog(sh3 sh3Var) {
        this.G0 = sh3Var;
        this.l1 = 0;
        i0(0, true);
        A();
        z();
        y();
        B();
    }

    public void setDialogCellDelegate(th3 th3Var) {
        this.d0 = th3Var;
    }

    public void setDialogSelected(boolean z) {
        if (this.q4 != z) {
            invalidate();
        }
        this.q4 = z;
    }

    public void setIsTransitionSupport(boolean z) {
        this.j0 = z;
    }

    public void setMoving(boolean z) {
        this.n = z;
    }

    public void setOpenBotButton(boolean z) {
        if (this.E1 == z) {
            return;
        }
        if (this.I1 == null) {
            this.I1 = new ysb(jh6.M0(2131752998, null), 14.0f, am.o());
        }
        this.E1 = z;
        this.F1.c(false);
    }

    public void setPinForced(boolean z) {
        this.B3 = z;
        if (getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
            x();
        }
        invalidate();
    }

    public void setPreloader(im3 im3Var) {
        this.s4 = im3Var;
    }

    public void setRightFragmentOpenedProgress(float f) {
        if (this.i0 != f) {
            this.i0 = f;
            invalidate();
        }
    }

    public void setSliding(boolean z) {
        this.x1 = z;
    }

    public void setTitleOverride(String str) {
        this.L0 = str;
    }

    public void setTopClip(int i) {
        this.u1 = i;
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        if (f == this.w1) {
            return;
        }
        this.w1 = f;
        z99 z99Var = this.y1;
        if (z99Var != null && f == 0.0f) {
            z99Var.P(true, 0.0f);
            this.z1 = false;
            this.m1 = uma.l1;
            this.B1 = 0.0f;
            this.x1 = false;
        }
        float f2 = this.w1;
        if (f2 != 0.0f) {
            this.x1 = true;
        } else {
            this.C1 = 0.0f;
            this.B1 = 0.0f;
            this.A1 = false;
        }
        if (this.x1 && !this.w) {
            boolean z = this.A1;
            boolean z2 = Math.abs(f2) >= ((float) getMeasuredWidth()) * 0.45f;
            this.A1 = z2;
            if (z != z2 && this.m1 == uma.l1) {
                try {
                    performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
            }
        }
        invalidate();
    }

    public void setVisible(boolean z) {
        if (this.z0 != z) {
            this.z0 = z;
            if (z) {
                invalidate();
            }
        }
    }

    public void updateColors() {
        try {
            if (isAttachedToWindow()) {
                if (this.H0 == 0 && this.G0 == null) {
                    return;
                }
                i0(0, true);
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final CharSequence w(CharSequence charSequence) {
        if (this.R1 <= 0) {
            return charSequence;
        }
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
        valueOf.insert(0, (CharSequence) " ");
        valueOf.setSpan(new vh3(am.M(((this.L4 + 2) * this.R1) + 3)), 0, 1, 33);
        return valueOf;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(143:15|(1:17)|18|(1:2016)(1:24)|25|(1:2015)(1:29)|30|(1:32)|33|(1:2014)(1:37)|38|(1:40)|41|(1:43)(1:2007)|44|(7:46|(1:48)|49|50|(1:52)|53|54)(1:2006)|55|(1:57)(1:2005)|58|(9:60|(2:62|(2:974|(1:976)(1:977))(2:66|(1:68)(1:973)))(4:978|(1:995)(1:982)|983|(2:991|(1:993)(1:994))(2:987|(1:989)(1:990)))|69|(3:71|(1:73)(4:960|(1:962)|963|(1:968)(1:967))|74)(3:969|(1:971)|972)|75|(1:77)(1:959)|78|(1:80)(1:(1:957)(1:958))|81)(38:996|(2:2001|(1:2003)(1:2004))(2:1000|(1:1002)(1:2000))|1003|(1:(2:1006|(2:1014|(1:1016)(1:1017))(2:1010|(1:1012)(1:1013))))(1:(37:1920|(3:1922|(1:1924)(2:1931|(1:1933)(2:1934|(1:1936)(5:1937|(1:1949)(1:1941)|1942|(1:1948)(1:1946)|1947)))|1925)(2:1950|(8:1952|(1:1954)(2:1972|(1:1974)(12:1975|(2:1977|(2:1979|(6:1981|1956|(2:1958|(2:1960|(3:1964|1965|(2:1967|(1:1969)(1:1970)))))|1971|1965|(0)))(1:1997))(1:1998)|1982|(1:1996)(1:1986)|1987|(1:1995)(1:1993)|1994|1956|(0)|1971|1965|(0)))|1955|1956|(0)|1971|1965|(0))(1:1999))|1926|(1:1930)|1019|(1:1023)|1024|(6:1026|(1:1028)(1:1902)|1029|(1:1031)(1:1901)|1032|(1:1036))(2:1903|(5:1908|(1:1910)(1:1916)|1911|(1:1913)(1:1915)|1914)(1:1907))|1037|(27:1039|(1:(2:1044|(22:1046|(1:1048)|1050|1051|(11:1053|(1:1055)(1:1297)|1056|(3:(1:1059)|1060|(1:1062))|1063|(1:1065)(1:1296)|1066|(1:1068)(1:1295)|1069|(2:1071|(1:1074))|1075)(2:1298|(1:1300)(3:(6:1302|(1:1304)(1:1873)|1305|(1:1307)(1:1872)|(1:1309)(1:1871)|1310)(1:1874)|1311|(4:1819|(7:1835|(2:1863|(1:1865)(1:(2:1867|(1:1869))(1:1870)))(1:1839)|1840|(2:1842|(3:1846|(1:1848)(1:1850)|1849))(2:1860|(1:1862))|1851|(1:1859)(1:1855)|1856)(2:1825|(2:1834|1831)(1:1829))|1830|1831)(3:1315|(1:1317)(2:1319|(2:1321|(1:1323)(2:1324|(1:1326)(3:1327|(2:1329|(1:1331)(2:1332|(1:1334)(2:1335|(1:1337)(2:1338|(2:1340|(1:1342)(1:1343))))))(2:1345|(3:1349|(1:1355)(1:1353)|1354))|1344)))(12:1356|(1:1358)(1:1818)|1359|(2:1373|(2:1375|(9:1377|(8:1379|(1:1381)(3:1811|(1:1813)(1:1815)|1814)|(1:1383)(7:1394|(4:1396|(4:1398|(2:1400|(2:1402|(1:1404)(2:1408|(1:1410)(1:1411))))|1412|(1:1414)(2:1415|(1:1417)(2:1418|(1:1420)(1:1421))))(1:1422)|1405|1406)(2:1423|(8:1434|(1:(2:1449|(23:1480|(1:1810)(1:1488)|1489|(6:1564|(2:1566|(5:1568|(1:1570)|1803|(1:1805)|1807))|1809|1572|(8:1581|(2:1583|(5:1585|(4:1587|(1:1589)|1591|(2:1593|(1:1595)))|1596|1591|(0))(2:1597|(4:1604|(2:1606|(2:1611|(1:1613)(2:1614|(1:1616)(1:1617))))|1618|(2:1657|(3:1659|(2:1661|(1:1663)(1:1665))(2:1666|(1:1668)(1:1669))|1664)(2:1670|(3:1672|(3:(1:1675)(1:1679)|1676|1677)(3:1680|(1:1682)(1:1684)|1683)|1678)(5:1685|(5:1687|(2:1689|(3:1691|(1:1693)(1:1706)|1694))|1707|(0)(0)|1694)(2:1708|(1:1710)(2:1711|(2:1713|(1:1718)(1:1717))(2:1719|(2:1721|(1:1726)(1:1725))(2:1727|(1:1729)(2:1730|(1:1732)(2:1733|(1:1735)(2:1736|(3:1751|(4:1759|(1:1761)|1762|(2:1764|(3:1766|(1:1768)(1:1770)|1769)))(2:1755|(1:1757))|1758)(2:1740|(4:1742|(2:1744|(1:1746))(1:1749)|1747|1748)(1:1750)))))))))|1695|(2:1700|(2:1702|(1:1704)))|1699)))(4:1622|(1:1624)(2:1645|(1:1647)(2:1648|(1:1650)(2:1651|(2:1653|(1:1655)(1:1656)))))|1625|(3:1637|(3:1639|(1:1641)(1:1643)|1642)|1644)(4:1629|(1:1631)|(1:1635)|1636)))(1:1603)))|1771|(1:1773)(1:1802)|1774|(7:1776|(3:1793|(1:1795)|1796)(2:1780|(1:1782))|1783|(1:1785)(1:1792)|1786|(2:1788|(1:1790))|1791)|1797|(2:1799|(1:1801)))|1580)|1499|(1:1501)|1502|(2:1510|(16:1512|(1:1516)|1517|1518|1519|(1:1555)(5:1525|1526|1527|1528|1529)|1530|(1:1534)|1535|(4:1537|(1:1539)|1540|(1:1542)(1:1543))|1544|1442|1385|(1:1387)(2:1390|(1:1392)(2:1393|1389))|1388|1389))|1556|1518|1519|(2:1521|1551)|1555|1530|(2:1532|1534)|1535|(0)|1544|1442|1385|(0)(0)|1388|1389)(4:1455|(2:1457|(3:(1:1460)(1:1466)|1461|1462)(3:1467|(1:1469)(1:1471)|1470))(2:1472|(2:1477|(1:1479))(1:1476))|1463|(1:1465)))(1:1448))(1:1440)|1441|1442|1385|(0)(0)|1388|1389)(3:1427|(1:1433)(1:1431)|1432))|1407|1385|(0)(0)|1388|1389)|1384|1385|(0)(0)|1388|1389)|1816|(0)(0)|1384|1385|(0)(0)|1388|1389)))|1817|1816|(0)(0)|1384|1385|(0)(0)|1388|1389))|1318)))|1076|(3:1092|(1:1096)|1097)|1098|(10:1100|(1:1102)(2:1288|(1:1290)(2:1291|(1:1293)))|1103|(3:1279|(1:1287)(1:1285)|1286)(6:1107|(3:1109|(1:(1:1112)(1:1254))(1:1255)|1113)(9:1256|(1:1258)(2:1272|(1:1274)(2:1275|(1:1277)(1:1278)))|1259|(1:1261)(1:1271)|1262|(1:1264)(1:1270)|1265|(1:1267)(1:1269)|1268)|1114|(2:1119|(3:1121|(1:1123)(2:1214|(1:1216)(2:1217|(4:1219|(3:1221|(1:1223)(1:1227)|1224)(2:1228|(3:1230|(1:1242)(1:1234)|1235)(3:1243|(1:1251)(1:1249)|1250))|1225|1226)(1:1252)))|1124))|1253|1124)|1125|(2:1129|(1:1131)(1:(4:1133|(1:1135)|1136|(1:1138))))|1139|1140|(2:1143|(1:1145)(88:1146|(5:1148|(4:1150|(1:1152)|1153|(4:1155|1156|(1:1160)|1161))(2:1163|(4:1165|(1:1167)|1168|(1:1170)(1:1171))(4:1172|(1:1181)(3:1176|(1:1178)(1:1180)|1179)|(2:1158|1160)|1161))|1162|(0)|1161)(5:1182|(4:1184|(1:1186)(2:1187|(1:1189)(2:1190|(2:1204|(4:1206|(1:1208)|1209|(1:1211)(1:1212))(1:1213))(2:1194|(1:1196)(2:1197|(1:1199)(3:1200|(1:1202)|1203)))))|(0)|1161)|1156|(0)|1161)|83|(4:85|(1:87)(1:954)|88|(1:90)(1:953))(1:955)|91|(3:93|(1:95)(1:951)|96)(1:952)|97|(1:99)(1:950)|100|(3:102|(1:104)(1:106)|105)|107|(2:109|(1:111)(1:937))(2:938|(2:940|(2:942|(1:944)(1:945))(2:946|(1:948)(1:949))))|112|(1:936)(1:120)|121|(1:(4:899|(1:901)(2:905|(1:907))|902|(1:904))(2:908|(2:910|(1:912))(2:913|(2:915|(1:917))(2:918|(4:920|(2:922|(1:924)(1:928))(1:929)|925|(1:927))))))(4:125|(1:127)|128|(1:130))|131|(1:133)|134|135|136|(1:138)|139|(1:141)|142|(6:144|145|146|147|(1:149)(1:891)|150)(1:895)|151|(1:153)(1:890)|154|(1:156)|157|(1:889)(1:163)|164|(1:166)(1:888)|167|(1:887)(1:171)|172|173|(5:860|(1:862)(1:885)|863|(2:864|(5:866|(1:868)(1:882)|869|(2:880|881)(2:877|878)|879)(1:883))|884)(9:177|(1:179)(1:859)|180|181|(1:183)(1:858)|184|(1:186)(1:857)|187|(2:188|(5:190|(1:192)(1:206)|193|(2:204|205)(2:201|202)|203)(1:207)))|208|(1:210)(1:856)|211|(1:213)|214|(1:222)|223|(2:225|(1:227)(1:228))|229|(3:231|(1:233)(1:718)|234)(1:(7:753|(4:755|(1:757)(1:852)|758|759)(1:853)|(6:761|(1:763)(1:850)|764|(3:766|(1:768)(1:844)|769)(3:845|(1:847)(1:849)|848)|770|771)(1:851)|772|(2:774|(4:776|(3:778|(1:780)(1:782)|781)|783|(3:785|(1:787)(1:789)|788))(5:790|(3:792|(1:794)(1:796)|795)|797|(3:799|(1:801)(1:803)|802)|804))|805|(2:807|(6:809|(1:811)|812|(3:814|(1:816)(1:818)|817)|819|(3:821|(1:823)(1:825)|824))(7:826|(1:828)|829|(3:831|(1:833)(1:835)|834)|836|(3:838|(1:840)(1:842)|841)|843)))(2:725|(1:752)(6:737|(1:751)(2:741|(1:743)(1:750))|744|(1:746)(1:749)|747|748)))|235|(1:717)(1:255)|256|(14:258|(1:284)(1:262)|263|(1:267)|268|(1:270)|271|(1:273)|274|(1:276)|277|(1:279)(1:283)|280|(1:282))|(7:(1:287)|288|(1:290)|291|(1:304)(1:295)|296|(1:300))|305|(1:716)(1:309)|310|(3:316|(1:318)(1:320)|319)|321|(3:(1:651)(1:326)|327|(2:328|(1:330)(1:331)))(1:(16:678|679|(2:683|(12:685|686|687|688|689|690|691|692|693|(1:703)(1:697)|698|(2:699|(1:701)(1:702))))|712|686|687|688|689|690|691|692|693|(1:695)|703|698|(3:699|(0)(0)|701))(2:655|(4:660|(1:670)(1:664)|665|(2:666|(1:668)(1:669)))(1:659)))|332|(1:334)|335|336|337|(1:339)(1:649)|340|341|342|343|(2:345|(1:361)(6:349|350|351|352|353|354))|362|363|(4:615|616|(3:618|(2:641|642)|639)|643)|365|(2:613|614)(5:369|(3:603|(1:605)|380)|373|(1:599)(1:379)|380)|381|(8:582|(2:585|586)|587|588|589|(1:591)(1:595)|592|593)(6:385|(2:387|(1:391))|392|393|394|395)|396|397|398|399|400|(9:(8:405|(1:407)|408|(1:410)|411|(1:453)(1:(2:447|(1:449)(1:450))(2:422|(1:424)(2:430|(1:432)(2:433|(3:435|(1:(1:438)(1:440))(1:441)|439)(1:442)))))|425|(2:427|(1:429)))|454|(3:458|(1:(1:467)(2:460|(1:462)(2:463|464)))|(1:466))|468|(3:472|(1:(1:481)(2:474|(1:476)(2:477|478)))|(1:480))|482|(2:488|(1:490))|491|(4:495|(1:497)|498|499))(9:(8:520|(1:522)|523|(4:525|(1:527)|528|(1:530))|531|(1:533)|534|(1:536)(2:537|(1:539)))|540|(4:544|(1:546)|547|548)|549|(4:553|(1:555)|556|557)|558|(4:562|(1:564)|565|566)|567|(1:571))|500|(3:(1:514)(1:509)|510|(1:512)(1:513))|515|516))|1142)|1294|1103|(1:1105)|1279|(1:1281)|1287|1286|1125|(3:1127|1129|(0)(0))|1139|1140|(0)|1142)))|1875|(2:1877|(2:1879|(22:1881|(1:1883)|1050|1051|(0)(0)|1076|(10:1078|1080|1082|1084|1086|1088|1090|1092|(2:1094|1096)|1097)|1098|(0)|1294|1103|(0)|1279|(0)|1287|1286|1125|(0)|1139|1140|(0)|1142)))|1885|(22:1887|(1:1889)|1050|1051|(0)(0)|1076|(0)|1098|(0)|1294|1103|(0)|1279|(0)|1287|1286|1125|(0)|1139|1140|(0)|1142)|1891|(1:1893)|1051|(0)(0)|1076|(0)|1098|(0)|1294|1103|(0)|1279|(0)|1287|1286|1125|(0)|1139|1140|(0)|1142)|1895|(2:1897|(1:1899))|1875|(0)|1885|(0)|1891|(0)|1051|(0)(0)|1076|(0)|1098|(0)|1294|1103|(0)|1279|(0)|1287|1286|1125|(0)|1139|1140|(0)|1142))|1018|1019|(2:1021|1023)|1024|(0)(0)|1037|(0)|1895|(0)|1875|(0)|1885|(0)|1891|(0)|1051|(0)(0)|1076|(0)|1098|(0)|1294|1103|(0)|1279|(0)|1287|1286|1125|(0)|1139|1140|(0)|1142)|82|83|(0)(0)|91|(0)(0)|97|(0)(0)|100|(0)|107|(0)(0)|112|(1:114)|930|932|936|121|(1:123)|(0)(0)|131|(0)|134|135|136|(0)|139|(0)|142|(0)(0)|151|(0)(0)|154|(0)|157|(1:159)|889|164|(0)(0)|167|(1:169)|887|172|173|(1:175)|860|(0)(0)|863|(3:864|(0)(0)|879)|884|208|(0)(0)|211|(0)|214|(68:216|218|220|222|223|(0)|229|(0)(0)|235|(1:237)|717|256|(0)|(0)|305|(1:307)|716|310|(49:312|314|316|(0)(0)|319|321|(0)(0)|332|(0)|335|336|337|(0)(0)|340|341|342|343|(0)|362|363|(0)|365|(1:367)|607|609|611|613|614|381|(1:383)|580|582|(2:585|586)|587|588|589|(0)(0)|592|593|396|397|398|399|400|(0)(0)|500|(6:502|504|(1:507)|514|510|(0)(0))|515|516)|714|314|316|(0)(0)|319|321|(0)(0)|332|(0)|335|336|337|(0)(0)|340|341|342|343|(0)|362|363|(0)|365|(0)|607|609|611|613|614|381|(0)|580|582|(0)|587|588|589|(0)(0)|592|593|396|397|398|399|400|(0)(0)|500|(0)|515|516)|854|218|220|222|223|(0)|229|(0)(0)|235|(0)|717|256|(0)|(0)|305|(0)|716|310|(0)|714|314|316|(0)(0)|319|321|(0)(0)|332|(0)|335|336|337|(0)(0)|340|341|342|343|(0)|362|363|(0)|365|(0)|607|609|611|613|614|381|(0)|580|582|(0)|587|588|589|(0)(0)|592|593|396|397|398|399|400|(0)(0)|500|(0)|515|516) */
    /* JADX WARN: Can't wrap try/catch for region: R(15:(2:678|679)|(2:683|(12:685|686|687|688|689|690|691|692|693|(1:703)(1:697)|698|(2:699|(1:701)(1:702))))|712|686|687|688|689|690|691|692|693|(1:695)|703|698|(3:699|(0)(0)|701)) */
    /* JADX WARN: Can't wrap try/catch for region: R(16:678|679|(2:683|(12:685|686|687|688|689|690|691|692|693|(1:703)(1:697)|698|(2:699|(1:701)(1:702))))|712|686|687|688|689|690|691|692|693|(1:695)|703|698|(3:699|(0)(0)|701)) */
    /* JADX WARN: Code restructure failed: missing block: B:1049:0x062d, code lost:
    
        if (r3.reply_to_msg_id == 0) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1571:0x0b2c, code lost:
    
        if (r42.id == r14) goto L574;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1590:0x0b81, code lost:
    
        if (r51.P != false) goto L594;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1705:0x0f5f, code lost:
    
        if (ca7.P2(r51.f1.k.rich_message.blocks.get(0)) != false) goto L773;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1806:0x0b3a, code lost:
    
        if (ve2.n0(r51.g2) == false) goto L574;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1808:0x0b42, code lost:
    
        if (zr4.l(r51.f1) != false) goto L574;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1884:0x0653, code lost:
    
        if (r2.post_messages == false) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1890:0x065f, code lost:
    
        if (r2.kicked != false) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1894:0x0669, code lost:
    
        if (r51.P == false) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1900:0x0639, code lost:
    
        if (r51.S0 != 0) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:573:0x24eb, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:596:0x2481, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:597:0x2482, code lost:
    
        r8 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:606:0x23f6, code lost:
    
        if (ve2.g(r51.F0, r51.g2) != false) goto L1756;
     */
    /* JADX WARN: Code restructure failed: missing block: B:645:0x24f3, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:646:0x24f4, code lost:
    
        r14 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:647:0x235d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:706:0x220c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:707:0x220d, code lost:
    
        r8 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:708:0x220f, code lost:
    
        r2 = r42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:709:0x2215, code lost:
    
        lf4.f(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:710:0x2212, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:896:0x1a48, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:897:0x1a49, code lost:
    
        r32 = 36.0f;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1026:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x17a0  */
    /* JADX WARN: Removed duplicated region for block: B:1039:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:1053:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:1078:0x12d3  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x17bd  */
    /* JADX WARN: Removed duplicated region for block: B:1100:0x134e  */
    /* JADX WARN: Removed duplicated region for block: B:1105:0x1378  */
    /* JADX WARN: Removed duplicated region for block: B:1127:0x150f  */
    /* JADX WARN: Removed duplicated region for block: B:1131:0x1520  */
    /* JADX WARN: Removed duplicated region for block: B:1132:0x1529  */
    /* JADX WARN: Removed duplicated region for block: B:1143:0x1567  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x185c  */
    /* JADX WARN: Removed duplicated region for block: B:1158:0x16c8  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x1880  */
    /* JADX WARN: Removed duplicated region for block: B:1281:0x14da  */
    /* JADX WARN: Removed duplicated region for block: B:1298:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x1947  */
    /* JADX WARN: Removed duplicated region for block: B:1383:0x097e  */
    /* JADX WARN: Removed duplicated region for block: B:1387:0x11b5  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x195b  */
    /* JADX WARN: Removed duplicated region for block: B:1390:0x11c5  */
    /* JADX WARN: Removed duplicated region for block: B:1394:0x0983  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x1960 A[Catch: Exception -> 0x1a48, TryCatch #10 {Exception -> 0x1a48, blocks: (B:136:0x1952, B:139:0x195c, B:141:0x1960, B:142:0x196a, B:144:0x196e), top: B:135:0x1952 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x196e A[Catch: Exception -> 0x1a48, TRY_LEAVE, TryCatch #10 {Exception -> 0x1a48, blocks: (B:136:0x1952, B:139:0x195c, B:141:0x1960, B:142:0x196a, B:144:0x196e), top: B:135:0x1952 }] */
    /* JADX WARN: Removed duplicated region for block: B:1532:0x1141  */
    /* JADX WARN: Removed duplicated region for block: B:1537:0x1152  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x19a9  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x19b2 A[Catch: Exception -> 0x1a46, TryCatch #11 {Exception -> 0x1a46, blocks: (B:147:0x1976, B:150:0x198a, B:151:0x1996, B:154:0x19ac, B:156:0x19b2, B:157:0x19be, B:159:0x19d1, B:161:0x19d7, B:164:0x19e8, B:166:0x19ec, B:167:0x1a26, B:169:0x1a2a, B:171:0x1a31, B:172:0x1a3a, B:888:0x1a05), top: B:146:0x1976 }] */
    /* JADX WARN: Removed duplicated region for block: B:1593:0x0b8f  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x19d1 A[Catch: Exception -> 0x1a46, TryCatch #11 {Exception -> 0x1a46, blocks: (B:147:0x1976, B:150:0x198a, B:151:0x1996, B:154:0x19ac, B:156:0x19b2, B:157:0x19be, B:159:0x19d1, B:161:0x19d7, B:164:0x19e8, B:166:0x19ec, B:167:0x1a26, B:169:0x1a2a, B:171:0x1a31, B:172:0x1a3a, B:888:0x1a05), top: B:146:0x1976 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x19ec A[Catch: Exception -> 0x1a46, TryCatch #11 {Exception -> 0x1a46, blocks: (B:147:0x1976, B:150:0x198a, B:151:0x1996, B:154:0x19ac, B:156:0x19b2, B:157:0x19be, B:159:0x19d1, B:161:0x19d7, B:164:0x19e8, B:166:0x19ec, B:167:0x1a26, B:169:0x1a2a, B:171:0x1a31, B:172:0x1a3a, B:888:0x1a05), top: B:146:0x1976 }] */
    /* JADX WARN: Removed duplicated region for block: B:1693:0x0d81  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x1a2a A[Catch: Exception -> 0x1a46, TryCatch #11 {Exception -> 0x1a46, blocks: (B:147:0x1976, B:150:0x198a, B:151:0x1996, B:154:0x19ac, B:156:0x19b2, B:157:0x19be, B:159:0x19d1, B:161:0x19d7, B:164:0x19e8, B:166:0x19ec, B:167:0x1a26, B:169:0x1a2a, B:171:0x1a31, B:172:0x1a3a, B:888:0x1a05), top: B:146:0x1976 }] */
    /* JADX WARN: Removed duplicated region for block: B:1706:0x0d85  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x1a6c  */
    /* JADX WARN: Removed duplicated region for block: B:1877:0x0643  */
    /* JADX WARN: Removed duplicated region for block: B:1887:0x0659  */
    /* JADX WARN: Removed duplicated region for block: B:1893:0x0667  */
    /* JADX WARN: Removed duplicated region for block: B:1897:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:1903:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:1958:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:1967:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x1c95  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x1cc1  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x1cce  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x1cfa  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x1d22  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x204c  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x2085  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x210f  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x2163  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x2176  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x218e  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x2191  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x21a2  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x2284  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x22a3 A[Catch: Exception -> 0x22f2, TryCatch #7 {Exception -> 0x22f2, blocks: (B:337:0x229d, B:339:0x22a3, B:649:0x22ef), top: B:336:0x229d }] */
    /* JADX WARN: Removed duplicated region for block: B:345:0x2308 A[Catch: Exception -> 0x235d, TryCatch #8 {Exception -> 0x235d, blocks: (B:343:0x2302, B:345:0x2308, B:347:0x230c, B:349:0x2330, B:354:0x2356, B:359:0x2310, B:361:0x2316), top: B:342:0x2302 }] */
    /* JADX WARN: Removed duplicated region for block: B:367:0x23b7 A[Catch: Exception -> 0x24b7, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x24b7, blocks: (B:616:0x2365, B:618:0x2377, B:620:0x237d, B:622:0x2381, B:624:0x2389, B:626:0x238f, B:628:0x2393, B:630:0x2397, B:632:0x239b, B:634:0x239f, B:636:0x23a3, B:641:0x23ad, B:367:0x23b7, B:371:0x23da, B:375:0x23fe, B:377:0x2402, B:379:0x2415, B:383:0x2449, B:387:0x248c, B:389:0x249d, B:391:0x24a3, B:582:0x2453, B:585:0x2459, B:603:0x23e6, B:605:0x23ee, B:609:0x23c1, B:611:0x23c5, B:613:0x23ca), top: B:615:0x2365 }] */
    /* JADX WARN: Removed duplicated region for block: B:383:0x2449 A[Catch: Exception -> 0x24b7, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x24b7, blocks: (B:616:0x2365, B:618:0x2377, B:620:0x237d, B:622:0x2381, B:624:0x2389, B:626:0x238f, B:628:0x2393, B:630:0x2397, B:632:0x239b, B:634:0x239f, B:636:0x23a3, B:641:0x23ad, B:367:0x23b7, B:371:0x23da, B:375:0x23fe, B:377:0x2402, B:379:0x2415, B:383:0x2449, B:387:0x248c, B:389:0x249d, B:391:0x24a3, B:582:0x2453, B:585:0x2459, B:603:0x23e6, B:605:0x23ee, B:609:0x23c1, B:611:0x23c5, B:613:0x23ca), top: B:615:0x2365 }] */
    /* JADX WARN: Removed duplicated region for block: B:402:0x2511  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x2836  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x2875  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x287b  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x2732  */
    /* JADX WARN: Removed duplicated region for block: B:584:0x2457 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:591:0x246d  */
    /* JADX WARN: Removed duplicated region for block: B:595:0x2470  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x2365 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:649:0x22ef A[Catch: Exception -> 0x22f2, TRY_LEAVE, TryCatch #7 {Exception -> 0x22f2, blocks: (B:337:0x229d, B:339:0x22a3, B:649:0x22ef), top: B:336:0x229d }] */
    /* JADX WARN: Removed duplicated region for block: B:652:0x21c3  */
    /* JADX WARN: Removed duplicated region for block: B:695:0x2224  */
    /* JADX WARN: Removed duplicated region for block: B:701:0x2234 A[LOOP:12: B:699:0x222f->B:701:0x2234, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:702:0x2280 A[EDGE_INSN: B:702:0x2280->B:332:0x2280 BREAK  A[LOOP:12: B:699:0x222f->B:701:0x2234], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:719:0x1d5a  */
    /* JADX WARN: Removed duplicated region for block: B:856:0x1cac  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x16e2  */
    /* JADX WARN: Removed duplicated region for block: B:862:0x1be1  */
    /* JADX WARN: Removed duplicated region for block: B:866:0x1c46  */
    /* JADX WARN: Removed duplicated region for block: B:883:0x1c8e A[EDGE_INSN: B:883:0x1c8e->B:884:0x1c8e BREAK  A[LOOP:13: B:864:0x1c41->B:879:0x1c7a], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:885:0x1c02  */
    /* JADX WARN: Removed duplicated region for block: B:888:0x1a05 A[Catch: Exception -> 0x1a46, TryCatch #11 {Exception -> 0x1a46, blocks: (B:147:0x1976, B:150:0x198a, B:151:0x1996, B:154:0x19ac, B:156:0x19b2, B:157:0x19be, B:159:0x19d1, B:161:0x19d7, B:164:0x19e8, B:166:0x19ec, B:167:0x1a26, B:169:0x1a2a, B:171:0x1a31, B:172:0x1a3a, B:888:0x1a05), top: B:146:0x1976 }] */
    /* JADX WARN: Removed duplicated region for block: B:890:0x19ab  */
    /* JADX WARN: Removed duplicated region for block: B:895:0x1994  */
    /* JADX WARN: Removed duplicated region for block: B:899:0x18ac  */
    /* JADX WARN: Removed duplicated region for block: B:908:0x18e1  */
    /* JADX WARN: Removed duplicated region for block: B:938:0x17e7  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x1742  */
    /* JADX WARN: Removed duplicated region for block: B:950:0x1781  */
    /* JADX WARN: Removed duplicated region for block: B:952:0x176c  */
    /* JADX WARN: Removed duplicated region for block: B:955:0x1732  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x1771  */
    /* JADX WARN: Type inference failed for: r0v689 */
    /* JADX WARN: Type inference failed for: r0v690 */
    /* JADX WARN: Type inference failed for: r0v99, types: [android.graphics.drawable.Drawable[]] */
    /* JADX WARN: Type inference failed for: r12v31, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r4v25, types: [android.text.StaticLayout] */
    /* JADX WARN: Type inference failed for: r51v0, types: [android.view.View, xh3] */
    /* JADX WARN: Type inference failed for: r5v243, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r5v244, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r6v113, types: [android.graphics.drawable.Drawable[]] */
    /* JADX WARN: Type inference failed for: r6v120 */
    /* JADX WARN: Type inference failed for: r6v225 */
    /* JADX WARN: Type inference failed for: r6v226 */
    /* JADX WARN: Type inference failed for: r6v227 */
    /* JADX WARN: Type inference failed for: r6v228 */
    /* JADX WARN: Type inference failed for: r7v127, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r7v129, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v55, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r9v65, types: [android.text.SpannableStringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void x() {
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
        TLRPC.DraftMessage draftMessage;
        TLRPC.Chat chat;
        String str2;
        boolean z3;
        CharSequence charSequence2;
        int i3;
        String str3;
        String L0;
        CharSequence charSequence3;
        boolean z4;
        ArrayList<TLRPC.MessageEntity> arrayList;
        TL_iv.RichMessage richMessage;
        int i4;
        boolean z5;
        CharSequence charSequence4;
        CharSequence charSequence5;
        CharSequence charSequence6;
        TLRPC.Chat M0;
        TLRPC.Chat chat2;
        String str4;
        boolean z6;
        ca7 ca7Var;
        String str5;
        CharSequence charSequence7;
        CharSequence charSequence8;
        CharSequence M2;
        CharSequence charSequence9;
        char c2;
        String str6;
        CharSequence charSequence10;
        boolean V;
        char c3;
        int i5;
        String G;
        CharSequence charSequence11;
        ca7 ca7Var2;
        TLRPC.Message message;
        String str7;
        int i6;
        CharSequence l;
        CharSequence charSequence12;
        CharSequence y1;
        pr4 pr4Var;
        TLRPC.User user;
        ca7 ca7Var3;
        TLRPC.User user2;
        CharSequence charSequence13;
        CharSequence L;
        String str8;
        String str9;
        String str10;
        String str11;
        CharSequence charSequence14;
        String str12;
        TLRPC.TL_messageReactions tL_messageReactions;
        ArrayList<TLRPC.MessagePeerReaction> arrayList2;
        CharSequence Z;
        String str13;
        ca7 ca7Var4;
        boolean z7;
        String str14;
        String str15;
        li7 s1;
        String str16;
        String str17;
        String str18;
        CharSequence V2;
        CharSequence charSequence15;
        String str19;
        int i7;
        CharSequence charSequence16;
        CharSequence charSequence17;
        CharSequence charSequence18;
        String str20;
        String str21;
        CharSequence k;
        CharSequence charSequence19;
        int i8;
        boolean z8;
        String str22;
        String str23;
        String str24;
        String str25;
        boolean z9;
        boolean z10;
        ca7 ca7Var5;
        TLRPC.Message message2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        ca7 ca7Var6;
        int i9;
        int i10;
        int x;
        byte b;
        boolean z11;
        float f3;
        float f4;
        float f5;
        float f6;
        int M;
        int M3;
        int M4;
        int i11;
        ImageReceiver[] imageReceiverArr;
        int i12;
        int i13;
        k7d k7dVar;
        float f7;
        boolean z12;
        int max;
        boolean W;
        int M5;
        int i14;
        ImageReceiver[] imageReceiverArr2;
        ca7 ca7Var7;
        CharSequence charSequence20;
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
        CharSequence charSequence21;
        CharSequence charSequence22;
        CharSequence charSequence23;
        CharSequence y12;
        ca7 ca7Var8;
        k7d k7dVar2;
        float f8;
        int M6;
        int M7;
        k7d k7dVar3;
        int M8;
        StaticLayout staticLayout3;
        CharSequence y13;
        boolean z14;
        CharSequence charSequence24;
        String str26;
        SpannableStringBuilder N;
        if (this.j0) {
            return;
        }
        if (this.N0 && !this.I4.a() && this.J0 == 0 && this.K0 == 0 && this.h2 == null) {
            return;
        }
        if (!this.r2) {
            boolean z15 = uma.a;
        }
        jwb.A0[0].setTextSize(am.M(17.0f));
        jwb.B0[0].setTextSize(am.M(17.0f));
        jwb.E0[0].setTextSize(am.M(16.0f));
        jwb.G0[0].setTextSize(am.M(16.0f));
        boolean z16 = true;
        jwb.A0[1].setTextSize(am.M(16.0f));
        jwb.B0[1].setTextSize(am.M(16.0f));
        jwb.E0[1].setTextSize(am.M(15.0f));
        jwb.G0[1].setTextSize(am.M(15.0f));
        TextPaint textPaint = jwb.E0[1];
        int w0 = jwb.w0(jwb.i9, this.J4);
        textPaint.linkColor = w0;
        textPaint.setColor(w0);
        this.E0 = true;
        this.L4 = (byte) 18;
        this.M0 = 0;
        String str27 = null;
        CharSequence C1 = (W() || !(this.N0 || this.P)) ? null : li7.s1(this.F0).C1(this.H0, getTopicId(), true);
        this.a0 = jwb.E0[this.E0 ? 1 : 0];
        this.G2 = false;
        this.j4 = false;
        this.k4 = false;
        this.l4 = false;
        this.x0 = false;
        this.y0 = false;
        this.p4 = (byte) 0;
        this.z3 = false;
        this.R1 = 0;
        this.S1 = false;
        this.D2 = false;
        boolean z17 = (rjc.D(this.f2) || this.u2) ? false : true;
        this.j2 = -1;
        if (!W()) {
            this.h3 = null;
        }
        setOpenBotButton(false);
        if ((this.r2 || uma.k1) && this.J0 == 0 && !W() && !S()) {
            this.W = false;
            i = 2;
        } else {
            this.W = true;
            i = 1;
        }
        ca7 ca7Var9 = this.f1;
        if (ca7Var9 != null) {
            ca7Var9.i6(false);
        }
        ca7 ca7Var10 = this.f1;
        CharSequence charSequence25 = ca7Var10 != null ? ca7Var10.v : null;
        if (charSequence25 instanceof Spannable) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence25);
            f2 = 16.0f;
            f = 17.0f;
            for (lgc lgcVar : (lgc[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), lgc.class)) {
                spannableStringBuilder.removeSpan(lgcVar);
            }
            for (kgc kgcVar : (kgc[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), kgc.class)) {
                spannableStringBuilder.removeSpan(kgcVar);
            }
            charSequence25 = spannableStringBuilder;
        } else {
            f = 17.0f;
            f2 = 16.0f;
        }
        this.i1 = charSequence25;
        if (this.F) {
            this.z3 = true;
            z = false;
            z17 = false;
        } else {
            z = true;
        }
        sh3 sh3Var = this.G0;
        boolean z18 = z;
        if (sh3Var != null) {
            if (sh3Var.g == 2) {
                this.G2 = true;
                if (this.r2 || uma.k1) {
                    this.K2 = am.M(12.5f);
                    if (jh6.a0) {
                        this.J2 = (getMeasuredWidth() - am.M(this.I + 6)) - jwb.Z0.getIntrinsicWidth();
                        this.x2 = am.M(22.0f);
                    } else {
                        this.J2 = am.M(this.I + 6);
                        this.x2 = jwb.Z0.getIntrinsicWidth() + am.M(this.I + 10);
                    }
                } else {
                    this.K2 = am.M(16.5f);
                    if (jh6.a0) {
                        this.J2 = (getMeasuredWidth() - am.M(this.I + 4)) - jwb.Z0.getIntrinsicWidth();
                        this.x2 = am.M(18.0f);
                    } else {
                        this.J2 = am.M(this.I + 4);
                        this.x2 = jwb.Z0.getIntrinsicWidth() + am.M(this.I + 8);
                    }
                }
            } else {
                this.j4 = !this.n1 && sh3Var.i;
                if (this.r2 || uma.k1) {
                    if (jh6.a0) {
                        this.x2 = am.M(22.0f);
                    } else {
                        this.x2 = am.M(this.I + 6);
                    }
                } else if (jh6.a0) {
                    this.x2 = am.M(18.0f);
                } else {
                    this.x2 = am.M(this.I + 4);
                }
            }
            sh3 sh3Var2 = this.G0;
            if (sh3Var2.g == 1) {
                L0 = jh6.L0(2131750458);
                sh3 sh3Var3 = this.G0;
                if (sh3Var3.j) {
                    this.a0 = jwb.G0[this.E0 ? 1 : 0];
                    N = N(i, this.f1.v, null);
                    N.setSpan(new pr4(jwb.o9, this.J4), 0, N.length(), 33);
                } else {
                    String str28 = sh3Var3.b;
                    if (str28.length() > 150) {
                        str28 = str28.substring(0, ru7.f2);
                    }
                    N = (this.r2 || uma.k1) ? N(i, str28, L0) : N(i, str28.replace('\n', ' '), L0);
                }
                CharSequence l2 = ay3.l(N, jwb.E0[this.E0 ? 1 : 0].getFontMetricsInt(), false);
                z14 = false;
                charSequence24 = l2;
            } else {
                String str29 = sh3Var2.b;
                if (sh3Var2.j) {
                    this.a0 = jwb.G0[this.E0 ? 1 : 0];
                }
                z14 = true;
                L0 = null;
                charSequence24 = str29;
            }
            c = '\n';
            str16 = jh6.e1(this.G0.h);
            byte b3 = this.G0.d;
            if (b3 != 0) {
                this.G3 = true;
                str26 = String.format("%d", Integer.valueOf(b3));
            } else {
                this.G3 = false;
                str26 = null;
            }
            sh3 sh3Var4 = this.G0;
            int i16 = sh3Var4.k;
            if (i16 == 2) {
                this.Q2 = true;
                this.R2 = true;
                this.S2 = false;
            } else if (i16 == 1) {
                this.Q2 = false;
                this.R2 = true;
                this.S2 = false;
            } else {
                this.S2 = false;
                this.Q2 = false;
                this.R2 = false;
            }
            this.t3 = false;
            charSequence16 = sh3Var4.a;
            charSequence19 = charSequence24;
            z16 = z14;
            str20 = str26;
            str19 = null;
            str3 = null;
            z5 = z18;
            charSequence15 = "";
            i7 = -1;
        } else {
            c = '\n';
            if (this.r2 || uma.k1) {
                if (jh6.a0) {
                    this.x2 = am.M(22.0f);
                } else {
                    this.x2 = am.M(this.I + 6);
                }
            } else if (jh6.a0) {
                this.x2 = am.M(18.0f);
            } else {
                this.x2 = am.M(this.I + 4);
            }
            TLRPC.EncryptedChat encryptedChat = this.h2;
            int i17 = this.J0;
            if (encryptedChat != null) {
                if (i17 == 0) {
                    this.G2 = true;
                    if (this.r2 || uma.k1) {
                        this.K2 = am.M(12.5f);
                        if (jh6.a0) {
                            this.J2 = (getMeasuredWidth() - am.M(this.I + 6)) - jwb.Z0.getIntrinsicWidth();
                            this.x2 = am.M(22.0f);
                        } else {
                            this.J2 = am.M(this.I + 6);
                            this.x2 = jwb.Z0.getIntrinsicWidth() + am.M(this.I + 10);
                        }
                    } else {
                        this.K2 = am.M(16.5f);
                        if (jh6.a0) {
                            this.J2 = (getMeasuredWidth() - am.M(this.I + 4)) - jwb.Z0.getIntrinsicWidth();
                            this.x2 = am.M(18.0f);
                        } else {
                            this.J2 = am.M(this.I + 4);
                            this.x2 = jwb.Z0.getIntrinsicWidth() + am.M(this.I + 8);
                        }
                    }
                }
            } else if (i17 == 0 && !this.P) {
                TLRPC.Chat chat3 = this.g2;
                if (chat3 != null) {
                    long c4 = fi3.c(chat3);
                    TLRPC.Chat chat4 = this.g2;
                    if (chat4.scam) {
                        this.p4 = (byte) 1;
                        jwb.f1.a();
                    } else if (chat4.fake) {
                        this.p4 = (byte) 2;
                        jwb.g1.a();
                    } else if (fi3.f(chat4.emoji_status) != 0) {
                        this.l4 = true;
                        this.D2 = true;
                        nm nmVar = this.n4;
                        nmVar.a = jh6.a0;
                        nmVar.j(fi3.f(this.g2.emoji_status), false);
                        this.n4.m(fi3.A(this.g2.emoji_status), false);
                    } else {
                        boolean z19 = this.n1;
                        this.j4 = !z19 && this.g2.verified;
                        this.k4 = (z19 || this.g2.bot_verification_icon == 0) ? false : true;
                    }
                    charSequence = charSequence25;
                    j = c4;
                    str = "%d";
                } else {
                    TLRPC.User user3 = this.f2;
                    if (user3 != null) {
                        j = fi3.c(user3);
                        TLRPC.User user4 = this.f2;
                        if (user4.scam) {
                            this.p4 = (byte) 1;
                            jwb.f1.a();
                        } else if (user4.fake) {
                            this.p4 = (byte) 2;
                            jwb.g1.a();
                        } else {
                            if (this.h2 == null) {
                                charSequence = charSequence25;
                                if (fi3.B(this.H0)) {
                                    str = "%d";
                                } else {
                                    str = "%d";
                                    if (li7.s1(this.F0).r2(this.f2.id)) {
                                        this.p4 = (byte) 3;
                                        jwb.h1.a();
                                        if (this.p4 != 3) {
                                            li7.s1(this.F0);
                                            if (li7.F2(this.f2)) {
                                                long j2 = djc.h(this.F0).n;
                                                long j3 = this.f2.id;
                                                if (j2 != j3 && j3 != 0) {
                                                    z2 = true;
                                                    this.l4 = z2;
                                                    if (z2) {
                                                        Long i18 = rjc.i(this.f2);
                                                        nm nmVar2 = this.n4;
                                                        nmVar2.a = jh6.a0;
                                                        if (i18 != null) {
                                                            this.D2 = true;
                                                            nmVar2.j(i18.longValue(), false);
                                                            this.n4.m(fi3.A(this.f2.emoji_status), false);
                                                        } else {
                                                            this.D2 = true;
                                                            nmVar2.g(ss8.d().e, false);
                                                            this.n4.m(false, false);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        z2 = false;
                                        this.l4 = z2;
                                        if (z2) {
                                        }
                                    }
                                }
                            } else {
                                str = "%d";
                                charSequence = charSequence25;
                            }
                            boolean z20 = this.n1;
                            this.j4 = !z20 && this.f2.verified;
                            this.k4 = (z20 || rjc.D(this.f2) || this.f2.bot_verification_icon == 0) ? false : true;
                            if (this.p4 != 3) {
                            }
                            z2 = false;
                            this.l4 = z2;
                            if (z2) {
                            }
                        }
                        str = "%d";
                        charSequence = charSequence25;
                        if (this.p4 != 3) {
                        }
                        z2 = false;
                        this.l4 = z2;
                        if (z2) {
                        }
                    } else {
                        str = "%d";
                        charSequence = charSequence25;
                        j = 0;
                    }
                }
                if (j != 0 && this.k4) {
                    this.o4.j(j, false);
                }
                i2 = this.R0;
                if (i2 == 0 && (ca7Var6 = this.f1) != null) {
                    i2 = ca7Var6.k.date;
                }
                if (!this.P) {
                    boolean z21 = rx6.d0(this.F0).U(this.H0, (long) getTopicId()) != null;
                    this.k2 = z21;
                    TLRPC.DraftMessage T = !z21 ? rx6.d0(this.F0).T(this.H0, getTopicId()) : null;
                    this.l2 = T;
                    if (T != null && TextUtils.isEmpty(T.message)) {
                        this.l2 = null;
                    }
                } else if (this.N0 || this.s0) {
                    boolean z22 = rx6.d0(this.F0).U(this.H0, (long) getTopicId()) != null;
                    this.k2 = z22;
                    this.l2 = !z22 ? rx6.d0(this.F0).T(this.H0, 0L) : null;
                } else {
                    this.k2 = false;
                    this.l2 = null;
                }
                if (!this.k2) {
                    TLRPC.DraftMessage draftMessage2 = this.l2;
                    if (draftMessage2 != null) {
                        if (draftMessage2 != null && TextUtils.isEmpty(draftMessage2.message)) {
                            TLRPC.DraftMessage draftMessage3 = this.l2;
                            if (draftMessage3.rich_message == null) {
                                TLRPC.InputReplyTo inputReplyTo = draftMessage3.reply_to;
                                if (inputReplyTo != null) {
                                }
                                this.l2 = null;
                                this.k2 = false;
                                str2 = "d ";
                                if (!W()) {
                                    this.l2 = null;
                                    this.k2 = false;
                                    this.V = true;
                                    j0();
                                    L0 = ve2.p0(this.g2) ? null : am.V(getMessageNameString());
                                    if (ve2.p0(this.g2)) {
                                        if (i == 1) {
                                            i = 2;
                                        }
                                        L0 = null;
                                        if (i == 3) {
                                            i = 4;
                                        }
                                    }
                                    charSequence5 = P();
                                    ca7 ca7Var11 = this.f1;
                                    String R = this.f1 != null ? R(i, L0, ca7Var11 != null ? li7.s1(ca7Var11.K1).E1(this.f1.k.restriction_reason) : null, true) : "";
                                    String str30 = R;
                                    if (this.e0) {
                                        int length = R.length();
                                        str30 = R;
                                        str30 = R;
                                        if (length >= 0 && L0 != null) {
                                            ?? valueOf = SpannableStringBuilder.valueOf(R);
                                            valueOf.setSpan(new pr4(jwb.X8, this.J4), 0, Math.min(valueOf.length(), L0.length() + 1), 0);
                                            str30 = valueOf;
                                        }
                                    }
                                    this.a0 = jwb.E0[this.E0 ? 1 : 0];
                                    str3 = null;
                                    z5 = z18;
                                    charSequence4 = "";
                                    i4 = -1;
                                    str27 = str30;
                                } else if (TextUtils.isEmpty(this.I0)) {
                                    if (C1 != null) {
                                        this.i2 = C1;
                                        int intValue = li7.s1(this.F0).D1(this.H0, getTopicId()).intValue();
                                        this.j2 = intValue;
                                        jab u0 = jwb.u0(intValue);
                                        int M9 = u0 != null ? am.M(3.0f) + u0.getIntrinsicWidth() : 0;
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                        CharSequence replace = TextUtils.replace(C1, new String[]{"..."}, new String[]{""});
                                        i3 = this.j2 == 5 ? replace.toString().indexOf("**oo**") : -1;
                                        if (i3 >= 0) {
                                            spannableStringBuilder2.append(replace).setSpan(new vh3(jwb.u0(this.j2).getIntrinsicWidth()), i3, i3 + 6, 0);
                                        } else {
                                            spannableStringBuilder2.append((CharSequence) " ").append(replace).setSpan(new vh3(M9), 0, 1, 0);
                                        }
                                        z3 = false;
                                        charSequence2 = spannableStringBuilder2;
                                    } else {
                                        this.i2 = null;
                                        this.j2 = -1;
                                        z3 = true;
                                        charSequence2 = "";
                                        i3 = -1;
                                    }
                                    if (this.k2 || this.l2 != null) {
                                        str3 = null;
                                        L0 = jh6.L0(2131751301);
                                        TLRPC.DraftMessage draftMessage4 = this.l2;
                                        if (draftMessage4 == null || !TextUtils.isEmpty(draftMessage4.message) || this.l2.rich_message != null) {
                                            TLRPC.DraftMessage draftMessage5 = this.l2;
                                            if (draftMessage5 != null && (richMessage = draftMessage5.rich_message) != null) {
                                                charSequence3 = ca7.e0(richMessage, ru7.f2);
                                            } else if (this.k2) {
                                                charSequence3 = jh6.L0(2131753967);
                                            } else if (draftMessage5 != null) {
                                                String str31 = draftMessage5.message;
                                                int length2 = str31.length();
                                                charSequence3 = str31;
                                                if (length2 > 150) {
                                                    charSequence3 = str31.subSequence(0, ru7.f2);
                                                }
                                            } else {
                                                charSequence3 = "";
                                            }
                                            SpannableString spannableString = new SpannableString(charSequence3);
                                            TLRPC.DraftMessage draftMessage6 = this.l2;
                                            if (draftMessage6 != null) {
                                                rx6.i(draftMessage6, spannableString);
                                                TLRPC.DraftMessage draftMessage7 = this.l2;
                                                if (draftMessage7 != null && (arrayList = draftMessage7.entities) != null) {
                                                    TextPaint textPaint2 = this.a0;
                                                    rx6.a(textPaint2 == null ? null : textPaint2.getFontMetricsInt(), spannableString, arrayList);
                                                }
                                            } else if (this.k2) {
                                                spannableString.setSpan(new pr4(jwb.p9, this.J4), 0, spannableString.length(), 33);
                                            }
                                            SpannableStringBuilder N2 = N(i, am.M2(spannableString), L0);
                                            if ((this.r2 || uma.k1) && !S()) {
                                                z4 = false;
                                            } else {
                                                z4 = false;
                                                N2.setSpan(new pr4(jwb.j9, this.J4), 0, L0.length() + 1, 33);
                                            }
                                            charSequence6 = ay3.l(N2, jwb.E0[this.E0 ? 1 : 0].getFontMetricsInt(), z4);
                                        } else if ((this.r2 || uma.k1) && !S()) {
                                            charSequence4 = charSequence2;
                                            i4 = i3;
                                            z5 = z18;
                                            charSequence5 = "";
                                            str27 = null;
                                            z16 = false;
                                        } else {
                                            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(L0);
                                            valueOf2.setSpan(new pr4(jwb.j9, this.J4), 0, L0.length(), 33);
                                            charSequence6 = valueOf2;
                                        }
                                        CharSequence charSequence26 = charSequence6;
                                        charSequence4 = charSequence2;
                                        charSequence5 = charSequence26;
                                        i4 = i3;
                                        z5 = z18;
                                        str27 = null;
                                        z16 = false;
                                    } else {
                                        if (this.h1) {
                                            this.a0 = jwb.G0[this.E0 ? 1 : 0];
                                            Z = jh6.L0(2131749024);
                                        } else {
                                            ca7 ca7Var12 = this.f1;
                                            if (ca7Var12 != null) {
                                                String E1 = li7.s1(ca7Var12.K1).E1(this.f1.k.restriction_reason);
                                                long a1 = this.f1.a1();
                                                boolean D = fi3.D(a1);
                                                str3 = null;
                                                int i19 = this.F0;
                                                if (D) {
                                                    li7.s1(i19).X1(Long.valueOf(a1));
                                                    M0 = null;
                                                } else {
                                                    M0 = li7.s1(i19).M0(Long.valueOf(-a1));
                                                }
                                                this.L3 = true;
                                                if (this.j1 == 0 && this.H0 > 0 && this.f1.P3() && (tL_messageReactions = this.f1.k.reactions) != null && (arrayList2 = tL_messageReactions.recent_reactions) != null && !arrayList2.isEmpty() && this.V0 > 0) {
                                                    TLRPC.MessagePeerReaction messagePeerReaction = this.f1.k.reactions.recent_reactions.get(0);
                                                    if (messagePeerReaction.unread) {
                                                        long j4 = messagePeerReaction.peer_id.user_id;
                                                        if (j4 != 0) {
                                                            chat2 = M0;
                                                            if (j4 != djc.h(this.F0).n) {
                                                                sc9 d = sc9.d(messagePeerReaction.reaction);
                                                                this.a0 = jwb.G0[this.E0 ? 1 : 0];
                                                                String str32 = d.f;
                                                                z6 = true;
                                                                if (str32 != null) {
                                                                    str4 = jh6.Z(2131746061, str32);
                                                                } else {
                                                                    String Z2 = jh6.Z(2131746061, "**reaction**");
                                                                    int indexOf = Z2.indexOf("**reaction**");
                                                                    ?? spannableStringBuilder3 = new SpannableStringBuilder(Z2.replace("**reaction**", "d"));
                                                                    long j5 = d.g;
                                                                    TextPaint textPaint3 = this.a0;
                                                                    spannableStringBuilder3.setSpan(new an(j5, textPaint3 == null ? null : textPaint3.getFontMetricsInt()), indexOf, indexOf + 1, 0);
                                                                    str4 = spannableStringBuilder3;
                                                                    z6 = true;
                                                                }
                                                                if (z6) {
                                                                    charSequence8 = str4;
                                                                } else {
                                                                    int i20 = this.j1;
                                                                    if (i20 == 2) {
                                                                        TLRPC.Chat chat5 = this.g2;
                                                                        if (chat5 != null) {
                                                                            if (ve2.T(chat5)) {
                                                                                TLRPC.Chat chat6 = this.g2;
                                                                                if (!chat6.megagroup) {
                                                                                    int i21 = chat6.participants_count;
                                                                                    str11 = i21 != 0 ? jh6.I(i21, "Subscribers") : !ve2.t0(chat6) ? jh6.L0(2131752293).toLowerCase() : jh6.L0(2131752282).toLowerCase();
                                                                                }
                                                                            }
                                                                            TLRPC.Chat chat7 = this.g2;
                                                                            int i22 = chat7.participants_count;
                                                                            str11 = i22 != 0 ? jh6.I(i22, "Members") : chat7.has_geo ? jh6.L0(2131748369) : !ve2.t0(chat7) ? jh6.L0(2131748368).toLowerCase() : jh6.L0(2131748365).toLowerCase();
                                                                        } else {
                                                                            str11 = "";
                                                                        }
                                                                        this.L3 = false;
                                                                        str9 = str11;
                                                                    } else if (i20 == 3 && rjc.D(this.f2)) {
                                                                        am3 am3Var = this.D4;
                                                                        str9 = jh6.L0((am3Var == null || !am3Var.P0) ? 2131745552 : 2131745551);
                                                                    } else {
                                                                        boolean z23 = this.r2;
                                                                        if (!z23 && !uma.k1 && this.K0 != 0) {
                                                                            L = M();
                                                                        } else if (z23 || uma.k1 || this.J0 == 0) {
                                                                            ca7 ca7Var13 = this.f1;
                                                                            if (!(ca7Var13.k instanceof TLRPC.TL_messageService) || (ca7.E4(ca7Var13) && !(this.f1.k.action instanceof TLRPC.TL_messageActionTopicCreate))) {
                                                                                this.V = true;
                                                                                j0();
                                                                                String V3 = (this.r0 || (user2 = this.f2) == null || !user2.self || this.f1.P3()) ? null : am.V(getMessageNameString());
                                                                                if ((!this.r0 || (user = this.f2) == null || user.self || (ca7Var3 = this.f1) == null || !ca7Var3.P3()) && V3 == null && ((ca7Var = this.f1) == null || (message = ca7Var.k) == null || message.guestchat_via_from == null)) {
                                                                                    TLRPC.Chat chat8 = this.g2;
                                                                                    if (chat8 != null) {
                                                                                        long j6 = chat8.id;
                                                                                        if (j6 > 0) {
                                                                                            str5 = "d ";
                                                                                            if (chat2 != null) {
                                                                                            }
                                                                                            if (ve2.T(chat8)) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    str5 = "d ";
                                                                                    TLRPC.User user5 = this.f2;
                                                                                    if (user5 == null || user5.id != 489000 || (ca7Var2 = this.f1) == null || ca7Var2.X0() == null) {
                                                                                        boolean isEmpty = TextUtils.isEmpty(E1);
                                                                                        CharSequence charSequence27 = E1;
                                                                                        if (isEmpty) {
                                                                                            boolean E4 = ca7.E4(this.f1);
                                                                                            ca7 ca7Var14 = this.f1;
                                                                                            if (E4) {
                                                                                                CharSequence charSequence28 = ca7Var14.w;
                                                                                                if (charSequence28 != null) {
                                                                                                    charSequence11 = charSequence28;
                                                                                                    if (ca7Var14.k.action instanceof TLRPC.TL_messageActionTopicCreate) {
                                                                                                        charSequence11 = charSequence28;
                                                                                                    }
                                                                                                    charSequence27 = charSequence11;
                                                                                                    if (ca7Var14.i2[0] instanceof wr4) {
                                                                                                        TLRPC.TL_forumTopic f9 = li7.s1(this.F0).j4.f(-this.f1.A0(), ca7.b2(this.F0, this.f1.k, true));
                                                                                                        charSequence27 = charSequence11;
                                                                                                        if (f9 != null) {
                                                                                                            ((wr4) this.f1.i2[0]).b(f9.icon_color);
                                                                                                            charSequence27 = charSequence11;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                charSequence11 = ca7Var14.v;
                                                                                                charSequence27 = charSequence11;
                                                                                                if (ca7Var14.i2[0] instanceof wr4) {
                                                                                                }
                                                                                            } else {
                                                                                                TLRPC.MessageMedia messageMedia = ca7Var14.k.media;
                                                                                                if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && (messageMedia.photo instanceof TLRPC.TL_photoEmpty) && messageMedia.ttl_seconds != 0) {
                                                                                                    charSequence27 = jh6.L0(2131753932);
                                                                                                } else {
                                                                                                    if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                                                                                        TLRPC.Document document = messageMedia.document;
                                                                                                        if (((document instanceof TLRPC.TL_documentEmpty) || document == null) && messageMedia.ttl_seconds != 0) {
                                                                                                            charSequence27 = messageMedia.voice ? jh6.L0(2131753914) : messageMedia.round ? jh6.L0(2131753925) : jh6.L0(2131753917);
                                                                                                        }
                                                                                                    }
                                                                                                    String str33 = "🎧 ";
                                                                                                    if (getCaptionMessage() == null || (this.f1.k.media instanceof TLRPC.TL_messageMediaPoll)) {
                                                                                                        ca7 ca7Var15 = this.f1;
                                                                                                        TLRPC.Message message3 = ca7Var15.k;
                                                                                                        TLRPC.MessageMedia messageMedia2 = message3.media;
                                                                                                        if (messageMedia2 instanceof TLRPC.TL_messageMediaPaidMedia) {
                                                                                                            int size = ((TLRPC.TL_messageMediaPaidMedia) messageMedia2).extended_media.size();
                                                                                                            if (this.S1) {
                                                                                                                i5 = 1;
                                                                                                                c3 = 0;
                                                                                                                G = size > 1 ? jh6.G(size, "Media", new Object[0]) : jh6.L0(2131753918);
                                                                                                            } else {
                                                                                                                c3 = 0;
                                                                                                                i5 = 1;
                                                                                                                G = size > 1 ? jh6.G(size, "Photos", new Object[0]) : jh6.L0(2131753933);
                                                                                                            }
                                                                                                            Object[] objArr = new Object[i5];
                                                                                                            objArr[c3] = G;
                                                                                                            SpannableStringBuilder U0 = t7b.U0(jh6.Z(2131753934, objArr));
                                                                                                            this.a0 = jwb.G0[this.E0 ? 1 : 0];
                                                                                                            charSequence27 = U0;
                                                                                                        } else if (this.R1 > 1) {
                                                                                                            boolean z24 = this.S1;
                                                                                                            ArrayList arrayList3 = this.g1;
                                                                                                            String G2 = z24 ? jh6.G(arrayList3 == null ? 0 : arrayList3.size(), "Media", new Object[0]) : jh6.G(arrayList3 == null ? 0 : arrayList3.size(), "Photos", new Object[0]);
                                                                                                            this.a0 = jwb.G0[this.E0 ? 1 : 0];
                                                                                                            charSequence27 = G2;
                                                                                                        } else {
                                                                                                            if (messageMedia2 instanceof TLRPC.TL_messageMediaGiveaway) {
                                                                                                                TLRPC.MessageFwdHeader messageFwdHeader = message3.fwd_from;
                                                                                                                if (messageFwdHeader != null) {
                                                                                                                    TLRPC.Peer peer = messageFwdHeader.from_id;
                                                                                                                    if (peer instanceof TLRPC.TL_peerChannel) {
                                                                                                                        V = ve2.U(this.F0, peer.channel_id);
                                                                                                                        charSequence10 = jh6.L0(!V ? 2131753469 : 2131753463);
                                                                                                                    }
                                                                                                                }
                                                                                                                V = ve2.V(this.g2);
                                                                                                                charSequence10 = jh6.L0(!V ? 2131753469 : 2131753463);
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaGiveawayResults) {
                                                                                                                charSequence10 = jh6.L0(2131753379);
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaPoll) {
                                                                                                                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia2;
                                                                                                                TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_messageMediaPoll.poll.question;
                                                                                                                if (tL_textWithEntities2 == null || tL_textWithEntities2.entities == null) {
                                                                                                                    charSequence10 = ei3.a(R.drawable.dialog_media_poll_20, tL_textWithEntities2.text, false);
                                                                                                                } else {
                                                                                                                    SpannableString spannableString2 = new SpannableString(tL_messageMediaPoll.poll.question.text);
                                                                                                                    TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_messageMediaPoll.poll.question;
                                                                                                                    rx6.h(tL_textWithEntities3.entities, tL_textWithEntities3.text, spannableString2, -1);
                                                                                                                    rx6.a(jwb.E0[this.E0 ? 1 : 0].getFontMetricsInt(), spannableString2, tL_messageMediaPoll.poll.question.entities);
                                                                                                                    charSequence10 = ei3.a(R.drawable.dialog_media_poll_20, spannableString2, false);
                                                                                                                }
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                                                                                                                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia2;
                                                                                                                TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_messageMediaToDo.todo.title;
                                                                                                                if (tL_textWithEntities4 == null || tL_textWithEntities4.entities == null) {
                                                                                                                    charSequence10 = ei3.a(R.drawable.dialog_media_checklist_20, tL_textWithEntities4.text, false);
                                                                                                                } else {
                                                                                                                    SpannableString spannableString3 = new SpannableString(tL_messageMediaToDo.todo.title.text);
                                                                                                                    TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_messageMediaToDo.todo.title;
                                                                                                                    rx6.h(tL_textWithEntities5.entities, tL_textWithEntities5.text, spannableString3, -1);
                                                                                                                    rx6.a(jwb.E0[this.E0 ? 1 : 0].getFontMetricsInt(), spannableString3, tL_messageMediaToDo.todo.title.entities);
                                                                                                                    charSequence10 = ei3.a(R.drawable.dialog_media_checklist_20, spannableString3, false);
                                                                                                                }
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaGame) {
                                                                                                                charSequence10 = ei3.a(R.drawable.dialog_media_game_20, messageMedia2.game.title, false);
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaInvoice) {
                                                                                                                charSequence10 = messageMedia2.title;
                                                                                                            } else if (ca7Var15.D == 14) {
                                                                                                                charSequence10 = ah4.q("🎧 ", ca7Var15.x1(true), " - ", this.f1.z1(true));
                                                                                                            } else if (!(messageMedia2 instanceof TLRPC.TL_messageMediaStory) || !messageMedia2.via_mention) {
                                                                                                                if (!ca7Var15.s2() || TextUtils.isEmpty(this.f1.k.message)) {
                                                                                                                    SpannableString spannableString4 = new SpannableString(charSequence);
                                                                                                                    ca7 ca7Var16 = this.f1;
                                                                                                                    if (ca7Var16 != null) {
                                                                                                                        ca7Var16.W5();
                                                                                                                    }
                                                                                                                    ca7 ca7Var17 = this.f1;
                                                                                                                    Pattern pattern = rx6.U1;
                                                                                                                    rx6.h(ca7Var17.k.entities, ca7Var17.v, spannableString4, ru7.m4);
                                                                                                                    ca7 ca7Var18 = this.f1;
                                                                                                                    charSequence9 = spannableString4;
                                                                                                                    if (ca7Var18 != null) {
                                                                                                                        TLRPC.Message message4 = ca7Var18.k;
                                                                                                                        charSequence9 = spannableString4;
                                                                                                                        if (message4 != null) {
                                                                                                                            ArrayList<TLRPC.MessageEntity> arrayList4 = message4.entities;
                                                                                                                            TextPaint textPaint4 = this.a0;
                                                                                                                            rx6.a(textPaint4 == null ? null : textPaint4.getFontMetricsInt(), spannableString4, arrayList4);
                                                                                                                            charSequence9 = spannableString4;
                                                                                                                        }
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    CharSequence charSequence29 = this.f1.c2;
                                                                                                                    int measuredWidth = getMeasuredWidth() - am.M(this.I + 23);
                                                                                                                    ca7 ca7Var19 = this.f1;
                                                                                                                    charSequence9 = charSequence29;
                                                                                                                    if (ca7Var19.b2) {
                                                                                                                        charSequence9 = am.R(charSequence29, (String) ca7Var19.a2.get(0), measuredWidth, this.a0);
                                                                                                                    }
                                                                                                                }
                                                                                                                am.y1(charSequence9, this.f1.a2, this.J4);
                                                                                                                charSequence10 = charSequence9;
                                                                                                            } else if (ca7Var15.O3()) {
                                                                                                                TLRPC.User X1 = li7.s1(this.F0).X1(Long.valueOf(this.f1.A0()));
                                                                                                                if (X1 != null) {
                                                                                                                    str6 = rjc.j(X1);
                                                                                                                    int indexOf2 = str6.indexOf(32);
                                                                                                                    c2 = 0;
                                                                                                                    if (indexOf2 >= 0) {
                                                                                                                        str6 = str6.substring(0, indexOf2);
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    c2 = 0;
                                                                                                                    str6 = "";
                                                                                                                }
                                                                                                                Object[] objArr2 = new Object[1];
                                                                                                                objArr2[c2] = str6;
                                                                                                                charSequence10 = jh6.Z(2131744012, objArr2);
                                                                                                            } else {
                                                                                                                charSequence10 = jh6.L0(2131744189);
                                                                                                            }
                                                                                                            ca7 ca7Var20 = this.f1;
                                                                                                            if (ca7Var20.k.media == null || ca7Var20.G3()) {
                                                                                                                TL_iv.RichMessage richMessage2 = this.f1.k.rich_message;
                                                                                                                charSequence27 = charSequence10;
                                                                                                                if (richMessage2 != null) {
                                                                                                                    charSequence27 = charSequence10;
                                                                                                                    if (richMessage2.blocks.size() == 1) {
                                                                                                                        charSequence27 = charSequence10;
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                            this.a0 = jwb.G0[this.E0 ? 1 : 0];
                                                                                                            charSequence27 = charSequence10;
                                                                                                        }
                                                                                                    } else {
                                                                                                        ca7 captionMessage = getCaptionMessage();
                                                                                                        if (!this.V) {
                                                                                                            str33 = "";
                                                                                                        } else if (captionMessage.H4()) {
                                                                                                            str33 = "📹 ";
                                                                                                        } else if (captionMessage.P4()) {
                                                                                                            str33 = "🎤 ";
                                                                                                        } else if (!captionMessage.J3()) {
                                                                                                            str33 = captionMessage.R3() ? "🖼 " : "📎 ";
                                                                                                        }
                                                                                                        if (!captionMessage.s2() || TextUtils.isEmpty(captionMessage.k.message)) {
                                                                                                            SpannableString spannableString5 = new SpannableString(captionMessage.z);
                                                                                                            if (captionMessage.k != null) {
                                                                                                                captionMessage.W5();
                                                                                                                rx6.h(captionMessage.k.entities, captionMessage.z, spannableString5, ru7.m4);
                                                                                                                ArrayList<TLRPC.MessageEntity> arrayList5 = captionMessage.k.entities;
                                                                                                                TextPaint textPaint5 = this.a0;
                                                                                                                rx6.a(textPaint5 == null ? null : textPaint5.getFontMetricsInt(), spannableString5, arrayList5);
                                                                                                            }
                                                                                                            charSequence27 = new SpannableStringBuilder(str33).append((CharSequence) spannableString5);
                                                                                                        } else {
                                                                                                            CharSequence charSequence30 = captionMessage.c2;
                                                                                                            int measuredWidth2 = getMeasuredWidth() - am.M(this.I + 47);
                                                                                                            if (this.W) {
                                                                                                                measuredWidth2 = (int) (measuredWidth2 - this.a0.measureText(": "));
                                                                                                            }
                                                                                                            if (measuredWidth2 > 0 && captionMessage.b2) {
                                                                                                                charSequence30 = am.R(charSequence30, (String) captionMessage.a2.get(0), measuredWidth2, this.a0);
                                                                                                            }
                                                                                                            charSequence27 = new SpannableStringBuilder(str33).append(charSequence30);
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        if (this.f1.f4()) {
                                                                                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(charSequence27);
                                                                                            str2 = str5;
                                                                                            spannableStringBuilder4.insert(0, (CharSequence) str2);
                                                                                            spannableStringBuilder4.setSpan(new wo2(getContext().getDrawable(R.drawable.msg_mini_replystory).mutate()), 0, 1, 0);
                                                                                            charSequence7 = spannableStringBuilder4;
                                                                                        } else {
                                                                                            str2 = str5;
                                                                                            charSequence7 = charSequence27;
                                                                                        }
                                                                                        CharSequence charSequence31 = charSequence7;
                                                                                        if (this.R1 > 0) {
                                                                                            if (!this.f1.s2() || TextUtils.isEmpty(this.f1.k.message)) {
                                                                                                int length3 = charSequence7.length();
                                                                                                CharSequence charSequence32 = charSequence7;
                                                                                                if (length3 > 150) {
                                                                                                    charSequence32 = charSequence7.subSequence(0, ru7.f2);
                                                                                                }
                                                                                                M2 = am.M2(charSequence32);
                                                                                            } else {
                                                                                                M2 = this.f1.c2;
                                                                                                int measuredWidth3 = getMeasuredWidth() - am.M((((this.L4 + 2) * this.R1) + (this.I + 23)) + 3);
                                                                                                ca7 ca7Var21 = this.f1;
                                                                                                if (ca7Var21.b2) {
                                                                                                    M2 = am.R(M2, (String) ca7Var21.a2.get(0), measuredWidth3, this.a0);
                                                                                                }
                                                                                            }
                                                                                            CharSequence spannableStringBuilder5 = !(M2 instanceof SpannableStringBuilder) ? new SpannableStringBuilder(M2) : M2;
                                                                                            SpannableStringBuilder spannableStringBuilder6 = (SpannableStringBuilder) spannableStringBuilder5;
                                                                                            spannableStringBuilder6.insert(0, (CharSequence) " ");
                                                                                            spannableStringBuilder6.setSpan(new vh3(am.M(((this.L4 + 2) * this.R1) + 3)), 0, 1, 33);
                                                                                            ay3.l(spannableStringBuilder6, jwb.E0[this.E0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                            CharSequence charSequence33 = spannableStringBuilder5;
                                                                                            if (this.f1.s2()) {
                                                                                                CharSequence y14 = am.y1(spannableStringBuilder6, this.f1.a2, this.J4);
                                                                                                charSequence33 = spannableStringBuilder5;
                                                                                                if (y14 != null) {
                                                                                                    charSequence33 = y14;
                                                                                                }
                                                                                            }
                                                                                            z3 = false;
                                                                                            charSequence31 = charSequence33;
                                                                                        }
                                                                                        charSequence8 = charSequence31;
                                                                                        if (this.f1.k3()) {
                                                                                            charSequence8 = charSequence31;
                                                                                            if (this.f1.p5()) {
                                                                                                this.x0 = true;
                                                                                                SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder(charSequence31);
                                                                                                spannableStringBuilder7.insert(0, (CharSequence) str2);
                                                                                                wo2 wo2Var = new wo2(getContext().getDrawable(R.drawable.mini_forwarded).mutate());
                                                                                                wo2Var.x = 0.9f;
                                                                                                spannableStringBuilder7.setSpan(wo2Var, 0, 1, 0);
                                                                                                charSequence8 = spannableStringBuilder7;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    str2 = str5;
                                                                                }
                                                                                int i23 = -1;
                                                                                if (V3 == null) {
                                                                                    V3 = getMessageNameString();
                                                                                }
                                                                                String V4 = am.V(V3);
                                                                                TLRPC.Chat chat9 = this.g2;
                                                                                if (chat9 != null && chat9.forum && !this.P && !this.O) {
                                                                                    CharSequence i24 = li7.s1(this.F0).j4.i(this.g2, this.f1, this.a0);
                                                                                    if (!TextUtils.isEmpty(i24)) {
                                                                                        SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder("-");
                                                                                        wo2 wo2Var2 = new wo2(a.b.getDrawable(R.drawable.msg_mini_forumarrow).mutate());
                                                                                        if (!this.r2 && !uma.k1) {
                                                                                            i23 = jwb.k9;
                                                                                        }
                                                                                        wo2Var2.a(i23);
                                                                                        spannableStringBuilder8.setSpan(wo2Var2, 0, 1, 0);
                                                                                        ?? spannableStringBuilder9 = new SpannableStringBuilder();
                                                                                        spannableStringBuilder9.append(V4).append((CharSequence) spannableStringBuilder8).append(i24);
                                                                                        str7 = spannableStringBuilder9;
                                                                                        SpannableStringBuilder R2 = R(i, str7, E1, false);
                                                                                        if (!this.O || ((this.r2 || uma.k1) && (this.J0 == 0 || R2.length() <= 0))) {
                                                                                            i6 = 0;
                                                                                        } else {
                                                                                            try {
                                                                                                pr4Var = new pr4(jwb.k9, this.J4);
                                                                                                i6 = str7.length() + 1;
                                                                                            } catch (Exception e) {
                                                                                                e = e;
                                                                                                i6 = 0;
                                                                                            }
                                                                                            try {
                                                                                                R2.setSpan(pr4Var, 0, i6, 33);
                                                                                            } catch (Exception e2) {
                                                                                                e = e2;
                                                                                                lf4.f(e);
                                                                                                l = ay3.l(R2, jwb.E0[this.E0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                                if (this.f1.s2()) {
                                                                                                }
                                                                                                if (this.R1 > 0) {
                                                                                                }
                                                                                                charSequence12 = l;
                                                                                                str8 = str7;
                                                                                                z3 = false;
                                                                                                charSequence14 = charSequence12;
                                                                                                str10 = str8;
                                                                                                if (this.K0 == 0) {
                                                                                                }
                                                                                                CharSequence charSequence34 = charSequence14;
                                                                                                charSequence4 = charSequence2;
                                                                                                charSequence5 = charSequence34;
                                                                                                z16 = z3;
                                                                                                i4 = i3;
                                                                                                L0 = str12;
                                                                                                z5 = z18;
                                                                                                str27 = null;
                                                                                                if (!this.x0) {
                                                                                                }
                                                                                                if (TextUtils.isEmpty(this.I0)) {
                                                                                                }
                                                                                                str13 = "";
                                                                                                ca7Var4 = this.f1;
                                                                                                if (ca7Var4 != null) {
                                                                                                }
                                                                                                this.Q2 = false;
                                                                                                this.R2 = false;
                                                                                                this.S2 = ca7Var4 == null && ca7Var4.o4() && this.H0 == djc.h(this.F0).e();
                                                                                                z7 = false;
                                                                                                this.G3 = false;
                                                                                                this.b4 = false;
                                                                                                this.c4 = false;
                                                                                                this.d4 = false;
                                                                                                this.t3 = false;
                                                                                                str14 = str3;
                                                                                                str15 = str14;
                                                                                                this.P2 = z7;
                                                                                                s1 = li7.s1(this.F0);
                                                                                                if (this.j1 == 0) {
                                                                                                }
                                                                                                str16 = str13;
                                                                                                str17 = this.L0;
                                                                                                if (str17 == null) {
                                                                                                }
                                                                                                str19 = str27;
                                                                                                i7 = i4;
                                                                                                charSequence16 = str17;
                                                                                                str27 = str15;
                                                                                                charSequence15 = charSequence4;
                                                                                                str20 = str14;
                                                                                                charSequence19 = charSequence5;
                                                                                                charSequence18 = L0;
                                                                                                charSequence17 = charSequence19;
                                                                                                if (z5) {
                                                                                                }
                                                                                                if (J()) {
                                                                                                }
                                                                                                if (jh6.a0) {
                                                                                                }
                                                                                                if (this.G2) {
                                                                                                }
                                                                                                if (this.S2) {
                                                                                                }
                                                                                                if (this.Z0) {
                                                                                                }
                                                                                                if (!this.l4) {
                                                                                                }
                                                                                                if (z11) {
                                                                                                }
                                                                                                if (this.k4) {
                                                                                                }
                                                                                                M8 = this.y2 - am.M(12.0f);
                                                                                                if (M8 < 0) {
                                                                                                }
                                                                                                if (charSequence16 instanceof String) {
                                                                                                }
                                                                                                if (this.D2) {
                                                                                                }
                                                                                                float f10 = M8;
                                                                                                this.R = jwb.A0[this.E0 ? 1 : 0].measureText(charSequence16.toString()) > f10;
                                                                                                if (!this.Q) {
                                                                                                }
                                                                                                CharSequence l3 = ay3.l(charSequence16, jwb.A0[this.E0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                                ca7 ca7Var22 = this.f1;
                                                                                                if (ca7Var22 == null) {
                                                                                                }
                                                                                                if (this.Q) {
                                                                                                }
                                                                                                this.B2 = (this.D2 || !staticLayout3.isRtlCharAt(0)) ? 0.0f : -am.M(f3);
                                                                                                this.C2 = this.z2.isRtlCharAt(0);
                                                                                                this.p3 = an.update(0, (View) this, this.p3, this.z2);
                                                                                                if (this.r2) {
                                                                                                }
                                                                                                f4 = 39.0f;
                                                                                                f5 = 8.0f;
                                                                                                f6 = 13.0f;
                                                                                                M = am.M(11.0f);
                                                                                                this.q3 = am.M(32.0f);
                                                                                                this.M2 = am.M(13.0f);
                                                                                                this.u3 = am.M(42.33f);
                                                                                                this.C3 = am.M(43.0f);
                                                                                                this.M3 = am.M(42.33f);
                                                                                                this.W2 = am.M(13.0f);
                                                                                                int measuredWidth4 = getMeasuredWidth() - am.M(this.I + 21);
                                                                                                if (jh6.a0) {
                                                                                                }
                                                                                                this.u0.F.set(M3, M, am.M(56.0f) + M3, am.M(56.0f) + M);
                                                                                                i11 = 0;
                                                                                                while (true) {
                                                                                                    imageReceiverArr = this.V1;
                                                                                                    if (i11 < imageReceiverArr.length) {
                                                                                                    }
                                                                                                    imageReceiverArr[i11].i0(((this.L4 + 2) * i11) + M4, ((am.M(31.0f) + M) + (this.Q ? am.M(20.0f) : 0)) - ((this.r2 || uma.k1 || (k7dVar = this.t0) == null || k7dVar.l()) ? 0 : am.M(9.0f)), am.M(18.0f), am.M(18.0f));
                                                                                                    i11++;
                                                                                                }
                                                                                                i12 = measuredWidth4;
                                                                                                i13 = M;
                                                                                                if (jh6.a0) {
                                                                                                }
                                                                                                if (this.Q) {
                                                                                                }
                                                                                                if (!this.r2) {
                                                                                                }
                                                                                                this.M2 -= am.M(6.0f);
                                                                                                this.W2 -= am.M(6.0f);
                                                                                                if (getIsPinned()) {
                                                                                                }
                                                                                                if (this.t3) {
                                                                                                }
                                                                                                if (this.t3) {
                                                                                                }
                                                                                                this.H3 = z12;
                                                                                                if (z12) {
                                                                                                }
                                                                                                if (z16) {
                                                                                                }
                                                                                                max = Math.max(am.M(12.0f), i12);
                                                                                                this.g3 = am.M((!this.r2 || uma.k1) ? 58.0f : 62.0f);
                                                                                                if (!this.r2) {
                                                                                                }
                                                                                                this.g3 -= am.M(!W() ? 10.0f : 12.0f);
                                                                                                W = W();
                                                                                                boolean z25 = this.r2;
                                                                                                if (!W) {
                                                                                                }
                                                                                                if (this.Q) {
                                                                                                }
                                                                                                this.n3 = an.update(0, (View) this, this.n3, this.s3);
                                                                                                if (TextUtils.isEmpty(str19)) {
                                                                                                }
                                                                                                this.o3 = an.update(0, (View) this, this.o3, this.h3);
                                                                                                if (!TextUtils.isEmpty(charSequence15)) {
                                                                                                }
                                                                                                if (charSequence17 instanceof Spannable) {
                                                                                                }
                                                                                                if (this.r2) {
                                                                                                }
                                                                                                this.a0 = jwb.E0[this.E0 ? 1 : 0];
                                                                                                charSequence21 = charSequence18;
                                                                                                charSequence22 = null;
                                                                                                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                                                                                                if (this.r2) {
                                                                                                }
                                                                                                if (this.R1 > 0) {
                                                                                                }
                                                                                                int i25 = max;
                                                                                                TextPaint textPaint6 = this.a0;
                                                                                                float M10 = am.M(1.0f);
                                                                                                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                                                                                this.e3 = u8b.b(charSequence21, textPaint6, i25, M10, i25, charSequence22 == null ? 1 : 2);
                                                                                                max = i25;
                                                                                                this.i3.addAll(this.j3);
                                                                                                this.j3.clear();
                                                                                                b2 = 3;
                                                                                                qxa.b(this, this.e3, -2, -2, this.i3, this.j3);
                                                                                                this.m3 = an.update(0, (View) this, this.m3, this.e3);
                                                                                                z13 = jh6.a0;
                                                                                                StaticLayout staticLayout4 = this.z2;
                                                                                                if (z13) {
                                                                                                }
                                                                                                staticLayout2 = this.f3;
                                                                                                if (staticLayout2 != null) {
                                                                                                }
                                                                                                l0();
                                                                                            }
                                                                                        }
                                                                                        l = ay3.l(R2, jwb.E0[this.E0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                        if (this.f1.s2() && (y1 = am.y1(l, this.f1.a2, this.J4)) != null) {
                                                                                            l = y1;
                                                                                        }
                                                                                        if (this.R1 > 0) {
                                                                                            if (!(l instanceof SpannableStringBuilder)) {
                                                                                                l = new SpannableStringBuilder(l);
                                                                                            }
                                                                                            SpannableStringBuilder spannableStringBuilder10 = (SpannableStringBuilder) l;
                                                                                            if (i6 >= spannableStringBuilder10.length()) {
                                                                                                spannableStringBuilder10.append((CharSequence) " ");
                                                                                                spannableStringBuilder10.setSpan(new vh3(am.M(((this.L4 + 2) * this.R1) + 3)), spannableStringBuilder10.length() - 1, spannableStringBuilder10.length(), 33);
                                                                                            } else {
                                                                                                spannableStringBuilder10.insert(i6, (CharSequence) " ");
                                                                                                spannableStringBuilder10.setSpan(new vh3(am.M(((this.L4 + 2) * this.R1) + 3)), i6, i6 + 1, 33);
                                                                                            }
                                                                                        }
                                                                                        charSequence12 = l;
                                                                                        str8 = str7;
                                                                                        z3 = false;
                                                                                        charSequence14 = charSequence12;
                                                                                        str10 = str8;
                                                                                        if (this.K0 == 0) {
                                                                                            str12 = M();
                                                                                        } else if (this.J0 != 0) {
                                                                                            str12 = L();
                                                                                        } else {
                                                                                            CharSequence charSequence35 = charSequence14;
                                                                                            charSequence4 = charSequence2;
                                                                                            charSequence5 = charSequence35;
                                                                                            z16 = z3;
                                                                                            i4 = i3;
                                                                                            L0 = str10;
                                                                                            z5 = z18;
                                                                                            str27 = null;
                                                                                        }
                                                                                        CharSequence charSequence342 = charSequence14;
                                                                                        charSequence4 = charSequence2;
                                                                                        charSequence5 = charSequence342;
                                                                                        z16 = z3;
                                                                                        i4 = i3;
                                                                                        L0 = str12;
                                                                                        z5 = z18;
                                                                                        str27 = null;
                                                                                    }
                                                                                }
                                                                                str7 = V4;
                                                                                SpannableStringBuilder R22 = R(i, str7, E1, false);
                                                                                if (this.O) {
                                                                                }
                                                                                i6 = 0;
                                                                                l = ay3.l(R22, jwb.E0[this.E0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                if (this.f1.s2()) {
                                                                                    l = y1;
                                                                                }
                                                                                if (this.R1 > 0) {
                                                                                }
                                                                                charSequence12 = l;
                                                                                str8 = str7;
                                                                                z3 = false;
                                                                                charSequence14 = charSequence12;
                                                                                str10 = str8;
                                                                                if (this.K0 == 0) {
                                                                                }
                                                                                CharSequence charSequence3422 = charSequence14;
                                                                                charSequence4 = charSequence2;
                                                                                charSequence5 = charSequence3422;
                                                                                z16 = z3;
                                                                                i4 = i3;
                                                                                L0 = str12;
                                                                                z5 = z18;
                                                                                str27 = null;
                                                                            } else {
                                                                                ca7 ca7Var23 = this.f1;
                                                                                TLRPC.MessageAction messageAction = ca7Var23.k.action;
                                                                                if (messageAction instanceof TLRPC.TL_messageActionPhoneCall) {
                                                                                    boolean P3 = ca7Var23.P3();
                                                                                    boolean z26 = ((TLRPC.TL_messageActionPhoneCall) messageAction).video;
                                                                                    charSequence13 = P3 ? ei3.a(z26 ? R.drawable.dialog_media_outgoing_video_call_20 : R.drawable.dialog_media_outgoing_call_20, charSequence, false) : ei3.a(z26 ? R.drawable.dialog_media_incoming_video_call_20 : R.drawable.dialog_media_incoming_call_20, charSequence, false);
                                                                                } else if (ve2.V(this.g2) && (this.f1.k.action instanceof TLRPC.TL_messageActionChannelMigrateFrom)) {
                                                                                    charSequence13 = "";
                                                                                    z17 = false;
                                                                                } else {
                                                                                    CharSequence charSequence36 = this.f1.w;
                                                                                    charSequence13 = charSequence36;
                                                                                    if (charSequence36 == null) {
                                                                                        charSequence13 = charSequence;
                                                                                    }
                                                                                }
                                                                                this.a0 = jwb.G0[this.E0 ? 1 : 0];
                                                                                charSequence8 = charSequence13;
                                                                                if (this.f1.D == 21) {
                                                                                    j0();
                                                                                    charSequence8 = w(charSequence13);
                                                                                }
                                                                            }
                                                                        } else {
                                                                            L = L();
                                                                        }
                                                                        charSequence12 = L;
                                                                        str8 = null;
                                                                        z3 = false;
                                                                        charSequence14 = charSequence12;
                                                                        str10 = str8;
                                                                        if (this.K0 == 0) {
                                                                        }
                                                                        CharSequence charSequence34222 = charSequence14;
                                                                        charSequence4 = charSequence2;
                                                                        charSequence5 = charSequence34222;
                                                                        z16 = z3;
                                                                        i4 = i3;
                                                                        L0 = str12;
                                                                        z5 = z18;
                                                                        str27 = null;
                                                                    }
                                                                    str10 = null;
                                                                    z17 = false;
                                                                    z18 = false;
                                                                    charSequence14 = str9;
                                                                    if (this.K0 == 0) {
                                                                    }
                                                                    CharSequence charSequence342222 = charSequence14;
                                                                    charSequence4 = charSequence2;
                                                                    charSequence5 = charSequence342222;
                                                                    z16 = z3;
                                                                    i4 = i3;
                                                                    L0 = str12;
                                                                    z5 = z18;
                                                                    str27 = null;
                                                                }
                                                                str10 = null;
                                                                charSequence14 = charSequence8;
                                                                if (this.K0 == 0) {
                                                                }
                                                                CharSequence charSequence3422222 = charSequence14;
                                                                charSequence4 = charSequence2;
                                                                charSequence5 = charSequence3422222;
                                                                z16 = z3;
                                                                i4 = i3;
                                                                L0 = str12;
                                                                z5 = z18;
                                                                str27 = null;
                                                            }
                                                            str4 = "";
                                                            z6 = false;
                                                            if (z6) {
                                                            }
                                                            str10 = null;
                                                            charSequence14 = charSequence8;
                                                            if (this.K0 == 0) {
                                                            }
                                                            CharSequence charSequence34222222 = charSequence14;
                                                            charSequence4 = charSequence2;
                                                            charSequence5 = charSequence34222222;
                                                            z16 = z3;
                                                            i4 = i3;
                                                            L0 = str12;
                                                            z5 = z18;
                                                            str27 = null;
                                                        }
                                                    }
                                                }
                                                chat2 = M0;
                                                str4 = "";
                                                z6 = false;
                                                if (z6) {
                                                }
                                                str10 = null;
                                                charSequence14 = charSequence8;
                                                if (this.K0 == 0) {
                                                }
                                                CharSequence charSequence342222222 = charSequence14;
                                                charSequence4 = charSequence2;
                                                charSequence5 = charSequence342222222;
                                                z16 = z3;
                                                i4 = i3;
                                                L0 = str12;
                                                z5 = z18;
                                                str27 = null;
                                            } else if (this.K0 != 0) {
                                                Z = M();
                                            } else if (this.J0 != 0) {
                                                Z = L();
                                            } else {
                                                TLRPC.EncryptedChat encryptedChat2 = this.h2;
                                                if (encryptedChat2 != null) {
                                                    this.a0 = jwb.G0[this.E0 ? 1 : 0];
                                                    if (encryptedChat2 instanceof TLRPC.TL_encryptedChatRequested) {
                                                        Z = jh6.L0(2131751088);
                                                    } else if (encryptedChat2 instanceof TLRPC.TL_encryptedChatWaiting) {
                                                        Z = jh6.Z(2131753743, rjc.j(this.f2));
                                                    } else if (encryptedChat2 instanceof TLRPC.TL_encryptedChatDiscarded) {
                                                        Z = jh6.L0(2131751087);
                                                    } else if (encryptedChat2 instanceof TLRPC.TL_encryptedChat) {
                                                        Z = encryptedChat2.admin_id == djc.h(this.F0).e() ? jh6.Z(2131751099, rjc.j(this.f2)) : jh6.L0(2131751100);
                                                    }
                                                } else if (this.j1 == 3 && rjc.D(this.f2)) {
                                                    am3 am3Var2 = this.D4;
                                                    int i26 = (am3Var2 == null || !am3Var2.P0) ? 2131745552 : 2131745551;
                                                    charSequence4 = charSequence2;
                                                    charSequence5 = jh6.L0(i26);
                                                    z16 = z3;
                                                    i4 = i3;
                                                    z5 = false;
                                                    z17 = false;
                                                    L0 = null;
                                                    str3 = null;
                                                }
                                                z16 = z3;
                                                charSequence4 = charSequence2;
                                                i4 = i3;
                                                L0 = null;
                                                str3 = null;
                                                z5 = z18;
                                                charSequence5 = "";
                                            }
                                        }
                                        CharSequence charSequence37 = Z;
                                        charSequence4 = charSequence2;
                                        charSequence5 = charSequence37;
                                        z16 = z3;
                                        i4 = i3;
                                        L0 = null;
                                        str3 = null;
                                        z5 = z18;
                                    }
                                } else {
                                    this.l2 = null;
                                    this.k2 = false;
                                    charSequence5 = this.I0;
                                    this.a0 = jwb.E0[this.E0 ? 1 : 0];
                                    L0 = null;
                                    str3 = null;
                                    z5 = z18;
                                    charSequence4 = "";
                                    i4 = -1;
                                }
                                if (!this.x0 && !V() && !W() && !U() && this.l2 == null && (ca7Var5 = this.f1) != null && (message2 = ca7Var5.k) != null && (message2.action instanceof TLRPC.TL_messageActionStarGift)) {
                                    this.y0 = true;
                                    SpannableStringBuilder spannableStringBuilder11 = new SpannableStringBuilder(charSequence5);
                                    spannableStringBuilder11.insert(0, (CharSequence) str2);
                                    wo2 wo2Var3 = new wo2(getContext().getDrawable(R.drawable.mini_gift).mutate());
                                    wo2Var3.I = 1.25f;
                                    wo2Var3.J = 1.25f;
                                    wo2Var3.H = 0.9f;
                                    wo2Var3.x = 0.9f;
                                    spannableStringBuilder11.setSpan(wo2Var3, 0, 1, 0);
                                    tL_textWithEntities = ((TLRPC.TL_messageActionStarGift) this.f1.k.action).message;
                                    if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                                        this.a0 = jwb.E0[this.E0 ? 1 : 0];
                                    }
                                    charSequence5 = spannableStringBuilder11;
                                }
                                if (TextUtils.isEmpty(this.I0)) {
                                    if (this.l2 != null) {
                                        str13 = jh6.e1(r6.date);
                                    } else {
                                        int i27 = this.R0;
                                        if (i27 != 0) {
                                            str13 = jh6.e1(i27);
                                        } else {
                                            if (this.f1 != null) {
                                                str13 = jh6.e1(r6.k.date);
                                            }
                                        }
                                    }
                                    ca7Var4 = this.f1;
                                    if (ca7Var4 != null || this.r0) {
                                        this.Q2 = false;
                                        this.R2 = false;
                                        this.S2 = ca7Var4 == null && ca7Var4.o4() && this.H0 == djc.h(this.F0).e();
                                        z7 = false;
                                        this.G3 = false;
                                        this.b4 = false;
                                        this.c4 = false;
                                        this.d4 = false;
                                        this.t3 = false;
                                        str14 = str3;
                                        str15 = str14;
                                    } else {
                                        if (this.J0 != 0) {
                                            int i28 = this.S0;
                                            int i29 = this.U0;
                                            int i30 = i28 + i29;
                                            if (i30 <= 0) {
                                                z10 = false;
                                                this.G3 = false;
                                                this.b4 = false;
                                                str25 = str3;
                                                str24 = str25;
                                            } else if (i28 > i29) {
                                                this.G3 = true;
                                                z10 = false;
                                                this.b4 = false;
                                                str24 = String.format(str, Integer.valueOf(i30));
                                                str25 = str3;
                                            } else {
                                                z10 = false;
                                                this.G3 = false;
                                                this.b4 = true;
                                                str25 = String.format(str, Integer.valueOf(i30));
                                                str24 = str3;
                                            }
                                            this.c4 = z10;
                                            this.d4 = z10;
                                        } else {
                                            String str34 = str;
                                            if (this.h1) {
                                                this.G3 = false;
                                                z17 = false;
                                                str22 = str3;
                                                z8 = true;
                                            } else {
                                                int i31 = this.S0;
                                                z8 = true;
                                                if (i31 != 0) {
                                                    this.G3 = true;
                                                    str22 = String.format(str34, Integer.valueOf(i31));
                                                } else if (this.T0) {
                                                    this.G3 = true;
                                                    str22 = "";
                                                } else {
                                                    this.G3 = false;
                                                    str22 = str3;
                                                }
                                            }
                                            if (this.U0 != 0) {
                                                this.b4 = z8;
                                                str23 = "@";
                                            } else {
                                                this.b4 = false;
                                                str23 = str3;
                                            }
                                            this.c4 = this.V0 > 0;
                                            this.d4 = this.W0 > 0;
                                            str24 = str22;
                                            str25 = str23;
                                        }
                                        if (this.f1.O3() && this.l2 == null && z17) {
                                            ca7 ca7Var24 = this.f1;
                                            if (!(ca7Var24.k.action instanceof TLRPC.TL_messageActionHistoryClear)) {
                                                if (ca7Var24.o4()) {
                                                    z9 = false;
                                                    this.Q2 = false;
                                                    this.R2 = false;
                                                    this.S2 = true;
                                                    this.t3 = false;
                                                } else {
                                                    z9 = false;
                                                    if (this.f1.n4()) {
                                                        this.Q2 = false;
                                                        this.R2 = false;
                                                        this.S2 = false;
                                                        this.t3 = true;
                                                        this.G3 = false;
                                                        this.b4 = false;
                                                    } else if (this.f1.q4()) {
                                                        TLRPC.TL_forumTopic tL_forumTopic = this.N;
                                                        if (tL_forumTopic != null) {
                                                            this.Q2 = tL_forumTopic.read_outbox_max_id >= this.f1.f1();
                                                        } else if (this.N0) {
                                                            int i32 = this.H4;
                                                            this.Q2 = (i32 > 0 && i32 >= this.f1.f1()) || !this.f1.F4() || (ve2.T(this.g2) && !this.g2.megagroup);
                                                        } else {
                                                            this.Q2 = !this.f1.F4() || (ve2.T(this.g2) && !this.g2.megagroup);
                                                        }
                                                        this.R2 = true;
                                                        z9 = false;
                                                        this.S2 = false;
                                                        this.t3 = false;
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
                                        this.Q2 = false;
                                        this.R2 = false;
                                        this.S2 = false;
                                        this.t3 = false;
                                        str15 = str25;
                                        str14 = str24;
                                        z7 = z9;
                                    }
                                    this.P2 = z7;
                                    s1 = li7.s1(this.F0);
                                    if (this.j1 == 0 && s1.G2(this.H0, true)) {
                                        this.z3 = true;
                                        this.P2 = true;
                                        i8 = s1.v2;
                                        if (i8 != 0) {
                                            str13 = jh6.L0(2131743355);
                                        } else if (i8 == 1) {
                                            str13 = jh6.N0("PsaType_" + s1.x2);
                                            if (TextUtils.isEmpty(str13)) {
                                                str13 = jh6.L0(2131746251);
                                            }
                                            if (!TextUtils.isEmpty(s1.w2)) {
                                                charSequence5 = s1.w2;
                                                this.R1 = 0;
                                            }
                                        }
                                    }
                                    str16 = str13;
                                    str17 = this.L0;
                                    if (str17 == null) {
                                        if (this.J0 == 0) {
                                            TLRPC.Chat chat10 = this.g2;
                                            if (chat10 != null) {
                                                if (this.O) {
                                                    Drawable[] drawableArr = this.h0;
                                                    ?? r6 = drawableArr;
                                                    if (drawableArr == null) {
                                                        Drawable[] drawableArr2 = new Drawable[1];
                                                        this.h0 = drawableArr2;
                                                        r6 = drawableArr2;
                                                    }
                                                    r6[0] = str3;
                                                    k = li7.s1(this.F0).j4.j(this.g2, this.f1, this.a0, this.h0);
                                                    if (k == null) {
                                                        str18 = L0;
                                                        V2 = "";
                                                        if (V2 != null && V2.length() == 0) {
                                                            V2 = jh6.L0(2131749058);
                                                        }
                                                        charSequence15 = charSequence4;
                                                        str19 = str27;
                                                        i7 = i4;
                                                        charSequence16 = V2;
                                                        charSequence17 = charSequence5;
                                                        str27 = str15;
                                                        charSequence18 = str18;
                                                        str20 = str14;
                                                    }
                                                } else if (this.P) {
                                                    Drawable[] drawableArr3 = this.h0;
                                                    ?? r62 = drawableArr3;
                                                    if (drawableArr3 == null) {
                                                        Drawable[] drawableArr4 = new Drawable[1];
                                                        this.h0 = drawableArr4;
                                                        r62 = drawableArr4;
                                                    }
                                                    r62[0] = str3;
                                                    boolean z27 = this.g0;
                                                    TLRPC.TL_forumTopic tL_forumTopic2 = this.N;
                                                    k = z27 ? zr4.k(tL_forumTopic2, jwb.A0[this.E0 ? 1 : 0], r62) : am.V(tL_forumTopic2.title);
                                                } else {
                                                    if (!chat10.monoforum || chat10.linked_monoforum_id == 0) {
                                                        str18 = L0;
                                                        V2 = am.V(chat10.title);
                                                    } else {
                                                        TLRPC.Chat M02 = li7.s1(this.F0).M0(Long.valueOf(this.g2.linked_monoforum_id));
                                                        if (M02 != null) {
                                                            ?? spannableStringBuilder12 = new SpannableStringBuilder(am.V(M02.title));
                                                            spannableStringBuilder12.append(" ");
                                                            int length4 = spannableStringBuilder12.length();
                                                            spannableStringBuilder12.append(jh6.L0(2131748074));
                                                            str18 = L0;
                                                            spannableStringBuilder12.setSpan(new xi4(jh6.L0(2131748074), jwb.y6, this.J4), length4, spannableStringBuilder12.length(), 33);
                                                            str21 = spannableStringBuilder12;
                                                        } else {
                                                            str18 = L0;
                                                            str21 = am.V(this.g2.title);
                                                        }
                                                        V2 = str21;
                                                    }
                                                    if (V2 != null) {
                                                        V2 = jh6.L0(2131749058);
                                                    }
                                                    charSequence15 = charSequence4;
                                                    str19 = str27;
                                                    i7 = i4;
                                                    charSequence16 = V2;
                                                    charSequence17 = charSequence5;
                                                    str27 = str15;
                                                    charSequence18 = str18;
                                                    str20 = str14;
                                                }
                                                str18 = L0;
                                                V2 = k;
                                                if (V2 != null) {
                                                }
                                                charSequence15 = charSequence4;
                                                str19 = str27;
                                                i7 = i4;
                                                charSequence16 = V2;
                                                charSequence17 = charSequence5;
                                                str27 = str15;
                                                charSequence18 = str18;
                                                str20 = str14;
                                            } else {
                                                str18 = L0;
                                                TLRPC.User user6 = this.f2;
                                                if (user6 != null) {
                                                    if (rjc.B(user6)) {
                                                        V2 = jh6.L0(2131745922);
                                                    } else if (rjc.u(this.f2)) {
                                                        V2 = jh6.L0(2131754237);
                                                    } else if (!rjc.D(this.f2) || this.q0) {
                                                        if (this.P) {
                                                            Drawable[] drawableArr5 = this.h0;
                                                            ?? r0 = drawableArr5;
                                                            if (drawableArr5 == null) {
                                                                Drawable[] drawableArr6 = new Drawable[1];
                                                                this.h0 = drawableArr6;
                                                                r0 = drawableArr6;
                                                            }
                                                            r0[0] = str3;
                                                            boolean z28 = this.g0;
                                                            TLRPC.TL_forumTopic tL_forumTopic3 = this.N;
                                                            V2 = z28 ? zr4.k(tL_forumTopic3, jwb.A0[this.E0 ? 1 : 0], r0) : am.V(tL_forumTopic3.title);
                                                        } else {
                                                            V2 = am.V(rjc.r(this.f2));
                                                        }
                                                    } else if (this.r0) {
                                                        V2 = jh6.L0(2131748030);
                                                    } else if (this.u2) {
                                                        V2 = jh6.L0(2131750458);
                                                    } else {
                                                        if (this.j1 == 3) {
                                                            this.z3 = true;
                                                        }
                                                        V2 = jh6.L0(2131745557);
                                                    }
                                                    if (V2 != null) {
                                                    }
                                                    charSequence15 = charSequence4;
                                                    str19 = str27;
                                                    i7 = i4;
                                                    charSequence16 = V2;
                                                    charSequence17 = charSequence5;
                                                    str27 = str15;
                                                    charSequence18 = str18;
                                                    str20 = str14;
                                                }
                                                V2 = "";
                                                if (V2 != null) {
                                                }
                                                charSequence15 = charSequence4;
                                                str19 = str27;
                                                i7 = i4;
                                                charSequence16 = V2;
                                                charSequence17 = charSequence5;
                                                str27 = str15;
                                                charSequence18 = str18;
                                                str20 = str14;
                                            }
                                            if (z5) {
                                                TextPaint timeTextPaint = getTimeTextPaint();
                                                int ceil = (int) Math.ceil(timeTextPaint.measureText(str16));
                                                this.N2 = new StaticLayout(str16, timeTextPaint, ceil, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                i9 = am.M(getIsPinned() ? 24.0f : 0.0f) + ceil;
                                                if (jh6.a0) {
                                                    this.L2 = am.M(15.0f);
                                                } else {
                                                    this.L2 = xz6.x(15.0f, getMeasuredWidth(), i9);
                                                }
                                            } else {
                                                this.N2 = str3;
                                                this.L2 = 0;
                                                i9 = 0;
                                            }
                                            if (J()) {
                                                boolean z29 = jh6.a0;
                                                int i33 = this.L2;
                                                if (z29) {
                                                    this.O2 = am.M(4.0f) + i33 + i9;
                                                } else {
                                                    this.O2 = (i33 - jwb.a1.getIntrinsicWidth()) - am.M(4.0f);
                                                }
                                                i10 = jwb.a1.getIntrinsicWidth() + am.M(4.0f);
                                                i9 += i10;
                                            } else {
                                                i10 = 0;
                                            }
                                            if (jh6.a0) {
                                                x = xz6.x(this.I + 13, getMeasuredWidth() - this.x2, i9);
                                                this.y2 = x;
                                                this.x2 += i9;
                                            } else {
                                                x = xz6.x(22.0f, getMeasuredWidth() - this.x2, i9);
                                                this.y2 = x;
                                            }
                                            if (this.G2) {
                                                this.y2 = x - (jwb.Z0.getIntrinsicWidth() + am.M(jh6.a0 ? 8.0f : 4.0f));
                                            }
                                            if (this.S2) {
                                                int M11 = am.M(5.0f) + jwb.W0.getIntrinsicWidth();
                                                this.y2 -= M11;
                                                boolean z30 = jh6.a0;
                                                int i34 = this.L2;
                                                if (z30) {
                                                    this.V2 = am.M(5.0f) + i34 + i9;
                                                    this.x2 += M11;
                                                } else {
                                                    this.V2 = (i34 - i10) - M11;
                                                }
                                            } else if (this.R2) {
                                                int M12 = am.M(5.0f) + jwb.S0.getIntrinsicWidth();
                                                int i35 = this.y2 - M12;
                                                this.y2 = i35;
                                                if (this.Q2) {
                                                    this.y2 = gp9.f(8.0f, jwb.V0.getIntrinsicWidth(), i35);
                                                    boolean z31 = jh6.a0;
                                                    int i36 = this.L2;
                                                    if (z31) {
                                                        int M13 = am.M(5.0f) + i36 + i9;
                                                        this.T2 = M13;
                                                        this.X2 = am.M(5.5f) + M13;
                                                        this.x2 = j10.A(8.0f, jwb.V0.getIntrinsicWidth() + M12, this.x2);
                                                    } else {
                                                        int i37 = (i36 - i10) - M12;
                                                        this.X2 = i37;
                                                        this.T2 = i37 - am.M(5.5f);
                                                    }
                                                } else {
                                                    boolean z32 = jh6.a0;
                                                    int i38 = this.L2;
                                                    if (z32) {
                                                        this.U2 = am.M(5.0f) + i38 + i9;
                                                        this.x2 += M12;
                                                    } else {
                                                        this.U2 = (i38 - i10) - M12;
                                                    }
                                                }
                                            }
                                            z11 = (!this.Z0 || this.Q0 || this.b1 || this.c1 > 0.0f) && !this.j4 && ((b = this.p4) == 0 || b == 3);
                                            if (!this.l4 && this.n4.c() != null) {
                                                int M14 = am.M(36.0f);
                                                if (z11) {
                                                    M14 += jwb.b1.getIntrinsicWidth() + am.M(6.0f);
                                                }
                                                this.y2 -= M14;
                                                if (jh6.a0) {
                                                    this.x2 += M14;
                                                }
                                            } else if (z11) {
                                                int intrinsicWidth = jwb.b1.getIntrinsicWidth() + am.M(6.0f);
                                                if (this.l4) {
                                                    intrinsicWidth += am.M(36.0f);
                                                } else if (this.p4 == 3) {
                                                    intrinsicWidth += jwb.h1.getIntrinsicWidth() + am.M(6.0f);
                                                }
                                                this.y2 -= intrinsicWidth;
                                                if (jh6.a0) {
                                                    this.x2 += intrinsicWidth;
                                                }
                                            } else if (this.j4) {
                                                int intrinsicWidth2 = jwb.e1.getIntrinsicWidth() + am.M(6.0f);
                                                this.y2 -= intrinsicWidth2;
                                                if (jh6.a0) {
                                                    this.x2 += intrinsicWidth2;
                                                }
                                            } else if (this.l4) {
                                                int M15 = am.M(36.0f);
                                                this.y2 -= M15;
                                                if (jh6.a0) {
                                                    this.x2 += M15;
                                                }
                                            } else if (this.p4 != 0) {
                                                int M16 = am.M(6.0f);
                                                byte b4 = this.p4;
                                                int intrinsicWidth3 = (b4 != 1 ? b4 != 3 ? jwb.g1 : jwb.h1 : jwb.f1).getIntrinsicWidth() + M16;
                                                this.y2 -= intrinsicWidth3;
                                                if (jh6.a0) {
                                                    this.x2 += intrinsicWidth3;
                                                }
                                            }
                                            if (this.k4) {
                                                this.y2 -= am.M(21.0f);
                                            }
                                            M8 = this.y2 - am.M(12.0f);
                                            if (M8 < 0) {
                                                M8 = 0;
                                            }
                                            if (charSequence16 instanceof String) {
                                                charSequence16 = ((String) charSequence16).replace(c, ' ');
                                            }
                                            if (this.D2) {
                                                f3 = 36.0f;
                                                try {
                                                    this.A2 = charSequence16.length() == TextUtils.ellipsize(charSequence16, jwb.A0[this.E0 ? 1 : 0], (float) M8, TextUtils.TruncateAt.END).length();
                                                    M8 += am.M(48.0f);
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    lf4.f(e);
                                                    this.p3 = an.update(0, (View) this, this.p3, this.z2);
                                                    if (this.r2) {
                                                    }
                                                    f4 = 39.0f;
                                                    f5 = 8.0f;
                                                    f6 = 13.0f;
                                                    M = am.M(11.0f);
                                                    this.q3 = am.M(32.0f);
                                                    this.M2 = am.M(13.0f);
                                                    this.u3 = am.M(42.33f);
                                                    this.C3 = am.M(43.0f);
                                                    this.M3 = am.M(42.33f);
                                                    this.W2 = am.M(13.0f);
                                                    int measuredWidth42 = getMeasuredWidth() - am.M(this.I + 21);
                                                    if (jh6.a0) {
                                                    }
                                                    this.u0.F.set(M3, M, am.M(56.0f) + M3, am.M(56.0f) + M);
                                                    i11 = 0;
                                                    while (true) {
                                                        imageReceiverArr = this.V1;
                                                        if (i11 < imageReceiverArr.length) {
                                                        }
                                                        imageReceiverArr[i11].i0(((this.L4 + 2) * i11) + M4, ((am.M(31.0f) + M) + (this.Q ? am.M(20.0f) : 0)) - ((this.r2 || uma.k1 || (k7dVar = this.t0) == null || k7dVar.l()) ? 0 : am.M(9.0f)), am.M(18.0f), am.M(18.0f));
                                                        i11++;
                                                    }
                                                    i12 = measuredWidth42;
                                                    i13 = M;
                                                    if (jh6.a0) {
                                                    }
                                                    if (this.Q) {
                                                    }
                                                    if (!this.r2) {
                                                    }
                                                    this.M2 -= am.M(6.0f);
                                                    this.W2 -= am.M(6.0f);
                                                    if (getIsPinned()) {
                                                    }
                                                    if (this.t3) {
                                                    }
                                                    if (this.t3) {
                                                    }
                                                    this.H3 = z12;
                                                    if (z12) {
                                                    }
                                                    if (z16) {
                                                    }
                                                    max = Math.max(am.M(12.0f), i12);
                                                    this.g3 = am.M((!this.r2 || uma.k1) ? 58.0f : 62.0f);
                                                    if (!this.r2) {
                                                    }
                                                    this.g3 -= am.M(!W() ? 10.0f : 12.0f);
                                                    W = W();
                                                    boolean z252 = this.r2;
                                                    if (!W) {
                                                    }
                                                    if (this.Q) {
                                                    }
                                                    this.n3 = an.update(0, (View) this, this.n3, this.s3);
                                                    if (TextUtils.isEmpty(str19)) {
                                                    }
                                                    this.o3 = an.update(0, (View) this, this.o3, this.h3);
                                                    if (!TextUtils.isEmpty(charSequence15)) {
                                                    }
                                                    if (charSequence17 instanceof Spannable) {
                                                    }
                                                    if (this.r2) {
                                                    }
                                                    this.a0 = jwb.E0[this.E0 ? 1 : 0];
                                                    charSequence21 = charSequence18;
                                                    charSequence22 = null;
                                                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                                                    if (this.r2) {
                                                    }
                                                    if (this.R1 > 0) {
                                                    }
                                                    int i252 = max;
                                                    TextPaint textPaint62 = this.a0;
                                                    float M102 = am.M(1.0f);
                                                    TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                                                    this.e3 = u8b.b(charSequence21, textPaint62, i252, M102, i252, charSequence22 == null ? 1 : 2);
                                                    max = i252;
                                                    this.i3.addAll(this.j3);
                                                    this.j3.clear();
                                                    b2 = 3;
                                                    qxa.b(this, this.e3, -2, -2, this.i3, this.j3);
                                                    this.m3 = an.update(0, (View) this, this.m3, this.e3);
                                                    z13 = jh6.a0;
                                                    StaticLayout staticLayout42 = this.z2;
                                                    if (z13) {
                                                    }
                                                    staticLayout2 = this.f3;
                                                    if (staticLayout2 != null) {
                                                    }
                                                    l0();
                                                }
                                            } else {
                                                f3 = 36.0f;
                                            }
                                            float f102 = M8;
                                            this.R = jwb.A0[this.E0 ? 1 : 0].measureText(charSequence16.toString()) > f102;
                                            if (!this.Q) {
                                                charSequence16 = TextUtils.ellipsize(charSequence16, jwb.A0[this.E0 ? 1 : 0], f102, TextUtils.TruncateAt.END);
                                            }
                                            CharSequence l32 = ay3.l(charSequence16, jwb.A0[this.E0 ? 1 : 0].getFontMetricsInt(), false);
                                            ca7 ca7Var222 = this.f1;
                                            CharSequence charSequence38 = (ca7Var222 == null && ca7Var222.s2() && (y13 = am.y1(l32, this.f1.a2, this.J4)) != null) ? y13 : l32;
                                            if (this.Q) {
                                                TextPaint textPaint7 = jwb.A0[this.E0 ? 1 : 0];
                                                Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
                                                TextUtils.TruncateAt truncateAt3 = TextUtils.TruncateAt.END;
                                                staticLayout3 = u8b.b(charSequence38, textPaint7, M8, 0.0f, M8, 2);
                                                this.z2 = staticLayout3;
                                            } else {
                                                staticLayout3 = new StaticLayout(charSequence38, jwb.A0[this.E0 ? 1 : 0], Math.max(M8, this.y2), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                this.z2 = staticLayout3;
                                            }
                                            this.B2 = (this.D2 || !staticLayout3.isRtlCharAt(0)) ? 0.0f : -am.M(f3);
                                            this.C2 = this.z2.isRtlCharAt(0);
                                            this.p3 = an.update(0, (View) this, this.p3, this.z2);
                                            if (this.r2 && !uma.k1) {
                                                int M17 = am.M(9.0f);
                                                this.q3 = am.M(31.0f);
                                                this.M2 = am.M(f2);
                                                this.u3 = am.M(38.0f);
                                                this.C3 = am.M(39.0f);
                                                this.M3 = am.M(this.P ? 35.0f : 38.0f);
                                                this.W2 = am.M(f);
                                                i12 = getMeasuredWidth() - am.M((this.I + 20) - (jh6.a0 ? 0 : 12));
                                                if (jh6.a0) {
                                                    int M18 = am.M(22.0f);
                                                    this.r3 = M18;
                                                    this.b3 = M18;
                                                    this.d3 = M18;
                                                    this.c3 = M18;
                                                    f4 = 39.0f;
                                                    M6 = getMeasuredWidth() - am.M(this.H + 52);
                                                    f8 = 9.0f;
                                                    M7 = M6 - am.M(((this.L4 + 2) * this.R1) + 9);
                                                } else {
                                                    f4 = 39.0f;
                                                    f8 = 9.0f;
                                                    int M19 = am.M(this.I + 4);
                                                    this.r3 = M19;
                                                    this.b3 = M19;
                                                    this.d3 = M19;
                                                    this.c3 = M19;
                                                    M6 = am.M(this.H);
                                                    M7 = am.M(67.0f) + M6;
                                                }
                                                f6 = 13.0f;
                                                f5 = 8.0f;
                                                i13 = M17;
                                                this.u0.F.set(M6, M17, am.M(52.0f) + M6, am.M(52.0f) + i13);
                                                int i39 = 0;
                                                while (true) {
                                                    ImageReceiver[] imageReceiverArr3 = this.V1;
                                                    if (i39 >= imageReceiverArr3.length) {
                                                        break;
                                                    }
                                                    imageReceiverArr3[i39].i0(((this.L4 + 2) * i39) + M7, ((am.M(30.0f) + i13) + (this.Q ? am.M(20.0f) : 0)) - ((this.r2 || uma.k1 || (k7dVar3 = this.t0) == null || k7dVar3.l()) ? 0 : am.M(f8)), am.M(this.L4), am.M(this.L4));
                                                    i39++;
                                                }
                                            } else {
                                                f4 = 39.0f;
                                                f5 = 8.0f;
                                                f6 = 13.0f;
                                                M = am.M(11.0f);
                                                this.q3 = am.M(32.0f);
                                                this.M2 = am.M(13.0f);
                                                this.u3 = am.M(42.33f);
                                                this.C3 = am.M(43.0f);
                                                this.M3 = am.M(42.33f);
                                                this.W2 = am.M(13.0f);
                                                int measuredWidth422 = getMeasuredWidth() - am.M(this.I + 21);
                                                if (jh6.a0) {
                                                    int M20 = am.M(this.I + 6);
                                                    this.r3 = M20;
                                                    this.b3 = M20;
                                                    this.d3 = M20;
                                                    this.c3 = M20;
                                                    M3 = am.M(this.H);
                                                    M4 = am.M(69.0f) + M3;
                                                } else {
                                                    int M21 = am.M(f2);
                                                    this.r3 = M21;
                                                    this.b3 = M21;
                                                    this.d3 = M21;
                                                    this.c3 = M21;
                                                    M3 = getMeasuredWidth() - am.M(this.H + 56);
                                                    M4 = M3 - am.M(31.0f);
                                                }
                                                this.u0.F.set(M3, M, am.M(56.0f) + M3, am.M(56.0f) + M);
                                                i11 = 0;
                                                while (true) {
                                                    imageReceiverArr = this.V1;
                                                    if (i11 < imageReceiverArr.length) {
                                                        break;
                                                    }
                                                    imageReceiverArr[i11].i0(((this.L4 + 2) * i11) + M4, ((am.M(31.0f) + M) + (this.Q ? am.M(20.0f) : 0)) - ((this.r2 || uma.k1 || (k7dVar = this.t0) == null || k7dVar.l()) ? 0 : am.M(9.0f)), am.M(18.0f), am.M(18.0f));
                                                    i11++;
                                                }
                                                i12 = measuredWidth422;
                                                i13 = M;
                                            }
                                            if (jh6.a0) {
                                                this.Y2 = this.b3;
                                                this.Z2 = getMeasuredWidth() - am.M(64.0f);
                                            } else {
                                                this.Z2 = getMeasuredWidth() - am.M(this.I);
                                                this.Y2 = am.M(64.0f);
                                            }
                                            if (this.Q) {
                                                this.q3 = am.M(20.0f) + this.q3;
                                            }
                                            if (((!this.r2 && !uma.k1) || W()) && (k7dVar2 = this.t0) != null && !k7dVar2.l()) {
                                                this.M2 -= am.M(6.0f);
                                                this.W2 -= am.M(6.0f);
                                            }
                                            if (getIsPinned()) {
                                                if (jh6.a0) {
                                                    this.D3 = am.M(14.0f);
                                                } else {
                                                    this.D3 = (getMeasuredWidth() - jwb.j1.getIntrinsicWidth()) - am.M(14.0f);
                                                }
                                            }
                                            if (this.t3) {
                                                int M22 = am.M(29.0f);
                                                i12 -= M22;
                                                if (jh6.a0) {
                                                    this.v3 = am.M(15.666f);
                                                    this.b3 += M22;
                                                    this.d3 += M22;
                                                    this.c3 += M22;
                                                    this.r3 += M22;
                                                } else {
                                                    this.v3 = getMeasuredWidth() - am.M(36.3333f);
                                                }
                                                f7 = 25.0f;
                                            } else if (str20 != null || str27 != null || this.c4 || this.d4) {
                                                f7 = 25.0f;
                                                if (str20 != null) {
                                                    this.O3 = Math.max(am.M(f5), (int) Math.ceil(jwb.L0.measureText(str20)));
                                                    this.X3 = new StaticLayout(str20, jwb.L0, this.O3, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                                    int M23 = am.M(f) + this.O3;
                                                    i12 -= M23;
                                                    if (jh6.a0) {
                                                        this.N3 = am.M(15.666f);
                                                        this.b3 += M23;
                                                        this.d3 += M23;
                                                        this.c3 += M23;
                                                        this.r3 += M23;
                                                    } else {
                                                        this.N3 = zr8.D(12.666f, this.O3, getMeasuredWidth() - am.M(15.666f));
                                                    }
                                                    this.G3 = true;
                                                } else {
                                                    this.O3 = 0;
                                                }
                                                if (str27 != null) {
                                                    if (this.J0 != 0) {
                                                        this.h4 = Math.max(am.M(f5), (int) Math.ceil(jwb.L0.measureText(str27)));
                                                        this.i4 = new StaticLayout(str27, jwb.L0, this.h4, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                                    } else {
                                                        this.h4 = am.M(f5);
                                                    }
                                                    int M24 = am.M(f) + this.h4;
                                                    i12 -= M24;
                                                    if (jh6.a0) {
                                                        int M25 = am.M(15.666f);
                                                        int i40 = this.O3;
                                                        this.e4 = M25 + (i40 != 0 ? i40 + am.M(f) : 0);
                                                        this.b3 += M24;
                                                        this.d3 += M24;
                                                        this.c3 += M24;
                                                        this.r3 += M24;
                                                    } else {
                                                        int D2 = zr8.D(12.666f, this.h4, getMeasuredWidth()) - am.M(15.666f);
                                                        int i41 = this.O3;
                                                        this.e4 = D2 - (i41 != 0 ? i41 + am.M(f) : 0);
                                                    }
                                                    this.b4 = true;
                                                } else {
                                                    this.h4 = 0;
                                                }
                                                if (this.c4) {
                                                    int M26 = am.M(25.0f);
                                                    i12 -= M26;
                                                    if (jh6.a0) {
                                                        int M27 = am.M(15.666f);
                                                        this.f4 = M27;
                                                        if (this.b4) {
                                                            int i42 = this.h4;
                                                            M27 += i42 != 0 ? i42 + am.M(f) : 0;
                                                            this.f4 = M27;
                                                        }
                                                        if (this.G3) {
                                                            int i43 = this.O3;
                                                            this.f4 = M27 + (i43 != 0 ? i43 + am.M(f) : 0);
                                                        }
                                                        this.b3 += M26;
                                                        this.d3 += M26;
                                                        this.c3 += M26;
                                                        this.r3 += M26;
                                                    } else {
                                                        int measuredWidth5 = getMeasuredWidth() - am.M(36.332f);
                                                        this.f4 = measuredWidth5;
                                                        if (this.b4) {
                                                            int i44 = this.h4;
                                                            measuredWidth5 -= i44 != 0 ? i44 + am.M(f) : 0;
                                                            this.f4 = measuredWidth5;
                                                        }
                                                        if (this.G3) {
                                                            int i45 = this.O3;
                                                            this.f4 = measuredWidth5 - (i45 != 0 ? i45 + am.M(f) : 0);
                                                        }
                                                    }
                                                }
                                                if (this.d4) {
                                                    int M28 = am.M(25.0f);
                                                    i12 -= M28;
                                                    if (jh6.a0) {
                                                        int M29 = am.M(15.666f);
                                                        this.g4 = M29;
                                                        if (this.c4) {
                                                            M29 += am.M(25.0f);
                                                            this.g4 = M29;
                                                        }
                                                        if (this.b4) {
                                                            int i46 = this.h4;
                                                            M29 += i46 != 0 ? i46 + am.M(f) : 0;
                                                            this.g4 = M29;
                                                        }
                                                        if (this.G3) {
                                                            int i47 = this.O3;
                                                            this.g4 = M29 + (i47 != 0 ? i47 + am.M(f) : 0);
                                                        }
                                                        this.b3 += M28;
                                                        this.d3 += M28;
                                                        this.c3 += M28;
                                                        this.r3 += M28;
                                                    } else {
                                                        int measuredWidth6 = getMeasuredWidth() - am.M(36.332f);
                                                        this.g4 = measuredWidth6;
                                                        if (this.c4) {
                                                            measuredWidth6 -= am.M(25.0f);
                                                            this.g4 = measuredWidth6;
                                                        }
                                                        if (this.b4) {
                                                            int i48 = this.h4;
                                                            measuredWidth6 -= i48 != 0 ? i48 + am.M(f) : 0;
                                                            this.g4 = measuredWidth6;
                                                        }
                                                        if (this.G3) {
                                                            int i49 = this.O3;
                                                            this.g4 = measuredWidth6 - (i49 != 0 ? i49 + am.M(f) : 0);
                                                        }
                                                    }
                                                }
                                            } else if (!this.J1 || V() || W() || U() || !rjc.v(this.f2) || !this.f2.bot_has_main_app) {
                                                f7 = 25.0f;
                                                this.G3 = false;
                                                this.b4 = false;
                                            } else {
                                                setOpenBotButton(true);
                                                int M30 = (int) (am.M(26.0f) + this.I1.c);
                                                int M31 = am.M(f6);
                                                i12 -= M30;
                                                int M32 = (this.r2 || uma.k1) ? am.M(40.0f) : this.P ? am.M(33.0f) : am.M(f3);
                                                boolean z33 = jh6.a0;
                                                RectF rectF = this.H1;
                                                if (z33) {
                                                    int M33 = am.M(f6);
                                                    f7 = 25.0f;
                                                    rectF.set(am.M(f6), M32, M33 + M30, am.M(28.0f) + M32);
                                                    int i50 = M30 + M31;
                                                    this.b3 += i50;
                                                    this.d3 += i50;
                                                    this.c3 += i50;
                                                    this.r3 += i50;
                                                } else {
                                                    rectF.set((getMeasuredWidth() - M30) - am.M(f6), M32, getMeasuredWidth() - am.M(f6), am.M(28.0f) + M32);
                                                    f7 = 25.0f;
                                                }
                                                this.G3 = false;
                                                this.b4 = false;
                                            }
                                            z12 = this.t3 && this.G0 == null && !V() && !W() && !U() && (this.S0 > 0 || this.T0) && (ca7Var8 = this.f1) != null && !ca7Var8.P3() && (this.f1.k.action instanceof TLRPC.TL_messageActionGramTransfer);
                                            this.H3 = z12;
                                            if (z12) {
                                                int M34 = (this.G3 && this.L3) ? this.O3 + am.M(f) : 0;
                                                if (this.b4 && this.L3) {
                                                    M34 = gp9.w(f, this.h4, M34);
                                                }
                                                if (this.c4) {
                                                    M34 += am.M(f7);
                                                }
                                                if (this.d4) {
                                                    M34 += am.M(f7);
                                                }
                                                if (this.E1) {
                                                    M34 = gp9.w(4.0f, (int) this.H1.width(), M34);
                                                }
                                                this.I3 = jh6.a0 ? am.M(15.666f) + M34 : xz6.x(43.666f, getMeasuredWidth(), M34);
                                                i12 -= am.M(32.0f);
                                                if (jh6.a0) {
                                                    this.b3 = am.M(32.0f) + this.b3;
                                                    this.d3 = am.M(32.0f) + this.d3;
                                                    this.c3 = am.M(32.0f) + this.c3;
                                                    this.r3 = am.M(32.0f) + this.r3;
                                                }
                                            }
                                            if (z16) {
                                                if (charSequence17 == null) {
                                                    charSequence17 = "";
                                                }
                                                int length5 = charSequence17.length();
                                                CharSequence charSequence39 = charSequence17;
                                                if (length5 > 150) {
                                                    charSequence39 = charSequence17.subSequence(0, ru7.f2);
                                                }
                                                charSequence17 = ay3.l(((this.r2 || uma.k1) && !S() && charSequence18 == null) ? am.W2(charSequence39) : am.M2(charSequence39), jwb.E0[this.E0 ? 1 : 0].getFontMetricsInt(), false);
                                                ca7 ca7Var25 = this.f1;
                                                if (ca7Var25 != null && (y12 = am.y1(charSequence17, ca7Var25.a2, this.J4)) != null) {
                                                    charSequence17 = y12;
                                                }
                                            }
                                            max = Math.max(am.M(12.0f), i12);
                                            this.g3 = am.M((!this.r2 || uma.k1) ? 58.0f : 62.0f);
                                            if (((!this.r2 && !uma.k1) || W()) && S()) {
                                                this.g3 -= am.M(!W() ? 10.0f : 12.0f);
                                            }
                                            W = W();
                                            boolean z2522 = this.r2;
                                            if (!W) {
                                                this.a3 = am.M((z2522 || uma.k1) ? 34.0f : f4);
                                                int i51 = 0;
                                                while (true) {
                                                    ImageReceiver[] imageReceiverArr4 = this.V1;
                                                    if (i51 >= imageReceiverArr4.length) {
                                                        break;
                                                    }
                                                    imageReceiverArr4[i51].M0 = this.g3;
                                                    i51++;
                                                }
                                            } else if ((z2522 || uma.k1) && !S() && charSequence18 != null && (this.J0 == 0 || this.M0 == 1)) {
                                                try {
                                                    ca7Var7 = this.f1;
                                                } catch (Exception e4) {
                                                    e = e4;
                                                }
                                                if (ca7Var7 != null && ca7Var7.s2()) {
                                                    CharSequence y15 = am.y1(charSequence18, this.f1.a2, this.J4);
                                                    if (y15 != null) {
                                                        charSequence20 = y15;
                                                        TextPaint textPaint8 = jwb.F0;
                                                        Layout.Alignment alignment4 = Layout.Alignment.ALIGN_NORMAL;
                                                        TextUtils.TruncateAt truncateAt4 = TextUtils.TruncateAt.END;
                                                        this.s3 = u8b.b(charSequence20, textPaint8, max, 0.0f, max, 1);
                                                        charSequence18 = charSequence20;
                                                        this.a3 = am.M(51.0f);
                                                        M5 = (this.R || !this.P) ? 0 : am.M(20.0f);
                                                        i14 = 0;
                                                        while (true) {
                                                            imageReceiverArr2 = this.V1;
                                                            if (i14 >= imageReceiverArr2.length) {
                                                                break;
                                                            }
                                                            imageReceiverArr2[i14].M0 = am.M(40.0f) + i13 + M5;
                                                            i14++;
                                                        }
                                                    }
                                                }
                                                charSequence20 = charSequence18;
                                                TextPaint textPaint82 = jwb.F0;
                                                Layout.Alignment alignment42 = Layout.Alignment.ALIGN_NORMAL;
                                                TextUtils.TruncateAt truncateAt42 = TextUtils.TruncateAt.END;
                                                this.s3 = u8b.b(charSequence20, textPaint82, max, 0.0f, max, 1);
                                                charSequence18 = charSequence20;
                                                this.a3 = am.M(51.0f);
                                                if (this.R) {
                                                }
                                                i14 = 0;
                                                while (true) {
                                                    imageReceiverArr2 = this.V1;
                                                    if (i14 >= imageReceiverArr2.length) {
                                                    }
                                                    imageReceiverArr2[i14].M0 = am.M(40.0f) + i13 + M5;
                                                    i14++;
                                                }
                                            } else {
                                                this.s3 = null;
                                                if (this.r2 || uma.k1) {
                                                    this.a3 = am.M(32.0f);
                                                    int M35 = (this.R && this.P) ? am.M(20.0f) : 0;
                                                    int i52 = 0;
                                                    while (true) {
                                                        ImageReceiver[] imageReceiverArr5 = this.V1;
                                                        if (i52 >= imageReceiverArr5.length) {
                                                            break;
                                                        }
                                                        imageReceiverArr5[i52].M0 = am.M(21.0f) + i13 + M35;
                                                        i52++;
                                                    }
                                                } else {
                                                    this.a3 = am.M(f4);
                                                }
                                            }
                                            if (this.Q) {
                                                this.a3 = am.M(20.0f) + this.a3;
                                            }
                                            this.n3 = an.update(0, (View) this, this.n3, this.s3);
                                            if (TextUtils.isEmpty(str19)) {
                                                this.h3 = null;
                                            } else {
                                                this.h3 = new StaticLayout(TextUtils.ellipsize(ay3.l(str19, this.a0.getFontMetricsInt(), false), this.a0, max - am.M(26.0f), TextUtils.TruncateAt.END), this.a0, max - am.M(20.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                this.k3.addAll(this.l3);
                                                this.l3.clear();
                                                qxa.c(this, this.h3, this.k3, this.l3);
                                            }
                                            this.o3 = an.update(0, (View) this, this.o3, this.h3);
                                            if (!TextUtils.isEmpty(charSequence15)) {
                                                if ((this.r2 || uma.k1) && !S()) {
                                                    TextPaint textPaint9 = jwb.G0[this.E0 ? 1 : 0];
                                                    Layout.Alignment alignment5 = Layout.Alignment.ALIGN_NORMAL;
                                                    float M36 = am.M(1.0f);
                                                    TextUtils.TruncateAt truncateAt5 = TextUtils.TruncateAt.END;
                                                    this.f3 = u8b.b(charSequence15, textPaint9, max, M36, max, 1);
                                                } else {
                                                    int i53 = max;
                                                    try {
                                                        this.f3 = new StaticLayout(TextUtils.ellipsize(charSequence15, this.a0, max - am.M(12.0f), TextUtils.TruncateAt.END), jwb.G0[this.E0 ? 1 : 0], i53, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                    } catch (Exception e5) {
                                                        e = e5;
                                                        max = i53;
                                                        lf4.f(e);
                                                        if (charSequence17 instanceof Spannable) {
                                                        }
                                                        if (this.r2) {
                                                        }
                                                        this.a0 = jwb.E0[this.E0 ? 1 : 0];
                                                        charSequence21 = charSequence18;
                                                        charSequence22 = null;
                                                        Layout.Alignment alignment22 = Layout.Alignment.ALIGN_NORMAL;
                                                        if (this.r2) {
                                                        }
                                                        if (this.R1 > 0) {
                                                        }
                                                        int i2522 = max;
                                                        TextPaint textPaint622 = this.a0;
                                                        float M1022 = am.M(1.0f);
                                                        TextUtils.TruncateAt truncateAt22 = TextUtils.TruncateAt.END;
                                                        this.e3 = u8b.b(charSequence21, textPaint622, i2522, M1022, i2522, charSequence22 == null ? 1 : 2);
                                                        max = i2522;
                                                        this.i3.addAll(this.j3);
                                                        this.j3.clear();
                                                        b2 = 3;
                                                        qxa.b(this, this.e3, -2, -2, this.i3, this.j3);
                                                        this.m3 = an.update(0, (View) this, this.m3, this.e3);
                                                        z13 = jh6.a0;
                                                        StaticLayout staticLayout422 = this.z2;
                                                        if (z13) {
                                                        }
                                                        staticLayout2 = this.f3;
                                                        if (staticLayout2 != null) {
                                                        }
                                                        l0();
                                                    }
                                                }
                                            }
                                            if (charSequence17 instanceof Spannable) {
                                                try {
                                                    Spannable spannable = (Spannable) charSequence17;
                                                    for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
                                                        if ((obj instanceof ClickableSpan) || (obj instanceof im2) || ((this.K0 == 0 && !V() && (obj instanceof dgc)) || (obj instanceof em2) || (obj instanceof p99) || (obj instanceof o99) || ((obj instanceof StyleSpan) && ((StyleSpan) obj).getStyle() == 1))) {
                                                            spannable.removeSpan(obj);
                                                        }
                                                    }
                                                } catch (Exception e6) {
                                                    e = e6;
                                                    staticLayout = null;
                                                    b2 = 3;
                                                    this.e3 = staticLayout;
                                                    lf4.f(e);
                                                    this.m3 = an.update(0, (View) this, this.m3, this.e3);
                                                    z13 = jh6.a0;
                                                    StaticLayout staticLayout4222 = this.z2;
                                                    if (z13) {
                                                    }
                                                    staticLayout2 = this.f3;
                                                    if (staticLayout2 != null) {
                                                    }
                                                    l0();
                                                }
                                            }
                                            if ((!this.r2 || uma.k1) && !S() && this.J0 != 0 && this.M0 > 1) {
                                                this.a0 = jwb.E0[this.E0 ? 1 : 0];
                                                charSequence21 = charSequence18;
                                                charSequence22 = null;
                                            } else {
                                                if ((this.r2 || uma.k1) && !S() && charSequence18 == null) {
                                                    charSequence23 = charSequence17;
                                                    if (ve2.p0(this.g2)) {
                                                        charSequence23 = charSequence17;
                                                    }
                                                    charSequence22 = charSequence18;
                                                    charSequence21 = charSequence23;
                                                }
                                                charSequence23 = (W() || !(charSequence17 instanceof Spanned) || ((vh3[]) ((Spanned) charSequence17).getSpans(0, charSequence17.length(), vh3.class)).length > 0) ? TextUtils.ellipsize(charSequence17, this.a0, max - am.M(12.0f), TextUtils.TruncateAt.END) : TextUtils.ellipsize(charSequence17, this.a0, max - am.M(((this.L4 + 2) * this.R1) + 15), TextUtils.TruncateAt.END);
                                                charSequence22 = charSequence18;
                                                charSequence21 = charSequence23;
                                            }
                                            Layout.Alignment alignment222 = Layout.Alignment.ALIGN_NORMAL;
                                            if ((!this.r2 || uma.k1) && !S()) {
                                                if (this.R1 > 0 && charSequence22 != null) {
                                                    max += am.M(5.0f);
                                                }
                                                int i25222 = max;
                                                TextPaint textPaint6222 = this.a0;
                                                float M10222 = am.M(1.0f);
                                                TextUtils.TruncateAt truncateAt222 = TextUtils.TruncateAt.END;
                                                this.e3 = u8b.b(charSequence21, textPaint6222, i25222, M10222, i25222, charSequence22 == null ? 1 : 2);
                                                max = i25222;
                                            } else {
                                                if (this.R1 > 0) {
                                                    max += am.M(((this.L4 + 2) * r0) + 3);
                                                    if (jh6.a0 && !W()) {
                                                        this.b3 -= am.M(((this.L4 + 2) * this.R1) + 3);
                                                    }
                                                }
                                                int i54 = max;
                                                try {
                                                    this.e3 = new StaticLayout(charSequence21, this.a0, i54, alignment222, 1.0f, 0.0f, false);
                                                    max = i54;
                                                } catch (Exception e7) {
                                                    e = e7;
                                                    b2 = 3;
                                                    max = i54;
                                                    staticLayout = null;
                                                    this.e3 = staticLayout;
                                                    lf4.f(e);
                                                    this.m3 = an.update(0, (View) this, this.m3, this.e3);
                                                    z13 = jh6.a0;
                                                    StaticLayout staticLayout42222 = this.z2;
                                                    if (z13) {
                                                    }
                                                    staticLayout2 = this.f3;
                                                    if (staticLayout2 != null) {
                                                    }
                                                    l0();
                                                }
                                            }
                                            this.i3.addAll(this.j3);
                                            this.j3.clear();
                                            b2 = 3;
                                            qxa.b(this, this.e3, -2, -2, this.i3, this.j3);
                                            this.m3 = an.update(0, (View) this, this.m3, this.e3);
                                            z13 = jh6.a0;
                                            StaticLayout staticLayout422222 = this.z2;
                                            if (z13) {
                                                if (staticLayout422222 != null && staticLayout422222.getLineCount() > 0) {
                                                    float lineRight = this.z2.getLineRight(0);
                                                    if (this.D2) {
                                                        lineRight = Math.min(this.y2, lineRight);
                                                    }
                                                    if (lineRight == this.y2) {
                                                        double ceil2 = Math.ceil(this.z2.getLineWidth(0));
                                                        if (this.D2) {
                                                            ceil2 = Math.min(this.y2, ceil2);
                                                        }
                                                        double d2 = this.y2;
                                                        if (ceil2 < d2) {
                                                            this.x2 = (int) (this.x2 - (d2 - ceil2));
                                                        }
                                                    }
                                                    if (this.k4) {
                                                        this.x2 = am.M(21.0f) + this.x2;
                                                    }
                                                    int M37 = (int) (this.x2 + lineRight + am.M(6.0f));
                                                    this.H2 = M37;
                                                    if (this.l4) {
                                                        this.I2 = am.M(30.0f) + M37;
                                                    } else if (this.p4 == b2) {
                                                        this.I2 = am.M(6.0f) + jwb.h1.getIntrinsicWidth() + M37;
                                                    }
                                                }
                                                StaticLayout staticLayout5 = this.e3;
                                                float f11 = 2.1474836E9f;
                                                if (staticLayout5 != null && (lineCount3 = staticLayout5.getLineCount()) > 0) {
                                                    float f12 = 2.1474836E9f;
                                                    for (int i55 = 0; i55 < lineCount3; i55++) {
                                                        f12 = Math.min(f12, this.e3.getLineLeft(i55));
                                                    }
                                                    this.b3 = (int) (this.b3 - f12);
                                                }
                                                StaticLayout staticLayout6 = this.h3;
                                                if (staticLayout6 != null && (lineCount2 = staticLayout6.getLineCount()) > 0) {
                                                    float f13 = 2.1474836E9f;
                                                    for (int i56 = 0; i56 < lineCount2; i56++) {
                                                        f13 = Math.min(f13, this.h3.getLineLeft(i56));
                                                    }
                                                    this.c3 = (int) (this.c3 - f13);
                                                }
                                                StaticLayout staticLayout7 = this.f3;
                                                if (staticLayout7 != null && (lineCount = staticLayout7.getLineCount()) > 0) {
                                                    for (int i57 = 0; i57 < lineCount; i57++) {
                                                        f11 = Math.min(f11, this.f3.getLineLeft(i57));
                                                    }
                                                    this.d3 = (int) (this.d3 - f11);
                                                }
                                                StaticLayout staticLayout8 = this.s3;
                                                if (staticLayout8 != null && staticLayout8.getLineCount() > 0) {
                                                    this.r3 = (int) (this.r3 - this.s3.getLineLeft(0));
                                                }
                                            } else {
                                                if (staticLayout422222 != null && staticLayout422222.getLineCount() > 0) {
                                                    float lineLeft = this.z2.getLineLeft(0);
                                                    double ceil3 = Math.ceil(this.z2.getLineWidth(0));
                                                    int M38 = am.M(12.0f) + this.x2;
                                                    this.x2 = M38;
                                                    if (this.k4) {
                                                        this.x2 = am.M(21.0f) + M38;
                                                    }
                                                    if (this.D2) {
                                                        ceil3 = Math.min(this.y2, ceil3);
                                                    }
                                                    boolean z34 = this.Z0;
                                                    if ((z34 || this.b1 || this.c1 > 0.0f) && this.p4 == b2) {
                                                        int M39 = (int) ((((this.y2 - ceil3) + this.x2) - am.M(6.0f)) - jwb.h1.getIntrinsicWidth());
                                                        this.H2 = M39;
                                                        this.I2 = (M39 - am.M(6.0f)) - jwb.b1.getIntrinsicWidth();
                                                    } else if ((z34 || this.b1 || this.c1 > 0.0f) && !this.j4 && this.p4 == 0) {
                                                        boolean z35 = this.l4;
                                                        int i58 = this.x2;
                                                        int i59 = this.y2;
                                                        if (z35) {
                                                            int M40 = (int) ((((i59 - ceil3) - lineLeft) + i58) - am.M(24.0f));
                                                            this.H2 = M40;
                                                            this.I2 = (M40 - am.M(6.0f)) - jwb.b1.getIntrinsicWidth();
                                                        } else {
                                                            this.H2 = (int) ((((i59 - ceil3) + i58) - am.M(6.0f)) - jwb.b1.getIntrinsicWidth());
                                                        }
                                                    } else if (this.j4) {
                                                        this.H2 = (int) ((((this.y2 - ceil3) + this.x2) - am.M(6.0f)) - jwb.e1.getIntrinsicWidth());
                                                    } else if (this.l4) {
                                                        int M41 = (int) ((((this.y2 - ceil3) - lineLeft) + this.x2) - am.M(24.0f));
                                                        this.H2 = M41;
                                                        this.I2 = (M41 - am.M(6.0f)) - jwb.b1.getIntrinsicWidth();
                                                    } else {
                                                        byte b5 = this.p4;
                                                        int i60 = this.x2;
                                                        int i61 = this.y2;
                                                        if (b5 != 0) {
                                                            double M42 = ((i61 - ceil3) + i60) - am.M(6.0f);
                                                            byte b6 = this.p4;
                                                            this.H2 = (int) (M42 - (b6 != 1 ? b6 != b2 ? jwb.g1 : jwb.h1 : jwb.f1).getIntrinsicWidth());
                                                        } else {
                                                            this.H2 = (int) ((((i61 - ceil3) + i60) - am.M(6.0f)) - jwb.b1.getIntrinsicWidth());
                                                        }
                                                    }
                                                    if (lineLeft == 0.0f) {
                                                        double d3 = this.y2;
                                                        if (ceil3 < d3) {
                                                            this.x2 = (int) ((d3 - ceil3) + this.x2);
                                                        }
                                                    }
                                                }
                                                StaticLayout staticLayout9 = this.e3;
                                                int i62 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                if (staticLayout9 != null && (lineCount6 = staticLayout9.getLineCount()) > 0) {
                                                    int i63 = Integer.MAX_VALUE;
                                                    int i64 = 0;
                                                    while (true) {
                                                        if (i64 >= lineCount6) {
                                                            break;
                                                        }
                                                        if (this.e3.getLineLeft(i64) != 0.0f) {
                                                            i63 = 0;
                                                            break;
                                                        } else {
                                                            i63 = Math.min(i63, (int) (max - Math.ceil(this.e3.getLineWidth(i64))));
                                                            i64++;
                                                        }
                                                    }
                                                    if (i63 != Integer.MAX_VALUE) {
                                                        this.b3 += i63;
                                                    }
                                                }
                                                StaticLayout staticLayout10 = this.f3;
                                                if (staticLayout10 != null && (lineCount5 = staticLayout10.getLineCount()) > 0) {
                                                    int i65 = Integer.MAX_VALUE;
                                                    int i66 = 0;
                                                    while (true) {
                                                        if (i66 >= lineCount5) {
                                                            break;
                                                        }
                                                        if (this.f3.getLineLeft(i66) != 0.0f) {
                                                            i65 = 0;
                                                            break;
                                                        } else {
                                                            i65 = Math.min(i65, (int) (max - Math.ceil(this.f3.getLineWidth(i66))));
                                                            i66++;
                                                        }
                                                    }
                                                    if (i65 != Integer.MAX_VALUE) {
                                                        this.d3 += i65;
                                                    }
                                                }
                                                StaticLayout staticLayout11 = this.s3;
                                                if (staticLayout11 != null && staticLayout11.getLineCount() > 0 && this.s3.getLineLeft(0) == 0.0f) {
                                                    double ceil4 = Math.ceil(this.s3.getLineWidth(0));
                                                    double d4 = max;
                                                    if (ceil4 < d4) {
                                                        this.r3 = (int) ((d4 - ceil4) + this.r3);
                                                    }
                                                }
                                                StaticLayout staticLayout12 = this.h3;
                                                if (staticLayout12 != null && (lineCount4 = staticLayout12.getLineCount()) > 0) {
                                                    for (int i67 = 0; i67 < lineCount4; i67++) {
                                                        i62 = (int) Math.min(i62, this.h3.getWidth() - this.h3.getLineRight(i67));
                                                    }
                                                    this.c3 += i62;
                                                }
                                            }
                                            staticLayout2 = this.f3;
                                            if (staticLayout2 != null && this.j2 >= 0 && staticLayout2.getText().length() > 0) {
                                                if (i7 >= 0 || (i15 = i7 + 1) >= this.f3.getText().length()) {
                                                    primaryHorizontal = this.f3.getPrimaryHorizontal(0);
                                                    primaryHorizontal2 = this.f3.getPrimaryHorizontal(1);
                                                } else {
                                                    primaryHorizontal = this.f3.getPrimaryHorizontal(i7);
                                                    primaryHorizontal2 = this.f3.getPrimaryHorizontal(i15);
                                                }
                                                int i68 = this.d3;
                                                if (primaryHorizontal >= primaryHorizontal2) {
                                                    this.C4 = (int) (i68 + primaryHorizontal);
                                                } else {
                                                    this.C4 = (int) (i68 + primaryHorizontal2 + am.M(3.0f));
                                                }
                                            }
                                            l0();
                                        }
                                        str17 = jh6.L0(2131754121);
                                    }
                                    str19 = str27;
                                    i7 = i4;
                                    charSequence16 = str17;
                                    str27 = str15;
                                    charSequence15 = charSequence4;
                                    str20 = str14;
                                    charSequence19 = charSequence5;
                                }
                                str13 = "";
                                ca7Var4 = this.f1;
                                if (ca7Var4 != null) {
                                }
                                this.Q2 = false;
                                this.R2 = false;
                                this.S2 = ca7Var4 == null && ca7Var4.o4() && this.H0 == djc.h(this.F0).e();
                                z7 = false;
                                this.G3 = false;
                                this.b4 = false;
                                this.c4 = false;
                                this.d4 = false;
                                this.t3 = false;
                                str14 = str3;
                                str15 = str14;
                                this.P2 = z7;
                                s1 = li7.s1(this.F0);
                                if (this.j1 == 0) {
                                    this.z3 = true;
                                    this.P2 = true;
                                    i8 = s1.v2;
                                    if (i8 != 0) {
                                    }
                                }
                                str16 = str13;
                                str17 = this.L0;
                                if (str17 == null) {
                                }
                                str19 = str27;
                                i7 = i4;
                                charSequence16 = str17;
                                str27 = str15;
                                charSequence15 = charSequence4;
                                str20 = str14;
                                charSequence19 = charSequence5;
                            }
                        }
                    }
                    if (ve2.T(this.g2)) {
                        TLRPC.Chat chat11 = this.g2;
                        if (!chat11.megagroup) {
                            if (!chat11.creator) {
                                TLRPC.TL_chatAdminRights tL_chatAdminRights = chat11.admin_rights;
                                if (tL_chatAdminRights != null) {
                                }
                                this.l2 = null;
                                this.k2 = false;
                                str2 = "d ";
                                if (!W()) {
                                }
                                if (!this.x0) {
                                    this.y0 = true;
                                    SpannableStringBuilder spannableStringBuilder112 = new SpannableStringBuilder(charSequence5);
                                    spannableStringBuilder112.insert(0, (CharSequence) str2);
                                    wo2 wo2Var32 = new wo2(getContext().getDrawable(R.drawable.mini_gift).mutate());
                                    wo2Var32.I = 1.25f;
                                    wo2Var32.J = 1.25f;
                                    wo2Var32.H = 0.9f;
                                    wo2Var32.x = 0.9f;
                                    spannableStringBuilder112.setSpan(wo2Var32, 0, 1, 0);
                                    tL_textWithEntities = ((TLRPC.TL_messageActionStarGift) this.f1.k.action).message;
                                    if (tL_textWithEntities != null) {
                                        this.a0 = jwb.E0[this.E0 ? 1 : 0];
                                    }
                                    charSequence5 = spannableStringBuilder112;
                                }
                                if (TextUtils.isEmpty(this.I0)) {
                                }
                                str13 = "";
                                ca7Var4 = this.f1;
                                if (ca7Var4 != null) {
                                }
                                this.Q2 = false;
                                this.R2 = false;
                                this.S2 = ca7Var4 == null && ca7Var4.o4() && this.H0 == djc.h(this.F0).e();
                                z7 = false;
                                this.G3 = false;
                                this.b4 = false;
                                this.c4 = false;
                                this.d4 = false;
                                this.t3 = false;
                                str14 = str3;
                                str15 = str14;
                                this.P2 = z7;
                                s1 = li7.s1(this.F0);
                                if (this.j1 == 0) {
                                }
                                str16 = str13;
                                str17 = this.L0;
                                if (str17 == null) {
                                }
                                str19 = str27;
                                i7 = i4;
                                charSequence16 = str17;
                                str27 = str15;
                                charSequence15 = charSequence4;
                                str20 = str14;
                                charSequence19 = charSequence5;
                            }
                        }
                    }
                    chat = this.g2;
                    if (chat != null) {
                        if (chat.left) {
                        }
                        this.l2 = null;
                        this.k2 = false;
                        str2 = "d ";
                        if (!W()) {
                        }
                        if (!this.x0) {
                        }
                        if (TextUtils.isEmpty(this.I0)) {
                        }
                        str13 = "";
                        ca7Var4 = this.f1;
                        if (ca7Var4 != null) {
                        }
                        this.Q2 = false;
                        this.R2 = false;
                        this.S2 = ca7Var4 == null && ca7Var4.o4() && this.H0 == djc.h(this.F0).e();
                        z7 = false;
                        this.G3 = false;
                        this.b4 = false;
                        this.c4 = false;
                        this.d4 = false;
                        this.t3 = false;
                        str14 = str3;
                        str15 = str14;
                        this.P2 = z7;
                        s1 = li7.s1(this.F0);
                        if (this.j1 == 0) {
                        }
                        str16 = str13;
                        str17 = this.L0;
                        if (str17 == null) {
                        }
                        str19 = str27;
                        i7 = i4;
                        charSequence16 = str17;
                        str27 = str15;
                        charSequence15 = charSequence4;
                        str20 = str14;
                        charSequence19 = charSequence5;
                    }
                    if (ve2.c0(chat)) {
                    }
                    str2 = "d ";
                    if (!W()) {
                    }
                    if (!this.x0) {
                    }
                    if (TextUtils.isEmpty(this.I0)) {
                    }
                    str13 = "";
                    ca7Var4 = this.f1;
                    if (ca7Var4 != null) {
                    }
                    this.Q2 = false;
                    this.R2 = false;
                    this.S2 = ca7Var4 == null && ca7Var4.o4() && this.H0 == djc.h(this.F0).e();
                    z7 = false;
                    this.G3 = false;
                    this.b4 = false;
                    this.c4 = false;
                    this.d4 = false;
                    this.t3 = false;
                    str14 = str3;
                    str15 = str14;
                    this.P2 = z7;
                    s1 = li7.s1(this.F0);
                    if (this.j1 == 0) {
                    }
                    str16 = str13;
                    str17 = this.L0;
                    if (str17 == null) {
                    }
                    str19 = str27;
                    i7 = i4;
                    charSequence16 = str17;
                    str27 = str15;
                    charSequence15 = charSequence4;
                    str20 = str14;
                    charSequence19 = charSequence5;
                }
                draftMessage = this.l2;
                if (draftMessage != null) {
                    if (i2 > draftMessage.date) {
                    }
                }
                if (ve2.T(this.g2)) {
                }
                chat = this.g2;
                if (chat != null) {
                }
                if (ve2.c0(chat)) {
                }
                str2 = "d ";
                if (!W()) {
                }
                if (!this.x0) {
                }
                if (TextUtils.isEmpty(this.I0)) {
                }
                str13 = "";
                ca7Var4 = this.f1;
                if (ca7Var4 != null) {
                }
                this.Q2 = false;
                this.R2 = false;
                this.S2 = ca7Var4 == null && ca7Var4.o4() && this.H0 == djc.h(this.F0).e();
                z7 = false;
                this.G3 = false;
                this.b4 = false;
                this.c4 = false;
                this.d4 = false;
                this.t3 = false;
                str14 = str3;
                str15 = str14;
                this.P2 = z7;
                s1 = li7.s1(this.F0);
                if (this.j1 == 0) {
                }
                str16 = str13;
                str17 = this.L0;
                if (str17 == null) {
                }
                str19 = str27;
                i7 = i4;
                charSequence16 = str17;
                str27 = str15;
                charSequence15 = charSequence4;
                str20 = str14;
                charSequence19 = charSequence5;
            }
            str = "%d";
            charSequence = charSequence25;
            i2 = this.R0;
            if (i2 == 0) {
                i2 = ca7Var6.k.date;
            }
            if (!this.P) {
            }
            if (!this.k2) {
            }
            draftMessage = this.l2;
            if (draftMessage != null) {
            }
            if (ve2.T(this.g2)) {
            }
            chat = this.g2;
            if (chat != null) {
            }
            if (ve2.c0(chat)) {
            }
            str2 = "d ";
            if (!W()) {
            }
            if (!this.x0) {
            }
            if (TextUtils.isEmpty(this.I0)) {
            }
            str13 = "";
            ca7Var4 = this.f1;
            if (ca7Var4 != null) {
            }
            this.Q2 = false;
            this.R2 = false;
            this.S2 = ca7Var4 == null && ca7Var4.o4() && this.H0 == djc.h(this.F0).e();
            z7 = false;
            this.G3 = false;
            this.b4 = false;
            this.c4 = false;
            this.d4 = false;
            this.t3 = false;
            str14 = str3;
            str15 = str14;
            this.P2 = z7;
            s1 = li7.s1(this.F0);
            if (this.j1 == 0) {
            }
            str16 = str13;
            str17 = this.L0;
            if (str17 == null) {
            }
            str19 = str27;
            i7 = i4;
            charSequence16 = str17;
            str27 = str15;
            charSequence15 = charSequence4;
            str20 = str14;
            charSequence19 = charSequence5;
        }
        charSequence18 = L0;
        charSequence17 = charSequence19;
        if (z5) {
        }
        if (J()) {
        }
        if (jh6.a0) {
        }
        if (this.G2) {
        }
        if (this.S2) {
        }
        if (this.Z0) {
        }
        if (!this.l4) {
        }
        if (z11) {
        }
        if (this.k4) {
        }
        M8 = this.y2 - am.M(12.0f);
        if (M8 < 0) {
        }
        if (charSequence16 instanceof String) {
        }
        if (this.D2) {
        }
        float f1022 = M8;
        this.R = jwb.A0[this.E0 ? 1 : 0].measureText(charSequence16.toString()) > f1022;
        if (!this.Q) {
        }
        CharSequence l322 = ay3.l(charSequence16, jwb.A0[this.E0 ? 1 : 0].getFontMetricsInt(), false);
        ca7 ca7Var2222 = this.f1;
        if (ca7Var2222 == null) {
        }
        if (this.Q) {
        }
        this.B2 = (this.D2 || !staticLayout3.isRtlCharAt(0)) ? 0.0f : -am.M(f3);
        this.C2 = this.z2.isRtlCharAt(0);
        this.p3 = an.update(0, (View) this, this.p3, this.z2);
        if (this.r2) {
        }
        f4 = 39.0f;
        f5 = 8.0f;
        f6 = 13.0f;
        M = am.M(11.0f);
        this.q3 = am.M(32.0f);
        this.M2 = am.M(13.0f);
        this.u3 = am.M(42.33f);
        this.C3 = am.M(43.0f);
        this.M3 = am.M(42.33f);
        this.W2 = am.M(13.0f);
        int measuredWidth4222 = getMeasuredWidth() - am.M(this.I + 21);
        if (jh6.a0) {
        }
        this.u0.F.set(M3, M, am.M(56.0f) + M3, am.M(56.0f) + M);
        i11 = 0;
        while (true) {
            imageReceiverArr = this.V1;
            if (i11 < imageReceiverArr.length) {
            }
            imageReceiverArr[i11].i0(((this.L4 + 2) * i11) + M4, ((am.M(31.0f) + M) + (this.Q ? am.M(20.0f) : 0)) - ((this.r2 || uma.k1 || (k7dVar = this.t0) == null || k7dVar.l()) ? 0 : am.M(9.0f)), am.M(18.0f), am.M(18.0f));
            i11++;
        }
        i12 = measuredWidth4222;
        i13 = M;
        if (jh6.a0) {
        }
        if (this.Q) {
        }
        if (!this.r2) {
            this.M2 -= am.M(6.0f);
            this.W2 -= am.M(6.0f);
            if (getIsPinned()) {
            }
            if (this.t3) {
            }
            if (this.t3) {
            }
            this.H3 = z12;
            if (z12) {
            }
            if (z16) {
            }
            max = Math.max(am.M(12.0f), i12);
            this.g3 = am.M((!this.r2 || uma.k1) ? 58.0f : 62.0f);
            if (!this.r2) {
                this.g3 -= am.M(!W() ? 10.0f : 12.0f);
                W = W();
                boolean z25222 = this.r2;
                if (!W) {
                }
                if (this.Q) {
                }
                this.n3 = an.update(0, (View) this, this.n3, this.s3);
                if (TextUtils.isEmpty(str19)) {
                }
                this.o3 = an.update(0, (View) this, this.o3, this.h3);
                if (!TextUtils.isEmpty(charSequence15)) {
                }
                if (charSequence17 instanceof Spannable) {
                }
                if (this.r2) {
                }
                this.a0 = jwb.E0[this.E0 ? 1 : 0];
                charSequence21 = charSequence18;
                charSequence22 = null;
                Layout.Alignment alignment2222 = Layout.Alignment.ALIGN_NORMAL;
                if (this.r2) {
                }
                if (this.R1 > 0) {
                    max += am.M(5.0f);
                }
                int i252222 = max;
                TextPaint textPaint62222 = this.a0;
                float M102222 = am.M(1.0f);
                TextUtils.TruncateAt truncateAt2222 = TextUtils.TruncateAt.END;
                this.e3 = u8b.b(charSequence21, textPaint62222, i252222, M102222, i252222, charSequence22 == null ? 1 : 2);
                max = i252222;
                this.i3.addAll(this.j3);
                this.j3.clear();
                b2 = 3;
                qxa.b(this, this.e3, -2, -2, this.i3, this.j3);
                this.m3 = an.update(0, (View) this, this.m3, this.e3);
                z13 = jh6.a0;
                StaticLayout staticLayout4222222 = this.z2;
                if (z13) {
                }
                staticLayout2 = this.f3;
                if (staticLayout2 != null) {
                    if (i7 >= 0) {
                    }
                    primaryHorizontal = this.f3.getPrimaryHorizontal(0);
                    primaryHorizontal2 = this.f3.getPrimaryHorizontal(1);
                    int i682 = this.d3;
                    if (primaryHorizontal >= primaryHorizontal2) {
                    }
                }
                l0();
            }
            this.g3 -= am.M(!W() ? 10.0f : 12.0f);
            W = W();
            boolean z252222 = this.r2;
            if (!W) {
            }
            if (this.Q) {
            }
            this.n3 = an.update(0, (View) this, this.n3, this.s3);
            if (TextUtils.isEmpty(str19)) {
            }
            this.o3 = an.update(0, (View) this, this.o3, this.h3);
            if (!TextUtils.isEmpty(charSequence15)) {
            }
            if (charSequence17 instanceof Spannable) {
            }
            if (this.r2) {
            }
            this.a0 = jwb.E0[this.E0 ? 1 : 0];
            charSequence21 = charSequence18;
            charSequence22 = null;
            Layout.Alignment alignment22222 = Layout.Alignment.ALIGN_NORMAL;
            if (this.r2) {
            }
            if (this.R1 > 0) {
            }
            int i2522222 = max;
            TextPaint textPaint622222 = this.a0;
            float M1022222 = am.M(1.0f);
            TextUtils.TruncateAt truncateAt22222 = TextUtils.TruncateAt.END;
            this.e3 = u8b.b(charSequence21, textPaint622222, i2522222, M1022222, i2522222, charSequence22 == null ? 1 : 2);
            max = i2522222;
            this.i3.addAll(this.j3);
            this.j3.clear();
            b2 = 3;
            qxa.b(this, this.e3, -2, -2, this.i3, this.j3);
            this.m3 = an.update(0, (View) this, this.m3, this.e3);
            z13 = jh6.a0;
            StaticLayout staticLayout42222222 = this.z2;
            if (z13) {
            }
            staticLayout2 = this.f3;
            if (staticLayout2 != null) {
            }
            l0();
        }
        this.M2 -= am.M(6.0f);
        this.W2 -= am.M(6.0f);
        if (getIsPinned()) {
        }
        if (this.t3) {
        }
        if (this.t3) {
        }
        this.H3 = z12;
        if (z12) {
        }
        if (z16) {
        }
        max = Math.max(am.M(12.0f), i12);
        this.g3 = am.M((!this.r2 || uma.k1) ? 58.0f : 62.0f);
        if (!this.r2) {
        }
        this.g3 -= am.M(!W() ? 10.0f : 12.0f);
        W = W();
        boolean z2522222 = this.r2;
        if (!W) {
        }
        if (this.Q) {
        }
        this.n3 = an.update(0, (View) this, this.n3, this.s3);
        if (TextUtils.isEmpty(str19)) {
        }
        this.o3 = an.update(0, (View) this, this.o3, this.h3);
        if (!TextUtils.isEmpty(charSequence15)) {
        }
        if (charSequence17 instanceof Spannable) {
        }
        if (this.r2) {
        }
        this.a0 = jwb.E0[this.E0 ? 1 : 0];
        charSequence21 = charSequence18;
        charSequence22 = null;
        Layout.Alignment alignment222222 = Layout.Alignment.ALIGN_NORMAL;
        if (this.r2) {
        }
        if (this.R1 > 0) {
        }
        int i25222222 = max;
        TextPaint textPaint6222222 = this.a0;
        float M10222222 = am.M(1.0f);
        TextUtils.TruncateAt truncateAt222222 = TextUtils.TruncateAt.END;
        this.e3 = u8b.b(charSequence21, textPaint6222222, i25222222, M10222222, i25222222, charSequence22 == null ? 1 : 2);
        max = i25222222;
        this.i3.addAll(this.j3);
        this.j3.clear();
        b2 = 3;
        qxa.b(this, this.e3, -2, -2, this.i3, this.j3);
        this.m3 = an.update(0, (View) this, this.m3, this.e3);
        z13 = jh6.a0;
        StaticLayout staticLayout422222222 = this.z2;
        if (z13) {
        }
        staticLayout2 = this.f3;
        if (staticLayout2 != null) {
        }
        l0();
    }

    public final void y() {
        TLRPC.Message message;
        ca7 ca7Var = this.f1;
        if (ca7Var == null || (message = ca7Var.k) == null) {
            return;
        }
        TLRPC.MessageAction messageAction = message.action;
        if ((messageAction instanceof TLRPC.TL_messageActionSetChatTheme) && this.X0) {
            yg2 e = yg2.e(this.F0);
            long j = this.H0;
            TLRPC.ChatTheme chatTheme = ((TLRPC.TL_messageActionSetChatTheme) messageAction).theme;
            e.q(j, mxb.c(chatTheme), chatTheme, false);
        }
    }

    public final void z() {
        TLRPC.Chat chat = this.g2;
        boolean z = chat != null && chat.call_active && chat.call_not_empty;
        this.v2 = z;
        this.q1 = z ? 1.0f : 0.0f;
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (ukb.x1) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    public xh3(Context context, boolean z) {
        this(null, context, z, djc.t0, null);
    }
}
