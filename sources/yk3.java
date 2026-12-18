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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class yk3 extends ch0 implements aob, c6c {
    public boolean A0;
    public boolean A1;
    public int A2;
    public float A3;
    public int A4;
    public boolean B0;
    public bi9 B1;
    public int B2;
    public boolean B3;
    public float B4;
    public boolean C0;
    public boolean C1;
    public StaticLayout C2;
    public boolean C3;
    public boolean C4;
    public boolean D0;
    public boolean D1;
    public boolean D2;
    public boolean D3;
    public ValueAnimator D4;
    public boolean E0;
    public float E1;
    public float E2;
    public boolean E3;
    public long E4;
    public float F0;
    public float F1;
    public boolean F2;
    public int F3;
    public int F4;
    public tm0 G0;
    public float G1;
    public boolean G2;
    public int G3;
    public final bp3 G4;
    public boolean H;
    public boolean H0;
    public boolean H1;
    public Paint H2;
    public int H3;
    public StaticLayout H4;
    public boolean I;
    public final int I0;
    public final v61 I1;
    public Paint I2;
    public float I3;
    public int I4;
    public wva J;
    public tk3 J0;
    public final Paint J1;
    public boolean J2;
    public boolean J3;
    public int J4;
    public byte K;
    public long K0;
    public final RectF K1;
    public int K2;
    public boolean K3;
    public int K4;
    public byte L;
    public String L0;
    public y2c L1;
    public int L2;
    public int L3;
    public final vk3 L4;
    public byte M;
    public int M0;
    public boolean M1;
    public int M2;
    public LayerDrawable M3;
    public final f6c M4;
    public byte N;
    public long N0;
    public gp3 N1;
    public int N2;
    public int N3;
    public int N4;
    public final byte O;
    public String O0;
    public boolean O1;
    public int O2;
    public boolean O3;
    public byte O4;
    public final byte P;
    public int P0;
    public int P1;
    public int P2;
    public int P3;
    public int P4;
    public TLRPC.TL_forumTopic Q;
    public boolean Q0;
    public int Q1;
    public StaticLayout Q2;
    public int Q3;
    public xk3 Q4;
    public boolean R;
    public boolean R0;
    public String R1;
    public int R2;
    public int R3;
    public GradientDrawable R4;
    public boolean S;
    public boolean S0;
    public int S1;
    public boolean S2;
    public int S3;
    public int S4;
    public boolean T;
    public boolean T0;
    public bi9 T1;
    public boolean T2;
    public int T3;
    public int T4;
    public boolean U;
    public int U0;
    public int U1;
    public boolean U2;
    public boolean U3;
    public Paint U4;
    public Paint V;
    public int V0;
    public boolean V1;
    public boolean V2;
    public final fo0 V3;
    public p09 V4;
    public Paint W;
    public boolean W0;
    public Paint W1;
    public int W2;
    public ValueAnimator W3;
    public Drawable W4;
    public int X0;
    public final boolean[] X1;
    public int X2;
    public ValueAnimator X3;
    public int X4;
    public int Y0;
    public final ImageReceiver[] Y1;
    public int Y2;
    public float Y3;
    public Drawable Y4;
    public int Z0;
    public final boolean[] Z1;
    public int Z2;
    public float Z3;
    public Drawable Z4;
    public float a0;
    public boolean a1;
    public final boolean[] a2;
    public int a3;
    public StaticLayout a4;
    public ColorFilter[] a5;
    public boolean b0;
    public int b1;
    public final ImageReceiver b2;
    public int b3;
    public StaticLayout b4;
    public int[] b5;
    public boolean c0;
    public boolean c1;
    public nn8 c2;
    public int c3;
    public StaticLayout c4;
    public Runnable c5;
    public TextPaint d0;
    public boolean d1;
    public final ld0 d2;
    public int d3;
    public StaticLayout d4;
    public boolean e;
    public Paint e0;
    public boolean e1;
    public boolean e2;
    public int e3;
    public boolean e4;
    public final boolean f;
    public ed1 f0;
    public float f1;
    public float f2;
    public int f3;
    public boolean f4;
    public uk3 g0;
    public boolean g1;
    public final sk3 g2;
    public int g3;
    public boolean g4;
    public float h;
    public boolean h0;
    public boolean h1;
    public fe9 h2;
    public StaticLayout h3;
    public int h4;
    public boolean i0;
    public ug7 i1;
    public TLRPC.User i2;
    public StaticLayout i3;
    public int i4;
    public boolean j0;
    public ArrayList j1;
    public TLRPC.Chat j2;
    public int j3;
    public int j4;
    public Drawable[] k0;
    public boolean k1;
    public TLRPC.EncryptedChat k2;
    public StaticLayout k3;
    public int k4;
    public float l0;
    public CharSequence l1;
    public CharSequence l2;
    public final Stack l3;
    public StaticLayout l4;
    public boolean m0;
    public int m1;
    public int m2;
    public final ArrayList m3;
    public boolean m4;
    public boolean n;
    public boolean n0;
    public int n1;
    public boolean n2;
    public final Stack n3;
    public boolean n4;
    public int o0;
    public int o1;
    public TLRPC.DraftMessage o2;
    public final ArrayList o3;
    public boolean o4;
    public float p0;
    public boolean p1;
    public final hn p2;
    public ym p3;
    public final wb p4;
    public mbc q0;
    public boolean q1;
    public boolean q2;
    public ym q3;
    public final pm q4;
    public bi9 r;
    public Paint r0;
    public float r1;
    public final hn r2;
    public ym r3;
    public final pm r4;
    public int s;
    public Paint s0;
    public float s1;
    public long s2;
    public ym s3;
    public byte s4;
    public boolean t0;
    public float t1;
    public cb t2;
    public int t3;
    public boolean t4;
    public boolean u0;
    public float u1;
    public final boolean u2;
    public int u3;
    public final RectF u4;
    public boolean v0;
    public int v1;
    public boolean v2;
    public StaticLayout v3;
    public jp3 v4;
    public boolean w;
    public zjd w0;
    public float w1;
    public boolean w2;
    public boolean w3;
    private Path w4;
    public boolean x;
    public final qk3 x0;
    public int x1;
    public boolean x2;
    public int x3;
    public RectF x4;
    public boolean y;
    private Path y0;
    public int y1;
    public boolean y2;
    public int y3;
    public int y4;
    public b7b z0;
    public float z1;
    public boolean z2;
    public boolean z3;
    public int z4;

    /* JADX WARN: Multi-variable type inference failed */
    public yk3(bp3 bp3Var, Context context, boolean z, int i, f6c f6cVar) {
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
        qk3 qk3Var = new qk3(this);
        this.x0 = qk3Var;
        this.C0 = true;
        this.F0 = 0.0f;
        this.g1 = false;
        this.h1 = false;
        this.I1 = new v61(this);
        this.J1 = new Paint(1);
        this.K1 = new RectF();
        this.O1 = false;
        this.X1 = new boolean[3];
        this.Y1 = new ImageReceiver[3];
        this.Z1 = new boolean[3];
        this.a2 = new boolean[3];
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b2 = imageReceiver;
        this.d2 = new ld0((f6c) null);
        this.g2 = new sk3(0 == true ? 1 : 0);
        i83 i83Var = i83.h;
        this.p2 = new hn(this, 0L, 350L, i83Var);
        this.r2 = new hn(this, 0L, 350L, i83Var);
        this.l3 = new Stack();
        this.m3 = new ArrayList();
        this.n3 = new Stack();
        this.o3 = new ArrayList();
        this.O3 = true;
        this.V3 = new fo0(320L, this, i83Var);
        this.Y3 = 1.0f;
        this.Z3 = 1.0f;
        this.u4 = new RectF();
        this.A4 = -1;
        this.K4 = -1;
        this.L4 = new vk3(this);
        qk3Var.I = true;
        this.M4 = f6cVar;
        this.G4 = bp3Var;
        j6c.P(context);
        this.y = false;
        this.H = false;
        imageReceiver.p0(cm.M(26.0f));
        while (true) {
            ImageReceiver[] imageReceiverArr = this.Y1;
            if (i2 >= imageReceiverArr.length) {
                this.u2 = z;
                this.I0 = i;
                wb wbVar = new wb(b, context, this);
                this.p4 = wbVar;
                addView(wbVar);
                this.q4 = new pm(cm.M(22.0f), wbVar);
                this.r4 = new pm(cm.M(17.0f), this);
                this.b2.C1 = true;
                return;
            }
            imageReceiverArr[i2] = new ImageReceiver(this);
            ImageReceiver imageReceiver2 = this.Y1[i2];
            imageReceiver2.y = true;
            imageReceiver2.p0(cm.M(2.0f));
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

    private ug7 getCaptionMessage() {
        if (this.j1 == null) {
            ug7 ug7Var = this.i1;
            if (ug7Var == null || (ug7Var.z == null && !ug7.D2(ug7Var.k))) {
                return null;
            }
            return this.i1;
        }
        int i = 0;
        ug7 ug7Var2 = null;
        for (int i2 = 0; i2 < this.j1.size(); i2++) {
            ug7 ug7Var3 = (ug7) this.j1.get(i2);
            if (ug7Var3 != null && (ug7Var3.z != null || ug7.D2(ug7Var3.k))) {
                if (!TextUtils.isEmpty(ug7Var3.z) || ug7.D2(ug7Var3.k)) {
                    i++;
                }
                ug7Var2 = ug7Var3;
            }
        }
        if (i > 1) {
            return null;
        }
        return ug7Var2;
    }

    private int getCollapsedHeight() {
        boolean z = this.u2;
        int M = cm.M((z || hwa.l1) ? this.N : this.M) + 1;
        if (this.T) {
            M += cm.M(20.0f);
        }
        if (!R() || ((z || hwa.l1) && !W())) {
            return M;
        }
        return cm.M(W() ? this.P : this.O) + M;
    }

    private Paint getPaintReorderGradient() {
        int u0 = j6c.u0(j6c.X5, this.M4);
        if (this.T4 != u0 || this.U4 == null) {
            this.T4 = u0;
            if (this.U4 == null) {
                this.U4 = new Paint(1);
            }
            this.U4.setShader(new LinearGradient(0.0f, 0.0f, cm.M(24.0f), 0.0f, new int[]{0, u0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        }
        return this.U4;
    }

    private TextPaint getTimeTextPaint() {
        return this.J3 ? T() ? j6c.G0 : j6c.H0 : j6c.F0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTopicId() {
        TLRPC.TL_forumTopic tL_forumTopic = this.Q;
        if (tL_forumTopic == null) {
            return 0;
        }
        return tL_forumTopic.id;
    }

    public static SpannableString l0() {
        SpannableString spannableString = new SpannableString("* ");
        mq2 mq2Var = new mq2(R.drawable.msg_filled_data_voice, 0);
        mq2Var.c(cm.M(20.0f));
        mq2Var.I = cm.M(13.0f);
        mq2Var.r = -cm.M(3.5f);
        spannableString.setSpan(mq2Var, 0, 1, 33);
        return spannableString;
    }

    public final void A() {
        TLRPC.User X1;
        if (this.i2 != null && (X1 = ep7.s1(this.I0).X1(Long.valueOf(this.i2.id))) != null) {
            this.i2 = X1;
        }
        this.s1 = X() ? 1.0f : 0.0f;
    }

    public final void B() {
        cb cbVar;
        boolean z = this.o0 > 0 && !this.y2 && !X() && ((cbVar = this.t2) == null || !cbVar.a.q) && !this.x0.w;
        this.z2 = z;
        this.p0 = z ? 1.0f : 0.0f;
    }

    public final int C() {
        if (!W() || this.m0 || this.e) {
            return getCollapsedHeight();
        }
        int M = cm.M((this.u2 || hwa.l1) ? 86.0f : 91.0f);
        if (this.v2) {
            M++;
        }
        return R() ? cm.M(this.P) + M : M;
    }

    public final void D(int i, int i2) {
        this.B4 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.D4 = ofFloat;
        ofFloat.setDuration(220L);
        this.D4.setInterpolator(i83.f);
        this.z4 = i;
        this.y4 = i2;
        this.D4.addUpdateListener(new ok3(this, (byte) 2));
        this.D4.addListener(new rk3(this, (byte) 2));
        this.C4 = true;
        this.D4.start();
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
    public final boolean G(Canvas canvas) {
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
        cb cbVar;
        BitmapShader bitmapShader2;
        p09 p09Var;
        TLRPC.Chat chat = this.j2;
        boolean z6 = false;
        if (chat == null || (chat.flags2 & 2048) == 0) {
            z = false;
        } else {
            float w = this.b2.w();
            float v = this.b2.v();
            cb cbVar2 = this.t2;
            float progress = (cbVar2 == null || !cbVar2.a.q) ? 1.0f : 1.0f - cbVar2.getProgress();
            if (this.Z4 == null) {
                this.Z4 = getContext().getResources().getDrawable(R.drawable.star_small_outline).mutate();
            }
            int v0 = j6c.v0(null, j6c.X5, false);
            if (this.X4 != v0) {
                Drawable drawable3 = this.Z4;
                this.X4 = v0;
                drawable3.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            if (this.Y4 == null) {
                this.Y4 = getContext().getResources().getDrawable(R.drawable.star_small_inner).mutate();
            }
            int M13 = cm.M(19.33f);
            Rect rect = cm.Q;
            int i2 = (int) v;
            int i3 = (int) w;
            int i4 = i3 - M13;
            rect.set((cm.M(1.66f) + i2) - M13, i4, cm.M(1.66f) + i2, i3);
            rect.inset(-cm.M(1.0f), -cm.M(1.0f));
            this.Z4.setBounds(rect);
            int i5 = (int) (progress * 255.0f);
            this.Z4.setAlpha(i5);
            this.Z4.draw(canvas);
            rect.set((cm.M(1.66f) + i2) - M13, i4, cm.M(1.66f) + i2, i3);
            this.Y4.setBounds(rect);
            this.Y4.setAlpha(i5);
            this.Y4.draw(canvas);
            z = true;
        }
        float d = this.p2.d(this.q2 && !z);
        float f8 = 10.0f;
        if (d > 0.0f) {
            float r = this.b2.r() + cm.M(18.0f);
            float q = this.b2.q() + cm.M(18.0f);
            canvas.save();
            j6c.q0.setColor(j6c.u0(j6c.X5, this.M4));
            canvas.drawCircle(q, r, cm.M(11.33f) * d, j6c.q0);
            p09 p09Var2 = this.V4;
            if (p09Var2 == null) {
                p09 p09Var3 = new p09(j6c.uk, j6c.vk, -1, -1, this.M4);
                this.V4 = p09Var3;
                p09Var = p09Var3;
            } else {
                p09Var = p09Var2;
            }
            p09Var.d((int) (q - cm.M(10.0f)), 0.0f, (int) (r - cm.M(10.0f)), (int) (cm.M(10.0f) + q), 0.0f, (int) (cm.M(10.0f) + r));
            canvas.drawCircle(q, r, cm.M(10.0f) * d, this.V4.f);
            if (this.W4 == null) {
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock2).mutate();
                this.W4 = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            this.W4.setBounds((int) (q - (((r4.getIntrinsicWidth() / 2.0f) * 0.875f) * d)), (int) (r - (((this.W4.getIntrinsicHeight() / 2.0f) * 0.875f) * d)), (int) (((this.W4.getIntrinsicWidth() / 2.0f) * 0.875f * d) + q), (int) (((this.W4.getIntrinsicHeight() / 2.0f) * 0.875f * d) + r));
            this.W4.setAlpha((int) (d * 255.0f));
            this.W4.draw(canvas);
            canvas.restore();
            return false;
        }
        if (!this.Q0 || this.M0 != 0 || z) {
            return false;
        }
        boolean z7 = (this.o0 <= 0 || X() || this.y2 || this.x0.w) ? false : true;
        this.z2 = z7;
        if (this.l0 != 1.0f && (z7 || this.p0 > 0.0f)) {
            mbc mbcVar = this.q0;
            if (mbcVar != null) {
                int i6 = mbcVar.f;
                int i7 = this.o0;
                if (i6 != i7) {
                }
                if (this.r0 == null) {
                    this.r0 = new Paint(1);
                    Paint paint = new Paint(1);
                    this.s0 = paint;
                    paint.setColor(838860800);
                }
                int w2 = (int) (this.b2.w() - cm.M(9.0f));
                boolean z8 = on6.a0;
                qk3 qk3Var = this.x0;
                int M14 = (int) (!z8 ? qk3Var.F.left + cm.M(9.0f) : qk3Var.F.right - cm.M(9.0f));
                this.q0.setBounds(0, 0, cm.M(22.0f), cm.M(22.0f));
                this.q0.b(this.o0);
                imageReceiver = this.b2;
                drawable = imageReceiver.e0;
                if (drawable != null || (bitmapShader2 = imageReceiver.f0) == null) {
                    drawable2 = imageReceiver.q0;
                    if (drawable2 != null || (bitmapShader = imageReceiver.g0) == null) {
                        this.r0.setShader(null);
                        if (this.b2.m() == null && !this.b2.m().isRecycled()) {
                            this.r0.setColor(cm.J0(this.b2.m()));
                        } else if (this.b2.s() instanceof rwc) {
                            Paint paint2 = this.r0;
                            ld0 ld0Var = this.d2;
                            boolean z9 = ld0Var.g;
                            int i8 = ld0Var.e;
                            if (z9) {
                                h6c i9 = j6c.I.i(false);
                                i8 = j6c.y(j6c.I, i9 != null ? i9.c : 0, i8);
                            }
                            paint2.setColor(i8);
                        } else {
                            this.r0.setColor(((rwc) this.b2.s()).a.a());
                        }
                        canvas.save();
                        float f9 = (1.0f - this.l0) * this.p0;
                        cbVar = this.t2;
                        if (cbVar != null) {
                            f9 *= 1.0f - cbVar.getProgress();
                        }
                        float f10 = M14;
                        float f11 = w2;
                        canvas.scale(f9, f9, f10, f11);
                        canvas.drawCircle(f10, f11, cm.O(11.0f), this.r0);
                        canvas.drawCircle(f10, f11, cm.O(11.0f), this.s0);
                        canvas.save();
                        canvas.translate(f10 - cm.O(11.0f), f11 - cm.O(11.0f));
                        this.q0.draw(canvas);
                        canvas.restore();
                        canvas.restore();
                    } else {
                        imageReceiver.j(null, drawable2, v18.d4, bitmapShader, 0, 0, 0);
                    }
                } else {
                    imageReceiver.j(null, drawable, v18.d4, bitmapShader2, 0, 0, 0);
                }
                ImageReceiver imageReceiver2 = this.b2;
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
                cbVar = this.t2;
                if (cbVar != null) {
                }
                float f102 = M14;
                float f112 = w2;
                canvas.scale(f92, f92, f102, f112);
                canvas.drawCircle(f102, f112, cm.O(11.0f), this.r0);
                canvas.drawCircle(f102, f112, cm.O(11.0f), this.s0);
                canvas.save();
                canvas.translate(f102 - cm.O(11.0f), f112 - cm.O(11.0f));
                this.q0.draw(canvas);
                canvas.restore();
                canvas.restore();
            }
            int i10 = this.o0;
            mbc mbcVar2 = new mbc(a.b, null);
            mbcVar2.m = true;
            mbcVar2.b(i10);
            this.q0 = mbcVar2;
            if (this.r0 == null) {
            }
            int w22 = (int) (this.b2.w() - cm.M(9.0f));
            boolean z82 = on6.a0;
            qk3 qk3Var2 = this.x0;
            int M142 = (int) (!z82 ? qk3Var2.F.left + cm.M(9.0f) : qk3Var2.F.right - cm.M(9.0f));
            this.q0.setBounds(0, 0, cm.M(22.0f), cm.M(22.0f));
            this.q0.b(this.o0);
            imageReceiver = this.b2;
            drawable = imageReceiver.e0;
            if (drawable != null) {
            }
            drawable2 = imageReceiver.q0;
            if (drawable2 != null) {
            }
            this.r0.setShader(null);
            if (this.b2.m() == null) {
            }
            if (this.b2.s() instanceof rwc) {
            }
            canvas.save();
            float f922 = (1.0f - this.l0) * this.p0;
            cbVar = this.t2;
            if (cbVar != null) {
            }
            float f1022 = M142;
            float f1122 = w22;
            canvas.scale(f922, f922, f1022, f1122);
            canvas.drawCircle(f1022, f1122, cm.O(11.0f), this.r0);
            canvas.drawCircle(f1022, f1122, cm.O(11.0f), this.s0);
            canvas.save();
            canvas.translate(f1022 - cm.O(11.0f), f1122 - cm.O(11.0f));
            this.q0.draw(canvas);
            canvas.restore();
            canvas.restore();
        }
        TLRPC.User user = this.i2;
        if (user == null || ep7.K2(user) || this.i2.bot) {
            TLRPC.Chat chat2 = this.j2;
            if (chat2 != null) {
                boolean z10 = chat2.call_active && chat2.call_not_empty;
                this.y2 = z10;
                if ((z10 || this.t1 != 0.0f) && this.l0 < 1.0f) {
                    cb cbVar3 = this.t2;
                    float progress2 = (cbVar3 == null || !cbVar3.a.q) ? 1.0f : 1.0f - cbVar3.getProgress();
                    int M15 = (int) (this.x0.F.bottom - cm.M((this.u2 || hwa.l1) ? 6.0f : 8.0f));
                    boolean z11 = on6.a0;
                    f = 0.10666667f;
                    qk3 qk3Var3 = this.x0;
                    if (z11) {
                        float f12 = qk3Var3.F.left;
                        if (!this.u2 && !hwa.l1) {
                            f8 = 6.0f;
                        }
                        M = f12 + cm.M(f8);
                    } else {
                        float f13 = qk3Var3.F.right;
                        if (!this.u2 && !hwa.l1) {
                            f8 = 6.0f;
                        }
                        M = f13 - cm.M(f8);
                    }
                    int i11 = (int) M;
                    if (this.l0 != 0.0f) {
                        canvas.save();
                        float f14 = 1.0f - this.l0;
                        canvas.scale(f14, f14, i11, M15);
                    }
                    Paint paint3 = j6c.q0;
                    int i12 = j6c.X5;
                    paint3.setColor(j6c.u0(i12, this.M4));
                    float f15 = i11;
                    float f16 = M15;
                    canvas.drawCircle(f15, f16, cm.M(11.0f) * this.t1 * progress2, j6c.q0);
                    j6c.q0.setColor(j6c.u0(j6c.N8, this.M4));
                    canvas.drawCircle(f15, f16, cm.M(9.0f) * this.t1 * progress2, j6c.q0);
                    j6c.q0.setColor(j6c.u0(i12, this.M4));
                    if (!fk6.e(360928)) {
                        this.u1 = 0.65f;
                    }
                    int i13 = this.v1;
                    if (i13 != 0) {
                        i = 360928;
                        if (i13 != 1) {
                            if (i13 != 2) {
                                if (i13 == 3) {
                                    M2 = cm.M(3.0f) - (cm.M(2.0f) * this.u1);
                                    M3 = cm.M(1.0f);
                                    M4 = cm.M(2.0f);
                                    f2 = this.u1;
                                } else if (i13 == 4) {
                                    M2 = (cm.M(4.0f) * this.u1) + cm.M(1.0f);
                                    M10 = cm.M(3.0f);
                                    M11 = cm.M(2.0f);
                                    f5 = this.u1;
                                } else if (i13 == 5) {
                                    M5 = cm.M(5.0f) - (cm.M(4.0f) * this.u1);
                                    M8 = cm.M(1.0f);
                                    M9 = cm.M(4.0f);
                                    f4 = this.u1;
                                } else if (i13 == 6) {
                                    M5 = cm.M(1.0f) + (cm.M(4.0f) * this.u1);
                                    M6 = cm.M(5.0f);
                                    M7 = cm.M(4.0f);
                                    f3 = this.u1;
                                } else {
                                    M2 = cm.M(5.0f) - (cm.M(4.0f) * this.u1);
                                    M3 = cm.M(1.0f);
                                    M4 = cm.M(2.0f);
                                    f2 = this.u1;
                                }
                                f6 = M3 + (M4 * f2);
                                if (this.t1 >= 1.0f || progress2 < 1.0f) {
                                    canvas.save();
                                    float f17 = this.t1 * progress2;
                                    canvas.scale(f17, f17, f15, f16);
                                }
                                z2 = true;
                                this.u4.set(i11 - cm.M(1.0f), f16 - M2, cm.M(1.0f) + i11, M2 + f16);
                                canvas.drawRoundRect(this.u4, cm.M(1.0f), cm.M(1.0f), j6c.q0);
                                float f18 = f16 - f6;
                                float f19 = f16 + f6;
                                this.u4.set(i11 - cm.M(5.0f), f18, i11 - cm.M(3.0f), f19);
                                canvas.drawRoundRect(this.u4, cm.M(1.0f), cm.M(1.0f), j6c.q0);
                                this.u4.set(cm.M(3.0f) + i11, f18, cm.M(5.0f) + i11, f19);
                                canvas.drawRoundRect(this.u4, cm.M(1.0f), cm.M(1.0f), j6c.q0);
                                if (this.t1 >= 1.0f || progress2 < 1.0f) {
                                    canvas.restore();
                                }
                                if (fk6.e(i)) {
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
                                z3 = this.y2;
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
                                z4 = this.z2;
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
                            M5 = cm.M(1.0f) + (cm.M(2.0f) * this.u1);
                            M6 = cm.M(5.0f);
                            M7 = cm.M(4.0f);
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
                            this.u4.set(i11 - cm.M(1.0f), f16 - M2, cm.M(1.0f) + i11, M2 + f16);
                            canvas.drawRoundRect(this.u4, cm.M(1.0f), cm.M(1.0f), j6c.q0);
                            float f182 = f16 - f6;
                            float f192 = f16 + f6;
                            this.u4.set(i11 - cm.M(5.0f), f182, i11 - cm.M(3.0f), f192);
                            canvas.drawRoundRect(this.u4, cm.M(1.0f), cm.M(1.0f), j6c.q0);
                            this.u4.set(cm.M(3.0f) + i11, f182, cm.M(5.0f) + i11, f192);
                            canvas.drawRoundRect(this.u4, cm.M(1.0f), cm.M(1.0f), j6c.q0);
                            if (this.t1 >= 1.0f) {
                            }
                            canvas.restore();
                            if (fk6.e(i)) {
                            }
                            z3 = this.y2;
                            float f212 = this.t1;
                            if (z3) {
                            }
                            if (this.l0 != 0.0f) {
                            }
                            z4 = this.z2;
                            float f242 = this.p0;
                            if (z4) {
                            }
                            this.p0 = Utilities.i(f242, 1.0f, 0.0f);
                            return z5;
                        }
                        M5 = cm.M(5.0f) - (cm.M(4.0f) * this.u1);
                        M8 = cm.M(1.0f);
                        M9 = cm.M(4.0f);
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
                        this.u4.set(i11 - cm.M(1.0f), f16 - M2, cm.M(1.0f) + i11, M2 + f16);
                        canvas.drawRoundRect(this.u4, cm.M(1.0f), cm.M(1.0f), j6c.q0);
                        float f1822 = f16 - f6;
                        float f1922 = f16 + f6;
                        this.u4.set(i11 - cm.M(5.0f), f1822, i11 - cm.M(3.0f), f1922);
                        canvas.drawRoundRect(this.u4, cm.M(1.0f), cm.M(1.0f), j6c.q0);
                        this.u4.set(cm.M(3.0f) + i11, f1822, cm.M(5.0f) + i11, f1922);
                        canvas.drawRoundRect(this.u4, cm.M(1.0f), cm.M(1.0f), j6c.q0);
                        if (this.t1 >= 1.0f) {
                        }
                        canvas.restore();
                        if (fk6.e(i)) {
                        }
                        z3 = this.y2;
                        float f2122 = this.t1;
                        if (z3) {
                        }
                        if (this.l0 != 0.0f) {
                        }
                        z4 = this.z2;
                        float f2422 = this.p0;
                        if (z4) {
                        }
                        this.p0 = Utilities.i(f2422, 1.0f, 0.0f);
                        return z5;
                    }
                    i = 360928;
                    M2 = (cm.M(4.0f) * this.u1) + cm.M(1.0f);
                    M10 = cm.M(3.0f);
                    M11 = cm.M(2.0f);
                    f5 = this.u1;
                    f6 = M10 - (M11 * f5);
                    if (this.t1 >= 1.0f) {
                    }
                    canvas.save();
                    float f17222 = this.t1 * progress2;
                    canvas.scale(f17222, f17222, f15, f16);
                    z2 = true;
                    this.u4.set(i11 - cm.M(1.0f), f16 - M2, cm.M(1.0f) + i11, M2 + f16);
                    canvas.drawRoundRect(this.u4, cm.M(1.0f), cm.M(1.0f), j6c.q0);
                    float f18222 = f16 - f6;
                    float f19222 = f16 + f6;
                    this.u4.set(i11 - cm.M(5.0f), f18222, i11 - cm.M(3.0f), f19222);
                    canvas.drawRoundRect(this.u4, cm.M(1.0f), cm.M(1.0f), j6c.q0);
                    this.u4.set(cm.M(3.0f) + i11, f18222, cm.M(5.0f) + i11, f19222);
                    canvas.drawRoundRect(this.u4, cm.M(1.0f), cm.M(1.0f), j6c.q0);
                    if (this.t1 >= 1.0f) {
                    }
                    canvas.restore();
                    if (fk6.e(i)) {
                    }
                    z3 = this.y2;
                    float f21222 = this.t1;
                    if (z3) {
                    }
                    if (this.l0 != 0.0f) {
                    }
                    z4 = this.z2;
                    float f24222 = this.p0;
                    if (z4) {
                    }
                    this.p0 = Utilities.i(f24222, 1.0f, 0.0f);
                    return z5;
                }
            }
        } else {
            boolean X = X();
            this.E0 = X;
            if (X || this.s1 != 0.0f) {
                int M16 = (int) (this.x0.F.bottom - cm.M((this.u2 || hwa.l1) ? 6.0f : 8.0f));
                boolean z12 = on6.a0;
                qk3 qk3Var4 = this.x0;
                if (z12) {
                    float f25 = qk3Var4.F.left;
                    if (!this.u2 && !hwa.l1) {
                        f8 = 6.0f;
                    }
                    M12 = f25 + cm.M(f8);
                } else {
                    float f26 = qk3Var4.F.right;
                    if (!this.u2 && !hwa.l1) {
                        f8 = 6.0f;
                    }
                    M12 = f26 - cm.M(f8);
                }
                int i15 = (int) M12;
                j6c.q0.setColor(j6c.u0(j6c.X5, this.M4));
                float f27 = i15;
                float f28 = M16;
                canvas.drawCircle(f27, f28, cm.M(7.0f) * this.s1, j6c.q0);
                j6c.q0.setColor(j6c.u0(j6c.N8, this.M4));
                canvas.drawCircle(f27, f28, cm.M(5.0f) * this.s1, j6c.q0);
                float f29 = this.s1;
                if (X) {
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
        z4 = this.z2;
        float f242222 = this.p0;
        if (z4) {
        }
        this.p0 = Utilities.i(f242222, 1.0f, 0.0f);
        return z5;
    }

    public final void H(Canvas canvas, boolean z, boolean z2, boolean z3, boolean z4, float f) {
        if (f != 0.0f || z4) {
            float f2 = (f * 0.5f) + 0.5f;
            if (z) {
                ch0.r(this.Y2, this.Z2, j6c.U0);
                if (f != 1.0f) {
                    canvas.save();
                    canvas.scale(f2, f2, j6c.U0.getBounds().centerX(), j6c.T0.getBounds().centerY());
                    j6c.U0.setAlpha((int) (f * 255.0f));
                }
                j6c.U0.draw(canvas);
                if (f != 1.0f) {
                    canvas.restore();
                    j6c.U0.setAlpha(v18.d4);
                }
                invalidate();
                return;
            }
            if (z3) {
                if (!z2) {
                    ch0.r(this.X2, this.Z2, j6c.Q0);
                    if (f != 1.0f) {
                        canvas.save();
                        canvas.scale(f2, f2, j6c.Q0.getBounds().centerX(), j6c.T0.getBounds().centerY());
                        j6c.Q0.setAlpha((int) (f * 255.0f));
                    }
                    j6c.Q0.draw(canvas);
                    if (f != 1.0f) {
                        canvas.restore();
                        j6c.Q0.setAlpha(v18.d4);
                        return;
                    }
                    return;
                }
                ch0.r(this.a3, this.Z2, j6c.T0);
                if (z4) {
                    canvas.save();
                    canvas.scale(f2, f2, j6c.T0.getBounds().centerX(), j6c.T0.getBounds().centerY());
                    j6c.T0.setAlpha((int) (255.0f * f));
                } else if (f != 0.0f) {
                    canvas.save();
                    canvas.scale(f2, f2, j6c.T0.getBounds().centerX(), j6c.T0.getBounds().centerY());
                    int i = (int) (255.0f * f);
                    j6c.T0.setAlpha(i);
                    j6c.S0.setAlpha(i);
                }
                j6c.T0.draw(canvas);
                if (z4) {
                    canvas.restore();
                    canvas.save();
                    canvas.translate((1.0f - f) * cm.M(4.0f), 0.0f);
                }
                ch0.r(this.W2, this.Z2, j6c.S0);
                j6c.S0.draw(canvas);
                if (z4) {
                    canvas.restore();
                    j6c.T0.setAlpha(v18.d4);
                } else if (f != 0.0f) {
                    canvas.restore();
                    j6c.T0.setAlpha(v18.d4);
                    j6c.S0.setAlpha(v18.d4);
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
        boolean z4 = W() || V();
        if (!(this.J3 && this.O3) && this.Y3 == 1.0f) {
            return;
        }
        float f3 = (this.V0 != 0 || this.W0) ? this.Y3 : 1.0f - this.Y3;
        int i4 = v18.d4;
        if (z2) {
            if (this.W == null) {
                Paint paint2 = new Paint();
                this.W = paint2;
                paint2.setStyle(Paint.Style.STROKE);
                this.W.setStrokeWidth(cm.M(2.0f));
                this.W.setStrokeJoin(Paint.Join.ROUND);
                this.W.setStrokeCap(Paint.Cap.ROUND);
            }
            f2 = 1.0f;
            this.W.setColor(lq2.f(Color.alpha(r14) / 255.0f, j6c.v0(null, j6c.X5, false), lq2.o(j6c.v0(null, j6c.m9, false), v18.d4)));
        } else {
            f2 = 1.0f;
        }
        if (this.S && this.Q.read_inbox_max_id == 0) {
            paint = this.V;
            if (paint == null) {
                paint = new Paint();
                this.V = paint;
            }
            int u0 = j6c.u0(z ? j6c.Nk : j6c.Mk, this.M4);
            paint.setColor(u0);
            j6c.J0.setColor(u0);
            i4 = z ? 30 : 40;
            z3 = true;
        } else {
            paint = (z || this.M0 != 0) ? j6c.v0 : j6c.t0;
            z3 = false;
        }
        StaticLayout staticLayout = this.b4;
        RectF rectF3 = this.u4;
        if (staticLayout == null || this.V0 == 0) {
            if (this.V0 != 0) {
                staticLayout = this.a4;
            }
            paint.setAlpha((int) ((f2 - this.A3) * i4));
            j6c.J0.setAlpha((int) ((f2 - this.A3) * 255.0f));
            float f4 = i;
            rectF3.set(i2, f4, cm.M(12.666f) + this.R3 + i2, cm.M(20.666f) + i);
            int save = canvas.save();
            if (f != f2) {
                canvas.scale(f, f, rectF3.centerX(), rectF3.centerY());
            }
            if (f3 != f2) {
                canvas.scale(f3, f3, rectF3.centerX(), rectF3.centerY());
            }
            if (z4) {
                if (this.w4 == null || (rectF = this.x4) == null || !rectF.equals(rectF3)) {
                    RectF rectF4 = this.x4;
                    if (rectF4 == null) {
                        this.x4 = new RectF(rectF3);
                    } else {
                        rectF4.set(rectF3);
                    }
                    Path path = this.w4;
                    if (path == null) {
                        path = new Path();
                        this.w4 = path;
                    }
                    hge.a(path, this.x4, cm.M(10.33f));
                }
                canvas.drawPath(this.w4, paint);
                if (z2) {
                    canvas.drawPath(this.w4, this.W);
                }
            } else {
                canvas.drawRoundRect(rectF3, cm.M(11.5f), cm.M(11.5f), paint);
                if (z2) {
                    canvas.drawRoundRect(rectF3, cm.M(11.5f), cm.M(11.5f), this.W);
                }
            }
            if (staticLayout != null) {
                canvas.save();
                canvas.translate(cm.M(6.333f) + i2, cm.O(3.0f) + f4);
                staticLayout.draw(canvas);
                canvas.restore();
            }
            canvas.restoreToCount(save);
        } else {
            paint.setAlpha((int) ((f2 - this.A3) * i4));
            j6c.J0.setAlpha((int) ((f2 - this.A3) * 255.0f));
            float f5 = f3 * 2.0f;
            float f6 = f5 > f2 ? f2 : f5;
            float f7 = f2 - f6;
            float f8 = (i3 * f7) + (i2 * f6);
            float f9 = i;
            rectF3.set(f8, f9, (this.S3 * f7) + (this.R3 * f6) + f8 + cm.M(12.666f), cm.M(20.666f) + i);
            float interpolation = ((f3 <= 0.5f ? i83.g.getInterpolation(f5) : i83.i.getInterpolation(f2 - ((f3 - 0.5f) * 2.0f))) * 0.1f) + f2;
            canvas.save();
            float f10 = interpolation * f;
            canvas.scale(f10, f10, rectF3.centerX(), rectF3.centerY());
            if (z4) {
                if (this.w4 == null || (rectF2 = this.x4) == null || !rectF2.equals(rectF3)) {
                    RectF rectF5 = this.x4;
                    if (rectF5 == null) {
                        this.x4 = new RectF(rectF3);
                    } else {
                        rectF5.set(rectF3);
                    }
                    Path path2 = this.w4;
                    if (path2 == null) {
                        path2 = new Path();
                        this.w4 = path2;
                    }
                    hge.a(path2, this.x4, cm.M(10.33f));
                }
                canvas.drawPath(this.w4, paint);
                if (z2) {
                    canvas.drawPath(this.w4, this.W);
                }
            } else {
                canvas.drawRoundRect(rectF3, cm.M(11.5f), cm.M(11.5f), paint);
                if (z2) {
                    canvas.drawRoundRect(rectF3, cm.M(11.5f), cm.M(11.5f), this.W);
                }
            }
            if (this.c4 != null) {
                canvas.save();
                canvas.translate(cm.O(6.333f) + f8, cm.O(3.0f) + f9);
                this.c4.draw(canvas);
                canvas.restore();
            }
            int alpha = j6c.J0.getAlpha();
            float f11 = alpha;
            j6c.J0.setAlpha((int) (f11 * f6));
            if (this.d4 != null) {
                canvas.save();
                canvas.translate(cm.O(6.333f) + f8, cm.O(3.0f) + ((this.U3 ? cm.M(17.0f) : -cm.M(17.0f)) * f7) + f9);
                this.d4.draw(canvas);
                canvas.restore();
            } else if (this.a4 != null) {
                canvas.save();
                canvas.translate(cm.O(6.333f) + f8, cm.O(3.0f) + ((this.U3 ? cm.M(17.0f) : -cm.M(17.0f)) * f7) + f9);
                this.a4.draw(canvas);
                canvas.restore();
            }
            if (this.b4 != null) {
                j6c.J0.setAlpha((int) (f11 * f7));
                canvas.save();
                canvas.translate(cm.O(6.333f) + f8, cm.O(3.0f) + ((this.U3 ? -cm.M(17.0f) : cm.M(17.0f)) * f6) + f9);
                this.b4.draw(canvas);
                canvas.restore();
            }
            j6c.J0.setAlpha(alpha);
            canvas.restore();
        }
        if (z3) {
            j6c.J0.setColor(j6c.v0(null, j6c.Q8, false));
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
    public final CharSequence K() {
        TLRPC.Chat M0;
        TLRPC.User user;
        TLRPC.User X1;
        String M02;
        int i = this.I0;
        ep7 s1 = ep7.s1(i);
        ArrayList W0 = s1.W0(this.M0);
        this.P0 = W0.size();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int size = W0.size();
        for (int i2 = 0; i2 < size; i2++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) W0.get(i2);
            if (!s1.y2(dialog.id)) {
                boolean B = gl3.B(dialog.id);
                long j = dialog.id;
                if (!B) {
                    boolean D = gl3.D(j);
                    long j2 = dialog.id;
                    if (!D) {
                        M0 = s1.M0(Long.valueOf(-j2));
                        user = null;
                        if (M0 == null) {
                            M02 = M0.title.replace('\n', ' ');
                        } else if (user == null) {
                            continue;
                        } else {
                            M02 = muc.z(user) ? on6.M0(2131749013, null) : cm.V(gz2.m(0, user.first_name, user.last_name).replace('\n', ' '));
                        }
                        if (spannableStringBuilder.length() > 0) {
                            spannableStringBuilder.append(", ");
                        }
                        int length = spannableStringBuilder.length();
                        int length2 = M02.length() + length;
                        spannableStringBuilder.append((CharSequence) M02);
                        if (dialog.unread_count > 0) {
                            spannableStringBuilder.setSpan(new wqc(cm.o(), j6c.u0(j6c.S8, this.M4)), length, length2, 33);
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
        if (ep7.s1(i).j0.C(true) > 0) {
            int max = Math.max(1, ep7.s1(i).j0.C(true));
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append(", ");
            }
            spannableStringBuilder.append(on6.G(max, "Stories", new Object[0]));
        }
        return m14.m(spannableStringBuilder, j6c.C0[this.H0 ? 1 : 0].getFontMetricsInt(), false, null, 0);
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
        ep7 s1 = ep7.s1(this.I0);
        ArrayList arrayList = (ArrayList) s1.x.f(-this.K0);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
            if (!s1.y2(dialog.id)) {
                boolean B = gl3.B(dialog.id);
                long j = dialog.id;
                if (!B) {
                    boolean D = gl3.D(j);
                    long j2 = dialog.id;
                    if (!D) {
                        M0 = s1.M0(Long.valueOf(-j2));
                        user = null;
                        if (M0 == null) {
                            M02 = M0.title.replace('\n', ' ');
                        } else if (user == null) {
                            continue;
                        } else {
                            M02 = muc.z(user) ? on6.M0(2131749013, null) : cm.V(gz2.m(0, user.first_name, user.last_name).replace('\n', ' '));
                        }
                        if (spannableStringBuilder.length() > 0) {
                            spannableStringBuilder.append(", ");
                        }
                        int length = spannableStringBuilder.length();
                        int length2 = M02.length() + length;
                        spannableStringBuilder.append((CharSequence) M02);
                        if (dialog.unread_count > 0) {
                            spannableStringBuilder.setSpan(new wqc(cm.o(), j6c.u0(j6c.S8, this.M4)), length, length2, 33);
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
        return m14.m(spannableStringBuilder, j6c.C0[this.H0 ? 1 : 0].getFontMetricsInt(), false, null, 0);
    }

    public final CharSequence O() {
        xk3 xk3Var = this.Q4;
        if (xk3Var == null) {
            xk3Var = new xk3(this);
            this.Q4 = xk3Var;
        }
        xk3Var.a(this.I0, this.i1, this.j2);
        this.Q4.getClass();
        xk3 xk3Var2 = this.Q4;
        this.P4 = xk3Var2.c;
        this.i0 = xk3Var2.d;
        return xk3Var2.g;
    }

    public final ColorFilter P(int i, int i2) {
        ColorFilter[] colorFilterArr = this.a5;
        if (colorFilterArr == null) {
            this.b5 = new int[4];
            colorFilterArr = new ColorFilter[4];
            this.a5 = colorFilterArr;
        }
        if (i2 != this.b5[i] || colorFilterArr[i] == null) {
            this.b5[i] = i2;
            colorFilterArr[i] = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
        }
        return this.a5[i];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [android.view.View, yk3] */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.text.Spannable, android.text.SpannableString, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.CharSequence] */
    public final SpannableStringBuilder Q(int i, CharSequence charSequence, String str, boolean z) {
        CharSequence M2;
        TLRPC.Message message;
        CharSequence charSequence2;
        String G;
        SpannableStringBuilder valueOf;
        ug7 captionMessage = getCaptionMessage();
        ug7 ug7Var = this.i1;
        CharSequence charSequence3 = ug7Var != null ? ug7Var.v : null;
        this.h0 = true;
        if (!TextUtils.isEmpty(str)) {
            return N(i, str, charSequence);
        }
        ug7 ug7Var2 = this.i1;
        TLRPC.Message message2 = ug7Var2.k;
        if (message2 instanceof TLRPC.TL_messageService) {
            CharSequence charSequence4 = ug7Var2.w;
            if (charSequence4 == null || ((message2.action instanceof TLRPC.TL_messageActionTopicCreate) && this.S)) {
                charSequence4 = ug7Var2.v;
            }
            if (ug7.I4(ug7Var2)) {
                valueOf = N(i, charSequence4, charSequence);
                if (this.i1.i2[0] instanceof iw4) {
                    int i2 = this.I0;
                    TLRPC.TL_forumTopic f = ep7.s1(i2).m4.f(-ug7.B0(this.i1.k), ug7.e2(i2, this.i1.k, true, false));
                    if (f != null) {
                        ((iw4) this.i1.i2[0]).b(f.icon_color);
                    }
                }
            } else {
                this.h0 = false;
                valueOf = SpannableStringBuilder.valueOf(charSequence4);
            }
            if (z) {
                w(valueOf);
            }
            return valueOf;
        }
        if (captionMessage != null && (captionMessage.z != null || ug7.D2(captionMessage.k))) {
            CharSequence charSequence5 = captionMessage.z;
            String charSequence6 = charSequence5 != null ? charSequence5.toString() : captionMessage.k.message;
            String l0 = ug7.W4(captionMessage.k) ? l0() : !this.b0 ? "" : ug7.Q4(captionMessage.k) ? "📹 " : ug7.W4(captionMessage.k) ? "🎤 " : captionMessage.N3() ? "🎧 " : ug7.W3(captionMessage.k) ? "🖼 " : "📎 ";
            if (captionMessage.v2() && !TextUtils.isEmpty(captionMessage.k.message)) {
                CharSequence charSequence7 = captionMessage.c2;
                int measuredWidth = getMeasuredWidth() - cm.M(this.L + 47);
                if (this.c0) {
                    if (!TextUtils.isEmpty(charSequence)) {
                        measuredWidth = (int) (measuredWidth - this.d0.measureText(charSequence.toString()));
                    }
                    measuredWidth = (int) (measuredWidth - this.d0.measureText(": "));
                }
                if (measuredWidth > 0 && captionMessage.b2) {
                    charSequence7 = cm.R(charSequence7, (String) captionMessage.a2.get(0), measuredWidth, this.d0);
                }
                return new SpannableStringBuilder(l0).append(charSequence7);
            }
            int length = charSequence6.length();
            CharSequence charSequence8 = charSequence6;
            if (length > 150) {
                charSequence8 = charSequence6.subSequence(0, v18.f2);
            }
            SpannableString spannableString = new SpannableString(charSequence8);
            captionMessage.b6();
            l47.h(captionMessage.k.entities, charSequence8, spannableString, v18.m4);
            TLRPC.Message message3 = captionMessage.k;
            if (message3 != null) {
                ArrayList<TLRPC.MessageEntity> arrayList = message3.entities;
                TextPaint textPaint = this.d0;
                l47.a(arrayList, spannableString, textPaint != null ? textPaint.getFontMetricsInt() : null);
            }
            CharSequence append = new SpannableStringBuilder(l0).append(cm.M2(spannableString));
            if (z) {
                append = w(append);
            }
            return N(i, append, charSequence);
        }
        ug7 ug7Var3 = this.i1;
        TLRPC.Message message4 = ug7Var3.k;
        TL_iv.RichMessage richMessage = message4.rich_message;
        f6c f6cVar = this.M4;
        if (richMessage != null) {
            boolean T2 = richMessage.blocks.size() == 1 ? ug7.T2(this.i1.k.rich_message.blocks.get(0)) : false;
            SpannableStringBuilder N = N(i, this.i1.v, charSequence);
            if (T2 && !W()) {
                try {
                    N.setSpan(new bw4(j6c.j9, f6cVar), this.c0 ? charSequence.length() + 2 : 0, N.length(), 33);
                    return N;
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
            return N;
        }
        if (message4.media == null || ug7Var3.K3()) {
            ug7 ug7Var4 = this.i1;
            String str2 = ug7Var4.k.message;
            if (str2 == null) {
                return new SpannableStringBuilder();
            }
            if (ug7Var4.v2()) {
                CharSequence charSequence9 = this.i1.c2;
                M2 = str2;
                if (charSequence9 != null) {
                    M2 = charSequence9;
                }
                int measuredWidth2 = getMeasuredWidth() - cm.M(this.L + 33);
                if (this.c0) {
                    if (!TextUtils.isEmpty(charSequence)) {
                        measuredWidth2 = (int) (measuredWidth2 - this.d0.measureText(charSequence.toString()));
                    }
                    measuredWidth2 = (int) (measuredWidth2 - this.d0.measureText(": "));
                }
                if (measuredWidth2 > 0) {
                    M2 = cm.R(M2, (String) this.i1.a2.get(0), measuredWidth2, this.d0);
                }
            } else {
                int length2 = str2.length();
                CharSequence charSequence10 = str2;
                if (length2 > 150) {
                    charSequence10 = str2.subSequence(0, v18.f2);
                }
                M2 = cm.M2(charSequence10);
            }
            ?? spannableString2 = new SpannableString(M2);
            ug7 ug7Var5 = this.i1;
            if (ug7Var5 != null) {
                ug7Var5.b6();
            }
            ug7 ug7Var6 = this.i1;
            Pattern pattern = l47.X1;
            l47.h(ug7Var6.k.entities, ug7Var6.v, spannableString2, v18.m4);
            ug7 ug7Var7 = this.i1;
            if (ug7Var7 != null && (message = ug7Var7.k) != null) {
                ArrayList<TLRPC.MessageEntity> arrayList2 = message.entities;
                TextPaint textPaint2 = this.d0;
                l47.a(arrayList2, spannableString2, textPaint2 != null ? textPaint2.getFontMetricsInt() : null);
            }
            if (z) {
                spannableString2 = w(spannableString2);
            }
            return N(i, spannableString2, charSequence);
        }
        this.d0 = j6c.E0[this.H0 ? 1 : 0];
        int i3 = j6c.i9;
        ug7 ug7Var8 = this.i1;
        TLRPC.MessageMedia messageMedia = ug7Var8.k.media;
        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
            TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageMediaPoll.poll.question;
            if (tL_textWithEntities == null || tL_textWithEntities.entities == null) {
                charSequence2 = fl3.a(R.drawable.dialog_media_poll_20, tL_textWithEntities.text, true);
            } else {
                SpannableString spannableString3 = new SpannableString(tL_messageMediaPoll.poll.question.text.replace('\n', ' '));
                TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_messageMediaPoll.poll.question;
                l47.h(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableString3, -1);
                l47.a(tL_messageMediaPoll.poll.question.entities, spannableString3, j6c.C0[this.H0 ? 1 : 0].getFontMetricsInt());
                charSequence2 = fl3.a(R.drawable.dialog_media_poll_20, spannableString3, true);
            }
        } else if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
            TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_messageMediaToDo.todo.title;
            if (tL_textWithEntities3 == null || tL_textWithEntities3.entities == null) {
                charSequence2 = fl3.a(R.drawable.dialog_media_checklist_20, tL_textWithEntities3.text, true);
            } else {
                SpannableString spannableString4 = new SpannableString(tL_messageMediaToDo.todo.title.text.replace('\n', ' '));
                TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_messageMediaToDo.todo.title;
                l47.h(tL_textWithEntities4.entities, tL_textWithEntities4.text, spannableString4, -1);
                l47.a(tL_messageMediaToDo.todo.title.entities, spannableString4, j6c.C0[this.H0 ? 1 : 0].getFontMetricsInt());
                charSequence2 = fl3.a(R.drawable.dialog_media_checklist_20, spannableString4, true);
            }
        } else if (messageMedia instanceof TLRPC.TL_messageMediaGame) {
            charSequence2 = fl3.a(R.drawable.dialog_media_game_20, messageMedia.game.title, true);
        } else if (messageMedia instanceof TLRPC.TL_messageMediaInvoice) {
            charSequence2 = messageMedia.title;
        } else if (ug7Var8.D == 14) {
            charSequence2 = y40.j("🎧 \u2068", ug7Var8.x1(true), " - ", this.i1.z1(true), "\u2069");
        } else if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
            int size = ((TLRPC.TL_messageMediaPaidMedia) messageMedia).extended_media.size();
            charSequence2 = fhb.b1(on6.a0(null, null, 2131753934, this.V1 ? size > 1 ? on6.G(size, "Media", new Object[0]) : on6.M0(2131753918, null) : size > 1 ? on6.G(size, "Photos", new Object[0]) : on6.M0(2131753933, null)));
            i3 = j6c.j9;
        } else if (this.U1 > 1) {
            boolean z2 = this.V1;
            ArrayList arrayList3 = this.j1;
            if (z2) {
                G = on6.G(arrayList3 == null ? 0 : arrayList3.size(), "Media", new Object[0]);
            } else {
                G = on6.G(arrayList3 == null ? 0 : arrayList3.size(), "Photos", new Object[0]);
            }
            charSequence2 = G;
            i3 = j6c.j9;
        } else {
            charSequence2 = charSequence3.toString();
            i3 = j6c.j9;
        }
        if (charSequence2 instanceof String) {
            charSequence2 = ((String) charSequence2).replace('\n', ' ');
        }
        if (ug7.W4(this.i1.k) && TextUtils.isEmpty(this.i1.k.message)) {
            charSequence2 = new SpannableStringBuilder(l0()).append(charSequence2);
        }
        if (z) {
            charSequence2 = w(charSequence2);
        }
        SpannableStringBuilder N2 = N(i, charSequence2, charSequence);
        if (!W()) {
            try {
                N2.setSpan(new bw4(i3, f6cVar), this.c0 ? charSequence.length() + 2 : 0, N2.length(), 33);
                return N2;
            } catch (Exception e2) {
                pj4.g(e2, true);
            }
        }
        return N2;
    }

    public final boolean R() {
        zjd zjdVar = this.w0;
        return (zjdVar == null || ((ArrayList) zjdVar.d).isEmpty()) ? false : true;
    }

    public final boolean T() {
        if (dg2.Y(this.j2)) {
            return !this.h1;
        }
        if (this.S) {
            return this.d1;
        }
        TLRPC.Chat chat = this.j2;
        return (chat != null && chat.forum && this.Q == null) ? !this.g1 : this.c1;
    }

    public final boolean U() {
        return this.M0 > 0;
    }

    public final boolean V() {
        return this.M0 != 0;
    }

    public boolean W() {
        TLRPC.Chat chat;
        if (U() || this.S0 || (chat = this.j2) == null) {
            return false;
        }
        if (!chat.forum) {
            if (!dg2.p0(chat)) {
                return false;
            }
            if (!dg2.A(this.I0, this.j2, 24)) {
                return false;
            }
        }
        return !this.S;
    }

    public final boolean X() {
        TLRPC.User user;
        if (W() || this.x0.w || (user = this.i2) == null || user.self) {
            return false;
        }
        TLRPC.UserStatus userStatus = user.status;
        int i = this.I0;
        if (userStatus != null && userStatus.expires <= 0 && ep7.s1(i).f0.containsKey(Long.valueOf(this.i2.id))) {
            return true;
        }
        TLRPC.UserStatus userStatus2 = this.i2.status;
        return userStatus2 != null && userStatus2.expires > ConnectionsManager.getInstance(i).getCurrentTime();
    }

    public final boolean Y(float f) {
        return !on6.a0 ? f >= 0.0f && f < ((float) cm.M(60.0f)) : f >= ((float) (getMeasuredWidth() - cm.M(60.0f))) && f < ((float) getMeasuredWidth());
    }

    public final void Z(boolean z, boolean z2) {
        if ((!getIsPinned() && z) || this.B3 == z) {
            if (getIsPinned()) {
                return;
            }
            this.B3 = false;
        } else {
            this.B3 = z;
            if (z2) {
                this.A3 = z ? 0.0f : 1.0f;
            } else {
                this.A3 = z ? 1.0f : 0.0f;
            }
            invalidate();
        }
    }

    public final void a0() {
        boolean z = hwa.m1;
        this.p1 = z;
        float f = z ? 0.0f : 1.0f;
        this.G1 = f;
        this.d2.o = f;
        this.w1 = 0.0f;
        this.A1 = false;
        this.A3 = (getIsPinned() && this.B3) ? 1.0f : 0.0f;
        this.z3 = true;
        this.r1 = 0.0f;
        setTranslationX(0.0f);
        setTranslationY(0.0f);
        pm pmVar = this.q4;
        if (pmVar != null && this.z3) {
            pmVar.a();
        }
        pm pmVar2 = this.r4;
        if (pmVar2 == null || !this.z3) {
            return;
        }
        pmVar2.a();
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.S8));
        hashSet.add(Integer.valueOf(j6c.c9));
        hashSet.add(Integer.valueOf(j6c.a9));
        hashSet.add(Integer.valueOf(j6c.i9));
        hashSet.add(Integer.valueOf(j6c.R8));
        hashSet.add(Integer.valueOf(j6c.d9));
        hashSet.add(Integer.valueOf(j6c.j9));
        hashSet.add(Integer.valueOf(j6c.e9));
        hashSet.add(Integer.valueOf(j6c.s6));
        hashSet.add(Integer.valueOf(j6c.X5));
        hashSet.add(Integer.valueOf(j6c.e7));
        hashSet.add(Integer.valueOf(j6c.X8));
        hashSet.add(Integer.valueOf(j6c.W8));
        hashSet.add(Integer.valueOf(j6c.S5));
        hashSet.add(Integer.valueOf(j6c.m9));
        hashSet.add(Integer.valueOf(j6c.T8));
        hashSet.add(Integer.valueOf(j6c.h9));
        hashSet.add(Integer.valueOf(j6c.g9));
        hashSet.add(Integer.valueOf(j6c.f9));
        hashSet.add(Integer.valueOf(j6c.b9));
        hashSet.add(Integer.valueOf(j6c.t9));
        hashSet.add(Integer.valueOf(j6c.xi));
        hashSet.add(Integer.valueOf(j6c.Bi));
        hashSet.add(Integer.valueOf(j6c.P8));
        hashSet.add(Integer.valueOf(j6c.O8));
        hashSet.add(Integer.valueOf(j6c.uk));
        hashSet.add(Integer.valueOf(j6c.vk));
        hashSet.add(Integer.valueOf(j6c.N8));
        hashSet.add(Integer.valueOf(j6c.Nk));
        hashSet.add(Integer.valueOf(j6c.Mk));
        hashSet.add(Integer.valueOf(j6c.Q8));
    }

    public final void b0(boolean z, boolean z2) {
        if (this.t2 == null) {
            if (!z) {
                return;
            }
            cb cbVar = new cb(this, getContext(), this.M4, (byte) 1);
            this.t2 = cbVar;
            cbVar.b(-1, j6c.X5, j6c.e7);
            this.t2.setDrawUnchecked(false);
            this.t2.setDrawBackgroundAsArc(3);
            addView(this.t2);
        }
        this.t2.a(z, z2);
        B();
    }

    public final void c0(long j, ug7 ug7Var, int i, boolean z, boolean z2) {
        if (this.K0 != j) {
            this.A4 = -1;
        }
        this.K0 = j;
        this.E4 = System.currentTimeMillis();
        this.i1 = ug7Var;
        this.x2 = z;
        this.Q0 = false;
        this.U0 = i;
        if (ug7Var != null) {
            int i2 = ug7Var.k.edit_date;
        }
        this.V0 = 0;
        this.W0 = false;
        this.o1 = ug7Var != null ? ug7Var.f1() : 0;
        this.X0 = 0;
        this.Y0 = 0;
        this.Z0 = 0;
        this.a1 = ug7Var != null && ug7Var.K4();
        ug7 ug7Var2 = this.i1;
        if (ug7Var2 != null) {
            this.b1 = ug7Var2.k.send_state;
        }
        h0(0, z2);
    }

    public final void d0(TLRPC.Dialog dialog, int i, int i2) {
        if (this.K0 != dialog.id) {
            ValueAnimator valueAnimator = this.D4;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.D4.cancel();
            }
            this.C4 = false;
            this.A4 = -1;
        }
        this.K0 = dialog.id;
        this.E4 = System.currentTimeMillis();
        this.Q0 = true;
        if (dialog instanceof TLRPC.TL_dialogCommunity) {
            this.N0 = dialog.community_id;
        } else {
            this.N0 = 0L;
        }
        if (dialog instanceof TLRPC.TL_dialogFolder) {
            this.M0 = ((TLRPC.TL_dialogFolder) dialog).folder.id;
            fe9 fe9Var = this.h2;
            if (fe9Var != null) {
                fe9Var.H = this;
                fe9Var.h();
            }
        } else {
            this.M0 = 0;
        }
        this.m1 = i;
        boolean z = i == 3;
        Runnable runnable = this.c5;
        if (z != (runnable != null)) {
            if (z) {
                this.c5 = v18.f(this.I0).h(this, v18.l3, new di2(this, (byte) 29));
            } else if (runnable != null) {
                runnable.run();
                this.c5 = null;
            }
        }
        if (this.w0 == null) {
            this.w0 = new zjd(this);
        }
        this.n1 = i2;
        this.o1 = 0;
        if (h0(0, false)) {
            requestLayout();
        }
        A();
        z();
        y();
        B();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if ((!this.S && !this.I && motionEvent.getAction() == 1) || motionEvent.getAction() == 3) {
            this.x0.a(this, motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e0(TLRPC.TL_forumTopic tL_forumTopic, long j, ug7 ug7Var, boolean z, boolean z2) {
        fe9 fe9Var;
        this.Q = tL_forumTopic;
        this.S = tL_forumTopic != null;
        if (this.K0 != j) {
            this.A4 = -1;
        }
        Drawable drawable = ug7Var.i2[0];
        if (drawable instanceof iw4) {
            ((iw4) drawable).b(tL_forumTopic.icon_color);
        }
        this.K0 = j;
        this.E4 = System.currentTimeMillis();
        this.i1 = ug7Var;
        this.Q0 = false;
        this.j0 = z;
        this.U0 = ug7Var.k.date;
        this.W0 = false;
        this.o1 = ug7Var.f1();
        this.a1 = ug7Var.K4();
        ug7 ug7Var2 = this.i1;
        if (ug7Var2 != null) {
            this.b1 = ug7Var2.k.send_state;
        }
        if (!z2) {
            this.A4 = -1;
        }
        if (tL_forumTopic != null) {
            this.j1 = tL_forumTopic.groupedMessages;
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = this.Q;
        if (tL_forumTopic2 != null && tL_forumTopic2.id == 1 && (fe9Var = this.h2) != null) {
            fe9Var.H = this;
            fe9Var.h();
        }
        h0(0, z2);
    }

    public final void f0(int i, ug7 ug7Var) {
        TLRPC.MessageMedia messageMedia;
        ArrayList<TLRPC.PhotoSize> arrayList = ug7Var.p0;
        TLObject tLObject = ug7Var.n0;
        if (ug7Var.C4()) {
            TL_stories.StoryItem storyItem = ug7Var.k.media.storyItem;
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
        TLRPC.PhotoSize S = kj4.S(arrayList);
        if (S == null) {
            S = kj4.x(arrayList, 40, false, null, false);
        }
        TLRPC.PhotoSize x = kj4.x(arrayList, cm.a1(false), false, null, true);
        TLRPC.PhotoSize photoSize = S != x ? x : null;
        if (photoSize == null || !bw3.q(this.I0).d(ug7Var)) {
            photoSize = S;
        }
        if (S != null) {
            this.V1 = this.V1 || ug7.Q4(ug7Var.k) || ug7Var.l4();
            int i2 = this.U1;
            if (i2 < 3) {
                this.U1 = i2 + 1;
                this.Z1[i] = (ug7.Q4(ug7Var.k) || ug7Var.l4()) && !ug7Var.x2();
                this.a2[i] = ug7Var.x2();
                int i3 = (ug7Var.D != 1 || photoSize == null) ? 0 : photoSize.size;
                String str = ug7Var.x2() ? "5_5_b" : "20_20";
                ImageReceiver[] imageReceiverArr = this.Y1;
                imageReceiverArr[i].Y(qy5.f(photoSize, tLObject), str, qy5.f(S, tLObject), str, null, i3, null, ug7Var, 0);
                imageReceiverArr[i].p0(cm.M(ug7Var.l4() ? 18.0f : 2.0f));
                this.b0 = false;
            }
        }
    }

    public final void g0() {
        fe9 fe9Var = this.h2;
        if (fe9Var != null) {
            if (this.S) {
                fe9Var.K = cm.M(24.0f);
                this.h2.L = cm.M(24.0f);
                this.h2.M = 0.0f;
            } else {
                qk3 qk3Var = this.x0;
                RectF rectF = qk3Var.F;
                RectF rectF2 = qk3Var.F;
                fe9Var.K = rectF.centerY();
                this.h2.L = rectF2.centerX();
                this.h2.M = rectF2.width() / 2.0f;
                if (!ep7.s1(this.I0).O1().h.isEmpty()) {
                    this.h2.M -= cm.O(3.5f);
                }
                fe9 fe9Var2 = this.h2;
                this.b2.p();
                fe9Var2.getClass();
            }
            fe9 fe9Var3 = this.h2;
            if (fe9Var3.E || fe9Var3.I == null) {
                return;
            }
            AnimatorSet animatorSet = fe9Var3.B;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
                fe9Var3.B.cancel();
            }
            fe9Var3.E = true;
            fe9Var3.F = true;
            fe9Var3.D = 0.0f;
            fe9Var3.I.getTranslationY();
            Typeface typeface = cm.a;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new de9(fe9Var3, (byte) 3));
            ofFloat.setInterpolator(i83.h);
            ofFloat.setDuration(250L);
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat2.addUpdateListener(new de9(fe9Var3, (byte) 4));
            i83 i83Var = i83.j;
            ofFloat2.setInterpolator(i83Var);
            ofFloat2.setDuration(150L);
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat3.addUpdateListener(new de9(fe9Var3, (byte) 5));
            ofFloat3.setInterpolator(i83Var);
            ofFloat3.setDuration(135L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            fe9Var3.B = animatorSet2;
            animatorSet2.addListener(new t79((Object) fe9Var3, (byte) 3));
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playSequentially(ofFloat2, ofFloat3);
            animatorSet3.setStartDelay(180L);
            fe9Var3.B.playTogether(ofFloat, animatorSet3);
            fe9Var3.B.start();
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
        return this.D3 || this.E3;
    }

    public ug7 getMessage() {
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
        TLRPC.Chat M0;
        TLRPC.User user;
        String str;
        TLRPC.Message message;
        TLRPC.MessageFwdHeader messageFwdHeader;
        String str2;
        ug7 ug7Var;
        TLRPC.Message message2;
        TLRPC.User X1;
        ug7 ug7Var2;
        TLRPC.Message message3;
        TLRPC.MessageFwdHeader messageFwdHeader2;
        TLRPC.Message message4;
        TLRPC.MessageFwdHeader messageFwdHeader3;
        TLRPC.MessageFwdHeader messageFwdHeader4;
        ug7 ug7Var3 = this.i1;
        if (ug7Var3 != null) {
            long a1 = ug7Var3.a1();
            int i = this.I0;
            long e = ztc.h(i).e();
            if (!this.u0 && this.K0 == e) {
                long S1 = this.i1.S1();
                if (S1 != e) {
                    if (S1 != 2666000) {
                        TLRPC.Message message5 = this.i1.k;
                        if (message5 != null && (messageFwdHeader4 = message5.fwd_from) != null) {
                            long n = gl3.n(messageFwdHeader4.saved_from_id);
                            if (n == 0) {
                                n = gl3.n(this.i1.k.fwd_from.from_id);
                            }
                            if (n > 0) {
                            }
                        }
                        a1 = S1;
                    }
                }
            }
            if (this.u0 && (message4 = this.i1.k) != null && (messageFwdHeader3 = message4.fwd_from) != null) {
                a1 = gl3.n(messageFwdHeader3.saved_from_id);
                if (a1 == 0) {
                    a1 = gl3.n(this.i1.k.fwd_from.from_id);
                }
            }
            if (gl3.D(a1)) {
                user = ep7.s1(i).X1(Long.valueOf(a1));
                M0 = null;
            } else {
                M0 = ep7.s1(i).M0(Long.valueOf(-a1));
                user = null;
            }
            long j = this.K0;
            if (j != e) {
                if (j == 489000 && (ug7Var2 = this.i1) != null && (message3 = ug7Var2.k) != null && (messageFwdHeader2 = message3.fwd_from) != null) {
                    String str3 = messageFwdHeader2.from_name;
                    if (str3 != null) {
                        return cm.V(str3);
                    }
                    long n2 = gl3.n(messageFwdHeader2.from_id);
                    if (gl3.D(n2)) {
                        return muc.r(ep7.s1(i).X1(Long.valueOf(n2)));
                    }
                    TLRPC.Chat M02 = ep7.s1(i).M0(Long.valueOf(-n2));
                    return M02 == null ? "" : M02.title;
                }
                if (this.i1.T3() && user != null) {
                    return on6.M0(2131750430, null);
                }
                if (!this.u0 && (ug7Var = this.i1) != null && (message2 = ug7Var.k) != null && (message2.from_id instanceof TLRPC.TL_peerUser) && (X1 = ep7.s1(i).X1(Long.valueOf(this.i1.k.from_id.user_id))) != null) {
                    return cm.V(muc.k(X1, true).replace("\n", ""));
                }
                ug7 ug7Var4 = this.i1;
                return (ug7Var4 == null || (message = ug7Var4.k) == null || (messageFwdHeader = message.fwd_from) == null || (str2 = messageFwdHeader.from_name) == null) ? user != null ? (this.u2 || hwa.l1) ? muc.z(user) ? on6.M0(2131749013, null) : cm.V(gz2.m(0, user.first_name, user.last_name).replace("\n", "")) : cm.V(muc.k(user, true).replace("\n", "")) : (M0 == null || (str = M0.title) == null) ? "DELETED" : cm.V(str.replace("\n", "")) : cm.V(str2);
            }
            if (user != null) {
                return cm.V(muc.k(user, true).replace("\n", ""));
            }
            if (M0 != null) {
                return cm.V(M0.title.replace("\n", ""));
            }
        }
        return null;
    }

    public long getStarsPrice() {
        return this.s2;
    }

    @Override // android.view.View
    public float getTranslationX() {
        return this.z1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:252:0x0526, code lost:
    
        if (dg2.A(r6, r5, 24) != false) goto L276;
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
    public final boolean h0(int i, boolean z) {
        boolean z2;
        int i2;
        ld0 ld0Var;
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
        ug7 ug7Var;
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
        ug7 ug7Var2;
        ArrayList v3;
        ug7 ug7Var3;
        boolean z10;
        ug7 ug7Var4;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        HashMap hashMap;
        ug7 ug7Var5;
        boolean z11;
        long j2;
        boolean z12;
        int i16;
        ko7 ko7Var;
        int i17;
        ko7 ko7Var2;
        zk3 zk3Var;
        ko7 ko7Var3;
        String str2;
        ug7 ug7Var6;
        int i18;
        ug7 ug7Var7;
        ImageReceiver imageReceiver3;
        boolean W = W();
        boolean z13 = false;
        this.o0 = 0;
        tk3 tk3Var = this.J0;
        ImageReceiver imageReceiver4 = this.b2;
        ld0 ld0Var2 = this.d2;
        int i19 = this.I0;
        if (tk3Var != null) {
            this.U0 = tk3Var.h;
            byte b = tk3Var.d;
            this.a1 = b != 0;
            this.V0 = b;
            this.D3 = tk3Var.e;
            this.c1 = tk3Var.f;
            this.g1 = false;
            this.h1 = false;
            ld0Var2.j(tk3Var.c, tk3Var.a, null, null);
            if (this.I) {
                imageReceiver3 = imageReceiver4;
                imageReceiver3.d0(null, "50_50", this.J, null, 0L);
            } else {
                imageReceiver3 = imageReceiver4;
                imageReceiver3.d0(null, "50_50", ld0Var2, null, 0L);
            }
            int i20 = 0;
            while (true) {
                ImageReceiver[] imageReceiverArr = this.Y1;
                if (i20 >= imageReceiverArr.length) {
                    break;
                }
                imageReceiverArr[i20].f0(null);
                i20++;
            }
            this.y = false;
            this.H = false;
            imageReceiver3.p0(cm.M(26.0f));
            this.e1 = false;
            i5 = i19;
            z3 = W;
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
            this.K4 = -1;
            boolean z16 = this.Q0;
            int[] iArr = khc.w;
            if (z16) {
                boolean z17 = true;
                ld0Var = ld0Var2;
                i3 = 2;
                TLRPC.Dialog dialog = (TLRPC.Dialog) ep7.s1(i19).W.f(this.K0);
                if (dialog != null) {
                    this.K4 = dialog.read_outbox_max_id;
                    this.o0 = dialog.ttl_period;
                    if (i == 0) {
                        this.k1 = ep7.s1(i19).A0.f(dialog.id) != null;
                        ArrayList arrayList = (ArrayList) ep7.s1(i19).X.f(dialog.id);
                        this.j1 = arrayList;
                        ug7 ug7Var8 = (arrayList == null || arrayList.size() <= 0) ? null : (ug7) this.j1.get(0);
                        this.i1 = ug7Var8;
                        this.a1 = ug7Var8 != null && ug7Var8.K4();
                        TLRPC.Chat M02 = ep7.s1(i19).M0(Long.valueOf(-dialog.id));
                        if (M02 == null || !(M02.forum || (M02.monoforum && dg2.A(i19, M02, 24)))) {
                            i2 = i19;
                            if (dialog instanceof TLRPC.TL_dialogFolder) {
                                this.V0 = sr7.a0(i2).P;
                                this.X0 = 0;
                                this.Y0 = 0;
                                this.Z0 = 0;
                            } else {
                                if (dialog instanceof TLRPC.TL_dialogCommunity) {
                                    imageReceiver5 = imageReceiver5;
                                    fm6 Q0 = ep7.s1(i2).Q0(-dialog.id);
                                    this.V0 = Q0.a;
                                    this.X0 = Q0.b;
                                    this.Y0 = Q0.c;
                                    this.Z0 = Q0.d;
                                    this.h1 = Q0.e;
                                } else {
                                    imageReceiver5 = imageReceiver5;
                                    this.V0 = dialog.unread_count;
                                    this.X0 = dialog.unread_mentions_count;
                                    this.Y0 = dialog.unread_reactions_count;
                                    this.Z0 = dialog.unread_poll_votes_count;
                                }
                                if (dg2.p0(M02)) {
                                    this.X0 = 0;
                                }
                                this.W0 = dialog.unread_mark;
                                ug7Var6 = this.i1;
                                if (ug7Var6 != null) {
                                    int i22 = ug7Var6.k.edit_date;
                                }
                                this.U0 = dialog.last_message_date;
                                i18 = this.m1;
                                if (i18 != 7 || i18 == 8) {
                                    ko7 ko7Var4 = ep7.s1(i2).Q[this.m1 != 8 ? (char) 1 : (char) 0];
                                    this.D3 = ko7Var4 == null && ko7Var4.j.indexOfKey(dialog.id) >= 0;
                                } else {
                                    this.D3 = this.M0 == 0 && dialog.pinned;
                                }
                                ug7Var7 = this.i1;
                                if (ug7Var7 != null) {
                                    this.b1 = ug7Var7.k.send_state;
                                }
                            }
                        } else {
                            i2 = i19;
                            ep7.s1(i19).m4.h(M02.id);
                            this.V0 = iArr[0];
                            this.X0 = iArr[1];
                            this.Y0 = iArr[2];
                            this.g1 = iArr[3] != 0;
                            this.Z0 = iArr[4];
                        }
                        imageReceiver5 = imageReceiver5;
                        if (dg2.p0(M02)) {
                        }
                        this.W0 = dialog.unread_mark;
                        ug7Var6 = this.i1;
                        if (ug7Var6 != null) {
                        }
                        this.U0 = dialog.last_message_date;
                        i18 = this.m1;
                        if (i18 != 7) {
                        }
                        ko7 ko7Var42 = ep7.s1(i2).Q[this.m1 != 8 ? (char) 1 : (char) 0];
                        this.D3 = ko7Var42 == null && ko7Var42.j.indexOfKey(dialog.id) >= 0;
                        ug7Var7 = this.i1;
                        if (ug7Var7 != null) {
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
                    int i23 = n2a.V;
                    z2 = z17;
                }
            } else {
                z2 = 1;
                i2 = i19;
                ld0Var = ld0Var2;
                i3 = 2;
                this.D3 = false;
            }
            TLRPC.TL_forumTopic tL_forumTopic = this.Q;
            if (tL_forumTopic != null) {
                this.V0 = tL_forumTopic.unread_count;
                this.X0 = tL_forumTopic.unread_mentions_count;
                this.Y0 = tL_forumTopic.unread_reactions_count;
                this.Z0 = tL_forumTopic.unread_poll_votes_count;
            }
            if (this.m1 == i3) {
                this.D3 = false;
            }
            zjd zjdVar = this.w0;
            if (zjdVar != null) {
                boolean isEmpty = ((ArrayList) zjdVar.d).isEmpty();
                zjd zjdVar2 = this.w0;
                int i24 = this.m1;
                i4 = i21;
                long j3 = this.K0;
                yk3 yk3Var = (yk3) zjdVar2.b;
                ArrayList arrayList2 = (ArrayList) zjdVar2.c;
                ArrayList arrayList3 = (ArrayList) zjdVar2.d;
                z4 = false;
                k5 a = k5.a(i2);
                ep7 s1 = ep7.s1(i2);
                imageReceiver = imageReceiver5;
                ko7[] ko7VarArr = s1.Q;
                if (s1.r4 && ztc.h(a.a).p()) {
                    ArrayList arrayList4 = s1.L0;
                    if (i24 == 7) {
                        ko7Var = ko7VarArr[0];
                        i16 = 8;
                    } else {
                        i16 = 8;
                        ko7Var = i24 == 8 ? ko7VarArr[z2] : null;
                    }
                    arrayList2.clear();
                    z3 = W;
                    if (i24 == 0 || i24 == 7 || i24 == i16) {
                        int i25 = 0;
                        while (i25 < arrayList4.size()) {
                            ko7 ko7Var5 = (ko7) arrayList4.get(i25);
                            if (ko7Var5 != null) {
                                ko7Var2 = ko7Var;
                                i17 = i25;
                                if (ko7Var5 != ko7Var2 && ko7Var5.m >= 0 && ko7Var5.a(a, j3)) {
                                    arrayList2.add(ko7Var5);
                                }
                            } else {
                                i17 = i25;
                                ko7Var2 = ko7Var;
                            }
                            i25 = i17 + 1;
                            ko7Var = ko7Var2;
                        }
                    }
                    int i26 = 0;
                    z12 = false;
                    while (i26 < arrayList3.size()) {
                        zk3 zk3Var2 = (zk3) arrayList3.get(i26);
                        int i27 = 0;
                        while (true) {
                            if (i27 >= arrayList2.size()) {
                                ko7Var3 = null;
                                break;
                            }
                            if (((ko7) arrayList2.get(i27)).a == zk3Var2.a) {
                                ko7Var3 = (ko7) arrayList2.get(i27);
                                break;
                            }
                            i27++;
                        }
                        if (ko7Var3 == null) {
                            arrayList3.remove(i26);
                            i26--;
                        } else {
                            if (ko7Var3.m != zk3Var2.b || ((str2 = ko7Var3.b) != null && zk3Var2.c != null && str2.length() != zk3Var2.c.i().length())) {
                                arrayList3.set(i26, zk3.b(yk3Var, ko7Var3));
                            }
                            i26++;
                        }
                        z12 = z2;
                        i26++;
                    }
                    for (int i28 = 0; i28 < arrayList2.size(); i28++) {
                        ko7 ko7Var6 = (ko7) arrayList2.get(i28);
                        int i29 = 0;
                        while (true) {
                            if (i29 >= arrayList3.size()) {
                                zk3Var = null;
                                break;
                            }
                            if (((zk3) arrayList3.get(i29)).a == ko7Var6.a) {
                                zk3Var = (zk3) arrayList3.get(i29);
                                break;
                            }
                            i29++;
                        }
                        if (zk3Var == null) {
                            arrayList3.add(i28, zk3.b(yk3Var, ko7Var6));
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
                    z5 = isEmpty != ((ArrayList) this.w0.d).isEmpty() ? z2 : false;
                    z7 = z5;
                    z6 = z2;
                    if (i == 0) {
                        TLRPC.User user2 = this.i2;
                        if (user2 != null && !ep7.K2(user2) && !this.i2.bot && (i & 4) != 0) {
                            this.i2 = ep7.s1(i2).X1(Long.valueOf(this.i2.id));
                            if (this.E0 != X()) {
                                z6 = z2;
                            }
                        }
                        int i30 = ep7.z5;
                        if ((524288 & i) != 0) {
                            TLRPC.User user3 = this.i2;
                            pm pmVar = this.q4;
                            if (user3 != null) {
                                TLRPC.User X1 = ep7.s1(i2).X1(Long.valueOf(this.i2.id));
                                this.i2 = X1;
                                if (X1 == null || gl3.f(X1.emoji_status) == 0) {
                                    this.G2 = true;
                                    pmVar.g(q09.d().e, z);
                                    pmVar.m(z4, z);
                                } else {
                                    this.G2 = z2;
                                    pmVar.j(gl3.f(this.i2.emoji_status), z);
                                    pmVar.m(gl3.A(this.i2.emoji_status), z);
                                }
                                j2 = gl3.c(this.i2);
                                z11 = true;
                            } else {
                                z11 = z6;
                                j2 = 0;
                            }
                            if (this.j2 != null) {
                                TLRPC.Chat M03 = ep7.s1(i2).M0(Long.valueOf(this.j2.id));
                                this.j2 = M03;
                                if (M03 == null || gl3.f(M03.emoji_status) == 0) {
                                    this.G2 = true;
                                    pmVar.g(q09.d().e, z);
                                    pmVar.m(false, z);
                                } else {
                                    this.G2 = true;
                                    pmVar.j(gl3.f(this.j2.emoji_status), z);
                                    pmVar.m(gl3.A(this.j2.emoji_status), z);
                                }
                                j2 = gl3.c(this.j2);
                                z11 = true;
                            }
                            z10 = this.n4;
                            pm pmVar2 = this.r4;
                            if (j2 != 0) {
                                z10 = !z10;
                                pmVar2.j(j2, z);
                            } else {
                                pmVar2.g(null, z);
                            }
                            z6 = z11;
                        } else {
                            z10 = false;
                        }
                        if ((this.Q0 || this.S) && (i & 64) != 0) {
                            CharSequence C1 = ep7.s1(i2).C1(this.K0, getTopicId(), true);
                            CharSequence charSequence = this.l2;
                            if (charSequence == null ? C1 != null : !(C1 != null && charSequence.equals(C1))) {
                                z10 = true;
                            }
                        }
                        if (!z10 && (32768 & i) != 0 && (ug7Var5 = this.i1) != null && ug7Var5.v != this.l1) {
                            z10 = true;
                        }
                        if (!z10 && (i & TLObject.FLAG_13) != 0 && this.j2 != null) {
                            TLRPC.Chat M04 = ep7.s1(i2).M0(Long.valueOf(this.j2.id));
                            if ((M04 != null && M04.call_active && M04.call_not_empty) != this.y2) {
                                z10 = true;
                            }
                        }
                        if (!z10 && (i & 2) != 0) {
                            TLRPC.Chat chat2 = this.j2;
                            if (chat2 == null) {
                                i5 = i2;
                            } else if (chat2.monoforum) {
                                i5 = i2;
                            }
                            xk3 xk3Var = this.Q4;
                            if (xk3Var != null && (hashMap = xk3Var.f) != null && !hashMap.isEmpty()) {
                                for (Map.Entry entry : xk3Var.f.entrySet()) {
                                    ((ae0) entry.getValue()).c(((Long) entry.getKey()).longValue());
                                }
                            }
                            z10 = true;
                            if (!z10 && (i & 1) != 0 && this.j2 == null) {
                                z10 = true;
                            }
                            if (!z10 && (i & 8) != 0 && this.i2 == null) {
                                z10 = true;
                            }
                            if (!z10 && (i & 16) != 0 && this.i2 == null) {
                                z10 = true;
                            }
                            if (!z10) {
                                ug7 ug7Var9 = this.i1;
                                if (ug7Var9 != null && this.a1 != ug7Var9.K4()) {
                                    this.a1 = this.i1.K4();
                                    z10 = true;
                                }
                                if (this.Q0) {
                                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) ep7.s1(i5).W.f(this.K0);
                                    TLRPC.Chat M05 = dialog2 == null ? null : ep7.s1(i5).M0(Long.valueOf(-dialog2.id));
                                    if (M05 == null || !(M05.forum || (M05.monoforum && dg2.A(i5, M05, 24)))) {
                                        if (dialog2 instanceof TLRPC.TL_dialogFolder) {
                                            i12 = sr7.a0(i5).P;
                                            z8 = z5;
                                        } else if (dialog2 instanceof TLRPC.TL_dialogCommunity) {
                                            fm6 Q02 = ep7.s1(i5).Q0(-dialog2.id);
                                            int i31 = Q02.a;
                                            int i32 = Q02.b;
                                            int i33 = Q02.c;
                                            z8 = z5;
                                            int i34 = Q02.d;
                                            this.h1 = Q02.e;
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
                                        ep7.s1(i5).m4.h(M05.id);
                                        i12 = iArr[0];
                                        i15 = iArr[1];
                                        i14 = iArr[2];
                                        this.g1 = iArr[3] != 0;
                                        i13 = iArr[4];
                                        z8 = z5;
                                    }
                                    if (dg2.p0(M05)) {
                                        i15 = 0;
                                    }
                                    if (dialog2 != null && (this.V0 != i12 || this.W0 != dialog2.unread_mark || this.X0 != i15 || this.Y0 != i14)) {
                                        this.V0 = i12;
                                        this.X0 = i15;
                                        this.W0 = dialog2.unread_mark;
                                        this.Y0 = i14;
                                        this.Z0 = i13;
                                        z10 = true;
                                    }
                                    if (!z10 && (i & TLObject.FLAG_12) != 0 && (ug7Var4 = this.i1) != null) {
                                        i10 = this.b1;
                                        i11 = ug7Var4.k.send_state;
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
                                i11 = ug7Var4.k.send_state;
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
                    this.i2 = null;
                    this.j2 = null;
                    this.k2 = null;
                    if (this.N0 != 0) {
                        ep7 s12 = ep7.s1(i5);
                        ArrayList arrayList5 = (ArrayList) s12.x.f(this.N0);
                        if (arrayList5 != null) {
                            int size = arrayList5.size();
                            for (int i38 = 0; i38 < size; i38++) {
                                ArrayList arrayList6 = (ArrayList) s12.X.f(((TLRPC.Dialog) arrayList5.get(i38)).id);
                                if (arrayList6 != null && !arrayList6.isEmpty()) {
                                    ug7Var3 = (ug7) arrayList6.get(0);
                                    break;
                                }
                            }
                        }
                        ug7Var3 = null;
                        this.i1 = ug7Var3;
                    }
                    i6 = this.M0;
                    if (i6 == 0) {
                        this.c1 = false;
                        this.e1 = false;
                        bp3 bp3Var = this.G4;
                        if (bp3Var == null || (v3 = bp3Var.v3(i5, this.m1, i6, false)) == null || v3.isEmpty()) {
                            ug7Var2 = null;
                        } else {
                            int size2 = v3.size();
                            ug7Var2 = null;
                            for (int i39 = 0; i39 < size2; i39++) {
                                TLRPC.Dialog dialog3 = (TLRPC.Dialog) v3.get(i39);
                                cu6 cu6Var = ep7.s1(i5).X;
                                if (cu6Var != null) {
                                    ArrayList arrayList7 = (ArrayList) cu6Var.f(dialog3.id);
                                    ug7 ug7Var10 = (arrayList7 == null || arrayList7.isEmpty()) ? null : (ug7) arrayList7.get(0);
                                    if (ug7Var10 != null && (ug7Var2 == null || ug7Var10.k.date > ug7Var2.k.date)) {
                                        ug7Var2 = ug7Var10;
                                    }
                                    if (dialog3.pinnedNum == 0 && ug7Var2 != null) {
                                        break;
                                    }
                                }
                            }
                        }
                        this.i1 = ug7Var2;
                        j = ug7Var2 != null ? ug7.B0(ug7Var2.k) : 0L;
                    } else {
                        this.e1 = false;
                        if (this.Q != null) {
                            boolean p2 = ep7.s1(i5).p2(this.K0, 0L, null);
                            boolean p22 = ep7.s1(i5).p2(this.K0, this.Q.id, null);
                            this.d1 = p22;
                            if (p2 == p22) {
                                this.c1 = false;
                                this.e1 = false;
                            } else {
                                this.c1 = p22;
                                this.e1 = !p22;
                            }
                        } else {
                            this.c1 = this.Q0 && ep7.s1(i5).p2(this.K0, (long) getTopicId(), null);
                        }
                        j = this.K0;
                    }
                    if (j != 0) {
                        if (gl3.B(j)) {
                            TLRPC.EncryptedChat a1 = ep7.s1(i5).a1(Integer.valueOf((int) (j & 4294967295L)));
                            this.k2 = a1;
                            if (a1 != null) {
                                this.i2 = ep7.s1(i5).X1(Long.valueOf(this.k2.user_id));
                            }
                        } else if (gl3.D(j)) {
                            this.i2 = ep7.s1(i5).X1(Long.valueOf(j));
                        } else {
                            TLRPC.Chat M06 = ep7.s1(i5).M0(Long.valueOf(-j));
                            this.j2 = M06;
                            if (!this.Q0 && M06 != null && M06.migrated_to != null && (M0 = ep7.s1(i5).M0(Long.valueOf(this.j2.migrated_to.channel_id))) != null) {
                                this.j2 = M0;
                            }
                        }
                        if (this.x2 && this.i2 != null && this.i1.T3()) {
                            this.i2 = ep7.s1(i5).X1(Long.valueOf(ztc.h(i5).n));
                        }
                    }
                    this.H = this.R0 && dg2.Y(this.j2) && this.Q0;
                    if (this.M0 == 0) {
                        j6c.s1.setCallback(this);
                        ld0 ld0Var3 = ld0Var;
                        i7 = 2;
                        ld0Var3.f(2);
                        imageReceiver2 = imageReceiver;
                        imageReceiver2.c0(null, null, ld0Var3, null, this.i2, 0);
                    } else {
                        ld0 ld0Var4 = ld0Var;
                        imageReceiver2 = imageReceiver;
                        i7 = 2;
                        if (!this.R || (ug7Var = this.i1) == null) {
                            TLRPC.User user4 = this.i2;
                            if (user4 != null) {
                                ld0Var4.q(user4);
                                if (muc.B(this.i2)) {
                                    ld0Var4.f(12);
                                    imageReceiver2.c0(null, null, ld0Var4, null, this.i2, 0);
                                } else if (muc.u(this.i2)) {
                                    ld0Var4.f(21);
                                    imageReceiver2.c0(null, null, ld0Var4, null, this.i2, 0);
                                } else if (muc.D(this.i2) && this.u0 && !this.t0) {
                                    ld0Var4.f(22);
                                    imageReceiver2.c0(null, null, ld0Var4, null, this.i2, 0);
                                } else if (!muc.D(this.i2) || this.x2 || this.t0) {
                                    imageReceiver2.U(this.i2, ld0Var4, null, true, 1, false);
                                } else {
                                    ld0Var4.f(1);
                                    imageReceiver2.c0(null, null, ld0Var4, null, this.i2, 0);
                                }
                            } else {
                                TLRPC.Chat chat3 = this.j2;
                                if (chat3 != null) {
                                    if (chat3.monoforum) {
                                        lw4.o(i5, chat3, ld0Var4, imageReceiver2);
                                        ld0Var4.p = 1.0f;
                                    } else {
                                        ld0Var4.p(chat3);
                                        imageReceiver2.T(chat3, ld0Var4, null);
                                    }
                                }
                            }
                        } else {
                            ld0Var4.o(ug7Var.c1());
                            imageReceiver2.T(this.i1.c1(), ld0Var4, null);
                        }
                    }
                    boolean z18 = z6;
                    if (z && (((i8 = i4) != this.V0 || z15 != this.W0) && (!this.Q0 || System.currentTimeMillis() - this.E4 > 100))) {
                        valueAnimator = this.W3;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        float[] fArr = new float[i7];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                        this.W3 = ofFloat;
                        ofFloat.addUpdateListener(new ok3(this, (byte) 0));
                        this.W3.addListener(new rk3(this, (byte) 0));
                        if ((i8 != 0 || this.W0) && (this.W0 || !z15)) {
                            this.W3.setDuration(220L);
                            this.W3.setInterpolator(new OvershootInterpolator());
                        } else {
                            int i40 = this.V0;
                            ValueAnimator valueAnimator2 = this.W3;
                            if (i40 == 0) {
                                valueAnimator2.setDuration(150L);
                                this.W3.setInterpolator(i83.f);
                            } else {
                                valueAnimator2.setDuration(430L);
                                this.W3.setInterpolator(i83.f);
                            }
                        }
                        if (this.J3 || !this.O3 || this.a4 == null) {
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
                                        spannableStringBuilder.setSpan(new b23((byte) 1), i41, i42, 0);
                                        str = format2;
                                        spannableStringBuilder2.setSpan(new b23((byte) 1), i41, i42, 0);
                                    } else {
                                        str = format2;
                                        spannableStringBuilder3.setSpan(new b23((byte) 1), i41, i41 + 1, 0);
                                    }
                                    i41++;
                                    format2 = str;
                                }
                                i9 = i8;
                                int max = Math.max(cm.M(8.0f), (int) Math.ceil(j6c.J0.measureText(format)));
                                TextPaint textPaint = j6c.J0;
                                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                                this.b4 = new StaticLayout(spannableStringBuilder, textPaint, max, alignment, 1.0f, 0.0f, false);
                                this.c4 = new StaticLayout(spannableStringBuilder3, j6c.J0, max, alignment, 1.0f, 0.0f, false);
                                this.d4 = new StaticLayout(spannableStringBuilder2, j6c.J0, max, alignment, 1.0f, 0.0f, false);
                            } else {
                                i9 = i8;
                                this.b4 = this.a4;
                            }
                        }
                        this.S3 = this.R3;
                        this.T3 = this.Q3;
                        this.U3 = this.V0 <= i9;
                        this.W3.start();
                    }
                    this.V3.a(this.Z0 == 0, z);
                    boolean z19 = this.Y0 == 0;
                    if (z || z19 == z14) {
                        f = 0.0f;
                    } else {
                        ValueAnimator valueAnimator3 = this.X3;
                        if (valueAnimator3 != null) {
                            valueAnimator3.cancel();
                        }
                        f = 0.0f;
                        this.Z3 = 0.0f;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.X3 = ofFloat2;
                        ofFloat2.addUpdateListener(new ok3(this, (byte) 1));
                        this.X3.addListener(new rk3(this, (byte) 1));
                        ValueAnimator valueAnimator4 = this.X3;
                        if (z19) {
                            valueAnimator4.setDuration(220L);
                            this.X3.setInterpolator(new OvershootInterpolator());
                        } else {
                            valueAnimator4.setDuration(150L);
                            this.X3.setInterpolator(i83.f);
                        }
                        this.X3.start();
                    }
                    z9 = V() && (chat = this.j2) != null && chat.monoforum;
                    this.y = z9;
                    if (!z9) {
                        M = 1;
                    } else if (this.H) {
                        M = cm.M(12.0f);
                    } else {
                        TLRPC.Chat chat4 = this.j2;
                        M = ((chat4 == null || !chat4.forum || this.M0 != 0 || this.R) && (this.u0 || (user = this.i2) == null || !user.self || !ep7.s1(i5).V3)) ? cm.M(28.0f) : cm.M(16.0f);
                    }
                    imageReceiver2.p0(M);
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
            this.i2 = null;
            this.j2 = null;
            this.k2 = null;
            if (this.N0 != 0) {
            }
            i6 = this.M0;
            if (i6 == 0) {
            }
            if (j != 0) {
            }
            this.H = this.R0 && dg2.Y(this.j2) && this.Q0;
            if (this.M0 == 0) {
            }
            boolean z182 = z6;
            if (z) {
                valueAnimator = this.W3;
                if (valueAnimator != null) {
                }
                float[] fArr2 = new float[i7];
                // fill-array-data instruction
                fArr2[0] = 0.0f;
                fArr2[1] = 1.0f;
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(fArr2);
                this.W3 = ofFloat3;
                ofFloat3.addUpdateListener(new ok3(this, (byte) 0));
                this.W3.addListener(new rk3(this, (byte) 0));
                if (i8 != 0) {
                }
                this.W3.setDuration(220L);
                this.W3.setInterpolator(new OvershootInterpolator());
                if (this.J3) {
                }
                i9 = i8;
                this.S3 = this.R3;
                this.T3 = this.Q3;
                this.U3 = this.V0 <= i9;
                this.W3.start();
            }
            this.V3.a(this.Z0 == 0, z);
            if (this.Y0 == 0) {
            }
            if (z) {
            }
            f = 0.0f;
            if (V()) {
            }
            this.y = z9;
            if (!z9) {
            }
            imageReceiver2.p0(M);
            z13 = z182;
        }
        if (!this.S && (getMeasuredWidth() != 0 || getMeasuredHeight() != 0)) {
            z8 = true;
        }
        if (!z13) {
            int i43 = this.x0.y;
            mob.r(ep7.s1(i5).O1(), getDialogId());
        }
        if (!z) {
            this.f1 = (this.c1 || this.e1) ? 1.0f : f;
            ValueAnimator valueAnimator5 = this.W3;
            if (valueAnimator5 != null) {
                valueAnimator5.cancel();
            }
        }
        invalidate();
        if (W() != z3) {
            z7 = true;
        }
        if (z8) {
            if (this.z3) {
                x();
            } else {
                this.D0 = true;
            }
        }
        j0(z);
        return z7;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ed, code lost:
    
        if (bw3.q(r33.I0).c(1, r4.size) == false) goto L44;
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
    public final void i0() {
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
        ug7 ug7Var = this.i1;
        if (ug7Var != null) {
            String E1 = ep7.s1(ug7Var.K1).E1(this.i1.k.restriction_reason);
            ug7 ug7Var2 = this.i1;
            TLRPC.PhotoSize photoSize4 = null;
            int i3 = 3;
            boolean z3 = false;
            if (ug7Var2 != null && (message = ug7Var2.k) != null) {
                TLRPC.MessageMedia messageMedia = message.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
                    this.U1 = 0;
                    this.V1 = false;
                    TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) messageMedia;
                    int i4 = 0;
                    int i5 = 0;
                    while (i4 < tL_messageMediaPaidMedia.extended_media.size() && this.U1 < i3) {
                        TLRPC.MessageExtendedMedia messageExtendedMedia = tL_messageMediaPaidMedia.extended_media.get(i4);
                        boolean z4 = messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview;
                        boolean[] zArr = this.a2;
                        boolean[] zArr2 = this.Z1;
                        ImageReceiver[] imageReceiverArr = this.Y1;
                        if (z4) {
                            i = i5 + 1;
                            TLRPC.PhotoSize photoSize5 = ((TLRPC.TL_messageExtendedMediaPreview) messageExtendedMedia).thumb;
                            if (i5 < i3 && photoSize5 != null) {
                                this.V1 = z3;
                                int i6 = this.U1;
                                if (i6 < i3) {
                                    this.U1 = i6 + 1;
                                    zArr2[i5] = z3;
                                    zArr[i5] = true;
                                    imageReceiverArr[i5].Y(qy5.f(photoSize5, this.i1.k), "2_2_b", null, null, null, 0L, null, this.i1, 0);
                                    imageReceiverArr[i5].p0(cm.M(2.0f));
                                    this.b0 = z3;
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
                                boolean P4 = ug7.P4(messageMedia2.document);
                                ?? r82 = messageMedia2.document;
                                z = P4;
                                r14 = r82.thumbs;
                                photoSize = r82;
                                S = kj4.S(r14);
                                if (S == null) {
                                    S = kj4.x(r14, 40, z3, photoSize4, z3);
                                }
                                photoSize2 = S;
                                x = kj4.x(r14, cm.a1(z3), z3, photoSize4, true);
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
                                    this.V1 = (this.V1 || z) ? true : z2;
                                    int i7 = this.U1;
                                    if (i7 < 3) {
                                        this.U1 = i7 + 1;
                                        zArr2[i2] = z;
                                        zArr[i2] = z2;
                                        imageReceiverArr[i2].Y(qy5.f(x, photoSize), "20_20", qy5.f(photoSize2, photoSize), "20_20", null, (long) ((z || x == null) ? z2 : x.size), null, this.i1, 0);
                                        imageReceiverArr[i2].p0(cm.M(2.0f));
                                        this.b0 = z2;
                                    }
                                }
                            } else {
                                TLRPC.PhotoSize photoSize6 = photoSize4;
                                r14 = photoSize6;
                                photoSize3 = photoSize6;
                            }
                            z = z3;
                            photoSize = photoSize3;
                            S = kj4.S(r14);
                            if (S == null) {
                            }
                            photoSize2 = S;
                            x = kj4.x(r14, cm.a1(z3), z3, photoSize4, true);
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
            ArrayList arrayList = this.j1;
            if (arrayList != null && arrayList.size() > 1 && TextUtils.isEmpty(E1) && this.M0 == 0 && this.k2 == null) {
                this.U1 = 0;
                this.V1 = false;
                Collections.sort(this.j1, Comparator$-CC.comparingInt(new in((byte) 3)));
                for (int i8 = 0; i8 < Math.min(3, this.j1.size()); i8++) {
                    ug7 ug7Var3 = (ug7) this.j1.get(i8);
                    if (ug7Var3 != null && !ug7Var3.t5() && (ug7.W3(ug7Var3.k) || ug7Var3.Q3() || ug7.Q4(ug7Var3.k) || ug7Var3.l4() || ug7Var3.C4())) {
                        String str = ug7Var3.e5() ? ug7Var3.k.media.webpage.type : null;
                        if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && (str == null || !str.startsWith("telegram_"))) {
                            f0(i8, ug7Var3);
                        }
                    }
                }
                return;
            }
            ug7 ug7Var4 = this.i1;
            if (ug7Var4 == null || this.M0 != 0) {
                return;
            }
            this.U1 = 0;
            this.V1 = false;
            if (ug7Var4.t5()) {
                return;
            }
            if (ug7.W3(this.i1.k) || this.i1.Q3() || ug7.Q4(this.i1.k) || this.i1.l4() || this.i1.C4()) {
                String str2 = this.i1.e5() ? this.i1.k.media.webpage.type : null;
                if ("app".equals(str2) || "profile".equals(str2) || "article".equals(str2)) {
                    return;
                }
                if (str2 == null || !str2.startsWith("telegram_")) {
                    f0(0, this.i1);
                }
            }
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        if (kub.A1) {
            return;
        }
        super.invalidate();
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        if (drawable == this.B1 || drawable == j6c.s1) {
            invalidate(drawable.getBounds());
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public final void j0(boolean z) {
        TL_account.RequirementToContact P2 = (this.c5 == null || this.i2 == null) ? null : ep7.s1(this.I0).P2(this.i2.id);
        boolean z2 = P2 instanceof TL_account.requirementToContactPremium;
        if (this.q2 == z2 && this.s2 == gl3.j(P2)) {
            return;
        }
        this.q2 = z2;
        this.s2 = gl3.j(P2);
        if (!z) {
            this.p2.f(this.q2, true);
            this.r2.f(this.s2 > 0, true);
        }
        invalidate();
    }

    public final void k0() {
        if (this.U1 > 0) {
            StaticLayout staticLayout = W() ? this.k3 : this.h3;
            int i = W() ? this.f3 : this.e3;
            if (staticLayout != null) {
                try {
                    CharSequence text = staticLayout.getText();
                    if (text instanceof Spanned) {
                        wk3[] wk3VarArr = (wk3[]) ((Spanned) text).getSpans(0, text.length(), wk3.class);
                        boolean[] zArr = this.X1;
                        if (wk3VarArr == null || wk3VarArr.length <= 0) {
                            for (int i2 = 0; i2 < 3; i2++) {
                                zArr[i2] = false;
                            }
                            return;
                        }
                        int spanStart = ((Spanned) text).getSpanStart(wk3VarArr[0]);
                        if (spanStart < 0) {
                            spanStart = 0;
                        }
                        int ceil = (int) Math.ceil(Math.min(staticLayout.getPrimaryHorizontal(spanStart), staticLayout.getPrimaryHorizontal(spanStart + 1)));
                        if (ceil != 0 && !this.A0 && !this.B0) {
                            ceil += cm.M(3.0f);
                        }
                        for (int i3 = 0; i3 < this.U1; i3++) {
                            this.Y1[i3].O0 = i + ceil + cm.M((this.O4 + 2) * i3);
                            zArr[i3] = true;
                        }
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b2.H();
        int i = 0;
        while (true) {
            ImageReceiver[] imageReceiverArr = this.Y1;
            if (i >= imageReceiverArr.length) {
                break;
            }
            imageReceiverArr[i].H();
            i++;
        }
        a0();
        this.p3 = cn.update(0, this, this.p3, this.h3);
        this.q3 = cn.update(0, this, this.q3, this.v3);
        this.r3 = cn.update(0, this, this.r3, this.k3);
        this.s3 = cn.update(0, this, this.s3, this.C2);
        pm pmVar = this.q4;
        if (pmVar != null) {
            pmVar.a();
        }
        pm pmVar2 = this.r4;
        if (pmVar2 != null) {
            pmVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A1 = false;
        this.D1 = false;
        this.E1 = 0.0f;
        this.z3 = false;
        this.A3 = (getIsPinned() && this.B3) ? 1.0f : 0.0f;
        this.b2.J();
        int i = 0;
        while (true) {
            ImageReceiver[] imageReceiverArr = this.Y1;
            if (i >= imageReceiverArr.length) {
                break;
            }
            imageReceiverArr[i].J();
            i++;
        }
        bi9 bi9Var = this.B1;
        if (bi9Var != null) {
            bi9Var.stop();
            this.B1.P(true, 0.0f);
            this.B1.setCallback(null);
            this.B1 = null;
            this.C1 = false;
        }
        jp3 jp3Var = this.v4;
        if (jp3Var != null) {
            jp3Var.d.remove(Long.valueOf(this.K0));
        }
        pm pmVar = this.q4;
        if (pmVar != null) {
            pmVar.b();
        }
        pm pmVar2 = this.r4;
        if (pmVar2 != null) {
            pmVar2.b();
        }
        cn.release(this, this.p3);
        cn.release(this, this.q3);
        cn.release(this, this.r3);
        cn.release(this, this.s3);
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
        bi9 bi9Var;
        String str;
        bi9 bi9Var2;
        int i2;
        int i3;
        float f2;
        int i4;
        f6c f6cVar;
        boolean z2;
        wb wbVar;
        sk3 sk3Var;
        String str2;
        float f3;
        int i5;
        String str3;
        float f4;
        sk3 sk3Var2;
        float f5;
        sk3 sk3Var3;
        String str4;
        int ceil;
        int i6;
        StaticLayout staticLayout;
        float f6;
        boolean z3;
        bi9 bi9Var3;
        float f7;
        float f8;
        f6c f6cVar2;
        float f9;
        yk3 yk3Var;
        int i7;
        f6c f6cVar3;
        sk3 sk3Var4;
        wb wbVar2;
        ?? r12;
        float f10;
        int i8;
        boolean z4;
        int i9;
        boolean z5;
        ImageReceiver imageReceiver;
        boolean z6;
        qk3 qk3Var;
        yk3 yk3Var2;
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
        tm0 tm0Var;
        TLRPC.TL_forumTopic tL_forumTopic2;
        fe9 fe9Var;
        vk3 vk3Var;
        float f13;
        float f14;
        int i11;
        int i12;
        float f15;
        int i13;
        boolean z10;
        vk3 vk3Var2;
        int i14;
        RectF rectF;
        f6c f6cVar4;
        vk3 vk3Var3;
        float f16;
        boolean z11;
        byte b;
        yk3 yk3Var3;
        boolean z12;
        float f17;
        zjd zjdVar;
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
        ujb s0;
        float z17;
        int i18;
        tk3 tk3Var;
        bp3 bp3Var;
        tn3 tn3Var;
        TLRPC.TL_forumTopic tL_forumTopic3;
        fe9 fe9Var2;
        TLRPC.TL_forumTopic tL_forumTopic4;
        Canvas canvas3 = canvas;
        if ((this.K0 == 0 && this.J0 == null) || !this.C0) {
            return;
        }
        boolean z18 = this.f;
        wb wbVar3 = this.p4;
        if (z18 && ((this.M0 != 0 || (this.S && (tL_forumTopic4 = this.Q) != null && tL_forumTopic4.id == 1)) && (fe9Var2 = this.h2) != null && fe9Var2.C == 0.0f && this.z1 == 0.0f)) {
            canvas3.save();
            canvas3.translate(0.0f, (-this.H3) - this.h);
            canvas3.clipRect(0.0f, (1.0f - this.h2.J) * getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
            this.h2.c(canvas3, false);
            canvas3.restore();
            wbVar3.setVisibility(4);
            return;
        }
        boolean z19 = z18 && (this.M0 != 0 || (this.S && (tL_forumTopic3 = this.Q) != null && tL_forumTopic3.id == 1)) && this.h2 != null && this.z1 == 0.0f && (bp3Var = this.G4) != null && bp3Var.F3() && ((tn3Var = bp3Var.K3) == null || !tn3Var.c());
        fe9 fe9Var3 = this.h2;
        float f20 = fe9Var3 != null ? fe9Var3.J : 1.0f;
        if (z19) {
            canvas3.save();
            canvas3.clipRect(0.0f, (1.0f - f20) * getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        }
        if (this.w1 != 0.0f && Build.VERSION.SDK_INT != 24) {
            canvas3.save();
            canvas3.clipRect(0.0f, this.x1 * this.w1, getMeasuredWidth(), getMeasuredHeight() - ((int) (this.y1 * this.w1)));
        }
        float f21 = this.z1;
        sk3 sk3Var5 = this.g2;
        f6c f6cVar5 = this.M4;
        if (f21 == 0.0f && this.r1 == 0.0f) {
            bi9 bi9Var4 = this.B1;
            if (bi9Var4 != null) {
                bi9Var4.stop();
                this.B1.P(true, 0.0f);
                this.B1.setCallback(null);
                this.B1 = null;
                this.C1 = false;
            }
            f = 1.0f;
            f6cVar = f6cVar5;
            z2 = z18;
            wbVar = wbVar3;
            f6 = 2.0f;
            sk3Var3 = sk3Var5;
        } else {
            canvas3.save();
            canvas3.translate(0.0f, -this.H3);
            if (this.O1) {
                u0 = j6c.u0(this.P1, f6cVar5);
                u02 = j6c.u0(this.Q1, f6cVar5);
                String str5 = this.R1;
                f = 1.0f;
                i = this.S1;
                L0 = on6.M0(i, str5);
                z = false;
                bi9Var = this.T1;
                this.B1 = bi9Var;
            } else {
                f = 1.0f;
                z = false;
                if (this.M0 != 0) {
                    if (this.p1) {
                        u0 = j6c.u0(j6c.X8, f6cVar5);
                        u02 = j6c.u0(j6c.W8, f6cVar5);
                        i = 2131743405;
                        L0 = on6.L0(2131743405);
                        bi9Var = j6c.w1;
                        this.B1 = bi9Var;
                    } else {
                        u0 = j6c.u0(j6c.W8, f6cVar5);
                        u02 = j6c.u0(j6c.X8, f6cVar5);
                        i = 2131749001;
                        L0 = on6.L0(2131749001);
                        bi9Var = j6c.v1;
                        this.B1 = bi9Var;
                    }
                } else if (this.S2) {
                    u0 = j6c.u0(j6c.W8, f6cVar5);
                    u02 = j6c.u0(j6c.X8, f6cVar5);
                    i = 2131746205;
                    L0 = on6.L0(2131746205);
                    bi9Var = j6c.x1;
                    this.B1 = bi9Var;
                } else if (this.n1 == 0) {
                    u0 = j6c.u0(j6c.W8, f6cVar5);
                    u02 = j6c.u0(j6c.X8, f6cVar5);
                    if (dg2.Y(this.j2)) {
                        String L02 = on6.L0(2131743824);
                        u0 = j6c.u0(j6c.S5, f6cVar5);
                        bi9 bi9Var5 = j6c.I1;
                        this.B1 = bi9Var5;
                        str = L02;
                        bi9Var2 = bi9Var5;
                        i2 = 2131743824;
                        i3 = u0;
                        if (this.w || (bi9Var3 = this.r) == null) {
                            this.r = bi9Var2;
                            this.s = i2;
                        } else {
                            this.B1 = bi9Var3;
                            i2 = this.s;
                        }
                        if (!this.C1 && Math.abs(this.z1) > cm.M(43.0f)) {
                            this.C1 = true;
                            this.B1.P(true, 0.0f);
                            this.B1.setCallback(this);
                            this.B1.start();
                        }
                        float measuredWidth = getMeasuredWidth() + this.z1;
                        if (this.E1 >= f) {
                            j6c.s0.setColor(u0);
                            f6cVar = f6cVar5;
                            z2 = z18;
                            wbVar = wbVar3;
                            sk3Var = sk3Var5;
                            str2 = "Arrow";
                            f2 = 0.0f;
                            f3 = measuredWidth;
                            i4 = i2;
                            canvas3.drawRect(measuredWidth - cm.M(8.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight(), j6c.s0);
                            if (this.E1 == 0.0f) {
                                if (j6c.y1) {
                                    j6c.t1.M(j6c.E0(j6c.W8), str2);
                                    j6c.y1 = z;
                                }
                                if (j6c.z1) {
                                    bi9 bi9Var6 = j6c.x1;
                                    bi9Var6.d0 = true;
                                    int i19 = j6c.W8;
                                    bi9Var6.M(j6c.E0(i19), "Line 1");
                                    j6c.x1.M(j6c.E0(i19), "Line 2");
                                    j6c.x1.M(j6c.E0(i19), "Line 3");
                                    j6c.x1.j();
                                    j6c.z1 = z;
                                }
                            }
                        } else {
                            f2 = 0.0f;
                            i4 = i2;
                            f6cVar = f6cVar5;
                            z2 = z18;
                            wbVar = wbVar3;
                            sk3Var = sk3Var5;
                            str2 = "Arrow";
                            f3 = measuredWidth;
                        }
                        int measuredWidth2 = (getMeasuredWidth() - cm.M(43.0f)) - (this.B1.getIntrinsicWidth() / 2);
                        int E = wz8.E(52.0f, getMeasuredHeight(), 2);
                        int intrinsicWidth = (this.B1.getIntrinsicWidth() / 2) + measuredWidth2;
                        int intrinsicHeight = (this.B1.getIntrinsicHeight() / 2) + E;
                        if (this.E1 <= f2) {
                            canvas3.save();
                            i5 = i4;
                            str3 = str;
                            f4 = f3;
                            canvas3.clipRect(f3 - cm.M(8.0f), f2, getMeasuredWidth(), getMeasuredHeight());
                            j6c.s0.setColor(i3);
                            sk3Var2 = sk3Var;
                            canvas3.drawCircle(intrinsicWidth, intrinsicHeight, cm.G.getInterpolation(this.E1) * ((float) Math.sqrt(((intrinsicHeight - getMeasuredHeight()) * (intrinsicHeight - getMeasuredHeight())) + (intrinsicWidth * intrinsicWidth))), j6c.s0);
                            canvas3.restore();
                            if (j6c.y1) {
                                z3 = true;
                            } else {
                                j6c.t1.M(j6c.E0(j6c.X8), str2);
                                z3 = true;
                                j6c.y1 = true;
                            }
                            if (!j6c.z1) {
                                bi9 bi9Var7 = j6c.x1;
                                bi9Var7.d0 = z3;
                                int i20 = j6c.X8;
                                bi9Var7.M(j6c.E0(i20), "Line 1");
                                j6c.x1.M(j6c.E0(i20), "Line 2");
                                j6c.x1.M(j6c.E0(i20), "Line 3");
                                j6c.x1.j();
                                j6c.z1 = true;
                            }
                        } else {
                            i5 = i4;
                            str3 = str;
                            f4 = f3;
                            sk3Var2 = sk3Var;
                        }
                        canvas3.save();
                        canvas3.translate(measuredWidth2, E);
                        f5 = this.F1;
                        if (f5 != 0.0f || f5 == f) {
                            sk3Var3 = sk3Var2;
                        } else {
                            sk3Var3 = sk3Var2;
                            float interpolation = sk3Var3.getInterpolation(f5) + f;
                            canvas3.scale(interpolation, interpolation, this.B1.getIntrinsicWidth() / 2, this.B1.getIntrinsicHeight() / 2);
                        }
                        boolean z20 = z;
                        ch0.r(z20 ? 1 : 0, z20 ? 1 : 0, this.B1);
                        this.B1.draw(canvas3);
                        canvas3.restore();
                        canvas3.clipRect(f4, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        str4 = str3;
                        ceil = (int) Math.ceil(j6c.J0.measureText(str4));
                        i6 = i5;
                        if (this.I4 == i6 || this.J4 != getMeasuredWidth()) {
                            this.I4 = i6;
                            this.J4 = getMeasuredWidth();
                            TextPaint textPaint = j6c.K0;
                            int min = Math.min(cm.M(80.0f), ceil);
                            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                            staticLayout = new StaticLayout(str4, textPaint, min, alignment, 1.0f, 0.0f, false);
                            this.H4 = staticLayout;
                            if (staticLayout.getLineCount() > 1) {
                                this.H4 = new StaticLayout(str4, j6c.L0, Math.min(cm.M(82.0f), ceil), alignment, 1.0f, 0.0f, false);
                            }
                        }
                        if (this.H4 == null) {
                            canvas3.save();
                            f6 = 2.0f;
                            canvas3.translate((getMeasuredWidth() - cm.M(43.0f)) - (this.H4.getWidth() / 2.0f), cm.M(36.0f) + E + (this.H4.getLineCount() > 1 ? -cm.M(4.0f) : 0.0f));
                            this.H4.draw(canvas3);
                            canvas3.restore();
                        } else {
                            f6 = 2.0f;
                        }
                        canvas3.restore();
                    } else {
                        int i21 = this.I0;
                        if (hwa.m(i21) == 3) {
                            if (this.c1) {
                                i = 2131743823;
                                L0 = on6.L0(2131743823);
                                bi9Var = j6c.G1;
                                this.B1 = bi9Var;
                            } else {
                                i = 2131743841;
                                L0 = on6.L0(2131743841);
                                bi9Var = j6c.F1;
                                this.B1 = bi9Var;
                            }
                        } else if (hwa.m(i21) == 4) {
                            i = 2131743844;
                            L0 = on6.L0(2131743844);
                            u0 = j6c.u0(j6c.S5, f6cVar5);
                            bi9Var = j6c.H1;
                            this.B1 = bi9Var;
                        } else if (hwa.m(i21) == 1) {
                            if (this.V0 > 0 || this.W0) {
                                i = 2131743843;
                                L0 = on6.L0(2131743843);
                                bi9Var = j6c.J1;
                                this.B1 = bi9Var;
                            } else {
                                i = 2131743842;
                                L0 = on6.L0(2131743842);
                                bi9Var = j6c.K1;
                                this.B1 = bi9Var;
                            }
                        } else if (hwa.m(i21) != 0) {
                            i = 2131754157;
                            L0 = on6.L0(2131754157);
                            bi9Var = j6c.t1;
                            this.B1 = bi9Var;
                        } else if (getIsPinned()) {
                            i = 2131743822;
                            L0 = on6.L0(2131743822);
                            bi9Var = j6c.M1;
                            this.B1 = bi9Var;
                        } else {
                            i = 2131743840;
                            L0 = on6.L0(2131743840);
                            bi9Var = j6c.L1;
                            this.B1 = bi9Var;
                        }
                    }
                } else {
                    u0 = j6c.u0(j6c.X8, f6cVar5);
                    u02 = j6c.u0(j6c.W8, f6cVar5);
                    i = 2131743437;
                    L0 = on6.L0(2131743437);
                    bi9Var = j6c.u1;
                    this.B1 = bi9Var;
                }
            }
            int i22 = i;
            i3 = u02;
            i2 = i22;
            bi9 bi9Var8 = bi9Var;
            str = L0;
            bi9Var2 = bi9Var8;
            if (this.w) {
            }
            this.r = bi9Var2;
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
            int measuredWidth22 = (getMeasuredWidth() - cm.M(43.0f)) - (this.B1.getIntrinsicWidth() / 2);
            int E2 = wz8.E(52.0f, getMeasuredHeight(), 2);
            int intrinsicWidth2 = (this.B1.getIntrinsicWidth() / 2) + measuredWidth22;
            int intrinsicHeight2 = (this.B1.getIntrinsicHeight() / 2) + E2;
            if (this.E1 <= f2) {
            }
            canvas3.save();
            canvas3.translate(measuredWidth22, E2);
            f5 = this.F1;
            if (f5 != 0.0f) {
            }
            sk3Var3 = sk3Var2;
            boolean z202 = z;
            ch0.r(z202 ? 1 : 0, z202 ? 1 : 0, this.B1);
            this.B1.draw(canvas3);
            canvas3.restore();
            canvas3.clipRect(f4, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            str4 = str3;
            ceil = (int) Math.ceil(j6c.J0.measureText(str4));
            i6 = i5;
            if (this.I4 == i6) {
            }
            this.I4 = i6;
            this.J4 = getMeasuredWidth();
            TextPaint textPaint2 = j6c.K0;
            int min2 = Math.min(cm.M(80.0f), ceil);
            Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
            staticLayout = new StaticLayout(str4, textPaint2, min2, alignment2, 1.0f, 0.0f, false);
            this.H4 = staticLayout;
            if (staticLayout.getLineCount() > 1) {
            }
            if (this.H4 == null) {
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
        float M2 = cm.M(8.0f) * this.r1;
        boolean z21 = this.t4;
        RectF rectF2 = this.u4;
        if (z21) {
            f8 = 0.0f;
            rectF2.set(0.0f, 0.0f, getMeasuredWidth(), cm.X1(this.l0, getMeasuredHeight(), getCollapsedHeight()));
            rectF2.offset(0.0f, (-this.H3) + this.F0);
            canvas3.drawRoundRect(rectF2, M2, M2, j6c.r0);
        } else {
            f8 = 0.0f;
        }
        canvas3.save();
        canvas3.translate(f8, (-this.h) * this.l0);
        if (this.M0 == 0 || (hwa.m1 && this.G1 == f8)) {
            f6cVar2 = f6cVar;
            if (getIsPinned() || this.C3) {
                j6c.s0.setColor(j6c.u0(j6c.m9, f6cVar2));
                j6c.s0.setAlpha((int) ((1.0f - this.l0) * r3.getAlpha()));
            }
        } else {
            f6cVar2 = f6cVar;
            float f22 = f;
            j6c.s0.setColor(cm.T0(this.G1, f22, 0, j6c.u0(j6c.m9, f6cVar2)));
            j6c.s0.setAlpha((int) ((f22 - this.l0) * r3.getAlpha()));
        }
        canvas3.restore();
        vk3 vk3Var4 = this.L4;
        vk3Var4.b();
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
                if (hwa.o() >= 2) {
                    vk3Var = vk3Var4;
                    f14 = 1.0f;
                    f13 = f6;
                    i12 = -1;
                    i23 = canvas3.saveLayerAlpha(le9.e(1.0f, i24, cm.M(8.0f), cm.M(n2a.getRightPaddingSize() + 1)), 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) ((1.0f - this.l0) * 255.0f), 31);
                    i11 = 1;
                } else {
                    vk3Var = vk3Var4;
                    f13 = f6;
                    i12 = -1;
                    f14 = 1.0f;
                    int save = canvas3.save();
                    i11 = 1;
                    canvas3.clipRect(le9.e(1.0f, i24, cm.M(8.0f), cm.M(n2a.getRightPaddingSize() + 1)), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    i23 = save;
                }
                canvas3.translate((-(getMeasuredWidth() - cm.M(74.0f))) * 0.7f * this.l0, 0.0f);
                f7 += (-(getMeasuredWidth() - cm.M(74.0f))) * 0.7f * this.l0;
            } else {
                vk3Var = vk3Var4;
                f13 = f6;
                f14 = 1.0f;
                i11 = 1;
                i12 = -1;
            }
            float f24 = f7;
            if (this.z1 != 0.0f || this.r1 != 0.0f) {
                canvas3.save();
                j6c.s0.setColor(j6c.u0(j6c.X5, f6cVar2));
                rectF2.set(getMeasuredWidth() - cm.M(64.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rectF2.offset(0.0f, -this.H3);
                canvas3.drawRoundRect(rectF2, M2, M2, j6c.s0);
                if (this.t4) {
                    canvas3.drawRoundRect(rectF2, M2, M2, j6c.r0);
                }
                if (this.M0 != 0 && (!hwa.m1 || this.G1 != 0.0f)) {
                    j6c.s0.setColor(cm.T0(this.G1, f14, 0, j6c.u0(j6c.m9, f6cVar2)));
                    j6c.s0.setAlpha((int) ((f14 - this.l0) * r0.getAlpha()));
                } else if (getIsPinned() || this.C3) {
                    j6c.s0.setColor(j6c.u0(j6c.m9, f6cVar2));
                    j6c.s0.setAlpha((int) ((f14 - this.l0) * r0.getAlpha()));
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
            if (this.J2) {
                ch0.r(this.M2, this.N2, j6c.X0);
                j6c.X0.draw(canvas3);
            }
            boolean z22 = this.u2;
            int M3 = cm.M((z22 || hwa.l1) ? 10.0f : 14.0f);
            if (((!z22 && !hwa.l1) || W()) && R()) {
                M3 -= cm.M(W() ? 8.0f : 9.0f);
            }
            if (this.C2 != null) {
                if (!this.G2 || this.D2) {
                    f15 = 24.0f;
                    i13 = i23;
                } else {
                    if (this.F2 && this.H2 == null) {
                        Paint paint = new Paint();
                        this.H2 = paint;
                        paint.setShader(new LinearGradient(0.0f, 0.0f, cm.M(24.0f), 0.0f, new int[]{i12, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        this.H2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    } else if (this.I2 == null) {
                        Paint paint2 = new Paint();
                        this.I2 = paint2;
                        paint2.setShader(new LinearGradient(0.0f, 0.0f, cm.M(24.0f), 0.0f, new int[]{0, i12}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        this.I2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    f15 = 24.0f;
                    i13 = i23;
                    canvas3.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), v18.d4, 31);
                    int i25 = this.A2;
                    canvas3.clipRect(i25, 0, this.B2 + i25, getMeasuredHeight());
                }
                if (this.M0 != 0) {
                    TextPaint textPaint3 = j6c.y0[this.H0 ? 1 : 0];
                    int u03 = j6c.u0(j6c.S8, f6cVar2);
                    textPaint3.linkColor = u03;
                    textPaint3.setColor(u03);
                } else if (this.k2 != null || ((tk3Var = this.J0) != null && tk3Var.g == 2)) {
                    TextPaint textPaint4 = j6c.y0[this.H0 ? 1 : 0];
                    int u04 = j6c.u0(j6c.T8, f6cVar2);
                    textPaint4.linkColor = u04;
                    textPaint4.setColor(u04);
                } else {
                    TextPaint textPaint5 = j6c.y0[this.H0 ? 1 : 0];
                    int u05 = j6c.u0(j6c.R8, f6cVar2);
                    textPaint5.linkColor = u05;
                    textPaint5.setColor(u05);
                }
                canvas3.save();
                canvas3.translate(this.A2 + this.E2, M3);
                this.C2.draw(canvas3);
                StaticLayout staticLayout4 = this.C2;
                z10 = z22;
                vk3Var2 = vk3Var;
                i14 = i11;
                cn.drawAnimatedEmojis(canvas3, staticLayout4, this.s3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, P(0, staticLayout4.getPaint().getColor()));
                canvas3.restore();
                if (this.G2 && !this.D2) {
                    canvas3.save();
                    boolean z23 = this.F2;
                    int i26 = this.A2;
                    if (z23) {
                        canvas3.translate(i26, 0.0f);
                        canvas3.drawRect(0.0f, 0.0f, cm.M(f15), getMeasuredHeight(), this.H2);
                    } else {
                        canvas3.translate((i26 + this.B2) - cm.M(f15), 0.0f);
                        canvas3.drawRect(0.0f, 0.0f, cm.M(f15), getMeasuredHeight(), this.I2);
                    }
                    canvas3.restore();
                    canvas3.restore();
                }
            } else {
                f15 = 24.0f;
                i13 = i23;
                z10 = z22;
                vk3Var2 = vk3Var;
                i14 = i11;
            }
            if (this.Q2 != null && this.M0 == 0) {
                canvas3.save();
                canvas3.translate(this.O2, this.P2);
                TextPaint timeTextPaint = getTimeTextPaint();
                if (getIsPinned()) {
                    canvas3.translate(cm.M(20.0f), 0.0f);
                    float height = (this.Q2.getHeight() / f13) - cm.M(8.5f);
                    float f29 = -cm.M(20.0f);
                    float M4 = cm.M(6.0f) + this.Q2.getWidth();
                    Drawable drawable = (!this.J3 || T()) ? j6c.i1 : j6c.j1;
                    int M5 = (int) (((cm.M(17.0f) - drawable.getIntrinsicHeight()) / f13) + height);
                    int M6 = cm.M(4.0f) + ((int) f29);
                    drawable.setBounds(M6, M5, drawable.getIntrinsicWidth() + M6, drawable.getIntrinsicHeight() + M5);
                    int alpha = timeTextPaint.getAlpha();
                    timeTextPaint.setAlpha(27);
                    canvas3.drawRoundRect(f29, height, M4, height + cm.M(17.0f), cm.M(8.5f), cm.M(8.5f), timeTextPaint);
                    timeTextPaint.setAlpha(alpha);
                    drawable.draw(canvas3);
                }
                int color = this.Q2.getPaint().getColor();
                int color2 = (timeTextPaint != j6c.F0 || f6cVar2 == null) ? timeTextPaint.getColor() : j6c.u0(j6c.k9, f6cVar2);
                int i27 = color != color2 ? i14 : 0;
                if (i27 != 0) {
                    this.Q2.getPaint().setColor(color2);
                }
                this.Q2.draw(canvas3);
                if (i27 != 0) {
                    this.Q2.getPaint().setColor(color);
                }
                canvas3.restore();
            }
            if (J()) {
                j6c.Y0.setBounds(this.R2, ((this.Q2.getHeight() - j6c.Y0.getIntrinsicHeight()) / 2) + this.P2, j6c.Y0.getIntrinsicWidth() + this.R2, j6c.Y0.getIntrinsicHeight() + ((this.Q2.getHeight() - j6c.Y0.getIntrinsicHeight()) / 2) + this.P2);
                j6c.Y0.draw(canvas3);
            }
            if (this.v3 != null && !W()) {
                if (this.M0 != 0) {
                    TextPaint textPaint6 = j6c.D0;
                    int u06 = j6c.u0(j6c.h9, f6cVar2);
                    textPaint6.linkColor = u06;
                    textPaint6.setColor(u06);
                } else if (this.o2 != null) {
                    TextPaint textPaint7 = j6c.D0;
                    int u07 = j6c.u0(j6c.d9, f6cVar2);
                    textPaint7.linkColor = u07;
                    textPaint7.setColor(u07);
                } else {
                    TextPaint textPaint8 = j6c.D0;
                    int u08 = j6c.u0(j6c.g9, f6cVar2);
                    textPaint8.linkColor = u08;
                    textPaint8.setColor(u08);
                }
                canvas3.save();
                canvas3.translate(this.u3, this.t3);
                try {
                    this.v3.draw(canvas3);
                    StaticLayout staticLayout5 = this.v3;
                    cn.drawAnimatedEmojis(canvas3, staticLayout5, this.q3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, P(i14, staticLayout5.getPaint().getColor()));
                } catch (Exception e) {
                    pj4.f(e);
                }
                canvas3.restore();
            }
            if (this.h3 != null) {
                if (this.M0 == 0) {
                    TextPaint textPaint9 = j6c.C0[this.H0 ? 1 : 0];
                    int u09 = j6c.u0(j6c.a9, f6cVar2);
                    textPaint9.linkColor = u09;
                    textPaint9.setColor(u09);
                } else if (this.j2 != null) {
                    TextPaint textPaint10 = j6c.C0[this.H0 ? 1 : 0];
                    int u010 = j6c.u0(j6c.f9, f6cVar2);
                    textPaint10.linkColor = u010;
                    textPaint10.setColor(u010);
                } else {
                    TextPaint textPaint11 = j6c.C0[this.H0 ? 1 : 0];
                    int u011 = j6c.u0(j6c.b9, f6cVar2);
                    textPaint11.linkColor = u011;
                    textPaint11.setColor(u011);
                }
                float M7 = cm.M(14.0f);
                vk3 vk3Var5 = vk3Var2;
                boolean z24 = vk3Var5.m;
                int i28 = this.d3;
                float f30 = vk3Var5.l;
                float f31 = z24 ? i28 - (f30 * M7) : i28 + (f30 * M7);
                if (((!z10 && !hwa.l1) || W()) && R()) {
                    f31 -= cm.M(W() ? 10.0f : 11.0f);
                }
                if (vk3Var5.l != 1.0f) {
                    canvas3.save();
                    canvas3.translate(this.e3, f31);
                    int alpha2 = this.h3.getPaint().getAlpha();
                    this.h3.getPaint().setAlpha((int) ((1.0f - vk3Var5.l) * alpha2));
                    ArrayList arrayList = this.m3;
                    if (arrayList.isEmpty()) {
                        f19 = M7;
                        rectF = rectF2;
                        f6cVar4 = f6cVar2;
                        sk3Var4 = sk3Var3;
                        vk3Var3 = vk3Var5;
                        i18 = alpha2;
                        f16 = 1.0f;
                        this.h3.draw(canvas3);
                        StaticLayout staticLayout6 = this.h3;
                        cn.drawAnimatedEmojis(canvas3, staticLayout6, this.p3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, P(2, staticLayout6.getPaint().getColor()));
                    } else {
                        try {
                            canvas3.save();
                            b7b.d(canvas3, arrayList);
                            this.h3.draw(canvas3);
                            try {
                                StaticLayout staticLayout7 = this.h3;
                                try {
                                    sk3Var4 = sk3Var3;
                                    i18 = alpha2;
                                    f19 = M7;
                                    f6cVar4 = f6cVar2;
                                    f16 = 1.0f;
                                    rectF = rectF2;
                                    vk3Var3 = vk3Var5;
                                } catch (Exception e2) {
                                    e = e2;
                                    f19 = M7;
                                    rectF = rectF2;
                                    f6cVar4 = f6cVar2;
                                    sk3Var4 = sk3Var3;
                                    vk3Var3 = vk3Var5;
                                    i18 = alpha2;
                                    f16 = 1.0f;
                                    pj4.f(e);
                                    this.h3.getPaint().setAlpha(i18);
                                    canvas3.restore();
                                    canvas3.save();
                                    boolean z25 = vk3Var3.m;
                                    int i29 = this.d3;
                                    float f32 = vk3Var3.l;
                                    if (!z25) {
                                    }
                                    if (!z10) {
                                        z16 -= cm.M(W() ? 10.0f : 11.0f);
                                        canvas3.translate(this.g3, z16);
                                        staticLayout3 = this.i3;
                                        if (staticLayout3 != null) {
                                            int alpha3 = staticLayout3.getPaint().getAlpha();
                                            this.i3.getPaint().setAlpha((int) (alpha3 * vk3Var3.l));
                                            this.i3.draw(canvas3);
                                            this.i3.getPaint().setAlpha(alpha3);
                                        }
                                        canvas3.restore();
                                        if (this.i3 != null) {
                                            canvas3.save();
                                            s0.b(lq2.o(j6c.t0(j6c.j9), (int) (Color.alpha(r4) * vk3Var3.l)));
                                            boolean z26 = vk3Var3.m;
                                            int i30 = this.d3;
                                            float f33 = vk3Var3.l;
                                            if (!z26) {
                                            }
                                            if (!z10) {
                                                z17 -= cm.M(W() ? 10.0f : 11.0f);
                                                if (i17 != 1) {
                                                }
                                                canvas3.translate(this.F4, z17 + (i17 == 1 ? cm.M(f16) : 0));
                                                s0.draw(canvas3);
                                                invalidate();
                                                canvas3.restore();
                                            }
                                            z17 -= cm.M(W() ? 10.0f : 11.0f);
                                            if (i17 != 1) {
                                            }
                                            canvas3.translate(this.F4, z17 + (i17 == 1 ? cm.M(f16) : 0));
                                            s0.draw(canvas3);
                                            invalidate();
                                            canvas3.restore();
                                        }
                                        if (this.k3 != null) {
                                        }
                                        if (this.M0 != 0) {
                                        }
                                        float f34 = 12.5f;
                                        if (yk3Var3.n4) {
                                        }
                                        f6cVar3 = f6cVar4;
                                        if (yk3Var3.e1) {
                                        }
                                        if (yk3Var3.m1 != 2) {
                                        }
                                        i7 = 17;
                                        if (yk3Var3.m4) {
                                        }
                                        z4 = z11 ? 1 : 0;
                                        if (!yk3Var3.B3) {
                                        }
                                        if (!on6.a0) {
                                        }
                                        j6c.W0.setAlpha((int) (yk3Var3.A3 * 255.0f));
                                        ch0.r(yk3Var3.G3, yk3Var3.F3, j6c.W0);
                                        j6c.W0.draw(canvas3);
                                        float f35 = yk3Var3.V3.e;
                                        if (yk3Var3.w3) {
                                        }
                                        yk3Var = yk3Var3;
                                        f10 = f16;
                                        if (yk3Var.K3) {
                                        }
                                        if (yk3Var.U1 > 0) {
                                        }
                                        zjdVar = yk3Var.w0;
                                        if (zjdVar != null) {
                                        }
                                        i15 = i13;
                                        r12 = z11;
                                        if (i15 != -1) {
                                        }
                                        z5 = yk3Var.e2;
                                        imageReceiver = yk3Var.b2;
                                        if (z5) {
                                        }
                                        z6 = yk3Var.x;
                                        qk3Var = yk3Var.x0;
                                        if (z6) {
                                        }
                                        if (yk3Var.e2) {
                                        }
                                        if (imageReceiver.U0) {
                                        }
                                        if (yk3Var.l0 > 0.0f) {
                                        }
                                        yk3Var2 = yk3Var;
                                        if (yk3Var2.F0 != 0.0f) {
                                        }
                                        if (yk3Var2.z1 != 0.0f) {
                                        }
                                        if (z2) {
                                        }
                                        if (yk3Var2.v2) {
                                        }
                                        f11 = 0.0f;
                                        i10 = 1;
                                        if (yk3Var2.w1 != f11) {
                                        }
                                        canvas2 = canvas;
                                        if (z19) {
                                        }
                                        z7 = yk3Var2.B3;
                                        if (!z7) {
                                        }
                                        float f36 = yk3Var2.A3;
                                        if (z7) {
                                        }
                                    }
                                    z16 -= cm.M(W() ? 10.0f : 11.0f);
                                    canvas3.translate(this.g3, z16);
                                    staticLayout3 = this.i3;
                                    if (staticLayout3 != null) {
                                    }
                                    canvas3.restore();
                                    if (this.i3 != null) {
                                    }
                                    if (this.k3 != null) {
                                    }
                                    if (this.M0 != 0) {
                                    }
                                    float f342 = 12.5f;
                                    if (yk3Var3.n4) {
                                    }
                                    f6cVar3 = f6cVar4;
                                    if (yk3Var3.e1) {
                                    }
                                    if (yk3Var3.m1 != 2) {
                                    }
                                    i7 = 17;
                                    if (yk3Var3.m4) {
                                    }
                                    z4 = z11 ? 1 : 0;
                                    if (!yk3Var3.B3) {
                                    }
                                    if (!on6.a0) {
                                    }
                                    j6c.W0.setAlpha((int) (yk3Var3.A3 * 255.0f));
                                    ch0.r(yk3Var3.G3, yk3Var3.F3, j6c.W0);
                                    j6c.W0.draw(canvas3);
                                    float f352 = yk3Var3.V3.e;
                                    if (yk3Var3.w3) {
                                    }
                                    yk3Var = yk3Var3;
                                    f10 = f16;
                                    if (yk3Var.K3) {
                                    }
                                    if (yk3Var.U1 > 0) {
                                    }
                                    zjdVar = yk3Var.w0;
                                    if (zjdVar != null) {
                                    }
                                    i15 = i13;
                                    r12 = z11;
                                    if (i15 != -1) {
                                    }
                                    z5 = yk3Var.e2;
                                    imageReceiver = yk3Var.b2;
                                    if (z5) {
                                    }
                                    z6 = yk3Var.x;
                                    qk3Var = yk3Var.x0;
                                    if (z6) {
                                    }
                                    if (yk3Var.e2) {
                                    }
                                    if (imageReceiver.U0) {
                                    }
                                    if (yk3Var.l0 > 0.0f) {
                                    }
                                    yk3Var2 = yk3Var;
                                    if (yk3Var2.F0 != 0.0f) {
                                    }
                                    if (yk3Var2.z1 != 0.0f) {
                                    }
                                    if (z2) {
                                    }
                                    if (yk3Var2.v2) {
                                    }
                                    f11 = 0.0f;
                                    i10 = 1;
                                    if (yk3Var2.w1 != f11) {
                                    }
                                    canvas2 = canvas;
                                    if (z19) {
                                    }
                                    z7 = yk3Var2.B3;
                                    if (!z7) {
                                    }
                                    float f362 = yk3Var2.A3;
                                    if (z7) {
                                    }
                                }
                                try {
                                    cn.drawAnimatedEmojis(canvas3, staticLayout7, this.p3, -0.075f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, P(2, staticLayout7.getPaint().getColor()));
                                    canvas3.restore();
                                    for (int i31 = 0; i31 < arrayList.size(); i31++) {
                                        b7b b7bVar = (b7b) arrayList.get(i31);
                                        b7bVar.h(this.h3.getPaint().getColor());
                                        b7bVar.draw(canvas3);
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    pj4.f(e);
                                    this.h3.getPaint().setAlpha(i18);
                                    canvas3.restore();
                                    canvas3.save();
                                    boolean z252 = vk3Var3.m;
                                    int i292 = this.d3;
                                    float f322 = vk3Var3.l;
                                    if (!z252) {
                                    }
                                    if (!z10) {
                                    }
                                    z16 -= cm.M(W() ? 10.0f : 11.0f);
                                    canvas3.translate(this.g3, z16);
                                    staticLayout3 = this.i3;
                                    if (staticLayout3 != null) {
                                    }
                                    canvas3.restore();
                                    if (this.i3 != null) {
                                    }
                                    if (this.k3 != null) {
                                    }
                                    if (this.M0 != 0) {
                                    }
                                    float f3422 = 12.5f;
                                    if (yk3Var3.n4) {
                                    }
                                    f6cVar3 = f6cVar4;
                                    if (yk3Var3.e1) {
                                    }
                                    if (yk3Var3.m1 != 2) {
                                    }
                                    i7 = 17;
                                    if (yk3Var3.m4) {
                                    }
                                    z4 = z11 ? 1 : 0;
                                    if (!yk3Var3.B3) {
                                    }
                                    if (!on6.a0) {
                                    }
                                    j6c.W0.setAlpha((int) (yk3Var3.A3 * 255.0f));
                                    ch0.r(yk3Var3.G3, yk3Var3.F3, j6c.W0);
                                    j6c.W0.draw(canvas3);
                                    float f3522 = yk3Var3.V3.e;
                                    if (yk3Var3.w3) {
                                    }
                                    yk3Var = yk3Var3;
                                    f10 = f16;
                                    if (yk3Var.K3) {
                                    }
                                    if (yk3Var.U1 > 0) {
                                    }
                                    zjdVar = yk3Var.w0;
                                    if (zjdVar != null) {
                                    }
                                    i15 = i13;
                                    r12 = z11;
                                    if (i15 != -1) {
                                    }
                                    z5 = yk3Var.e2;
                                    imageReceiver = yk3Var.b2;
                                    if (z5) {
                                    }
                                    z6 = yk3Var.x;
                                    qk3Var = yk3Var.x0;
                                    if (z6) {
                                    }
                                    if (yk3Var.e2) {
                                    }
                                    if (imageReceiver.U0) {
                                    }
                                    if (yk3Var.l0 > 0.0f) {
                                    }
                                    yk3Var2 = yk3Var;
                                    if (yk3Var2.F0 != 0.0f) {
                                    }
                                    if (yk3Var2.z1 != 0.0f) {
                                    }
                                    if (z2) {
                                    }
                                    if (yk3Var2.v2) {
                                    }
                                    f11 = 0.0f;
                                    i10 = 1;
                                    if (yk3Var2.w1 != f11) {
                                    }
                                    canvas2 = canvas;
                                    if (z19) {
                                    }
                                    z7 = yk3Var2.B3;
                                    if (!z7) {
                                    }
                                    float f3622 = yk3Var2.A3;
                                    if (z7) {
                                    }
                                }
                            } catch (Exception e4) {
                                e = e4;
                                f19 = M7;
                                rectF = rectF2;
                                f6cVar4 = f6cVar2;
                                sk3Var4 = sk3Var3;
                                vk3Var3 = vk3Var5;
                                i18 = alpha2;
                                f16 = 1.0f;
                                pj4.f(e);
                                this.h3.getPaint().setAlpha(i18);
                                canvas3.restore();
                                canvas3.save();
                                boolean z2522 = vk3Var3.m;
                                int i2922 = this.d3;
                                float f3222 = vk3Var3.l;
                                if (!z2522) {
                                }
                                if (!z10) {
                                }
                                z16 -= cm.M(W() ? 10.0f : 11.0f);
                                canvas3.translate(this.g3, z16);
                                staticLayout3 = this.i3;
                                if (staticLayout3 != null) {
                                }
                                canvas3.restore();
                                if (this.i3 != null) {
                                }
                                if (this.k3 != null) {
                                }
                                if (this.M0 != 0) {
                                }
                                float f34222 = 12.5f;
                                if (yk3Var3.n4) {
                                }
                                f6cVar3 = f6cVar4;
                                if (yk3Var3.e1) {
                                }
                                if (yk3Var3.m1 != 2) {
                                }
                                i7 = 17;
                                if (yk3Var3.m4) {
                                }
                                z4 = z11 ? 1 : 0;
                                if (!yk3Var3.B3) {
                                }
                                if (!on6.a0) {
                                }
                                j6c.W0.setAlpha((int) (yk3Var3.A3 * 255.0f));
                                ch0.r(yk3Var3.G3, yk3Var3.F3, j6c.W0);
                                j6c.W0.draw(canvas3);
                                float f35222 = yk3Var3.V3.e;
                                if (yk3Var3.w3) {
                                }
                                yk3Var = yk3Var3;
                                f10 = f16;
                                if (yk3Var.K3) {
                                }
                                if (yk3Var.U1 > 0) {
                                }
                                zjdVar = yk3Var.w0;
                                if (zjdVar != null) {
                                }
                                i15 = i13;
                                r12 = z11;
                                if (i15 != -1) {
                                }
                                z5 = yk3Var.e2;
                                imageReceiver = yk3Var.b2;
                                if (z5) {
                                }
                                z6 = yk3Var.x;
                                qk3Var = yk3Var.x0;
                                if (z6) {
                                }
                                if (yk3Var.e2) {
                                }
                                if (imageReceiver.U0) {
                                }
                                if (yk3Var.l0 > 0.0f) {
                                }
                                yk3Var2 = yk3Var;
                                if (yk3Var2.F0 != 0.0f) {
                                }
                                if (yk3Var2.z1 != 0.0f) {
                                }
                                if (z2) {
                                }
                                if (yk3Var2.v2) {
                                }
                                f11 = 0.0f;
                                i10 = 1;
                                if (yk3Var2.w1 != f11) {
                                }
                                canvas2 = canvas;
                                if (z19) {
                                }
                                z7 = yk3Var2.B3;
                                if (!z7) {
                                }
                                float f36222 = yk3Var2.A3;
                                if (z7) {
                                }
                            }
                        } catch (Exception e5) {
                            e = e5;
                            f19 = M7;
                        }
                    }
                    this.h3.getPaint().setAlpha(i18);
                    canvas3.restore();
                } else {
                    f19 = M7;
                    rectF = rectF2;
                    f6cVar4 = f6cVar2;
                    sk3Var4 = sk3Var3;
                    vk3Var3 = vk3Var5;
                    f16 = 1.0f;
                }
                canvas3.save();
                boolean z25222 = vk3Var3.m;
                int i29222 = this.d3;
                float f32222 = vk3Var3.l;
                z16 = !z25222 ? nk4.z(f16, f32222, f19, i29222) : le9.e(f16, f32222, f19, i29222);
                if (((!z10 && !hwa.l1) || W()) && R()) {
                    z16 -= cm.M(W() ? 10.0f : 11.0f);
                }
                canvas3.translate(this.g3, z16);
                staticLayout3 = this.i3;
                if (staticLayout3 != null && vk3Var3.l > 0.0f) {
                    int alpha32 = staticLayout3.getPaint().getAlpha();
                    this.i3.getPaint().setAlpha((int) (alpha32 * vk3Var3.l));
                    this.i3.draw(canvas3);
                    this.i3.getPaint().setAlpha(alpha32);
                }
                canvas3.restore();
                if (this.i3 != null && (((i17 = this.m2) >= 0 || (vk3Var3.l > 0.0f && (i17 = vk3Var3.n) >= 0)) && (s0 = j6c.s0(i17)) != null)) {
                    canvas3.save();
                    s0.b(lq2.o(j6c.t0(j6c.j9), (int) (Color.alpha(r4) * vk3Var3.l)));
                    boolean z262 = vk3Var3.m;
                    int i302 = this.d3;
                    float f332 = vk3Var3.l;
                    z17 = !z262 ? nk4.z(f16, f332, f19, i302) : le9.e(f16, f332, f19, i302);
                    if (((!z10 && !hwa.l1) || W()) && R()) {
                        z17 -= cm.M(W() ? 10.0f : 11.0f);
                    }
                    if (i17 != 1 || i17 == 4) {
                        canvas3.translate(this.F4, z17 + (i17 == 1 ? cm.M(f16) : 0));
                    } else {
                        canvas3.translate(this.F4, ((cm.M(18.0f) - s0.getIntrinsicHeight()) / f13) + z17);
                    }
                    s0.draw(canvas3);
                    invalidate();
                    canvas3.restore();
                }
            } else {
                rectF = rectF2;
                f6cVar4 = f6cVar2;
                sk3Var4 = sk3Var3;
                vk3Var3 = vk3Var2;
                f16 = 1.0f;
            }
            if (this.k3 != null) {
                canvas3.save();
                if (this.e0 == null) {
                    this.e0 = new Paint(1);
                }
                ed1 ed1Var = this.f0;
                if (ed1Var == null) {
                    ed1Var = new ed1(this);
                    this.f0 = ed1Var;
                    z15 = false;
                    final boolean z27 = false ? 1 : 0;
                    ed1Var.h = new Runnable(this) { // from class: pk3
                        public final /* synthetic */ yk3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = z27;
                            yk3 yk3Var4 = this.b;
                            switch (b3) {
                                case 0:
                                    uk3 uk3Var = yk3Var4.g0;
                                    if (uk3Var != null) {
                                        uk3Var.o(yk3Var4);
                                        break;
                                    }
                                    break;
                                default:
                                    uk3 uk3Var2 = yk3Var4.g0;
                                    if (uk3Var2 != null) {
                                        uk3Var2.v(yk3Var4);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    final byte b3 = 1;
                    Runnable runnable = new Runnable(this) { // from class: pk3
                        public final /* synthetic */ yk3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            yk3 yk3Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    uk3 uk3Var = yk3Var4.g0;
                                    if (uk3Var != null) {
                                        uk3Var.o(yk3Var4);
                                        break;
                                    }
                                    break;
                                default:
                                    uk3 uk3Var2 = yk3Var4.g0;
                                    if (uk3Var2 != null) {
                                        uk3Var2.v(yk3Var4);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    ed1Var.l = true;
                    ed1Var.j = runnable;
                } else {
                    z15 = false;
                }
                if (this.i0 && this.P4 != 0 && ((i16 = this.m1) == 0 || i16 == 7 || i16 == 8)) {
                    int o = lq2.o(this.d0.getColor(), j6c.h1() ? 36 : 26);
                    ed1Var.g.setColor(o);
                    w2a w2aVar = ed1Var.e;
                    if (w2aVar != null) {
                        j6c.F1(w2aVar, o, true);
                    }
                    ed1 ed1Var2 = this.f0;
                    ed1Var2.i = z15;
                    ed1Var2.c = z15 ? 1 : 0;
                    int i32 = this.P4;
                    if (i32 != 0 && i32 > 0) {
                        float f37 = this.d3;
                        if (((!z10 && !hwa.l1) || W()) && R()) {
                            f37 -= cm.M(W() ? 10.0f : 11.0f);
                        }
                        RectF rectF3 = cm.P;
                        float primaryHorizontal = this.h3.getPrimaryHorizontal(z15 ? 1 : 0) + cm.M(f13) + this.e3;
                        float f38 = this.e3;
                        StaticLayout staticLayout8 = this.h3;
                        rectF3.set(primaryHorizontal, f37, (staticLayout8.getPrimaryHorizontal(Math.min(staticLayout8.getText().length(), this.P4)) + f38) - cm.M(3.0f), this.j3 - cm.M(4.0f));
                        rectF3.inset(-cm.M(8.0f), -cm.M(4.0f));
                        if (rectF3.right > rectF3.left) {
                            this.f0.a(rectF3);
                        }
                    }
                    float lineLeft = this.k3.getLineLeft(z15 ? 1 : 0);
                    RectF rectF4 = cm.P;
                    rectF4.set(this.f3 + lineLeft + cm.M(f13), cm.M(f13) + this.j3, this.k3.getLineWidth(z15 ? 1 : 0) + this.f3 + lineLeft + cm.M(12.0f), this.k3.getHeight() + this.j3);
                    rectF4.inset(-cm.M(8.0f), -cm.M(3.0f));
                    this.f0.a(rectF4);
                    ed1 ed1Var3 = this.f0;
                    ed1Var3.c(canvas3, ed1Var3.g);
                    w2a w2aVar2 = ed1Var3.e;
                    if (w2aVar2 != null) {
                        w2aVar2.draw(canvas3);
                    }
                    j6c.r1.setAlpha(v18.I1);
                    ch0.s(j6c.r1, rectF4.right - cm.M(18.0f), fr1.x(rectF4.height(), j6c.r1.getIntrinsicHeight(), f13, rectF4.top));
                    j6c.r1.draw(canvas3);
                }
                canvas3.translate(this.f3, this.j3);
                ArrayList arrayList2 = this.o3;
                if (arrayList2.isEmpty()) {
                    b = 3;
                    this.k3.draw(canvas3);
                    StaticLayout staticLayout9 = this.k3;
                    cn.drawAnimatedEmojis(canvas3, staticLayout9, this.r3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, P(3, staticLayout9.getPaint().getColor()));
                } else {
                    try {
                        canvas3.save();
                        b7b.d(canvas3, arrayList2);
                        this.k3.draw(canvas3);
                        staticLayout2 = this.k3;
                        b = 3;
                    } catch (Exception e6) {
                        e = e6;
                        b = 3;
                    }
                    try {
                        cn.drawAnimatedEmojis(canvas3, staticLayout2, this.r3, -0.075f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, P(3, staticLayout2.getPaint().getColor()));
                        canvas3.restore();
                        for (int i33 = z15 ? 1 : 0; i33 < arrayList2.size(); i33++) {
                            b7b b7bVar2 = (b7b) arrayList2.get(i33);
                            b7bVar2.h(this.k3.getPaint().getColor());
                            b7bVar2.draw(canvas3);
                        }
                    } catch (Exception e7) {
                        e = e7;
                        pj4.f(e);
                        canvas.restore();
                        z11 = z15;
                        if (this.M0 != 0) {
                        }
                        float f342222 = 12.5f;
                        if (yk3Var3.n4) {
                        }
                        f6cVar3 = f6cVar4;
                        if (yk3Var3.e1) {
                        }
                        if (yk3Var3.m1 != 2) {
                        }
                        i7 = 17;
                        if (yk3Var3.m4) {
                        }
                        z4 = z11 ? 1 : 0;
                        if (!yk3Var3.B3) {
                        }
                        if (!on6.a0) {
                        }
                        j6c.W0.setAlpha((int) (yk3Var3.A3 * 255.0f));
                        ch0.r(yk3Var3.G3, yk3Var3.F3, j6c.W0);
                        j6c.W0.draw(canvas3);
                        float f352222 = yk3Var3.V3.e;
                        if (yk3Var3.w3) {
                        }
                        yk3Var = yk3Var3;
                        f10 = f16;
                        if (yk3Var.K3) {
                        }
                        if (yk3Var.U1 > 0) {
                        }
                        zjdVar = yk3Var.w0;
                        if (zjdVar != null) {
                        }
                        i15 = i13;
                        r12 = z11;
                        if (i15 != -1) {
                        }
                        z5 = yk3Var.e2;
                        imageReceiver = yk3Var.b2;
                        if (z5) {
                        }
                        z6 = yk3Var.x;
                        qk3Var = yk3Var.x0;
                        if (z6) {
                            if (!yk3Var.y) {
                            }
                            if (!yk3Var.R0) {
                                float centerX = qk3Var.F.centerX() + cm.M(20.33f);
                                float centerY = qk3Var.F.centerY() + cm.M(19.0f);
                                tm0Var = yk3Var.G0;
                                if (tm0Var == null) {
                                }
                                rw3.d(tm0Var, centerX, centerY, i7);
                                canvas3.drawCircle(yk3Var.G0.getBounds().exactCenterX(), yk3Var.G0.getBounds().exactCenterY(), cm.M(8.0f), j6c.j0(j6c.u0(j6c.X5, f6cVar3)));
                                yk3Var.G0.draw(canvas3);
                            }
                        }
                        if (yk3Var.e2) {
                        }
                        if (imageReceiver.U0) {
                            i9 = 1;
                        }
                        if (yk3Var.l0 > 0.0f) {
                        }
                        yk3Var2 = yk3Var;
                        if (yk3Var2.F0 != 0.0f) {
                        }
                        if (yk3Var2.z1 != 0.0f) {
                        }
                        if (z2) {
                            canvas3.save();
                            canvas3.translate(0.0f, (-yk3Var2.H3) - (yk3Var2.h * yk3Var2.l0));
                            canvas3.clipRect(0.0f, (f10 - yk3Var2.h2.J) * yk3Var2.getMeasuredHeight(), yk3Var2.getMeasuredWidth(), yk3Var2.getMeasuredHeight());
                            yk3Var2.h2.c(canvas3, r12);
                            canvas3.restore();
                        }
                        if (yk3Var2.v2) {
                        }
                        f11 = 0.0f;
                        i10 = 1;
                        if (yk3Var2.w1 != f11) {
                        }
                        canvas2 = canvas;
                        if (z19) {
                        }
                        z7 = yk3Var2.B3;
                        if (!z7) {
                        }
                        float f362222 = yk3Var2.A3;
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
                int i34 = (this.V2 ? 1 : 0) + (this.T2 ? 2 : z11 ? 1 : 0) + (this.U2 ? 4 : z11 ? 1 : 0);
                int i35 = this.A4;
                if (i35 >= 0 && i35 != i34 && !this.C4) {
                    D(i35, i34);
                }
                boolean z28 = this.C4;
                if (z28) {
                    i34 = this.y4;
                }
                boolean z29 = (i34 & 1) != 0 ? true : z11 ? 1 : 0;
                boolean z30 = (i34 & 2) != 0 ? true : z11 ? 1 : 0;
                boolean z31 = (i34 & 4) != 0 ? true : z11 ? 1 : 0;
                if (z28) {
                    int i36 = this.z4;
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
                        H(canvas, z32, z33, z14, false, f16 - this.B4);
                        H(canvas, z29, z30, z13, false, this.B4);
                    } else {
                        H(canvas, z29, z30, z13, true, this.B4);
                    }
                    yk3Var3 = this;
                    canvas3 = canvas;
                } else {
                    i8 = 4;
                    canvas3 = canvas;
                    H(canvas3, z29, z30, z31, false, 1.0f);
                    yk3Var3 = this;
                }
                yk3Var3.A4 = (yk3Var3.V2 ? 1 : 0) + (yk3Var3.T2 ? 2 : z11 ? 1 : 0) + (yk3Var3.U2 ? i8 : z11 ? 1 : 0);
            } else {
                canvas3 = canvas;
                yk3Var3 = this;
                i8 = 4;
            }
            float f3422222 = 12.5f;
            if (yk3Var3.n4) {
                int M8 = cm.M((z10 || hwa.l1) ? 12.5f : 15.5f);
                if (((!z10 && !hwa.l1) || yk3Var3.W()) && yk3Var3.R()) {
                    M8 -= cm.M(9.0f);
                }
                pm pmVar = yk3Var3.r4;
                if (pmVar != null) {
                    pmVar.setBounds(yk3Var3.A2 - cm.M(19.0f), cm.M(-1.0f) + M8, yk3Var3.A2 - cm.M(2.0f), cm.M(16.0f) + M8);
                    f6cVar3 = f6cVar4;
                    pmVar.k(Integer.valueOf(j6c.u0(j6c.t9, f6cVar3)));
                    pmVar.draw(canvas3);
                    boolean z34 = (!yk3Var3.e1 || yk3Var3.c1 || yk3Var3.T0) ? true : z11 ? 1 : 0;
                    if (yk3Var3.m1 != 2 || ((!z34 && yk3Var3.f1 <= 0.0f) || yk3Var3.m4 || !((b2 = yk3Var3.s4) == 0 || b2 == b))) {
                        i7 = 17;
                    } else {
                        float f39 = yk3Var3.f1;
                        if (z34) {
                            if (f39 != f16) {
                                float f40 = f39 + 0.10666667f;
                                yk3Var3.f1 = f40;
                                if (f40 > f16) {
                                    yk3Var3.f1 = f16;
                                } else {
                                    yk3Var3.invalidate();
                                }
                            }
                        } else if (f39 != 0.0f) {
                            float f41 = f39 - 0.10666667f;
                            yk3Var3.f1 = f41;
                            if (f41 < 0.0f) {
                                yk3Var3.f1 = 0.0f;
                            } else {
                                yk3Var3.invalidate();
                            }
                        }
                        float M9 = ((yk3Var3.o4 || yk3Var3.s4 == b) ? yk3Var3.L2 : yk3Var3.K2) - cm.M((z10 || hwa.l1) ? 0.0f : f16);
                        float M10 = cm.M(hwa.l1 ? 13.5f : 17.5f);
                        if (((!z10 && !hwa.l1) || yk3Var3.W()) && yk3Var3.R()) {
                            M10 -= cm.M(yk3Var3.W() ? 8.0f : 9.0f);
                        }
                        ch0.s(j6c.Z0, M9, M10);
                        ch0.s(j6c.a1, M9, M10);
                        i7 = 17;
                        rw3.d(j6c.b1, j6c.Z0.getBounds().exactCenterX() + cm.M(2.0f), j6c.Z0.getBounds().exactCenterY(), 17);
                        if (yk3Var3.f1 != f16) {
                            canvas3.save();
                            float f42 = yk3Var3.f1;
                            canvas3.scale(f42, f42, j6c.Z0.getBounds().centerX(), j6c.Z0.getBounds().centerY());
                            if (yk3Var3.T0) {
                                j6c.b1.setAlpha((int) (yk3Var3.f1 * 255.0f));
                                j6c.b1.draw(canvas3);
                                j6c.b1.setAlpha(v18.d4);
                            } else if (yk3Var3.e1) {
                                j6c.a1.setAlpha((int) (yk3Var3.f1 * 255.0f));
                                j6c.a1.draw(canvas3);
                                j6c.a1.setAlpha(v18.d4);
                            } else {
                                j6c.Z0.setAlpha((int) (yk3Var3.f1 * 255.0f));
                                j6c.Z0.draw(canvas3);
                                j6c.Z0.setAlpha(v18.d4);
                            }
                            canvas3.restore();
                        } else if (yk3Var3.T0) {
                            j6c.b1.draw(canvas3);
                        } else if (yk3Var3.e1) {
                            j6c.a1.draw(canvas3);
                        } else {
                            j6c.Z0.draw(canvas3);
                        }
                    }
                    if (yk3Var3.m4) {
                        float M11 = cm.M((z10 || hwa.l1) ? 13.5f : 16.5f);
                        if (((!z10 && !hwa.l1) || yk3Var3.W()) && yk3Var3.R()) {
                            M11 -= cm.M(9.0f);
                        }
                        ch0.s(j6c.c1, yk3Var3.K2 - cm.M(f16), M11);
                        ch0.s(j6c.g1, yk3Var3.K2 - cm.M(f16), M11);
                        j6c.c1.draw(canvas3);
                        j6c.g1.draw(canvas3);
                        wbVar2 = wbVar;
                    } else if (yk3Var3.o4) {
                        int M12 = cm.M((z10 || hwa.l1) ? 12.5f : 15.5f);
                        if (((!z10 && !hwa.l1) || yk3Var3.W()) && yk3Var3.R()) {
                            M12 -= cm.M(9.0f);
                        }
                        pm pmVar2 = yk3Var3.q4;
                        if (pmVar2 != null) {
                            wbVar2 = wbVar;
                            wbVar2.setTranslationX((f24 + yk3Var3.K2) - cm.M(2.0f));
                            wbVar2.setTranslationY((f9 + M12) - cm.M(4.0f));
                            if (yk3Var3.l0 > 0.0f) {
                                pmVar2.setBounds(yk3Var3.K2 - cm.M(2.0f), M12 - cm.M(4.0f), cm.M(20.0f) + yk3Var3.K2, cm.M(22.0f) + (M12 - cm.M(4.0f)));
                                pmVar2.draw(canvas3);
                                z12 = z11 ? 1 : 0;
                            } else {
                                z12 = true;
                            }
                            pmVar2.k(Integer.valueOf(j6c.u0(j6c.t9, f6cVar3)));
                        } else {
                            wbVar2 = wbVar;
                            Drawable drawable2 = q09.d().e;
                            int M13 = yk3Var3.K2 - cm.M(f16);
                            if (!z10 && !hwa.l1) {
                                f3422222 = 15.5f;
                            }
                            ch0.r(M13, cm.M(f3422222), drawable2);
                            drawable2.draw(canvas3);
                            z12 = z11 ? 1 : 0;
                        }
                        z4 = z12;
                        if (!yk3Var3.B3 || yk3Var3.A3 != 0.0f) {
                            if (!on6.a0) {
                                Paint paintReorderGradient = yk3Var3.getPaintReorderGradient();
                                paintReorderGradient.setAlpha((int) (yk3Var3.A3 * 255.0f));
                                canvas3.save();
                                canvas3.translate(yk3Var3.G3 - cm.M(f15), yk3Var3.F3);
                                float f43 = f15;
                                canvas.drawRect(0.0f, 0.0f, le9.g(f43, yk3Var3.G3, yk3Var3.getMeasuredWidth()), cm.M(f43), paintReorderGradient);
                                canvas3 = canvas;
                                canvas3.restore();
                            }
                            j6c.W0.setAlpha((int) (yk3Var3.A3 * 255.0f));
                            ch0.r(yk3Var3.G3, yk3Var3.F3, j6c.W0);
                            j6c.W0.draw(canvas3);
                        }
                        float f3522222 = yk3Var3.V3.e;
                        if (yk3Var3.w3) {
                            RectF rectF5 = rectF;
                            if (((yk3Var3.J3 || yk3Var3.e4) && yk3Var3.O3) || yk3Var3.Y3 != f16 || yk3Var3.f4 || yk3Var3.Z3 != f16 || yk3Var3.g4 || f3522222 > 0.0f) {
                                boolean T = yk3Var3.T();
                                canvas3 = canvas;
                                f10 = f16;
                                I(canvas3, T, yk3Var3.P3, yk3Var3.Q3, yk3Var3.T3, 1.0f, false);
                                yk3Var = this;
                                if (yk3Var.e4) {
                                    j6c.t0.setAlpha((int) ((f10 - yk3Var.A3) * 255.0f));
                                    if (yk3Var.l4 != null) {
                                        rectF5.set(yk3Var.h4, yk3Var.P3, cm.M(12.666f) + r1 + yk3Var.k4, cm.M(20.666f) + yk3Var.P3);
                                        canvas3.drawRoundRect(rectF5, rectF5.height() / 2.0f, rectF5.height() / 2.0f, (!T || yk3Var.n1 == 0) ? j6c.t0 : j6c.v0);
                                        j6c.J0.setAlpha((int) ((f10 - yk3Var.A3) * 255.0f));
                                        canvas3.save();
                                        canvas3.translate(cm.M(6.333f) + yk3Var.h4, cm.M(4.0f) + yk3Var.P3);
                                        yk3Var.l4.draw(canvas3);
                                        canvas3.restore();
                                    } else {
                                        Drawable drawable3 = j6c.k1;
                                        drawable3.setAlpha((int) ((f10 - yk3Var.A3) * 255.0f));
                                        rw3.d(drawable3, cm.M(10.333f) + yk3Var.h4, cm.M(10.333f) + yk3Var.P3, i7);
                                        drawable3.draw(canvas3);
                                    }
                                }
                                if (yk3Var.f4 || yk3Var.Z3 != f10) {
                                    f17 = 10.333f;
                                    rectF5.set(yk3Var.i4, yk3Var.P3, cm.M(20.666f) + r1, cm.M(20.666f) + yk3Var.P3);
                                    float f44 = yk3Var.Z3;
                                    if (f44 == f10) {
                                        f44 = f10;
                                    } else if (!yk3Var.f4) {
                                        f44 = f10 - f44;
                                    }
                                    Drawable drawable4 = T ? j6c.o1 : j6c.l1;
                                    drawable4.setAlpha((int) ((f10 - yk3Var.A3) * 255.0f));
                                    rw3.d(drawable4, cm.M(10.333f) + r1, cm.M(10.333f) + yk3Var.P3, i7);
                                    rw3.b(canvas3, drawable4, f44);
                                } else {
                                    f17 = 10.333f;
                                }
                                if ((yk3Var.g4 || f3522222 > 0.0f) && f3522222 != 0.0f) {
                                    rectF5.set(yk3Var.j4, yk3Var.P3, cm.M(20.666f) + r1, cm.M(20.666f) + yk3Var.P3);
                                    Drawable drawable5 = T ? j6c.p1 : j6c.m1;
                                    drawable5.setAlpha((int) ((f10 - yk3Var.A3) * 255.0f));
                                    rw3.d(drawable5, cm.M(f17) + r1, cm.M(f17) + yk3Var.P3, i7);
                                    rw3.b(canvas3, drawable5, f3522222);
                                }
                                if (yk3Var.K3) {
                                    if (yk3Var.M3 == null) {
                                        yk3Var.M3 = (LayerDrawable) yk3Var.getContext().getDrawable(R.drawable.dialog_gram_transfer).mutate();
                                    }
                                    int u012 = j6c.u0(yk3Var.T() ? j6c.P8 : j6c.O8, f6cVar3);
                                    if (yk3Var.N3 != u012) {
                                        Drawable drawable6 = yk3Var.M3.getDrawable(z11 ? 1 : 0);
                                        yk3Var.N3 = u012;
                                        drawable6.setColorFilter(new PorterDuffColorFilter(u012, PorterDuff.Mode.SRC_IN));
                                    }
                                    int M14 = ((cm.M(20.666f) - cm.M(28.0f)) / 2) + yk3Var.P3;
                                    LayerDrawable layerDrawable = yk3Var.M3;
                                    int i37 = yk3Var.L3;
                                    layerDrawable.setBounds(i37, M14, cm.M(28.0f) + i37, cm.M(28.0f) + M14);
                                    yk3Var.M3.setAlpha((int) ((f10 - yk3Var.A3) * 255.0f));
                                    yk3Var.M3.draw(canvas3);
                                }
                                if (yk3Var.U1 > 0) {
                                    float f45 = vk3Var3.l;
                                    if (f45 != f10) {
                                        if (f45 > 0.0f) {
                                            canvas.saveLayerAlpha(0.0f, 0.0f, yk3Var.getWidth(), yk3Var.getHeight(), (int) ((f10 - f45) * 255.0f), 31);
                                            canvas3 = canvas;
                                            if (vk3Var3.m) {
                                                M = -cm.M(14.0f);
                                                f18 = vk3Var3.l;
                                            } else {
                                                M = cm.M(14.0f);
                                                f18 = vk3Var3.l;
                                            }
                                            canvas3.translate(0.0f, M * f18);
                                        }
                                        for (int i38 = z11 ? 1 : 0; i38 < yk3Var.U1; i38++) {
                                            if (yk3Var.X1[i38]) {
                                                if (yk3Var.W1 == null) {
                                                    Paint paint3 = new Paint(1);
                                                    yk3Var.W1 = paint3;
                                                    paint3.setShadowLayer(cm.M(1.34f), 0.0f, cm.M(0.34f), 402653184);
                                                    yk3Var.W1.setColor(z11 ? 1 : 0);
                                                }
                                                RectF rectF6 = cm.P;
                                                ImageReceiver[] imageReceiverArr = yk3Var.Y1;
                                                ImageReceiver imageReceiver2 = imageReceiverArr[i38];
                                                rectF6.set(imageReceiver2.O0, imageReceiver2.P0, imageReceiver2.v(), imageReceiverArr[i38].w());
                                                imageReceiverArr[i38].g(canvas3);
                                                if (yk3Var.a2[i38]) {
                                                    Path path = yk3Var.y0;
                                                    if (path == null) {
                                                        yk3Var.y0 = new Path();
                                                    } else {
                                                        path.rewind();
                                                    }
                                                    Path path2 = yk3Var.y0;
                                                    int[] iArr = imageReceiverArr[i38].a1;
                                                    path2.addRoundRect(rectF6, iArr[z11 ? 1 : 0], iArr[1], Path.Direction.CW);
                                                    canvas3.save();
                                                    canvas3.clipPath(yk3Var.y0);
                                                    b7b b7bVar3 = yk3Var.z0;
                                                    if (b7bVar3 == null) {
                                                        b7bVar3 = new b7b();
                                                        yk3Var.z0 = b7bVar3;
                                                    }
                                                    b7bVar3.h(lq2.o(-1, 82));
                                                    b7b b7bVar4 = yk3Var.z0;
                                                    ImageReceiver imageReceiver3 = imageReceiverArr[i38];
                                                    b7bVar4.setBounds((int) imageReceiver3.O0, (int) imageReceiver3.P0, (int) imageReceiver3.v(), (int) imageReceiverArr[i38].w());
                                                    yk3Var.z0.draw(canvas3);
                                                    yk3Var.invalidate();
                                                    canvas3.restore();
                                                }
                                                if (yk3Var.Z1[i38]) {
                                                    ch0.r((int) (imageReceiverArr[i38].q() - (j6c.R0.getIntrinsicWidth() / 2)), (int) (imageReceiverArr[i38].r() - (j6c.R0.getIntrinsicHeight() / 2)), j6c.R0);
                                                    j6c.R0.draw(canvas3);
                                                }
                                            }
                                        }
                                        if (vk3Var3.l > 0.0f) {
                                            canvas3.restore();
                                        }
                                    }
                                }
                                zjdVar = yk3Var.w0;
                                if (zjdVar != null && !zjdVar.k()) {
                                    canvas3.save();
                                    canvas3.translate(yk3Var.b3, (yk3Var.getMeasuredHeight() - cm.M(21.66f)) - (yk3Var.v2 ? 1 : 0));
                                    yk3Var.w0.d(canvas3, yk3Var.c3 - yk3Var.b3);
                                    canvas3.restore();
                                }
                                i15 = i13;
                                r12 = z11;
                                if (i15 != -1) {
                                    canvas3.restoreToCount(i15);
                                    r12 = z11;
                                }
                            } else {
                                if (yk3Var3.H1) {
                                    canvas3.save();
                                    float a = yk3Var3.I1.a(0.05f);
                                    RectF rectF7 = yk3Var3.K1;
                                    canvas3.scale(a, a, rectF7.centerX(), rectF7.centerY());
                                    yk3Var3.J1.setColor(j6c.u0(j6c.xi, f6cVar3));
                                    canvas3.drawRoundRect(rectF7, rectF7.height() / 2.0f, rectF7.height() / 2.0f, yk3Var3.J1);
                                    y2c y2cVar = yk3Var3.L1;
                                    if (y2cVar != null) {
                                        y2cVar.c(rectF7.left + cm.M(13.0f), rectF7.centerY(), 1.0f, j6c.u0(j6c.Bi, f6cVar3), canvas);
                                    }
                                    canvas.restore();
                                }
                                canvas3 = canvas;
                            }
                        } else {
                            j6c.V0.setAlpha((int) ((f16 - yk3Var3.A3) * 255.0f));
                            RectF rectF8 = rectF;
                            rectF8.set(yk3Var3.y3, yk3Var3.x3, cm.M(20.666f) + r0, cm.M(20.666f) + yk3Var3.x3);
                            float f46 = cm.p * 10.5f;
                            canvas3.drawRoundRect(rectF8, f46, f46, j6c.u0);
                            ch0.r(cm.M(4.5f) + yk3Var3.y3, cm.M(5.0f) + yk3Var3.x3, j6c.V0);
                            j6c.V0.draw(canvas3);
                        }
                        yk3Var = yk3Var3;
                        f10 = f16;
                        if (yk3Var.K3) {
                        }
                        if (yk3Var.U1 > 0) {
                        }
                        zjdVar = yk3Var.w0;
                        if (zjdVar != null) {
                            canvas3.save();
                            canvas3.translate(yk3Var.b3, (yk3Var.getMeasuredHeight() - cm.M(21.66f)) - (yk3Var.v2 ? 1 : 0));
                            yk3Var.w0.d(canvas3, yk3Var.c3 - yk3Var.b3);
                            canvas3.restore();
                        }
                        i15 = i13;
                        r12 = z11;
                        if (i15 != -1) {
                        }
                    } else {
                        wbVar2 = wbVar;
                        if (yk3Var3.s4 != 0) {
                            int M15 = cm.M((z10 || hwa.l1) ? 12.0f : 15.0f);
                            if (((!z10 && !hwa.l1) || yk3Var3.W()) && yk3Var3.R()) {
                                M15 -= cm.M(9.0f);
                            }
                            byte b4 = yk3Var3.s4;
                            oaa oaaVar = b4 != 1 ? b4 != b ? j6c.e1 : j6c.f1 : j6c.d1;
                            ch0.r(yk3Var3.K2, M15, oaaVar);
                            oaaVar.draw(canvas3);
                        }
                    }
                    z4 = z11 ? 1 : 0;
                    if (!yk3Var3.B3) {
                    }
                    if (!on6.a0) {
                    }
                    j6c.W0.setAlpha((int) (yk3Var3.A3 * 255.0f));
                    ch0.r(yk3Var3.G3, yk3Var3.F3, j6c.W0);
                    j6c.W0.draw(canvas3);
                    float f35222222 = yk3Var3.V3.e;
                    if (yk3Var3.w3) {
                    }
                    yk3Var = yk3Var3;
                    f10 = f16;
                    if (yk3Var.K3) {
                    }
                    if (yk3Var.U1 > 0) {
                    }
                    zjdVar = yk3Var.w0;
                    if (zjdVar != null) {
                    }
                    i15 = i13;
                    r12 = z11;
                    if (i15 != -1) {
                    }
                }
            }
            f6cVar3 = f6cVar4;
            if (yk3Var3.e1) {
            }
            if (yk3Var3.m1 != 2) {
            }
            i7 = 17;
            if (yk3Var3.m4) {
            }
            z4 = z11 ? 1 : 0;
            if (!yk3Var3.B3) {
            }
            if (!on6.a0) {
            }
            j6c.W0.setAlpha((int) (yk3Var3.A3 * 255.0f));
            ch0.r(yk3Var3.G3, yk3Var3.F3, j6c.W0);
            j6c.W0.draw(canvas3);
            float f352222222 = yk3Var3.V3.e;
            if (yk3Var3.w3) {
            }
            yk3Var = yk3Var3;
            f10 = f16;
            if (yk3Var.K3) {
            }
            if (yk3Var.U1 > 0) {
            }
            zjdVar = yk3Var.w0;
            if (zjdVar != null) {
            }
            i15 = i13;
            r12 = z11;
            if (i15 != -1) {
            }
        } else {
            yk3Var = this;
            i7 = 17;
            f6cVar3 = f6cVar2;
            sk3Var4 = sk3Var3;
            wbVar2 = wbVar;
            r12 = 0;
            f10 = 1.0f;
            i8 = 4;
            z4 = false;
            i9 = 0;
        }
        z5 = yk3Var.e2;
        imageReceiver = yk3Var.b2;
        if (z5) {
            canvas3.save();
            float interpolation2 = sk3Var4.getInterpolation(yk3Var.f2 / 170.0f) + f10;
            canvas3.scale(interpolation2, interpolation2, imageReceiver.q(), imageReceiver.r());
        }
        z6 = yk3Var.x;
        qk3Var = yk3Var.x0;
        if (z6 && (!yk3Var.S || (tL_forumTopic2 = yk3Var.Q) == null || tL_forumTopic2.id != 1 || (fe9Var = yk3Var.h2) == null || !fe9Var.X || fe9Var.Y)) {
            if (!yk3Var.y) {
                nn8 nn8Var = yk3Var.c2;
                if (nn8Var == null) {
                    nn8Var = new nn8();
                    yk3Var.c2 = nn8Var;
                }
                nn8Var.a((int) qk3Var.F.centerX(), (int) qk3Var.F.centerY(), (int) (qk3Var.F.width() / 2.0f));
                canvas3.save();
                canvas3.clipPath(yk3Var.c2);
                imageReceiver.j0(qk3Var.F);
                imageReceiver.g(canvas3);
                canvas3.restore();
            } else if (yk3Var.H) {
                rw3.f(imageReceiver, cm.O(f10) + qk3Var.F.centerX(), qk3Var.F.centerY(), cm.M(48.0f), cm.M(48.0f));
                rw3.a(canvas3, j6c.P0, imageReceiver.q(), imageReceiver.r(), cm.M(48.0f));
                imageReceiver.g(canvas3);
            } else {
                boolean z35 = yk3Var.I;
                qk3Var.r = (z35 || yk3Var.M0 != 0) ? true : r12;
                int i39 = qk3Var.z;
                if (z35) {
                    qk3Var.z = 1;
                }
                mob.h(yk3Var.K0, canvas3, imageReceiver, qk3Var);
                if (qk3Var.w) {
                    yk3Var.B();
                }
                qk3Var.z = i39;
            }
            if (!yk3Var.R0 && ((((chat = yk3Var.j2) != null && chat.linked_community_id != 0) || ((user = yk3Var.i2) != null && user.linked_community_id != 0)) && !yk3Var.H && yk3Var.Q0 && !yk3Var.U())) {
                float centerX2 = qk3Var.F.centerX() + cm.M(20.33f);
                float centerY2 = qk3Var.F.centerY() + cm.M(19.0f);
                tm0Var = yk3Var.G0;
                if (tm0Var == null) {
                    tm0Var = new tm0();
                    yk3Var.G0 = tm0Var;
                }
                rw3.d(tm0Var, centerX2, centerY2, i7);
                canvas3.drawCircle(yk3Var.G0.getBounds().exactCenterX(), yk3Var.G0.getBounds().exactCenterY(), cm.M(8.0f), j6c.j0(j6c.u0(j6c.X5, f6cVar3)));
                yk3Var.G0.draw(canvas3);
            }
        }
        if (yk3Var.e2) {
            canvas3.restore();
        }
        if (imageReceiver.U0 && G(canvas)) {
            i9 = 1;
        }
        if (yk3Var.l0 > 0.0f || yk3Var.M0 != 0) {
            yk3Var2 = yk3Var;
        } else {
            boolean T2 = yk3Var.T();
            RectF rectF9 = qk3Var.F;
            int width = (int) (((rectF9.width() + rectF9.left) - yk3Var.R3) - cm.M(5.0f));
            RectF rectF10 = qk3Var.F;
            I(canvas3, T2, (int) ((qk3Var.F.height() + imageReceiver.P0) - cm.M(22.0f)), width, (int) (((rectF10.width() + rectF10.left) - yk3Var.S3) - cm.M(5.0f)), yk3Var.l0, true);
            yk3Var2 = this;
        }
        if (yk3Var2.F0 != 0.0f) {
            canvas3.restore();
        }
        if (yk3Var2.z1 != 0.0f) {
            canvas3.restore();
        }
        if (z2 && ((yk3Var2.M0 != 0 || (yk3Var2.S && (tL_forumTopic = yk3Var2.Q) != null && tL_forumTopic.id == 1)) && yk3Var2.z1 == 0.0f && yk3Var2.h2 != null)) {
            canvas3.save();
            canvas3.translate(0.0f, (-yk3Var2.H3) - (yk3Var2.h * yk3Var2.l0));
            canvas3.clipRect(0.0f, (f10 - yk3Var2.h2.J) * yk3Var2.getMeasuredHeight(), yk3Var2.getMeasuredWidth(), yk3Var2.getMeasuredHeight());
            yk3Var2.h2.c(canvas3, r12);
            canvas3.restore();
        }
        if (yk3Var2.v2) {
            int M16 = (yk3Var2.w2 || (yk3Var2.M0 != 0 && yk3Var2.p1)) ? r12 : cm.M(yk3Var2.L);
            if (yk3Var2.l0 != f10) {
                int alpha4 = j6c.h0.getAlpha();
                float f47 = yk3Var2.l0;
                if (f47 != 0.0f) {
                    j6c.h0.setAlpha((int) ((f10 - f47) * alpha4));
                }
                i10 = 1;
                float measuredHeight = (yk3Var2.getMeasuredHeight() - 1) - (yk3Var2.h * yk3Var2.l0);
                if (on6.a0) {
                    canvas.drawLine(0.0f, measuredHeight, yk3Var2.getMeasuredWidth() - M16, measuredHeight, j6c.h0);
                } else {
                    canvas.drawLine(M16, measuredHeight, yk3Var2.getMeasuredWidth(), measuredHeight, j6c.h0);
                }
                f11 = 0.0f;
                if (yk3Var2.l0 != 0.0f) {
                    j6c.h0.setAlpha(alpha4);
                }
                if (yk3Var2.w1 != f11) {
                    if (Build.VERSION.SDK_INT != 24) {
                        canvas.restore();
                    } else {
                        j6c.s0.setColor(j6c.u0(j6c.X5, f6cVar3));
                        canvas.drawRect(0.0f, 0.0f, yk3Var2.getMeasuredWidth(), yk3Var2.x1 * yk3Var2.w1, j6c.s0);
                        canvas.drawRect(0.0f, yk3Var2.getMeasuredHeight() - ((int) (yk3Var2.y1 * yk3Var2.w1)), yk3Var2.getMeasuredWidth(), yk3Var2.getMeasuredHeight(), j6c.s0);
                        canvas2 = canvas;
                        if (z19) {
                            float f48 = f10 - f20;
                            int measuredHeight2 = (int) (yk3Var2.getMeasuredHeight() * f48);
                            int t0 = j6c.t0(j6c.X5);
                            GradientDrawable gradientDrawable = yk3Var2.R4;
                            if (gradientDrawable == null) {
                                gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, null);
                                yk3Var2.R4 = gradientDrawable;
                            }
                            if (yk3Var2.S4 != t0) {
                                yk3Var2.S4 = t0;
                                gradientDrawable.setColors(new int[]{t0, 16777215 & t0});
                            }
                            float a2 = dff.a((f48 - 0.05f) * 10.0f, 0.0f, f10);
                            yk3Var2.R4.setBounds(r12, measuredHeight2, yk3Var2.getMeasuredWidth(), cm.M(6.0f) + measuredHeight2);
                            yk3Var2.R4.setAlpha((int) (a2 * 255.0f));
                            yk3Var2.R4.draw(canvas2);
                            canvas2.restore();
                        }
                        z7 = yk3Var2.B3;
                        if (!z7 || yk3Var2.A3 != 0.0f) {
                            float f3622222 = yk3Var2.A3;
                            if (z7) {
                                f12 = 0.0f;
                                if (f3622222 > 0.0f) {
                                    float f49 = f3622222 - 0.09411765f;
                                    yk3Var2.A3 = f49;
                                    if (f49 < 0.0f) {
                                        yk3Var2.A3 = 0.0f;
                                    }
                                    i9 = i10;
                                }
                                z8 = yk3Var2.p1;
                                float f50 = yk3Var2.G1;
                                if (!z8) {
                                    if (f50 > f12) {
                                        float f51 = f50 - 0.069565214f;
                                        yk3Var2.G1 = f51;
                                        if (f51 < f12) {
                                            yk3Var2.G1 = f12;
                                            f51 = 0.0f;
                                        }
                                        ld0 ld0Var = yk3Var2.d2;
                                        if (ld0Var.n == 2) {
                                            ld0Var.o = i83.h.getInterpolation(f51);
                                        }
                                        i9 = i10;
                                    }
                                    if (yk3Var2.e2) {
                                        float f52 = yk3Var2.f2 + 16.0f;
                                        yk3Var2.f2 = f52;
                                        if (f52 >= 170.0f) {
                                            yk3Var2.f2 = 170.0f;
                                            yk3Var2.e2 = r12;
                                        }
                                        i9 = i10;
                                    }
                                    z9 = yk3Var2.D1;
                                    float f53 = yk3Var2.F1;
                                    if (z9) {
                                        if (f53 == 1.0f) {
                                            yk3Var2.F1 = 0.0f;
                                            i9 = i10;
                                        }
                                        float f54 = yk3Var2.E1;
                                        if (f54 > 0.0f) {
                                            float f55 = f54 - 0.053333335f;
                                            yk3Var2.E1 = f55;
                                            if (f55 < 0.0f) {
                                                yk3Var2.E1 = 0.0f;
                                            }
                                        }
                                        i10 = i9;
                                    } else {
                                        if (f53 < 1.0f) {
                                            float f56 = f53 + 0.09411765f;
                                            yk3Var2.F1 = f56;
                                            if (f56 > 1.0f) {
                                                yk3Var2.F1 = 1.0f;
                                                i9 = i10;
                                            }
                                        }
                                        float f57 = yk3Var2.E1;
                                        if (f57 < 1.0f) {
                                            float f58 = f57 + 0.053333335f;
                                            yk3Var2.E1 = f58;
                                            if (f58 > 1.0f) {
                                                yk3Var2.E1 = 1.0f;
                                            }
                                        }
                                        i10 = i9;
                                    }
                                    wbVar2.setVisibility(!z4 ? r12 : i8);
                                    if (i10 == 0) {
                                        yk3Var2.invalidate();
                                        return;
                                    }
                                    return;
                                }
                                if (f50 < 1.0f) {
                                    float f59 = f50 + 0.069565214f;
                                    yk3Var2.G1 = f59;
                                    if (f59 > 1.0f) {
                                        yk3Var2.G1 = 1.0f;
                                        f59 = 1.0f;
                                    }
                                    ld0 ld0Var2 = yk3Var2.d2;
                                    if (ld0Var2.n == 2) {
                                        ld0Var2.o = i83.h.getInterpolation(f59);
                                    }
                                    i9 = i10;
                                }
                                if (yk3Var2.e2) {
                                }
                                z9 = yk3Var2.D1;
                                float f532 = yk3Var2.F1;
                                if (z9) {
                                }
                                wbVar2.setVisibility(!z4 ? r12 : i8);
                                if (i10 == 0) {
                                }
                            } else if (f3622222 < 1.0f) {
                                float f60 = f3622222 + 0.09411765f;
                                yk3Var2.A3 = f60;
                                if (f60 > 1.0f) {
                                    yk3Var2.A3 = 1.0f;
                                }
                                i9 = i10;
                            }
                        }
                        f12 = 0.0f;
                        z8 = yk3Var2.p1;
                        float f502 = yk3Var2.G1;
                        if (!z8) {
                        }
                    }
                }
                canvas2 = canvas;
                if (z19) {
                }
                z7 = yk3Var2.B3;
                if (!z7) {
                }
                float f36222222 = yk3Var2.A3;
                if (z7) {
                }
            }
        }
        f11 = 0.0f;
        i10 = 1;
        if (yk3Var2.w1 != f11) {
        }
        canvas2 = canvas;
        if (z19) {
        }
        z7 = yk3Var2.B3;
        if (!z7) {
        }
        float f362222222 = yk3Var2.A3;
        if (z7) {
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        fe9 fe9Var;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (V() && (fe9Var = this.h2) != null && hwa.m1 && fe9Var.J == 0.0f) {
            accessibilityNodeInfo.setVisibleToUser(false);
        } else {
            accessibilityNodeInfo.addAction(16);
            accessibilityNodeInfo.addAction(32);
            if (!V() && this.G4 != null) {
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_chat_preview, on6.M0(2131754936, null)));
            }
        }
        cb cbVar = this.t2;
        if (cbVar == null || !cbVar.a.q) {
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
        wb wbVar = this.p4;
        if (wbVar != null) {
            wbVar.layout(0, 0, cm.M(22.0f), cm.M(22.0f));
        }
        if (this.t2 != null) {
            byte b = this.L;
            boolean z2 = this.u2;
            int M2 = cm.M(b - ((z2 || hwa.l1) ? (byte) 29 : (byte) 27));
            if (this.n0) {
                i5 = cm.M(8.0f);
                M = (getMeasuredHeight() - this.t2.getMeasuredHeight()) >> 1;
            } else {
                if (on6.a0) {
                    M2 = (i3 - i) - M2;
                }
                int i6 = M2;
                M = cm.M(this.a0 + ((z2 || hwa.l1) ? 6 : 0));
                i5 = i6;
            }
            cb cbVar = this.t2;
            cbVar.layout(i5, M, cbVar.getMeasuredWidth() + i5, this.t2.getMeasuredHeight() + M);
        }
        int measuredWidth = (getMeasuredWidth() + getMeasuredHeight()) << 16;
        if (measuredWidth != this.N4 || this.D0) {
            this.D0 = false;
            this.N4 = measuredWidth;
            try {
                x();
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        wb wbVar = this.p4;
        if (wbVar != null) {
            wbVar.measure(View.MeasureSpec.makeMeasureSpec(cm.M(22.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(22.0f), TLObject.FLAG_30));
        }
        cb cbVar = this.t2;
        if (cbVar != null) {
            cbVar.measure(View.MeasureSpec.makeMeasureSpec(cm.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(24.0f), TLObject.FLAG_30));
        }
        if (this.S) {
            int size = View.MeasureSpec.getSize(i);
            boolean z = this.u2;
            setMeasuredDimension(size, cm.M(((z || hwa.l1) ? this.N : this.M) + ((!R() || ((z || hwa.l1) && !W())) ? (byte) 0 : W() ? this.P : this.O)) + (this.v2 ? 1 : 0));
            this.T = false;
            if (this.S && !R()) {
                x();
                if (this.U) {
                    this.T = true;
                    x();
                }
            }
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), C());
        this.x1 = 0;
        this.y1 = getMeasuredHeight();
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        ug7 captionMessage;
        TLRPC.User X1;
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        StringBuilder sb = new StringBuilder();
        String str = this.O0;
        if (str != null) {
            sb.append(str);
            sb.append(". ");
        } else if (this.M0 == 1) {
            sb.append(on6.M0(2131754121, null));
            sb.append(". ");
        } else {
            if (this.k2 != null) {
                sb.append(on6.M0(2131754772, null));
                sb.append(". ");
            }
            if (!this.S || this.Q == null) {
                TLRPC.User user = this.i2;
                if (user != null) {
                    if (muc.B(user)) {
                        sb.append(on6.M0(2131745870, null));
                    } else if (muc.u(this.i2)) {
                        sb.append(on6.M0(2131754237, null));
                    } else {
                        if (this.i2.bot) {
                            sb.append(on6.M0(2131753143, null));
                            sb.append(". ");
                        }
                        TLRPC.User user2 = this.i2;
                        if (user2.self) {
                            sb.append(on6.M0(2131745505, null));
                        } else {
                            sb.append(gz2.m(0, user2.first_name, user2.last_name));
                        }
                    }
                    sb.append(". ");
                } else {
                    TLRPC.Chat chat = this.j2;
                    if (chat != null) {
                        if (chat.broadcast) {
                            sb.append(on6.M0(2131754900, null));
                        } else {
                            sb.append(on6.M0(2131754872, null));
                        }
                        sb.append(". ");
                        sb.append(this.j2.title);
                        sb.append(". ");
                    }
                }
            } else {
                sb.append(on6.M0(2131754741, null));
                sb.append(". ");
                sb.append(this.Q.title);
                sb.append(". ");
            }
        }
        if (this.m4) {
            sb.append(on6.M0(2131754734, null));
            sb.append(". ");
        }
        if (this.c1) {
            sb.append(on6.M0(2131754824, null));
            sb.append(". ");
        }
        if (X()) {
            sb.append(on6.M0(2131754736, null));
            sb.append(". ");
        }
        int i = this.V0;
        if (i > 0) {
            sb.append(on6.G(i, "NewMessages", new Object[0]));
            sb.append(". ");
        }
        int i2 = this.X0;
        if (i2 > 0) {
            sb.append(on6.G(i2, "AccDescrMentionCount", new Object[0]));
            sb.append(". ");
        }
        if (this.Y0 > 0) {
            sb.append(on6.M0(2131754836, null));
            sb.append(". ");
        }
        ug7 ug7Var = this.i1;
        if (ug7Var == null || this.M0 != 0) {
            accessibilityEvent.setContentDescription(sb);
            setContentDescription(sb);
            return;
        }
        int i3 = this.U0;
        if (i3 == 0) {
            i3 = ug7Var.k.date;
        }
        String s = on6.s(i3, true);
        if (this.i1.S3()) {
            sb.append(on6.a0("AccDescrSentDate", null, 2131754760, s));
        } else {
            sb.append(on6.a0("AccDescrReceivedDate", null, 2131754784, s));
        }
        sb.append(". ");
        if (this.j2 != null && !this.i1.S3() && this.i1.u3() && this.i1.k.action == null && (X1 = ep7.s1(this.I0).X1(Long.valueOf(this.i1.k.from_id.user_id))) != null) {
            sb.append(gz2.m(0, X1.first_name, X1.last_name));
            sb.append(". ");
        }
        if (this.k2 == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.i1.v);
            if (!this.i1.K3() && (captionMessage = getCaptionMessage()) != null && !TextUtils.isEmpty(captionMessage.z)) {
                if (sb2.length() > 0) {
                    sb2.append(". ");
                }
                sb2.append(captionMessage.z);
            }
            StaticLayout staticLayout = this.h3;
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
            uk3 uk3Var = this.g0;
            if (uk3Var == null || uk3Var.l()) {
                if (this.H1) {
                    boolean contains = this.K1.contains(motionEvent.getX(), motionEvent.getY());
                    int action = motionEvent.getAction();
                    v61 v61Var = this.I1;
                    if (action == 0 || motionEvent.getAction() == 2) {
                        v61Var.c(contains);
                    } else {
                        if (v61Var.i && motionEvent.getAction() == 1) {
                            gp3 gp3Var = this.N1;
                            if (gp3Var != null) {
                                gp3Var.a(this.i2);
                            }
                            v61Var.c(false);
                            return true;
                        }
                        if (v61Var.i && motionEvent.getAction() == 3) {
                            v61Var.c(false);
                            return true;
                        }
                    }
                }
                if (this.i0) {
                    ed1 ed1Var = this.f0;
                    if (ed1Var != null) {
                        if (this.k3 != null) {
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
        bp3 bp3Var;
        if (i != R.id.acc_action_chat_preview || (bp3Var = this.G4) == null) {
            return super.performAccessibilityAction(i, bundle);
        }
        bp3Var.k5(this);
        return true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (getParent() != null && getParent().isLayoutRequested()) {
            getParent().requestLayout();
        }
        super.requestLayout();
    }

    public void setArchivedPullAnimation(fe9 fe9Var) {
        this.h2 = fe9Var;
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
        x();
        requestLayout();
    }

    public void setCustomMessageWithoutRebuild(String str) {
        this.L0 = str;
    }

    public void setDialog(tk3 tk3Var) {
        this.J0 = tk3Var;
        this.o1 = 0;
        h0(0, true);
        A();
        z();
        y();
        B();
    }

    public void setDialogCellDelegate(uk3 uk3Var) {
        this.g0 = uk3Var;
    }

    public void setDialogSelected(boolean z) {
        if (this.t4 != z) {
            invalidate();
        }
        this.t4 = z;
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
            this.L1 = new y2c(on6.M0(2131752998, null), 14.0f, cm.o());
        }
        this.H1 = z;
        this.I1.c(false);
    }

    public void setPinForced(boolean z) {
        this.E3 = z;
        if (getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
            x();
        }
        invalidate();
    }

    public void setPreloader(jp3 jp3Var) {
        this.v4 = jp3Var;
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
        bi9 bi9Var = this.B1;
        if (bi9Var != null && f == 0.0f) {
            bi9Var.P(true, 0.0f);
            this.C1 = false;
            this.p1 = hwa.m1;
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
            if (z != z2 && this.p1 == hwa.m1) {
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
                h0(0, true);
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final CharSequence w(CharSequence charSequence) {
        if (this.U1 <= 0) {
            return charSequence;
        }
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
        valueOf.insert(0, (CharSequence) " ");
        valueOf.setSpan(new wk3(cm.M(((this.O4 + 2) * this.U1) + 3)), 0, 1, 33);
        return valueOf;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(143:15|(1:17)|18|(1:2027)(1:24)|25|(1:2026)(1:29)|30|(1:32)|33|(1:2025)(1:37)|38|(1:40)|41|(1:43)(1:2018)|44|(7:46|(1:48)|49|50|(1:52)|53|54)(1:2017)|55|(1:57)(1:2016)|58|(9:60|(2:62|(2:974|(1:976)(1:977))(2:66|(1:68)(1:973)))(4:978|(1:995)(1:982)|983|(2:991|(1:993)(1:994))(2:987|(1:989)(1:990)))|69|(3:71|(1:73)(4:960|(1:962)|963|(1:968)(1:967))|74)(3:969|(1:971)|972)|75|(1:77)(1:959)|78|(1:80)(1:(1:957)(1:958))|81)(38:996|(2:2012|(1:2014)(1:2015))(2:1000|(1:1002)(1:2011))|1003|(1:(2:1006|(2:1014|(1:1016)(1:1017))(2:1010|(1:1012)(1:1013))))(1:(37:1931|(3:1933|(1:1935)(2:1942|(1:1944)(2:1945|(1:1947)(5:1948|(1:1960)(1:1952)|1953|(1:1959)(1:1957)|1958)))|1936)(2:1961|(8:1963|(1:1965)(2:1983|(1:1985)(12:1986|(2:1988|(2:1990|(6:1992|1967|(2:1969|(2:1971|(3:1975|1976|(2:1978|(1:1980)(1:1981)))))|1982|1976|(0)))(1:2008))(1:2009)|1993|(1:2007)(1:1997)|1998|(1:2006)(1:2004)|2005|1967|(0)|1982|1976|(0)))|1966|1967|(0)|1982|1976|(0))(1:2010))|1937|(1:1941)|1019|(1:1023)|1024|(6:1026|(1:1028)(1:1913)|1029|(1:1031)(1:1912)|1032|(1:1036))(2:1914|(5:1919|(1:1921)(1:1927)|1922|(1:1924)(1:1926)|1925)(1:1918))|1037|(27:1039|(1:(2:1044|(22:1046|(1:1048)|1050|1051|(11:1053|(1:1055)(1:1297)|1056|(3:(1:1059)|1060|(1:1062))|1063|(1:1065)(1:1296)|1066|(1:1068)(1:1295)|1069|(2:1071|(1:1074))|1075)(2:1298|(1:1300)(3:(6:1302|(1:1304)(1:1884)|1305|(1:1307)(1:1883)|(1:1309)(1:1882)|1310)(1:1885)|1311|(4:1830|(7:1846|(2:1874|(1:1876)(1:(2:1878|(1:1880))(1:1881)))(1:1850)|1851|(2:1853|(3:1857|(1:1859)(1:1861)|1860))(2:1871|(1:1873))|1862|(1:1870)(1:1866)|1867)(2:1836|(2:1845|1842)(1:1840))|1841|1842)(3:1315|(1:1317)(2:1319|(2:1321|(1:1323)(2:1324|(1:1326)(3:1327|(2:1329|(1:1331)(2:1332|(1:1334)(2:1335|(1:1337)(2:1338|(2:1340|(1:1342)(1:1343))))))(2:1345|(3:1349|(1:1355)(1:1353)|1354))|1344)))(12:1356|(1:1358)(1:1829)|1359|(2:1373|(2:1375|(9:1377|(8:1379|(1:1381)(3:1822|(1:1824)(1:1826)|1825)|(1:1383)(7:1394|(4:1396|(4:1398|(2:1400|(2:1402|(1:1404)(2:1408|(1:1410)(1:1411))))|1412|(1:1414)(2:1415|(1:1417)(2:1418|(1:1420)(1:1421))))(1:1422)|1405|1406)(2:1423|(8:1434|(1:(2:1449|(23:1480|(1:1821)(1:1488)|1489|(6:1564|(2:1566|(5:1568|(1:1570)|1814|(1:1816)|1818))|1820|1572|(8:1581|(2:1583|(5:1585|(4:1587|(1:1589)|1591|(2:1593|(1:1595)))|1596|1591|(0))(2:1597|(4:1604|(2:1606|(2:1611|(1:1613)(2:1614|(1:1616)(1:1617))))|1618|(2:1663|(3:1665|(2:1667|(1:1669)(1:1671))(2:1672|(1:1674)(1:1675))|1670)(2:1676|(3:1678|(3:(1:1681)(1:1685)|1682|1683)(3:1686|(1:1688)(1:1690)|1689)|1684)(5:1691|(5:1693|(2:1695|(3:1697|(1:1699)(1:1712)|1700))|1713|(0)(0)|1700)(2:1714|(1:1716)(2:1717|(2:1719|(1:1724)(1:1723))(2:1725|(2:1727|(1:1732)(1:1731))(2:1733|(1:1735)(2:1736|(1:1738)(2:1739|(1:1741)(2:1742|(3:1757|(6:1765|(1:1767)|1768|(3:1772|(1:1774)(1:1776)|1775)|1777|(2:1779|(1:1781)))(2:1761|(1:1763))|1764)(2:1746|(4:1748|(2:1750|(1:1752))(1:1755)|1753|1754)(1:1756)))))))))|1701|(2:1706|(2:1708|(1:1710)))|1705)))(6:1622|(1:1624)|1625|(1:1627)(2:1648|(1:1650)(2:1651|(1:1653)(2:1654|(1:1656)(2:1657|(2:1659|(1:1661)(1:1662))))))|1628|(3:1640|(3:1642|(1:1644)(1:1646)|1645)|1647)(4:1632|(1:1634)|(1:1638)|1639)))(1:1603)))|1782|(1:1784)(1:1813)|1785|(7:1787|(3:1804|(1:1806)|1807)(2:1791|(1:1793))|1794|(1:1796)(1:1803)|1797|(2:1799|(1:1801))|1802)|1808|(2:1810|(1:1812)))|1580)|1499|(1:1501)|1502|(2:1510|(16:1512|(1:1516)|1517|1518|1519|(1:1555)(5:1525|1526|1527|1528|1529)|1530|(1:1534)|1535|(4:1537|(1:1539)|1540|(1:1542)(1:1543))|1544|1442|1385|(1:1387)(2:1390|(1:1392)(2:1393|1389))|1388|1389))|1556|1518|1519|(2:1521|1551)|1555|1530|(2:1532|1534)|1535|(0)|1544|1442|1385|(0)(0)|1388|1389)(4:1455|(2:1457|(3:(1:1460)(1:1466)|1461|1462)(3:1467|(1:1469)(1:1471)|1470))(2:1472|(2:1477|(1:1479))(1:1476))|1463|(1:1465)))(1:1448))(1:1440)|1441|1442|1385|(0)(0)|1388|1389)(3:1427|(1:1433)(1:1431)|1432))|1407|1385|(0)(0)|1388|1389)|1384|1385|(0)(0)|1388|1389)|1827|(0)(0)|1384|1385|(0)(0)|1388|1389)))|1828|1827|(0)(0)|1384|1385|(0)(0)|1388|1389))|1318)))|1076|(3:1092|(1:1096)|1097)|1098|(10:1100|(1:1102)(2:1288|(1:1290)(2:1291|(1:1293)))|1103|(3:1279|(1:1287)(1:1285)|1286)(6:1107|(3:1109|(1:(1:1112)(1:1254))(1:1255)|1113)(9:1256|(1:1258)(2:1272|(1:1274)(2:1275|(1:1277)(1:1278)))|1259|(1:1261)(1:1271)|1262|(1:1264)(1:1270)|1265|(1:1267)(1:1269)|1268)|1114|(2:1119|(3:1121|(1:1123)(2:1214|(1:1216)(2:1217|(4:1219|(3:1221|(1:1223)(1:1227)|1224)(2:1228|(3:1230|(1:1242)(1:1234)|1235)(3:1243|(1:1251)(1:1249)|1250))|1225|1226)(1:1252)))|1124))|1253|1124)|1125|(2:1129|(1:1131)(1:(4:1133|(1:1135)|1136|(1:1138))))|1139|1140|(2:1143|(1:1145)(88:1146|(5:1148|(4:1150|(1:1152)|1153|(4:1155|1156|(1:1160)|1161))(2:1163|(4:1165|(1:1167)|1168|(1:1170)(1:1171))(4:1172|(1:1181)(3:1176|(1:1178)(1:1180)|1179)|(2:1158|1160)|1161))|1162|(0)|1161)(5:1182|(4:1184|(1:1186)(2:1187|(1:1189)(2:1190|(2:1204|(4:1206|(1:1208)|1209|(1:1211)(1:1212))(1:1213))(2:1194|(1:1196)(2:1197|(1:1199)(3:1200|(1:1202)|1203)))))|(0)|1161)|1156|(0)|1161)|83|(4:85|(1:87)(1:954)|88|(1:90)(1:953))(1:955)|91|(3:93|(1:95)(1:951)|96)(1:952)|97|(1:99)(1:950)|100|(3:102|(1:104)(1:106)|105)|107|(2:109|(1:111)(1:937))(2:938|(2:940|(2:942|(1:944)(1:945))(2:946|(1:948)(1:949))))|112|(1:936)(1:120)|121|(1:(4:899|(1:901)(2:905|(1:907))|902|(1:904))(2:908|(2:910|(1:912))(2:913|(2:915|(1:917))(2:918|(4:920|(2:922|(1:924)(1:928))(1:929)|925|(1:927))))))(4:125|(1:127)|128|(1:130))|131|(1:133)|134|135|136|(1:138)|139|(1:141)|142|(6:144|145|146|147|(1:149)(1:891)|150)(1:895)|151|(1:153)(1:890)|154|(1:156)|157|(1:889)(1:163)|164|(1:166)(1:888)|167|(1:887)(1:171)|172|173|(5:860|(1:862)(1:885)|863|(2:864|(5:866|(1:868)(1:882)|869|(2:880|881)(2:877|878)|879)(1:883))|884)(9:177|(1:179)(1:859)|180|181|(1:183)(1:858)|184|(1:186)(1:857)|187|(2:188|(5:190|(1:192)(1:206)|193|(2:204|205)(2:201|202)|203)(1:207)))|208|(1:210)(1:856)|211|(1:213)|214|(1:222)|223|(2:225|(1:227)(1:228))|229|(3:231|(1:233)(1:718)|234)(1:(7:753|(4:755|(1:757)(1:852)|758|759)(1:853)|(6:761|(1:763)(1:850)|764|(3:766|(1:768)(1:844)|769)(3:845|(1:847)(1:849)|848)|770|771)(1:851)|772|(2:774|(4:776|(3:778|(1:780)(1:782)|781)|783|(3:785|(1:787)(1:789)|788))(5:790|(3:792|(1:794)(1:796)|795)|797|(3:799|(1:801)(1:803)|802)|804))|805|(2:807|(6:809|(1:811)|812|(3:814|(1:816)(1:818)|817)|819|(3:821|(1:823)(1:825)|824))(7:826|(1:828)|829|(3:831|(1:833)(1:835)|834)|836|(3:838|(1:840)(1:842)|841)|843)))(2:725|(1:752)(6:737|(1:751)(2:741|(1:743)(1:750))|744|(1:746)(1:749)|747|748)))|235|(1:717)(1:255)|256|(14:258|(1:284)(1:262)|263|(1:267)|268|(1:270)|271|(1:273)|274|(1:276)|277|(1:279)(1:283)|280|(1:282))|(7:(1:287)|288|(1:290)|291|(1:304)(1:295)|296|(1:300))|305|(1:716)(1:309)|310|(3:316|(1:318)(1:320)|319)|321|(3:(1:651)(1:326)|327|(2:328|(1:330)(1:331)))(1:(16:678|679|(2:683|(12:685|686|687|688|689|690|691|692|693|(1:703)(1:697)|698|(2:699|(1:701)(1:702))))|712|686|687|688|689|690|691|692|693|(1:695)|703|698|(3:699|(0)(0)|701))(2:655|(4:660|(1:670)(1:664)|665|(2:666|(1:668)(1:669)))(1:659)))|332|(1:334)|335|336|337|(1:339)(1:649)|340|341|342|343|(2:345|(1:361)(6:349|350|351|352|353|354))|362|363|(4:615|616|(3:618|(2:641|642)|639)|643)|365|(2:613|614)(5:369|(3:603|(1:605)|380)|373|(1:599)(1:379)|380)|381|(8:582|(2:585|586)|587|588|589|(1:591)(1:595)|592|593)(6:385|(2:387|(1:391))|392|393|394|395)|396|397|398|399|400|(9:(8:405|(1:407)|408|(1:410)|411|(1:453)(1:(2:447|(1:449)(1:450))(2:422|(1:424)(2:430|(1:432)(2:433|(3:435|(1:(1:438)(1:440))(1:441)|439)(1:442)))))|425|(2:427|(1:429)))|454|(3:458|(1:(1:467)(2:460|(1:462)(2:463|464)))|(1:466))|468|(3:472|(1:(1:481)(2:474|(1:476)(2:477|478)))|(1:480))|482|(2:488|(1:490))|491|(4:495|(1:497)|498|499))(9:(8:520|(1:522)|523|(4:525|(1:527)|528|(1:530))|531|(1:533)|534|(1:536)(2:537|(1:539)))|540|(4:544|(1:546)|547|548)|549|(4:553|(1:555)|556|557)|558|(4:562|(1:564)|565|566)|567|(1:571))|500|(3:(1:514)(1:509)|510|(1:512)(1:513))|515|516))|1142)|1294|1103|(1:1105)|1279|(1:1281)|1287|1286|1125|(3:1127|1129|(0)(0))|1139|1140|(0)|1142)))|1886|(2:1888|(2:1890|(22:1892|(1:1894)|1050|1051|(0)(0)|1076|(10:1078|1080|1082|1084|1086|1088|1090|1092|(2:1094|1096)|1097)|1098|(0)|1294|1103|(0)|1279|(0)|1287|1286|1125|(0)|1139|1140|(0)|1142)))|1896|(22:1898|(1:1900)|1050|1051|(0)(0)|1076|(0)|1098|(0)|1294|1103|(0)|1279|(0)|1287|1286|1125|(0)|1139|1140|(0)|1142)|1902|(1:1904)|1051|(0)(0)|1076|(0)|1098|(0)|1294|1103|(0)|1279|(0)|1287|1286|1125|(0)|1139|1140|(0)|1142)|1906|(2:1908|(1:1910))|1886|(0)|1896|(0)|1902|(0)|1051|(0)(0)|1076|(0)|1098|(0)|1294|1103|(0)|1279|(0)|1287|1286|1125|(0)|1139|1140|(0)|1142))|1018|1019|(2:1021|1023)|1024|(0)(0)|1037|(0)|1906|(0)|1886|(0)|1896|(0)|1902|(0)|1051|(0)(0)|1076|(0)|1098|(0)|1294|1103|(0)|1279|(0)|1287|1286|1125|(0)|1139|1140|(0)|1142)|82|83|(0)(0)|91|(0)(0)|97|(0)(0)|100|(0)|107|(0)(0)|112|(1:114)|930|932|936|121|(1:123)|(0)(0)|131|(0)|134|135|136|(0)|139|(0)|142|(0)(0)|151|(0)(0)|154|(0)|157|(1:159)|889|164|(0)(0)|167|(1:169)|887|172|173|(1:175)|860|(0)(0)|863|(3:864|(0)(0)|879)|884|208|(0)(0)|211|(0)|214|(68:216|218|220|222|223|(0)|229|(0)(0)|235|(1:237)|717|256|(0)|(0)|305|(1:307)|716|310|(49:312|314|316|(0)(0)|319|321|(0)(0)|332|(0)|335|336|337|(0)(0)|340|341|342|343|(0)|362|363|(0)|365|(1:367)|607|609|611|613|614|381|(1:383)|580|582|(2:585|586)|587|588|589|(0)(0)|592|593|396|397|398|399|400|(0)(0)|500|(6:502|504|(1:507)|514|510|(0)(0))|515|516)|714|314|316|(0)(0)|319|321|(0)(0)|332|(0)|335|336|337|(0)(0)|340|341|342|343|(0)|362|363|(0)|365|(0)|607|609|611|613|614|381|(0)|580|582|(0)|587|588|589|(0)(0)|592|593|396|397|398|399|400|(0)(0)|500|(0)|515|516)|854|218|220|222|223|(0)|229|(0)(0)|235|(0)|717|256|(0)|(0)|305|(0)|716|310|(0)|714|314|316|(0)(0)|319|321|(0)(0)|332|(0)|335|336|337|(0)(0)|340|341|342|343|(0)|362|363|(0)|365|(0)|607|609|611|613|614|381|(0)|580|582|(0)|587|588|589|(0)(0)|592|593|396|397|398|399|400|(0)(0)|500|(0)|515|516) */
    /* JADX WARN: Can't wrap try/catch for region: R(15:(2:678|679)|(2:683|(12:685|686|687|688|689|690|691|692|693|(1:703)(1:697)|698|(2:699|(1:701)(1:702))))|712|686|687|688|689|690|691|692|693|(1:695)|703|698|(3:699|(0)(0)|701)) */
    /* JADX WARN: Can't wrap try/catch for region: R(16:678|679|(2:683|(12:685|686|687|688|689|690|691|692|693|(1:703)(1:697)|698|(2:699|(1:701)(1:702))))|712|686|687|688|689|690|691|692|693|(1:695)|703|698|(3:699|(0)(0)|701)) */
    /* JADX WARN: Code restructure failed: missing block: B:1049:0x062d, code lost:
    
        if (r3.reply_to_msg_id == 0) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1571:0x0b2c, code lost:
    
        if (r42.id == r14) goto L574;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1590:0x0b81, code lost:
    
        if (r51.S != false) goto L594;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1711:0x0f8f, code lost:
    
        if (ug7.T2(r51.i1.k.rich_message.blocks.get(0)) != false) goto L784;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1817:0x0b3a, code lost:
    
        if (dg2.n0(r51.j2) == false) goto L574;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1819:0x0b42, code lost:
    
        if (lw4.k(r51.i1) != false) goto L574;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1895:0x0653, code lost:
    
        if (r2.post_messages == false) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1901:0x065f, code lost:
    
        if (r2.kicked != false) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1905:0x0669, code lost:
    
        if (r51.S == false) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1911:0x0639, code lost:
    
        if (r51.V0 != 0) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:573:0x251b, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:596:0x24b1, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:597:0x24b2, code lost:
    
        r8 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:606:0x2426, code lost:
    
        if (dg2.g(r51.I0, r51.j2) != false) goto L1767;
     */
    /* JADX WARN: Code restructure failed: missing block: B:645:0x2523, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:646:0x2524, code lost:
    
        r14 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:647:0x238d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:706:0x223c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:707:0x223d, code lost:
    
        r8 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:708:0x223f, code lost:
    
        r2 = r42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:709:0x2245, code lost:
    
        pj4.f(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:710:0x2242, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:896:0x1a78, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:897:0x1a79, code lost:
    
        r32 = 36.0f;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1026:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x17d0  */
    /* JADX WARN: Removed duplicated region for block: B:1039:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:1053:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:1078:0x1303  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x17ed  */
    /* JADX WARN: Removed duplicated region for block: B:1100:0x137e  */
    /* JADX WARN: Removed duplicated region for block: B:1105:0x13a8  */
    /* JADX WARN: Removed duplicated region for block: B:1127:0x153f  */
    /* JADX WARN: Removed duplicated region for block: B:1131:0x1550  */
    /* JADX WARN: Removed duplicated region for block: B:1132:0x1559  */
    /* JADX WARN: Removed duplicated region for block: B:1143:0x1597  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x188c  */
    /* JADX WARN: Removed duplicated region for block: B:1158:0x16f8  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x18b0  */
    /* JADX WARN: Removed duplicated region for block: B:1281:0x150a  */
    /* JADX WARN: Removed duplicated region for block: B:1298:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x1977  */
    /* JADX WARN: Removed duplicated region for block: B:1383:0x097e  */
    /* JADX WARN: Removed duplicated region for block: B:1387:0x11e5  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x198b  */
    /* JADX WARN: Removed duplicated region for block: B:1390:0x11f5  */
    /* JADX WARN: Removed duplicated region for block: B:1394:0x0983  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x1990 A[Catch: Exception -> 0x1a78, TryCatch #2 {Exception -> 0x1a78, blocks: (B:136:0x1982, B:139:0x198c, B:141:0x1990, B:142:0x199a, B:144:0x199e), top: B:135:0x1982 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x199e A[Catch: Exception -> 0x1a78, TRY_LEAVE, TryCatch #2 {Exception -> 0x1a78, blocks: (B:136:0x1982, B:139:0x198c, B:141:0x1990, B:142:0x199a, B:144:0x199e), top: B:135:0x1982 }] */
    /* JADX WARN: Removed duplicated region for block: B:1532:0x1171  */
    /* JADX WARN: Removed duplicated region for block: B:1537:0x1182  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x19d9  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x19e2 A[Catch: Exception -> 0x1a76, TryCatch #3 {Exception -> 0x1a76, blocks: (B:147:0x19a6, B:150:0x19ba, B:151:0x19c6, B:154:0x19dc, B:156:0x19e2, B:157:0x19ee, B:159:0x1a01, B:161:0x1a07, B:164:0x1a18, B:166:0x1a1c, B:167:0x1a56, B:169:0x1a5a, B:171:0x1a61, B:172:0x1a6a, B:888:0x1a35), top: B:146:0x19a6 }] */
    /* JADX WARN: Removed duplicated region for block: B:1593:0x0b8f  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x1a01 A[Catch: Exception -> 0x1a76, TryCatch #3 {Exception -> 0x1a76, blocks: (B:147:0x19a6, B:150:0x19ba, B:151:0x19c6, B:154:0x19dc, B:156:0x19e2, B:157:0x19ee, B:159:0x1a01, B:161:0x1a07, B:164:0x1a18, B:166:0x1a1c, B:167:0x1a56, B:169:0x1a5a, B:171:0x1a61, B:172:0x1a6a, B:888:0x1a35), top: B:146:0x19a6 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x1a1c A[Catch: Exception -> 0x1a76, TryCatch #3 {Exception -> 0x1a76, blocks: (B:147:0x19a6, B:150:0x19ba, B:151:0x19c6, B:154:0x19dc, B:156:0x19e2, B:157:0x19ee, B:159:0x1a01, B:161:0x1a07, B:164:0x1a18, B:166:0x1a1c, B:167:0x1a56, B:169:0x1a5a, B:171:0x1a61, B:172:0x1a6a, B:888:0x1a35), top: B:146:0x19a6 }] */
    /* JADX WARN: Removed duplicated region for block: B:1699:0x0d90  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x1a5a A[Catch: Exception -> 0x1a76, TryCatch #3 {Exception -> 0x1a76, blocks: (B:147:0x19a6, B:150:0x19ba, B:151:0x19c6, B:154:0x19dc, B:156:0x19e2, B:157:0x19ee, B:159:0x1a01, B:161:0x1a07, B:164:0x1a18, B:166:0x1a1c, B:167:0x1a56, B:169:0x1a5a, B:171:0x1a61, B:172:0x1a6a, B:888:0x1a35), top: B:146:0x19a6 }] */
    /* JADX WARN: Removed duplicated region for block: B:1712:0x0d94  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x1a9c  */
    /* JADX WARN: Removed duplicated region for block: B:1888:0x0643  */
    /* JADX WARN: Removed duplicated region for block: B:1898:0x0659  */
    /* JADX WARN: Removed duplicated region for block: B:1904:0x0667  */
    /* JADX WARN: Removed duplicated region for block: B:1908:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:1914:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:1969:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:1978:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x1cc5  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x1cf1  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x1cfe  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x1d2a  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x1d52  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x207c  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x20b5  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x213f  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x2193  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x21a6  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x21be  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x21c1  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x21d2  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x22b4  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x22d3 A[Catch: Exception -> 0x2322, TryCatch #14 {Exception -> 0x2322, blocks: (B:337:0x22cd, B:339:0x22d3, B:649:0x231f), top: B:336:0x22cd }] */
    /* JADX WARN: Removed duplicated region for block: B:345:0x2338 A[Catch: Exception -> 0x238d, TryCatch #0 {Exception -> 0x238d, blocks: (B:343:0x2332, B:345:0x2338, B:347:0x233c, B:349:0x2360, B:354:0x2386, B:359:0x2340, B:361:0x2346), top: B:342:0x2332 }] */
    /* JADX WARN: Removed duplicated region for block: B:367:0x23e7 A[Catch: Exception -> 0x24e7, TRY_ENTER, TRY_LEAVE, TryCatch #10 {Exception -> 0x24e7, blocks: (B:616:0x2395, B:618:0x23a7, B:620:0x23ad, B:622:0x23b1, B:624:0x23b9, B:626:0x23bf, B:628:0x23c3, B:630:0x23c7, B:632:0x23cb, B:634:0x23cf, B:636:0x23d3, B:641:0x23dd, B:367:0x23e7, B:371:0x240a, B:375:0x242e, B:377:0x2432, B:379:0x2445, B:383:0x2479, B:387:0x24bc, B:389:0x24cd, B:391:0x24d3, B:582:0x2483, B:585:0x2489, B:603:0x2416, B:605:0x241e, B:609:0x23f1, B:611:0x23f5, B:613:0x23fa), top: B:615:0x2395 }] */
    /* JADX WARN: Removed duplicated region for block: B:383:0x2479 A[Catch: Exception -> 0x24e7, TRY_ENTER, TRY_LEAVE, TryCatch #10 {Exception -> 0x24e7, blocks: (B:616:0x2395, B:618:0x23a7, B:620:0x23ad, B:622:0x23b1, B:624:0x23b9, B:626:0x23bf, B:628:0x23c3, B:630:0x23c7, B:632:0x23cb, B:634:0x23cf, B:636:0x23d3, B:641:0x23dd, B:367:0x23e7, B:371:0x240a, B:375:0x242e, B:377:0x2432, B:379:0x2445, B:383:0x2479, B:387:0x24bc, B:389:0x24cd, B:391:0x24d3, B:582:0x2483, B:585:0x2489, B:603:0x2416, B:605:0x241e, B:609:0x23f1, B:611:0x23f5, B:613:0x23fa), top: B:615:0x2395 }] */
    /* JADX WARN: Removed duplicated region for block: B:402:0x2541  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x2866  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x28a5  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x28ab  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x2762  */
    /* JADX WARN: Removed duplicated region for block: B:584:0x2487 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:591:0x249d  */
    /* JADX WARN: Removed duplicated region for block: B:595:0x24a0  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x2395 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:649:0x231f A[Catch: Exception -> 0x2322, TRY_LEAVE, TryCatch #14 {Exception -> 0x2322, blocks: (B:337:0x22cd, B:339:0x22d3, B:649:0x231f), top: B:336:0x22cd }] */
    /* JADX WARN: Removed duplicated region for block: B:652:0x21f3  */
    /* JADX WARN: Removed duplicated region for block: B:695:0x2254  */
    /* JADX WARN: Removed duplicated region for block: B:701:0x2264 A[LOOP:12: B:699:0x225f->B:701:0x2264, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:702:0x22b0 A[EDGE_INSN: B:702:0x22b0->B:332:0x22b0 BREAK  A[LOOP:12: B:699:0x225f->B:701:0x2264], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:719:0x1d8a  */
    /* JADX WARN: Removed duplicated region for block: B:856:0x1cdc  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x1712  */
    /* JADX WARN: Removed duplicated region for block: B:862:0x1c11  */
    /* JADX WARN: Removed duplicated region for block: B:866:0x1c76  */
    /* JADX WARN: Removed duplicated region for block: B:883:0x1cbe A[EDGE_INSN: B:883:0x1cbe->B:884:0x1cbe BREAK  A[LOOP:13: B:864:0x1c71->B:879:0x1caa], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:885:0x1c32  */
    /* JADX WARN: Removed duplicated region for block: B:888:0x1a35 A[Catch: Exception -> 0x1a76, TryCatch #3 {Exception -> 0x1a76, blocks: (B:147:0x19a6, B:150:0x19ba, B:151:0x19c6, B:154:0x19dc, B:156:0x19e2, B:157:0x19ee, B:159:0x1a01, B:161:0x1a07, B:164:0x1a18, B:166:0x1a1c, B:167:0x1a56, B:169:0x1a5a, B:171:0x1a61, B:172:0x1a6a, B:888:0x1a35), top: B:146:0x19a6 }] */
    /* JADX WARN: Removed duplicated region for block: B:890:0x19db  */
    /* JADX WARN: Removed duplicated region for block: B:895:0x19c4  */
    /* JADX WARN: Removed duplicated region for block: B:899:0x18dc  */
    /* JADX WARN: Removed duplicated region for block: B:908:0x1911  */
    /* JADX WARN: Removed duplicated region for block: B:938:0x1817  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x1772  */
    /* JADX WARN: Removed duplicated region for block: B:950:0x17b1  */
    /* JADX WARN: Removed duplicated region for block: B:952:0x179c  */
    /* JADX WARN: Removed duplicated region for block: B:955:0x1762  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x17a1  */
    /* JADX WARN: Type inference failed for: r0v689 */
    /* JADX WARN: Type inference failed for: r0v690 */
    /* JADX WARN: Type inference failed for: r0v99, types: [android.graphics.drawable.Drawable[]] */
    /* JADX WARN: Type inference failed for: r12v31, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r4v25, types: [android.text.StaticLayout] */
    /* JADX WARN: Type inference failed for: r51v0, types: [android.view.View, yk3] */
    /* JADX WARN: Type inference failed for: r5v250, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r5v251, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r6v115, types: [android.graphics.drawable.Drawable[]] */
    /* JADX WARN: Type inference failed for: r6v122 */
    /* JADX WARN: Type inference failed for: r6v227 */
    /* JADX WARN: Type inference failed for: r6v228 */
    /* JADX WARN: Type inference failed for: r6v229 */
    /* JADX WARN: Type inference failed for: r6v230 */
    /* JADX WARN: Type inference failed for: r7v122, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r7v124, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v57, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r9v67, types: [android.text.SpannableStringBuilder] */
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
        ug7 ug7Var;
        String str5;
        CharSequence charSequence7;
        CharSequence charSequence8;
        CharSequence M2;
        TLRPC.Message message;
        CharSequence charSequence9;
        char c2;
        String str6;
        CharSequence charSequence10;
        boolean V;
        char c3;
        int i5;
        String G;
        CharSequence charSequence11;
        ug7 ug7Var2;
        TLRPC.Message message2;
        String str7;
        int i6;
        CharSequence l;
        CharSequence charSequence12;
        CharSequence y1;
        bw4 bw4Var;
        TLRPC.User user;
        ug7 ug7Var3;
        TLRPC.User user2;
        CharSequence charSequence13;
        CharSequence K;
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
        ug7 ug7Var4;
        boolean z7;
        String str14;
        String str15;
        ep7 s1;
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
        CharSequence j2;
        CharSequence charSequence19;
        int i8;
        boolean z8;
        String str22;
        String str23;
        String str24;
        String str25;
        boolean z9;
        boolean z10;
        ug7 ug7Var5;
        TLRPC.Message message3;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        ug7 ug7Var6;
        int i9;
        int i10;
        int y;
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
        zjd zjdVar;
        float f7;
        boolean z12;
        int max;
        boolean W;
        int M5;
        int i14;
        ImageReceiver[] imageReceiverArr2;
        ug7 ug7Var7;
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
        ug7 ug7Var8;
        zjd zjdVar2;
        float f8;
        int M6;
        int M7;
        zjd zjdVar3;
        int M8;
        StaticLayout staticLayout3;
        CharSequence y13;
        boolean z14;
        CharSequence charSequence24;
        String str26;
        SpannableStringBuilder N;
        if (this.m0) {
            return;
        }
        if (this.Q0 && !this.L4.a() && this.M0 == 0 && this.N0 == 0 && this.k2 == null) {
            return;
        }
        if (!this.u2) {
            boolean z15 = hwa.a;
        }
        j6c.y0[0].setTextSize(cm.M(17.0f));
        j6c.z0[0].setTextSize(cm.M(17.0f));
        j6c.C0[0].setTextSize(cm.M(16.0f));
        j6c.E0[0].setTextSize(cm.M(16.0f));
        boolean z16 = true;
        j6c.y0[1].setTextSize(cm.M(16.0f));
        j6c.z0[1].setTextSize(cm.M(16.0f));
        j6c.C0[1].setTextSize(cm.M(15.0f));
        j6c.E0[1].setTextSize(cm.M(15.0f));
        TextPaint textPaint = j6c.C0[1];
        int u0 = j6c.u0(j6c.c9, this.M4);
        textPaint.linkColor = u0;
        textPaint.setColor(u0);
        this.H0 = true;
        this.O4 = (byte) 18;
        this.P0 = 0;
        String str27 = null;
        CharSequence C1 = (W() || !(this.Q0 || this.S)) ? null : ep7.s1(this.I0).C1(this.K0, getTopicId(), true);
        this.d0 = j6c.C0[this.H0 ? 1 : 0];
        this.J2 = false;
        this.m4 = false;
        this.n4 = false;
        this.o4 = false;
        this.A0 = false;
        this.B0 = false;
        this.s4 = (byte) 0;
        this.C3 = false;
        this.U1 = 0;
        this.V1 = false;
        this.G2 = false;
        boolean z17 = (muc.D(this.i2) || this.x2) ? false : true;
        this.m2 = -1;
        if (!W()) {
            this.k3 = null;
        }
        setOpenBotButton(false);
        if ((this.u2 || hwa.l1) && this.M0 == 0 && !W() && !R()) {
            this.c0 = false;
            i = 2;
        } else {
            this.c0 = true;
            i = 1;
        }
        ug7 ug7Var9 = this.i1;
        if (ug7Var9 != null) {
            ug7Var9.n6(false);
        }
        ug7 ug7Var10 = this.i1;
        CharSequence charSequence25 = ug7Var10 != null ? ug7Var10.v : null;
        if (charSequence25 instanceof Spannable) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence25);
            f2 = 16.0f;
            f = 17.0f;
            for (erc ercVar : (erc[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), erc.class)) {
                spannableStringBuilder.removeSpan(ercVar);
            }
            for (drc drcVar : (drc[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), drc.class)) {
                spannableStringBuilder.removeSpan(drcVar);
            }
            charSequence25 = spannableStringBuilder;
        } else {
            f = 17.0f;
            f2 = 16.0f;
        }
        this.l1 = charSequence25;
        if (this.I) {
            this.C3 = true;
            z = false;
            z17 = false;
        } else {
            z = true;
        }
        tk3 tk3Var = this.J0;
        boolean z18 = z;
        if (tk3Var != null) {
            if (tk3Var.g == 2) {
                this.J2 = true;
                if (this.u2 || hwa.l1) {
                    this.N2 = cm.M(12.5f);
                    if (on6.a0) {
                        this.M2 = (getMeasuredWidth() - cm.M(this.L + 6)) - j6c.X0.getIntrinsicWidth();
                        this.A2 = cm.M(22.0f);
                    } else {
                        this.M2 = cm.M(this.L + 6);
                        this.A2 = j6c.X0.getIntrinsicWidth() + cm.M(this.L + 10);
                    }
                } else {
                    this.N2 = cm.M(16.5f);
                    if (on6.a0) {
                        this.M2 = (getMeasuredWidth() - cm.M(this.L + 4)) - j6c.X0.getIntrinsicWidth();
                        this.A2 = cm.M(18.0f);
                    } else {
                        this.M2 = cm.M(this.L + 4);
                        this.A2 = j6c.X0.getIntrinsicWidth() + cm.M(this.L + 8);
                    }
                }
            } else {
                this.m4 = !this.q1 && tk3Var.i;
                if (this.u2 || hwa.l1) {
                    if (on6.a0) {
                        this.A2 = cm.M(22.0f);
                    } else {
                        this.A2 = cm.M(this.L + 6);
                    }
                } else if (on6.a0) {
                    this.A2 = cm.M(18.0f);
                } else {
                    this.A2 = cm.M(this.L + 4);
                }
            }
            tk3 tk3Var2 = this.J0;
            if (tk3Var2.g == 1) {
                L0 = on6.L0(2131750430);
                tk3 tk3Var3 = this.J0;
                if (tk3Var3.j) {
                    this.d0 = j6c.E0[this.H0 ? 1 : 0];
                    N = N(i, this.i1.v, null);
                    N.setSpan(new bw4(j6c.i9, this.M4), 0, N.length(), 33);
                } else {
                    String str28 = tk3Var3.b;
                    if (str28.length() > 150) {
                        str28 = str28.substring(0, v18.f2);
                    }
                    N = (this.u2 || hwa.l1) ? N(i, str28, L0) : N(i, str28.replace('\n', ' '), L0);
                }
                CharSequence l2 = m14.l(N, j6c.C0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
                z14 = false;
                charSequence24 = l2;
            } else {
                String str29 = tk3Var2.b;
                if (tk3Var2.j) {
                    this.d0 = j6c.E0[this.H0 ? 1 : 0];
                }
                z14 = true;
                L0 = null;
                charSequence24 = str29;
            }
            c = '\n';
            str16 = on6.e1(this.J0.h);
            byte b3 = this.J0.d;
            if (b3 != 0) {
                this.J3 = true;
                str26 = String.format("%d", Integer.valueOf(b3));
            } else {
                this.J3 = false;
                str26 = null;
            }
            tk3 tk3Var4 = this.J0;
            int i16 = tk3Var4.k;
            if (i16 == 2) {
                this.T2 = true;
                this.U2 = true;
                this.V2 = false;
            } else if (i16 == 1) {
                this.T2 = false;
                this.U2 = true;
                this.V2 = false;
            } else {
                this.V2 = false;
                this.T2 = false;
                this.U2 = false;
            }
            this.w3 = false;
            charSequence16 = tk3Var4.a;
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
            if (this.u2 || hwa.l1) {
                if (on6.a0) {
                    this.A2 = cm.M(22.0f);
                } else {
                    this.A2 = cm.M(this.L + 6);
                }
            } else if (on6.a0) {
                this.A2 = cm.M(18.0f);
            } else {
                this.A2 = cm.M(this.L + 4);
            }
            TLRPC.EncryptedChat encryptedChat = this.k2;
            int i17 = this.M0;
            if (encryptedChat != null) {
                if (i17 == 0) {
                    this.J2 = true;
                    if (this.u2 || hwa.l1) {
                        this.N2 = cm.M(12.5f);
                        if (on6.a0) {
                            this.M2 = (getMeasuredWidth() - cm.M(this.L + 6)) - j6c.X0.getIntrinsicWidth();
                            this.A2 = cm.M(22.0f);
                        } else {
                            this.M2 = cm.M(this.L + 6);
                            this.A2 = j6c.X0.getIntrinsicWidth() + cm.M(this.L + 10);
                        }
                    } else {
                        this.N2 = cm.M(16.5f);
                        if (on6.a0) {
                            this.M2 = (getMeasuredWidth() - cm.M(this.L + 4)) - j6c.X0.getIntrinsicWidth();
                            this.A2 = cm.M(18.0f);
                        } else {
                            this.M2 = cm.M(this.L + 4);
                            this.A2 = j6c.X0.getIntrinsicWidth() + cm.M(this.L + 8);
                        }
                    }
                }
            } else if (i17 == 0 && !this.S) {
                TLRPC.Chat chat3 = this.j2;
                if (chat3 != null) {
                    long c4 = gl3.c(chat3);
                    TLRPC.Chat chat4 = this.j2;
                    if (chat4.scam) {
                        this.s4 = (byte) 1;
                        j6c.d1.a();
                    } else if (chat4.fake) {
                        this.s4 = (byte) 2;
                        j6c.e1.a();
                    } else if (gl3.f(chat4.emoji_status) != 0) {
                        this.o4 = true;
                        this.G2 = true;
                        pm pmVar = this.q4;
                        pmVar.a = on6.a0;
                        pmVar.j(gl3.f(this.j2.emoji_status), false);
                        this.q4.m(gl3.A(this.j2.emoji_status), false);
                    } else {
                        boolean z19 = this.q1;
                        this.m4 = !z19 && this.j2.verified;
                        this.n4 = (z19 || this.j2.bot_verification_icon == 0) ? false : true;
                    }
                    charSequence = charSequence25;
                    j = c4;
                    str = "%d";
                } else {
                    TLRPC.User user3 = this.i2;
                    if (user3 != null) {
                        j = gl3.c(user3);
                        TLRPC.User user4 = this.i2;
                        if (user4.scam) {
                            this.s4 = (byte) 1;
                            j6c.d1.a();
                        } else if (user4.fake) {
                            this.s4 = (byte) 2;
                            j6c.e1.a();
                        } else {
                            if (this.k2 == null) {
                                charSequence = charSequence25;
                                if (gl3.B(this.K0)) {
                                    str = "%d";
                                } else {
                                    str = "%d";
                                    if (ep7.s1(this.I0).r2(this.i2.id)) {
                                        this.s4 = (byte) 3;
                                        j6c.f1.a();
                                        if (this.s4 != 3) {
                                            ep7.s1(this.I0);
                                            if (ep7.F2(this.i2)) {
                                                long j3 = ztc.h(this.I0).n;
                                                long j4 = this.i2.id;
                                                if (j3 != j4 && j4 != 0) {
                                                    z2 = true;
                                                    this.o4 = z2;
                                                    if (z2) {
                                                        Long i18 = muc.i(this.i2);
                                                        pm pmVar2 = this.q4;
                                                        pmVar2.a = on6.a0;
                                                        if (i18 != null) {
                                                            this.G2 = true;
                                                            pmVar2.j(i18.longValue(), false);
                                                            this.q4.m(gl3.A(this.i2.emoji_status), false);
                                                        } else {
                                                            this.G2 = true;
                                                            pmVar2.g(q09.d().e, false);
                                                            this.q4.m(false, false);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        z2 = false;
                                        this.o4 = z2;
                                        if (z2) {
                                        }
                                    }
                                }
                            } else {
                                str = "%d";
                                charSequence = charSequence25;
                            }
                            boolean z20 = this.q1;
                            this.m4 = !z20 && this.i2.verified;
                            this.n4 = (z20 || muc.D(this.i2) || this.i2.bot_verification_icon == 0) ? false : true;
                            if (this.s4 != 3) {
                            }
                            z2 = false;
                            this.o4 = z2;
                            if (z2) {
                            }
                        }
                        str = "%d";
                        charSequence = charSequence25;
                        if (this.s4 != 3) {
                        }
                        z2 = false;
                        this.o4 = z2;
                        if (z2) {
                        }
                    } else {
                        str = "%d";
                        charSequence = charSequence25;
                        j = 0;
                    }
                }
                if (j != 0 && this.n4) {
                    this.r4.j(j, false);
                }
                i2 = this.U0;
                if (i2 == 0 && (ug7Var6 = this.i1) != null) {
                    i2 = ug7Var6.k.date;
                }
                if (!this.S) {
                    boolean z21 = l47.d0(this.I0).U(this.K0, (long) getTopicId()) != null;
                    this.n2 = z21;
                    TLRPC.DraftMessage T = !z21 ? l47.d0(this.I0).T(this.K0, getTopicId()) : null;
                    this.o2 = T;
                    if (T != null && TextUtils.isEmpty(T.message)) {
                        this.o2 = null;
                    }
                } else if (this.Q0 || this.v0) {
                    boolean z22 = l47.d0(this.I0).U(this.K0, (long) getTopicId()) != null;
                    this.n2 = z22;
                    this.o2 = !z22 ? l47.d0(this.I0).T(this.K0, 0L) : null;
                } else {
                    this.n2 = false;
                    this.o2 = null;
                }
                if (!this.n2) {
                    TLRPC.DraftMessage draftMessage2 = this.o2;
                    if (draftMessage2 != null) {
                        if (draftMessage2 != null && TextUtils.isEmpty(draftMessage2.message)) {
                            TLRPC.DraftMessage draftMessage3 = this.o2;
                            if (draftMessage3.rich_message == null) {
                                TLRPC.InputReplyTo inputReplyTo = draftMessage3.reply_to;
                                if (inputReplyTo != null) {
                                }
                                this.o2 = null;
                                this.n2 = false;
                                str2 = "d ";
                                if (!W()) {
                                    this.o2 = null;
                                    this.n2 = false;
                                    this.b0 = true;
                                    i0();
                                    L0 = dg2.p0(this.j2) ? null : cm.V(getMessageNameString());
                                    if (dg2.p0(this.j2)) {
                                        if (i == 1) {
                                            i = 2;
                                        }
                                        L0 = null;
                                        if (i == 3) {
                                            i = 4;
                                        }
                                    }
                                    charSequence5 = O();
                                    ug7 ug7Var11 = this.i1;
                                    String Q = this.i1 != null ? Q(i, L0, ug7Var11 != null ? ep7.s1(ug7Var11.K1).E1(this.i1.k.restriction_reason) : null, true) : "";
                                    String str30 = Q;
                                    if (this.h0) {
                                        int length = Q.length();
                                        str30 = Q;
                                        str30 = Q;
                                        if (length >= 0 && L0 != null) {
                                            ?? valueOf = SpannableStringBuilder.valueOf(Q);
                                            valueOf.setSpan(new bw4(j6c.R8, this.M4), 0, Math.min(valueOf.length(), L0.length() + 1), 0);
                                            str30 = valueOf;
                                        }
                                    }
                                    this.d0 = j6c.C0[this.H0 ? 1 : 0];
                                    str3 = null;
                                    z5 = z18;
                                    charSequence4 = "";
                                    i4 = -1;
                                    str27 = str30;
                                } else if (TextUtils.isEmpty(this.L0)) {
                                    if (C1 != null) {
                                        this.l2 = C1;
                                        int intValue = ep7.s1(this.I0).D1(this.K0, getTopicId()).intValue();
                                        this.m2 = intValue;
                                        ujb s0 = j6c.s0(intValue);
                                        int M9 = s0 != null ? cm.M(3.0f) + s0.getIntrinsicWidth() : 0;
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                        CharSequence replace = TextUtils.replace(C1, new String[]{"..."}, new String[]{""});
                                        i3 = this.m2 == 5 ? replace.toString().indexOf("**oo**") : -1;
                                        if (i3 >= 0) {
                                            spannableStringBuilder2.append(replace).setSpan(new wk3(j6c.s0(this.m2).getIntrinsicWidth()), i3, i3 + 6, 0);
                                        } else {
                                            spannableStringBuilder2.append((CharSequence) " ").append(replace).setSpan(new wk3(M9), 0, 1, 0);
                                        }
                                        z3 = false;
                                        charSequence2 = spannableStringBuilder2;
                                    } else {
                                        this.l2 = null;
                                        this.m2 = -1;
                                        z3 = true;
                                        charSequence2 = "";
                                        i3 = -1;
                                    }
                                    if (this.n2 || this.o2 != null) {
                                        str3 = null;
                                        L0 = on6.L0(2131751301);
                                        TLRPC.DraftMessage draftMessage4 = this.o2;
                                        if (draftMessage4 == null || !TextUtils.isEmpty(draftMessage4.message) || this.o2.rich_message != null) {
                                            TLRPC.DraftMessage draftMessage5 = this.o2;
                                            if (draftMessage5 != null && (richMessage = draftMessage5.rich_message) != null) {
                                                charSequence3 = ug7.e0(richMessage, v18.f2);
                                            } else if (this.n2) {
                                                charSequence3 = on6.L0(2131753967);
                                            } else if (draftMessage5 != null) {
                                                String str31 = draftMessage5.message;
                                                int length2 = str31.length();
                                                charSequence3 = str31;
                                                if (length2 > 150) {
                                                    charSequence3 = str31.subSequence(0, v18.f2);
                                                }
                                            } else {
                                                charSequence3 = "";
                                            }
                                            SpannableString spannableString = new SpannableString(charSequence3);
                                            TLRPC.DraftMessage draftMessage6 = this.o2;
                                            if (draftMessage6 != null) {
                                                l47.i(draftMessage6, spannableString);
                                                TLRPC.DraftMessage draftMessage7 = this.o2;
                                                if (draftMessage7 != null && (arrayList = draftMessage7.entities) != null) {
                                                    TextPaint textPaint2 = this.d0;
                                                    l47.a(arrayList, spannableString, textPaint2 == null ? null : textPaint2.getFontMetricsInt());
                                                }
                                            } else if (this.n2) {
                                                spannableString.setSpan(new bw4(j6c.j9, this.M4), 0, spannableString.length(), 33);
                                            }
                                            SpannableStringBuilder N2 = N(i, cm.M2(spannableString), L0);
                                            if ((this.u2 || hwa.l1) && !R()) {
                                                z4 = false;
                                            } else {
                                                z4 = false;
                                                N2.setSpan(new bw4(j6c.d9, this.M4), 0, L0.length() + 1, 33);
                                            }
                                            charSequence6 = m14.l(N2, j6c.C0[this.H0 ? 1 : 0].getFontMetricsInt(), z4);
                                        } else if ((this.u2 || hwa.l1) && !R()) {
                                            charSequence4 = charSequence2;
                                            i4 = i3;
                                            z5 = z18;
                                            charSequence5 = "";
                                            str27 = null;
                                            z16 = false;
                                        } else {
                                            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(L0);
                                            valueOf2.setSpan(new bw4(j6c.d9, this.M4), 0, L0.length(), 33);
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
                                        if (this.k1) {
                                            this.d0 = j6c.E0[this.H0 ? 1 : 0];
                                            Z = on6.L0(2131748979);
                                        } else {
                                            ug7 ug7Var12 = this.i1;
                                            if (ug7Var12 != null) {
                                                String E1 = ep7.s1(ug7Var12.K1).E1(this.i1.k.restriction_reason);
                                                long a1 = this.i1.a1();
                                                boolean D = gl3.D(a1);
                                                str3 = null;
                                                int i19 = this.I0;
                                                if (D) {
                                                    ep7.s1(i19).X1(Long.valueOf(a1));
                                                    M0 = null;
                                                } else {
                                                    M0 = ep7.s1(i19).M0(Long.valueOf(-a1));
                                                }
                                                this.O3 = true;
                                                if (this.m1 == 0 && this.K0 > 0 && this.i1.T3() && (tL_messageReactions = this.i1.k.reactions) != null && (arrayList2 = tL_messageReactions.recent_reactions) != null && !arrayList2.isEmpty() && this.Y0 > 0) {
                                                    TLRPC.MessagePeerReaction messagePeerReaction = this.i1.k.reactions.recent_reactions.get(0);
                                                    if (messagePeerReaction.unread) {
                                                        long j5 = messagePeerReaction.peer_id.user_id;
                                                        if (j5 != 0) {
                                                            chat2 = M0;
                                                            if (j5 != ztc.h(this.I0).n) {
                                                                vk9 d = vk9.d(messagePeerReaction.reaction);
                                                                this.d0 = j6c.E0[this.H0 ? 1 : 0];
                                                                String str32 = d.f;
                                                                z6 = true;
                                                                if (str32 != null) {
                                                                    str4 = on6.Z(2131746009, str32);
                                                                } else {
                                                                    String Z2 = on6.Z(2131746009, "**reaction**");
                                                                    int indexOf = Z2.indexOf("**reaction**");
                                                                    ?? spannableStringBuilder3 = new SpannableStringBuilder(Z2.replace("**reaction**", "d"));
                                                                    long j6 = d.g;
                                                                    TextPaint textPaint3 = this.d0;
                                                                    spannableStringBuilder3.setSpan(new cn(j6, textPaint3 == null ? null : textPaint3.getFontMetricsInt()), indexOf, indexOf + 1, 0);
                                                                    str4 = spannableStringBuilder3;
                                                                    z6 = true;
                                                                }
                                                                if (z6) {
                                                                    charSequence8 = str4;
                                                                } else {
                                                                    int i20 = this.m1;
                                                                    if (i20 == 2) {
                                                                        TLRPC.Chat chat5 = this.j2;
                                                                        if (chat5 != null) {
                                                                            if (dg2.T(chat5)) {
                                                                                TLRPC.Chat chat6 = this.j2;
                                                                                if (!chat6.megagroup) {
                                                                                    int i21 = chat6.participants_count;
                                                                                    str11 = i21 != 0 ? on6.I(i21, "Subscribers") : !dg2.t0(chat6) ? on6.L0(2131752293).toLowerCase() : on6.L0(2131752282).toLowerCase();
                                                                                }
                                                                            }
                                                                            TLRPC.Chat chat7 = this.j2;
                                                                            int i22 = chat7.participants_count;
                                                                            str11 = i22 != 0 ? on6.I(i22, "Members") : chat7.has_geo ? on6.L0(2131748324) : !dg2.t0(chat7) ? on6.L0(2131748323).toLowerCase() : on6.L0(2131748320).toLowerCase();
                                                                        } else {
                                                                            str11 = "";
                                                                        }
                                                                        this.O3 = false;
                                                                        str9 = str11;
                                                                    } else if (i20 == 3 && muc.D(this.i2)) {
                                                                        bp3 bp3Var = this.G4;
                                                                        str9 = on6.L0((bp3Var == null || !bp3Var.S0) ? 2131745500 : 2131745499);
                                                                    } else {
                                                                        boolean z23 = this.u2;
                                                                        if (!z23 && !hwa.l1 && this.N0 != 0) {
                                                                            K = M();
                                                                        } else if (z23 || hwa.l1 || this.M0 == 0) {
                                                                            ug7 ug7Var13 = this.i1;
                                                                            if (!(ug7Var13.k instanceof TLRPC.TL_messageService) || (ug7.I4(ug7Var13) && !(this.i1.k.action instanceof TLRPC.TL_messageActionTopicCreate))) {
                                                                                this.b0 = true;
                                                                                i0();
                                                                                String V3 = (this.u0 || (user2 = this.i2) == null || !user2.self || this.i1.T3()) ? null : cm.V(getMessageNameString());
                                                                                if ((!this.u0 || (user = this.i2) == null || user.self || (ug7Var3 = this.i1) == null || !ug7Var3.T3()) && V3 == null && ((ug7Var = this.i1) == null || (message2 = ug7Var.k) == null || message2.guestchat_via_from == null)) {
                                                                                    TLRPC.Chat chat8 = this.j2;
                                                                                    if (chat8 != null) {
                                                                                        long j7 = chat8.id;
                                                                                        if (j7 > 0) {
                                                                                            str5 = "d ";
                                                                                            if (chat2 != null) {
                                                                                            }
                                                                                            if (dg2.T(chat8)) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    str5 = "d ";
                                                                                    TLRPC.User user5 = this.i2;
                                                                                    if (user5 == null || user5.id != 489000 || (ug7Var2 = this.i1) == null || ug7Var2.X0() == null) {
                                                                                        boolean isEmpty = TextUtils.isEmpty(E1);
                                                                                        CharSequence charSequence27 = E1;
                                                                                        if (isEmpty) {
                                                                                            boolean I4 = ug7.I4(this.i1);
                                                                                            ug7 ug7Var14 = this.i1;
                                                                                            if (I4) {
                                                                                                CharSequence charSequence28 = ug7Var14.w;
                                                                                                if (charSequence28 != null) {
                                                                                                    charSequence11 = charSequence28;
                                                                                                    if (ug7Var14.k.action instanceof TLRPC.TL_messageActionTopicCreate) {
                                                                                                        charSequence11 = charSequence28;
                                                                                                    }
                                                                                                    charSequence27 = charSequence11;
                                                                                                    if (ug7Var14.i2[0] instanceof iw4) {
                                                                                                        TLRPC.TL_forumTopic f9 = ep7.s1(this.I0).m4.f(-this.i1.A0(), ug7.d2(this.I0, this.i1.k, true));
                                                                                                        charSequence27 = charSequence11;
                                                                                                        if (f9 != null) {
                                                                                                            ((iw4) this.i1.i2[0]).b(f9.icon_color);
                                                                                                            charSequence27 = charSequence11;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                charSequence11 = ug7Var14.v;
                                                                                                charSequence27 = charSequence11;
                                                                                                if (ug7Var14.i2[0] instanceof iw4) {
                                                                                                }
                                                                                            } else {
                                                                                                TLRPC.MessageMedia messageMedia = ug7Var14.k.media;
                                                                                                if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && (messageMedia.photo instanceof TLRPC.TL_photoEmpty) && messageMedia.ttl_seconds != 0) {
                                                                                                    charSequence27 = on6.L0(2131753932);
                                                                                                } else {
                                                                                                    if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                                                                                        TLRPC.Document document = messageMedia.document;
                                                                                                        if (((document instanceof TLRPC.TL_documentEmpty) || document == null) && messageMedia.ttl_seconds != 0) {
                                                                                                            charSequence27 = messageMedia.voice ? on6.L0(2131753914) : messageMedia.round ? on6.L0(2131753925) : on6.L0(2131753917);
                                                                                                        }
                                                                                                    }
                                                                                                    String str33 = "🎧 ";
                                                                                                    if (getCaptionMessage() == null || (this.i1.k.media instanceof TLRPC.TL_messageMediaPoll)) {
                                                                                                        ug7 ug7Var15 = this.i1;
                                                                                                        TLRPC.Message message4 = ug7Var15.k;
                                                                                                        TLRPC.MessageMedia messageMedia2 = message4.media;
                                                                                                        if (messageMedia2 instanceof TLRPC.TL_messageMediaPaidMedia) {
                                                                                                            int size = ((TLRPC.TL_messageMediaPaidMedia) messageMedia2).extended_media.size();
                                                                                                            if (this.V1) {
                                                                                                                i5 = 1;
                                                                                                                c3 = 0;
                                                                                                                G = size > 1 ? on6.G(size, "Media", new Object[0]) : on6.L0(2131753918);
                                                                                                            } else {
                                                                                                                c3 = 0;
                                                                                                                i5 = 1;
                                                                                                                G = size > 1 ? on6.G(size, "Photos", new Object[0]) : on6.L0(2131753933);
                                                                                                            }
                                                                                                            Object[] objArr = new Object[i5];
                                                                                                            objArr[c3] = G;
                                                                                                            SpannableStringBuilder b1 = fhb.b1(on6.Z(2131753934, objArr));
                                                                                                            this.d0 = j6c.E0[this.H0 ? 1 : 0];
                                                                                                            charSequence27 = b1;
                                                                                                        } else if (this.U1 > 1) {
                                                                                                            boolean z24 = this.V1;
                                                                                                            ArrayList arrayList3 = this.j1;
                                                                                                            String G2 = z24 ? on6.G(arrayList3 == null ? 0 : arrayList3.size(), "Media", new Object[0]) : on6.G(arrayList3 == null ? 0 : arrayList3.size(), "Photos", new Object[0]);
                                                                                                            this.d0 = j6c.E0[this.H0 ? 1 : 0];
                                                                                                            charSequence27 = G2;
                                                                                                        } else {
                                                                                                            if (messageMedia2 instanceof TLRPC.TL_messageMediaGiveaway) {
                                                                                                                TLRPC.MessageFwdHeader messageFwdHeader = message4.fwd_from;
                                                                                                                if (messageFwdHeader != null) {
                                                                                                                    TLRPC.Peer peer = messageFwdHeader.from_id;
                                                                                                                    if (peer instanceof TLRPC.TL_peerChannel) {
                                                                                                                        V = dg2.U(this.I0, peer.channel_id);
                                                                                                                        charSequence10 = on6.L0(!V ? 2131753469 : 2131753463);
                                                                                                                    }
                                                                                                                }
                                                                                                                V = dg2.V(this.j2);
                                                                                                                charSequence10 = on6.L0(!V ? 2131753469 : 2131753463);
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaGiveawayResults) {
                                                                                                                charSequence10 = on6.L0(2131753379);
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaPoll) {
                                                                                                                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia2;
                                                                                                                TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_messageMediaPoll.poll.question;
                                                                                                                if (tL_textWithEntities2 == null || tL_textWithEntities2.entities == null) {
                                                                                                                    charSequence10 = fl3.a(R.drawable.dialog_media_poll_20, tL_textWithEntities2.text, false);
                                                                                                                } else {
                                                                                                                    SpannableString spannableString2 = new SpannableString(tL_messageMediaPoll.poll.question.text);
                                                                                                                    TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_messageMediaPoll.poll.question;
                                                                                                                    l47.h(tL_textWithEntities3.entities, tL_textWithEntities3.text, spannableString2, -1);
                                                                                                                    l47.a(tL_messageMediaPoll.poll.question.entities, spannableString2, j6c.C0[this.H0 ? 1 : 0].getFontMetricsInt());
                                                                                                                    charSequence10 = fl3.a(R.drawable.dialog_media_poll_20, spannableString2, false);
                                                                                                                }
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                                                                                                                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia2;
                                                                                                                TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_messageMediaToDo.todo.title;
                                                                                                                if (tL_textWithEntities4 == null || tL_textWithEntities4.entities == null) {
                                                                                                                    charSequence10 = fl3.a(R.drawable.dialog_media_checklist_20, tL_textWithEntities4.text, false);
                                                                                                                } else {
                                                                                                                    SpannableString spannableString3 = new SpannableString(tL_messageMediaToDo.todo.title.text);
                                                                                                                    TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_messageMediaToDo.todo.title;
                                                                                                                    l47.h(tL_textWithEntities5.entities, tL_textWithEntities5.text, spannableString3, -1);
                                                                                                                    l47.a(tL_messageMediaToDo.todo.title.entities, spannableString3, j6c.C0[this.H0 ? 1 : 0].getFontMetricsInt());
                                                                                                                    charSequence10 = fl3.a(R.drawable.dialog_media_checklist_20, spannableString3, false);
                                                                                                                }
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaGame) {
                                                                                                                charSequence10 = fl3.a(R.drawable.dialog_media_game_20, messageMedia2.game.title, false);
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaInvoice) {
                                                                                                                charSequence10 = messageMedia2.title;
                                                                                                            } else if (ug7Var15.D == 14) {
                                                                                                                charSequence10 = ny6.n("🎧 ", ug7Var15.x1(true), " - ", this.i1.z1(true));
                                                                                                            } else if (!(messageMedia2 instanceof TLRPC.TL_messageMediaStory) || !messageMedia2.via_mention) {
                                                                                                                if (!ug7Var15.v2() || TextUtils.isEmpty(this.i1.k.message)) {
                                                                                                                    SpannableString spannableString4 = new SpannableString(charSequence);
                                                                                                                    ug7 ug7Var16 = this.i1;
                                                                                                                    if (ug7Var16 != null) {
                                                                                                                        ug7Var16.b6();
                                                                                                                    }
                                                                                                                    ug7 ug7Var17 = this.i1;
                                                                                                                    Pattern pattern = l47.X1;
                                                                                                                    l47.h(ug7Var17.k.entities, ug7Var17.v, spannableString4, v18.m4);
                                                                                                                    ug7 ug7Var18 = this.i1;
                                                                                                                    if (ug7Var18 != null && (message = ug7Var18.k) != null) {
                                                                                                                        ArrayList<TLRPC.MessageEntity> arrayList4 = message.entities;
                                                                                                                        TextPaint textPaint4 = this.d0;
                                                                                                                        l47.a(arrayList4, spannableString4, textPaint4 == null ? null : textPaint4.getFontMetricsInt());
                                                                                                                    }
                                                                                                                    charSequence9 = spannableString4;
                                                                                                                    if (this.i1.U4()) {
                                                                                                                        charSequence9 = spannableString4;
                                                                                                                        if (TextUtils.isEmpty(this.i1.k.message)) {
                                                                                                                            charSequence9 = new SpannableStringBuilder(l0()).append((CharSequence) spannableString4);
                                                                                                                        }
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    CharSequence charSequence29 = this.i1.c2;
                                                                                                                    int measuredWidth = getMeasuredWidth() - cm.M(this.L + 23);
                                                                                                                    ug7 ug7Var19 = this.i1;
                                                                                                                    charSequence9 = charSequence29;
                                                                                                                    if (ug7Var19.b2) {
                                                                                                                        charSequence9 = cm.R(charSequence29, (String) ug7Var19.a2.get(0), measuredWidth, this.d0);
                                                                                                                    }
                                                                                                                }
                                                                                                                cm.y1(charSequence9, this.i1.a2, this.M4);
                                                                                                                charSequence10 = charSequence9;
                                                                                                            } else if (ug7Var15.S3()) {
                                                                                                                TLRPC.User X1 = ep7.s1(this.I0).X1(Long.valueOf(this.i1.A0()));
                                                                                                                if (X1 != null) {
                                                                                                                    str6 = muc.j(X1);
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
                                                                                                                charSequence10 = on6.Z(2131743960, objArr2);
                                                                                                            } else {
                                                                                                                charSequence10 = on6.L0(2131744137);
                                                                                                            }
                                                                                                            ug7 ug7Var20 = this.i1;
                                                                                                            if (ug7Var20.k.media == null || ug7Var20.K3()) {
                                                                                                                TL_iv.RichMessage richMessage2 = this.i1.k.rich_message;
                                                                                                                charSequence27 = charSequence10;
                                                                                                                if (richMessage2 != null) {
                                                                                                                    charSequence27 = charSequence10;
                                                                                                                    if (richMessage2.blocks.size() == 1) {
                                                                                                                        charSequence27 = charSequence10;
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                            this.d0 = j6c.E0[this.H0 ? 1 : 0];
                                                                                                            charSequence27 = charSequence10;
                                                                                                        }
                                                                                                    } else {
                                                                                                        ug7 captionMessage = getCaptionMessage();
                                                                                                        CharSequence charSequence30 = captionMessage.z;
                                                                                                        if (charSequence30 == null) {
                                                                                                            charSequence30 = captionMessage.k.message;
                                                                                                        }
                                                                                                        if (captionMessage.U4()) {
                                                                                                            str33 = l0();
                                                                                                        } else if (!this.b0) {
                                                                                                            str33 = "";
                                                                                                        } else if (captionMessage.M4()) {
                                                                                                            str33 = "📹 ";
                                                                                                        } else if (captionMessage.U4()) {
                                                                                                            str33 = "🎤 ";
                                                                                                        } else if (!captionMessage.N3()) {
                                                                                                            str33 = captionMessage.V3() ? "🖼 " : "📎 ";
                                                                                                        }
                                                                                                        if (!captionMessage.v2() || TextUtils.isEmpty(captionMessage.k.message)) {
                                                                                                            SpannableString spannableString5 = new SpannableString(charSequence30);
                                                                                                            if (captionMessage.k != null) {
                                                                                                                captionMessage.b6();
                                                                                                                l47.h(captionMessage.k.entities, charSequence30, spannableString5, v18.m4);
                                                                                                                ArrayList<TLRPC.MessageEntity> arrayList5 = captionMessage.k.entities;
                                                                                                                TextPaint textPaint5 = this.d0;
                                                                                                                l47.a(arrayList5, spannableString5, textPaint5 == null ? null : textPaint5.getFontMetricsInt());
                                                                                                            }
                                                                                                            charSequence27 = new SpannableStringBuilder(str33).append((CharSequence) spannableString5);
                                                                                                        } else {
                                                                                                            CharSequence charSequence31 = captionMessage.c2;
                                                                                                            int measuredWidth2 = getMeasuredWidth() - cm.M(this.L + 47);
                                                                                                            if (this.c0) {
                                                                                                                measuredWidth2 = (int) (measuredWidth2 - this.d0.measureText(": "));
                                                                                                            }
                                                                                                            if (measuredWidth2 > 0 && captionMessage.b2) {
                                                                                                                charSequence31 = cm.R(charSequence31, (String) captionMessage.a2.get(0), measuredWidth2, this.d0);
                                                                                                            }
                                                                                                            charSequence27 = new SpannableStringBuilder(str33).append(charSequence31);
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        if (this.i1.j4()) {
                                                                                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(charSequence27);
                                                                                            str2 = str5;
                                                                                            spannableStringBuilder4.insert(0, (CharSequence) str2);
                                                                                            spannableStringBuilder4.setSpan(new mq2(getContext().getDrawable(R.drawable.msg_mini_replystory).mutate()), 0, 1, 0);
                                                                                            charSequence7 = spannableStringBuilder4;
                                                                                        } else {
                                                                                            str2 = str5;
                                                                                            charSequence7 = charSequence27;
                                                                                        }
                                                                                        CharSequence charSequence32 = charSequence7;
                                                                                        if (this.U1 > 0) {
                                                                                            if (!this.i1.v2() || TextUtils.isEmpty(this.i1.k.message)) {
                                                                                                int length3 = charSequence7.length();
                                                                                                CharSequence charSequence33 = charSequence7;
                                                                                                if (length3 > 150) {
                                                                                                    charSequence33 = charSequence7.subSequence(0, v18.f2);
                                                                                                }
                                                                                                M2 = cm.M2(charSequence33);
                                                                                            } else {
                                                                                                M2 = this.i1.c2;
                                                                                                int measuredWidth3 = getMeasuredWidth() - cm.M((((this.O4 + 2) * this.U1) + (this.L + 23)) + 3);
                                                                                                ug7 ug7Var21 = this.i1;
                                                                                                if (ug7Var21.b2) {
                                                                                                    M2 = cm.R(M2, (String) ug7Var21.a2.get(0), measuredWidth3, this.d0);
                                                                                                }
                                                                                            }
                                                                                            CharSequence spannableStringBuilder5 = !(M2 instanceof SpannableStringBuilder) ? new SpannableStringBuilder(M2) : M2;
                                                                                            SpannableStringBuilder spannableStringBuilder6 = (SpannableStringBuilder) spannableStringBuilder5;
                                                                                            spannableStringBuilder6.insert(0, (CharSequence) " ");
                                                                                            spannableStringBuilder6.setSpan(new wk3(cm.M(((this.O4 + 2) * this.U1) + 3)), 0, 1, 33);
                                                                                            m14.l(spannableStringBuilder6, j6c.C0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                            CharSequence charSequence34 = spannableStringBuilder5;
                                                                                            if (this.i1.v2()) {
                                                                                                CharSequence y14 = cm.y1(spannableStringBuilder6, this.i1.a2, this.M4);
                                                                                                charSequence34 = spannableStringBuilder5;
                                                                                                if (y14 != null) {
                                                                                                    charSequence34 = y14;
                                                                                                }
                                                                                            }
                                                                                            z3 = false;
                                                                                            charSequence32 = charSequence34;
                                                                                        }
                                                                                        charSequence8 = charSequence32;
                                                                                        if (this.i1.o3()) {
                                                                                            charSequence8 = charSequence32;
                                                                                            if (this.i1.u5()) {
                                                                                                this.A0 = true;
                                                                                                SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder(charSequence32);
                                                                                                spannableStringBuilder7.insert(0, (CharSequence) str2);
                                                                                                mq2 mq2Var = new mq2(getContext().getDrawable(R.drawable.mini_forwarded).mutate());
                                                                                                mq2Var.x = 0.9f;
                                                                                                spannableStringBuilder7.setSpan(mq2Var, 0, 1, 0);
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
                                                                                String V4 = cm.V(V3);
                                                                                TLRPC.Chat chat9 = this.j2;
                                                                                if (chat9 != null && chat9.forum && !this.S && !this.R) {
                                                                                    CharSequence i24 = ep7.s1(this.I0).m4.i(this.j2, this.i1, this.d0);
                                                                                    if (!TextUtils.isEmpty(i24)) {
                                                                                        SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder("-");
                                                                                        mq2 mq2Var2 = new mq2(a.b.getDrawable(R.drawable.msg_mini_forumarrow).mutate());
                                                                                        if (!this.u2 && !hwa.l1) {
                                                                                            i23 = j6c.e9;
                                                                                        }
                                                                                        mq2Var2.a(i23);
                                                                                        spannableStringBuilder8.setSpan(mq2Var2, 0, 1, 0);
                                                                                        ?? spannableStringBuilder9 = new SpannableStringBuilder();
                                                                                        spannableStringBuilder9.append(V4).append((CharSequence) spannableStringBuilder8).append(i24);
                                                                                        str7 = spannableStringBuilder9;
                                                                                        SpannableStringBuilder Q2 = Q(i, str7, E1, false);
                                                                                        if (!this.R || ((this.u2 || hwa.l1) && (this.M0 == 0 || Q2.length() <= 0))) {
                                                                                            i6 = 0;
                                                                                        } else {
                                                                                            try {
                                                                                                bw4Var = new bw4(j6c.e9, this.M4);
                                                                                                i6 = str7.length() + 1;
                                                                                            } catch (Exception e) {
                                                                                                e = e;
                                                                                                i6 = 0;
                                                                                            }
                                                                                            try {
                                                                                                Q2.setSpan(bw4Var, 0, i6, 33);
                                                                                            } catch (Exception e2) {
                                                                                                e = e2;
                                                                                                pj4.f(e);
                                                                                                l = m14.l(Q2, j6c.C0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                                if (this.i1.v2()) {
                                                                                                }
                                                                                                if (this.U1 > 0) {
                                                                                                }
                                                                                                charSequence12 = l;
                                                                                                str8 = str7;
                                                                                                z3 = false;
                                                                                                charSequence14 = charSequence12;
                                                                                                str10 = str8;
                                                                                                if (this.N0 == 0) {
                                                                                                }
                                                                                                CharSequence charSequence35 = charSequence14;
                                                                                                charSequence4 = charSequence2;
                                                                                                charSequence5 = charSequence35;
                                                                                                z16 = z3;
                                                                                                i4 = i3;
                                                                                                L0 = str12;
                                                                                                z5 = z18;
                                                                                                str27 = null;
                                                                                                if (!this.A0) {
                                                                                                }
                                                                                                if (TextUtils.isEmpty(this.L0)) {
                                                                                                }
                                                                                                str13 = "";
                                                                                                ug7Var4 = this.i1;
                                                                                                if (ug7Var4 != null) {
                                                                                                }
                                                                                                this.T2 = false;
                                                                                                this.U2 = false;
                                                                                                this.V2 = ug7Var4 == null && ug7Var4.s4() && this.K0 == ztc.h(this.I0).e();
                                                                                                z7 = false;
                                                                                                this.J3 = false;
                                                                                                this.e4 = false;
                                                                                                this.f4 = false;
                                                                                                this.g4 = false;
                                                                                                this.w3 = false;
                                                                                                str14 = str3;
                                                                                                str15 = str14;
                                                                                                this.S2 = z7;
                                                                                                s1 = ep7.s1(this.I0);
                                                                                                if (this.m1 == 0) {
                                                                                                }
                                                                                                str16 = str13;
                                                                                                str17 = this.O0;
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
                                                                                                if (on6.a0) {
                                                                                                }
                                                                                                if (this.J2) {
                                                                                                }
                                                                                                if (this.V2) {
                                                                                                }
                                                                                                if (this.c1) {
                                                                                                }
                                                                                                if (!this.o4) {
                                                                                                }
                                                                                                if (z11) {
                                                                                                }
                                                                                                if (this.n4) {
                                                                                                }
                                                                                                M8 = this.B2 - cm.M(12.0f);
                                                                                                if (M8 < 0) {
                                                                                                }
                                                                                                if (charSequence16 instanceof String) {
                                                                                                }
                                                                                                if (this.G2) {
                                                                                                }
                                                                                                float f10 = M8;
                                                                                                this.U = j6c.y0[this.H0 ? 1 : 0].measureText(charSequence16.toString()) > f10;
                                                                                                if (!this.T) {
                                                                                                }
                                                                                                CharSequence l3 = m14.l(charSequence16, j6c.y0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                                ug7 ug7Var22 = this.i1;
                                                                                                if (ug7Var22 == null) {
                                                                                                }
                                                                                                if (this.T) {
                                                                                                }
                                                                                                this.E2 = (this.G2 || !staticLayout3.isRtlCharAt(0)) ? 0.0f : -cm.M(f3);
                                                                                                this.F2 = this.C2.isRtlCharAt(0);
                                                                                                this.s3 = cn.update(0, (View) this, this.s3, this.C2);
                                                                                                if (this.u2) {
                                                                                                }
                                                                                                f4 = 39.0f;
                                                                                                f5 = 8.0f;
                                                                                                f6 = 13.0f;
                                                                                                M = cm.M(11.0f);
                                                                                                this.t3 = cm.M(32.0f);
                                                                                                this.P2 = cm.M(13.0f);
                                                                                                this.x3 = cm.M(42.33f);
                                                                                                this.F3 = cm.M(43.0f);
                                                                                                this.P3 = cm.M(42.33f);
                                                                                                this.Z2 = cm.M(13.0f);
                                                                                                int measuredWidth4 = getMeasuredWidth() - cm.M(this.L + 21);
                                                                                                if (on6.a0) {
                                                                                                }
                                                                                                this.x0.F.set(M3, M, cm.M(56.0f) + M3, cm.M(56.0f) + M);
                                                                                                i11 = 0;
                                                                                                while (true) {
                                                                                                    imageReceiverArr = this.Y1;
                                                                                                    if (i11 < imageReceiverArr.length) {
                                                                                                    }
                                                                                                    imageReceiverArr[i11].h0(((this.O4 + 2) * i11) + M4, ((cm.M(31.0f) + M) + (this.T ? cm.M(20.0f) : 0)) - ((this.u2 || hwa.l1 || (zjdVar = this.w0) == null || zjdVar.k()) ? 0 : cm.M(9.0f)), cm.M(18.0f), cm.M(18.0f));
                                                                                                    i11++;
                                                                                                }
                                                                                                i12 = measuredWidth4;
                                                                                                i13 = M;
                                                                                                if (on6.a0) {
                                                                                                }
                                                                                                if (this.T) {
                                                                                                }
                                                                                                if (!this.u2) {
                                                                                                }
                                                                                                this.P2 -= cm.M(6.0f);
                                                                                                this.Z2 -= cm.M(6.0f);
                                                                                                if (getIsPinned()) {
                                                                                                }
                                                                                                if (this.w3) {
                                                                                                }
                                                                                                if (this.w3) {
                                                                                                }
                                                                                                this.K3 = z12;
                                                                                                if (z12) {
                                                                                                }
                                                                                                if (z16) {
                                                                                                }
                                                                                                max = Math.max(cm.M(12.0f), i12);
                                                                                                this.j3 = cm.M((!this.u2 || hwa.l1) ? 58.0f : 62.0f);
                                                                                                if (!this.u2) {
                                                                                                }
                                                                                                this.j3 -= cm.M(!W() ? 10.0f : 12.0f);
                                                                                                W = W();
                                                                                                boolean z25 = this.u2;
                                                                                                if (!W) {
                                                                                                }
                                                                                                if (this.T) {
                                                                                                }
                                                                                                this.q3 = cn.update(0, (View) this, this.q3, this.v3);
                                                                                                if (TextUtils.isEmpty(str19)) {
                                                                                                }
                                                                                                this.r3 = cn.update(0, (View) this, this.r3, this.k3);
                                                                                                if (!TextUtils.isEmpty(charSequence15)) {
                                                                                                }
                                                                                                if (charSequence17 instanceof Spannable) {
                                                                                                }
                                                                                                if (this.u2) {
                                                                                                }
                                                                                                this.d0 = j6c.C0[this.H0 ? 1 : 0];
                                                                                                charSequence21 = charSequence18;
                                                                                                charSequence22 = null;
                                                                                                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                                                                                                if (this.u2) {
                                                                                                }
                                                                                                if (this.U1 > 0) {
                                                                                                }
                                                                                                int i25 = max;
                                                                                                TextPaint textPaint6 = this.d0;
                                                                                                float M10 = cm.M(1.0f);
                                                                                                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                                                                                this.h3 = gib.b(charSequence21, textPaint6, i25, M10, i25, charSequence22 == null ? 1 : 2);
                                                                                                max = i25;
                                                                                                this.l3.addAll(this.m3);
                                                                                                this.m3.clear();
                                                                                                b2 = 3;
                                                                                                b7b.b(this, this.h3, -2, -2, this.l3, this.m3);
                                                                                                this.p3 = cn.update(0, (View) this, this.p3, this.h3);
                                                                                                z13 = on6.a0;
                                                                                                StaticLayout staticLayout4 = this.C2;
                                                                                                if (z13) {
                                                                                                }
                                                                                                staticLayout2 = this.i3;
                                                                                                if (staticLayout2 != null) {
                                                                                                }
                                                                                                k0();
                                                                                            }
                                                                                        }
                                                                                        l = m14.l(Q2, j6c.C0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                        if (this.i1.v2() && (y1 = cm.y1(l, this.i1.a2, this.M4)) != null) {
                                                                                            l = y1;
                                                                                        }
                                                                                        if (this.U1 > 0) {
                                                                                            if (!(l instanceof SpannableStringBuilder)) {
                                                                                                l = new SpannableStringBuilder(l);
                                                                                            }
                                                                                            SpannableStringBuilder spannableStringBuilder10 = (SpannableStringBuilder) l;
                                                                                            if (i6 >= spannableStringBuilder10.length()) {
                                                                                                spannableStringBuilder10.append((CharSequence) " ");
                                                                                                spannableStringBuilder10.setSpan(new wk3(cm.M(((this.O4 + 2) * this.U1) + 3)), spannableStringBuilder10.length() - 1, spannableStringBuilder10.length(), 33);
                                                                                            } else {
                                                                                                spannableStringBuilder10.insert(i6, (CharSequence) " ");
                                                                                                spannableStringBuilder10.setSpan(new wk3(cm.M(((this.O4 + 2) * this.U1) + 3)), i6, i6 + 1, 33);
                                                                                            }
                                                                                        }
                                                                                        charSequence12 = l;
                                                                                        str8 = str7;
                                                                                        z3 = false;
                                                                                        charSequence14 = charSequence12;
                                                                                        str10 = str8;
                                                                                        if (this.N0 == 0) {
                                                                                            str12 = M();
                                                                                        } else if (this.M0 != 0) {
                                                                                            str12 = K();
                                                                                        } else {
                                                                                            CharSequence charSequence36 = charSequence14;
                                                                                            charSequence4 = charSequence2;
                                                                                            charSequence5 = charSequence36;
                                                                                            z16 = z3;
                                                                                            i4 = i3;
                                                                                            L0 = str10;
                                                                                            z5 = z18;
                                                                                            str27 = null;
                                                                                        }
                                                                                        CharSequence charSequence352 = charSequence14;
                                                                                        charSequence4 = charSequence2;
                                                                                        charSequence5 = charSequence352;
                                                                                        z16 = z3;
                                                                                        i4 = i3;
                                                                                        L0 = str12;
                                                                                        z5 = z18;
                                                                                        str27 = null;
                                                                                    }
                                                                                }
                                                                                str7 = V4;
                                                                                SpannableStringBuilder Q22 = Q(i, str7, E1, false);
                                                                                if (this.R) {
                                                                                }
                                                                                i6 = 0;
                                                                                l = m14.l(Q22, j6c.C0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                if (this.i1.v2()) {
                                                                                    l = y1;
                                                                                }
                                                                                if (this.U1 > 0) {
                                                                                }
                                                                                charSequence12 = l;
                                                                                str8 = str7;
                                                                                z3 = false;
                                                                                charSequence14 = charSequence12;
                                                                                str10 = str8;
                                                                                if (this.N0 == 0) {
                                                                                }
                                                                                CharSequence charSequence3522 = charSequence14;
                                                                                charSequence4 = charSequence2;
                                                                                charSequence5 = charSequence3522;
                                                                                z16 = z3;
                                                                                i4 = i3;
                                                                                L0 = str12;
                                                                                z5 = z18;
                                                                                str27 = null;
                                                                            } else {
                                                                                ug7 ug7Var23 = this.i1;
                                                                                TLRPC.MessageAction messageAction = ug7Var23.k.action;
                                                                                if (messageAction instanceof TLRPC.TL_messageActionPhoneCall) {
                                                                                    boolean T3 = ug7Var23.T3();
                                                                                    boolean z26 = ((TLRPC.TL_messageActionPhoneCall) messageAction).video;
                                                                                    charSequence13 = T3 ? fl3.a(z26 ? R.drawable.dialog_media_outgoing_video_call_20 : R.drawable.dialog_media_outgoing_call_20, charSequence, false) : fl3.a(z26 ? R.drawable.dialog_media_incoming_video_call_20 : R.drawable.dialog_media_incoming_call_20, charSequence, false);
                                                                                } else if (dg2.V(this.j2) && (this.i1.k.action instanceof TLRPC.TL_messageActionChannelMigrateFrom)) {
                                                                                    charSequence13 = "";
                                                                                    z17 = false;
                                                                                } else {
                                                                                    CharSequence charSequence37 = this.i1.w;
                                                                                    charSequence13 = charSequence37;
                                                                                    if (charSequence37 == null) {
                                                                                        charSequence13 = charSequence;
                                                                                    }
                                                                                }
                                                                                this.d0 = j6c.E0[this.H0 ? 1 : 0];
                                                                                charSequence8 = charSequence13;
                                                                                if (this.i1.D == 21) {
                                                                                    i0();
                                                                                    charSequence8 = w(charSequence13);
                                                                                }
                                                                            }
                                                                        } else {
                                                                            K = K();
                                                                        }
                                                                        charSequence12 = K;
                                                                        str8 = null;
                                                                        z3 = false;
                                                                        charSequence14 = charSequence12;
                                                                        str10 = str8;
                                                                        if (this.N0 == 0) {
                                                                        }
                                                                        CharSequence charSequence35222 = charSequence14;
                                                                        charSequence4 = charSequence2;
                                                                        charSequence5 = charSequence35222;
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
                                                                    if (this.N0 == 0) {
                                                                    }
                                                                    CharSequence charSequence352222 = charSequence14;
                                                                    charSequence4 = charSequence2;
                                                                    charSequence5 = charSequence352222;
                                                                    z16 = z3;
                                                                    i4 = i3;
                                                                    L0 = str12;
                                                                    z5 = z18;
                                                                    str27 = null;
                                                                }
                                                                str10 = null;
                                                                charSequence14 = charSequence8;
                                                                if (this.N0 == 0) {
                                                                }
                                                                CharSequence charSequence3522222 = charSequence14;
                                                                charSequence4 = charSequence2;
                                                                charSequence5 = charSequence3522222;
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
                                                            if (this.N0 == 0) {
                                                            }
                                                            CharSequence charSequence35222222 = charSequence14;
                                                            charSequence4 = charSequence2;
                                                            charSequence5 = charSequence35222222;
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
                                                if (this.N0 == 0) {
                                                }
                                                CharSequence charSequence352222222 = charSequence14;
                                                charSequence4 = charSequence2;
                                                charSequence5 = charSequence352222222;
                                                z16 = z3;
                                                i4 = i3;
                                                L0 = str12;
                                                z5 = z18;
                                                str27 = null;
                                            } else if (this.N0 != 0) {
                                                Z = M();
                                            } else if (this.M0 != 0) {
                                                Z = K();
                                            } else {
                                                TLRPC.EncryptedChat encryptedChat2 = this.k2;
                                                if (encryptedChat2 != null) {
                                                    this.d0 = j6c.E0[this.H0 ? 1 : 0];
                                                    if (encryptedChat2 instanceof TLRPC.TL_encryptedChatRequested) {
                                                        Z = on6.L0(2131751088);
                                                    } else if (encryptedChat2 instanceof TLRPC.TL_encryptedChatWaiting) {
                                                        Z = on6.Z(2131753743, muc.j(this.i2));
                                                    } else if (encryptedChat2 instanceof TLRPC.TL_encryptedChatDiscarded) {
                                                        Z = on6.L0(2131751087);
                                                    } else if (encryptedChat2 instanceof TLRPC.TL_encryptedChat) {
                                                        Z = encryptedChat2.admin_id == ztc.h(this.I0).e() ? on6.Z(2131751099, muc.j(this.i2)) : on6.L0(2131751100);
                                                    }
                                                } else if (this.m1 == 3 && muc.D(this.i2)) {
                                                    bp3 bp3Var2 = this.G4;
                                                    int i26 = (bp3Var2 == null || !bp3Var2.S0) ? 2131745500 : 2131745499;
                                                    charSequence4 = charSequence2;
                                                    charSequence5 = on6.L0(i26);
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
                                        CharSequence charSequence38 = Z;
                                        charSequence4 = charSequence2;
                                        charSequence5 = charSequence38;
                                        z16 = z3;
                                        i4 = i3;
                                        L0 = null;
                                        str3 = null;
                                        z5 = z18;
                                    }
                                } else {
                                    this.o2 = null;
                                    this.n2 = false;
                                    charSequence5 = this.L0;
                                    this.d0 = j6c.C0[this.H0 ? 1 : 0];
                                    L0 = null;
                                    str3 = null;
                                    z5 = z18;
                                    charSequence4 = "";
                                    i4 = -1;
                                }
                                if (!this.A0 && !V() && !W() && !U() && this.o2 == null && (ug7Var5 = this.i1) != null && (message3 = ug7Var5.k) != null && (message3.action instanceof TLRPC.TL_messageActionStarGift)) {
                                    this.B0 = true;
                                    SpannableStringBuilder spannableStringBuilder11 = new SpannableStringBuilder(charSequence5);
                                    spannableStringBuilder11.insert(0, (CharSequence) str2);
                                    mq2 mq2Var3 = new mq2(getContext().getDrawable(R.drawable.mini_gift).mutate());
                                    mq2Var3.L = 1.25f;
                                    mq2Var3.M = 1.25f;
                                    mq2Var3.K = 0.9f;
                                    mq2Var3.x = 0.9f;
                                    spannableStringBuilder11.setSpan(mq2Var3, 0, 1, 0);
                                    tL_textWithEntities = ((TLRPC.TL_messageActionStarGift) this.i1.k.action).message;
                                    if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                                        this.d0 = j6c.C0[this.H0 ? 1 : 0];
                                    }
                                    charSequence5 = spannableStringBuilder11;
                                }
                                if (TextUtils.isEmpty(this.L0)) {
                                    if (this.o2 != null) {
                                        str13 = on6.e1(r6.date);
                                    } else {
                                        int i27 = this.U0;
                                        if (i27 != 0) {
                                            str13 = on6.e1(i27);
                                        } else {
                                            if (this.i1 != null) {
                                                str13 = on6.e1(r6.k.date);
                                            }
                                        }
                                    }
                                    ug7Var4 = this.i1;
                                    if (ug7Var4 != null || this.u0) {
                                        this.T2 = false;
                                        this.U2 = false;
                                        this.V2 = ug7Var4 == null && ug7Var4.s4() && this.K0 == ztc.h(this.I0).e();
                                        z7 = false;
                                        this.J3 = false;
                                        this.e4 = false;
                                        this.f4 = false;
                                        this.g4 = false;
                                        this.w3 = false;
                                        str14 = str3;
                                        str15 = str14;
                                    } else {
                                        if (this.M0 != 0) {
                                            int i28 = this.V0;
                                            int i29 = this.X0;
                                            int i30 = i28 + i29;
                                            if (i30 <= 0) {
                                                z10 = false;
                                                this.J3 = false;
                                                this.e4 = false;
                                                str25 = str3;
                                                str24 = str25;
                                            } else if (i28 > i29) {
                                                this.J3 = true;
                                                z10 = false;
                                                this.e4 = false;
                                                str24 = String.format(str, Integer.valueOf(i30));
                                                str25 = str3;
                                            } else {
                                                z10 = false;
                                                this.J3 = false;
                                                this.e4 = true;
                                                str25 = String.format(str, Integer.valueOf(i30));
                                                str24 = str3;
                                            }
                                            this.f4 = z10;
                                            this.g4 = z10;
                                        } else {
                                            String str34 = str;
                                            if (this.k1) {
                                                this.J3 = false;
                                                z17 = false;
                                                str22 = str3;
                                                z8 = true;
                                            } else {
                                                int i31 = this.V0;
                                                z8 = true;
                                                if (i31 != 0) {
                                                    this.J3 = true;
                                                    str22 = String.format(str34, Integer.valueOf(i31));
                                                } else if (this.W0) {
                                                    this.J3 = true;
                                                    str22 = "";
                                                } else {
                                                    this.J3 = false;
                                                    str22 = str3;
                                                }
                                            }
                                            if (this.X0 != 0) {
                                                this.e4 = z8;
                                                str23 = "@";
                                            } else {
                                                this.e4 = false;
                                                str23 = str3;
                                            }
                                            this.f4 = this.Y0 > 0;
                                            this.g4 = this.Z0 > 0;
                                            str24 = str22;
                                            str25 = str23;
                                        }
                                        if (this.i1.S3() && this.o2 == null && z17) {
                                            ug7 ug7Var24 = this.i1;
                                            if (!(ug7Var24.k.action instanceof TLRPC.TL_messageActionHistoryClear)) {
                                                if (ug7Var24.s4()) {
                                                    z9 = false;
                                                    this.T2 = false;
                                                    this.U2 = false;
                                                    this.V2 = true;
                                                    this.w3 = false;
                                                } else {
                                                    z9 = false;
                                                    if (this.i1.r4()) {
                                                        this.T2 = false;
                                                        this.U2 = false;
                                                        this.V2 = false;
                                                        this.w3 = true;
                                                        this.J3 = false;
                                                        this.e4 = false;
                                                    } else if (this.i1.u4()) {
                                                        TLRPC.TL_forumTopic tL_forumTopic = this.Q;
                                                        if (tL_forumTopic != null) {
                                                            this.T2 = tL_forumTopic.read_outbox_max_id >= this.i1.f1();
                                                        } else if (this.Q0) {
                                                            int i32 = this.K4;
                                                            this.T2 = (i32 > 0 && i32 >= this.i1.f1()) || !this.i1.K4() || (dg2.T(this.j2) && !this.j2.megagroup);
                                                        } else {
                                                            this.T2 = !this.i1.K4() || (dg2.T(this.j2) && !this.j2.megagroup);
                                                        }
                                                        this.U2 = true;
                                                        z9 = false;
                                                        this.V2 = false;
                                                        this.w3 = false;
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
                                        this.T2 = false;
                                        this.U2 = false;
                                        this.V2 = false;
                                        this.w3 = false;
                                        str15 = str25;
                                        str14 = str24;
                                        z7 = z9;
                                    }
                                    this.S2 = z7;
                                    s1 = ep7.s1(this.I0);
                                    if (this.m1 == 0 && s1.G2(this.K0, true)) {
                                        this.C3 = true;
                                        this.S2 = true;
                                        i8 = s1.y2;
                                        if (i8 != 0) {
                                            str13 = on6.L0(2131743303);
                                        } else if (i8 == 1) {
                                            str13 = on6.N0("PsaType_" + s1.A2);
                                            if (TextUtils.isEmpty(str13)) {
                                                str13 = on6.L0(2131746199);
                                            }
                                            if (!TextUtils.isEmpty(s1.z2)) {
                                                charSequence5 = s1.z2;
                                                this.U1 = 0;
                                            }
                                        }
                                    }
                                    str16 = str13;
                                    str17 = this.O0;
                                    if (str17 == null) {
                                        if (this.M0 == 0) {
                                            TLRPC.Chat chat10 = this.j2;
                                            if (chat10 != null) {
                                                if (this.R) {
                                                    Drawable[] drawableArr = this.k0;
                                                    ?? r6 = drawableArr;
                                                    if (drawableArr == null) {
                                                        Drawable[] drawableArr2 = new Drawable[1];
                                                        this.k0 = drawableArr2;
                                                        r6 = drawableArr2;
                                                    }
                                                    r6[0] = str3;
                                                    j2 = ep7.s1(this.I0).m4.j(this.j2, this.i1, this.d0, this.k0);
                                                    if (j2 == null) {
                                                        str18 = L0;
                                                        V2 = "";
                                                        if (V2 != null && V2.length() == 0) {
                                                            V2 = on6.L0(2131749013);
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
                                                } else if (this.S) {
                                                    Drawable[] drawableArr3 = this.k0;
                                                    ?? r62 = drawableArr3;
                                                    if (drawableArr3 == null) {
                                                        Drawable[] drawableArr4 = new Drawable[1];
                                                        this.k0 = drawableArr4;
                                                        r62 = drawableArr4;
                                                    }
                                                    r62[0] = str3;
                                                    boolean z27 = this.j0;
                                                    TLRPC.TL_forumTopic tL_forumTopic2 = this.Q;
                                                    j2 = z27 ? lw4.j(tL_forumTopic2, j6c.y0[this.H0 ? 1 : 0], r62) : cm.V(tL_forumTopic2.title);
                                                } else {
                                                    if (!chat10.monoforum || chat10.linked_monoforum_id == 0) {
                                                        str18 = L0;
                                                        V2 = cm.V(chat10.title);
                                                    } else {
                                                        TLRPC.Chat M02 = ep7.s1(this.I0).M0(Long.valueOf(this.j2.linked_monoforum_id));
                                                        if (M02 != null) {
                                                            ?? spannableStringBuilder12 = new SpannableStringBuilder(cm.V(M02.title));
                                                            spannableStringBuilder12.append(" ");
                                                            int length4 = spannableStringBuilder12.length();
                                                            spannableStringBuilder12.append(on6.L0(2131748022));
                                                            str18 = L0;
                                                            spannableStringBuilder12.setSpan(new an4(on6.L0(2131748022), j6c.s6, this.M4), length4, spannableStringBuilder12.length(), 33);
                                                            str21 = spannableStringBuilder12;
                                                        } else {
                                                            str18 = L0;
                                                            str21 = cm.V(this.j2.title);
                                                        }
                                                        V2 = str21;
                                                    }
                                                    if (V2 != null) {
                                                        V2 = on6.L0(2131749013);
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
                                                V2 = j2;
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
                                                TLRPC.User user6 = this.i2;
                                                if (user6 != null) {
                                                    if (muc.B(user6)) {
                                                        V2 = on6.L0(2131745870);
                                                    } else if (muc.u(this.i2)) {
                                                        V2 = on6.L0(2131754237);
                                                    } else if (!muc.D(this.i2) || this.t0) {
                                                        if (this.S) {
                                                            Drawable[] drawableArr5 = this.k0;
                                                            ?? r0 = drawableArr5;
                                                            if (drawableArr5 == null) {
                                                                Drawable[] drawableArr6 = new Drawable[1];
                                                                this.k0 = drawableArr6;
                                                                r0 = drawableArr6;
                                                            }
                                                            r0[0] = str3;
                                                            boolean z28 = this.j0;
                                                            TLRPC.TL_forumTopic tL_forumTopic3 = this.Q;
                                                            V2 = z28 ? lw4.j(tL_forumTopic3, j6c.y0[this.H0 ? 1 : 0], r0) : cm.V(tL_forumTopic3.title);
                                                        } else {
                                                            V2 = cm.V(muc.r(this.i2));
                                                        }
                                                    } else if (this.u0) {
                                                        V2 = on6.L0(2131747978);
                                                    } else if (this.x2) {
                                                        V2 = on6.L0(2131750430);
                                                    } else {
                                                        if (this.m1 == 3) {
                                                            this.C3 = true;
                                                        }
                                                        V2 = on6.L0(2131745505);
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
                                                this.Q2 = new StaticLayout(str16, timeTextPaint, ceil, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                i9 = cm.M(getIsPinned() ? 24.0f : 0.0f) + ceil;
                                                if (on6.a0) {
                                                    this.O2 = cm.M(15.0f);
                                                } else {
                                                    this.O2 = ny6.y(15.0f, getMeasuredWidth(), i9);
                                                }
                                            } else {
                                                this.Q2 = str3;
                                                this.O2 = 0;
                                                i9 = 0;
                                            }
                                            if (J()) {
                                                boolean z29 = on6.a0;
                                                int i33 = this.O2;
                                                if (z29) {
                                                    this.R2 = cm.M(4.0f) + i33 + i9;
                                                } else {
                                                    this.R2 = (i33 - j6c.Y0.getIntrinsicWidth()) - cm.M(4.0f);
                                                }
                                                i10 = j6c.Y0.getIntrinsicWidth() + cm.M(4.0f);
                                                i9 += i10;
                                            } else {
                                                i10 = 0;
                                            }
                                            if (on6.a0) {
                                                y = ny6.y(this.L + 13, getMeasuredWidth() - this.A2, i9);
                                                this.B2 = y;
                                                this.A2 += i9;
                                            } else {
                                                y = ny6.y(22.0f, getMeasuredWidth() - this.A2, i9);
                                                this.B2 = y;
                                            }
                                            if (this.J2) {
                                                this.B2 = y - (j6c.X0.getIntrinsicWidth() + cm.M(on6.a0 ? 8.0f : 4.0f));
                                            }
                                            if (this.V2) {
                                                int M11 = cm.M(5.0f) + j6c.U0.getIntrinsicWidth();
                                                this.B2 -= M11;
                                                boolean z30 = on6.a0;
                                                int i34 = this.O2;
                                                if (z30) {
                                                    this.Y2 = cm.M(5.0f) + i34 + i9;
                                                    this.A2 += M11;
                                                } else {
                                                    this.Y2 = (i34 - i10) - M11;
                                                }
                                            } else if (this.U2) {
                                                int M12 = cm.M(5.0f) + j6c.Q0.getIntrinsicWidth();
                                                int i35 = this.B2 - M12;
                                                this.B2 = i35;
                                                if (this.T2) {
                                                    this.B2 = le9.g(8.0f, j6c.T0.getIntrinsicWidth(), i35);
                                                    boolean z31 = on6.a0;
                                                    int i36 = this.O2;
                                                    if (z31) {
                                                        int M13 = cm.M(5.0f) + i36 + i9;
                                                        this.W2 = M13;
                                                        this.a3 = cm.M(5.5f) + M13;
                                                        this.A2 = fr1.h(8.0f, j6c.T0.getIntrinsicWidth() + M12, this.A2);
                                                    } else {
                                                        int i37 = (i36 - i10) - M12;
                                                        this.a3 = i37;
                                                        this.W2 = i37 - cm.M(5.5f);
                                                    }
                                                } else {
                                                    boolean z32 = on6.a0;
                                                    int i38 = this.O2;
                                                    if (z32) {
                                                        this.X2 = cm.M(5.0f) + i38 + i9;
                                                        this.A2 += M12;
                                                    } else {
                                                        this.X2 = (i38 - i10) - M12;
                                                    }
                                                }
                                            }
                                            z11 = (!this.c1 || this.T0 || this.e1 || this.f1 > 0.0f) && !this.m4 && ((b = this.s4) == 0 || b == 3);
                                            if (!this.o4 && this.q4.c() != null) {
                                                int M14 = cm.M(36.0f);
                                                if (z11) {
                                                    M14 += j6c.Z0.getIntrinsicWidth() + cm.M(6.0f);
                                                }
                                                this.B2 -= M14;
                                                if (on6.a0) {
                                                    this.A2 += M14;
                                                }
                                            } else if (z11) {
                                                int intrinsicWidth = j6c.Z0.getIntrinsicWidth() + cm.M(6.0f);
                                                if (this.o4) {
                                                    intrinsicWidth += cm.M(36.0f);
                                                } else if (this.s4 == 3) {
                                                    intrinsicWidth += j6c.f1.getIntrinsicWidth() + cm.M(6.0f);
                                                }
                                                this.B2 -= intrinsicWidth;
                                                if (on6.a0) {
                                                    this.A2 += intrinsicWidth;
                                                }
                                            } else if (this.m4) {
                                                int intrinsicWidth2 = j6c.c1.getIntrinsicWidth() + cm.M(6.0f);
                                                this.B2 -= intrinsicWidth2;
                                                if (on6.a0) {
                                                    this.A2 += intrinsicWidth2;
                                                }
                                            } else if (this.o4) {
                                                int M15 = cm.M(36.0f);
                                                this.B2 -= M15;
                                                if (on6.a0) {
                                                    this.A2 += M15;
                                                }
                                            } else if (this.s4 != 0) {
                                                int M16 = cm.M(6.0f);
                                                byte b4 = this.s4;
                                                int intrinsicWidth3 = (b4 != 1 ? b4 != 3 ? j6c.e1 : j6c.f1 : j6c.d1).getIntrinsicWidth() + M16;
                                                this.B2 -= intrinsicWidth3;
                                                if (on6.a0) {
                                                    this.A2 += intrinsicWidth3;
                                                }
                                            }
                                            if (this.n4) {
                                                this.B2 -= cm.M(21.0f);
                                            }
                                            M8 = this.B2 - cm.M(12.0f);
                                            if (M8 < 0) {
                                                M8 = 0;
                                            }
                                            if (charSequence16 instanceof String) {
                                                charSequence16 = ((String) charSequence16).replace(c, ' ');
                                            }
                                            if (this.G2) {
                                                f3 = 36.0f;
                                                try {
                                                    this.D2 = charSequence16.length() == TextUtils.ellipsize(charSequence16, j6c.y0[this.H0 ? 1 : 0], (float) M8, TextUtils.TruncateAt.END).length();
                                                    M8 += cm.M(48.0f);
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    pj4.f(e);
                                                    this.s3 = cn.update(0, (View) this, this.s3, this.C2);
                                                    if (this.u2) {
                                                    }
                                                    f4 = 39.0f;
                                                    f5 = 8.0f;
                                                    f6 = 13.0f;
                                                    M = cm.M(11.0f);
                                                    this.t3 = cm.M(32.0f);
                                                    this.P2 = cm.M(13.0f);
                                                    this.x3 = cm.M(42.33f);
                                                    this.F3 = cm.M(43.0f);
                                                    this.P3 = cm.M(42.33f);
                                                    this.Z2 = cm.M(13.0f);
                                                    int measuredWidth42 = getMeasuredWidth() - cm.M(this.L + 21);
                                                    if (on6.a0) {
                                                    }
                                                    this.x0.F.set(M3, M, cm.M(56.0f) + M3, cm.M(56.0f) + M);
                                                    i11 = 0;
                                                    while (true) {
                                                        imageReceiverArr = this.Y1;
                                                        if (i11 < imageReceiverArr.length) {
                                                        }
                                                        imageReceiverArr[i11].h0(((this.O4 + 2) * i11) + M4, ((cm.M(31.0f) + M) + (this.T ? cm.M(20.0f) : 0)) - ((this.u2 || hwa.l1 || (zjdVar = this.w0) == null || zjdVar.k()) ? 0 : cm.M(9.0f)), cm.M(18.0f), cm.M(18.0f));
                                                        i11++;
                                                    }
                                                    i12 = measuredWidth42;
                                                    i13 = M;
                                                    if (on6.a0) {
                                                    }
                                                    if (this.T) {
                                                    }
                                                    if (!this.u2) {
                                                    }
                                                    this.P2 -= cm.M(6.0f);
                                                    this.Z2 -= cm.M(6.0f);
                                                    if (getIsPinned()) {
                                                    }
                                                    if (this.w3) {
                                                    }
                                                    if (this.w3) {
                                                    }
                                                    this.K3 = z12;
                                                    if (z12) {
                                                    }
                                                    if (z16) {
                                                    }
                                                    max = Math.max(cm.M(12.0f), i12);
                                                    this.j3 = cm.M((!this.u2 || hwa.l1) ? 58.0f : 62.0f);
                                                    if (!this.u2) {
                                                    }
                                                    this.j3 -= cm.M(!W() ? 10.0f : 12.0f);
                                                    W = W();
                                                    boolean z252 = this.u2;
                                                    if (!W) {
                                                    }
                                                    if (this.T) {
                                                    }
                                                    this.q3 = cn.update(0, (View) this, this.q3, this.v3);
                                                    if (TextUtils.isEmpty(str19)) {
                                                    }
                                                    this.r3 = cn.update(0, (View) this, this.r3, this.k3);
                                                    if (!TextUtils.isEmpty(charSequence15)) {
                                                    }
                                                    if (charSequence17 instanceof Spannable) {
                                                    }
                                                    if (this.u2) {
                                                    }
                                                    this.d0 = j6c.C0[this.H0 ? 1 : 0];
                                                    charSequence21 = charSequence18;
                                                    charSequence22 = null;
                                                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                                                    if (this.u2) {
                                                    }
                                                    if (this.U1 > 0) {
                                                    }
                                                    int i252 = max;
                                                    TextPaint textPaint62 = this.d0;
                                                    float M102 = cm.M(1.0f);
                                                    TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                                                    this.h3 = gib.b(charSequence21, textPaint62, i252, M102, i252, charSequence22 == null ? 1 : 2);
                                                    max = i252;
                                                    this.l3.addAll(this.m3);
                                                    this.m3.clear();
                                                    b2 = 3;
                                                    b7b.b(this, this.h3, -2, -2, this.l3, this.m3);
                                                    this.p3 = cn.update(0, (View) this, this.p3, this.h3);
                                                    z13 = on6.a0;
                                                    StaticLayout staticLayout42 = this.C2;
                                                    if (z13) {
                                                    }
                                                    staticLayout2 = this.i3;
                                                    if (staticLayout2 != null) {
                                                    }
                                                    k0();
                                                }
                                            } else {
                                                f3 = 36.0f;
                                            }
                                            float f102 = M8;
                                            this.U = j6c.y0[this.H0 ? 1 : 0].measureText(charSequence16.toString()) > f102;
                                            if (!this.T) {
                                                charSequence16 = TextUtils.ellipsize(charSequence16, j6c.y0[this.H0 ? 1 : 0], f102, TextUtils.TruncateAt.END);
                                            }
                                            CharSequence l32 = m14.l(charSequence16, j6c.y0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
                                            ug7 ug7Var222 = this.i1;
                                            CharSequence charSequence39 = (ug7Var222 == null && ug7Var222.v2() && (y13 = cm.y1(l32, this.i1.a2, this.M4)) != null) ? y13 : l32;
                                            if (this.T) {
                                                TextPaint textPaint7 = j6c.y0[this.H0 ? 1 : 0];
                                                Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
                                                TextUtils.TruncateAt truncateAt3 = TextUtils.TruncateAt.END;
                                                staticLayout3 = gib.b(charSequence39, textPaint7, M8, 0.0f, M8, 2);
                                                this.C2 = staticLayout3;
                                            } else {
                                                staticLayout3 = new StaticLayout(charSequence39, j6c.y0[this.H0 ? 1 : 0], Math.max(M8, this.B2), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                this.C2 = staticLayout3;
                                            }
                                            this.E2 = (this.G2 || !staticLayout3.isRtlCharAt(0)) ? 0.0f : -cm.M(f3);
                                            this.F2 = this.C2.isRtlCharAt(0);
                                            this.s3 = cn.update(0, (View) this, this.s3, this.C2);
                                            if (this.u2 && !hwa.l1) {
                                                int M17 = cm.M(9.0f);
                                                this.t3 = cm.M(31.0f);
                                                this.P2 = cm.M(f2);
                                                this.x3 = cm.M(38.0f);
                                                this.F3 = cm.M(39.0f);
                                                this.P3 = cm.M(this.S ? 35.0f : 38.0f);
                                                this.Z2 = cm.M(f);
                                                i12 = getMeasuredWidth() - cm.M((this.L + 20) - (on6.a0 ? 0 : 12));
                                                if (on6.a0) {
                                                    int M18 = cm.M(22.0f);
                                                    this.u3 = M18;
                                                    this.e3 = M18;
                                                    this.g3 = M18;
                                                    this.f3 = M18;
                                                    f4 = 39.0f;
                                                    M6 = getMeasuredWidth() - cm.M(this.K + 52);
                                                    f8 = 9.0f;
                                                    M7 = M6 - cm.M(((this.O4 + 2) * this.U1) + 9);
                                                } else {
                                                    f4 = 39.0f;
                                                    f8 = 9.0f;
                                                    int M19 = cm.M(this.L + 4);
                                                    this.u3 = M19;
                                                    this.e3 = M19;
                                                    this.g3 = M19;
                                                    this.f3 = M19;
                                                    M6 = cm.M(this.K);
                                                    M7 = cm.M(67.0f) + M6;
                                                }
                                                f6 = 13.0f;
                                                f5 = 8.0f;
                                                i13 = M17;
                                                this.x0.F.set(M6, M17, cm.M(52.0f) + M6, cm.M(52.0f) + i13);
                                                int i39 = 0;
                                                while (true) {
                                                    ImageReceiver[] imageReceiverArr3 = this.Y1;
                                                    if (i39 >= imageReceiverArr3.length) {
                                                        break;
                                                    }
                                                    imageReceiverArr3[i39].h0(((this.O4 + 2) * i39) + M7, ((cm.M(30.0f) + i13) + (this.T ? cm.M(20.0f) : 0)) - ((this.u2 || hwa.l1 || (zjdVar3 = this.w0) == null || zjdVar3.k()) ? 0 : cm.M(f8)), cm.M(this.O4), cm.M(this.O4));
                                                    i39++;
                                                }
                                            } else {
                                                f4 = 39.0f;
                                                f5 = 8.0f;
                                                f6 = 13.0f;
                                                M = cm.M(11.0f);
                                                this.t3 = cm.M(32.0f);
                                                this.P2 = cm.M(13.0f);
                                                this.x3 = cm.M(42.33f);
                                                this.F3 = cm.M(43.0f);
                                                this.P3 = cm.M(42.33f);
                                                this.Z2 = cm.M(13.0f);
                                                int measuredWidth422 = getMeasuredWidth() - cm.M(this.L + 21);
                                                if (on6.a0) {
                                                    int M20 = cm.M(this.L + 6);
                                                    this.u3 = M20;
                                                    this.e3 = M20;
                                                    this.g3 = M20;
                                                    this.f3 = M20;
                                                    M3 = cm.M(this.K);
                                                    M4 = cm.M(69.0f) + M3;
                                                } else {
                                                    int M21 = cm.M(f2);
                                                    this.u3 = M21;
                                                    this.e3 = M21;
                                                    this.g3 = M21;
                                                    this.f3 = M21;
                                                    M3 = getMeasuredWidth() - cm.M(this.K + 56);
                                                    M4 = M3 - cm.M(31.0f);
                                                }
                                                this.x0.F.set(M3, M, cm.M(56.0f) + M3, cm.M(56.0f) + M);
                                                i11 = 0;
                                                while (true) {
                                                    imageReceiverArr = this.Y1;
                                                    if (i11 < imageReceiverArr.length) {
                                                        break;
                                                    }
                                                    imageReceiverArr[i11].h0(((this.O4 + 2) * i11) + M4, ((cm.M(31.0f) + M) + (this.T ? cm.M(20.0f) : 0)) - ((this.u2 || hwa.l1 || (zjdVar = this.w0) == null || zjdVar.k()) ? 0 : cm.M(9.0f)), cm.M(18.0f), cm.M(18.0f));
                                                    i11++;
                                                }
                                                i12 = measuredWidth422;
                                                i13 = M;
                                            }
                                            if (on6.a0) {
                                                this.b3 = this.e3;
                                                this.c3 = getMeasuredWidth() - cm.M(64.0f);
                                            } else {
                                                this.c3 = getMeasuredWidth() - cm.M(this.L);
                                                this.b3 = cm.M(64.0f);
                                            }
                                            if (this.T) {
                                                this.t3 = cm.M(20.0f) + this.t3;
                                            }
                                            if (((!this.u2 && !hwa.l1) || W()) && (zjdVar2 = this.w0) != null && !zjdVar2.k()) {
                                                this.P2 -= cm.M(6.0f);
                                                this.Z2 -= cm.M(6.0f);
                                            }
                                            if (getIsPinned()) {
                                                if (on6.a0) {
                                                    this.G3 = cm.M(14.0f);
                                                } else {
                                                    this.G3 = (getMeasuredWidth() - j6c.h1.getIntrinsicWidth()) - cm.M(14.0f);
                                                }
                                            }
                                            if (this.w3) {
                                                int M22 = cm.M(29.0f);
                                                i12 -= M22;
                                                if (on6.a0) {
                                                    this.y3 = cm.M(15.666f);
                                                    this.e3 += M22;
                                                    this.g3 += M22;
                                                    this.f3 += M22;
                                                    this.u3 += M22;
                                                } else {
                                                    this.y3 = getMeasuredWidth() - cm.M(36.3333f);
                                                }
                                                f7 = 25.0f;
                                            } else if (str20 != null || str27 != null || this.f4 || this.g4) {
                                                f7 = 25.0f;
                                                if (str20 != null) {
                                                    this.R3 = Math.max(cm.M(f5), (int) Math.ceil(j6c.J0.measureText(str20)));
                                                    this.a4 = new StaticLayout(str20, j6c.J0, this.R3, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                                    int M23 = cm.M(f) + this.R3;
                                                    i12 -= M23;
                                                    if (on6.a0) {
                                                        this.Q3 = cm.M(15.666f);
                                                        this.e3 += M23;
                                                        this.g3 += M23;
                                                        this.f3 += M23;
                                                        this.u3 += M23;
                                                    } else {
                                                        this.Q3 = wz8.C(12.666f, this.R3, getMeasuredWidth() - cm.M(15.666f));
                                                    }
                                                    this.J3 = true;
                                                } else {
                                                    this.R3 = 0;
                                                }
                                                if (str27 != null) {
                                                    if (this.M0 != 0) {
                                                        this.k4 = Math.max(cm.M(f5), (int) Math.ceil(j6c.J0.measureText(str27)));
                                                        this.l4 = new StaticLayout(str27, j6c.J0, this.k4, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                                    } else {
                                                        this.k4 = cm.M(f5);
                                                    }
                                                    int M24 = cm.M(f) + this.k4;
                                                    i12 -= M24;
                                                    if (on6.a0) {
                                                        int M25 = cm.M(15.666f);
                                                        int i40 = this.R3;
                                                        this.h4 = M25 + (i40 != 0 ? i40 + cm.M(f) : 0);
                                                        this.e3 += M24;
                                                        this.g3 += M24;
                                                        this.f3 += M24;
                                                        this.u3 += M24;
                                                    } else {
                                                        int C = wz8.C(12.666f, this.k4, getMeasuredWidth()) - cm.M(15.666f);
                                                        int i41 = this.R3;
                                                        this.h4 = C - (i41 != 0 ? i41 + cm.M(f) : 0);
                                                    }
                                                    this.e4 = true;
                                                } else {
                                                    this.k4 = 0;
                                                }
                                                if (this.f4) {
                                                    int M26 = cm.M(25.0f);
                                                    i12 -= M26;
                                                    if (on6.a0) {
                                                        int M27 = cm.M(15.666f);
                                                        this.i4 = M27;
                                                        if (this.e4) {
                                                            int i42 = this.k4;
                                                            M27 += i42 != 0 ? i42 + cm.M(f) : 0;
                                                            this.i4 = M27;
                                                        }
                                                        if (this.J3) {
                                                            int i43 = this.R3;
                                                            this.i4 = M27 + (i43 != 0 ? i43 + cm.M(f) : 0);
                                                        }
                                                        this.e3 += M26;
                                                        this.g3 += M26;
                                                        this.f3 += M26;
                                                        this.u3 += M26;
                                                    } else {
                                                        int measuredWidth5 = getMeasuredWidth() - cm.M(36.332f);
                                                        this.i4 = measuredWidth5;
                                                        if (this.e4) {
                                                            int i44 = this.k4;
                                                            measuredWidth5 -= i44 != 0 ? i44 + cm.M(f) : 0;
                                                            this.i4 = measuredWidth5;
                                                        }
                                                        if (this.J3) {
                                                            int i45 = this.R3;
                                                            this.i4 = measuredWidth5 - (i45 != 0 ? i45 + cm.M(f) : 0);
                                                        }
                                                    }
                                                }
                                                if (this.g4) {
                                                    int M28 = cm.M(25.0f);
                                                    i12 -= M28;
                                                    if (on6.a0) {
                                                        int M29 = cm.M(15.666f);
                                                        this.j4 = M29;
                                                        if (this.f4) {
                                                            M29 += cm.M(25.0f);
                                                            this.j4 = M29;
                                                        }
                                                        if (this.e4) {
                                                            int i46 = this.k4;
                                                            M29 += i46 != 0 ? i46 + cm.M(f) : 0;
                                                            this.j4 = M29;
                                                        }
                                                        if (this.J3) {
                                                            int i47 = this.R3;
                                                            this.j4 = M29 + (i47 != 0 ? i47 + cm.M(f) : 0);
                                                        }
                                                        this.e3 += M28;
                                                        this.g3 += M28;
                                                        this.f3 += M28;
                                                        this.u3 += M28;
                                                    } else {
                                                        int measuredWidth6 = getMeasuredWidth() - cm.M(36.332f);
                                                        this.j4 = measuredWidth6;
                                                        if (this.f4) {
                                                            measuredWidth6 -= cm.M(25.0f);
                                                            this.j4 = measuredWidth6;
                                                        }
                                                        if (this.e4) {
                                                            int i48 = this.k4;
                                                            measuredWidth6 -= i48 != 0 ? i48 + cm.M(f) : 0;
                                                            this.j4 = measuredWidth6;
                                                        }
                                                        if (this.J3) {
                                                            int i49 = this.R3;
                                                            this.j4 = measuredWidth6 - (i49 != 0 ? i49 + cm.M(f) : 0);
                                                        }
                                                    }
                                                }
                                            } else if (!this.M1 || V() || W() || U() || !muc.v(this.i2) || !this.i2.bot_has_main_app) {
                                                f7 = 25.0f;
                                                this.J3 = false;
                                                this.e4 = false;
                                            } else {
                                                setOpenBotButton(true);
                                                int M30 = (int) (cm.M(26.0f) + this.L1.c);
                                                int M31 = cm.M(f6);
                                                i12 -= M30;
                                                int M32 = (this.u2 || hwa.l1) ? cm.M(40.0f) : this.S ? cm.M(33.0f) : cm.M(f3);
                                                boolean z33 = on6.a0;
                                                RectF rectF = this.K1;
                                                if (z33) {
                                                    int M33 = cm.M(f6);
                                                    f7 = 25.0f;
                                                    rectF.set(cm.M(f6), M32, M33 + M30, cm.M(28.0f) + M32);
                                                    int i50 = M30 + M31;
                                                    this.e3 += i50;
                                                    this.g3 += i50;
                                                    this.f3 += i50;
                                                    this.u3 += i50;
                                                } else {
                                                    rectF.set((getMeasuredWidth() - M30) - cm.M(f6), M32, getMeasuredWidth() - cm.M(f6), cm.M(28.0f) + M32);
                                                    f7 = 25.0f;
                                                }
                                                this.J3 = false;
                                                this.e4 = false;
                                            }
                                            z12 = this.w3 && this.J0 == null && !V() && !W() && !U() && (this.V0 > 0 || this.W0) && (ug7Var8 = this.i1) != null && !ug7Var8.T3() && (this.i1.k.action instanceof TLRPC.TL_messageActionGramTransfer);
                                            this.K3 = z12;
                                            if (z12) {
                                                int M34 = (this.J3 && this.O3) ? this.R3 + cm.M(f) : 0;
                                                if (this.e4 && this.O3) {
                                                    M34 = le9.w(f, this.k4, M34);
                                                }
                                                if (this.f4) {
                                                    M34 += cm.M(f7);
                                                }
                                                if (this.g4) {
                                                    M34 += cm.M(f7);
                                                }
                                                if (this.H1) {
                                                    M34 = le9.w(4.0f, (int) this.K1.width(), M34);
                                                }
                                                this.L3 = on6.a0 ? cm.M(15.666f) + M34 : ny6.y(43.666f, getMeasuredWidth(), M34);
                                                i12 -= cm.M(32.0f);
                                                if (on6.a0) {
                                                    this.e3 = cm.M(32.0f) + this.e3;
                                                    this.g3 = cm.M(32.0f) + this.g3;
                                                    this.f3 = cm.M(32.0f) + this.f3;
                                                    this.u3 = cm.M(32.0f) + this.u3;
                                                }
                                            }
                                            if (z16) {
                                                if (charSequence17 == null) {
                                                    charSequence17 = "";
                                                }
                                                int length5 = charSequence17.length();
                                                CharSequence charSequence40 = charSequence17;
                                                if (length5 > 150) {
                                                    charSequence40 = charSequence17.subSequence(0, v18.f2);
                                                }
                                                charSequence17 = m14.l(((this.u2 || hwa.l1) && !R() && charSequence18 == null) ? cm.W2(charSequence40) : cm.M2(charSequence40), j6c.C0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
                                                ug7 ug7Var25 = this.i1;
                                                if (ug7Var25 != null && (y12 = cm.y1(charSequence17, ug7Var25.a2, this.M4)) != null) {
                                                    charSequence17 = y12;
                                                }
                                            }
                                            max = Math.max(cm.M(12.0f), i12);
                                            this.j3 = cm.M((!this.u2 || hwa.l1) ? 58.0f : 62.0f);
                                            if (((!this.u2 && !hwa.l1) || W()) && R()) {
                                                this.j3 -= cm.M(!W() ? 10.0f : 12.0f);
                                            }
                                            W = W();
                                            boolean z2522 = this.u2;
                                            if (!W) {
                                                this.d3 = cm.M((z2522 || hwa.l1) ? 34.0f : f4);
                                                int i51 = 0;
                                                while (true) {
                                                    ImageReceiver[] imageReceiverArr4 = this.Y1;
                                                    if (i51 >= imageReceiverArr4.length) {
                                                        break;
                                                    }
                                                    imageReceiverArr4[i51].P0 = this.j3;
                                                    i51++;
                                                }
                                            } else if ((z2522 || hwa.l1) && !R() && charSequence18 != null && (this.M0 == 0 || this.P0 == 1)) {
                                                try {
                                                    ug7Var7 = this.i1;
                                                } catch (Exception e4) {
                                                    e = e4;
                                                }
                                                if (ug7Var7 != null && ug7Var7.v2()) {
                                                    CharSequence y15 = cm.y1(charSequence18, this.i1.a2, this.M4);
                                                    if (y15 != null) {
                                                        charSequence20 = y15;
                                                        TextPaint textPaint8 = j6c.D0;
                                                        Layout.Alignment alignment4 = Layout.Alignment.ALIGN_NORMAL;
                                                        TextUtils.TruncateAt truncateAt4 = TextUtils.TruncateAt.END;
                                                        this.v3 = gib.b(charSequence20, textPaint8, max, 0.0f, max, 1);
                                                        charSequence18 = charSequence20;
                                                        this.d3 = cm.M(51.0f);
                                                        M5 = (this.U || !this.S) ? 0 : cm.M(20.0f);
                                                        i14 = 0;
                                                        while (true) {
                                                            imageReceiverArr2 = this.Y1;
                                                            if (i14 >= imageReceiverArr2.length) {
                                                                break;
                                                            }
                                                            imageReceiverArr2[i14].P0 = cm.M(40.0f) + i13 + M5;
                                                            i14++;
                                                        }
                                                    }
                                                }
                                                charSequence20 = charSequence18;
                                                TextPaint textPaint82 = j6c.D0;
                                                Layout.Alignment alignment42 = Layout.Alignment.ALIGN_NORMAL;
                                                TextUtils.TruncateAt truncateAt42 = TextUtils.TruncateAt.END;
                                                this.v3 = gib.b(charSequence20, textPaint82, max, 0.0f, max, 1);
                                                charSequence18 = charSequence20;
                                                this.d3 = cm.M(51.0f);
                                                if (this.U) {
                                                }
                                                i14 = 0;
                                                while (true) {
                                                    imageReceiverArr2 = this.Y1;
                                                    if (i14 >= imageReceiverArr2.length) {
                                                    }
                                                    imageReceiverArr2[i14].P0 = cm.M(40.0f) + i13 + M5;
                                                    i14++;
                                                }
                                            } else {
                                                this.v3 = null;
                                                if (this.u2 || hwa.l1) {
                                                    this.d3 = cm.M(32.0f);
                                                    int M35 = (this.U && this.S) ? cm.M(20.0f) : 0;
                                                    int i52 = 0;
                                                    while (true) {
                                                        ImageReceiver[] imageReceiverArr5 = this.Y1;
                                                        if (i52 >= imageReceiverArr5.length) {
                                                            break;
                                                        }
                                                        imageReceiverArr5[i52].P0 = cm.M(21.0f) + i13 + M35;
                                                        i52++;
                                                    }
                                                } else {
                                                    this.d3 = cm.M(f4);
                                                }
                                            }
                                            if (this.T) {
                                                this.d3 = cm.M(20.0f) + this.d3;
                                            }
                                            this.q3 = cn.update(0, (View) this, this.q3, this.v3);
                                            if (TextUtils.isEmpty(str19)) {
                                                this.k3 = null;
                                            } else {
                                                this.k3 = new StaticLayout(TextUtils.ellipsize(m14.l(str19, this.d0.getFontMetricsInt(), false), this.d0, max - cm.M(26.0f), TextUtils.TruncateAt.END), this.d0, max - cm.M(20.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                this.n3.addAll(this.o3);
                                                this.o3.clear();
                                                b7b.c(this, this.k3, this.n3, this.o3);
                                            }
                                            this.r3 = cn.update(0, (View) this, this.r3, this.k3);
                                            if (!TextUtils.isEmpty(charSequence15)) {
                                                if ((this.u2 || hwa.l1) && !R()) {
                                                    TextPaint textPaint9 = j6c.E0[this.H0 ? 1 : 0];
                                                    Layout.Alignment alignment5 = Layout.Alignment.ALIGN_NORMAL;
                                                    float M36 = cm.M(1.0f);
                                                    TextUtils.TruncateAt truncateAt5 = TextUtils.TruncateAt.END;
                                                    this.i3 = gib.b(charSequence15, textPaint9, max, M36, max, 1);
                                                } else {
                                                    int i53 = max;
                                                    try {
                                                        this.i3 = new StaticLayout(TextUtils.ellipsize(charSequence15, this.d0, max - cm.M(12.0f), TextUtils.TruncateAt.END), j6c.E0[this.H0 ? 1 : 0], i53, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                    } catch (Exception e5) {
                                                        e = e5;
                                                        max = i53;
                                                        pj4.f(e);
                                                        if (charSequence17 instanceof Spannable) {
                                                        }
                                                        if (this.u2) {
                                                        }
                                                        this.d0 = j6c.C0[this.H0 ? 1 : 0];
                                                        charSequence21 = charSequence18;
                                                        charSequence22 = null;
                                                        Layout.Alignment alignment22 = Layout.Alignment.ALIGN_NORMAL;
                                                        if (this.u2) {
                                                        }
                                                        if (this.U1 > 0) {
                                                        }
                                                        int i2522 = max;
                                                        TextPaint textPaint622 = this.d0;
                                                        float M1022 = cm.M(1.0f);
                                                        TextUtils.TruncateAt truncateAt22 = TextUtils.TruncateAt.END;
                                                        this.h3 = gib.b(charSequence21, textPaint622, i2522, M1022, i2522, charSequence22 == null ? 1 : 2);
                                                        max = i2522;
                                                        this.l3.addAll(this.m3);
                                                        this.m3.clear();
                                                        b2 = 3;
                                                        b7b.b(this, this.h3, -2, -2, this.l3, this.m3);
                                                        this.p3 = cn.update(0, (View) this, this.p3, this.h3);
                                                        z13 = on6.a0;
                                                        StaticLayout staticLayout422 = this.C2;
                                                        if (z13) {
                                                        }
                                                        staticLayout2 = this.i3;
                                                        if (staticLayout2 != null) {
                                                        }
                                                        k0();
                                                    }
                                                }
                                            }
                                            if (charSequence17 instanceof Spannable) {
                                                try {
                                                    Spannable spannable = (Spannable) charSequence17;
                                                    for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
                                                        if ((obj instanceof ClickableSpan) || (obj instanceof xn2) || ((this.N0 == 0 && !V() && (obj instanceof wqc)) || (obj instanceof tn2) || (obj instanceof rh9) || (obj instanceof qh9) || ((obj instanceof StyleSpan) && ((StyleSpan) obj).getStyle() == 1))) {
                                                            spannable.removeSpan(obj);
                                                        }
                                                    }
                                                } catch (Exception e6) {
                                                    e = e6;
                                                    staticLayout = null;
                                                    b2 = 3;
                                                    this.h3 = staticLayout;
                                                    pj4.f(e);
                                                    this.p3 = cn.update(0, (View) this, this.p3, this.h3);
                                                    z13 = on6.a0;
                                                    StaticLayout staticLayout4222 = this.C2;
                                                    if (z13) {
                                                    }
                                                    staticLayout2 = this.i3;
                                                    if (staticLayout2 != null) {
                                                    }
                                                    k0();
                                                }
                                            }
                                            if ((!this.u2 || hwa.l1) && !R() && this.M0 != 0 && this.P0 > 1) {
                                                this.d0 = j6c.C0[this.H0 ? 1 : 0];
                                                charSequence21 = charSequence18;
                                                charSequence22 = null;
                                            } else {
                                                if ((this.u2 || hwa.l1) && !R() && charSequence18 == null) {
                                                    charSequence23 = charSequence17;
                                                    if (dg2.p0(this.j2)) {
                                                        charSequence23 = charSequence17;
                                                    }
                                                    charSequence22 = charSequence18;
                                                    charSequence21 = charSequence23;
                                                }
                                                charSequence23 = (W() || !(charSequence17 instanceof Spanned) || ((wk3[]) ((Spanned) charSequence17).getSpans(0, charSequence17.length(), wk3.class)).length > 0) ? TextUtils.ellipsize(charSequence17, this.d0, max - cm.M(12.0f), TextUtils.TruncateAt.END) : TextUtils.ellipsize(charSequence17, this.d0, max - cm.M(((this.O4 + 2) * this.U1) + 15), TextUtils.TruncateAt.END);
                                                charSequence22 = charSequence18;
                                                charSequence21 = charSequence23;
                                            }
                                            Layout.Alignment alignment222 = Layout.Alignment.ALIGN_NORMAL;
                                            if ((!this.u2 || hwa.l1) && !R()) {
                                                if (this.U1 > 0 && charSequence22 != null) {
                                                    max += cm.M(5.0f);
                                                }
                                                int i25222 = max;
                                                TextPaint textPaint6222 = this.d0;
                                                float M10222 = cm.M(1.0f);
                                                TextUtils.TruncateAt truncateAt222 = TextUtils.TruncateAt.END;
                                                this.h3 = gib.b(charSequence21, textPaint6222, i25222, M10222, i25222, charSequence22 == null ? 1 : 2);
                                                max = i25222;
                                            } else {
                                                if (this.U1 > 0) {
                                                    max += cm.M(((this.O4 + 2) * r0) + 3);
                                                    if (on6.a0 && !W()) {
                                                        this.e3 -= cm.M(((this.O4 + 2) * this.U1) + 3);
                                                    }
                                                }
                                                int i54 = max;
                                                try {
                                                    this.h3 = new StaticLayout(charSequence21, this.d0, i54, alignment222, 1.0f, 0.0f, false);
                                                    max = i54;
                                                } catch (Exception e7) {
                                                    e = e7;
                                                    b2 = 3;
                                                    max = i54;
                                                    staticLayout = null;
                                                    this.h3 = staticLayout;
                                                    pj4.f(e);
                                                    this.p3 = cn.update(0, (View) this, this.p3, this.h3);
                                                    z13 = on6.a0;
                                                    StaticLayout staticLayout42222 = this.C2;
                                                    if (z13) {
                                                    }
                                                    staticLayout2 = this.i3;
                                                    if (staticLayout2 != null) {
                                                    }
                                                    k0();
                                                }
                                            }
                                            this.l3.addAll(this.m3);
                                            this.m3.clear();
                                            b2 = 3;
                                            b7b.b(this, this.h3, -2, -2, this.l3, this.m3);
                                            this.p3 = cn.update(0, (View) this, this.p3, this.h3);
                                            z13 = on6.a0;
                                            StaticLayout staticLayout422222 = this.C2;
                                            if (z13) {
                                                if (staticLayout422222 != null && staticLayout422222.getLineCount() > 0) {
                                                    float lineRight = this.C2.getLineRight(0);
                                                    if (this.G2) {
                                                        lineRight = Math.min(this.B2, lineRight);
                                                    }
                                                    if (lineRight == this.B2) {
                                                        double ceil2 = Math.ceil(this.C2.getLineWidth(0));
                                                        if (this.G2) {
                                                            ceil2 = Math.min(this.B2, ceil2);
                                                        }
                                                        double d2 = this.B2;
                                                        if (ceil2 < d2) {
                                                            this.A2 = (int) (this.A2 - (d2 - ceil2));
                                                        }
                                                    }
                                                    if (this.n4) {
                                                        this.A2 = cm.M(21.0f) + this.A2;
                                                    }
                                                    int M37 = (int) (this.A2 + lineRight + cm.M(6.0f));
                                                    this.K2 = M37;
                                                    if (this.o4) {
                                                        this.L2 = cm.M(30.0f) + M37;
                                                    } else if (this.s4 == b2) {
                                                        this.L2 = cm.M(6.0f) + j6c.f1.getIntrinsicWidth() + M37;
                                                    }
                                                }
                                                StaticLayout staticLayout5 = this.h3;
                                                float f11 = 2.1474836E9f;
                                                if (staticLayout5 != null && (lineCount3 = staticLayout5.getLineCount()) > 0) {
                                                    float f12 = 2.1474836E9f;
                                                    for (int i55 = 0; i55 < lineCount3; i55++) {
                                                        f12 = Math.min(f12, this.h3.getLineLeft(i55));
                                                    }
                                                    this.e3 = (int) (this.e3 - f12);
                                                }
                                                StaticLayout staticLayout6 = this.k3;
                                                if (staticLayout6 != null && (lineCount2 = staticLayout6.getLineCount()) > 0) {
                                                    float f13 = 2.1474836E9f;
                                                    for (int i56 = 0; i56 < lineCount2; i56++) {
                                                        f13 = Math.min(f13, this.k3.getLineLeft(i56));
                                                    }
                                                    this.f3 = (int) (this.f3 - f13);
                                                }
                                                StaticLayout staticLayout7 = this.i3;
                                                if (staticLayout7 != null && (lineCount = staticLayout7.getLineCount()) > 0) {
                                                    for (int i57 = 0; i57 < lineCount; i57++) {
                                                        f11 = Math.min(f11, this.i3.getLineLeft(i57));
                                                    }
                                                    this.g3 = (int) (this.g3 - f11);
                                                }
                                                StaticLayout staticLayout8 = this.v3;
                                                if (staticLayout8 != null && staticLayout8.getLineCount() > 0) {
                                                    this.u3 = (int) (this.u3 - this.v3.getLineLeft(0));
                                                }
                                            } else {
                                                if (staticLayout422222 != null && staticLayout422222.getLineCount() > 0) {
                                                    float lineLeft = this.C2.getLineLeft(0);
                                                    double ceil3 = Math.ceil(this.C2.getLineWidth(0));
                                                    int M38 = cm.M(12.0f) + this.A2;
                                                    this.A2 = M38;
                                                    if (this.n4) {
                                                        this.A2 = cm.M(21.0f) + M38;
                                                    }
                                                    if (this.G2) {
                                                        ceil3 = Math.min(this.B2, ceil3);
                                                    }
                                                    boolean z34 = this.c1;
                                                    if ((z34 || this.e1 || this.f1 > 0.0f) && this.s4 == b2) {
                                                        int M39 = (int) ((((this.B2 - ceil3) + this.A2) - cm.M(6.0f)) - j6c.f1.getIntrinsicWidth());
                                                        this.K2 = M39;
                                                        this.L2 = (M39 - cm.M(6.0f)) - j6c.Z0.getIntrinsicWidth();
                                                    } else if ((z34 || this.e1 || this.f1 > 0.0f) && !this.m4 && this.s4 == 0) {
                                                        boolean z35 = this.o4;
                                                        int i58 = this.A2;
                                                        int i59 = this.B2;
                                                        if (z35) {
                                                            int M40 = (int) ((((i59 - ceil3) - lineLeft) + i58) - cm.M(24.0f));
                                                            this.K2 = M40;
                                                            this.L2 = (M40 - cm.M(6.0f)) - j6c.Z0.getIntrinsicWidth();
                                                        } else {
                                                            this.K2 = (int) ((((i59 - ceil3) + i58) - cm.M(6.0f)) - j6c.Z0.getIntrinsicWidth());
                                                        }
                                                    } else if (this.m4) {
                                                        this.K2 = (int) ((((this.B2 - ceil3) + this.A2) - cm.M(6.0f)) - j6c.c1.getIntrinsicWidth());
                                                    } else if (this.o4) {
                                                        int M41 = (int) ((((this.B2 - ceil3) - lineLeft) + this.A2) - cm.M(24.0f));
                                                        this.K2 = M41;
                                                        this.L2 = (M41 - cm.M(6.0f)) - j6c.Z0.getIntrinsicWidth();
                                                    } else {
                                                        byte b5 = this.s4;
                                                        int i60 = this.A2;
                                                        int i61 = this.B2;
                                                        if (b5 != 0) {
                                                            double M42 = ((i61 - ceil3) + i60) - cm.M(6.0f);
                                                            byte b6 = this.s4;
                                                            this.K2 = (int) (M42 - (b6 != 1 ? b6 != b2 ? j6c.e1 : j6c.f1 : j6c.d1).getIntrinsicWidth());
                                                        } else {
                                                            this.K2 = (int) ((((i61 - ceil3) + i60) - cm.M(6.0f)) - j6c.Z0.getIntrinsicWidth());
                                                        }
                                                    }
                                                    if (lineLeft == 0.0f) {
                                                        double d3 = this.B2;
                                                        if (ceil3 < d3) {
                                                            this.A2 = (int) ((d3 - ceil3) + this.A2);
                                                        }
                                                    }
                                                }
                                                StaticLayout staticLayout9 = this.h3;
                                                int i62 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                if (staticLayout9 != null && (lineCount6 = staticLayout9.getLineCount()) > 0) {
                                                    int i63 = Integer.MAX_VALUE;
                                                    int i64 = 0;
                                                    while (true) {
                                                        if (i64 >= lineCount6) {
                                                            break;
                                                        }
                                                        if (this.h3.getLineLeft(i64) != 0.0f) {
                                                            i63 = 0;
                                                            break;
                                                        } else {
                                                            i63 = Math.min(i63, (int) (max - Math.ceil(this.h3.getLineWidth(i64))));
                                                            i64++;
                                                        }
                                                    }
                                                    if (i63 != Integer.MAX_VALUE) {
                                                        this.e3 += i63;
                                                    }
                                                }
                                                StaticLayout staticLayout10 = this.i3;
                                                if (staticLayout10 != null && (lineCount5 = staticLayout10.getLineCount()) > 0) {
                                                    int i65 = Integer.MAX_VALUE;
                                                    int i66 = 0;
                                                    while (true) {
                                                        if (i66 >= lineCount5) {
                                                            break;
                                                        }
                                                        if (this.i3.getLineLeft(i66) != 0.0f) {
                                                            i65 = 0;
                                                            break;
                                                        } else {
                                                            i65 = Math.min(i65, (int) (max - Math.ceil(this.i3.getLineWidth(i66))));
                                                            i66++;
                                                        }
                                                    }
                                                    if (i65 != Integer.MAX_VALUE) {
                                                        this.g3 += i65;
                                                    }
                                                }
                                                StaticLayout staticLayout11 = this.v3;
                                                if (staticLayout11 != null && staticLayout11.getLineCount() > 0 && this.v3.getLineLeft(0) == 0.0f) {
                                                    double ceil4 = Math.ceil(this.v3.getLineWidth(0));
                                                    double d4 = max;
                                                    if (ceil4 < d4) {
                                                        this.u3 = (int) ((d4 - ceil4) + this.u3);
                                                    }
                                                }
                                                StaticLayout staticLayout12 = this.k3;
                                                if (staticLayout12 != null && (lineCount4 = staticLayout12.getLineCount()) > 0) {
                                                    for (int i67 = 0; i67 < lineCount4; i67++) {
                                                        i62 = (int) Math.min(i62, this.k3.getWidth() - this.k3.getLineRight(i67));
                                                    }
                                                    this.f3 += i62;
                                                }
                                            }
                                            staticLayout2 = this.i3;
                                            if (staticLayout2 != null && this.m2 >= 0 && staticLayout2.getText().length() > 0) {
                                                if (i7 >= 0 || (i15 = i7 + 1) >= this.i3.getText().length()) {
                                                    primaryHorizontal = this.i3.getPrimaryHorizontal(0);
                                                    primaryHorizontal2 = this.i3.getPrimaryHorizontal(1);
                                                } else {
                                                    primaryHorizontal = this.i3.getPrimaryHorizontal(i7);
                                                    primaryHorizontal2 = this.i3.getPrimaryHorizontal(i15);
                                                }
                                                int i68 = this.g3;
                                                if (primaryHorizontal >= primaryHorizontal2) {
                                                    this.F4 = (int) (i68 + primaryHorizontal);
                                                } else {
                                                    this.F4 = (int) (i68 + primaryHorizontal2 + cm.M(3.0f));
                                                }
                                            }
                                            k0();
                                        }
                                        str17 = on6.L0(2131754121);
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
                                ug7Var4 = this.i1;
                                if (ug7Var4 != null) {
                                }
                                this.T2 = false;
                                this.U2 = false;
                                this.V2 = ug7Var4 == null && ug7Var4.s4() && this.K0 == ztc.h(this.I0).e();
                                z7 = false;
                                this.J3 = false;
                                this.e4 = false;
                                this.f4 = false;
                                this.g4 = false;
                                this.w3 = false;
                                str14 = str3;
                                str15 = str14;
                                this.S2 = z7;
                                s1 = ep7.s1(this.I0);
                                if (this.m1 == 0) {
                                    this.C3 = true;
                                    this.S2 = true;
                                    i8 = s1.y2;
                                    if (i8 != 0) {
                                    }
                                }
                                str16 = str13;
                                str17 = this.O0;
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
                    if (dg2.T(this.j2)) {
                        TLRPC.Chat chat11 = this.j2;
                        if (!chat11.megagroup) {
                            if (!chat11.creator) {
                                TLRPC.TL_chatAdminRights tL_chatAdminRights = chat11.admin_rights;
                                if (tL_chatAdminRights != null) {
                                }
                                this.o2 = null;
                                this.n2 = false;
                                str2 = "d ";
                                if (!W()) {
                                }
                                if (!this.A0) {
                                    this.B0 = true;
                                    SpannableStringBuilder spannableStringBuilder112 = new SpannableStringBuilder(charSequence5);
                                    spannableStringBuilder112.insert(0, (CharSequence) str2);
                                    mq2 mq2Var32 = new mq2(getContext().getDrawable(R.drawable.mini_gift).mutate());
                                    mq2Var32.L = 1.25f;
                                    mq2Var32.M = 1.25f;
                                    mq2Var32.K = 0.9f;
                                    mq2Var32.x = 0.9f;
                                    spannableStringBuilder112.setSpan(mq2Var32, 0, 1, 0);
                                    tL_textWithEntities = ((TLRPC.TL_messageActionStarGift) this.i1.k.action).message;
                                    if (tL_textWithEntities != null) {
                                        this.d0 = j6c.C0[this.H0 ? 1 : 0];
                                    }
                                    charSequence5 = spannableStringBuilder112;
                                }
                                if (TextUtils.isEmpty(this.L0)) {
                                }
                                str13 = "";
                                ug7Var4 = this.i1;
                                if (ug7Var4 != null) {
                                }
                                this.T2 = false;
                                this.U2 = false;
                                this.V2 = ug7Var4 == null && ug7Var4.s4() && this.K0 == ztc.h(this.I0).e();
                                z7 = false;
                                this.J3 = false;
                                this.e4 = false;
                                this.f4 = false;
                                this.g4 = false;
                                this.w3 = false;
                                str14 = str3;
                                str15 = str14;
                                this.S2 = z7;
                                s1 = ep7.s1(this.I0);
                                if (this.m1 == 0) {
                                }
                                str16 = str13;
                                str17 = this.O0;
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
                    chat = this.j2;
                    if (chat != null) {
                        if (chat.left) {
                        }
                        this.o2 = null;
                        this.n2 = false;
                        str2 = "d ";
                        if (!W()) {
                        }
                        if (!this.A0) {
                        }
                        if (TextUtils.isEmpty(this.L0)) {
                        }
                        str13 = "";
                        ug7Var4 = this.i1;
                        if (ug7Var4 != null) {
                        }
                        this.T2 = false;
                        this.U2 = false;
                        this.V2 = ug7Var4 == null && ug7Var4.s4() && this.K0 == ztc.h(this.I0).e();
                        z7 = false;
                        this.J3 = false;
                        this.e4 = false;
                        this.f4 = false;
                        this.g4 = false;
                        this.w3 = false;
                        str14 = str3;
                        str15 = str14;
                        this.S2 = z7;
                        s1 = ep7.s1(this.I0);
                        if (this.m1 == 0) {
                        }
                        str16 = str13;
                        str17 = this.O0;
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
                    if (dg2.c0(chat)) {
                    }
                    str2 = "d ";
                    if (!W()) {
                    }
                    if (!this.A0) {
                    }
                    if (TextUtils.isEmpty(this.L0)) {
                    }
                    str13 = "";
                    ug7Var4 = this.i1;
                    if (ug7Var4 != null) {
                    }
                    this.T2 = false;
                    this.U2 = false;
                    this.V2 = ug7Var4 == null && ug7Var4.s4() && this.K0 == ztc.h(this.I0).e();
                    z7 = false;
                    this.J3 = false;
                    this.e4 = false;
                    this.f4 = false;
                    this.g4 = false;
                    this.w3 = false;
                    str14 = str3;
                    str15 = str14;
                    this.S2 = z7;
                    s1 = ep7.s1(this.I0);
                    if (this.m1 == 0) {
                    }
                    str16 = str13;
                    str17 = this.O0;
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
                draftMessage = this.o2;
                if (draftMessage != null) {
                    if (i2 > draftMessage.date) {
                    }
                }
                if (dg2.T(this.j2)) {
                }
                chat = this.j2;
                if (chat != null) {
                }
                if (dg2.c0(chat)) {
                }
                str2 = "d ";
                if (!W()) {
                }
                if (!this.A0) {
                }
                if (TextUtils.isEmpty(this.L0)) {
                }
                str13 = "";
                ug7Var4 = this.i1;
                if (ug7Var4 != null) {
                }
                this.T2 = false;
                this.U2 = false;
                this.V2 = ug7Var4 == null && ug7Var4.s4() && this.K0 == ztc.h(this.I0).e();
                z7 = false;
                this.J3 = false;
                this.e4 = false;
                this.f4 = false;
                this.g4 = false;
                this.w3 = false;
                str14 = str3;
                str15 = str14;
                this.S2 = z7;
                s1 = ep7.s1(this.I0);
                if (this.m1 == 0) {
                }
                str16 = str13;
                str17 = this.O0;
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
            i2 = this.U0;
            if (i2 == 0) {
                i2 = ug7Var6.k.date;
            }
            if (!this.S) {
            }
            if (!this.n2) {
            }
            draftMessage = this.o2;
            if (draftMessage != null) {
            }
            if (dg2.T(this.j2)) {
            }
            chat = this.j2;
            if (chat != null) {
            }
            if (dg2.c0(chat)) {
            }
            str2 = "d ";
            if (!W()) {
            }
            if (!this.A0) {
            }
            if (TextUtils.isEmpty(this.L0)) {
            }
            str13 = "";
            ug7Var4 = this.i1;
            if (ug7Var4 != null) {
            }
            this.T2 = false;
            this.U2 = false;
            this.V2 = ug7Var4 == null && ug7Var4.s4() && this.K0 == ztc.h(this.I0).e();
            z7 = false;
            this.J3 = false;
            this.e4 = false;
            this.f4 = false;
            this.g4 = false;
            this.w3 = false;
            str14 = str3;
            str15 = str14;
            this.S2 = z7;
            s1 = ep7.s1(this.I0);
            if (this.m1 == 0) {
            }
            str16 = str13;
            str17 = this.O0;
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
        if (on6.a0) {
        }
        if (this.J2) {
        }
        if (this.V2) {
        }
        if (this.c1) {
        }
        if (!this.o4) {
        }
        if (z11) {
        }
        if (this.n4) {
        }
        M8 = this.B2 - cm.M(12.0f);
        if (M8 < 0) {
        }
        if (charSequence16 instanceof String) {
        }
        if (this.G2) {
        }
        float f1022 = M8;
        this.U = j6c.y0[this.H0 ? 1 : 0].measureText(charSequence16.toString()) > f1022;
        if (!this.T) {
        }
        CharSequence l322 = m14.l(charSequence16, j6c.y0[this.H0 ? 1 : 0].getFontMetricsInt(), false);
        ug7 ug7Var2222 = this.i1;
        if (ug7Var2222 == null) {
        }
        if (this.T) {
        }
        this.E2 = (this.G2 || !staticLayout3.isRtlCharAt(0)) ? 0.0f : -cm.M(f3);
        this.F2 = this.C2.isRtlCharAt(0);
        this.s3 = cn.update(0, (View) this, this.s3, this.C2);
        if (this.u2) {
        }
        f4 = 39.0f;
        f5 = 8.0f;
        f6 = 13.0f;
        M = cm.M(11.0f);
        this.t3 = cm.M(32.0f);
        this.P2 = cm.M(13.0f);
        this.x3 = cm.M(42.33f);
        this.F3 = cm.M(43.0f);
        this.P3 = cm.M(42.33f);
        this.Z2 = cm.M(13.0f);
        int measuredWidth4222 = getMeasuredWidth() - cm.M(this.L + 21);
        if (on6.a0) {
        }
        this.x0.F.set(M3, M, cm.M(56.0f) + M3, cm.M(56.0f) + M);
        i11 = 0;
        while (true) {
            imageReceiverArr = this.Y1;
            if (i11 < imageReceiverArr.length) {
            }
            imageReceiverArr[i11].h0(((this.O4 + 2) * i11) + M4, ((cm.M(31.0f) + M) + (this.T ? cm.M(20.0f) : 0)) - ((this.u2 || hwa.l1 || (zjdVar = this.w0) == null || zjdVar.k()) ? 0 : cm.M(9.0f)), cm.M(18.0f), cm.M(18.0f));
            i11++;
        }
        i12 = measuredWidth4222;
        i13 = M;
        if (on6.a0) {
        }
        if (this.T) {
        }
        if (!this.u2) {
            this.P2 -= cm.M(6.0f);
            this.Z2 -= cm.M(6.0f);
            if (getIsPinned()) {
            }
            if (this.w3) {
            }
            if (this.w3) {
            }
            this.K3 = z12;
            if (z12) {
            }
            if (z16) {
            }
            max = Math.max(cm.M(12.0f), i12);
            this.j3 = cm.M((!this.u2 || hwa.l1) ? 58.0f : 62.0f);
            if (!this.u2) {
                this.j3 -= cm.M(!W() ? 10.0f : 12.0f);
                W = W();
                boolean z25222 = this.u2;
                if (!W) {
                }
                if (this.T) {
                }
                this.q3 = cn.update(0, (View) this, this.q3, this.v3);
                if (TextUtils.isEmpty(str19)) {
                }
                this.r3 = cn.update(0, (View) this, this.r3, this.k3);
                if (!TextUtils.isEmpty(charSequence15)) {
                }
                if (charSequence17 instanceof Spannable) {
                }
                if (this.u2) {
                }
                this.d0 = j6c.C0[this.H0 ? 1 : 0];
                charSequence21 = charSequence18;
                charSequence22 = null;
                Layout.Alignment alignment2222 = Layout.Alignment.ALIGN_NORMAL;
                if (this.u2) {
                }
                if (this.U1 > 0) {
                    max += cm.M(5.0f);
                }
                int i252222 = max;
                TextPaint textPaint62222 = this.d0;
                float M102222 = cm.M(1.0f);
                TextUtils.TruncateAt truncateAt2222 = TextUtils.TruncateAt.END;
                this.h3 = gib.b(charSequence21, textPaint62222, i252222, M102222, i252222, charSequence22 == null ? 1 : 2);
                max = i252222;
                this.l3.addAll(this.m3);
                this.m3.clear();
                b2 = 3;
                b7b.b(this, this.h3, -2, -2, this.l3, this.m3);
                this.p3 = cn.update(0, (View) this, this.p3, this.h3);
                z13 = on6.a0;
                StaticLayout staticLayout4222222 = this.C2;
                if (z13) {
                }
                staticLayout2 = this.i3;
                if (staticLayout2 != null) {
                    if (i7 >= 0) {
                    }
                    primaryHorizontal = this.i3.getPrimaryHorizontal(0);
                    primaryHorizontal2 = this.i3.getPrimaryHorizontal(1);
                    int i682 = this.g3;
                    if (primaryHorizontal >= primaryHorizontal2) {
                    }
                }
                k0();
            }
            this.j3 -= cm.M(!W() ? 10.0f : 12.0f);
            W = W();
            boolean z252222 = this.u2;
            if (!W) {
            }
            if (this.T) {
            }
            this.q3 = cn.update(0, (View) this, this.q3, this.v3);
            if (TextUtils.isEmpty(str19)) {
            }
            this.r3 = cn.update(0, (View) this, this.r3, this.k3);
            if (!TextUtils.isEmpty(charSequence15)) {
            }
            if (charSequence17 instanceof Spannable) {
            }
            if (this.u2) {
            }
            this.d0 = j6c.C0[this.H0 ? 1 : 0];
            charSequence21 = charSequence18;
            charSequence22 = null;
            Layout.Alignment alignment22222 = Layout.Alignment.ALIGN_NORMAL;
            if (this.u2) {
            }
            if (this.U1 > 0) {
            }
            int i2522222 = max;
            TextPaint textPaint622222 = this.d0;
            float M1022222 = cm.M(1.0f);
            TextUtils.TruncateAt truncateAt22222 = TextUtils.TruncateAt.END;
            this.h3 = gib.b(charSequence21, textPaint622222, i2522222, M1022222, i2522222, charSequence22 == null ? 1 : 2);
            max = i2522222;
            this.l3.addAll(this.m3);
            this.m3.clear();
            b2 = 3;
            b7b.b(this, this.h3, -2, -2, this.l3, this.m3);
            this.p3 = cn.update(0, (View) this, this.p3, this.h3);
            z13 = on6.a0;
            StaticLayout staticLayout42222222 = this.C2;
            if (z13) {
            }
            staticLayout2 = this.i3;
            if (staticLayout2 != null) {
            }
            k0();
        }
        this.P2 -= cm.M(6.0f);
        this.Z2 -= cm.M(6.0f);
        if (getIsPinned()) {
        }
        if (this.w3) {
        }
        if (this.w3) {
        }
        this.K3 = z12;
        if (z12) {
        }
        if (z16) {
        }
        max = Math.max(cm.M(12.0f), i12);
        this.j3 = cm.M((!this.u2 || hwa.l1) ? 58.0f : 62.0f);
        if (!this.u2) {
        }
        this.j3 -= cm.M(!W() ? 10.0f : 12.0f);
        W = W();
        boolean z2522222 = this.u2;
        if (!W) {
        }
        if (this.T) {
        }
        this.q3 = cn.update(0, (View) this, this.q3, this.v3);
        if (TextUtils.isEmpty(str19)) {
        }
        this.r3 = cn.update(0, (View) this, this.r3, this.k3);
        if (!TextUtils.isEmpty(charSequence15)) {
        }
        if (charSequence17 instanceof Spannable) {
        }
        if (this.u2) {
        }
        this.d0 = j6c.C0[this.H0 ? 1 : 0];
        charSequence21 = charSequence18;
        charSequence22 = null;
        Layout.Alignment alignment222222 = Layout.Alignment.ALIGN_NORMAL;
        if (this.u2) {
        }
        if (this.U1 > 0) {
        }
        int i25222222 = max;
        TextPaint textPaint6222222 = this.d0;
        float M10222222 = cm.M(1.0f);
        TextUtils.TruncateAt truncateAt222222 = TextUtils.TruncateAt.END;
        this.h3 = gib.b(charSequence21, textPaint6222222, i25222222, M10222222, i25222222, charSequence22 == null ? 1 : 2);
        max = i25222222;
        this.l3.addAll(this.m3);
        this.m3.clear();
        b2 = 3;
        b7b.b(this, this.h3, -2, -2, this.l3, this.m3);
        this.p3 = cn.update(0, (View) this, this.p3, this.h3);
        z13 = on6.a0;
        StaticLayout staticLayout422222222 = this.C2;
        if (z13) {
        }
        staticLayout2 = this.i3;
        if (staticLayout2 != null) {
        }
        k0();
    }

    public final void y() {
        TLRPC.Message message;
        ug7 ug7Var = this.i1;
        if (ug7Var == null || (message = ug7Var.k) == null) {
            return;
        }
        TLRPC.MessageAction messageAction = message.action;
        if ((messageAction instanceof TLRPC.TL_messageActionSetChatTheme) && this.a1) {
            ki2 e = ki2.e(this.I0);
            long j = this.K0;
            TLRPC.ChatTheme chatTheme = ((TLRPC.TL_messageActionSetChatTheme) messageAction).theme;
            e.q(j, r7c.c(chatTheme), chatTheme, false);
        }
    }

    public final void z() {
        TLRPC.Chat chat = this.j2;
        boolean z = chat != null && chat.call_active && chat.call_not_empty;
        this.y2 = z;
        this.t1 = z ? 1.0f : 0.0f;
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (kub.A1) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    public yk3(Context context, boolean z) {
        this(null, context, z, ztc.w0, null);
    }
}
