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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class xg3 extends jg0 implements f9b, tqb {
    public boolean A0;
    public boolean A1;
    public StaticLayout A2;
    public boolean A3;
    public boolean A4;
    public boolean B0;
    public boolean B1;
    public boolean B2;
    public boolean B3;
    public ValueAnimator B4;
    public boolean C0;
    public float C1;
    public float C2;
    public boolean C3;
    public long C4;
    public float D0;
    public float D1;
    public boolean D2;
    public int D3;
    public int D4;
    public boolean E;
    public tl0 E0;
    public float E1;
    public boolean E2;
    public int E3;
    public final bl3 E4;
    public boolean F;
    public boolean F0;
    public boolean F1;
    public Paint F2;
    public int F3;
    public StaticLayout F4;
    public boolean G;
    public final int G0;
    public final v51 G1;
    public Paint G2;
    public float G3;
    public int G4;
    public gha H;
    public sg3 H0;
    public final Paint H1;
    public boolean H2;
    public boolean H3;
    public int H4;
    public byte I;
    public long I0;
    public final RectF I1;
    public int I2;
    public boolean I3;
    public int I4;
    public byte J;
    public String J0;
    public qnb J1;
    public int J2;
    public int J3;
    public final ug3 J4;
    public byte K;
    public int K0;
    public boolean K1;
    public int K2;
    public LayerDrawable K3;
    public final wqb K4;
    public byte L;
    public long L0;
    public gl3 L1;
    public int L2;
    public int L3;
    public int L4;
    public final byte M;
    public String M0;
    public boolean M1;
    public int M2;
    public boolean M3;
    public byte M4;
    public final byte N;
    public int N0;
    public int N1;
    public int N2;
    public int N3;
    public int N4;
    public TLRPC.TL_forumTopic O;
    public boolean O0;
    public int O1;
    public StaticLayout O2;
    public int O3;
    public wg3 O4;
    public boolean P;
    public boolean P0;
    public String P1;
    public int P2;
    public int P3;
    public GradientDrawable P4;
    public boolean Q;
    public boolean Q0;
    public int Q1;
    public boolean Q2;
    public int Q3;
    public int Q4;
    public boolean R;
    public boolean R0;
    public q49 R1;
    public boolean R2;
    public int R3;
    public int R4;
    public boolean S;
    public int S0;
    public int S1;
    public boolean S2;
    public boolean S3;
    public Paint S4;
    public Paint T;
    public int T0;
    public boolean T1;
    public boolean T2;
    public final fn0 T3;
    public mn8 T4;
    public Paint U;
    public boolean U0;
    public Paint U1;
    public int U2;
    public ValueAnimator U3;
    public Drawable U4;
    public float V;
    public int V0;
    public final boolean[] V1;
    public int V2;
    public ValueAnimator V3;
    public int V4;
    public boolean W;
    public int W0;
    public final ImageReceiver[] W1;
    public int W2;
    public float W3;
    public Drawable W4;
    public int X0;
    public final boolean[] X1;
    public int X2;
    public float X3;
    public Drawable X4;
    public boolean Y0;
    public final boolean[] Y1;
    public int Y2;
    public StaticLayout Y3;
    public ColorFilter[] Y4;
    public int Z0;
    public final ImageReceiver Z1;
    public int Z2;
    public StaticLayout Z3;
    public int[] Z4;
    public boolean a0;
    public boolean a1;
    public na8 a2;
    public int a3;
    public StaticLayout a4;
    public Runnable a5;
    public TextPaint b0;
    public boolean b1;
    public final rc0 b2;
    public int b3;
    public StaticLayout b4;
    public Paint c0;
    public boolean c1;
    public boolean c2;
    public int c3;
    public boolean c4;
    public bc1 d0;
    public float d1;
    public float d2;
    public int d3;
    public boolean d4;
    public tg3 e0;
    public boolean e1;
    public final rg3 e2;
    public int e3;
    public boolean e4;
    public boolean f;
    public boolean f0;
    public boolean f1;
    public u09 f2;
    public StaticLayout f3;
    public int f4;
    public boolean g0;
    public s67 g1;
    public TLRPC.User g2;
    public StaticLayout g3;
    public int g4;
    public final boolean h;
    public boolean h0;
    public ArrayList h1;
    public TLRPC.Chat h2;
    public int h3;
    public int h4;
    public Drawable[] i0;
    public boolean i1;
    public TLRPC.EncryptedChat i2;
    public StaticLayout i3;
    public int i4;
    public float j0;
    public CharSequence j1;
    public CharSequence j2;
    public final Stack j3;
    public StaticLayout j4;
    public boolean k0;
    public int k1;
    public int k2;
    public final ArrayList k3;
    public boolean k4;
    public boolean l0;
    public int l1;
    public boolean l2;
    public final Stack l3;
    public boolean l4;
    public int m0;
    public int m1;
    public TLRPC.DraftMessage m2;
    public final ArrayList m3;
    public boolean m4;
    public float n;
    public float n0;
    public boolean n1;
    public final mn n2;
    public dn n3;
    public final tb n4;
    public tvb o0;
    public boolean o1;
    public boolean o2;
    public dn o3;
    public final um o4;
    public Paint p0;
    public float p1;
    public final mn p2;
    public dn p3;
    public final um p4;
    public Paint q0;
    public float q1;
    public long q2;
    public dn q3;
    public byte q4;
    public boolean r;
    public boolean r0;
    public float r1;
    public za r2;
    public int r3;
    public boolean r4;
    public q49 s;
    public boolean s0;
    public float s1;
    public final boolean s2;
    public int s3;
    public final RectF s4;
    public boolean t0;
    public int t1;
    public boolean t2;
    public StaticLayout t3;
    public jl3 t4;
    public t1d u0;
    public float u1;
    public boolean u2;
    public boolean u3;
    private Path u4;
    public final pg3 v0;
    public int v1;
    public boolean v2;
    public int v3;
    public RectF v4;
    public int w;
    private Path w0;
    public int w1;
    public boolean w2;
    public int w3;
    public int w4;
    public boolean x;
    public isa x0;
    public float x1;
    public boolean x2;
    public boolean x3;
    public int x4;
    public boolean y;
    public boolean y0;
    public boolean y1;
    public int y2;
    public float y3;
    public int y4;
    public boolean z0;
    public q49 z1;
    public int z2;
    public boolean z3;
    public float z4;

    /* JADX WARN: Multi-variable type inference failed */
    public xg3(bl3 bl3Var, Context context, boolean z, int i, wqb wqbVar) {
        super(context);
        this.h = true;
        this.y = true;
        int i2 = 0;
        this.E = false;
        byte b = 11;
        this.I = (byte) 11;
        this.J = (byte) 72;
        this.K = (byte) 70;
        this.L = (byte) 76;
        this.M = (byte) 3;
        this.N = (byte) 11;
        this.V = 42.0f;
        pg3 pg3Var = new pg3(this);
        this.v0 = pg3Var;
        this.A0 = true;
        this.D0 = 0.0f;
        this.e1 = false;
        this.f1 = false;
        this.G1 = new v51(this);
        this.H1 = new Paint(1);
        this.I1 = new RectF();
        this.M1 = false;
        this.V1 = new boolean[3];
        this.W1 = new ImageReceiver[3];
        this.X1 = new boolean[3];
        this.Y1 = new boolean[3];
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.Z1 = imageReceiver;
        this.b2 = new rc0((wqb) null);
        this.e2 = new rg3(0 == true ? 1 : 0);
        r53 r53Var = r53.h;
        this.n2 = new mn(this, 0L, 350L, r53Var);
        this.p2 = new mn(this, 0L, 350L, r53Var);
        this.j3 = new Stack();
        this.k3 = new ArrayList();
        this.l3 = new Stack();
        this.m3 = new ArrayList();
        this.M3 = true;
        this.T3 = new fn0(320L, this, r53Var);
        this.W3 = 1.0f;
        this.X3 = 1.0f;
        this.s4 = new RectF();
        this.y4 = -1;
        this.I4 = -1;
        this.J4 = new ug3(this);
        pg3Var.I = true;
        this.K4 = wqbVar;
        this.E4 = bl3Var;
        brb.S(context);
        this.E = false;
        this.F = false;
        imageReceiver.q0(hm.L(26.0f));
        while (true) {
            ImageReceiver[] imageReceiverArr = this.W1;
            if (i2 >= imageReceiverArr.length) {
                this.s2 = z;
                this.G0 = i;
                tb tbVar = new tb(b, context, this);
                this.n4 = tbVar;
                addView(tbVar);
                this.o4 = new um(hm.L(22.0f), tbVar);
                this.p4 = new um(hm.L(17.0f), this);
                this.Z1.A1 = true;
                return;
            }
            imageReceiverArr[i2] = new ImageReceiver(this);
            ImageReceiver imageReceiver2 = this.W1[i2];
            imageReceiver2.y = true;
            imageReceiver2.q0(hm.L(2.0f));
            this.W1[i2].A1 = true;
            i2++;
        }
    }

    public static SpannableStringBuilder Q(int i, CharSequence charSequence, CharSequence charSequence2) {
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

    private s67 getCaptionMessage() {
        CharSequence charSequence;
        if (this.h1 == null) {
            s67 s67Var = this.g1;
            if (s67Var == null || s67Var.z == null) {
                return null;
            }
            return s67Var;
        }
        int i = 0;
        s67 s67Var2 = null;
        for (int i2 = 0; i2 < this.h1.size(); i2++) {
            s67 s67Var3 = (s67) this.h1.get(i2);
            if (s67Var3 != null && (charSequence = s67Var3.z) != null) {
                if (!TextUtils.isEmpty(charSequence)) {
                    i++;
                }
                s67Var2 = s67Var3;
            }
        }
        if (i > 1) {
            return null;
        }
        return s67Var2;
    }

    private int getCollapsedHeight() {
        boolean z = this.s2;
        int L = hm.L((z || rha.l1) ? this.L : this.K) + 1;
        if (this.R) {
            L += hm.L(20.0f);
        }
        if (!U() || ((z || rha.l1) && !Z())) {
            return L;
        }
        return hm.L(Z() ? this.N : this.M) + L;
    }

    private Paint getPaintReorderGradient() {
        int v0 = brb.v0(brb.d6, this.K4);
        if (this.R4 != v0 || this.S4 == null) {
            this.R4 = v0;
            if (this.S4 == null) {
                this.S4 = new Paint(1);
            }
            this.S4.setShader(new LinearGradient(0.0f, 0.0f, hm.L(24.0f), 0.0f, new int[]{0, v0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        }
        return this.S4;
    }

    private TextPaint getTimeTextPaint() {
        return this.H3 ? V() ? brb.I0 : brb.J0 : brb.H0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTopicId() {
        TLRPC.TL_forumTopic tL_forumTopic = this.O;
        if (tL_forumTopic == null) {
            return 0;
        }
        return tL_forumTopic.id;
    }

    public final void C() {
        TLRPC.Message message;
        s67 s67Var = this.g1;
        if (s67Var == null || (message = s67Var.k) == null) {
            return;
        }
        TLRPC.MessageAction messageAction = message.action;
        if ((messageAction instanceof TLRPC.TL_messageActionSetChatTheme) && this.Y0) {
            gg2 e = gg2.e(this.G0);
            long j = this.I0;
            TLRPC.ChatTheme chatTheme = ((TLRPC.TL_messageActionSetChatTheme) messageAction).theme;
            e.q(j, fsb.c(chatTheme), chatTheme, false);
        }
    }

    public final void D() {
        TLRPC.Chat chat = this.h2;
        boolean z = chat != null && chat.call_active && chat.call_not_empty;
        this.w2 = z;
        this.r1 = z ? 1.0f : 0.0f;
    }

    public final void E() {
        TLRPC.User Y1;
        if (this.g2 != null && (Y1 = ye7.t1(this.G0).Y1(Long.valueOf(this.g2.id))) != null) {
            this.g2 = Y1;
        }
        this.q1 = a0() ? 1.0f : 0.0f;
    }

    public final void F() {
        za zaVar;
        boolean z = this.m0 > 0 && !this.w2 && !a0() && ((zaVar = this.r2) == null || !zaVar.a.q) && !this.v0.w;
        this.x2 = z;
        this.n0 = z ? 1.0f : 0.0f;
    }

    public final int H() {
        if (!Z() || this.k0 || this.f) {
            return getCollapsedHeight();
        }
        int L = hm.L((this.s2 || rha.l1) ? 86.0f : 91.0f);
        if (this.t2) {
            L++;
        }
        return U() ? hm.L(this.N) + L : L;
    }

    public final void I(int i, int i2) {
        this.z4 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.B4 = ofFloat;
        ofFloat.setDuration(220L);
        this.B4.setInterpolator(r53.f);
        this.x4 = i;
        this.w4 = i2;
        this.B4.addUpdateListener(new ng3(this, (byte) 2));
        this.B4.addListener(new qg3(this, (byte) 2));
        this.A4 = true;
        this.B4.start();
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
    public final boolean J(Canvas canvas) {
        boolean z;
        float f;
        float L;
        int i;
        float L2;
        float L3;
        float L4;
        float f2;
        float L5;
        float L6;
        float L7;
        float f3;
        float L8;
        float L9;
        float f4;
        float L10;
        float L11;
        float f5;
        float f6;
        float f7;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        float L12;
        ImageReceiver imageReceiver;
        Drawable drawable;
        Drawable drawable2;
        BitmapShader bitmapShader;
        za zaVar;
        BitmapShader bitmapShader2;
        mn8 mn8Var;
        TLRPC.Chat chat = this.h2;
        boolean z6 = false;
        if (chat == null || (chat.flags2 & 2048) == 0) {
            z = false;
        } else {
            float x = this.Z1.x();
            float w = this.Z1.w();
            za zaVar2 = this.r2;
            float progress = (zaVar2 == null || !zaVar2.a.q) ? 1.0f : 1.0f - zaVar2.getProgress();
            if (this.X4 == null) {
                this.X4 = getContext().getResources().getDrawable(R.drawable.star_small_outline).mutate();
            }
            int w0 = brb.w0(null, brb.d6, false);
            if (this.V4 != w0) {
                Drawable drawable3 = this.X4;
                this.V4 = w0;
                drawable3.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            }
            if (this.W4 == null) {
                this.W4 = getContext().getResources().getDrawable(R.drawable.star_small_inner).mutate();
            }
            int L13 = hm.L(19.33f);
            Rect rect = hm.Q;
            int i2 = (int) w;
            int i3 = (int) x;
            int i4 = i3 - L13;
            rect.set((hm.L(1.66f) + i2) - L13, i4, hm.L(1.66f) + i2, i3);
            rect.inset(-hm.L(1.0f), -hm.L(1.0f));
            this.X4.setBounds(rect);
            int i5 = (int) (progress * 255.0f);
            this.X4.setAlpha(i5);
            this.X4.draw(canvas);
            rect.set((hm.L(1.66f) + i2) - L13, i4, hm.L(1.66f) + i2, i3);
            this.W4.setBounds(rect);
            this.W4.setAlpha(i5);
            this.W4.draw(canvas);
            z = true;
        }
        float d = this.n2.d(this.o2 && !z);
        float f8 = 10.0f;
        if (d > 0.0f) {
            float s = this.Z1.s() + hm.L(18.0f);
            float r = this.Z1.r() + hm.L(18.0f);
            canvas.save();
            brb.s0.setColor(brb.v0(brb.d6, this.K4));
            canvas.drawCircle(r, s, hm.L(11.33f) * d, brb.s0);
            mn8 mn8Var2 = this.T4;
            if (mn8Var2 == null) {
                mn8 mn8Var3 = new mn8(brb.Ck, brb.Dk, -1, -1, this.K4);
                this.T4 = mn8Var3;
                mn8Var = mn8Var3;
            } else {
                mn8Var = mn8Var2;
            }
            mn8Var.d((int) (r - hm.L(10.0f)), 0.0f, (int) (s - hm.L(10.0f)), (int) (hm.L(10.0f) + r), 0.0f, (int) (hm.L(10.0f) + s));
            canvas.drawCircle(r, s, hm.L(10.0f) * d, this.T4.f);
            if (this.U4 == null) {
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock2).mutate();
                this.U4 = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            this.U4.setBounds((int) (r - (((r4.getIntrinsicWidth() / 2.0f) * 0.875f) * d)), (int) (s - (((this.U4.getIntrinsicHeight() / 2.0f) * 0.875f) * d)), (int) (((this.U4.getIntrinsicWidth() / 2.0f) * 0.875f * d) + r), (int) (((this.U4.getIntrinsicHeight() / 2.0f) * 0.875f * d) + s));
            this.U4.setAlpha((int) (d * 255.0f));
            this.U4.draw(canvas);
            canvas.restore();
            return false;
        }
        if (!this.O0 || this.K0 != 0 || z) {
            return false;
        }
        boolean z7 = (this.m0 <= 0 || a0() || this.w2 || this.v0.w) ? false : true;
        this.x2 = z7;
        if (this.j0 != 1.0f && (z7 || this.n0 > 0.0f)) {
            tvb tvbVar = this.o0;
            if (tvbVar != null) {
                int i6 = tvbVar.f;
                int i7 = this.m0;
                if (i6 != i7) {
                }
                if (this.p0 == null) {
                    this.p0 = new Paint(1);
                    Paint paint = new Paint(1);
                    this.q0 = paint;
                    paint.setColor(838860800);
                }
                int x2 = (int) (this.Z1.x() - hm.L(9.0f));
                boolean z8 = nd6.a0;
                pg3 pg3Var = this.v0;
                int L14 = (int) (!z8 ? pg3Var.F.left + hm.L(9.0f) : pg3Var.F.right - hm.L(9.0f));
                this.o0.setBounds(0, 0, hm.L(22.0f), hm.L(22.0f));
                this.o0.b(this.m0);
                imageReceiver = this.Z1;
                drawable = imageReceiver.b0;
                if (drawable != null || (bitmapShader2 = imageReceiver.c0) == null) {
                    drawable2 = imageReceiver.n0;
                    if (drawable2 != null || (bitmapShader = imageReceiver.d0) == null) {
                        this.p0.setShader(null);
                        if (this.Z1.n() == null && !this.Z1.n().isRecycled()) {
                            this.p0.setColor(hm.I0(this.Z1.n()));
                        } else if (this.Z1.t() instanceof kgc) {
                            Paint paint2 = this.p0;
                            rc0 rc0Var = this.b2;
                            boolean z9 = rc0Var.g;
                            int i8 = rc0Var.e;
                            if (z9) {
                                zqb i9 = brb.I.i(false);
                                i8 = brb.B(brb.I, i9 != null ? i9.c : 0, i8);
                            }
                            paint2.setColor(i8);
                        } else {
                            this.p0.setColor(((kgc) this.Z1.t()).a.a());
                        }
                        canvas.save();
                        float f9 = (1.0f - this.j0) * this.n0;
                        zaVar = this.r2;
                        if (zaVar != null) {
                            f9 *= 1.0f - zaVar.getProgress();
                        }
                        float f10 = L14;
                        float f11 = x2;
                        canvas.scale(f9, f9, f10, f11);
                        canvas.drawCircle(f10, f11, hm.N(11.0f), this.p0);
                        canvas.drawCircle(f10, f11, hm.N(11.0f), this.q0);
                        canvas.save();
                        canvas.translate(f10 - hm.N(11.0f), f11 - hm.N(11.0f));
                        this.o0.draw(canvas);
                        canvas.restore();
                        canvas.restore();
                    } else {
                        imageReceiver.j(null, drawable2, op7.d4, bitmapShader, 0, 0, 0, null);
                    }
                } else {
                    imageReceiver.j(null, drawable, op7.d4, bitmapShader2, 0, 0, 0, null);
                }
                ImageReceiver imageReceiver2 = this.Z1;
                BitmapShader bitmapShader3 = imageReceiver2.c0;
                if (bitmapShader3 != null) {
                    this.p0.setShader(bitmapShader3);
                } else {
                    BitmapShader bitmapShader4 = imageReceiver2.d0;
                    if (bitmapShader4 != null) {
                        this.p0.setShader(bitmapShader4);
                    }
                }
                canvas.save();
                float f92 = (1.0f - this.j0) * this.n0;
                zaVar = this.r2;
                if (zaVar != null) {
                }
                float f102 = L14;
                float f112 = x2;
                canvas.scale(f92, f92, f102, f112);
                canvas.drawCircle(f102, f112, hm.N(11.0f), this.p0);
                canvas.drawCircle(f102, f112, hm.N(11.0f), this.q0);
                canvas.save();
                canvas.translate(f102 - hm.N(11.0f), f112 - hm.N(11.0f));
                this.o0.draw(canvas);
                canvas.restore();
                canvas.restore();
            }
            int i10 = this.m0;
            tvb tvbVar2 = new tvb(a.b, null);
            tvbVar2.m = true;
            tvbVar2.b(i10);
            this.o0 = tvbVar2;
            if (this.p0 == null) {
            }
            int x22 = (int) (this.Z1.x() - hm.L(9.0f));
            boolean z82 = nd6.a0;
            pg3 pg3Var2 = this.v0;
            int L142 = (int) (!z82 ? pg3Var2.F.left + hm.L(9.0f) : pg3Var2.F.right - hm.L(9.0f));
            this.o0.setBounds(0, 0, hm.L(22.0f), hm.L(22.0f));
            this.o0.b(this.m0);
            imageReceiver = this.Z1;
            drawable = imageReceiver.b0;
            if (drawable != null) {
            }
            drawable2 = imageReceiver.n0;
            if (drawable2 != null) {
            }
            this.p0.setShader(null);
            if (this.Z1.n() == null) {
            }
            if (this.Z1.t() instanceof kgc) {
            }
            canvas.save();
            float f922 = (1.0f - this.j0) * this.n0;
            zaVar = this.r2;
            if (zaVar != null) {
            }
            float f1022 = L142;
            float f1122 = x22;
            canvas.scale(f922, f922, f1022, f1122);
            canvas.drawCircle(f1022, f1122, hm.N(11.0f), this.p0);
            canvas.drawCircle(f1022, f1122, hm.N(11.0f), this.q0);
            canvas.save();
            canvas.translate(f1022 - hm.N(11.0f), f1122 - hm.N(11.0f));
            this.o0.draw(canvas);
            canvas.restore();
            canvas.restore();
        }
        TLRPC.User user = this.g2;
        if (user == null || ye7.L2(user) || this.g2.bot) {
            TLRPC.Chat chat2 = this.h2;
            if (chat2 != null) {
                boolean z10 = chat2.call_active && chat2.call_not_empty;
                this.w2 = z10;
                if ((z10 || this.r1 != 0.0f) && this.j0 < 1.0f) {
                    za zaVar3 = this.r2;
                    float progress2 = (zaVar3 == null || !zaVar3.a.q) ? 1.0f : 1.0f - zaVar3.getProgress();
                    int L15 = (int) (this.v0.F.bottom - hm.L((this.s2 || rha.l1) ? 6.0f : 8.0f));
                    boolean z11 = nd6.a0;
                    f = 0.10666667f;
                    pg3 pg3Var3 = this.v0;
                    if (z11) {
                        float f12 = pg3Var3.F.left;
                        if (!this.s2 && !rha.l1) {
                            f8 = 6.0f;
                        }
                        L = f12 + hm.L(f8);
                    } else {
                        float f13 = pg3Var3.F.right;
                        if (!this.s2 && !rha.l1) {
                            f8 = 6.0f;
                        }
                        L = f13 - hm.L(f8);
                    }
                    int i11 = (int) L;
                    if (this.j0 != 0.0f) {
                        canvas.save();
                        float f14 = 1.0f - this.j0;
                        canvas.scale(f14, f14, i11, L15);
                    }
                    Paint paint3 = brb.s0;
                    int i12 = brb.d6;
                    paint3.setColor(brb.v0(i12, this.K4));
                    float f15 = i11;
                    float f16 = L15;
                    canvas.drawCircle(f15, f16, hm.L(11.0f) * this.r1 * progress2, brb.s0);
                    brb.s0.setColor(brb.v0(brb.T8, this.K4));
                    canvas.drawCircle(f15, f16, hm.L(9.0f) * this.r1 * progress2, brb.s0);
                    brb.s0.setColor(brb.v0(i12, this.K4));
                    if (!ga6.e(360928)) {
                        this.s1 = 0.65f;
                    }
                    int i13 = this.t1;
                    if (i13 != 0) {
                        i = 360928;
                        if (i13 != 1) {
                            if (i13 != 2) {
                                if (i13 == 3) {
                                    L2 = hm.L(3.0f) - (hm.L(2.0f) * this.s1);
                                    L3 = hm.L(1.0f);
                                    L4 = hm.L(2.0f);
                                    f2 = this.s1;
                                } else if (i13 == 4) {
                                    L2 = (hm.L(4.0f) * this.s1) + hm.L(1.0f);
                                    L10 = hm.L(3.0f);
                                    L11 = hm.L(2.0f);
                                    f5 = this.s1;
                                } else if (i13 == 5) {
                                    L5 = hm.L(5.0f) - (hm.L(4.0f) * this.s1);
                                    L8 = hm.L(1.0f);
                                    L9 = hm.L(4.0f);
                                    f4 = this.s1;
                                } else if (i13 == 6) {
                                    L5 = hm.L(1.0f) + (hm.L(4.0f) * this.s1);
                                    L6 = hm.L(5.0f);
                                    L7 = hm.L(4.0f);
                                    f3 = this.s1;
                                } else {
                                    L2 = hm.L(5.0f) - (hm.L(4.0f) * this.s1);
                                    L3 = hm.L(1.0f);
                                    L4 = hm.L(2.0f);
                                    f2 = this.s1;
                                }
                                f6 = L3 + (L4 * f2);
                                if (this.r1 >= 1.0f || progress2 < 1.0f) {
                                    canvas.save();
                                    float f17 = this.r1 * progress2;
                                    canvas.scale(f17, f17, f15, f16);
                                }
                                z2 = true;
                                this.s4.set(i11 - hm.L(1.0f), f16 - L2, hm.L(1.0f) + i11, L2 + f16);
                                canvas.drawRoundRect(this.s4, hm.L(1.0f), hm.L(1.0f), brb.s0);
                                float f18 = f16 - f6;
                                float f19 = f16 + f6;
                                this.s4.set(i11 - hm.L(5.0f), f18, i11 - hm.L(3.0f), f19);
                                canvas.drawRoundRect(this.s4, hm.L(1.0f), hm.L(1.0f), brb.s0);
                                this.s4.set(hm.L(3.0f) + i11, f18, hm.L(5.0f) + i11, f19);
                                canvas.drawRoundRect(this.s4, hm.L(1.0f), hm.L(1.0f), brb.s0);
                                if (this.r1 >= 1.0f || progress2 < 1.0f) {
                                    canvas.restore();
                                }
                                if (ga6.e(i)) {
                                    float f20 = this.s1 + 0.04f;
                                    this.s1 = f20;
                                    if (f20 >= 1.0f) {
                                        this.s1 = 0.0f;
                                        int i14 = this.t1 + 1;
                                        this.t1 = i14;
                                        if (i14 >= 8) {
                                            this.t1 = 0;
                                        }
                                    }
                                    z6 = true;
                                }
                                z3 = this.w2;
                                float f21 = this.r1;
                                if (z3) {
                                    if (f21 > 0.0f) {
                                        float f22 = f21 - 0.10666667f;
                                        this.r1 = f22;
                                        if (f22 < 0.0f) {
                                            this.r1 = 0.0f;
                                        }
                                    }
                                } else if (f21 < 1.0f) {
                                    float f23 = f21 + 0.10666667f;
                                    this.r1 = f23;
                                    if (f23 > 1.0f) {
                                        this.r1 = 1.0f;
                                    }
                                }
                                if (this.j0 != 0.0f) {
                                    canvas.restore();
                                }
                                z4 = this.x2;
                                float f24 = this.n0;
                                if (z4) {
                                    if (f24 < 1.0f) {
                                        f24 += f;
                                        this.n0 = f24;
                                        z5 = z2;
                                    }
                                    z5 = z6;
                                } else {
                                    if (f24 > 0.0f) {
                                        f24 -= f;
                                        this.n0 = f24;
                                        z5 = z2;
                                    }
                                    z5 = z6;
                                }
                                this.n0 = Utilities.i(f24, 1.0f, 0.0f);
                                return z5;
                            }
                            L5 = hm.L(1.0f) + (hm.L(2.0f) * this.s1);
                            L6 = hm.L(5.0f);
                            L7 = hm.L(4.0f);
                            f3 = this.s1;
                            f7 = L6 - (L7 * f3);
                            L2 = L5;
                            f6 = f7;
                            if (this.r1 >= 1.0f) {
                            }
                            canvas.save();
                            float f172 = this.r1 * progress2;
                            canvas.scale(f172, f172, f15, f16);
                            z2 = true;
                            this.s4.set(i11 - hm.L(1.0f), f16 - L2, hm.L(1.0f) + i11, L2 + f16);
                            canvas.drawRoundRect(this.s4, hm.L(1.0f), hm.L(1.0f), brb.s0);
                            float f182 = f16 - f6;
                            float f192 = f16 + f6;
                            this.s4.set(i11 - hm.L(5.0f), f182, i11 - hm.L(3.0f), f192);
                            canvas.drawRoundRect(this.s4, hm.L(1.0f), hm.L(1.0f), brb.s0);
                            this.s4.set(hm.L(3.0f) + i11, f182, hm.L(5.0f) + i11, f192);
                            canvas.drawRoundRect(this.s4, hm.L(1.0f), hm.L(1.0f), brb.s0);
                            if (this.r1 >= 1.0f) {
                            }
                            canvas.restore();
                            if (ga6.e(i)) {
                            }
                            z3 = this.w2;
                            float f212 = this.r1;
                            if (z3) {
                            }
                            if (this.j0 != 0.0f) {
                            }
                            z4 = this.x2;
                            float f242 = this.n0;
                            if (z4) {
                            }
                            this.n0 = Utilities.i(f242, 1.0f, 0.0f);
                            return z5;
                        }
                        L5 = hm.L(5.0f) - (hm.L(4.0f) * this.s1);
                        L8 = hm.L(1.0f);
                        L9 = hm.L(4.0f);
                        f4 = this.s1;
                        f7 = L8 + (L9 * f4);
                        L2 = L5;
                        f6 = f7;
                        if (this.r1 >= 1.0f) {
                        }
                        canvas.save();
                        float f1722 = this.r1 * progress2;
                        canvas.scale(f1722, f1722, f15, f16);
                        z2 = true;
                        this.s4.set(i11 - hm.L(1.0f), f16 - L2, hm.L(1.0f) + i11, L2 + f16);
                        canvas.drawRoundRect(this.s4, hm.L(1.0f), hm.L(1.0f), brb.s0);
                        float f1822 = f16 - f6;
                        float f1922 = f16 + f6;
                        this.s4.set(i11 - hm.L(5.0f), f1822, i11 - hm.L(3.0f), f1922);
                        canvas.drawRoundRect(this.s4, hm.L(1.0f), hm.L(1.0f), brb.s0);
                        this.s4.set(hm.L(3.0f) + i11, f1822, hm.L(5.0f) + i11, f1922);
                        canvas.drawRoundRect(this.s4, hm.L(1.0f), hm.L(1.0f), brb.s0);
                        if (this.r1 >= 1.0f) {
                        }
                        canvas.restore();
                        if (ga6.e(i)) {
                        }
                        z3 = this.w2;
                        float f2122 = this.r1;
                        if (z3) {
                        }
                        if (this.j0 != 0.0f) {
                        }
                        z4 = this.x2;
                        float f2422 = this.n0;
                        if (z4) {
                        }
                        this.n0 = Utilities.i(f2422, 1.0f, 0.0f);
                        return z5;
                    }
                    i = 360928;
                    L2 = (hm.L(4.0f) * this.s1) + hm.L(1.0f);
                    L10 = hm.L(3.0f);
                    L11 = hm.L(2.0f);
                    f5 = this.s1;
                    f6 = L10 - (L11 * f5);
                    if (this.r1 >= 1.0f) {
                    }
                    canvas.save();
                    float f17222 = this.r1 * progress2;
                    canvas.scale(f17222, f17222, f15, f16);
                    z2 = true;
                    this.s4.set(i11 - hm.L(1.0f), f16 - L2, hm.L(1.0f) + i11, L2 + f16);
                    canvas.drawRoundRect(this.s4, hm.L(1.0f), hm.L(1.0f), brb.s0);
                    float f18222 = f16 - f6;
                    float f19222 = f16 + f6;
                    this.s4.set(i11 - hm.L(5.0f), f18222, i11 - hm.L(3.0f), f19222);
                    canvas.drawRoundRect(this.s4, hm.L(1.0f), hm.L(1.0f), brb.s0);
                    this.s4.set(hm.L(3.0f) + i11, f18222, hm.L(5.0f) + i11, f19222);
                    canvas.drawRoundRect(this.s4, hm.L(1.0f), hm.L(1.0f), brb.s0);
                    if (this.r1 >= 1.0f) {
                    }
                    canvas.restore();
                    if (ga6.e(i)) {
                    }
                    z3 = this.w2;
                    float f21222 = this.r1;
                    if (z3) {
                    }
                    if (this.j0 != 0.0f) {
                    }
                    z4 = this.x2;
                    float f24222 = this.n0;
                    if (z4) {
                    }
                    this.n0 = Utilities.i(f24222, 1.0f, 0.0f);
                    return z5;
                }
            }
        } else {
            boolean a0 = a0();
            this.C0 = a0;
            if (a0 || this.q1 != 0.0f) {
                int L16 = (int) (this.v0.F.bottom - hm.L((this.s2 || rha.l1) ? 6.0f : 8.0f));
                boolean z12 = nd6.a0;
                pg3 pg3Var4 = this.v0;
                if (z12) {
                    float f25 = pg3Var4.F.left;
                    if (!this.s2 && !rha.l1) {
                        f8 = 6.0f;
                    }
                    L12 = f25 + hm.L(f8);
                } else {
                    float f26 = pg3Var4.F.right;
                    if (!this.s2 && !rha.l1) {
                        f8 = 6.0f;
                    }
                    L12 = f26 - hm.L(f8);
                }
                int i15 = (int) L12;
                brb.s0.setColor(brb.v0(brb.d6, this.K4));
                float f27 = i15;
                float f28 = L16;
                canvas.drawCircle(f27, f28, hm.L(7.0f) * this.q1, brb.s0);
                brb.s0.setColor(brb.v0(brb.T8, this.K4));
                canvas.drawCircle(f27, f28, hm.L(5.0f) * this.q1, brb.s0);
                float f29 = this.q1;
                if (a0) {
                    if (f29 < 1.0f) {
                        float f30 = f29 + 0.10666667f;
                        this.q1 = f30;
                        if (f30 > 1.0f) {
                            this.q1 = 1.0f;
                        }
                        z6 = true;
                    }
                } else if (f29 > 0.0f) {
                    float f31 = f29 - 0.10666667f;
                    this.q1 = f31;
                    if (f31 < 0.0f) {
                        this.q1 = 0.0f;
                    }
                    z6 = true;
                }
            }
        }
        f = 0.10666667f;
        z2 = true;
        z4 = this.x2;
        float f242222 = this.n0;
        if (z4) {
        }
        this.n0 = Utilities.i(f242222, 1.0f, 0.0f);
        return z5;
    }

    public final void K(Canvas canvas, boolean z, boolean z2, boolean z3, boolean z4, float f) {
        if (f != 0.0f || z4) {
            float f2 = (f * 0.5f) + 0.5f;
            if (z) {
                jg0.s(this.W2, this.X2, brb.W0);
                if (f != 1.0f) {
                    canvas.save();
                    canvas.scale(f2, f2, brb.W0.getBounds().centerX(), brb.V0.getBounds().centerY());
                    brb.W0.setAlpha((int) (f * 255.0f));
                }
                brb.W0.draw(canvas);
                if (f != 1.0f) {
                    canvas.restore();
                    brb.W0.setAlpha(op7.d4);
                }
                invalidate();
                return;
            }
            if (z3) {
                if (!z2) {
                    jg0.s(this.V2, this.X2, brb.S0);
                    if (f != 1.0f) {
                        canvas.save();
                        canvas.scale(f2, f2, brb.S0.getBounds().centerX(), brb.V0.getBounds().centerY());
                        brb.S0.setAlpha((int) (f * 255.0f));
                    }
                    brb.S0.draw(canvas);
                    if (f != 1.0f) {
                        canvas.restore();
                        brb.S0.setAlpha(op7.d4);
                        return;
                    }
                    return;
                }
                jg0.s(this.Y2, this.X2, brb.V0);
                if (z4) {
                    canvas.save();
                    canvas.scale(f2, f2, brb.V0.getBounds().centerX(), brb.V0.getBounds().centerY());
                    brb.V0.setAlpha((int) (255.0f * f));
                } else if (f != 0.0f) {
                    canvas.save();
                    canvas.scale(f2, f2, brb.V0.getBounds().centerX(), brb.V0.getBounds().centerY());
                    int i = (int) (255.0f * f);
                    brb.V0.setAlpha(i);
                    brb.U0.setAlpha(i);
                }
                brb.V0.draw(canvas);
                if (z4) {
                    canvas.restore();
                    canvas.save();
                    canvas.translate((1.0f - f) * hm.L(4.0f), 0.0f);
                }
                jg0.s(this.U2, this.X2, brb.U0);
                brb.U0.draw(canvas);
                if (z4) {
                    canvas.restore();
                    brb.V0.setAlpha(op7.d4);
                } else if (f != 0.0f) {
                    canvas.restore();
                    brb.V0.setAlpha(op7.d4);
                    brb.U0.setAlpha(op7.d4);
                }
            }
        }
    }

    public final void L(Canvas canvas, boolean z, int i, int i2, int i3, float f, boolean z2) {
        float f2;
        Paint paint;
        boolean z3;
        RectF rectF;
        RectF rectF2;
        boolean z4 = Z() || Y();
        if (!(this.H3 && this.M3) && this.W3 == 1.0f) {
            return;
        }
        float f3 = (this.T0 != 0 || this.U0) ? this.W3 : 1.0f - this.W3;
        int i4 = op7.d4;
        if (z2) {
            if (this.U == null) {
                Paint paint2 = new Paint();
                this.U = paint2;
                paint2.setStyle(Paint.Style.STROKE);
                this.U.setStrokeWidth(hm.L(2.0f));
                this.U.setStrokeJoin(Paint.Join.ROUND);
                this.U.setStrokeCap(Paint.Cap.ROUND);
            }
            f2 = 1.0f;
            this.U.setColor(co2.f(Color.alpha(r14) / 255.0f, brb.w0(null, brb.d6, false), co2.p(brb.w0(null, brb.s9, false), op7.d4)));
        } else {
            f2 = 1.0f;
        }
        if (this.Q && this.O.read_inbox_max_id == 0) {
            paint = this.T;
            if (paint == null) {
                paint = new Paint();
                this.T = paint;
            }
            int v0 = brb.v0(z ? brb.Vk : brb.Uk, this.K4);
            paint.setColor(v0);
            brb.L0.setColor(v0);
            i4 = z ? 30 : 40;
            z3 = true;
        } else {
            paint = (z || this.K0 != 0) ? brb.x0 : brb.v0;
            z3 = false;
        }
        StaticLayout staticLayout = this.Z3;
        RectF rectF3 = this.s4;
        if (staticLayout == null || this.T0 == 0) {
            if (this.T0 != 0) {
                staticLayout = this.Y3;
            }
            paint.setAlpha((int) ((f2 - this.y3) * i4));
            brb.L0.setAlpha((int) ((f2 - this.y3) * 255.0f));
            float f4 = i;
            rectF3.set(i2, f4, hm.L(12.666f) + this.P3 + i2, hm.L(20.666f) + i);
            int save = canvas.save();
            if (f != f2) {
                canvas.scale(f, f, rectF3.centerX(), rectF3.centerY());
            }
            if (f3 != f2) {
                canvas.scale(f3, f3, rectF3.centerX(), rectF3.centerY());
            }
            if (z4) {
                if (this.u4 == null || (rectF = this.v4) == null || !rectF.equals(rectF3)) {
                    RectF rectF4 = this.v4;
                    if (rectF4 == null) {
                        this.v4 = new RectF(rectF3);
                    } else {
                        rectF4.set(rectF3);
                    }
                    Path path = this.u4;
                    if (path == null) {
                        path = new Path();
                        this.u4 = path;
                    }
                    ixd.a(path, this.v4, hm.L(10.33f));
                }
                canvas.drawPath(this.u4, paint);
                if (z2) {
                    canvas.drawPath(this.u4, this.U);
                }
            } else {
                canvas.drawRoundRect(rectF3, hm.L(11.5f), hm.L(11.5f), paint);
                if (z2) {
                    canvas.drawRoundRect(rectF3, hm.L(11.5f), hm.L(11.5f), this.U);
                }
            }
            if (staticLayout != null) {
                canvas.save();
                canvas.translate(hm.L(6.333f) + i2, hm.N(3.0f) + f4);
                staticLayout.draw(canvas);
                canvas.restore();
            }
            canvas.restoreToCount(save);
        } else {
            paint.setAlpha((int) ((f2 - this.y3) * i4));
            brb.L0.setAlpha((int) ((f2 - this.y3) * 255.0f));
            float f5 = f3 * 2.0f;
            float f6 = f5 > f2 ? f2 : f5;
            float f7 = f2 - f6;
            float f8 = (i3 * f7) + (i2 * f6);
            float f9 = i;
            rectF3.set(f8, f9, (this.Q3 * f7) + (this.P3 * f6) + f8 + hm.L(12.666f), hm.L(20.666f) + i);
            float interpolation = ((f3 <= 0.5f ? r53.g.getInterpolation(f5) : r53.i.getInterpolation(f2 - ((f3 - 0.5f) * 2.0f))) * 0.1f) + f2;
            canvas.save();
            float f10 = interpolation * f;
            canvas.scale(f10, f10, rectF3.centerX(), rectF3.centerY());
            if (z4) {
                if (this.u4 == null || (rectF2 = this.v4) == null || !rectF2.equals(rectF3)) {
                    RectF rectF5 = this.v4;
                    if (rectF5 == null) {
                        this.v4 = new RectF(rectF3);
                    } else {
                        rectF5.set(rectF3);
                    }
                    Path path2 = this.u4;
                    if (path2 == null) {
                        path2 = new Path();
                        this.u4 = path2;
                    }
                    ixd.a(path2, this.v4, hm.L(10.33f));
                }
                canvas.drawPath(this.u4, paint);
                if (z2) {
                    canvas.drawPath(this.u4, this.U);
                }
            } else {
                canvas.drawRoundRect(rectF3, hm.L(11.5f), hm.L(11.5f), paint);
                if (z2) {
                    canvas.drawRoundRect(rectF3, hm.L(11.5f), hm.L(11.5f), this.U);
                }
            }
            if (this.a4 != null) {
                canvas.save();
                canvas.translate(hm.N(6.333f) + f8, hm.N(3.0f) + f9);
                this.a4.draw(canvas);
                canvas.restore();
            }
            int alpha = brb.L0.getAlpha();
            float f11 = alpha;
            brb.L0.setAlpha((int) (f11 * f6));
            if (this.b4 != null) {
                canvas.save();
                canvas.translate(hm.N(6.333f) + f8, hm.N(3.0f) + ((this.S3 ? hm.L(17.0f) : -hm.L(17.0f)) * f7) + f9);
                this.b4.draw(canvas);
                canvas.restore();
            } else if (this.Y3 != null) {
                canvas.save();
                canvas.translate(hm.N(6.333f) + f8, hm.N(3.0f) + ((this.S3 ? hm.L(17.0f) : -hm.L(17.0f)) * f7) + f9);
                this.Y3.draw(canvas);
                canvas.restore();
            }
            if (this.Z3 != null) {
                brb.L0.setAlpha((int) (f11 * f7));
                canvas.save();
                canvas.translate(hm.N(6.333f) + f8, hm.N(3.0f) + ((this.S3 ? -hm.L(17.0f) : hm.L(17.0f)) * f6) + f9);
                this.Z3.draw(canvas);
                canvas.restore();
            }
            brb.L0.setAlpha(alpha);
            canvas.restore();
        }
        if (z3) {
            brb.L0.setColor(brb.w0(null, brb.W8, false));
        }
    }

    public boolean M() {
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
    public final CharSequence O() {
        TLRPC.Chat N0;
        TLRPC.User user;
        TLRPC.User Y1;
        String M0;
        int i = this.G0;
        ye7 t1 = ye7.t1(i);
        ArrayList X0 = t1.X0(this.K0);
        this.N0 = X0.size();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int size = X0.size();
        for (int i2 = 0; i2 < size; i2++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) X0.get(i2);
            if (!t1.z2(dialog.id)) {
                boolean B = fh3.B(dialog.id);
                long j = dialog.id;
                if (!B) {
                    boolean D = fh3.D(j);
                    long j2 = dialog.id;
                    if (!D) {
                        N0 = t1.N0(Long.valueOf(-j2));
                        user = null;
                        if (N0 == null) {
                            M0 = N0.title.replace('\n', ' ');
                        } else if (user == null) {
                            continue;
                        } else {
                            M0 = nec.z(user) ? nd6.M0(2131749050, null) : hm.U(rw2.m(0, user.first_name, user.last_name).replace('\n', ' '));
                        }
                        if (spannableStringBuilder.length() > 0) {
                            spannableStringBuilder.append(", ");
                        }
                        int length = spannableStringBuilder.length();
                        int length2 = M0.length() + length;
                        spannableStringBuilder.append((CharSequence) M0);
                        if (dialog.unread_count > 0) {
                            spannableStringBuilder.setSpan(new bbc(hm.o(), brb.v0(brb.Y8, this.K4)), length, length2, 33);
                        }
                        if (spannableStringBuilder.length() <= 150) {
                            break;
                        }
                    } else {
                        Y1 = t1.Y1(Long.valueOf(j2));
                    }
                } else {
                    TLRPC.EncryptedChat b1 = t1.b1(Integer.valueOf((int) (j & 4294967295L)));
                    Y1 = b1 != null ? t1.Y1(Long.valueOf(b1.user_id)) : null;
                }
                user = Y1;
                N0 = null;
                if (N0 == null) {
                }
                if (spannableStringBuilder.length() > 0) {
                }
                int length3 = spannableStringBuilder.length();
                int length22 = M0.length() + length3;
                spannableStringBuilder.append((CharSequence) M0);
                if (dialog.unread_count > 0) {
                }
                if (spannableStringBuilder.length() <= 150) {
                }
            }
        }
        if (ye7.t1(i).e0.C(true) > 0) {
            int max = Math.max(1, ye7.t1(i).e0.C(true));
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append(", ");
            }
            spannableStringBuilder.append(nd6.G(max, "Stories", new Object[0]));
        }
        return uw3.m(spannableStringBuilder, brb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), false, null, 0);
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
    public final CharSequence P() {
        TLRPC.Chat N0;
        TLRPC.User user;
        TLRPC.User Y1;
        String M0;
        ye7 t1 = ye7.t1(this.G0);
        ArrayList arrayList = (ArrayList) t1.x.f(-this.I0);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
            if (!t1.z2(dialog.id)) {
                boolean B = fh3.B(dialog.id);
                long j = dialog.id;
                if (!B) {
                    boolean D = fh3.D(j);
                    long j2 = dialog.id;
                    if (!D) {
                        N0 = t1.N0(Long.valueOf(-j2));
                        user = null;
                        if (N0 == null) {
                            M0 = N0.title.replace('\n', ' ');
                        } else if (user == null) {
                            continue;
                        } else {
                            M0 = nec.z(user) ? nd6.M0(2131749050, null) : hm.U(rw2.m(0, user.first_name, user.last_name).replace('\n', ' '));
                        }
                        if (spannableStringBuilder.length() > 0) {
                            spannableStringBuilder.append(", ");
                        }
                        int length = spannableStringBuilder.length();
                        int length2 = M0.length() + length;
                        spannableStringBuilder.append((CharSequence) M0);
                        if (dialog.unread_count > 0) {
                            spannableStringBuilder.setSpan(new bbc(hm.o(), brb.v0(brb.Y8, this.K4)), length, length2, 33);
                        }
                        if (spannableStringBuilder.length() <= 150) {
                            break;
                        }
                    } else {
                        Y1 = t1.Y1(Long.valueOf(j2));
                    }
                } else {
                    TLRPC.EncryptedChat b1 = t1.b1(Integer.valueOf((int) (j & 4294967295L)));
                    Y1 = b1 != null ? t1.Y1(Long.valueOf(b1.user_id)) : null;
                }
                user = Y1;
                N0 = null;
                if (N0 == null) {
                }
                if (spannableStringBuilder.length() > 0) {
                }
                int length3 = spannableStringBuilder.length();
                int length22 = M0.length() + length3;
                spannableStringBuilder.append((CharSequence) M0);
                if (dialog.unread_count > 0) {
                }
                if (spannableStringBuilder.length() <= 150) {
                }
            }
        }
        return uw3.m(spannableStringBuilder, brb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), false, null, 0);
    }

    public final CharSequence R() {
        wg3 wg3Var = this.O4;
        if (wg3Var == null) {
            wg3Var = new wg3(this);
            this.O4 = wg3Var;
        }
        wg3Var.a(this.G0, this.g1, this.h2);
        this.O4.getClass();
        wg3 wg3Var2 = this.O4;
        this.N4 = wg3Var2.c;
        this.g0 = wg3Var2.d;
        return wg3Var2.g;
    }

    public final ColorFilter S(int i, int i2) {
        ColorFilter[] colorFilterArr = this.Y4;
        if (colorFilterArr == null) {
            this.Z4 = new int[4];
            colorFilterArr = new ColorFilter[4];
            this.Y4 = colorFilterArr;
        }
        if (i2 != this.Z4[i] || colorFilterArr[i] == null) {
            this.Z4[i] = i2;
            colorFilterArr[i] = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
        }
        return this.Y4[i];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [android.view.View, xg3] */
    /* JADX WARN: Type inference failed for: r3v6, types: [android.text.Spannable, android.text.SpannableString, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.CharSequence] */
    public final SpannableStringBuilder T(int i, CharSequence charSequence, String str, boolean z) {
        CharSequence J2;
        TLRPC.Message message;
        CharSequence charSequence2;
        String G;
        CharSequence charSequence3;
        SpannableStringBuilder valueOf;
        s67 captionMessage = getCaptionMessage();
        s67 s67Var = this.g1;
        CharSequence charSequence4 = s67Var != null ? s67Var.v : null;
        this.f0 = true;
        if (!TextUtils.isEmpty(str)) {
            return Q(i, str, charSequence);
        }
        s67 s67Var2 = this.g1;
        TLRPC.Message message2 = s67Var2.k;
        if (message2 instanceof TLRPC.TL_messageService) {
            CharSequence charSequence5 = s67Var2.w;
            if (charSequence5 == null || ((message2.action instanceof TLRPC.TL_messageActionTopicCreate) && this.Q)) {
                charSequence5 = s67Var2.v;
            }
            if (s67.D4(s67Var2)) {
                valueOf = Q(i, charSequence5, charSequence);
                if (this.g1.i2[0] instanceof rp4) {
                    int i2 = this.G0;
                    TLRPC.TL_forumTopic f = ye7.t1(i2).h4.f(-s67.B0(this.g1.k), s67.b2(i2, this.g1.k, true, false));
                    if (f != null) {
                        ((rp4) this.g1.i2[0]).b(f.icon_color);
                    }
                }
            } else {
                this.f0 = false;
                valueOf = SpannableStringBuilder.valueOf(charSequence5);
            }
            if (z) {
                y(valueOf);
            }
            return valueOf;
        }
        if (captionMessage != null && (charSequence3 = captionMessage.z) != null) {
            String charSequence6 = charSequence3.toString();
            String str2 = !this.W ? "" : s67.K4(captionMessage.k) ? "📹 " : s67.Q4(captionMessage.k) ? "🎤 " : captionMessage.I3() ? "🎧 " : s67.R3(captionMessage.k) ? "🖼 " : "📎 ";
            if (captionMessage.r2() && !TextUtils.isEmpty(captionMessage.k.message)) {
                CharSequence charSequence7 = captionMessage.c2;
                int measuredWidth = getMeasuredWidth() - hm.L(this.J + 47);
                if (this.a0) {
                    if (!TextUtils.isEmpty(charSequence)) {
                        measuredWidth = (int) (measuredWidth - this.b0.measureText(charSequence.toString()));
                    }
                    measuredWidth = (int) (measuredWidth - this.b0.measureText(": "));
                }
                if (measuredWidth > 0 && captionMessage.b2) {
                    charSequence7 = hm.Q(charSequence7, (String) captionMessage.a2.get(0), measuredWidth, this.b0);
                }
                return new SpannableStringBuilder(str2).append(charSequence7);
            }
            int length = charSequence6.length();
            CharSequence charSequence8 = charSequence6;
            if (length > 150) {
                charSequence8 = charSequence6.subSequence(0, op7.f2);
            }
            SpannableString spannableString = new SpannableString(charSequence8);
            captionMessage.T5();
            iu6.h(captionMessage.k.entities, charSequence8, spannableString, op7.m4);
            TLRPC.Message message3 = captionMessage.k;
            if (message3 != null) {
                ArrayList<TLRPC.MessageEntity> arrayList = message3.entities;
                TextPaint textPaint = this.b0;
                iu6.a(textPaint != null ? textPaint.getFontMetricsInt() : null, spannableString, arrayList);
            }
            CharSequence append = new SpannableStringBuilder(str2).append(hm.J2(spannableString));
            if (z) {
                append = y(append);
            }
            return Q(i, append, charSequence);
        }
        TL_iv.RichMessage richMessage = message2.rich_message;
        wqb wqbVar = this.K4;
        if (richMessage != null) {
            boolean O2 = richMessage.blocks.size() == 1 ? s67.O2(this.g1.k.rich_message.blocks.get(0)) : false;
            SpannableStringBuilder Q = Q(i, this.g1.v, charSequence);
            if (O2 && !Z()) {
                try {
                    Q.setSpan(new kp4(brb.p9, wqbVar), this.a0 ? charSequence.length() + 2 : 0, Q.length(), 33);
                    return Q;
                } catch (Exception e) {
                    fd4.g(e, true);
                }
            }
            return Q;
        }
        if (message2.media == null || s67Var2.F3()) {
            s67 s67Var3 = this.g1;
            String str3 = s67Var3.k.message;
            if (str3 == null) {
                return new SpannableStringBuilder();
            }
            if (s67Var3.r2()) {
                CharSequence charSequence9 = this.g1.c2;
                J2 = str3;
                if (charSequence9 != null) {
                    J2 = charSequence9;
                }
                int measuredWidth2 = getMeasuredWidth() - hm.L(this.J + 33);
                if (this.a0) {
                    if (!TextUtils.isEmpty(charSequence)) {
                        measuredWidth2 = (int) (measuredWidth2 - this.b0.measureText(charSequence.toString()));
                    }
                    measuredWidth2 = (int) (measuredWidth2 - this.b0.measureText(": "));
                }
                if (measuredWidth2 > 0) {
                    J2 = hm.Q(J2, (String) this.g1.a2.get(0), measuredWidth2, this.b0);
                }
            } else {
                int length2 = str3.length();
                CharSequence charSequence10 = str3;
                if (length2 > 150) {
                    charSequence10 = str3.subSequence(0, op7.f2);
                }
                J2 = hm.J2(charSequence10);
            }
            ?? spannableString2 = new SpannableString(J2);
            s67 s67Var4 = this.g1;
            if (s67Var4 != null) {
                s67Var4.T5();
            }
            s67 s67Var5 = this.g1;
            Pattern pattern = iu6.U1;
            iu6.h(s67Var5.k.entities, s67Var5.v, spannableString2, op7.m4);
            s67 s67Var6 = this.g1;
            if (s67Var6 != null && (message = s67Var6.k) != null) {
                ArrayList<TLRPC.MessageEntity> arrayList2 = message.entities;
                TextPaint textPaint2 = this.b0;
                iu6.a(textPaint2 != null ? textPaint2.getFontMetricsInt() : null, spannableString2, arrayList2);
            }
            if (z) {
                spannableString2 = y(spannableString2);
            }
            return Q(i, spannableString2, charSequence);
        }
        this.b0 = brb.G0[this.F0 ? 1 : 0];
        int i3 = brb.o9;
        s67 s67Var7 = this.g1;
        TLRPC.MessageMedia messageMedia = s67Var7.k.media;
        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
            TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageMediaPoll.poll.question;
            if (tL_textWithEntities == null || tL_textWithEntities.entities == null) {
                charSequence2 = eh3.a(R.drawable.dialog_media_poll_20, tL_textWithEntities.text, true);
            } else {
                SpannableString spannableString3 = new SpannableString(tL_messageMediaPoll.poll.question.text.replace('\n', ' '));
                TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_messageMediaPoll.poll.question;
                iu6.h(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableString3, -1);
                iu6.a(brb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), spannableString3, tL_messageMediaPoll.poll.question.entities);
                charSequence2 = eh3.a(R.drawable.dialog_media_poll_20, spannableString3, true);
            }
        } else if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
            TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_messageMediaToDo.todo.title;
            if (tL_textWithEntities3 == null || tL_textWithEntities3.entities == null) {
                charSequence2 = eh3.a(R.drawable.dialog_media_checklist_20, tL_textWithEntities3.text, true);
            } else {
                SpannableString spannableString4 = new SpannableString(tL_messageMediaToDo.todo.title.text.replace('\n', ' '));
                TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_messageMediaToDo.todo.title;
                iu6.h(tL_textWithEntities4.entities, tL_textWithEntities4.text, spannableString4, -1);
                iu6.a(brb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), spannableString4, tL_messageMediaToDo.todo.title.entities);
                charSequence2 = eh3.a(R.drawable.dialog_media_checklist_20, spannableString4, true);
            }
        } else if (messageMedia instanceof TLRPC.TL_messageMediaGame) {
            charSequence2 = eh3.a(R.drawable.dialog_media_game_20, messageMedia.game.title, true);
        } else if (messageMedia instanceof TLRPC.TL_messageMediaInvoice) {
            charSequence2 = messageMedia.title;
        } else if (s67Var7.D == 14) {
            charSequence2 = b10.j("🎧 \u2068", s67Var7.w1(true), " - ", this.g1.y1(true), "\u2069");
        } else if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
            int size = ((TLRPC.TL_messageMediaPaidMedia) messageMedia).extended_media.size();
            charSequence2 = h2b.T0(nd6.a0(null, null, 2131753910, this.T1 ? size > 1 ? nd6.G(size, "Media", new Object[0]) : nd6.M0(2131753894, null) : size > 1 ? nd6.G(size, "Photos", new Object[0]) : nd6.M0(2131753909, null)));
            i3 = brb.p9;
        } else if (this.S1 > 1) {
            boolean z2 = this.T1;
            ArrayList arrayList3 = this.h1;
            if (z2) {
                G = nd6.G(arrayList3 == null ? 0 : arrayList3.size(), "Media", new Object[0]);
            } else {
                G = nd6.G(arrayList3 == null ? 0 : arrayList3.size(), "Photos", new Object[0]);
            }
            charSequence2 = G;
            i3 = brb.p9;
        } else {
            charSequence2 = charSequence4.toString();
            i3 = brb.p9;
        }
        if (charSequence2 instanceof String) {
            charSequence2 = ((String) charSequence2).replace('\n', ' ');
        }
        if (z) {
            charSequence2 = y(charSequence2);
        }
        SpannableStringBuilder Q2 = Q(i, charSequence2, charSequence);
        if (!Z()) {
            try {
                Q2.setSpan(new kp4(i3, wqbVar), this.a0 ? charSequence.length() + 2 : 0, Q2.length(), 33);
                return Q2;
            } catch (Exception e2) {
                fd4.g(e2, true);
            }
        }
        return Q2;
    }

    public final boolean U() {
        t1d t1dVar = this.u0;
        return (t1dVar == null || ((ArrayList) t1dVar.d).isEmpty()) ? false : true;
    }

    public final boolean V() {
        if (de2.Y(this.h2)) {
            return !this.f1;
        }
        if (this.Q) {
            return this.b1;
        }
        TLRPC.Chat chat = this.h2;
        return (chat != null && chat.forum && this.O == null) ? !this.e1 : this.a1;
    }

    public final boolean W() {
        return this.K0 > 0;
    }

    public final boolean Y() {
        return this.K0 != 0;
    }

    public boolean Z() {
        TLRPC.Chat chat;
        if (W() || this.Q0 || (chat = this.h2) == null) {
            return false;
        }
        if (!chat.forum) {
            if (!de2.p0(chat)) {
                return false;
            }
            if (!de2.A(this.G0, this.h2, 24)) {
                return false;
            }
        }
        return !this.Q;
    }

    public final boolean a0() {
        TLRPC.User user;
        if (Z() || this.v0.w || (user = this.g2) == null || user.self) {
            return false;
        }
        TLRPC.UserStatus userStatus = user.status;
        int i = this.G0;
        if (userStatus != null && userStatus.expires <= 0 && ye7.t1(i).a0.containsKey(Long.valueOf(this.g2.id))) {
            return true;
        }
        TLRPC.UserStatus userStatus2 = this.g2.status;
        return userStatus2 != null && userStatus2.expires > ConnectionsManager.getInstance(i).getCurrentTime();
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.Y8));
        hashSet.add(Integer.valueOf(brb.i9));
        hashSet.add(Integer.valueOf(brb.g9));
        hashSet.add(Integer.valueOf(brb.o9));
        hashSet.add(Integer.valueOf(brb.X8));
        hashSet.add(Integer.valueOf(brb.j9));
        hashSet.add(Integer.valueOf(brb.p9));
        hashSet.add(Integer.valueOf(brb.k9));
        hashSet.add(Integer.valueOf(brb.y6));
        hashSet.add(Integer.valueOf(brb.d6));
        hashSet.add(Integer.valueOf(brb.k7));
        hashSet.add(Integer.valueOf(brb.d9));
        hashSet.add(Integer.valueOf(brb.c9));
        hashSet.add(Integer.valueOf(brb.Y5));
        hashSet.add(Integer.valueOf(brb.s9));
        hashSet.add(Integer.valueOf(brb.Z8));
        hashSet.add(Integer.valueOf(brb.n9));
        hashSet.add(Integer.valueOf(brb.m9));
        hashSet.add(Integer.valueOf(brb.l9));
        hashSet.add(Integer.valueOf(brb.h9));
        hashSet.add(Integer.valueOf(brb.z9));
        hashSet.add(Integer.valueOf(brb.Fi));
        hashSet.add(Integer.valueOf(brb.Ji));
        hashSet.add(Integer.valueOf(brb.V8));
        hashSet.add(Integer.valueOf(brb.U8));
        hashSet.add(Integer.valueOf(brb.Ck));
        hashSet.add(Integer.valueOf(brb.Dk));
        hashSet.add(Integer.valueOf(brb.T8));
        hashSet.add(Integer.valueOf(brb.Vk));
        hashSet.add(Integer.valueOf(brb.Uk));
        hashSet.add(Integer.valueOf(brb.W8));
    }

    public final boolean b0(float f) {
        return !nd6.a0 ? f >= 0.0f && f < ((float) hm.L(60.0f)) : f >= ((float) (getMeasuredWidth() - hm.L(60.0f))) && f < ((float) getMeasuredWidth());
    }

    public final void c0(boolean z, boolean z2) {
        if ((!getIsPinned() && z) || this.z3 == z) {
            if (getIsPinned()) {
                return;
            }
            this.z3 = false;
        } else {
            this.z3 = z;
            if (z2) {
                this.y3 = z ? 0.0f : 1.0f;
            } else {
                this.y3 = z ? 1.0f : 0.0f;
            }
            invalidate();
        }
    }

    public final void d0() {
        boolean z = rha.m1;
        this.n1 = z;
        float f = z ? 0.0f : 1.0f;
        this.E1 = f;
        this.b2.o = f;
        this.u1 = 0.0f;
        this.y1 = false;
        this.y3 = (getIsPinned() && this.z3) ? 1.0f : 0.0f;
        this.x3 = true;
        this.p1 = 0.0f;
        setTranslationX(0.0f);
        setTranslationY(0.0f);
        um umVar = this.o4;
        if (umVar != null && this.x3) {
            umVar.a();
        }
        um umVar2 = this.p4;
        if (umVar2 == null || !this.x3) {
            return;
        }
        umVar2.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if ((!this.Q && !this.G && motionEvent.getAction() == 1) || motionEvent.getAction() == 3) {
            this.v0.a(this, motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e0(boolean z, boolean z2) {
        if (this.r2 == null) {
            if (!z) {
                return;
            }
            za zaVar = new za(this, getContext(), this.K4, (byte) 1);
            this.r2 = zaVar;
            zaVar.b(-1, brb.d6, brb.k7);
            this.r2.setDrawUnchecked(false);
            this.r2.setDrawBackgroundAsArc(3);
            addView(this.r2);
        }
        this.r2.a(z, z2);
        F();
    }

    public final void f0(long j, s67 s67Var, int i, boolean z, boolean z2) {
        if (this.I0 != j) {
            this.y4 = -1;
        }
        this.I0 = j;
        this.C4 = System.currentTimeMillis();
        this.g1 = s67Var;
        this.v2 = z;
        this.O0 = false;
        this.S0 = i;
        if (s67Var != null) {
            int i2 = s67Var.k.edit_date;
        }
        this.T0 = 0;
        this.U0 = false;
        this.m1 = s67Var != null ? s67Var.e1() : 0;
        this.V0 = 0;
        this.W0 = 0;
        this.X0 = 0;
        this.Y0 = s67Var != null && s67Var.E4();
        s67 s67Var2 = this.g1;
        if (s67Var2 != null) {
            this.Z0 = s67Var2.k.send_state;
        }
        k0(0, z2);
    }

    public final void g0(TLRPC.Dialog dialog, int i, int i2) {
        if (this.I0 != dialog.id) {
            ValueAnimator valueAnimator = this.B4;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.B4.cancel();
            }
            this.A4 = false;
            this.y4 = -1;
        }
        this.I0 = dialog.id;
        this.C4 = System.currentTimeMillis();
        this.O0 = true;
        if (dialog instanceof TLRPC.TL_dialogCommunity) {
            this.L0 = dialog.community_id;
        } else {
            this.L0 = 0L;
        }
        if (dialog instanceof TLRPC.TL_dialogFolder) {
            this.K0 = ((TLRPC.TL_dialogFolder) dialog).folder.id;
            u09 u09Var = this.f2;
            if (u09Var != null) {
                u09Var.H = this;
                u09Var.h();
            }
        } else {
            this.K0 = 0;
        }
        this.k1 = i;
        boolean z = i == 3;
        Runnable runnable = this.a5;
        if (z != (runnable != null)) {
            if (z) {
                this.a5 = op7.f(this.G0).h(this, op7.j3, new b6d(this, (byte) 1));
            } else if (runnable != null) {
                runnable.run();
                this.a5 = null;
            }
        }
        if (this.u0 == null) {
            this.u0 = new t1d(this);
        }
        this.l1 = i2;
        this.m1 = 0;
        if (k0(0, false)) {
            requestLayout();
        }
        E();
        D();
        C();
        F();
    }

    public float getClipProgress() {
        return this.u1;
    }

    public int getCurrentDialogFolderId() {
        return this.K0;
    }

    public long getDialogId() {
        return this.I0;
    }

    public boolean getHasUnread() {
        return this.T0 != 0 || this.U0;
    }

    public boolean getIsMuted() {
        return this.a1;
    }

    public boolean getIsPinned() {
        return this.B3 || this.C3;
    }

    public s67 getMessage() {
        return this.g1;
    }

    public int getMessageId() {
        return this.m1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
    
        if (r2 != r9) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getMessageNameString() {
        TLRPC.Chat N0;
        TLRPC.User user;
        String str;
        TLRPC.Message message;
        TLRPC.MessageFwdHeader messageFwdHeader;
        String str2;
        s67 s67Var;
        TLRPC.Message message2;
        TLRPC.User Y1;
        s67 s67Var2;
        TLRPC.Message message3;
        TLRPC.MessageFwdHeader messageFwdHeader2;
        TLRPC.Message message4;
        TLRPC.MessageFwdHeader messageFwdHeader3;
        TLRPC.MessageFwdHeader messageFwdHeader4;
        s67 s67Var3 = this.g1;
        if (s67Var3 != null) {
            long Z0 = s67Var3.Z0();
            int i = this.G0;
            long e = aec.h(i).e();
            if (!this.s0 && this.I0 == e) {
                long P1 = this.g1.P1();
                if (P1 != e) {
                    if (P1 != 2666000) {
                        TLRPC.Message message5 = this.g1.k;
                        if (message5 != null && (messageFwdHeader4 = message5.fwd_from) != null) {
                            long n = fh3.n(messageFwdHeader4.saved_from_id);
                            if (n == 0) {
                                n = fh3.n(this.g1.k.fwd_from.from_id);
                            }
                            if (n > 0) {
                            }
                        }
                        Z0 = P1;
                    }
                }
            }
            if (this.s0 && (message4 = this.g1.k) != null && (messageFwdHeader3 = message4.fwd_from) != null) {
                Z0 = fh3.n(messageFwdHeader3.saved_from_id);
                if (Z0 == 0) {
                    Z0 = fh3.n(this.g1.k.fwd_from.from_id);
                }
            }
            if (fh3.D(Z0)) {
                user = ye7.t1(i).Y1(Long.valueOf(Z0));
                N0 = null;
            } else {
                N0 = ye7.t1(i).N0(Long.valueOf(-Z0));
                user = null;
            }
            long j = this.I0;
            if (j != e) {
                if (j == 489000 && (s67Var2 = this.g1) != null && (message3 = s67Var2.k) != null && (messageFwdHeader2 = message3.fwd_from) != null) {
                    String str3 = messageFwdHeader2.from_name;
                    if (str3 != null) {
                        return hm.U(str3);
                    }
                    long n2 = fh3.n(messageFwdHeader2.from_id);
                    if (fh3.D(n2)) {
                        return nec.r(ye7.t1(i).Y1(Long.valueOf(n2)));
                    }
                    TLRPC.Chat N02 = ye7.t1(i).N0(Long.valueOf(-n2));
                    return N02 == null ? "" : N02.title;
                }
                if (this.g1.O3() && user != null) {
                    return nd6.M0(2131750432, null);
                }
                if (!this.s0 && (s67Var = this.g1) != null && (message2 = s67Var.k) != null && (message2.from_id instanceof TLRPC.TL_peerUser) && (Y1 = ye7.t1(i).Y1(Long.valueOf(this.g1.k.from_id.user_id))) != null) {
                    return hm.U(nec.k(Y1, true).replace("\n", ""));
                }
                s67 s67Var4 = this.g1;
                return (s67Var4 == null || (message = s67Var4.k) == null || (messageFwdHeader = message.fwd_from) == null || (str2 = messageFwdHeader.from_name) == null) ? user != null ? (this.s2 || rha.l1) ? nec.z(user) ? nd6.M0(2131749050, null) : hm.U(rw2.m(0, user.first_name, user.last_name).replace("\n", "")) : hm.U(nec.k(user, true).replace("\n", "")) : (N0 == null || (str = N0.title) == null) ? "DELETED" : hm.U(str.replace("\n", "")) : hm.U(str2);
            }
            if (user != null) {
                return hm.U(nec.k(user, true).replace("\n", ""));
            }
            if (N0 != null) {
                return hm.U(N0.title.replace("\n", ""));
            }
        }
        return null;
    }

    public long getStarsPrice() {
        return this.q2;
    }

    @Override // android.view.View
    public float getTranslationX() {
        return this.x1;
    }

    public final void h0(TLRPC.TL_forumTopic tL_forumTopic, long j, s67 s67Var, boolean z, boolean z2) {
        u09 u09Var;
        this.O = tL_forumTopic;
        this.Q = tL_forumTopic != null;
        if (this.I0 != j) {
            this.y4 = -1;
        }
        Drawable drawable = s67Var.i2[0];
        if (drawable instanceof rp4) {
            ((rp4) drawable).b(tL_forumTopic.icon_color);
        }
        this.I0 = j;
        this.C4 = System.currentTimeMillis();
        this.g1 = s67Var;
        this.O0 = false;
        this.h0 = z;
        this.S0 = s67Var.k.date;
        this.U0 = false;
        this.m1 = s67Var.e1();
        this.Y0 = s67Var.E4();
        s67 s67Var2 = this.g1;
        if (s67Var2 != null) {
            this.Z0 = s67Var2.k.send_state;
        }
        if (!z2) {
            this.y4 = -1;
        }
        if (tL_forumTopic != null) {
            this.h1 = tL_forumTopic.groupedMessages;
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = this.O;
        if (tL_forumTopic2 != null && tL_forumTopic2.id == 1 && (u09Var = this.f2) != null) {
            u09Var.H = this;
            u09Var.h();
        }
        k0(0, z2);
    }

    public final void i0(int i, s67 s67Var) {
        TLRPC.MessageMedia messageMedia;
        ArrayList<TLRPC.PhotoSize> arrayList = s67Var.p0;
        TLObject tLObject = s67Var.n0;
        if (s67Var.x4()) {
            TL_stories.StoryItem storyItem = s67Var.k.media.storyItem;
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
        TLRPC.PhotoSize Q = ad4.Q(arrayList);
        if (Q == null) {
            Q = ad4.w(arrayList, 40, false, null, false);
        }
        TLRPC.PhotoSize w = ad4.w(arrayList, hm.Y0(false), false, null, true);
        TLRPC.PhotoSize photoSize = Q != w ? w : null;
        if (photoSize == null || !sr3.q(this.G0).d(s67Var)) {
            photoSize = Q;
        }
        if (Q != null) {
            this.T1 = this.T1 || s67.K4(s67Var.k) || s67Var.g4();
            int i2 = this.S1;
            if (i2 < 3) {
                this.S1 = i2 + 1;
                this.X1[i] = (s67.K4(s67Var.k) || s67Var.g4()) && !s67Var.t2();
                this.Y1[i] = s67Var.t2();
                int i3 = (s67Var.D != 1 || photoSize == null) ? 0 : photoSize.size;
                String str = s67Var.t2() ? "5_5_b" : "20_20";
                ImageReceiver[] imageReceiverArr = this.W1;
                imageReceiverArr[i].Z(ep5.f(photoSize, tLObject), str, ep5.f(Q, tLObject), str, null, i3, null, s67Var, 0);
                imageReceiverArr[i].q0(hm.L(s67Var.g4() ? 18.0f : 2.0f));
                this.W = false;
            }
        }
    }

    @Override // jg0, android.view.View, jpb
    public final void invalidate() {
        if (lfb.x1) {
            return;
        }
        super.invalidate();
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        if (drawable == this.z1 || drawable == brb.u1) {
            invalidate(drawable.getBounds());
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public final void j0() {
        u09 u09Var = this.f2;
        if (u09Var != null) {
            if (this.Q) {
                u09Var.K = hm.L(24.0f);
                this.f2.L = hm.L(24.0f);
                this.f2.M = 0.0f;
            } else {
                pg3 pg3Var = this.v0;
                RectF rectF = pg3Var.F;
                RectF rectF2 = pg3Var.F;
                u09Var.K = rectF.centerY();
                this.f2.L = rectF2.centerX();
                this.f2.M = rectF2.width() / 2.0f;
                if (!ye7.t1(this.G0).P1().h.isEmpty()) {
                    this.f2.M -= hm.N(3.5f);
                }
                u09 u09Var2 = this.f2;
                this.Z1.q();
                u09Var2.getClass();
            }
            u09 u09Var3 = this.f2;
            if (u09Var3.E || u09Var3.I == null) {
                return;
            }
            AnimatorSet animatorSet = u09Var3.B;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
                u09Var3.B.cancel();
            }
            u09Var3.E = true;
            u09Var3.F = true;
            u09Var3.D = 0.0f;
            u09Var3.I.getTranslationY();
            Typeface typeface = hm.a;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new s09(u09Var3, (byte) 3));
            ofFloat.setInterpolator(r53.h);
            ofFloat.setDuration(250L);
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat2.addUpdateListener(new s09(u09Var3, (byte) 4));
            r53 r53Var = r53.j;
            ofFloat2.setInterpolator(r53Var);
            ofFloat2.setDuration(150L);
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat3.addUpdateListener(new s09(u09Var3, (byte) 5));
            ofFloat3.setInterpolator(r53Var);
            ofFloat3.setDuration(135L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            u09Var3.B = animatorSet2;
            animatorSet2.addListener(new t88(u09Var3, (byte) 26));
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playSequentially(ofFloat2, ofFloat3);
            animatorSet3.setStartDelay(180L);
            u09Var3.B.playTogether(ofFloat, animatorSet3);
            u09Var3.B.start();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:252:0x0526, code lost:
    
        if (de2.A(r6, r5, 24) != false) goto L276;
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
    public final boolean k0(int i, boolean z) {
        boolean z2;
        int i2;
        rc0 rc0Var;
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
        s67 s67Var;
        float f;
        boolean z9;
        int L;
        TLRPC.User user;
        TLRPC.Chat chat;
        int i8;
        ValueAnimator valueAnimator;
        int i9;
        String str;
        TLRPC.Chat N0;
        s67 s67Var2;
        ArrayList o3;
        s67 s67Var3;
        boolean z10;
        s67 s67Var4;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        HashMap hashMap;
        s67 s67Var5;
        boolean z11;
        long j2;
        boolean z12;
        int i16;
        ee7 ee7Var;
        int i17;
        ee7 ee7Var2;
        yg3 yg3Var;
        ee7 ee7Var3;
        String str2;
        s67 s67Var6;
        int i18;
        s67 s67Var7;
        ImageReceiver imageReceiver3;
        boolean Z = Z();
        boolean z13 = false;
        this.m0 = 0;
        sg3 sg3Var = this.H0;
        ImageReceiver imageReceiver4 = this.Z1;
        rc0 rc0Var2 = this.b2;
        int i19 = this.G0;
        if (sg3Var != null) {
            this.S0 = sg3Var.h;
            byte b = sg3Var.d;
            this.Y0 = b != 0;
            this.T0 = b;
            this.B3 = sg3Var.e;
            this.a1 = sg3Var.f;
            this.e1 = false;
            this.f1 = false;
            rc0Var2.j(sg3Var.c, sg3Var.a, null, null);
            if (this.G) {
                imageReceiver3 = imageReceiver4;
                imageReceiver3.e0(null, "50_50", this.H, null, 0L);
            } else {
                imageReceiver3 = imageReceiver4;
                imageReceiver3.e0(null, "50_50", rc0Var2, null, 0L);
            }
            int i20 = 0;
            while (true) {
                ImageReceiver[] imageReceiverArr = this.W1;
                if (i20 >= imageReceiverArr.length) {
                    break;
                }
                imageReceiverArr[i20].g0(null);
                i20++;
            }
            this.E = false;
            this.F = false;
            imageReceiver3.q0(hm.L(26.0f));
            this.c1 = false;
            i5 = i19;
            z3 = Z;
            z7 = false;
            z8 = false;
            f = 0.0f;
        } else {
            ImageReceiver imageReceiver5 = imageReceiver4;
            int i21 = this.T0;
            boolean z14 = this.W0 != 0;
            boolean z15 = this.U0;
            this.e1 = false;
            this.f1 = false;
            this.I4 = -1;
            boolean z16 = this.O0;
            int[] iArr = s1c.w;
            if (z16) {
                boolean z17 = true;
                rc0Var = rc0Var2;
                i3 = 2;
                TLRPC.Dialog dialog = (TLRPC.Dialog) ye7.t1(i19).R.f(this.I0);
                if (dialog != null) {
                    this.I4 = dialog.read_outbox_max_id;
                    this.m0 = dialog.ttl_period;
                    if (i == 0) {
                        this.i1 = ye7.t1(i19).v0.f(dialog.id) != null;
                        ArrayList arrayList = (ArrayList) ye7.t1(i19).S.f(dialog.id);
                        this.h1 = arrayList;
                        s67 s67Var8 = (arrayList == null || arrayList.size() <= 0) ? null : (s67) this.h1.get(0);
                        this.g1 = s67Var8;
                        this.Y0 = s67Var8 != null && s67Var8.E4();
                        TLRPC.Chat N02 = ye7.t1(i19).N0(Long.valueOf(-dialog.id));
                        if (N02 == null || !(N02.forum || (N02.monoforum && de2.A(i19, N02, 24)))) {
                            i2 = i19;
                            if (dialog instanceof TLRPC.TL_dialogFolder) {
                                this.T0 = nh7.a0(i2).M;
                                this.V0 = 0;
                                this.W0 = 0;
                                this.X0 = 0;
                            } else {
                                if (dialog instanceof TLRPC.TL_dialogCommunity) {
                                    imageReceiver5 = imageReceiver5;
                                    fc6 R0 = ye7.t1(i2).R0(-dialog.id);
                                    this.T0 = R0.a;
                                    this.V0 = R0.b;
                                    this.W0 = R0.c;
                                    this.X0 = R0.d;
                                    this.f1 = R0.e;
                                } else {
                                    imageReceiver5 = imageReceiver5;
                                    this.T0 = dialog.unread_count;
                                    this.V0 = dialog.unread_mentions_count;
                                    this.W0 = dialog.unread_reactions_count;
                                    this.X0 = dialog.unread_poll_votes_count;
                                }
                                if (de2.p0(N02)) {
                                    this.V0 = 0;
                                }
                                this.U0 = dialog.unread_mark;
                                s67Var6 = this.g1;
                                if (s67Var6 != null) {
                                    int i22 = s67Var6.k.edit_date;
                                }
                                this.S0 = dialog.last_message_date;
                                i18 = this.k1;
                                if (i18 != 7 || i18 == 8) {
                                    ee7 ee7Var4 = ye7.t1(i2).N[this.k1 != 8 ? (char) 1 : (char) 0];
                                    this.B3 = ee7Var4 == null && ee7Var4.j.indexOfKey(dialog.id) >= 0;
                                } else {
                                    this.B3 = this.K0 == 0 && dialog.pinned;
                                }
                                s67Var7 = this.g1;
                                if (s67Var7 != null) {
                                    this.Z0 = s67Var7.k.send_state;
                                }
                            }
                        } else {
                            i2 = i19;
                            ye7.t1(i19).h4.h(N02.id);
                            this.T0 = iArr[0];
                            this.V0 = iArr[1];
                            this.W0 = iArr[2];
                            this.e1 = iArr[3] != 0;
                            this.X0 = iArr[4];
                        }
                        imageReceiver5 = imageReceiver5;
                        if (de2.p0(N02)) {
                        }
                        this.U0 = dialog.unread_mark;
                        s67Var6 = this.g1;
                        if (s67Var6 != null) {
                        }
                        this.S0 = dialog.last_message_date;
                        i18 = this.k1;
                        if (i18 != 7) {
                        }
                        ee7 ee7Var42 = ye7.t1(i2).N[this.k1 != 8 ? (char) 1 : (char) 0];
                        this.B3 = ee7Var42 == null && ee7Var42.j.indexOfKey(dialog.id) >= 0;
                        s67Var7 = this.g1;
                        if (s67Var7 != null) {
                        }
                    } else {
                        i2 = i19;
                    }
                } else {
                    i2 = i19;
                    this.T0 = 0;
                    this.V0 = 0;
                    this.W0 = 0;
                    this.X0 = 0;
                    this.S0 = 0;
                    this.i1 = false;
                }
                z2 = z17;
                if (this.I0 != 0) {
                    int i23 = jp9.S;
                    z2 = z17;
                }
            } else {
                z2 = 1;
                i2 = i19;
                rc0Var = rc0Var2;
                i3 = 2;
                this.B3 = false;
            }
            TLRPC.TL_forumTopic tL_forumTopic = this.O;
            if (tL_forumTopic != null) {
                this.T0 = tL_forumTopic.unread_count;
                this.V0 = tL_forumTopic.unread_mentions_count;
                this.W0 = tL_forumTopic.unread_reactions_count;
                this.X0 = tL_forumTopic.unread_poll_votes_count;
            }
            if (this.k1 == i3) {
                this.B3 = false;
            }
            t1d t1dVar = this.u0;
            if (t1dVar != null) {
                boolean isEmpty = ((ArrayList) t1dVar.d).isEmpty();
                t1d t1dVar2 = this.u0;
                int i24 = this.k1;
                i4 = i21;
                long j3 = this.I0;
                xg3 xg3Var = (xg3) t1dVar2.b;
                ArrayList arrayList2 = (ArrayList) t1dVar2.c;
                ArrayList arrayList3 = (ArrayList) t1dVar2.d;
                z4 = false;
                k5 a = k5.a(i2);
                ye7 t1 = ye7.t1(i2);
                imageReceiver = imageReceiver5;
                ee7[] ee7VarArr = t1.N;
                if (t1.n4 && aec.h(a.a).p()) {
                    ArrayList arrayList4 = t1.G0;
                    if (i24 == 7) {
                        ee7Var = ee7VarArr[0];
                        i16 = 8;
                    } else {
                        i16 = 8;
                        ee7Var = i24 == 8 ? ee7VarArr[z2] : null;
                    }
                    arrayList2.clear();
                    z3 = Z;
                    if (i24 == 0 || i24 == 7 || i24 == i16) {
                        int i25 = 0;
                        while (i25 < arrayList4.size()) {
                            ee7 ee7Var5 = (ee7) arrayList4.get(i25);
                            if (ee7Var5 != null) {
                                ee7Var2 = ee7Var;
                                i17 = i25;
                                if (ee7Var5 != ee7Var2 && ee7Var5.m >= 0 && ee7Var5.a(a, j3)) {
                                    arrayList2.add(ee7Var5);
                                }
                            } else {
                                i17 = i25;
                                ee7Var2 = ee7Var;
                            }
                            i25 = i17 + 1;
                            ee7Var = ee7Var2;
                        }
                    }
                    int i26 = 0;
                    z12 = false;
                    while (i26 < arrayList3.size()) {
                        yg3 yg3Var2 = (yg3) arrayList3.get(i26);
                        int i27 = 0;
                        while (true) {
                            if (i27 >= arrayList2.size()) {
                                ee7Var3 = null;
                                break;
                            }
                            if (((ee7) arrayList2.get(i27)).a == yg3Var2.a) {
                                ee7Var3 = (ee7) arrayList2.get(i27);
                                break;
                            }
                            i27++;
                        }
                        if (ee7Var3 == null) {
                            arrayList3.remove(i26);
                            i26--;
                        } else {
                            if (ee7Var3.m != yg3Var2.b || ((str2 = ee7Var3.b) != null && yg3Var2.c != null && str2.length() != yg3Var2.c.i().length())) {
                                arrayList3.set(i26, yg3.b(xg3Var, ee7Var3));
                            }
                            i26++;
                        }
                        z12 = z2;
                        i26++;
                    }
                    for (int i28 = 0; i28 < arrayList2.size(); i28++) {
                        ee7 ee7Var6 = (ee7) arrayList2.get(i28);
                        int i29 = 0;
                        while (true) {
                            if (i29 >= arrayList3.size()) {
                                yg3Var = null;
                                break;
                            }
                            if (((yg3) arrayList3.get(i29)).a == ee7Var6.a) {
                                yg3Var = (yg3) arrayList3.get(i29);
                                break;
                            }
                            i29++;
                        }
                        if (yg3Var == null) {
                            arrayList3.add(i28, yg3.b(xg3Var, ee7Var6));
                            z12 = z2;
                        }
                    }
                    arrayList2.clear();
                } else {
                    z3 = Z;
                    boolean isEmpty2 = arrayList3.isEmpty();
                    arrayList3.clear();
                    z12 = !isEmpty2;
                }
                if (z12) {
                    z5 = isEmpty != ((ArrayList) this.u0.d).isEmpty() ? z2 : false;
                    z7 = z5;
                    z6 = z2;
                    if (i == 0) {
                        TLRPC.User user2 = this.g2;
                        if (user2 != null && !ye7.L2(user2) && !this.g2.bot && (i & 4) != 0) {
                            this.g2 = ye7.t1(i2).Y1(Long.valueOf(this.g2.id));
                            if (this.C0 != a0()) {
                                z6 = z2;
                            }
                        }
                        int i30 = ye7.t5;
                        if ((524288 & i) != 0) {
                            TLRPC.User user3 = this.g2;
                            um umVar = this.o4;
                            if (user3 != null) {
                                TLRPC.User Y1 = ye7.t1(i2).Y1(Long.valueOf(this.g2.id));
                                this.g2 = Y1;
                                if (Y1 == null || fh3.f(Y1.emoji_status) == 0) {
                                    this.E2 = true;
                                    umVar.g(nn8.d().e, z);
                                    umVar.m(z4, z);
                                } else {
                                    this.E2 = z2;
                                    umVar.j(fh3.f(this.g2.emoji_status), z);
                                    umVar.m(fh3.A(this.g2.emoji_status), z);
                                }
                                j2 = fh3.c(this.g2);
                                z11 = true;
                            } else {
                                z11 = z6;
                                j2 = 0;
                            }
                            if (this.h2 != null) {
                                TLRPC.Chat N03 = ye7.t1(i2).N0(Long.valueOf(this.h2.id));
                                this.h2 = N03;
                                if (N03 == null || fh3.f(N03.emoji_status) == 0) {
                                    this.E2 = true;
                                    umVar.g(nn8.d().e, z);
                                    umVar.m(false, z);
                                } else {
                                    this.E2 = true;
                                    umVar.j(fh3.f(this.h2.emoji_status), z);
                                    umVar.m(fh3.A(this.h2.emoji_status), z);
                                }
                                j2 = fh3.c(this.h2);
                                z11 = true;
                            }
                            z10 = this.l4;
                            um umVar2 = this.p4;
                            if (j2 != 0) {
                                z10 = !z10;
                                umVar2.j(j2, z);
                            } else {
                                umVar2.g(null, z);
                            }
                            z6 = z11;
                        } else {
                            z10 = false;
                        }
                        if ((this.O0 || this.Q) && (i & 64) != 0) {
                            CharSequence D1 = ye7.t1(i2).D1(this.I0, getTopicId(), true);
                            CharSequence charSequence = this.j2;
                            if (charSequence == null ? D1 != null : !(D1 != null && charSequence.equals(D1))) {
                                z10 = true;
                            }
                        }
                        if (!z10 && (32768 & i) != 0 && (s67Var5 = this.g1) != null && s67Var5.v != this.j1) {
                            z10 = true;
                        }
                        if (!z10 && (i & TLObject.FLAG_13) != 0 && this.h2 != null) {
                            TLRPC.Chat N04 = ye7.t1(i2).N0(Long.valueOf(this.h2.id));
                            if ((N04 != null && N04.call_active && N04.call_not_empty) != this.w2) {
                                z10 = true;
                            }
                        }
                        if (!z10 && (i & 2) != 0) {
                            TLRPC.Chat chat2 = this.h2;
                            if (chat2 == null) {
                                i5 = i2;
                            } else if (chat2.monoforum) {
                                i5 = i2;
                            }
                            wg3 wg3Var = this.O4;
                            if (wg3Var != null && (hashMap = wg3Var.f) != null && !hashMap.isEmpty()) {
                                for (Map.Entry entry : wg3Var.f.entrySet()) {
                                    ((gd0) entry.getValue()).c(((Long) entry.getKey()).longValue());
                                }
                            }
                            z10 = true;
                            if (!z10 && (i & 1) != 0 && this.h2 == null) {
                                z10 = true;
                            }
                            if (!z10 && (i & 8) != 0 && this.g2 == null) {
                                z10 = true;
                            }
                            if (!z10 && (i & 16) != 0 && this.g2 == null) {
                                z10 = true;
                            }
                            if (!z10) {
                                s67 s67Var9 = this.g1;
                                if (s67Var9 != null && this.Y0 != s67Var9.E4()) {
                                    this.Y0 = this.g1.E4();
                                    z10 = true;
                                }
                                if (this.O0) {
                                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) ye7.t1(i5).R.f(this.I0);
                                    TLRPC.Chat N05 = dialog2 == null ? null : ye7.t1(i5).N0(Long.valueOf(-dialog2.id));
                                    if (N05 == null || !(N05.forum || (N05.monoforum && de2.A(i5, N05, 24)))) {
                                        if (dialog2 instanceof TLRPC.TL_dialogFolder) {
                                            i12 = nh7.a0(i5).M;
                                            z8 = z5;
                                        } else if (dialog2 instanceof TLRPC.TL_dialogCommunity) {
                                            fc6 R02 = ye7.t1(i5).R0(-dialog2.id);
                                            int i31 = R02.a;
                                            int i32 = R02.b;
                                            int i33 = R02.c;
                                            z8 = z5;
                                            int i34 = R02.d;
                                            this.f1 = R02.e;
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
                                        ye7.t1(i5).h4.h(N05.id);
                                        i12 = iArr[0];
                                        i15 = iArr[1];
                                        i14 = iArr[2];
                                        this.e1 = iArr[3] != 0;
                                        i13 = iArr[4];
                                        z8 = z5;
                                    }
                                    if (de2.p0(N05)) {
                                        i15 = 0;
                                    }
                                    if (dialog2 != null && (this.T0 != i12 || this.U0 != dialog2.unread_mark || this.V0 != i15 || this.W0 != i14)) {
                                        this.T0 = i12;
                                        this.V0 = i15;
                                        this.U0 = dialog2.unread_mark;
                                        this.W0 = i14;
                                        this.X0 = i13;
                                        z10 = true;
                                    }
                                    if (!z10 && (i & TLObject.FLAG_12) != 0 && (s67Var4 = this.g1) != null) {
                                        i10 = this.Z0;
                                        i11 = s67Var4.k.send_state;
                                        if (i10 != i11) {
                                            this.Z0 = i11;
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
                                i10 = this.Z0;
                                i11 = s67Var4.k.send_state;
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
                    this.g2 = null;
                    this.h2 = null;
                    this.i2 = null;
                    if (this.L0 != 0) {
                        ye7 t12 = ye7.t1(i5);
                        ArrayList arrayList5 = (ArrayList) t12.x.f(this.L0);
                        if (arrayList5 != null) {
                            int size = arrayList5.size();
                            for (int i38 = 0; i38 < size; i38++) {
                                ArrayList arrayList6 = (ArrayList) t12.S.f(((TLRPC.Dialog) arrayList5.get(i38)).id);
                                if (arrayList6 != null && !arrayList6.isEmpty()) {
                                    s67Var3 = (s67) arrayList6.get(0);
                                    break;
                                }
                            }
                        }
                        s67Var3 = null;
                        this.g1 = s67Var3;
                    }
                    i6 = this.K0;
                    if (i6 == 0) {
                        this.a1 = false;
                        this.c1 = false;
                        bl3 bl3Var = this.E4;
                        if (bl3Var == null || (o3 = bl3Var.o3(i5, this.k1, i6, false)) == null || o3.isEmpty()) {
                            s67Var2 = null;
                        } else {
                            int size2 = o3.size();
                            s67Var2 = null;
                            for (int i39 = 0; i39 < size2; i39++) {
                                TLRPC.Dialog dialog3 = (TLRPC.Dialog) o3.get(i39);
                                zj6 zj6Var = ye7.t1(i5).S;
                                if (zj6Var != null) {
                                    ArrayList arrayList7 = (ArrayList) zj6Var.f(dialog3.id);
                                    s67 s67Var10 = (arrayList7 == null || arrayList7.isEmpty()) ? null : (s67) arrayList7.get(0);
                                    if (s67Var10 != null && (s67Var2 == null || s67Var10.k.date > s67Var2.k.date)) {
                                        s67Var2 = s67Var10;
                                    }
                                    if (dialog3.pinnedNum == 0 && s67Var2 != null) {
                                        break;
                                    }
                                }
                            }
                        }
                        this.g1 = s67Var2;
                        j = s67Var2 != null ? s67.B0(s67Var2.k) : 0L;
                    } else {
                        this.c1 = false;
                        if (this.O != null) {
                            boolean q2 = ye7.t1(i5).q2(this.I0, 0L, null);
                            boolean q22 = ye7.t1(i5).q2(this.I0, this.O.id, null);
                            this.b1 = q22;
                            if (q2 == q22) {
                                this.a1 = false;
                                this.c1 = false;
                            } else {
                                this.a1 = q22;
                                this.c1 = !q22;
                            }
                        } else {
                            this.a1 = this.O0 && ye7.t1(i5).q2(this.I0, (long) getTopicId(), null);
                        }
                        j = this.I0;
                    }
                    if (j != 0) {
                        if (fh3.B(j)) {
                            TLRPC.EncryptedChat b1 = ye7.t1(i5).b1(Integer.valueOf((int) (j & 4294967295L)));
                            this.i2 = b1;
                            if (b1 != null) {
                                this.g2 = ye7.t1(i5).Y1(Long.valueOf(this.i2.user_id));
                            }
                        } else if (fh3.D(j)) {
                            this.g2 = ye7.t1(i5).Y1(Long.valueOf(j));
                        } else {
                            TLRPC.Chat N06 = ye7.t1(i5).N0(Long.valueOf(-j));
                            this.h2 = N06;
                            if (!this.O0 && N06 != null && N06.migrated_to != null && (N0 = ye7.t1(i5).N0(Long.valueOf(this.h2.migrated_to.channel_id))) != null) {
                                this.h2 = N0;
                            }
                        }
                        if (this.v2 && this.g2 != null && this.g1.O3()) {
                            this.g2 = ye7.t1(i5).Y1(Long.valueOf(aec.h(i5).n));
                        }
                    }
                    this.F = this.P0 && de2.Y(this.h2) && this.O0;
                    if (this.K0 == 0) {
                        brb.u1.setCallback(this);
                        rc0 rc0Var3 = rc0Var;
                        i7 = 2;
                        rc0Var3.f(2);
                        imageReceiver2 = imageReceiver;
                        imageReceiver2.d0(null, null, rc0Var3, null, this.g2, 0);
                    } else {
                        rc0 rc0Var4 = rc0Var;
                        imageReceiver2 = imageReceiver;
                        i7 = 2;
                        if (!this.P || (s67Var = this.g1) == null) {
                            TLRPC.User user4 = this.g2;
                            if (user4 != null) {
                                rc0Var4.q(user4);
                                if (nec.B(this.g2)) {
                                    rc0Var4.f(12);
                                    imageReceiver2.d0(null, null, rc0Var4, null, this.g2, 0);
                                } else if (nec.u(this.g2)) {
                                    rc0Var4.f(21);
                                    imageReceiver2.d0(null, null, rc0Var4, null, this.g2, 0);
                                } else if (nec.D(this.g2) && this.s0 && !this.r0) {
                                    rc0Var4.f(22);
                                    imageReceiver2.d0(null, null, rc0Var4, null, this.g2, 0);
                                } else if (!nec.D(this.g2) || this.v2 || this.r0) {
                                    imageReceiver2.V(this.g2, rc0Var4, null, true, 1, false);
                                } else {
                                    rc0Var4.f(1);
                                    imageReceiver2.d0(null, null, rc0Var4, null, this.g2, 0);
                                }
                            } else {
                                TLRPC.Chat chat3 = this.h2;
                                if (chat3 != null) {
                                    if (chat3.monoforum) {
                                        up4.p(i5, chat3, rc0Var4, imageReceiver2);
                                        rc0Var4.p = 1.0f;
                                    } else {
                                        rc0Var4.p(chat3);
                                        imageReceiver2.U(chat3, rc0Var4, null);
                                    }
                                }
                            }
                        } else {
                            rc0Var4.o(s67Var.b1());
                            imageReceiver2.U(this.g1.b1(), rc0Var4, null);
                        }
                    }
                    boolean z18 = z6;
                    if (z && (((i8 = i4) != this.T0 || z15 != this.U0) && (!this.O0 || System.currentTimeMillis() - this.C4 > 100))) {
                        valueAnimator = this.U3;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        float[] fArr = new float[i7];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                        this.U3 = ofFloat;
                        ofFloat.addUpdateListener(new ng3(this, (byte) 0));
                        this.U3.addListener(new qg3(this, (byte) 0));
                        if ((i8 != 0 || this.U0) && (this.U0 || !z15)) {
                            this.U3.setDuration(220L);
                            this.U3.setInterpolator(new OvershootInterpolator());
                        } else {
                            int i40 = this.T0;
                            ValueAnimator valueAnimator2 = this.U3;
                            if (i40 == 0) {
                                valueAnimator2.setDuration(150L);
                                this.U3.setInterpolator(r53.f);
                            } else {
                                valueAnimator2.setDuration(430L);
                                this.U3.setInterpolator(r53.f);
                            }
                        }
                        if (this.H3 || !this.M3 || this.Y3 == null) {
                            i9 = i8;
                        } else {
                            String format = String.format("%d", Integer.valueOf(i8));
                            String format2 = String.format("%d", Integer.valueOf(this.T0));
                            if (format.length() == format2.length()) {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(format2);
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(format2);
                                int i41 = 0;
                                while (i41 < format.length()) {
                                    if (format.charAt(i41) == format2.charAt(i41)) {
                                        int i42 = i41 + 1;
                                        spannableStringBuilder.setSpan(new lz2((byte) 1), i41, i42, 0);
                                        str = format2;
                                        spannableStringBuilder2.setSpan(new lz2((byte) 1), i41, i42, 0);
                                    } else {
                                        str = format2;
                                        spannableStringBuilder3.setSpan(new lz2((byte) 1), i41, i41 + 1, 0);
                                    }
                                    i41++;
                                    format2 = str;
                                }
                                i9 = i8;
                                int max = Math.max(hm.L(8.0f), (int) Math.ceil(brb.L0.measureText(format)));
                                TextPaint textPaint = brb.L0;
                                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                                this.Z3 = new StaticLayout(spannableStringBuilder, textPaint, max, alignment, 1.0f, 0.0f, false);
                                this.a4 = new StaticLayout(spannableStringBuilder3, brb.L0, max, alignment, 1.0f, 0.0f, false);
                                this.b4 = new StaticLayout(spannableStringBuilder2, brb.L0, max, alignment, 1.0f, 0.0f, false);
                            } else {
                                i9 = i8;
                                this.Z3 = this.Y3;
                            }
                        }
                        this.Q3 = this.P3;
                        this.R3 = this.O3;
                        this.S3 = this.T0 <= i9;
                        this.U3.start();
                    }
                    this.T3.a(this.X0 == 0, z);
                    boolean z19 = this.W0 == 0;
                    if (z || z19 == z14) {
                        f = 0.0f;
                    } else {
                        ValueAnimator valueAnimator3 = this.V3;
                        if (valueAnimator3 != null) {
                            valueAnimator3.cancel();
                        }
                        f = 0.0f;
                        this.X3 = 0.0f;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.V3 = ofFloat2;
                        ofFloat2.addUpdateListener(new ng3(this, (byte) 1));
                        this.V3.addListener(new qg3(this, (byte) 1));
                        ValueAnimator valueAnimator4 = this.V3;
                        if (z19) {
                            valueAnimator4.setDuration(220L);
                            this.V3.setInterpolator(new OvershootInterpolator());
                        } else {
                            valueAnimator4.setDuration(150L);
                            this.V3.setInterpolator(r53.f);
                        }
                        this.V3.start();
                    }
                    z9 = Y() && (chat = this.h2) != null && chat.monoforum;
                    this.E = z9;
                    if (!z9) {
                        L = 1;
                    } else if (this.F) {
                        L = hm.L(12.0f);
                    } else {
                        TLRPC.Chat chat4 = this.h2;
                        L = ((chat4 == null || !chat4.forum || this.K0 != 0 || this.P) && (this.s0 || (user = this.g2) == null || !user.self || !ye7.t1(i5).Q3)) ? hm.L(28.0f) : hm.L(16.0f);
                    }
                    imageReceiver2.q0(L);
                    z13 = z18;
                }
            } else {
                z3 = Z;
                z4 = false;
                i4 = i21;
                imageReceiver = imageReceiver5;
            }
            z5 = z4;
            z6 = z5;
            z7 = z6;
            if (i == 0) {
            }
            this.g2 = null;
            this.h2 = null;
            this.i2 = null;
            if (this.L0 != 0) {
            }
            i6 = this.K0;
            if (i6 == 0) {
            }
            if (j != 0) {
            }
            this.F = this.P0 && de2.Y(this.h2) && this.O0;
            if (this.K0 == 0) {
            }
            boolean z182 = z6;
            if (z) {
                valueAnimator = this.U3;
                if (valueAnimator != null) {
                }
                float[] fArr2 = new float[i7];
                // fill-array-data instruction
                fArr2[0] = 0.0f;
                fArr2[1] = 1.0f;
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(fArr2);
                this.U3 = ofFloat3;
                ofFloat3.addUpdateListener(new ng3(this, (byte) 0));
                this.U3.addListener(new qg3(this, (byte) 0));
                if (i8 != 0) {
                }
                this.U3.setDuration(220L);
                this.U3.setInterpolator(new OvershootInterpolator());
                if (this.H3) {
                }
                i9 = i8;
                this.Q3 = this.P3;
                this.R3 = this.O3;
                this.S3 = this.T0 <= i9;
                this.U3.start();
            }
            this.T3.a(this.X0 == 0, z);
            if (this.W0 == 0) {
            }
            if (z) {
            }
            f = 0.0f;
            if (Y()) {
            }
            this.E = z9;
            if (!z9) {
            }
            imageReceiver2.q0(L);
            z13 = z182;
        }
        if (!this.Q && (getMeasuredWidth() != 0 || getMeasuredHeight() != 0)) {
            z8 = true;
        }
        if (!z13) {
            int i43 = this.v0.y;
            q9b.r(ye7.t1(i5).P1(), getDialogId());
        }
        if (!z) {
            this.d1 = (this.a1 || this.c1) ? 1.0f : f;
            ValueAnimator valueAnimator5 = this.U3;
            if (valueAnimator5 != null) {
                valueAnimator5.cancel();
            }
        }
        invalidate();
        if (Z() != z3) {
            z7 = true;
        }
        if (z8) {
            if (this.x3) {
                z();
            } else {
                this.B0 = true;
            }
        }
        m0(z);
        return z7;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ed, code lost:
    
        if (sr3.q(r33.G0).c(1, r4.size) == false) goto L44;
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
    public final void l0() {
        TLRPC.Message message;
        int i;
        ?? r14;
        boolean z;
        TLRPC.PhotoSize photoSize;
        TLRPC.PhotoSize Q;
        TLRPC.PhotoSize photoSize2;
        TLRPC.PhotoSize w;
        boolean z2;
        int i2;
        TLRPC.PhotoSize photoSize3;
        s67 s67Var = this.g1;
        if (s67Var != null) {
            String F1 = ye7.t1(s67Var.K1).F1(this.g1.k.restriction_reason);
            s67 s67Var2 = this.g1;
            TLRPC.PhotoSize photoSize4 = null;
            int i3 = 3;
            boolean z3 = false;
            if (s67Var2 != null && (message = s67Var2.k) != null) {
                TLRPC.MessageMedia messageMedia = message.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
                    this.S1 = 0;
                    this.T1 = false;
                    TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) messageMedia;
                    int i4 = 0;
                    int i5 = 0;
                    while (i4 < tL_messageMediaPaidMedia.extended_media.size() && this.S1 < i3) {
                        TLRPC.MessageExtendedMedia messageExtendedMedia = tL_messageMediaPaidMedia.extended_media.get(i4);
                        boolean z4 = messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview;
                        boolean[] zArr = this.Y1;
                        boolean[] zArr2 = this.X1;
                        ImageReceiver[] imageReceiverArr = this.W1;
                        if (z4) {
                            i = i5 + 1;
                            TLRPC.PhotoSize photoSize5 = ((TLRPC.TL_messageExtendedMediaPreview) messageExtendedMedia).thumb;
                            if (i5 < i3 && photoSize5 != null) {
                                this.T1 = z3;
                                int i6 = this.S1;
                                if (i6 < i3) {
                                    this.S1 = i6 + 1;
                                    zArr2[i5] = z3;
                                    zArr[i5] = true;
                                    imageReceiverArr[i5].Z(ep5.f(photoSize5, this.g1.k), "2_2_b", null, null, null, 0L, null, this.g1, 0);
                                    imageReceiverArr[i5].q0(hm.L(2.0f));
                                    this.W = z3;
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
                                boolean J4 = s67.J4(messageMedia2.document);
                                ?? r82 = messageMedia2.document;
                                z = J4;
                                r14 = r82.thumbs;
                                photoSize = r82;
                                Q = ad4.Q(r14);
                                if (Q == null) {
                                    Q = ad4.w(r14, 40, z3, photoSize4, z3);
                                }
                                photoSize2 = Q;
                                w = ad4.w(r14, hm.Y0(z3), z3, photoSize4, true);
                                if (photoSize2 == w) {
                                    w = photoSize4;
                                }
                                if (w == null) {
                                    z2 = z3;
                                    i2 = i5;
                                } else {
                                    z2 = z3;
                                    i2 = i5;
                                }
                                w = photoSize2;
                                if (photoSize2 != null) {
                                    this.T1 = (this.T1 || z) ? true : z2;
                                    int i7 = this.S1;
                                    if (i7 < 3) {
                                        this.S1 = i7 + 1;
                                        zArr2[i2] = z;
                                        zArr[i2] = z2;
                                        imageReceiverArr[i2].Z(ep5.f(w, photoSize), "20_20", ep5.f(photoSize2, photoSize), "20_20", null, (long) ((z || w == null) ? z2 : w.size), null, this.g1, 0);
                                        imageReceiverArr[i2].q0(hm.L(2.0f));
                                        this.W = z2;
                                    }
                                }
                            } else {
                                TLRPC.PhotoSize photoSize6 = photoSize4;
                                r14 = photoSize6;
                                photoSize3 = photoSize6;
                            }
                            z = z3;
                            photoSize = photoSize3;
                            Q = ad4.Q(r14);
                            if (Q == null) {
                            }
                            photoSize2 = Q;
                            w = ad4.w(r14, hm.Y0(z3), z3, photoSize4, true);
                            if (photoSize2 == w) {
                            }
                            if (w == null) {
                            }
                            w = photoSize2;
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
            ArrayList arrayList = this.h1;
            if (arrayList != null && arrayList.size() > 1 && TextUtils.isEmpty(F1) && this.K0 == 0 && this.i2 == null) {
                this.S1 = 0;
                this.T1 = false;
                Collections.sort(this.h1, Comparator$-CC.comparingInt(new nn((byte) 3)));
                for (int i8 = 0; i8 < Math.min(3, this.h1.size()); i8++) {
                    s67 s67Var3 = (s67) this.h1.get(i8);
                    if (s67Var3 != null && !s67Var3.l5() && (s67.R3(s67Var3.k) || s67Var3.L3() || s67.K4(s67Var3.k) || s67Var3.g4() || s67Var3.x4())) {
                        String str = s67Var3.Y4() ? s67Var3.k.media.webpage.type : null;
                        if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && (str == null || !str.startsWith("telegram_"))) {
                            i0(i8, s67Var3);
                        }
                    }
                }
                return;
            }
            s67 s67Var4 = this.g1;
            if (s67Var4 == null || this.K0 != 0) {
                return;
            }
            this.S1 = 0;
            this.T1 = false;
            if (s67Var4.l5()) {
                return;
            }
            if (s67.R3(this.g1.k) || this.g1.L3() || s67.K4(this.g1.k) || this.g1.g4() || this.g1.x4()) {
                String str2 = this.g1.Y4() ? this.g1.k.media.webpage.type : null;
                if ("app".equals(str2) || "profile".equals(str2) || "article".equals(str2)) {
                    return;
                }
                if (str2 == null || !str2.startsWith("telegram_")) {
                    i0(0, this.g1);
                }
            }
        }
    }

    public final void m0(boolean z) {
        TL_account.RequirementToContact Q2 = (this.a5 == null || this.g2 == null) ? null : ye7.t1(this.G0).Q2(this.g2.id);
        boolean z2 = Q2 instanceof TL_account.requirementToContactPremium;
        if (this.o2 == z2 && this.q2 == fh3.j(Q2)) {
            return;
        }
        this.o2 = z2;
        this.q2 = fh3.j(Q2);
        if (!z) {
            this.n2.f(this.o2, true);
            this.p2.f(this.q2 > 0, true);
        }
        invalidate();
    }

    public final void n0() {
        if (this.S1 > 0) {
            StaticLayout staticLayout = Z() ? this.i3 : this.f3;
            int i = Z() ? this.d3 : this.c3;
            if (staticLayout != null) {
                try {
                    CharSequence text = staticLayout.getText();
                    if (text instanceof Spanned) {
                        vg3[] vg3VarArr = (vg3[]) ((Spanned) text).getSpans(0, text.length(), vg3.class);
                        boolean[] zArr = this.V1;
                        if (vg3VarArr == null || vg3VarArr.length <= 0) {
                            for (int i2 = 0; i2 < 3; i2++) {
                                zArr[i2] = false;
                            }
                            return;
                        }
                        int spanStart = ((Spanned) text).getSpanStart(vg3VarArr[0]);
                        if (spanStart < 0) {
                            spanStart = 0;
                        }
                        int ceil = (int) Math.ceil(Math.min(staticLayout.getPrimaryHorizontal(spanStart), staticLayout.getPrimaryHorizontal(spanStart + 1)));
                        if (ceil != 0 && !this.y0 && !this.z0) {
                            ceil += hm.L(3.0f);
                        }
                        for (int i3 = 0; i3 < this.S1; i3++) {
                            this.W1[i3].L0 = i + ceil + hm.L((this.M4 + 2) * i3);
                            zArr[i3] = true;
                        }
                    }
                } catch (Exception e) {
                    fd4.g(e, true);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.Z1.I();
        int i = 0;
        while (true) {
            ImageReceiver[] imageReceiverArr = this.W1;
            if (i >= imageReceiverArr.length) {
                break;
            }
            imageReceiverArr[i].I();
            i++;
        }
        d0();
        this.n3 = hn.update(0, this, this.n3, this.f3);
        this.o3 = hn.update(0, this, this.o3, this.t3);
        this.p3 = hn.update(0, this, this.p3, this.i3);
        this.q3 = hn.update(0, this, this.q3, this.A2);
        um umVar = this.o4;
        if (umVar != null) {
            umVar.a();
        }
        um umVar2 = this.p4;
        if (umVar2 != null) {
            umVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y1 = false;
        this.B1 = false;
        this.C1 = 0.0f;
        this.x3 = false;
        this.y3 = (getIsPinned() && this.z3) ? 1.0f : 0.0f;
        this.Z1.K();
        int i = 0;
        while (true) {
            ImageReceiver[] imageReceiverArr = this.W1;
            if (i >= imageReceiverArr.length) {
                break;
            }
            imageReceiverArr[i].K();
            i++;
        }
        q49 q49Var = this.z1;
        if (q49Var != null) {
            q49Var.stop();
            this.z1.O(true, 0.0f);
            this.z1.setCallback(null);
            this.z1 = null;
            this.A1 = false;
        }
        jl3 jl3Var = this.t4;
        if (jl3Var != null) {
            jl3Var.d.remove(Long.valueOf(this.I0));
        }
        um umVar = this.o4;
        if (umVar != null) {
            umVar.b();
        }
        um umVar2 = this.p4;
        if (umVar2 != null) {
            umVar2.b();
        }
        hn.release(this, this.n3);
        hn.release(this, this.o3);
        hn.release(this, this.p3);
        hn.release(this, this.q3);
        this.v0.g();
        this.d0 = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1021:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:1031:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:1048:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:1054:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:1057:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:1060:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:1061:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0cac  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0cb9  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0ccf  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0cd2  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0ce4  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0d17  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0d4e  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0d71  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0d74  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0d7f  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0d9e  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0da3  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0d54  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0dc1  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0fc6  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x1083  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x10e7  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x10f7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:449:0x123f  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x1387  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x13f0  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x162f  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x16a3  */
    /* JADX WARN: Removed duplicated region for block: B:526:0x17e0  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x1811  */
    /* JADX WARN: Removed duplicated region for block: B:534:0x182c  */
    /* JADX WARN: Removed duplicated region for block: B:537:0x184b  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x1868  */
    /* JADX WARN: Removed duplicated region for block: B:569:0x1944  */
    /* JADX WARN: Removed duplicated region for block: B:575:0x18a3  */
    /* JADX WARN: Removed duplicated region for block: B:593:0x197d  */
    /* JADX WARN: Removed duplicated region for block: B:596:0x1984  */
    /* JADX WARN: Removed duplicated region for block: B:601:0x1994  */
    /* JADX WARN: Removed duplicated region for block: B:606:0x19ea  */
    /* JADX WARN: Removed duplicated region for block: B:609:0x19f3  */
    /* JADX WARN: Removed duplicated region for block: B:611:0x19f8  */
    /* JADX WARN: Removed duplicated region for block: B:626:0x1a4b  */
    /* JADX WARN: Removed duplicated region for block: B:646:0x1ac8  */
    /* JADX WARN: Removed duplicated region for block: B:651:0x1b16  */
    /* JADX WARN: Removed duplicated region for block: B:660:0x1b76  */
    /* JADX WARN: Removed duplicated region for block: B:665:0x1bab  */
    /* JADX WARN: Removed duplicated region for block: B:676:0x1bf7  */
    /* JADX WARN: Removed duplicated region for block: B:682:0x1c10  */
    /* JADX WARN: Removed duplicated region for block: B:693:0x1c52  */
    /* JADX WARN: Removed duplicated region for block: B:696:0x1c5b  */
    /* JADX WARN: Removed duplicated region for block: B:698:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:699:0x1c54  */
    /* JADX WARN: Removed duplicated region for block: B:701:0x1c32  */
    /* JADX WARN: Removed duplicated region for block: B:709:0x1bcd  */
    /* JADX WARN: Removed duplicated region for block: B:719:0x1b82  */
    /* JADX WARN: Removed duplicated region for block: B:725:0x1b95  */
    /* JADX WARN: Removed duplicated region for block: B:736:0x143e  */
    /* JADX WARN: Removed duplicated region for block: B:799:0x1393  */
    /* JADX WARN: Removed duplicated region for block: B:804:0x128f  */
    /* JADX WARN: Removed duplicated region for block: B:897:0x1076  */
    /* JADX WARN: Removed duplicated region for block: B:915:0x0fc0  */
    /* JADX WARN: Removed duplicated region for block: B:918:0x0cb2  */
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
        int v0;
        int v02;
        int i;
        String L0;
        q49 q49Var;
        String str;
        q49 q49Var2;
        int i2;
        int i3;
        float f2;
        int i4;
        wqb wqbVar;
        boolean z2;
        tb tbVar;
        rg3 rg3Var;
        String str2;
        float f3;
        int i5;
        String str3;
        float f4;
        rg3 rg3Var2;
        float f5;
        rg3 rg3Var3;
        String str4;
        int ceil;
        int i6;
        StaticLayout staticLayout;
        float f6;
        boolean z3;
        q49 q49Var3;
        float f7;
        float f8;
        wqb wqbVar2;
        float f9;
        xg3 xg3Var;
        int i7;
        wqb wqbVar3;
        rg3 rg3Var4;
        tb tbVar2;
        ?? r12;
        float f10;
        int i8;
        boolean z4;
        int i9;
        boolean z5;
        ImageReceiver imageReceiver;
        boolean z6;
        pg3 pg3Var;
        xg3 xg3Var2;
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
        tl0 tl0Var;
        TLRPC.TL_forumTopic tL_forumTopic2;
        u09 u09Var;
        ug3 ug3Var;
        float f13;
        float f14;
        int i11;
        int i12;
        float f15;
        int i13;
        boolean z10;
        ug3 ug3Var2;
        int i14;
        RectF rectF;
        wqb wqbVar4;
        ug3 ug3Var3;
        float f16;
        boolean z11;
        byte b;
        xg3 xg3Var3;
        boolean z12;
        float f17;
        t1d t1dVar;
        int i15;
        float L;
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
        x4b t0;
        float A2;
        int i18;
        StaticLayout staticLayout4;
        sg3 sg3Var;
        bl3 bl3Var;
        sj3 sj3Var;
        TLRPC.TL_forumTopic tL_forumTopic3;
        u09 u09Var2;
        TLRPC.TL_forumTopic tL_forumTopic4;
        Canvas canvas3 = canvas;
        if ((this.I0 == 0 && this.H0 == null) || !this.A0) {
            return;
        }
        boolean z16 = this.h;
        tb tbVar3 = this.n4;
        if (z16 && ((this.K0 != 0 || (this.Q && (tL_forumTopic4 = this.O) != null && tL_forumTopic4.id == 1)) && (u09Var2 = this.f2) != null && u09Var2.C == 0.0f && this.x1 == 0.0f)) {
            canvas3.save();
            canvas3.translate(0.0f, (-this.F3) - this.n);
            canvas3.clipRect(0.0f, (1.0f - this.f2.J) * getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
            this.f2.c(canvas3, false);
            canvas3.restore();
            tbVar3.setVisibility(4);
            return;
        }
        boolean z17 = z16 && (this.K0 != 0 || (this.Q && (tL_forumTopic3 = this.O) != null && tL_forumTopic3.id == 1)) && this.f2 != null && this.x1 == 0.0f && (bl3Var = this.E4) != null && bl3Var.y3() && ((sj3Var = bl3Var.H3) == null || !sj3Var.c());
        u09 u09Var3 = this.f2;
        float f20 = u09Var3 != null ? u09Var3.J : 1.0f;
        if (z17) {
            canvas3.save();
            canvas3.clipRect(0.0f, (1.0f - f20) * getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        }
        if (this.u1 != 0.0f && Build.VERSION.SDK_INT != 24) {
            canvas3.save();
            canvas3.clipRect(0.0f, this.v1 * this.u1, getMeasuredWidth(), getMeasuredHeight() - ((int) (this.w1 * this.u1)));
        }
        float f21 = this.x1;
        rg3 rg3Var5 = this.e2;
        wqb wqbVar5 = this.K4;
        if (f21 == 0.0f && this.p1 == 0.0f) {
            q49 q49Var4 = this.z1;
            if (q49Var4 != null) {
                q49Var4.stop();
                this.z1.O(true, 0.0f);
                this.z1.setCallback(null);
                this.z1 = null;
                this.A1 = false;
            }
            f = 1.0f;
            wqbVar = wqbVar5;
            z2 = z16;
            tbVar = tbVar3;
            f6 = 2.0f;
            rg3Var3 = rg3Var5;
        } else {
            canvas3.save();
            canvas3.translate(0.0f, -this.F3);
            if (this.M1) {
                v0 = brb.v0(this.N1, wqbVar5);
                v02 = brb.v0(this.O1, wqbVar5);
                String str5 = this.P1;
                f = 1.0f;
                i = this.Q1;
                L0 = nd6.M0(i, str5);
                z = false;
                q49Var = this.R1;
                this.z1 = q49Var;
            } else {
                f = 1.0f;
                z = false;
                if (this.K0 != 0) {
                    if (this.n1) {
                        v0 = brb.v0(brb.d9, wqbVar5);
                        v02 = brb.v0(brb.c9, wqbVar5);
                        i = 2131743506;
                        L0 = nd6.L0(2131743506);
                        q49Var = brb.y1;
                        this.z1 = q49Var;
                    } else {
                        v0 = brb.v0(brb.c9, wqbVar5);
                        v02 = brb.v0(brb.d9, wqbVar5);
                        i = 2131749038;
                        L0 = nd6.L0(2131749038);
                        q49Var = brb.x1;
                        this.z1 = q49Var;
                    }
                } else if (this.Q2) {
                    v0 = brb.v0(brb.c9, wqbVar5);
                    v02 = brb.v0(brb.d9, wqbVar5);
                    i = 2131746294;
                    L0 = nd6.L0(2131746294);
                    q49Var = brb.z1;
                    this.z1 = q49Var;
                } else if (this.l1 == 0) {
                    v0 = brb.v0(brb.c9, wqbVar5);
                    v02 = brb.v0(brb.d9, wqbVar5);
                    if (de2.Y(this.h2)) {
                        String L02 = nd6.L0(2131743925);
                        v0 = brb.v0(brb.Y5, wqbVar5);
                        q49 q49Var5 = brb.K1;
                        this.z1 = q49Var5;
                        str = L02;
                        q49Var2 = q49Var5;
                        i2 = 2131743925;
                        i3 = v0;
                        if (this.x || (q49Var3 = this.s) == null) {
                            this.s = q49Var2;
                            this.w = i2;
                        } else {
                            this.z1 = q49Var3;
                            i2 = this.w;
                        }
                        if (!this.A1 && Math.abs(this.x1) > hm.L(43.0f)) {
                            this.A1 = true;
                            this.z1.O(true, 0.0f);
                            this.z1.setCallback(this);
                            this.z1.start();
                        }
                        float measuredWidth = getMeasuredWidth() + this.x1;
                        if (this.C1 >= f) {
                            brb.u0.setColor(v0);
                            wqbVar = wqbVar5;
                            z2 = z16;
                            tbVar = tbVar3;
                            rg3Var = rg3Var5;
                            str2 = "Arrow";
                            f2 = 0.0f;
                            f3 = measuredWidth;
                            i4 = i2;
                            canvas3.drawRect(measuredWidth - hm.L(8.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight(), brb.u0);
                            if (this.C1 == 0.0f) {
                                if (brb.A1) {
                                    brb.v1.L(brb.F0(brb.c9), str2);
                                    brb.A1 = z;
                                }
                                if (brb.B1) {
                                    q49 q49Var6 = brb.z1;
                                    q49Var6.a0 = true;
                                    int i19 = brb.c9;
                                    q49Var6.L(brb.F0(i19), "Line 1");
                                    brb.z1.L(brb.F0(i19), "Line 2");
                                    brb.z1.L(brb.F0(i19), "Line 3");
                                    brb.z1.j();
                                    brb.B1 = z;
                                }
                            }
                        } else {
                            f2 = 0.0f;
                            i4 = i2;
                            wqbVar = wqbVar5;
                            z2 = z16;
                            tbVar = tbVar3;
                            rg3Var = rg3Var5;
                            str2 = "Arrow";
                            f3 = measuredWidth;
                        }
                        int measuredWidth2 = (getMeasuredWidth() - hm.L(43.0f)) - (this.z1.getIntrinsicWidth() / 2);
                        int D = um8.D(52.0f, getMeasuredHeight(), 2);
                        int intrinsicWidth = (this.z1.getIntrinsicWidth() / 2) + measuredWidth2;
                        int intrinsicHeight = (this.z1.getIntrinsicHeight() / 2) + D;
                        if (this.C1 <= f2) {
                            canvas3.save();
                            i5 = i4;
                            str3 = str;
                            f4 = f3;
                            canvas3.clipRect(f3 - hm.L(8.0f), f2, getMeasuredWidth(), getMeasuredHeight());
                            brb.u0.setColor(i3);
                            rg3Var2 = rg3Var;
                            canvas3.drawCircle(intrinsicWidth, intrinsicHeight, hm.G.getInterpolation(this.C1) * ((float) Math.sqrt(((intrinsicHeight - getMeasuredHeight()) * (intrinsicHeight - getMeasuredHeight())) + (intrinsicWidth * intrinsicWidth))), brb.u0);
                            canvas3.restore();
                            if (brb.A1) {
                                z3 = true;
                            } else {
                                brb.v1.L(brb.F0(brb.d9), str2);
                                z3 = true;
                                brb.A1 = true;
                            }
                            if (!brb.B1) {
                                q49 q49Var7 = brb.z1;
                                q49Var7.a0 = z3;
                                int i20 = brb.d9;
                                q49Var7.L(brb.F0(i20), "Line 1");
                                brb.z1.L(brb.F0(i20), "Line 2");
                                brb.z1.L(brb.F0(i20), "Line 3");
                                brb.z1.j();
                                brb.B1 = true;
                            }
                        } else {
                            i5 = i4;
                            str3 = str;
                            f4 = f3;
                            rg3Var2 = rg3Var;
                        }
                        canvas3.save();
                        canvas3.translate(measuredWidth2, D);
                        f5 = this.D1;
                        if (f5 != 0.0f || f5 == f) {
                            rg3Var3 = rg3Var2;
                        } else {
                            rg3Var3 = rg3Var2;
                            float interpolation = rg3Var3.getInterpolation(f5) + f;
                            canvas3.scale(interpolation, interpolation, this.z1.getIntrinsicWidth() / 2, this.z1.getIntrinsicHeight() / 2);
                        }
                        boolean z18 = z;
                        jg0.s(z18 ? 1 : 0, z18 ? 1 : 0, this.z1);
                        this.z1.draw(canvas3);
                        canvas3.restore();
                        canvas3.clipRect(f4, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                        str4 = str3;
                        ceil = (int) Math.ceil(brb.L0.measureText(str4));
                        i6 = i5;
                        if (this.G4 == i6 || this.H4 != getMeasuredWidth()) {
                            this.G4 = i6;
                            this.H4 = getMeasuredWidth();
                            TextPaint textPaint = brb.M0;
                            int min = Math.min(hm.L(80.0f), ceil);
                            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                            staticLayout = new StaticLayout(str4, textPaint, min, alignment, 1.0f, 0.0f, false);
                            this.F4 = staticLayout;
                            if (staticLayout.getLineCount() > 1) {
                                this.F4 = new StaticLayout(str4, brb.N0, Math.min(hm.L(82.0f), ceil), alignment, 1.0f, 0.0f, false);
                            }
                        }
                        if (this.F4 == null) {
                            canvas3.save();
                            f6 = 2.0f;
                            canvas3.translate((getMeasuredWidth() - hm.L(43.0f)) - (this.F4.getWidth() / 2.0f), hm.L(36.0f) + D + (this.F4.getLineCount() > 1 ? -hm.L(4.0f) : 0.0f));
                            this.F4.draw(canvas3);
                            canvas3.restore();
                        } else {
                            f6 = 2.0f;
                        }
                        canvas3.restore();
                    } else {
                        int i21 = this.G0;
                        if (rha.m(i21) == 3) {
                            if (this.a1) {
                                i = 2131743924;
                                L0 = nd6.L0(2131743924);
                                q49Var = brb.I1;
                                this.z1 = q49Var;
                            } else {
                                i = 2131743942;
                                L0 = nd6.L0(2131743942);
                                q49Var = brb.H1;
                                this.z1 = q49Var;
                            }
                        } else if (rha.m(i21) == 4) {
                            i = 2131743945;
                            L0 = nd6.L0(2131743945);
                            v0 = brb.v0(brb.Y5, wqbVar5);
                            q49Var = brb.J1;
                            this.z1 = q49Var;
                        } else if (rha.m(i21) == 1) {
                            if (this.T0 > 0 || this.U0) {
                                i = 2131743944;
                                L0 = nd6.L0(2131743944);
                                q49Var = brb.L1;
                                this.z1 = q49Var;
                            } else {
                                i = 2131743943;
                                L0 = nd6.L0(2131743943);
                                q49Var = brb.M1;
                                this.z1 = q49Var;
                            }
                        } else if (rha.m(i21) != 0) {
                            i = 2131754133;
                            L0 = nd6.L0(2131754133);
                            q49Var = brb.v1;
                            this.z1 = q49Var;
                        } else if (getIsPinned()) {
                            i = 2131743923;
                            L0 = nd6.L0(2131743923);
                            q49Var = brb.O1;
                            this.z1 = q49Var;
                        } else {
                            i = 2131743941;
                            L0 = nd6.L0(2131743941);
                            q49Var = brb.N1;
                            this.z1 = q49Var;
                        }
                    }
                } else {
                    v0 = brb.v0(brb.d9, wqbVar5);
                    v02 = brb.v0(brb.c9, wqbVar5);
                    i = 2131743538;
                    L0 = nd6.L0(2131743538);
                    q49Var = brb.w1;
                    this.z1 = q49Var;
                }
            }
            int i22 = i;
            i3 = v02;
            i2 = i22;
            q49 q49Var8 = q49Var;
            str = L0;
            q49Var2 = q49Var8;
            if (this.x) {
            }
            this.s = q49Var2;
            this.w = i2;
            if (!this.A1) {
                this.A1 = true;
                this.z1.O(true, 0.0f);
                this.z1.setCallback(this);
                this.z1.start();
            }
            float measuredWidth3 = getMeasuredWidth() + this.x1;
            if (this.C1 >= f) {
            }
            int measuredWidth22 = (getMeasuredWidth() - hm.L(43.0f)) - (this.z1.getIntrinsicWidth() / 2);
            int D2 = um8.D(52.0f, getMeasuredHeight(), 2);
            int intrinsicWidth2 = (this.z1.getIntrinsicWidth() / 2) + measuredWidth22;
            int intrinsicHeight2 = (this.z1.getIntrinsicHeight() / 2) + D2;
            if (this.C1 <= f2) {
            }
            canvas3.save();
            canvas3.translate(measuredWidth22, D2);
            f5 = this.D1;
            if (f5 != 0.0f) {
            }
            rg3Var3 = rg3Var2;
            boolean z182 = z;
            jg0.s(z182 ? 1 : 0, z182 ? 1 : 0, this.z1);
            this.z1.draw(canvas3);
            canvas3.restore();
            canvas3.clipRect(f4, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            str4 = str3;
            ceil = (int) Math.ceil(brb.L0.measureText(str4));
            i6 = i5;
            if (this.G4 == i6) {
            }
            this.G4 = i6;
            this.H4 = getMeasuredWidth();
            TextPaint textPaint2 = brb.M0;
            int min2 = Math.min(hm.L(80.0f), ceil);
            Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
            staticLayout = new StaticLayout(str4, textPaint2, min2, alignment2, 1.0f, 0.0f, false);
            this.F4 = staticLayout;
            if (staticLayout.getLineCount() > 1) {
            }
            if (this.F4 == null) {
            }
            canvas3.restore();
        }
        if (this.x1 != 0.0f) {
            canvas3.save();
            canvas3.translate(this.x1, 0.0f);
            f7 = 0.0f + this.x1;
        } else {
            f7 = 0.0f;
        }
        float L2 = hm.L(8.0f) * this.p1;
        boolean z19 = this.r4;
        RectF rectF2 = this.s4;
        if (z19) {
            f8 = 0.0f;
            rectF2.set(0.0f, 0.0f, getMeasuredWidth(), hm.U1(this.j0, getMeasuredHeight(), getCollapsedHeight()));
            rectF2.offset(0.0f, (-this.F3) + this.D0);
            canvas3.drawRoundRect(rectF2, L2, L2, brb.t0);
        } else {
            f8 = 0.0f;
        }
        canvas3.save();
        canvas3.translate(f8, (-this.n) * this.j0);
        if (this.K0 == 0 || (rha.m1 && this.E1 == f8)) {
            wqbVar2 = wqbVar;
            if (getIsPinned() || this.A3) {
                brb.u0.setColor(brb.v0(brb.s9, wqbVar2));
                brb.u0.setAlpha((int) ((1.0f - this.j0) * r3.getAlpha()));
            }
        } else {
            wqbVar2 = wqbVar;
            float f22 = f;
            brb.u0.setColor(hm.R0(this.E1, f22, 0, brb.v0(brb.s9, wqbVar2)));
            brb.u0.setAlpha((int) ((f22 - this.j0) * r3.getAlpha()));
        }
        canvas3.restore();
        ug3 ug3Var4 = this.J4;
        ug3Var4.b();
        if (this.D0 != 0.0f) {
            canvas3.save();
            canvas3.translate(0.0f, this.D0);
            f9 = this.D0 + 0.0f;
        } else {
            f9 = 0.0f;
        }
        float f23 = this.j0;
        if (f23 != 1.0f) {
            int i23 = -1;
            if (f23 != 0.0f) {
                float i24 = Utilities.i(f23 / 0.4f, 1.0f, 0.0f);
                if (rha.o() >= 2) {
                    ug3Var = ug3Var4;
                    f14 = 1.0f;
                    f13 = f6;
                    i12 = -1;
                    i23 = canvas3.saveLayerAlpha(ow6.B(1.0f, i24, hm.L(8.0f), hm.L(jp9.getRightPaddingSize() + 1)), 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) ((1.0f - this.j0) * 255.0f), 31);
                    i11 = 1;
                } else {
                    ug3Var = ug3Var4;
                    f13 = f6;
                    i12 = -1;
                    f14 = 1.0f;
                    int save = canvas3.save();
                    i11 = 1;
                    canvas3.clipRect(ow6.B(1.0f, i24, hm.L(8.0f), hm.L(jp9.getRightPaddingSize() + 1)), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    i23 = save;
                }
                canvas3.translate((-(getMeasuredWidth() - hm.L(74.0f))) * 0.7f * this.j0, 0.0f);
                f7 += (-(getMeasuredWidth() - hm.L(74.0f))) * 0.7f * this.j0;
            } else {
                ug3Var = ug3Var4;
                f13 = f6;
                f14 = 1.0f;
                i11 = 1;
                i12 = -1;
            }
            float f24 = f7;
            if (this.x1 != 0.0f || this.p1 != 0.0f) {
                canvas3.save();
                brb.u0.setColor(brb.v0(brb.d6, wqbVar2));
                rectF2.set(getMeasuredWidth() - hm.L(64.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rectF2.offset(0.0f, -this.F3);
                canvas3.drawRoundRect(rectF2, L2, L2, brb.u0);
                if (this.r4) {
                    canvas3.drawRoundRect(rectF2, L2, L2, brb.t0);
                }
                if (this.K0 != 0 && (!rha.m1 || this.E1 != 0.0f)) {
                    brb.u0.setColor(hm.R0(this.E1, f14, 0, brb.v0(brb.s9, wqbVar2)));
                    brb.u0.setAlpha((int) ((f14 - this.j0) * r0.getAlpha()));
                } else if (getIsPinned() || this.A3) {
                    brb.u0.setColor(brb.v0(brb.s9, wqbVar2));
                    brb.u0.setAlpha((int) ((f14 - this.j0) * r0.getAlpha()));
                }
                canvas3.restore();
            }
            float f25 = this.x1;
            float f26 = this.p1;
            if (f25 != 0.0f) {
                if (f26 < f14) {
                    float f27 = f26 + 0.10666667f;
                    this.p1 = f27;
                    if (f27 > f14) {
                        this.p1 = f14;
                    }
                    i9 = i11;
                }
                i9 = 0;
            } else {
                if (f26 > 0.0f) {
                    float f28 = f26 - 0.10666667f;
                    this.p1 = f28;
                    if (f28 < 0.0f) {
                        this.p1 = 0.0f;
                    }
                    i9 = i11;
                }
                i9 = 0;
            }
            if (this.H2) {
                jg0.s(this.K2, this.L2, brb.Z0);
                brb.Z0.draw(canvas3);
            }
            boolean z20 = this.s2;
            int L3 = hm.L((z20 || rha.l1) ? 10.0f : 14.0f);
            if (((!z20 && !rha.l1) || Z()) && U()) {
                L3 -= hm.L(Z() ? 8.0f : 9.0f);
            }
            if (this.A2 != null) {
                if (!this.E2 || this.B2) {
                    f15 = 24.0f;
                    i13 = i23;
                } else {
                    if (this.D2 && this.F2 == null) {
                        Paint paint = new Paint();
                        this.F2 = paint;
                        paint.setShader(new LinearGradient(0.0f, 0.0f, hm.L(24.0f), 0.0f, new int[]{i12, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        this.F2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    } else if (this.G2 == null) {
                        Paint paint2 = new Paint();
                        this.G2 = paint2;
                        paint2.setShader(new LinearGradient(0.0f, 0.0f, hm.L(24.0f), 0.0f, new int[]{0, i12}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        this.G2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    f15 = 24.0f;
                    i13 = i23;
                    canvas3.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), op7.d4, 31);
                    int i25 = this.y2;
                    canvas3.clipRect(i25, 0, this.z2 + i25, getMeasuredHeight());
                }
                if (this.K0 != 0) {
                    TextPaint textPaint3 = brb.A0[this.F0 ? 1 : 0];
                    int v03 = brb.v0(brb.Y8, wqbVar2);
                    textPaint3.linkColor = v03;
                    textPaint3.setColor(v03);
                } else if (this.i2 != null || ((sg3Var = this.H0) != null && sg3Var.g == 2)) {
                    TextPaint textPaint4 = brb.A0[this.F0 ? 1 : 0];
                    int v04 = brb.v0(brb.Z8, wqbVar2);
                    textPaint4.linkColor = v04;
                    textPaint4.setColor(v04);
                } else {
                    TextPaint textPaint5 = brb.A0[this.F0 ? 1 : 0];
                    int v05 = brb.v0(brb.X8, wqbVar2);
                    textPaint5.linkColor = v05;
                    textPaint5.setColor(v05);
                }
                canvas3.save();
                canvas3.translate(this.y2 + this.C2, L3);
                isa.f(canvas3, this.A2);
                StaticLayout staticLayout5 = this.A2;
                z10 = z20;
                ug3Var2 = ug3Var;
                i14 = i11;
                hn.drawAnimatedEmojis(canvas3, staticLayout5, this.q3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, S(0, staticLayout5.getPaint().getColor()));
                canvas3.restore();
                if (this.E2 && !this.B2) {
                    canvas3.save();
                    boolean z21 = this.D2;
                    int i26 = this.y2;
                    if (z21) {
                        canvas3.translate(i26, 0.0f);
                        canvas3.drawRect(0.0f, 0.0f, hm.L(f15), getMeasuredHeight(), this.F2);
                    } else {
                        canvas3.translate((i26 + this.z2) - hm.L(f15), 0.0f);
                        canvas3.drawRect(0.0f, 0.0f, hm.L(f15), getMeasuredHeight(), this.G2);
                    }
                    canvas3.restore();
                    canvas3.restore();
                }
            } else {
                f15 = 24.0f;
                i13 = i23;
                z10 = z20;
                ug3Var2 = ug3Var;
                i14 = i11;
            }
            if (this.O2 != null && this.K0 == 0) {
                canvas3.save();
                canvas3.translate(this.M2, this.N2);
                TextPaint timeTextPaint = getTimeTextPaint();
                if (getIsPinned()) {
                    canvas3.translate(hm.L(20.0f), 0.0f);
                    float height = (this.O2.getHeight() / f13) - hm.L(8.5f);
                    float f29 = -hm.L(20.0f);
                    float L4 = hm.L(6.0f) + this.O2.getWidth();
                    Drawable drawable = (!this.H3 || V()) ? brb.k1 : brb.l1;
                    int L5 = (int) (((hm.L(17.0f) - drawable.getIntrinsicHeight()) / f13) + height);
                    int L6 = hm.L(4.0f) + ((int) f29);
                    drawable.setBounds(L6, L5, drawable.getIntrinsicWidth() + L6, drawable.getIntrinsicHeight() + L5);
                    int alpha = timeTextPaint.getAlpha();
                    timeTextPaint.setAlpha(27);
                    canvas3.drawRoundRect(f29, height, L4, height + hm.L(17.0f), hm.L(8.5f), hm.L(8.5f), timeTextPaint);
                    timeTextPaint.setAlpha(alpha);
                    drawable.draw(canvas3);
                }
                int color = this.O2.getPaint().getColor();
                int i27 = color != timeTextPaint.getColor() ? i14 : 0;
                if (i27 != 0) {
                    this.O2.getPaint().setColor(timeTextPaint.getColor());
                }
                isa.f(canvas3, this.O2);
                if (i27 != 0) {
                    this.O2.getPaint().setColor(color);
                }
                canvas3.restore();
            }
            if (M()) {
                brb.a1.setBounds(this.P2, ((this.O2.getHeight() - brb.a1.getIntrinsicHeight()) / 2) + this.N2, brb.a1.getIntrinsicWidth() + this.P2, brb.a1.getIntrinsicHeight() + ((this.O2.getHeight() - brb.a1.getIntrinsicHeight()) / 2) + this.N2);
                brb.a1.draw(canvas3);
            }
            if (this.t3 != null && !Z()) {
                if (this.K0 != 0) {
                    TextPaint textPaint6 = brb.F0;
                    int v06 = brb.v0(brb.n9, wqbVar2);
                    textPaint6.linkColor = v06;
                    textPaint6.setColor(v06);
                } else if (this.m2 != null) {
                    TextPaint textPaint7 = brb.F0;
                    int v07 = brb.v0(brb.j9, wqbVar2);
                    textPaint7.linkColor = v07;
                    textPaint7.setColor(v07);
                } else {
                    TextPaint textPaint8 = brb.F0;
                    int v08 = brb.v0(brb.m9, wqbVar2);
                    textPaint8.linkColor = v08;
                    textPaint8.setColor(v08);
                }
                canvas3.save();
                canvas3.translate(this.s3, this.r3);
                try {
                    isa.f(canvas3, this.t3);
                    StaticLayout staticLayout6 = this.t3;
                    hn.drawAnimatedEmojis(canvas3, staticLayout6, this.o3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, S(i14, staticLayout6.getPaint().getColor()));
                } catch (Exception e) {
                    fd4.f(e);
                }
                canvas3.restore();
            }
            if (this.f3 != null) {
                if (this.K0 == 0) {
                    TextPaint textPaint9 = brb.E0[this.F0 ? 1 : 0];
                    int v09 = brb.v0(brb.g9, wqbVar2);
                    textPaint9.linkColor = v09;
                    textPaint9.setColor(v09);
                } else if (this.h2 != null) {
                    TextPaint textPaint10 = brb.E0[this.F0 ? 1 : 0];
                    int v010 = brb.v0(brb.l9, wqbVar2);
                    textPaint10.linkColor = v010;
                    textPaint10.setColor(v010);
                } else {
                    TextPaint textPaint11 = brb.E0[this.F0 ? 1 : 0];
                    int v011 = brb.v0(brb.h9, wqbVar2);
                    textPaint11.linkColor = v011;
                    textPaint11.setColor(v011);
                }
                float L7 = hm.L(14.0f);
                ug3 ug3Var5 = ug3Var2;
                boolean z22 = ug3Var5.m;
                int i28 = this.b3;
                float f30 = ug3Var5.l;
                float f31 = z22 ? i28 - (f30 * L7) : i28 + (f30 * L7);
                if (((!z10 && !rha.l1) || Z()) && U()) {
                    f31 -= hm.L(Z() ? 10.0f : 11.0f);
                }
                if (ug3Var5.l != 1.0f) {
                    canvas3.save();
                    canvas3.translate(this.c3, f31);
                    int alpha2 = this.f3.getPaint().getAlpha();
                    this.f3.getPaint().setAlpha((int) ((1.0f - ug3Var5.l) * alpha2));
                    ArrayList arrayList = this.k3;
                    if (arrayList.isEmpty()) {
                        f19 = L7;
                        rectF = rectF2;
                        wqbVar4 = wqbVar2;
                        rg3Var4 = rg3Var3;
                        ug3Var3 = ug3Var5;
                        i18 = alpha2;
                        f16 = 1.0f;
                        isa.f(canvas3, this.f3);
                        StaticLayout staticLayout7 = this.f3;
                        hn.drawAnimatedEmojis(canvas3, staticLayout7, this.n3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, S(2, staticLayout7.getPaint().getColor()));
                    } else {
                        try {
                            canvas3.save();
                            isa.d(canvas3, arrayList);
                            isa.f(canvas3, this.f3);
                            try {
                                staticLayout4 = this.f3;
                            } catch (Exception e2) {
                                e = e2;
                                f19 = L7;
                                rectF = rectF2;
                                wqbVar4 = wqbVar2;
                                rg3Var4 = rg3Var3;
                                ug3Var3 = ug3Var5;
                                i18 = alpha2;
                                f16 = 1.0f;
                                fd4.f(e);
                                this.f3.getPaint().setAlpha(i18);
                                canvas3.restore();
                                canvas3.save();
                                boolean z23 = ug3Var3.m;
                                int i29 = this.b3;
                                float f32 = ug3Var3.l;
                                if (!z23) {
                                }
                                if (!z10) {
                                }
                                A -= hm.L(Z() ? 10.0f : 11.0f);
                                canvas3.translate(this.e3, A);
                                staticLayout3 = this.g3;
                                if (staticLayout3 != null) {
                                }
                                canvas3.restore();
                                if (this.g3 != null) {
                                }
                                if (this.i3 != null) {
                                }
                                if (this.K0 != 0) {
                                }
                                float f33 = 12.5f;
                                if (xg3Var3.l4) {
                                }
                                wqbVar3 = wqbVar4;
                                if (xg3Var3.c1) {
                                }
                                if (xg3Var3.k1 != 2) {
                                }
                                i7 = 17;
                                if (xg3Var3.k4) {
                                }
                                z4 = z11 ? 1 : 0;
                                if (!xg3Var3.z3) {
                                }
                                if (!nd6.a0) {
                                }
                                brb.Y0.setAlpha((int) (xg3Var3.y3 * 255.0f));
                                jg0.s(xg3Var3.E3, xg3Var3.D3, brb.Y0);
                                brb.Y0.draw(canvas3);
                                float f34 = xg3Var3.T3.e;
                                if (xg3Var3.u3) {
                                }
                                xg3Var = xg3Var3;
                                f10 = f16;
                                if (xg3Var.I3) {
                                }
                                if (xg3Var.S1 > 0) {
                                }
                                t1dVar = xg3Var.u0;
                                if (t1dVar != null) {
                                }
                                i15 = i13;
                                r12 = z11;
                                if (i15 != -1) {
                                }
                                z5 = xg3Var.c2;
                                imageReceiver = xg3Var.Z1;
                                if (z5) {
                                }
                                z6 = xg3Var.y;
                                pg3Var = xg3Var.v0;
                                if (z6) {
                                }
                                if (xg3Var.c2) {
                                }
                                if (imageReceiver.R0) {
                                }
                                if (xg3Var.j0 > 0.0f) {
                                }
                                xg3Var2 = xg3Var;
                                if (xg3Var2.D0 != 0.0f) {
                                }
                                if (xg3Var2.x1 != 0.0f) {
                                }
                                if (z2) {
                                }
                                if (xg3Var2.t2) {
                                }
                                f11 = 0.0f;
                                i10 = 1;
                                if (xg3Var2.u1 != f11) {
                                }
                                canvas2 = canvas;
                                if (z17) {
                                }
                                z7 = xg3Var2.z3;
                                if (!z7) {
                                }
                                float f35 = xg3Var2.y3;
                                if (z7) {
                                }
                            }
                        } catch (Exception e3) {
                            e = e3;
                            f19 = L7;
                        }
                        try {
                            rg3Var4 = rg3Var3;
                            i18 = alpha2;
                            f19 = L7;
                            wqbVar4 = wqbVar2;
                            f16 = 1.0f;
                            rectF = rectF2;
                            ug3Var3 = ug3Var5;
                            try {
                                hn.drawAnimatedEmojis(canvas3, staticLayout4, this.n3, -0.075f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, S(2, staticLayout4.getPaint().getColor()));
                                canvas3.restore();
                                for (int i30 = 0; i30 < arrayList.size(); i30++) {
                                    isa isaVar = (isa) arrayList.get(i30);
                                    isaVar.h(this.f3.getPaint().getColor());
                                    isaVar.draw(canvas3);
                                }
                            } catch (Exception e4) {
                                e = e4;
                                fd4.f(e);
                                this.f3.getPaint().setAlpha(i18);
                                canvas3.restore();
                                canvas3.save();
                                boolean z232 = ug3Var3.m;
                                int i292 = this.b3;
                                float f322 = ug3Var3.l;
                                if (!z232) {
                                }
                                if (!z10) {
                                    A -= hm.L(Z() ? 10.0f : 11.0f);
                                    canvas3.translate(this.e3, A);
                                    staticLayout3 = this.g3;
                                    if (staticLayout3 != null) {
                                        int alpha3 = staticLayout3.getPaint().getAlpha();
                                        this.g3.getPaint().setAlpha((int) (alpha3 * ug3Var3.l));
                                        this.g3.draw(canvas3);
                                        this.g3.getPaint().setAlpha(alpha3);
                                    }
                                    canvas3.restore();
                                    if (this.g3 != null) {
                                        canvas3.save();
                                        t0.b(co2.p(brb.u0(brb.p9), (int) (Color.alpha(r4) * ug3Var3.l)));
                                        boolean z24 = ug3Var3.m;
                                        int i31 = this.b3;
                                        float f36 = ug3Var3.l;
                                        if (!z24) {
                                        }
                                        if (!z10) {
                                            A2 -= hm.L(Z() ? 10.0f : 11.0f);
                                            if (i17 != 1) {
                                            }
                                            canvas3.translate(this.D4, A2 + (i17 == 1 ? hm.L(f16) : 0));
                                            t0.draw(canvas3);
                                            invalidate();
                                            canvas3.restore();
                                        }
                                        A2 -= hm.L(Z() ? 10.0f : 11.0f);
                                        if (i17 != 1) {
                                        }
                                        canvas3.translate(this.D4, A2 + (i17 == 1 ? hm.L(f16) : 0));
                                        t0.draw(canvas3);
                                        invalidate();
                                        canvas3.restore();
                                    }
                                    if (this.i3 != null) {
                                    }
                                    if (this.K0 != 0) {
                                    }
                                    float f332 = 12.5f;
                                    if (xg3Var3.l4) {
                                    }
                                    wqbVar3 = wqbVar4;
                                    if (xg3Var3.c1) {
                                    }
                                    if (xg3Var3.k1 != 2) {
                                    }
                                    i7 = 17;
                                    if (xg3Var3.k4) {
                                    }
                                    z4 = z11 ? 1 : 0;
                                    if (!xg3Var3.z3) {
                                    }
                                    if (!nd6.a0) {
                                    }
                                    brb.Y0.setAlpha((int) (xg3Var3.y3 * 255.0f));
                                    jg0.s(xg3Var3.E3, xg3Var3.D3, brb.Y0);
                                    brb.Y0.draw(canvas3);
                                    float f342 = xg3Var3.T3.e;
                                    if (xg3Var3.u3) {
                                    }
                                    xg3Var = xg3Var3;
                                    f10 = f16;
                                    if (xg3Var.I3) {
                                    }
                                    if (xg3Var.S1 > 0) {
                                    }
                                    t1dVar = xg3Var.u0;
                                    if (t1dVar != null) {
                                    }
                                    i15 = i13;
                                    r12 = z11;
                                    if (i15 != -1) {
                                    }
                                    z5 = xg3Var.c2;
                                    imageReceiver = xg3Var.Z1;
                                    if (z5) {
                                    }
                                    z6 = xg3Var.y;
                                    pg3Var = xg3Var.v0;
                                    if (z6) {
                                        if (!xg3Var.E) {
                                        }
                                        if (!xg3Var.P0) {
                                            float centerX = pg3Var.F.centerX() + hm.L(20.33f);
                                            float centerY = pg3Var.F.centerY() + hm.L(19.0f);
                                            tl0Var = xg3Var.E0;
                                            if (tl0Var == null) {
                                            }
                                            is3.d(tl0Var, centerX, centerY, i7);
                                            canvas3.drawCircle(xg3Var.E0.getBounds().exactCenterX(), xg3Var.E0.getBounds().exactCenterY(), hm.L(8.0f), brb.l0(brb.v0(brb.d6, wqbVar3)));
                                            xg3Var.E0.draw(canvas3);
                                        }
                                    }
                                    if (xg3Var.c2) {
                                    }
                                    if (imageReceiver.R0) {
                                        i9 = 1;
                                    }
                                    if (xg3Var.j0 > 0.0f) {
                                    }
                                    xg3Var2 = xg3Var;
                                    if (xg3Var2.D0 != 0.0f) {
                                    }
                                    if (xg3Var2.x1 != 0.0f) {
                                    }
                                    if (z2) {
                                        canvas3.save();
                                        canvas3.translate(0.0f, (-xg3Var2.F3) - (xg3Var2.n * xg3Var2.j0));
                                        canvas3.clipRect(0.0f, (f10 - xg3Var2.f2.J) * xg3Var2.getMeasuredHeight(), xg3Var2.getMeasuredWidth(), xg3Var2.getMeasuredHeight());
                                        xg3Var2.f2.c(canvas3, r12);
                                        canvas3.restore();
                                    }
                                    if (xg3Var2.t2) {
                                    }
                                    f11 = 0.0f;
                                    i10 = 1;
                                    if (xg3Var2.u1 != f11) {
                                    }
                                    canvas2 = canvas;
                                    if (z17) {
                                    }
                                    z7 = xg3Var2.z3;
                                    if (!z7) {
                                    }
                                    float f352 = xg3Var2.y3;
                                    if (z7) {
                                    }
                                }
                                A -= hm.L(Z() ? 10.0f : 11.0f);
                                canvas3.translate(this.e3, A);
                                staticLayout3 = this.g3;
                                if (staticLayout3 != null) {
                                }
                                canvas3.restore();
                                if (this.g3 != null) {
                                }
                                if (this.i3 != null) {
                                }
                                if (this.K0 != 0) {
                                }
                                float f3322 = 12.5f;
                                if (xg3Var3.l4) {
                                }
                                wqbVar3 = wqbVar4;
                                if (xg3Var3.c1) {
                                }
                                if (xg3Var3.k1 != 2) {
                                }
                                i7 = 17;
                                if (xg3Var3.k4) {
                                }
                                z4 = z11 ? 1 : 0;
                                if (!xg3Var3.z3) {
                                }
                                if (!nd6.a0) {
                                }
                                brb.Y0.setAlpha((int) (xg3Var3.y3 * 255.0f));
                                jg0.s(xg3Var3.E3, xg3Var3.D3, brb.Y0);
                                brb.Y0.draw(canvas3);
                                float f3422 = xg3Var3.T3.e;
                                if (xg3Var3.u3) {
                                }
                                xg3Var = xg3Var3;
                                f10 = f16;
                                if (xg3Var.I3) {
                                }
                                if (xg3Var.S1 > 0) {
                                }
                                t1dVar = xg3Var.u0;
                                if (t1dVar != null) {
                                }
                                i15 = i13;
                                r12 = z11;
                                if (i15 != -1) {
                                }
                                z5 = xg3Var.c2;
                                imageReceiver = xg3Var.Z1;
                                if (z5) {
                                }
                                z6 = xg3Var.y;
                                pg3Var = xg3Var.v0;
                                if (z6) {
                                }
                                if (xg3Var.c2) {
                                }
                                if (imageReceiver.R0) {
                                }
                                if (xg3Var.j0 > 0.0f) {
                                }
                                xg3Var2 = xg3Var;
                                if (xg3Var2.D0 != 0.0f) {
                                }
                                if (xg3Var2.x1 != 0.0f) {
                                }
                                if (z2) {
                                }
                                if (xg3Var2.t2) {
                                }
                                f11 = 0.0f;
                                i10 = 1;
                                if (xg3Var2.u1 != f11) {
                                }
                                canvas2 = canvas;
                                if (z17) {
                                }
                                z7 = xg3Var2.z3;
                                if (!z7) {
                                }
                                float f3522 = xg3Var2.y3;
                                if (z7) {
                                }
                            }
                        } catch (Exception e5) {
                            e = e5;
                            f19 = L7;
                            rectF = rectF2;
                            wqbVar4 = wqbVar2;
                            rg3Var4 = rg3Var3;
                            ug3Var3 = ug3Var5;
                            i18 = alpha2;
                            f16 = 1.0f;
                            fd4.f(e);
                            this.f3.getPaint().setAlpha(i18);
                            canvas3.restore();
                            canvas3.save();
                            boolean z2322 = ug3Var3.m;
                            int i2922 = this.b3;
                            float f3222 = ug3Var3.l;
                            if (!z2322) {
                            }
                            if (!z10) {
                            }
                            A -= hm.L(Z() ? 10.0f : 11.0f);
                            canvas3.translate(this.e3, A);
                            staticLayout3 = this.g3;
                            if (staticLayout3 != null) {
                            }
                            canvas3.restore();
                            if (this.g3 != null) {
                            }
                            if (this.i3 != null) {
                            }
                            if (this.K0 != 0) {
                            }
                            float f33222 = 12.5f;
                            if (xg3Var3.l4) {
                            }
                            wqbVar3 = wqbVar4;
                            if (xg3Var3.c1) {
                            }
                            if (xg3Var3.k1 != 2) {
                            }
                            i7 = 17;
                            if (xg3Var3.k4) {
                            }
                            z4 = z11 ? 1 : 0;
                            if (!xg3Var3.z3) {
                            }
                            if (!nd6.a0) {
                            }
                            brb.Y0.setAlpha((int) (xg3Var3.y3 * 255.0f));
                            jg0.s(xg3Var3.E3, xg3Var3.D3, brb.Y0);
                            brb.Y0.draw(canvas3);
                            float f34222 = xg3Var3.T3.e;
                            if (xg3Var3.u3) {
                            }
                            xg3Var = xg3Var3;
                            f10 = f16;
                            if (xg3Var.I3) {
                            }
                            if (xg3Var.S1 > 0) {
                            }
                            t1dVar = xg3Var.u0;
                            if (t1dVar != null) {
                            }
                            i15 = i13;
                            r12 = z11;
                            if (i15 != -1) {
                            }
                            z5 = xg3Var.c2;
                            imageReceiver = xg3Var.Z1;
                            if (z5) {
                            }
                            z6 = xg3Var.y;
                            pg3Var = xg3Var.v0;
                            if (z6) {
                            }
                            if (xg3Var.c2) {
                            }
                            if (imageReceiver.R0) {
                            }
                            if (xg3Var.j0 > 0.0f) {
                            }
                            xg3Var2 = xg3Var;
                            if (xg3Var2.D0 != 0.0f) {
                            }
                            if (xg3Var2.x1 != 0.0f) {
                            }
                            if (z2) {
                            }
                            if (xg3Var2.t2) {
                            }
                            f11 = 0.0f;
                            i10 = 1;
                            if (xg3Var2.u1 != f11) {
                            }
                            canvas2 = canvas;
                            if (z17) {
                            }
                            z7 = xg3Var2.z3;
                            if (!z7) {
                            }
                            float f35222 = xg3Var2.y3;
                            if (z7) {
                            }
                        }
                    }
                    this.f3.getPaint().setAlpha(i18);
                    canvas3.restore();
                } else {
                    f19 = L7;
                    rectF = rectF2;
                    wqbVar4 = wqbVar2;
                    rg3Var4 = rg3Var3;
                    ug3Var3 = ug3Var5;
                    f16 = 1.0f;
                }
                canvas3.save();
                boolean z23222 = ug3Var3.m;
                int i29222 = this.b3;
                float f32222 = ug3Var3.l;
                A = !z23222 ? te4.A(f16, f32222, f19, i29222) : ow6.B(f16, f32222, f19, i29222);
                if (((!z10 && !rha.l1) || Z()) && U()) {
                    A -= hm.L(Z() ? 10.0f : 11.0f);
                }
                canvas3.translate(this.e3, A);
                staticLayout3 = this.g3;
                if (staticLayout3 != null && ug3Var3.l > 0.0f) {
                    int alpha32 = staticLayout3.getPaint().getAlpha();
                    this.g3.getPaint().setAlpha((int) (alpha32 * ug3Var3.l));
                    this.g3.draw(canvas3);
                    this.g3.getPaint().setAlpha(alpha32);
                }
                canvas3.restore();
                if (this.g3 != null && (((i17 = this.k2) >= 0 || (ug3Var3.l > 0.0f && (i17 = ug3Var3.n) >= 0)) && (t0 = brb.t0(i17)) != null)) {
                    canvas3.save();
                    t0.b(co2.p(brb.u0(brb.p9), (int) (Color.alpha(r4) * ug3Var3.l)));
                    boolean z242 = ug3Var3.m;
                    int i312 = this.b3;
                    float f362 = ug3Var3.l;
                    A2 = !z242 ? te4.A(f16, f362, f19, i312) : ow6.B(f16, f362, f19, i312);
                    if (((!z10 && !rha.l1) || Z()) && U()) {
                        A2 -= hm.L(Z() ? 10.0f : 11.0f);
                    }
                    if (i17 != 1 || i17 == 4) {
                        canvas3.translate(this.D4, A2 + (i17 == 1 ? hm.L(f16) : 0));
                    } else {
                        canvas3.translate(this.D4, ((hm.L(18.0f) - t0.getIntrinsicHeight()) / f13) + A2);
                    }
                    t0.draw(canvas3);
                    invalidate();
                    canvas3.restore();
                }
            } else {
                rectF = rectF2;
                wqbVar4 = wqbVar2;
                rg3Var4 = rg3Var3;
                ug3Var3 = ug3Var2;
                f16 = 1.0f;
            }
            if (this.i3 != null) {
                canvas3.save();
                if (this.c0 == null) {
                    this.c0 = new Paint(1);
                }
                bc1 bc1Var = this.d0;
                if (bc1Var == null) {
                    bc1Var = new bc1(this);
                    this.d0 = bc1Var;
                    z15 = false;
                    final boolean z25 = false ? 1 : 0;
                    bc1Var.h = new Runnable(this) { // from class: og3
                        public final /* synthetic */ xg3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = z25;
                            xg3 xg3Var4 = this.b;
                            switch (b3) {
                                case 0:
                                    tg3 tg3Var = xg3Var4.e0;
                                    if (tg3Var != null) {
                                        tg3Var.o(xg3Var4);
                                        break;
                                    }
                                    break;
                                default:
                                    tg3 tg3Var2 = xg3Var4.e0;
                                    if (tg3Var2 != null) {
                                        tg3Var2.v(xg3Var4);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    final byte b3 = 1;
                    Runnable runnable = new Runnable(this) { // from class: og3
                        public final /* synthetic */ xg3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            xg3 xg3Var4 = this.b;
                            switch (b32) {
                                case 0:
                                    tg3 tg3Var = xg3Var4.e0;
                                    if (tg3Var != null) {
                                        tg3Var.o(xg3Var4);
                                        break;
                                    }
                                    break;
                                default:
                                    tg3 tg3Var2 = xg3Var4.e0;
                                    if (tg3Var2 != null) {
                                        tg3Var2.v(xg3Var4);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    bc1Var.l = true;
                    bc1Var.j = runnable;
                } else {
                    z15 = false;
                }
                if (this.g0 && this.N4 != 0 && ((i16 = this.k1) == 0 || i16 == 7 || i16 == 8)) {
                    int p = co2.p(this.b0.getColor(), brb.h1() ? 36 : 26);
                    bc1Var.g.setColor(p);
                    hg0 hg0Var = bc1Var.e;
                    if (hg0Var != null) {
                        brb.F1(hg0Var, p, true);
                    }
                    bc1 bc1Var2 = this.d0;
                    bc1Var2.i = z15;
                    bc1Var2.c = z15 ? 1 : 0;
                    int i32 = this.N4;
                    if (i32 != 0 && i32 > 0) {
                        float f37 = this.b3;
                        if (((!z10 && !rha.l1) || Z()) && U()) {
                            f37 -= hm.L(Z() ? 10.0f : 11.0f);
                        }
                        RectF rectF3 = hm.P;
                        float primaryHorizontal = this.f3.getPrimaryHorizontal(z15 ? 1 : 0) + hm.L(f13) + this.c3;
                        float f38 = this.c3;
                        StaticLayout staticLayout8 = this.f3;
                        rectF3.set(primaryHorizontal, f37, (staticLayout8.getPrimaryHorizontal(Math.min(staticLayout8.getText().length(), this.N4)) + f38) - hm.L(3.0f), this.h3 - hm.L(4.0f));
                        rectF3.inset(-hm.L(8.0f), -hm.L(4.0f));
                        if (rectF3.right > rectF3.left) {
                            this.d0.a(rectF3);
                        }
                    }
                    float lineLeft = this.i3.getLineLeft(z15 ? 1 : 0);
                    RectF rectF4 = hm.P;
                    rectF4.set(this.d3 + lineLeft + hm.L(f13), hm.L(f13) + this.h3, this.i3.getLineWidth(z15 ? 1 : 0) + this.d3 + lineLeft + hm.L(12.0f), this.i3.getHeight() + this.h3);
                    rectF4.inset(-hm.L(8.0f), -hm.L(3.0f));
                    this.d0.a(rectF4);
                    bc1 bc1Var3 = this.d0;
                    bc1Var3.c(canvas3, bc1Var3.g);
                    hg0 hg0Var2 = bc1Var3.e;
                    if (hg0Var2 != null) {
                        hg0Var2.draw(canvas3);
                    }
                    brb.t1.setAlpha(op7.I1);
                    jg0.u(brb.t1, rectF4.right - hm.L(18.0f), bq1.z(rectF4.height(), brb.t1.getIntrinsicHeight(), f13, rectF4.top));
                    brb.t1.draw(canvas3);
                }
                canvas3.translate(this.d3, this.h3);
                ArrayList arrayList2 = this.m3;
                if (arrayList2.isEmpty()) {
                    b = 3;
                    isa.f(canvas3, this.i3);
                    StaticLayout staticLayout9 = this.i3;
                    hn.drawAnimatedEmojis(canvas3, staticLayout9, this.p3, -0.075f, null, 0.0f, 0.0f, 0.0f, 1.0f, S(3, staticLayout9.getPaint().getColor()));
                } else {
                    try {
                        canvas3.save();
                        isa.d(canvas3, arrayList2);
                        isa.f(canvas3, this.i3);
                        staticLayout2 = this.i3;
                        b = 3;
                    } catch (Exception e6) {
                        e = e6;
                        b = 3;
                    }
                    try {
                        hn.drawAnimatedEmojis(canvas3, staticLayout2, this.p3, -0.075f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, S(3, staticLayout2.getPaint().getColor()));
                        canvas3.restore();
                        for (int i33 = z15 ? 1 : 0; i33 < arrayList2.size(); i33++) {
                            isa isaVar2 = (isa) arrayList2.get(i33);
                            isaVar2.h(this.i3.getPaint().getColor());
                            isaVar2.draw(canvas3);
                        }
                    } catch (Exception e7) {
                        e = e7;
                        fd4.f(e);
                        canvas.restore();
                        z11 = z15;
                        if (this.K0 != 0) {
                        }
                        float f332222 = 12.5f;
                        if (xg3Var3.l4) {
                        }
                        wqbVar3 = wqbVar4;
                        if (xg3Var3.c1) {
                        }
                        if (xg3Var3.k1 != 2) {
                        }
                        i7 = 17;
                        if (xg3Var3.k4) {
                        }
                        z4 = z11 ? 1 : 0;
                        if (!xg3Var3.z3) {
                        }
                        if (!nd6.a0) {
                        }
                        brb.Y0.setAlpha((int) (xg3Var3.y3 * 255.0f));
                        jg0.s(xg3Var3.E3, xg3Var3.D3, brb.Y0);
                        brb.Y0.draw(canvas3);
                        float f342222 = xg3Var3.T3.e;
                        if (xg3Var3.u3) {
                        }
                        xg3Var = xg3Var3;
                        f10 = f16;
                        if (xg3Var.I3) {
                        }
                        if (xg3Var.S1 > 0) {
                        }
                        t1dVar = xg3Var.u0;
                        if (t1dVar != null) {
                        }
                        i15 = i13;
                        r12 = z11;
                        if (i15 != -1) {
                        }
                        z5 = xg3Var.c2;
                        imageReceiver = xg3Var.Z1;
                        if (z5) {
                        }
                        z6 = xg3Var.y;
                        pg3Var = xg3Var.v0;
                        if (z6) {
                        }
                        if (xg3Var.c2) {
                        }
                        if (imageReceiver.R0) {
                        }
                        if (xg3Var.j0 > 0.0f) {
                        }
                        xg3Var2 = xg3Var;
                        if (xg3Var2.D0 != 0.0f) {
                        }
                        if (xg3Var2.x1 != 0.0f) {
                        }
                        if (z2) {
                        }
                        if (xg3Var2.t2) {
                        }
                        f11 = 0.0f;
                        i10 = 1;
                        if (xg3Var2.u1 != f11) {
                        }
                        canvas2 = canvas;
                        if (z17) {
                        }
                        z7 = xg3Var2.z3;
                        if (!z7) {
                        }
                        float f352222 = xg3Var2.y3;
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
            if (this.K0 != 0) {
                int i34 = (this.T2 ? 1 : 0) + (this.R2 ? 2 : z11 ? 1 : 0) + (this.S2 ? 4 : z11 ? 1 : 0);
                int i35 = this.y4;
                if (i35 >= 0 && i35 != i34 && !this.A4) {
                    I(i35, i34);
                }
                boolean z26 = this.A4;
                if (z26) {
                    i34 = this.w4;
                }
                boolean z27 = (i34 & 1) != 0 ? true : z11 ? 1 : 0;
                boolean z28 = (i34 & 2) != 0 ? true : z11 ? 1 : 0;
                boolean z29 = (i34 & 4) != 0 ? true : z11 ? 1 : 0;
                if (z26) {
                    int i36 = this.x4;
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
                        K(canvas, z30, z31, z14, false, f16 - this.z4);
                        K(canvas, z27, z28, z13, false, this.z4);
                    } else {
                        K(canvas, z27, z28, z13, true, this.z4);
                    }
                    xg3Var3 = this;
                    canvas3 = canvas;
                } else {
                    i8 = 4;
                    canvas3 = canvas;
                    K(canvas3, z27, z28, z29, false, 1.0f);
                    xg3Var3 = this;
                }
                xg3Var3.y4 = (xg3Var3.T2 ? 1 : 0) + (xg3Var3.R2 ? 2 : z11 ? 1 : 0) + (xg3Var3.S2 ? i8 : z11 ? 1 : 0);
            } else {
                canvas3 = canvas;
                xg3Var3 = this;
                i8 = 4;
            }
            float f3322222 = 12.5f;
            if (xg3Var3.l4) {
                int L8 = hm.L((z10 || rha.l1) ? 12.5f : 15.5f);
                if (((!z10 && !rha.l1) || xg3Var3.Z()) && xg3Var3.U()) {
                    L8 -= hm.L(9.0f);
                }
                um umVar = xg3Var3.p4;
                if (umVar != null) {
                    umVar.setBounds(xg3Var3.y2 - hm.L(19.0f), hm.L(-1.0f) + L8, xg3Var3.y2 - hm.L(2.0f), hm.L(16.0f) + L8);
                    wqbVar3 = wqbVar4;
                    umVar.k(Integer.valueOf(brb.v0(brb.z9, wqbVar3)));
                    umVar.draw(canvas3);
                    boolean z32 = (!xg3Var3.c1 || xg3Var3.a1 || xg3Var3.R0) ? true : z11 ? 1 : 0;
                    if (xg3Var3.k1 != 2 || ((!z32 && xg3Var3.d1 <= 0.0f) || xg3Var3.k4 || !((b2 = xg3Var3.q4) == 0 || b2 == b))) {
                        i7 = 17;
                    } else {
                        float f39 = xg3Var3.d1;
                        if (z32) {
                            if (f39 != f16) {
                                float f40 = f39 + 0.10666667f;
                                xg3Var3.d1 = f40;
                                if (f40 > f16) {
                                    xg3Var3.d1 = f16;
                                } else {
                                    xg3Var3.invalidate();
                                }
                            }
                        } else if (f39 != 0.0f) {
                            float f41 = f39 - 0.10666667f;
                            xg3Var3.d1 = f41;
                            if (f41 < 0.0f) {
                                xg3Var3.d1 = 0.0f;
                            } else {
                                xg3Var3.invalidate();
                            }
                        }
                        float L9 = ((xg3Var3.m4 || xg3Var3.q4 == b) ? xg3Var3.J2 : xg3Var3.I2) - hm.L((z10 || rha.l1) ? 0.0f : f16);
                        float L10 = hm.L(rha.l1 ? 13.5f : 17.5f);
                        if (((!z10 && !rha.l1) || xg3Var3.Z()) && xg3Var3.U()) {
                            L10 -= hm.L(xg3Var3.Z() ? 8.0f : 9.0f);
                        }
                        jg0.u(brb.b1, L9, L10);
                        jg0.u(brb.c1, L9, L10);
                        i7 = 17;
                        is3.d(brb.d1, brb.b1.getBounds().exactCenterX() + hm.L(2.0f), brb.b1.getBounds().exactCenterY(), 17);
                        if (xg3Var3.d1 != f16) {
                            canvas3.save();
                            float f42 = xg3Var3.d1;
                            canvas3.scale(f42, f42, brb.b1.getBounds().centerX(), brb.b1.getBounds().centerY());
                            if (xg3Var3.R0) {
                                brb.d1.setAlpha((int) (xg3Var3.d1 * 255.0f));
                                brb.d1.draw(canvas3);
                                brb.d1.setAlpha(op7.d4);
                            } else if (xg3Var3.c1) {
                                brb.c1.setAlpha((int) (xg3Var3.d1 * 255.0f));
                                brb.c1.draw(canvas3);
                                brb.c1.setAlpha(op7.d4);
                            } else {
                                brb.b1.setAlpha((int) (xg3Var3.d1 * 255.0f));
                                brb.b1.draw(canvas3);
                                brb.b1.setAlpha(op7.d4);
                            }
                            canvas3.restore();
                        } else if (xg3Var3.R0) {
                            brb.d1.draw(canvas3);
                        } else if (xg3Var3.c1) {
                            brb.c1.draw(canvas3);
                        } else {
                            brb.b1.draw(canvas3);
                        }
                    }
                    if (xg3Var3.k4) {
                        float L11 = hm.L((z10 || rha.l1) ? 13.5f : 16.5f);
                        if (((!z10 && !rha.l1) || xg3Var3.Z()) && xg3Var3.U()) {
                            L11 -= hm.L(9.0f);
                        }
                        jg0.u(brb.e1, xg3Var3.I2 - hm.L(f16), L11);
                        jg0.u(brb.i1, xg3Var3.I2 - hm.L(f16), L11);
                        brb.e1.draw(canvas3);
                        brb.i1.draw(canvas3);
                        tbVar2 = tbVar;
                    } else if (xg3Var3.m4) {
                        int L12 = hm.L((z10 || rha.l1) ? 12.5f : 15.5f);
                        if (((!z10 && !rha.l1) || xg3Var3.Z()) && xg3Var3.U()) {
                            L12 -= hm.L(9.0f);
                        }
                        um umVar2 = xg3Var3.o4;
                        if (umVar2 != null) {
                            tbVar2 = tbVar;
                            tbVar2.setTranslationX((f24 + xg3Var3.I2) - hm.L(2.0f));
                            tbVar2.setTranslationY((f9 + L12) - hm.L(4.0f));
                            if (xg3Var3.j0 > 0.0f) {
                                umVar2.setBounds(xg3Var3.I2 - hm.L(2.0f), L12 - hm.L(4.0f), hm.L(20.0f) + xg3Var3.I2, hm.L(22.0f) + (L12 - hm.L(4.0f)));
                                umVar2.draw(canvas3);
                                z12 = z11 ? 1 : 0;
                            } else {
                                z12 = true;
                            }
                            umVar2.k(Integer.valueOf(brb.v0(brb.z9, wqbVar3)));
                        } else {
                            tbVar2 = tbVar;
                            Drawable drawable2 = nn8.d().e;
                            int L13 = xg3Var3.I2 - hm.L(f16);
                            if (!z10 && !rha.l1) {
                                f3322222 = 15.5f;
                            }
                            jg0.s(L13, hm.L(f3322222), drawable2);
                            drawable2.draw(canvas3);
                            z12 = z11 ? 1 : 0;
                        }
                        z4 = z12;
                        if (!xg3Var3.z3 || xg3Var3.y3 != 0.0f) {
                            if (!nd6.a0) {
                                Paint paintReorderGradient = xg3Var3.getPaintReorderGradient();
                                paintReorderGradient.setAlpha((int) (xg3Var3.y3 * 255.0f));
                                canvas3.save();
                                canvas3.translate(xg3Var3.E3 - hm.L(f15), xg3Var3.D3);
                                float f43 = f15;
                                canvas.drawRect(0.0f, 0.0f, mk9.f(f43, xg3Var3.E3, xg3Var3.getMeasuredWidth()), hm.L(f43), paintReorderGradient);
                                canvas3 = canvas;
                                canvas3.restore();
                            }
                            brb.Y0.setAlpha((int) (xg3Var3.y3 * 255.0f));
                            jg0.s(xg3Var3.E3, xg3Var3.D3, brb.Y0);
                            brb.Y0.draw(canvas3);
                        }
                        float f3422222 = xg3Var3.T3.e;
                        if (xg3Var3.u3) {
                            RectF rectF5 = rectF;
                            if (((xg3Var3.H3 || xg3Var3.c4) && xg3Var3.M3) || xg3Var3.W3 != f16 || xg3Var3.d4 || xg3Var3.X3 != f16 || xg3Var3.e4 || f3422222 > 0.0f) {
                                boolean V = xg3Var3.V();
                                canvas3 = canvas;
                                f10 = f16;
                                L(canvas3, V, xg3Var3.N3, xg3Var3.O3, xg3Var3.R3, 1.0f, false);
                                xg3Var = this;
                                if (xg3Var.c4) {
                                    brb.v0.setAlpha((int) ((f10 - xg3Var.y3) * 255.0f));
                                    if (xg3Var.j4 != null) {
                                        rectF5.set(xg3Var.f4, xg3Var.N3, hm.L(12.666f) + r1 + xg3Var.i4, hm.L(20.666f) + xg3Var.N3);
                                        canvas3.drawRoundRect(rectF5, rectF5.height() / 2.0f, rectF5.height() / 2.0f, (!V || xg3Var.l1 == 0) ? brb.v0 : brb.x0);
                                        brb.L0.setAlpha((int) ((f10 - xg3Var.y3) * 255.0f));
                                        canvas3.save();
                                        canvas3.translate(hm.L(6.333f) + xg3Var.f4, hm.L(4.0f) + xg3Var.N3);
                                        xg3Var.j4.draw(canvas3);
                                        canvas3.restore();
                                    } else {
                                        Drawable drawable3 = brb.m1;
                                        drawable3.setAlpha((int) ((f10 - xg3Var.y3) * 255.0f));
                                        is3.d(drawable3, hm.L(10.333f) + xg3Var.f4, hm.L(10.333f) + xg3Var.N3, i7);
                                        drawable3.draw(canvas3);
                                    }
                                }
                                if (xg3Var.d4 || xg3Var.X3 != f10) {
                                    f17 = 10.333f;
                                    rectF5.set(xg3Var.g4, xg3Var.N3, hm.L(20.666f) + r1, hm.L(20.666f) + xg3Var.N3);
                                    float f44 = xg3Var.X3;
                                    if (f44 == f10) {
                                        f44 = f10;
                                    } else if (!xg3Var.d4) {
                                        f44 = f10 - f44;
                                    }
                                    Drawable drawable4 = V ? brb.q1 : brb.n1;
                                    drawable4.setAlpha((int) ((f10 - xg3Var.y3) * 255.0f));
                                    is3.d(drawable4, hm.L(10.333f) + r1, hm.L(10.333f) + xg3Var.N3, i7);
                                    is3.b(canvas3, drawable4, f44);
                                } else {
                                    f17 = 10.333f;
                                }
                                if ((xg3Var.e4 || f3422222 > 0.0f) && f3422222 != 0.0f) {
                                    rectF5.set(xg3Var.h4, xg3Var.N3, hm.L(20.666f) + r1, hm.L(20.666f) + xg3Var.N3);
                                    Drawable drawable5 = V ? brb.r1 : brb.o1;
                                    drawable5.setAlpha((int) ((f10 - xg3Var.y3) * 255.0f));
                                    is3.d(drawable5, hm.L(f17) + r1, hm.L(f17) + xg3Var.N3, i7);
                                    is3.b(canvas3, drawable5, f3422222);
                                }
                                if (xg3Var.I3) {
                                    if (xg3Var.K3 == null) {
                                        xg3Var.K3 = (LayerDrawable) xg3Var.getContext().getDrawable(R.drawable.dialog_gram_transfer).mutate();
                                    }
                                    int v012 = brb.v0(xg3Var.V() ? brb.V8 : brb.U8, wqbVar3);
                                    if (xg3Var.L3 != v012) {
                                        Drawable drawable6 = xg3Var.K3.getDrawable(z11 ? 1 : 0);
                                        xg3Var.L3 = v012;
                                        drawable6.setColorFilter(new PorterDuffColorFilter(v012, PorterDuff.Mode.SRC_IN));
                                    }
                                    int L14 = ((hm.L(20.666f) - hm.L(28.0f)) / 2) + xg3Var.N3;
                                    LayerDrawable layerDrawable = xg3Var.K3;
                                    int i37 = xg3Var.J3;
                                    layerDrawable.setBounds(i37, L14, hm.L(28.0f) + i37, hm.L(28.0f) + L14);
                                    xg3Var.K3.setAlpha((int) ((f10 - xg3Var.y3) * 255.0f));
                                    xg3Var.K3.draw(canvas3);
                                }
                                if (xg3Var.S1 > 0) {
                                    float f45 = ug3Var3.l;
                                    if (f45 != f10) {
                                        if (f45 > 0.0f) {
                                            canvas.saveLayerAlpha(0.0f, 0.0f, xg3Var.getWidth(), xg3Var.getHeight(), (int) ((f10 - f45) * 255.0f), 31);
                                            canvas3 = canvas;
                                            if (ug3Var3.m) {
                                                L = -hm.L(14.0f);
                                                f18 = ug3Var3.l;
                                            } else {
                                                L = hm.L(14.0f);
                                                f18 = ug3Var3.l;
                                            }
                                            canvas3.translate(0.0f, L * f18);
                                        }
                                        for (int i38 = z11 ? 1 : 0; i38 < xg3Var.S1; i38++) {
                                            if (xg3Var.V1[i38]) {
                                                if (xg3Var.U1 == null) {
                                                    Paint paint3 = new Paint(1);
                                                    xg3Var.U1 = paint3;
                                                    paint3.setShadowLayer(hm.L(1.34f), 0.0f, hm.L(0.34f), 402653184);
                                                    xg3Var.U1.setColor(z11 ? 1 : 0);
                                                }
                                                RectF rectF6 = hm.P;
                                                ImageReceiver[] imageReceiverArr = xg3Var.W1;
                                                ImageReceiver imageReceiver2 = imageReceiverArr[i38];
                                                rectF6.set(imageReceiver2.L0, imageReceiver2.M0, imageReceiver2.w(), imageReceiverArr[i38].x());
                                                imageReceiverArr[i38].g(canvas3);
                                                if (xg3Var.Y1[i38]) {
                                                    Path path = xg3Var.w0;
                                                    if (path == null) {
                                                        xg3Var.w0 = new Path();
                                                    } else {
                                                        path.rewind();
                                                    }
                                                    Path path2 = xg3Var.w0;
                                                    int[] iArr = imageReceiverArr[i38].X0;
                                                    path2.addRoundRect(rectF6, iArr[z11 ? 1 : 0], iArr[1], Path.Direction.CW);
                                                    canvas3.save();
                                                    canvas3.clipPath(xg3Var.w0);
                                                    isa isaVar3 = xg3Var.x0;
                                                    if (isaVar3 == null) {
                                                        isaVar3 = new isa();
                                                        xg3Var.x0 = isaVar3;
                                                    }
                                                    isaVar3.h(co2.p(-1, 82));
                                                    isa isaVar4 = xg3Var.x0;
                                                    ImageReceiver imageReceiver3 = imageReceiverArr[i38];
                                                    isaVar4.setBounds((int) imageReceiver3.L0, (int) imageReceiver3.M0, (int) imageReceiver3.w(), (int) imageReceiverArr[i38].x());
                                                    xg3Var.x0.draw(canvas3);
                                                    xg3Var.invalidate();
                                                    canvas3.restore();
                                                }
                                                if (xg3Var.X1[i38]) {
                                                    jg0.s((int) (imageReceiverArr[i38].r() - (brb.T0.getIntrinsicWidth() / 2)), (int) (imageReceiverArr[i38].s() - (brb.T0.getIntrinsicHeight() / 2)), brb.T0);
                                                    brb.T0.draw(canvas3);
                                                }
                                            }
                                        }
                                        if (ug3Var3.l > 0.0f) {
                                            canvas3.restore();
                                        }
                                    }
                                }
                                t1dVar = xg3Var.u0;
                                if (t1dVar != null && !t1dVar.D()) {
                                    canvas3.save();
                                    canvas3.translate(xg3Var.Z2, (xg3Var.getMeasuredHeight() - hm.L(21.66f)) - (xg3Var.t2 ? 1 : 0));
                                    xg3Var.u0.l(canvas3, xg3Var.a3 - xg3Var.Z2);
                                    canvas3.restore();
                                }
                                i15 = i13;
                                r12 = z11;
                                if (i15 != -1) {
                                    canvas3.restoreToCount(i15);
                                    r12 = z11;
                                }
                            } else {
                                if (xg3Var3.F1) {
                                    canvas3.save();
                                    float a = xg3Var3.G1.a(0.05f);
                                    RectF rectF7 = xg3Var3.I1;
                                    canvas3.scale(a, a, rectF7.centerX(), rectF7.centerY());
                                    xg3Var3.H1.setColor(brb.v0(brb.Fi, wqbVar3));
                                    canvas3.drawRoundRect(rectF7, rectF7.height() / 2.0f, rectF7.height() / 2.0f, xg3Var3.H1);
                                    qnb qnbVar = xg3Var3.J1;
                                    if (qnbVar != null) {
                                        qnbVar.c(rectF7.left + hm.L(13.0f), rectF7.centerY(), 1.0f, brb.v0(brb.Ji, wqbVar3), canvas);
                                    }
                                    canvas.restore();
                                }
                                canvas3 = canvas;
                            }
                        } else {
                            brb.X0.setAlpha((int) ((f16 - xg3Var3.y3) * 255.0f));
                            RectF rectF8 = rectF;
                            rectF8.set(xg3Var3.w3, xg3Var3.v3, hm.L(20.666f) + r0, hm.L(20.666f) + xg3Var3.v3);
                            float f46 = hm.p * 10.5f;
                            canvas3.drawRoundRect(rectF8, f46, f46, brb.w0);
                            jg0.s(hm.L(4.5f) + xg3Var3.w3, hm.L(5.0f) + xg3Var3.v3, brb.X0);
                            brb.X0.draw(canvas3);
                        }
                        xg3Var = xg3Var3;
                        f10 = f16;
                        if (xg3Var.I3) {
                        }
                        if (xg3Var.S1 > 0) {
                        }
                        t1dVar = xg3Var.u0;
                        if (t1dVar != null) {
                            canvas3.save();
                            canvas3.translate(xg3Var.Z2, (xg3Var.getMeasuredHeight() - hm.L(21.66f)) - (xg3Var.t2 ? 1 : 0));
                            xg3Var.u0.l(canvas3, xg3Var.a3 - xg3Var.Z2);
                            canvas3.restore();
                        }
                        i15 = i13;
                        r12 = z11;
                        if (i15 != -1) {
                        }
                    } else {
                        tbVar2 = tbVar;
                        if (xg3Var3.q4 != 0) {
                            int L15 = hm.L((z10 || rha.l1) ? 12.0f : 15.0f);
                            if (((!z10 && !rha.l1) || xg3Var3.Z()) && xg3Var3.U()) {
                                L15 -= hm.L(9.0f);
                            }
                            byte b4 = xg3Var3.q4;
                            rw9 rw9Var = b4 != 1 ? b4 != b ? brb.g1 : brb.h1 : brb.f1;
                            jg0.s(xg3Var3.I2, L15, rw9Var);
                            rw9Var.draw(canvas3);
                        }
                    }
                    z4 = z11 ? 1 : 0;
                    if (!xg3Var3.z3) {
                    }
                    if (!nd6.a0) {
                    }
                    brb.Y0.setAlpha((int) (xg3Var3.y3 * 255.0f));
                    jg0.s(xg3Var3.E3, xg3Var3.D3, brb.Y0);
                    brb.Y0.draw(canvas3);
                    float f34222222 = xg3Var3.T3.e;
                    if (xg3Var3.u3) {
                    }
                    xg3Var = xg3Var3;
                    f10 = f16;
                    if (xg3Var.I3) {
                    }
                    if (xg3Var.S1 > 0) {
                    }
                    t1dVar = xg3Var.u0;
                    if (t1dVar != null) {
                    }
                    i15 = i13;
                    r12 = z11;
                    if (i15 != -1) {
                    }
                }
            }
            wqbVar3 = wqbVar4;
            if (xg3Var3.c1) {
            }
            if (xg3Var3.k1 != 2) {
            }
            i7 = 17;
            if (xg3Var3.k4) {
            }
            z4 = z11 ? 1 : 0;
            if (!xg3Var3.z3) {
            }
            if (!nd6.a0) {
            }
            brb.Y0.setAlpha((int) (xg3Var3.y3 * 255.0f));
            jg0.s(xg3Var3.E3, xg3Var3.D3, brb.Y0);
            brb.Y0.draw(canvas3);
            float f342222222 = xg3Var3.T3.e;
            if (xg3Var3.u3) {
            }
            xg3Var = xg3Var3;
            f10 = f16;
            if (xg3Var.I3) {
            }
            if (xg3Var.S1 > 0) {
            }
            t1dVar = xg3Var.u0;
            if (t1dVar != null) {
            }
            i15 = i13;
            r12 = z11;
            if (i15 != -1) {
            }
        } else {
            xg3Var = this;
            i7 = 17;
            wqbVar3 = wqbVar2;
            rg3Var4 = rg3Var3;
            tbVar2 = tbVar;
            r12 = 0;
            f10 = 1.0f;
            i8 = 4;
            z4 = false;
            i9 = 0;
        }
        z5 = xg3Var.c2;
        imageReceiver = xg3Var.Z1;
        if (z5) {
            canvas3.save();
            float interpolation2 = rg3Var4.getInterpolation(xg3Var.d2 / 170.0f) + f10;
            canvas3.scale(interpolation2, interpolation2, imageReceiver.r(), imageReceiver.s());
        }
        z6 = xg3Var.y;
        pg3Var = xg3Var.v0;
        if (z6 && (!xg3Var.Q || (tL_forumTopic2 = xg3Var.O) == null || tL_forumTopic2.id != 1 || (u09Var = xg3Var.f2) == null || !u09Var.X || u09Var.Y)) {
            if (!xg3Var.E) {
                na8 na8Var = xg3Var.a2;
                if (na8Var == null) {
                    na8Var = new na8();
                    xg3Var.a2 = na8Var;
                }
                na8Var.a((int) pg3Var.F.centerX(), (int) pg3Var.F.centerY(), (int) (pg3Var.F.width() / 2.0f));
                canvas3.save();
                canvas3.clipPath(xg3Var.a2);
                imageReceiver.k0(pg3Var.F);
                imageReceiver.g(canvas3);
                canvas3.restore();
            } else if (xg3Var.F) {
                is3.f(imageReceiver, hm.N(f10) + pg3Var.F.centerX(), pg3Var.F.centerY(), hm.L(48.0f), hm.L(48.0f));
                is3.a(canvas3, brb.R0, imageReceiver.r(), imageReceiver.s(), hm.L(48.0f));
                imageReceiver.g(canvas3);
            } else {
                boolean z33 = xg3Var.G;
                pg3Var.r = (z33 || xg3Var.K0 != 0) ? true : r12;
                int i39 = pg3Var.z;
                if (z33) {
                    pg3Var.z = 1;
                }
                q9b.h(xg3Var.I0, canvas3, imageReceiver, pg3Var);
                if (pg3Var.w) {
                    xg3Var.F();
                }
                pg3Var.z = i39;
            }
            if (!xg3Var.P0 && ((((chat = xg3Var.h2) != null && chat.linked_community_id != 0) || ((user = xg3Var.g2) != null && user.linked_community_id != 0)) && !xg3Var.F && xg3Var.O0 && !xg3Var.W())) {
                float centerX2 = pg3Var.F.centerX() + hm.L(20.33f);
                float centerY2 = pg3Var.F.centerY() + hm.L(19.0f);
                tl0Var = xg3Var.E0;
                if (tl0Var == null) {
                    tl0Var = new tl0();
                    xg3Var.E0 = tl0Var;
                }
                is3.d(tl0Var, centerX2, centerY2, i7);
                canvas3.drawCircle(xg3Var.E0.getBounds().exactCenterX(), xg3Var.E0.getBounds().exactCenterY(), hm.L(8.0f), brb.l0(brb.v0(brb.d6, wqbVar3)));
                xg3Var.E0.draw(canvas3);
            }
        }
        if (xg3Var.c2) {
            canvas3.restore();
        }
        if (imageReceiver.R0 && J(canvas)) {
            i9 = 1;
        }
        if (xg3Var.j0 > 0.0f || xg3Var.K0 != 0) {
            xg3Var2 = xg3Var;
        } else {
            boolean V2 = xg3Var.V();
            RectF rectF9 = pg3Var.F;
            int width = (int) (((rectF9.width() + rectF9.left) - xg3Var.P3) - hm.L(5.0f));
            RectF rectF10 = pg3Var.F;
            L(canvas3, V2, (int) ((pg3Var.F.height() + imageReceiver.M0) - hm.L(22.0f)), width, (int) (((rectF10.width() + rectF10.left) - xg3Var.Q3) - hm.L(5.0f)), xg3Var.j0, true);
            xg3Var2 = this;
        }
        if (xg3Var2.D0 != 0.0f) {
            canvas3.restore();
        }
        if (xg3Var2.x1 != 0.0f) {
            canvas3.restore();
        }
        if (z2 && ((xg3Var2.K0 != 0 || (xg3Var2.Q && (tL_forumTopic = xg3Var2.O) != null && tL_forumTopic.id == 1)) && xg3Var2.x1 == 0.0f && xg3Var2.f2 != null)) {
            canvas3.save();
            canvas3.translate(0.0f, (-xg3Var2.F3) - (xg3Var2.n * xg3Var2.j0));
            canvas3.clipRect(0.0f, (f10 - xg3Var2.f2.J) * xg3Var2.getMeasuredHeight(), xg3Var2.getMeasuredWidth(), xg3Var2.getMeasuredHeight());
            xg3Var2.f2.c(canvas3, r12);
            canvas3.restore();
        }
        if (xg3Var2.t2) {
            int L16 = (xg3Var2.u2 || (xg3Var2.K0 != 0 && xg3Var2.n1)) ? r12 : hm.L(xg3Var2.J);
            if (xg3Var2.j0 != f10) {
                int alpha4 = brb.j0.getAlpha();
                float f47 = xg3Var2.j0;
                if (f47 != 0.0f) {
                    brb.j0.setAlpha((int) ((f10 - f47) * alpha4));
                }
                i10 = 1;
                float measuredHeight = (xg3Var2.getMeasuredHeight() - 1) - (xg3Var2.n * xg3Var2.j0);
                if (nd6.a0) {
                    canvas.drawLine(0.0f, measuredHeight, xg3Var2.getMeasuredWidth() - L16, measuredHeight, brb.j0);
                } else {
                    canvas.drawLine(L16, measuredHeight, xg3Var2.getMeasuredWidth(), measuredHeight, brb.j0);
                }
                f11 = 0.0f;
                if (xg3Var2.j0 != 0.0f) {
                    brb.j0.setAlpha(alpha4);
                }
                if (xg3Var2.u1 != f11) {
                    if (Build.VERSION.SDK_INT != 24) {
                        canvas.restore();
                    } else {
                        brb.u0.setColor(brb.v0(brb.d6, wqbVar3));
                        canvas.drawRect(0.0f, 0.0f, xg3Var2.getMeasuredWidth(), xg3Var2.v1 * xg3Var2.u1, brb.u0);
                        canvas.drawRect(0.0f, xg3Var2.getMeasuredHeight() - ((int) (xg3Var2.w1 * xg3Var2.u1)), xg3Var2.getMeasuredWidth(), xg3Var2.getMeasuredHeight(), brb.u0);
                        canvas2 = canvas;
                        if (z17) {
                            float f48 = f10 - f20;
                            int measuredHeight2 = (int) (xg3Var2.getMeasuredHeight() * f48);
                            int u0 = brb.u0(brb.d6);
                            GradientDrawable gradientDrawable = xg3Var2.P4;
                            if (gradientDrawable == null) {
                                gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, null);
                                xg3Var2.P4 = gradientDrawable;
                            }
                            if (xg3Var2.Q4 != u0) {
                                xg3Var2.Q4 = u0;
                                gradientDrawable.setColors(new int[]{u0, 16777215 & u0});
                            }
                            float a2 = owe.a((f48 - 0.05f) * 10.0f, 0.0f, f10);
                            xg3Var2.P4.setBounds(r12, measuredHeight2, xg3Var2.getMeasuredWidth(), hm.L(6.0f) + measuredHeight2);
                            xg3Var2.P4.setAlpha((int) (a2 * 255.0f));
                            xg3Var2.P4.draw(canvas2);
                            canvas2.restore();
                        }
                        z7 = xg3Var2.z3;
                        if (!z7 || xg3Var2.y3 != 0.0f) {
                            float f3522222 = xg3Var2.y3;
                            if (z7) {
                                f12 = 0.0f;
                                if (f3522222 > 0.0f) {
                                    float f49 = f3522222 - 0.09411765f;
                                    xg3Var2.y3 = f49;
                                    if (f49 < 0.0f) {
                                        xg3Var2.y3 = 0.0f;
                                    }
                                    i9 = i10;
                                }
                                z8 = xg3Var2.n1;
                                float f50 = xg3Var2.E1;
                                if (!z8) {
                                    if (f50 > f12) {
                                        float f51 = f50 - 0.069565214f;
                                        xg3Var2.E1 = f51;
                                        if (f51 < f12) {
                                            xg3Var2.E1 = f12;
                                            f51 = 0.0f;
                                        }
                                        rc0 rc0Var = xg3Var2.b2;
                                        if (rc0Var.n == 2) {
                                            rc0Var.o = r53.h.getInterpolation(f51);
                                        }
                                        i9 = i10;
                                    }
                                    if (xg3Var2.c2) {
                                        float f52 = xg3Var2.d2 + 16.0f;
                                        xg3Var2.d2 = f52;
                                        if (f52 >= 170.0f) {
                                            xg3Var2.d2 = 170.0f;
                                            xg3Var2.c2 = r12;
                                        }
                                        i9 = i10;
                                    }
                                    z9 = xg3Var2.B1;
                                    float f53 = xg3Var2.D1;
                                    if (z9) {
                                        if (f53 == 1.0f) {
                                            xg3Var2.D1 = 0.0f;
                                            i9 = i10;
                                        }
                                        float f54 = xg3Var2.C1;
                                        if (f54 > 0.0f) {
                                            float f55 = f54 - 0.053333335f;
                                            xg3Var2.C1 = f55;
                                            if (f55 < 0.0f) {
                                                xg3Var2.C1 = 0.0f;
                                            }
                                        }
                                        i10 = i9;
                                    } else {
                                        if (f53 < 1.0f) {
                                            float f56 = f53 + 0.09411765f;
                                            xg3Var2.D1 = f56;
                                            if (f56 > 1.0f) {
                                                xg3Var2.D1 = 1.0f;
                                                i9 = i10;
                                            }
                                        }
                                        float f57 = xg3Var2.C1;
                                        if (f57 < 1.0f) {
                                            float f58 = f57 + 0.053333335f;
                                            xg3Var2.C1 = f58;
                                            if (f58 > 1.0f) {
                                                xg3Var2.C1 = 1.0f;
                                            }
                                        }
                                        i10 = i9;
                                    }
                                    tbVar2.setVisibility(!z4 ? r12 : i8);
                                    if (i10 == 0) {
                                        xg3Var2.invalidate();
                                        return;
                                    }
                                    return;
                                }
                                if (f50 < 1.0f) {
                                    float f59 = f50 + 0.069565214f;
                                    xg3Var2.E1 = f59;
                                    if (f59 > 1.0f) {
                                        xg3Var2.E1 = 1.0f;
                                        f59 = 1.0f;
                                    }
                                    rc0 rc0Var2 = xg3Var2.b2;
                                    if (rc0Var2.n == 2) {
                                        rc0Var2.o = r53.h.getInterpolation(f59);
                                    }
                                    i9 = i10;
                                }
                                if (xg3Var2.c2) {
                                }
                                z9 = xg3Var2.B1;
                                float f532 = xg3Var2.D1;
                                if (z9) {
                                }
                                tbVar2.setVisibility(!z4 ? r12 : i8);
                                if (i10 == 0) {
                                }
                            } else if (f3522222 < 1.0f) {
                                float f60 = f3522222 + 0.09411765f;
                                xg3Var2.y3 = f60;
                                if (f60 > 1.0f) {
                                    xg3Var2.y3 = 1.0f;
                                }
                                i9 = i10;
                            }
                        }
                        f12 = 0.0f;
                        z8 = xg3Var2.n1;
                        float f502 = xg3Var2.E1;
                        if (!z8) {
                        }
                    }
                }
                canvas2 = canvas;
                if (z17) {
                }
                z7 = xg3Var2.z3;
                if (!z7) {
                }
                float f35222222 = xg3Var2.y3;
                if (z7) {
                }
            }
        }
        f11 = 0.0f;
        i10 = 1;
        if (xg3Var2.u1 != f11) {
        }
        canvas2 = canvas;
        if (z17) {
        }
        z7 = xg3Var2.z3;
        if (!z7) {
        }
        float f352222222 = xg3Var2.y3;
        if (z7) {
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        u09 u09Var;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (Y() && (u09Var = this.f2) != null && rha.m1 && u09Var.J == 0.0f) {
            accessibilityNodeInfo.setVisibleToUser(false);
        } else {
            accessibilityNodeInfo.addAction(16);
            accessibilityNodeInfo.addAction(32);
            if (!Y() && this.E4 != null) {
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_chat_preview, nd6.M0(2131754936, null)));
            }
        }
        za zaVar = this.r2;
        if (zaVar == null || !zaVar.a.q) {
            return;
        }
        accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(true);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.j0 != 0.0f || this.Q || this.G || !this.v0.a(this, motionEvent)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int L;
        int i5;
        if (this.I0 == 0 && this.H0 == null) {
            return;
        }
        tb tbVar = this.n4;
        if (tbVar != null) {
            tbVar.layout(0, 0, hm.L(22.0f), hm.L(22.0f));
        }
        if (this.r2 != null) {
            byte b = this.J;
            boolean z2 = this.s2;
            int L2 = hm.L(b - ((z2 || rha.l1) ? (byte) 29 : (byte) 27));
            if (this.l0) {
                i5 = hm.L(8.0f);
                L = (getMeasuredHeight() - this.r2.getMeasuredHeight()) >> 1;
            } else {
                if (nd6.a0) {
                    L2 = (i3 - i) - L2;
                }
                int i6 = L2;
                L = hm.L(this.V + ((z2 || rha.l1) ? 6 : 0));
                i5 = i6;
            }
            za zaVar = this.r2;
            zaVar.layout(i5, L, zaVar.getMeasuredWidth() + i5, this.r2.getMeasuredHeight() + L);
        }
        int measuredWidth = (getMeasuredWidth() + getMeasuredHeight()) << 16;
        if (measuredWidth != this.L4 || this.B0) {
            this.B0 = false;
            this.L4 = measuredWidth;
            try {
                z();
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        tb tbVar = this.n4;
        if (tbVar != null) {
            tbVar.measure(View.MeasureSpec.makeMeasureSpec(hm.L(22.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(22.0f), TLObject.FLAG_30));
        }
        za zaVar = this.r2;
        if (zaVar != null) {
            zaVar.measure(View.MeasureSpec.makeMeasureSpec(hm.L(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(24.0f), TLObject.FLAG_30));
        }
        if (this.Q) {
            int size = View.MeasureSpec.getSize(i);
            boolean z = this.s2;
            setMeasuredDimension(size, hm.L(((z || rha.l1) ? this.L : this.K) + ((!U() || ((z || rha.l1) && !Z())) ? (byte) 0 : Z() ? this.N : this.M)) + (this.t2 ? 1 : 0));
            this.R = false;
            if (this.Q && !U()) {
                z();
                if (this.S) {
                    this.R = true;
                    z();
                }
            }
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), H());
        this.v1 = 0;
        this.w1 = getMeasuredHeight();
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        s67 captionMessage;
        TLRPC.User Y1;
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        StringBuilder sb = new StringBuilder();
        String str = this.M0;
        if (str != null) {
            sb.append(str);
            sb.append(". ");
        } else if (this.K0 == 1) {
            sb.append(nd6.M0(2131754097, null));
            sb.append(". ");
        } else {
            if (this.i2 != null) {
                sb.append(nd6.M0(2131754772, null));
                sb.append(". ");
            }
            if (!this.Q || this.O == null) {
                TLRPC.User user = this.g2;
                if (user != null) {
                    if (nec.B(user)) {
                        sb.append(nd6.M0(2131745961, null));
                    } else if (nec.u(this.g2)) {
                        sb.append(nd6.M0(2131754213, null));
                    } else {
                        if (this.g2.bot) {
                            sb.append(nd6.M0(2131753117, null));
                            sb.append(". ");
                        }
                        TLRPC.User user2 = this.g2;
                        if (user2.self) {
                            sb.append(nd6.M0(2131745597, null));
                        } else {
                            sb.append(rw2.m(0, user2.first_name, user2.last_name));
                        }
                    }
                    sb.append(". ");
                } else {
                    TLRPC.Chat chat = this.h2;
                    if (chat != null) {
                        if (chat.broadcast) {
                            sb.append(nd6.M0(2131754900, null));
                        } else {
                            sb.append(nd6.M0(2131754872, null));
                        }
                        sb.append(". ");
                        sb.append(this.h2.title);
                        sb.append(". ");
                    }
                }
            } else {
                sb.append(nd6.M0(2131754741, null));
                sb.append(". ");
                sb.append(this.O.title);
                sb.append(". ");
            }
        }
        if (this.k4) {
            sb.append(nd6.M0(2131754734, null));
            sb.append(". ");
        }
        if (this.a1) {
            sb.append(nd6.M0(2131754824, null));
            sb.append(". ");
        }
        if (a0()) {
            sb.append(nd6.M0(2131754736, null));
            sb.append(". ");
        }
        int i = this.T0;
        if (i > 0) {
            sb.append(nd6.G(i, "NewMessages", new Object[0]));
            sb.append(". ");
        }
        int i2 = this.V0;
        if (i2 > 0) {
            sb.append(nd6.G(i2, "AccDescrMentionCount", new Object[0]));
            sb.append(". ");
        }
        if (this.W0 > 0) {
            sb.append(nd6.M0(2131754836, null));
            sb.append(". ");
        }
        s67 s67Var = this.g1;
        if (s67Var == null || this.K0 != 0) {
            accessibilityEvent.setContentDescription(sb);
            setContentDescription(sb);
            return;
        }
        int i3 = this.S0;
        if (i3 == 0) {
            i3 = s67Var.k.date;
        }
        String s = nd6.s(i3, true);
        if (this.g1.N3()) {
            sb.append(nd6.a0("AccDescrSentDate", null, 2131754760, s));
        } else {
            sb.append(nd6.a0("AccDescrReceivedDate", null, 2131754784, s));
        }
        sb.append(". ");
        if (this.h2 != null && !this.g1.N3() && this.g1.p3() && this.g1.k.action == null && (Y1 = ye7.t1(this.G0).Y1(Long.valueOf(this.g1.k.from_id.user_id))) != null) {
            sb.append(rw2.m(0, Y1.first_name, Y1.last_name));
            sb.append(". ");
        }
        if (this.i2 == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.g1.v);
            if (!this.g1.F3() && (captionMessage = getCaptionMessage()) != null && !TextUtils.isEmpty(captionMessage.z)) {
                if (sb2.length() > 0) {
                    sb2.append(". ");
                }
                sb2.append(captionMessage.z);
            }
            StaticLayout staticLayout = this.f3;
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
        if (this.j0 != 0.0f || this.Q || this.G || !this.v0.a(this, motionEvent)) {
            tg3 tg3Var = this.e0;
            if (tg3Var == null || tg3Var.m()) {
                if (this.F1) {
                    boolean contains = this.I1.contains(motionEvent.getX(), motionEvent.getY());
                    int action = motionEvent.getAction();
                    v51 v51Var = this.G1;
                    if (action == 0 || motionEvent.getAction() == 2) {
                        v51Var.c(contains);
                    } else {
                        if (v51Var.i && motionEvent.getAction() == 1) {
                            gl3 gl3Var = this.L1;
                            if (gl3Var != null) {
                                gl3Var.a(this.g2);
                            }
                            v51Var.c(false);
                            return true;
                        }
                        if (v51Var.i && motionEvent.getAction() == 3) {
                            v51Var.c(false);
                            return true;
                        }
                    }
                }
                if (this.g0) {
                    bc1 bc1Var = this.d0;
                    if (bc1Var != null) {
                        if (this.i3 != null) {
                            int i = this.k1;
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
        bl3 bl3Var;
        if (i != R.id.acc_action_chat_preview || (bl3Var = this.E4) == null) {
            return super.performAccessibilityAction(i, bundle);
        }
        bl3Var.c5(this);
        return true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (getParent() != null && getParent().isLayoutRequested()) {
            getParent().requestLayout();
        }
        super.requestLayout();
    }

    public void setArchivedPullAnimation(u09 u09Var) {
        this.f2 = u09Var;
    }

    public void setBottomClip(int i) {
        this.w1 = i;
    }

    public void setClipProgress(float f) {
        this.u1 = f;
        invalidate();
    }

    public void setCurrentDialogId(long j) {
        this.I0 = j;
    }

    public void setCustomMessage(String str) {
        if (TextUtils.equals(this.J0, str)) {
            return;
        }
        this.J0 = str;
        z();
        requestLayout();
    }

    public void setCustomMessageWithoutRebuild(String str) {
        this.J0 = str;
    }

    public void setDialog(sg3 sg3Var) {
        this.H0 = sg3Var;
        this.m1 = 0;
        k0(0, true);
        E();
        D();
        C();
        F();
    }

    public void setDialogCellDelegate(tg3 tg3Var) {
        this.e0 = tg3Var;
    }

    public void setDialogSelected(boolean z) {
        if (this.r4 != z) {
            invalidate();
        }
        this.r4 = z;
    }

    public void setIsTransitionSupport(boolean z) {
        this.k0 = z;
    }

    public void setMoving(boolean z) {
        this.r = z;
    }

    public void setOpenBotButton(boolean z) {
        if (this.F1 == z) {
            return;
        }
        if (this.J1 == null) {
            this.J1 = new qnb(nd6.M0(2131752972, null), 14.0f, hm.o());
        }
        this.F1 = z;
        this.G1.c(false);
    }

    public void setPinForced(boolean z) {
        this.C3 = z;
        if (getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
            z();
        }
        invalidate();
    }

    public void setPreloader(jl3 jl3Var) {
        this.t4 = jl3Var;
    }

    public void setRightFragmentOpenedProgress(float f) {
        if (this.j0 != f) {
            this.j0 = f;
            invalidate();
        }
    }

    public void setSliding(boolean z) {
        this.y1 = z;
    }

    public void setTitleOverride(String str) {
        this.M0 = str;
    }

    public void setTopClip(int i) {
        this.v1 = i;
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        if (f == this.x1) {
            return;
        }
        this.x1 = f;
        q49 q49Var = this.z1;
        if (q49Var != null && f == 0.0f) {
            q49Var.O(true, 0.0f);
            this.A1 = false;
            this.n1 = rha.m1;
            this.C1 = 0.0f;
            this.y1 = false;
        }
        float f2 = this.x1;
        if (f2 != 0.0f) {
            this.y1 = true;
        } else {
            this.D1 = 0.0f;
            this.C1 = 0.0f;
            this.B1 = false;
        }
        if (this.y1 && !this.x) {
            boolean z = this.B1;
            boolean z2 = Math.abs(f2) >= ((float) getMeasuredWidth()) * 0.45f;
            this.B1 = z2;
            if (z != z2 && this.n1 == rha.m1) {
                try {
                    performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
            }
        }
        invalidate();
    }

    public void setVisible(boolean z) {
        if (this.A0 != z) {
            this.A0 = z;
            if (z) {
                invalidate();
            }
        }
    }

    public void updateColors() {
        try {
            if (isAttachedToWindow()) {
                if (this.I0 == 0 && this.H0 == null) {
                    return;
                }
                k0(0, true);
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final CharSequence y(CharSequence charSequence) {
        if (this.S1 <= 0) {
            return charSequence;
        }
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
        valueOf.insert(0, (CharSequence) " ");
        valueOf.setSpan(new vg3(hm.L(((this.M4 + 2) * this.S1) + 3)), 0, 1, 33);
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
    
        if (r51.Q != false) goto L594;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1705:0x0f5f, code lost:
    
        if (s67.O2(r51.g1.k.rich_message.blocks.get(0)) != false) goto L773;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1806:0x0b3a, code lost:
    
        if (de2.n0(r51.h2) == false) goto L574;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1808:0x0b42, code lost:
    
        if (up4.l(r51.g1) != false) goto L574;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1884:0x0653, code lost:
    
        if (r2.post_messages == false) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1890:0x065f, code lost:
    
        if (r2.kicked != false) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1894:0x0669, code lost:
    
        if (r51.Q == false) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1900:0x0639, code lost:
    
        if (r51.T0 != 0) goto L317;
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
    
        if (de2.g(r51.G0, r51.h2) != false) goto L1756;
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
    
        fd4.f(r0);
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
    /* JADX WARN: Type inference failed for: r51v0, types: [android.view.View, xg3] */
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
    public void z() {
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
        TLRPC.Chat N0;
        TLRPC.Chat chat2;
        String str4;
        boolean z6;
        s67 s67Var;
        String str5;
        CharSequence charSequence7;
        CharSequence charSequence8;
        CharSequence J2;
        CharSequence charSequence9;
        char c2;
        String str6;
        CharSequence charSequence10;
        boolean V;
        char c3;
        int i5;
        String G;
        CharSequence charSequence11;
        s67 s67Var2;
        TLRPC.Message message;
        String str7;
        int i6;
        CharSequence l;
        CharSequence charSequence12;
        CharSequence v1;
        kp4 kp4Var;
        TLRPC.User user;
        s67 s67Var3;
        TLRPC.User user2;
        CharSequence charSequence13;
        CharSequence O;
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
        s67 s67Var4;
        boolean z7;
        String str14;
        String str15;
        ye7 t1;
        String str16;
        String str17;
        String str18;
        CharSequence U;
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
        s67 s67Var5;
        TLRPC.Message message2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        s67 s67Var6;
        int i9;
        int i10;
        int x;
        byte b;
        boolean z11;
        float f3;
        float f4;
        float f5;
        float f6;
        int L;
        int L2;
        int L3;
        int i11;
        ImageReceiver[] imageReceiverArr;
        int i12;
        int i13;
        t1d t1dVar;
        float f7;
        boolean z12;
        int max;
        boolean Z2;
        int L4;
        int i14;
        ImageReceiver[] imageReceiverArr2;
        s67 s67Var7;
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
        CharSequence v12;
        s67 s67Var8;
        t1d t1dVar2;
        float f8;
        int L5;
        int L6;
        t1d t1dVar3;
        int L7;
        StaticLayout staticLayout3;
        CharSequence v13;
        boolean z14;
        CharSequence charSequence24;
        String str26;
        SpannableStringBuilder Q;
        if (this.k0) {
            return;
        }
        if (this.O0 && !this.J4.a() && this.K0 == 0 && this.L0 == 0 && this.i2 == null) {
            return;
        }
        if (!this.s2) {
            boolean z15 = rha.a;
        }
        brb.A0[0].setTextSize(hm.L(17.0f));
        brb.B0[0].setTextSize(hm.L(17.0f));
        brb.E0[0].setTextSize(hm.L(16.0f));
        brb.G0[0].setTextSize(hm.L(16.0f));
        boolean z16 = true;
        brb.A0[1].setTextSize(hm.L(16.0f));
        brb.B0[1].setTextSize(hm.L(16.0f));
        brb.E0[1].setTextSize(hm.L(15.0f));
        brb.G0[1].setTextSize(hm.L(15.0f));
        TextPaint textPaint = brb.E0[1];
        int v0 = brb.v0(brb.i9, this.K4);
        textPaint.linkColor = v0;
        textPaint.setColor(v0);
        this.F0 = true;
        this.M4 = (byte) 18;
        this.N0 = 0;
        String str27 = null;
        CharSequence D1 = (Z() || !(this.O0 || this.Q)) ? null : ye7.t1(this.G0).D1(this.I0, getTopicId(), true);
        this.b0 = brb.E0[this.F0 ? 1 : 0];
        this.H2 = false;
        this.k4 = false;
        this.l4 = false;
        this.m4 = false;
        this.y0 = false;
        this.z0 = false;
        this.q4 = (byte) 0;
        this.A3 = false;
        this.S1 = 0;
        this.T1 = false;
        this.E2 = false;
        boolean z17 = (nec.D(this.g2) || this.v2) ? false : true;
        this.k2 = -1;
        if (!Z()) {
            this.i3 = null;
        }
        setOpenBotButton(false);
        if ((this.s2 || rha.l1) && this.K0 == 0 && !Z() && !U()) {
            this.a0 = false;
            i = 2;
        } else {
            this.a0 = true;
            i = 1;
        }
        s67 s67Var9 = this.g1;
        if (s67Var9 != null) {
            s67Var9.f6(false);
        }
        s67 s67Var10 = this.g1;
        CharSequence charSequence25 = s67Var10 != null ? s67Var10.v : null;
        if (charSequence25 instanceof Spannable) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence25);
            f2 = 16.0f;
            f = 17.0f;
            for (jbc jbcVar : (jbc[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), jbc.class)) {
                spannableStringBuilder.removeSpan(jbcVar);
            }
            for (ibc ibcVar : (ibc[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ibc.class)) {
                spannableStringBuilder.removeSpan(ibcVar);
            }
            charSequence25 = spannableStringBuilder;
        } else {
            f = 17.0f;
            f2 = 16.0f;
        }
        this.j1 = charSequence25;
        if (this.G) {
            this.A3 = true;
            z = false;
            z17 = false;
        } else {
            z = true;
        }
        sg3 sg3Var = this.H0;
        boolean z18 = z;
        if (sg3Var != null) {
            if (sg3Var.g == 2) {
                this.H2 = true;
                if (this.s2 || rha.l1) {
                    this.L2 = hm.L(12.5f);
                    if (nd6.a0) {
                        this.K2 = (getMeasuredWidth() - hm.L(this.J + 6)) - brb.Z0.getIntrinsicWidth();
                        this.y2 = hm.L(22.0f);
                    } else {
                        this.K2 = hm.L(this.J + 6);
                        this.y2 = brb.Z0.getIntrinsicWidth() + hm.L(this.J + 10);
                    }
                } else {
                    this.L2 = hm.L(16.5f);
                    if (nd6.a0) {
                        this.K2 = (getMeasuredWidth() - hm.L(this.J + 4)) - brb.Z0.getIntrinsicWidth();
                        this.y2 = hm.L(18.0f);
                    } else {
                        this.K2 = hm.L(this.J + 4);
                        this.y2 = brb.Z0.getIntrinsicWidth() + hm.L(this.J + 8);
                    }
                }
            } else {
                this.k4 = !this.o1 && sg3Var.i;
                if (this.s2 || rha.l1) {
                    if (nd6.a0) {
                        this.y2 = hm.L(22.0f);
                    } else {
                        this.y2 = hm.L(this.J + 6);
                    }
                } else if (nd6.a0) {
                    this.y2 = hm.L(18.0f);
                } else {
                    this.y2 = hm.L(this.J + 4);
                }
            }
            sg3 sg3Var2 = this.H0;
            if (sg3Var2.g == 1) {
                L0 = nd6.L0(2131750432);
                sg3 sg3Var3 = this.H0;
                if (sg3Var3.j) {
                    this.b0 = brb.G0[this.F0 ? 1 : 0];
                    Q = Q(i, this.g1.v, null);
                    Q.setSpan(new kp4(brb.o9, this.K4), 0, Q.length(), 33);
                } else {
                    String str28 = sg3Var3.b;
                    if (str28.length() > 150) {
                        str28 = str28.substring(0, op7.f2);
                    }
                    Q = (this.s2 || rha.l1) ? Q(i, str28, L0) : Q(i, str28.replace('\n', ' '), L0);
                }
                CharSequence l2 = uw3.l(Q, brb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), false);
                z14 = false;
                charSequence24 = l2;
            } else {
                String str29 = sg3Var2.b;
                if (sg3Var2.j) {
                    this.b0 = brb.G0[this.F0 ? 1 : 0];
                }
                z14 = true;
                L0 = null;
                charSequence24 = str29;
            }
            c = '\n';
            str16 = nd6.e1(this.H0.h);
            byte b3 = this.H0.d;
            if (b3 != 0) {
                this.H3 = true;
                str26 = String.format("%d", Integer.valueOf(b3));
            } else {
                this.H3 = false;
                str26 = null;
            }
            sg3 sg3Var4 = this.H0;
            int i16 = sg3Var4.k;
            if (i16 == 2) {
                this.R2 = true;
                this.S2 = true;
                this.T2 = false;
            } else if (i16 == 1) {
                this.R2 = false;
                this.S2 = true;
                this.T2 = false;
            } else {
                this.T2 = false;
                this.R2 = false;
                this.S2 = false;
            }
            this.u3 = false;
            charSequence16 = sg3Var4.a;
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
            if (this.s2 || rha.l1) {
                if (nd6.a0) {
                    this.y2 = hm.L(22.0f);
                } else {
                    this.y2 = hm.L(this.J + 6);
                }
            } else if (nd6.a0) {
                this.y2 = hm.L(18.0f);
            } else {
                this.y2 = hm.L(this.J + 4);
            }
            TLRPC.EncryptedChat encryptedChat = this.i2;
            int i17 = this.K0;
            if (encryptedChat != null) {
                if (i17 == 0) {
                    this.H2 = true;
                    if (this.s2 || rha.l1) {
                        this.L2 = hm.L(12.5f);
                        if (nd6.a0) {
                            this.K2 = (getMeasuredWidth() - hm.L(this.J + 6)) - brb.Z0.getIntrinsicWidth();
                            this.y2 = hm.L(22.0f);
                        } else {
                            this.K2 = hm.L(this.J + 6);
                            this.y2 = brb.Z0.getIntrinsicWidth() + hm.L(this.J + 10);
                        }
                    } else {
                        this.L2 = hm.L(16.5f);
                        if (nd6.a0) {
                            this.K2 = (getMeasuredWidth() - hm.L(this.J + 4)) - brb.Z0.getIntrinsicWidth();
                            this.y2 = hm.L(18.0f);
                        } else {
                            this.K2 = hm.L(this.J + 4);
                            this.y2 = brb.Z0.getIntrinsicWidth() + hm.L(this.J + 8);
                        }
                    }
                }
            } else if (i17 == 0 && !this.Q) {
                TLRPC.Chat chat3 = this.h2;
                if (chat3 != null) {
                    long c4 = fh3.c(chat3);
                    TLRPC.Chat chat4 = this.h2;
                    if (chat4.scam) {
                        this.q4 = (byte) 1;
                        brb.f1.a();
                    } else if (chat4.fake) {
                        this.q4 = (byte) 2;
                        brb.g1.a();
                    } else if (fh3.f(chat4.emoji_status) != 0) {
                        this.m4 = true;
                        this.E2 = true;
                        um umVar = this.o4;
                        umVar.a = nd6.a0;
                        umVar.j(fh3.f(this.h2.emoji_status), false);
                        this.o4.m(fh3.A(this.h2.emoji_status), false);
                    } else {
                        boolean z19 = this.o1;
                        this.k4 = !z19 && this.h2.verified;
                        this.l4 = (z19 || this.h2.bot_verification_icon == 0) ? false : true;
                    }
                    charSequence = charSequence25;
                    j = c4;
                    str = "%d";
                } else {
                    TLRPC.User user3 = this.g2;
                    if (user3 != null) {
                        j = fh3.c(user3);
                        TLRPC.User user4 = this.g2;
                        if (user4.scam) {
                            this.q4 = (byte) 1;
                            brb.f1.a();
                        } else if (user4.fake) {
                            this.q4 = (byte) 2;
                            brb.g1.a();
                        } else {
                            if (this.i2 == null) {
                                charSequence = charSequence25;
                                if (fh3.B(this.I0)) {
                                    str = "%d";
                                } else {
                                    str = "%d";
                                    if (ye7.t1(this.G0).s2(this.g2.id)) {
                                        this.q4 = (byte) 3;
                                        brb.h1.a();
                                        if (this.q4 != 3) {
                                            ye7.t1(this.G0);
                                            if (ye7.G2(this.g2)) {
                                                long j2 = aec.h(this.G0).n;
                                                long j3 = this.g2.id;
                                                if (j2 != j3 && j3 != 0) {
                                                    z2 = true;
                                                    this.m4 = z2;
                                                    if (z2) {
                                                        Long i18 = nec.i(this.g2);
                                                        um umVar2 = this.o4;
                                                        umVar2.a = nd6.a0;
                                                        if (i18 != null) {
                                                            this.E2 = true;
                                                            umVar2.j(i18.longValue(), false);
                                                            this.o4.m(fh3.A(this.g2.emoji_status), false);
                                                        } else {
                                                            this.E2 = true;
                                                            umVar2.g(nn8.d().e, false);
                                                            this.o4.m(false, false);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        z2 = false;
                                        this.m4 = z2;
                                        if (z2) {
                                        }
                                    }
                                }
                            } else {
                                str = "%d";
                                charSequence = charSequence25;
                            }
                            boolean z20 = this.o1;
                            this.k4 = !z20 && this.g2.verified;
                            this.l4 = (z20 || nec.D(this.g2) || this.g2.bot_verification_icon == 0) ? false : true;
                            if (this.q4 != 3) {
                            }
                            z2 = false;
                            this.m4 = z2;
                            if (z2) {
                            }
                        }
                        str = "%d";
                        charSequence = charSequence25;
                        if (this.q4 != 3) {
                        }
                        z2 = false;
                        this.m4 = z2;
                        if (z2) {
                        }
                    } else {
                        str = "%d";
                        charSequence = charSequence25;
                        j = 0;
                    }
                }
                if (j != 0 && this.l4) {
                    this.p4.j(j, false);
                }
                i2 = this.S0;
                if (i2 == 0 && (s67Var6 = this.g1) != null) {
                    i2 = s67Var6.k.date;
                }
                if (!this.Q) {
                    boolean z21 = iu6.d0(this.G0).U(this.I0, (long) getTopicId()) != null;
                    this.l2 = z21;
                    TLRPC.DraftMessage T = !z21 ? iu6.d0(this.G0).T(this.I0, getTopicId()) : null;
                    this.m2 = T;
                    if (T != null && TextUtils.isEmpty(T.message)) {
                        this.m2 = null;
                    }
                } else if (this.O0 || this.t0) {
                    boolean z22 = iu6.d0(this.G0).U(this.I0, (long) getTopicId()) != null;
                    this.l2 = z22;
                    this.m2 = !z22 ? iu6.d0(this.G0).T(this.I0, 0L) : null;
                } else {
                    this.l2 = false;
                    this.m2 = null;
                }
                if (!this.l2) {
                    TLRPC.DraftMessage draftMessage2 = this.m2;
                    if (draftMessage2 != null) {
                        if (draftMessage2 != null && TextUtils.isEmpty(draftMessage2.message)) {
                            TLRPC.DraftMessage draftMessage3 = this.m2;
                            if (draftMessage3.rich_message == null) {
                                TLRPC.InputReplyTo inputReplyTo = draftMessage3.reply_to;
                                if (inputReplyTo != null) {
                                }
                                this.m2 = null;
                                this.l2 = false;
                                str2 = "d ";
                                if (!Z()) {
                                    this.m2 = null;
                                    this.l2 = false;
                                    this.W = true;
                                    l0();
                                    L0 = de2.p0(this.h2) ? null : hm.U(getMessageNameString());
                                    if (de2.p0(this.h2)) {
                                        if (i == 1) {
                                            i = 2;
                                        }
                                        L0 = null;
                                        if (i == 3) {
                                            i = 4;
                                        }
                                    }
                                    charSequence5 = R();
                                    s67 s67Var11 = this.g1;
                                    String T2 = this.g1 != null ? T(i, L0, s67Var11 != null ? ye7.t1(s67Var11.K1).F1(this.g1.k.restriction_reason) : null, true) : "";
                                    String str30 = T2;
                                    if (this.f0) {
                                        int length = T2.length();
                                        str30 = T2;
                                        str30 = T2;
                                        if (length >= 0 && L0 != null) {
                                            ?? valueOf = SpannableStringBuilder.valueOf(T2);
                                            valueOf.setSpan(new kp4(brb.X8, this.K4), 0, Math.min(valueOf.length(), L0.length() + 1), 0);
                                            str30 = valueOf;
                                        }
                                    }
                                    this.b0 = brb.E0[this.F0 ? 1 : 0];
                                    str3 = null;
                                    z5 = z18;
                                    charSequence4 = "";
                                    i4 = -1;
                                    str27 = str30;
                                } else if (TextUtils.isEmpty(this.J0)) {
                                    if (D1 != null) {
                                        this.j2 = D1;
                                        int intValue = ye7.t1(this.G0).E1(this.I0, getTopicId()).intValue();
                                        this.k2 = intValue;
                                        x4b t0 = brb.t0(intValue);
                                        int L8 = t0 != null ? hm.L(3.0f) + t0.getIntrinsicWidth() : 0;
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                        CharSequence replace = TextUtils.replace(D1, new String[]{"..."}, new String[]{""});
                                        i3 = this.k2 == 5 ? replace.toString().indexOf("**oo**") : -1;
                                        if (i3 >= 0) {
                                            spannableStringBuilder2.append(replace).setSpan(new vg3(brb.t0(this.k2).getIntrinsicWidth()), i3, i3 + 6, 0);
                                        } else {
                                            spannableStringBuilder2.append((CharSequence) " ").append(replace).setSpan(new vg3(L8), 0, 1, 0);
                                        }
                                        z3 = false;
                                        charSequence2 = spannableStringBuilder2;
                                    } else {
                                        this.j2 = null;
                                        this.k2 = -1;
                                        z3 = true;
                                        charSequence2 = "";
                                        i3 = -1;
                                    }
                                    if (this.l2 || this.m2 != null) {
                                        str3 = null;
                                        L0 = nd6.L0(2131751275);
                                        TLRPC.DraftMessage draftMessage4 = this.m2;
                                        if (draftMessage4 == null || !TextUtils.isEmpty(draftMessage4.message) || this.m2.rich_message != null) {
                                            TLRPC.DraftMessage draftMessage5 = this.m2;
                                            if (draftMessage5 != null && (richMessage = draftMessage5.rich_message) != null) {
                                                charSequence3 = s67.e0(richMessage, op7.f2);
                                            } else if (this.l2) {
                                                charSequence3 = nd6.L0(2131753943);
                                            } else if (draftMessage5 != null) {
                                                String str31 = draftMessage5.message;
                                                int length2 = str31.length();
                                                charSequence3 = str31;
                                                if (length2 > 150) {
                                                    charSequence3 = str31.subSequence(0, op7.f2);
                                                }
                                            } else {
                                                charSequence3 = "";
                                            }
                                            SpannableString spannableString = new SpannableString(charSequence3);
                                            TLRPC.DraftMessage draftMessage6 = this.m2;
                                            if (draftMessage6 != null) {
                                                iu6.i(draftMessage6, spannableString);
                                                TLRPC.DraftMessage draftMessage7 = this.m2;
                                                if (draftMessage7 != null && (arrayList = draftMessage7.entities) != null) {
                                                    TextPaint textPaint2 = this.b0;
                                                    iu6.a(textPaint2 == null ? null : textPaint2.getFontMetricsInt(), spannableString, arrayList);
                                                }
                                            } else if (this.l2) {
                                                spannableString.setSpan(new kp4(brb.p9, this.K4), 0, spannableString.length(), 33);
                                            }
                                            SpannableStringBuilder Q2 = Q(i, hm.J2(spannableString), L0);
                                            if ((this.s2 || rha.l1) && !U()) {
                                                z4 = false;
                                            } else {
                                                z4 = false;
                                                Q2.setSpan(new kp4(brb.j9, this.K4), 0, L0.length() + 1, 33);
                                            }
                                            charSequence6 = uw3.l(Q2, brb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), z4);
                                        } else if ((this.s2 || rha.l1) && !U()) {
                                            charSequence4 = charSequence2;
                                            i4 = i3;
                                            z5 = z18;
                                            charSequence5 = "";
                                            str27 = null;
                                            z16 = false;
                                        } else {
                                            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(L0);
                                            valueOf2.setSpan(new kp4(brb.j9, this.K4), 0, L0.length(), 33);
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
                                        if (this.i1) {
                                            this.b0 = brb.G0[this.F0 ? 1 : 0];
                                            Z = nd6.L0(2131749016);
                                        } else {
                                            s67 s67Var12 = this.g1;
                                            if (s67Var12 != null) {
                                                String F1 = ye7.t1(s67Var12.K1).F1(this.g1.k.restriction_reason);
                                                long Z0 = this.g1.Z0();
                                                boolean D = fh3.D(Z0);
                                                str3 = null;
                                                int i19 = this.G0;
                                                if (D) {
                                                    ye7.t1(i19).Y1(Long.valueOf(Z0));
                                                    N0 = null;
                                                } else {
                                                    N0 = ye7.t1(i19).N0(Long.valueOf(-Z0));
                                                }
                                                this.M3 = true;
                                                if (this.k1 == 0 && this.I0 > 0 && this.g1.O3() && (tL_messageReactions = this.g1.k.reactions) != null && (arrayList2 = tL_messageReactions.recent_reactions) != null && !arrayList2.isEmpty() && this.W0 > 0) {
                                                    TLRPC.MessagePeerReaction messagePeerReaction = this.g1.k.reactions.recent_reactions.get(0);
                                                    if (messagePeerReaction.unread) {
                                                        long j4 = messagePeerReaction.peer_id.user_id;
                                                        if (j4 != 0) {
                                                            chat2 = N0;
                                                            if (j4 != aec.h(this.G0).n) {
                                                                l79 d = l79.d(messagePeerReaction.reaction);
                                                                this.b0 = brb.G0[this.F0 ? 1 : 0];
                                                                String str32 = d.f;
                                                                z6 = true;
                                                                if (str32 != null) {
                                                                    str4 = nd6.Z(2131746098, str32);
                                                                } else {
                                                                    String Z3 = nd6.Z(2131746098, "**reaction**");
                                                                    int indexOf = Z3.indexOf("**reaction**");
                                                                    ?? spannableStringBuilder3 = new SpannableStringBuilder(Z3.replace("**reaction**", "d"));
                                                                    long j5 = d.g;
                                                                    TextPaint textPaint3 = this.b0;
                                                                    spannableStringBuilder3.setSpan(new hn(j5, textPaint3 == null ? null : textPaint3.getFontMetricsInt()), indexOf, indexOf + 1, 0);
                                                                    str4 = spannableStringBuilder3;
                                                                    z6 = true;
                                                                }
                                                                if (z6) {
                                                                    charSequence8 = str4;
                                                                } else {
                                                                    int i20 = this.k1;
                                                                    if (i20 == 2) {
                                                                        TLRPC.Chat chat5 = this.h2;
                                                                        if (chat5 != null) {
                                                                            if (de2.T(chat5)) {
                                                                                TLRPC.Chat chat6 = this.h2;
                                                                                if (!chat6.megagroup) {
                                                                                    int i21 = chat6.participants_count;
                                                                                    str11 = i21 != 0 ? nd6.I(i21, "Subscribers") : !de2.t0(chat6) ? nd6.L0(2131752267).toLowerCase() : nd6.L0(2131752256).toLowerCase();
                                                                                }
                                                                            }
                                                                            TLRPC.Chat chat7 = this.h2;
                                                                            int i22 = chat7.participants_count;
                                                                            str11 = i22 != 0 ? nd6.I(i22, "Members") : chat7.has_geo ? nd6.L0(2131748364) : !de2.t0(chat7) ? nd6.L0(2131748363).toLowerCase() : nd6.L0(2131748360).toLowerCase();
                                                                        } else {
                                                                            str11 = "";
                                                                        }
                                                                        this.M3 = false;
                                                                        str9 = str11;
                                                                    } else if (i20 == 3 && nec.D(this.g2)) {
                                                                        bl3 bl3Var = this.E4;
                                                                        str9 = nd6.L0((bl3Var == null || !bl3Var.P0) ? 2131745592 : 2131745591);
                                                                    } else {
                                                                        boolean z23 = this.s2;
                                                                        if (!z23 && !rha.l1 && this.L0 != 0) {
                                                                            O = P();
                                                                        } else if (z23 || rha.l1 || this.K0 == 0) {
                                                                            s67 s67Var13 = this.g1;
                                                                            if (!(s67Var13.k instanceof TLRPC.TL_messageService) || (s67.D4(s67Var13) && !(this.g1.k.action instanceof TLRPC.TL_messageActionTopicCreate))) {
                                                                                this.W = true;
                                                                                l0();
                                                                                String U2 = (this.s0 || (user2 = this.g2) == null || !user2.self || this.g1.O3()) ? null : hm.U(getMessageNameString());
                                                                                if ((!this.s0 || (user = this.g2) == null || user.self || (s67Var3 = this.g1) == null || !s67Var3.O3()) && U2 == null && ((s67Var = this.g1) == null || (message = s67Var.k) == null || message.guestchat_via_from == null)) {
                                                                                    TLRPC.Chat chat8 = this.h2;
                                                                                    if (chat8 != null) {
                                                                                        long j6 = chat8.id;
                                                                                        if (j6 > 0) {
                                                                                            str5 = "d ";
                                                                                            if (chat2 != null) {
                                                                                            }
                                                                                            if (de2.T(chat8)) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    str5 = "d ";
                                                                                    TLRPC.User user5 = this.g2;
                                                                                    if (user5 == null || user5.id != 489000 || (s67Var2 = this.g1) == null || s67Var2.W0() == null) {
                                                                                        boolean isEmpty = TextUtils.isEmpty(F1);
                                                                                        CharSequence charSequence27 = F1;
                                                                                        if (isEmpty) {
                                                                                            boolean D4 = s67.D4(this.g1);
                                                                                            s67 s67Var14 = this.g1;
                                                                                            if (D4) {
                                                                                                CharSequence charSequence28 = s67Var14.w;
                                                                                                if (charSequence28 != null) {
                                                                                                    charSequence11 = charSequence28;
                                                                                                    if (s67Var14.k.action instanceof TLRPC.TL_messageActionTopicCreate) {
                                                                                                        charSequence11 = charSequence28;
                                                                                                    }
                                                                                                    charSequence27 = charSequence11;
                                                                                                    if (s67Var14.i2[0] instanceof rp4) {
                                                                                                        TLRPC.TL_forumTopic f9 = ye7.t1(this.G0).h4.f(-this.g1.A0(), s67.a2(this.G0, this.g1.k, true));
                                                                                                        charSequence27 = charSequence11;
                                                                                                        if (f9 != null) {
                                                                                                            ((rp4) this.g1.i2[0]).b(f9.icon_color);
                                                                                                            charSequence27 = charSequence11;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                charSequence11 = s67Var14.v;
                                                                                                charSequence27 = charSequence11;
                                                                                                if (s67Var14.i2[0] instanceof rp4) {
                                                                                                }
                                                                                            } else {
                                                                                                TLRPC.MessageMedia messageMedia = s67Var14.k.media;
                                                                                                if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && (messageMedia.photo instanceof TLRPC.TL_photoEmpty) && messageMedia.ttl_seconds != 0) {
                                                                                                    charSequence27 = nd6.L0(2131753908);
                                                                                                } else {
                                                                                                    if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                                                                                        TLRPC.Document document = messageMedia.document;
                                                                                                        if (((document instanceof TLRPC.TL_documentEmpty) || document == null) && messageMedia.ttl_seconds != 0) {
                                                                                                            charSequence27 = messageMedia.voice ? nd6.L0(2131753890) : messageMedia.round ? nd6.L0(2131753901) : nd6.L0(2131753893);
                                                                                                        }
                                                                                                    }
                                                                                                    String str33 = "🎧 ";
                                                                                                    if (getCaptionMessage() == null || (this.g1.k.media instanceof TLRPC.TL_messageMediaPoll)) {
                                                                                                        s67 s67Var15 = this.g1;
                                                                                                        TLRPC.Message message3 = s67Var15.k;
                                                                                                        TLRPC.MessageMedia messageMedia2 = message3.media;
                                                                                                        if (messageMedia2 instanceof TLRPC.TL_messageMediaPaidMedia) {
                                                                                                            int size = ((TLRPC.TL_messageMediaPaidMedia) messageMedia2).extended_media.size();
                                                                                                            if (this.T1) {
                                                                                                                i5 = 1;
                                                                                                                c3 = 0;
                                                                                                                G = size > 1 ? nd6.G(size, "Media", new Object[0]) : nd6.L0(2131753894);
                                                                                                            } else {
                                                                                                                c3 = 0;
                                                                                                                i5 = 1;
                                                                                                                G = size > 1 ? nd6.G(size, "Photos", new Object[0]) : nd6.L0(2131753909);
                                                                                                            }
                                                                                                            Object[] objArr = new Object[i5];
                                                                                                            objArr[c3] = G;
                                                                                                            SpannableStringBuilder T0 = h2b.T0(nd6.Z(2131753910, objArr));
                                                                                                            this.b0 = brb.G0[this.F0 ? 1 : 0];
                                                                                                            charSequence27 = T0;
                                                                                                        } else if (this.S1 > 1) {
                                                                                                            boolean z24 = this.T1;
                                                                                                            ArrayList arrayList3 = this.h1;
                                                                                                            String G2 = z24 ? nd6.G(arrayList3 == null ? 0 : arrayList3.size(), "Media", new Object[0]) : nd6.G(arrayList3 == null ? 0 : arrayList3.size(), "Photos", new Object[0]);
                                                                                                            this.b0 = brb.G0[this.F0 ? 1 : 0];
                                                                                                            charSequence27 = G2;
                                                                                                        } else {
                                                                                                            if (messageMedia2 instanceof TLRPC.TL_messageMediaGiveaway) {
                                                                                                                TLRPC.MessageFwdHeader messageFwdHeader = message3.fwd_from;
                                                                                                                if (messageFwdHeader != null) {
                                                                                                                    TLRPC.Peer peer = messageFwdHeader.from_id;
                                                                                                                    if (peer instanceof TLRPC.TL_peerChannel) {
                                                                                                                        V = de2.U(this.G0, peer.channel_id);
                                                                                                                        charSequence10 = nd6.L0(!V ? 2131753443 : 2131753437);
                                                                                                                    }
                                                                                                                }
                                                                                                                V = de2.V(this.h2);
                                                                                                                charSequence10 = nd6.L0(!V ? 2131753443 : 2131753437);
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaGiveawayResults) {
                                                                                                                charSequence10 = nd6.L0(2131753353);
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaPoll) {
                                                                                                                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia2;
                                                                                                                TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_messageMediaPoll.poll.question;
                                                                                                                if (tL_textWithEntities2 == null || tL_textWithEntities2.entities == null) {
                                                                                                                    charSequence10 = eh3.a(R.drawable.dialog_media_poll_20, tL_textWithEntities2.text, false);
                                                                                                                } else {
                                                                                                                    SpannableString spannableString2 = new SpannableString(tL_messageMediaPoll.poll.question.text);
                                                                                                                    TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_messageMediaPoll.poll.question;
                                                                                                                    iu6.h(tL_textWithEntities3.entities, tL_textWithEntities3.text, spannableString2, -1);
                                                                                                                    iu6.a(brb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), spannableString2, tL_messageMediaPoll.poll.question.entities);
                                                                                                                    charSequence10 = eh3.a(R.drawable.dialog_media_poll_20, spannableString2, false);
                                                                                                                }
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                                                                                                                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia2;
                                                                                                                TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_messageMediaToDo.todo.title;
                                                                                                                if (tL_textWithEntities4 == null || tL_textWithEntities4.entities == null) {
                                                                                                                    charSequence10 = eh3.a(R.drawable.dialog_media_checklist_20, tL_textWithEntities4.text, false);
                                                                                                                } else {
                                                                                                                    SpannableString spannableString3 = new SpannableString(tL_messageMediaToDo.todo.title.text);
                                                                                                                    TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_messageMediaToDo.todo.title;
                                                                                                                    iu6.h(tL_textWithEntities5.entities, tL_textWithEntities5.text, spannableString3, -1);
                                                                                                                    iu6.a(brb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), spannableString3, tL_messageMediaToDo.todo.title.entities);
                                                                                                                    charSequence10 = eh3.a(R.drawable.dialog_media_checklist_20, spannableString3, false);
                                                                                                                }
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaGame) {
                                                                                                                charSequence10 = eh3.a(R.drawable.dialog_media_game_20, messageMedia2.game.title, false);
                                                                                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaInvoice) {
                                                                                                                charSequence10 = messageMedia2.title;
                                                                                                            } else if (s67Var15.D == 14) {
                                                                                                                charSequence10 = te4.q("🎧 ", s67Var15.w1(true), " - ", this.g1.y1(true));
                                                                                                            } else if (!(messageMedia2 instanceof TLRPC.TL_messageMediaStory) || !messageMedia2.via_mention) {
                                                                                                                if (!s67Var15.r2() || TextUtils.isEmpty(this.g1.k.message)) {
                                                                                                                    SpannableString spannableString4 = new SpannableString(charSequence);
                                                                                                                    s67 s67Var16 = this.g1;
                                                                                                                    if (s67Var16 != null) {
                                                                                                                        s67Var16.T5();
                                                                                                                    }
                                                                                                                    s67 s67Var17 = this.g1;
                                                                                                                    Pattern pattern = iu6.U1;
                                                                                                                    iu6.h(s67Var17.k.entities, s67Var17.v, spannableString4, op7.m4);
                                                                                                                    s67 s67Var18 = this.g1;
                                                                                                                    charSequence9 = spannableString4;
                                                                                                                    if (s67Var18 != null) {
                                                                                                                        TLRPC.Message message4 = s67Var18.k;
                                                                                                                        charSequence9 = spannableString4;
                                                                                                                        if (message4 != null) {
                                                                                                                            ArrayList<TLRPC.MessageEntity> arrayList4 = message4.entities;
                                                                                                                            TextPaint textPaint4 = this.b0;
                                                                                                                            iu6.a(textPaint4 == null ? null : textPaint4.getFontMetricsInt(), spannableString4, arrayList4);
                                                                                                                            charSequence9 = spannableString4;
                                                                                                                        }
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    CharSequence charSequence29 = this.g1.c2;
                                                                                                                    int measuredWidth = getMeasuredWidth() - hm.L(this.J + 23);
                                                                                                                    s67 s67Var19 = this.g1;
                                                                                                                    charSequence9 = charSequence29;
                                                                                                                    if (s67Var19.b2) {
                                                                                                                        charSequence9 = hm.Q(charSequence29, (String) s67Var19.a2.get(0), measuredWidth, this.b0);
                                                                                                                    }
                                                                                                                }
                                                                                                                hm.v1(charSequence9, this.g1.a2, this.K4);
                                                                                                                charSequence10 = charSequence9;
                                                                                                            } else if (s67Var15.N3()) {
                                                                                                                TLRPC.User Y1 = ye7.t1(this.G0).Y1(Long.valueOf(this.g1.A0()));
                                                                                                                if (Y1 != null) {
                                                                                                                    str6 = nec.j(Y1);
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
                                                                                                                charSequence10 = nd6.Z(2131744061, objArr2);
                                                                                                            } else {
                                                                                                                charSequence10 = nd6.L0(2131744238);
                                                                                                            }
                                                                                                            s67 s67Var20 = this.g1;
                                                                                                            if (s67Var20.k.media == null || s67Var20.F3()) {
                                                                                                                TL_iv.RichMessage richMessage2 = this.g1.k.rich_message;
                                                                                                                charSequence27 = charSequence10;
                                                                                                                if (richMessage2 != null) {
                                                                                                                    charSequence27 = charSequence10;
                                                                                                                    if (richMessage2.blocks.size() == 1) {
                                                                                                                        charSequence27 = charSequence10;
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                            this.b0 = brb.G0[this.F0 ? 1 : 0];
                                                                                                            charSequence27 = charSequence10;
                                                                                                        }
                                                                                                    } else {
                                                                                                        s67 captionMessage = getCaptionMessage();
                                                                                                        if (!this.W) {
                                                                                                            str33 = "";
                                                                                                        } else if (captionMessage.G4()) {
                                                                                                            str33 = "📹 ";
                                                                                                        } else if (captionMessage.O4()) {
                                                                                                            str33 = "🎤 ";
                                                                                                        } else if (!captionMessage.I3()) {
                                                                                                            str33 = captionMessage.Q3() ? "🖼 " : "📎 ";
                                                                                                        }
                                                                                                        if (!captionMessage.r2() || TextUtils.isEmpty(captionMessage.k.message)) {
                                                                                                            SpannableString spannableString5 = new SpannableString(captionMessage.z);
                                                                                                            if (captionMessage.k != null) {
                                                                                                                captionMessage.T5();
                                                                                                                iu6.h(captionMessage.k.entities, captionMessage.z, spannableString5, op7.m4);
                                                                                                                ArrayList<TLRPC.MessageEntity> arrayList5 = captionMessage.k.entities;
                                                                                                                TextPaint textPaint5 = this.b0;
                                                                                                                iu6.a(textPaint5 == null ? null : textPaint5.getFontMetricsInt(), spannableString5, arrayList5);
                                                                                                            }
                                                                                                            charSequence27 = new SpannableStringBuilder(str33).append((CharSequence) spannableString5);
                                                                                                        } else {
                                                                                                            CharSequence charSequence30 = captionMessage.c2;
                                                                                                            int measuredWidth2 = getMeasuredWidth() - hm.L(this.J + 47);
                                                                                                            if (this.a0) {
                                                                                                                measuredWidth2 = (int) (measuredWidth2 - this.b0.measureText(": "));
                                                                                                            }
                                                                                                            if (measuredWidth2 > 0 && captionMessage.b2) {
                                                                                                                charSequence30 = hm.Q(charSequence30, (String) captionMessage.a2.get(0), measuredWidth2, this.b0);
                                                                                                            }
                                                                                                            charSequence27 = new SpannableStringBuilder(str33).append(charSequence30);
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        if (this.g1.e4()) {
                                                                                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(charSequence27);
                                                                                            str2 = str5;
                                                                                            spannableStringBuilder4.insert(0, (CharSequence) str2);
                                                                                            spannableStringBuilder4.setSpan(new do2(getContext().getDrawable(R.drawable.msg_mini_replystory).mutate()), 0, 1, 0);
                                                                                            charSequence7 = spannableStringBuilder4;
                                                                                        } else {
                                                                                            str2 = str5;
                                                                                            charSequence7 = charSequence27;
                                                                                        }
                                                                                        CharSequence charSequence31 = charSequence7;
                                                                                        if (this.S1 > 0) {
                                                                                            if (!this.g1.r2() || TextUtils.isEmpty(this.g1.k.message)) {
                                                                                                int length3 = charSequence7.length();
                                                                                                CharSequence charSequence32 = charSequence7;
                                                                                                if (length3 > 150) {
                                                                                                    charSequence32 = charSequence7.subSequence(0, op7.f2);
                                                                                                }
                                                                                                J2 = hm.J2(charSequence32);
                                                                                            } else {
                                                                                                J2 = this.g1.c2;
                                                                                                int measuredWidth3 = getMeasuredWidth() - hm.L((((this.M4 + 2) * this.S1) + (this.J + 23)) + 3);
                                                                                                s67 s67Var21 = this.g1;
                                                                                                if (s67Var21.b2) {
                                                                                                    J2 = hm.Q(J2, (String) s67Var21.a2.get(0), measuredWidth3, this.b0);
                                                                                                }
                                                                                            }
                                                                                            CharSequence spannableStringBuilder5 = !(J2 instanceof SpannableStringBuilder) ? new SpannableStringBuilder(J2) : J2;
                                                                                            SpannableStringBuilder spannableStringBuilder6 = (SpannableStringBuilder) spannableStringBuilder5;
                                                                                            spannableStringBuilder6.insert(0, (CharSequence) " ");
                                                                                            spannableStringBuilder6.setSpan(new vg3(hm.L(((this.M4 + 2) * this.S1) + 3)), 0, 1, 33);
                                                                                            uw3.l(spannableStringBuilder6, brb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                            CharSequence charSequence33 = spannableStringBuilder5;
                                                                                            if (this.g1.r2()) {
                                                                                                CharSequence v14 = hm.v1(spannableStringBuilder6, this.g1.a2, this.K4);
                                                                                                charSequence33 = spannableStringBuilder5;
                                                                                                if (v14 != null) {
                                                                                                    charSequence33 = v14;
                                                                                                }
                                                                                            }
                                                                                            z3 = false;
                                                                                            charSequence31 = charSequence33;
                                                                                        }
                                                                                        charSequence8 = charSequence31;
                                                                                        if (this.g1.j3()) {
                                                                                            charSequence8 = charSequence31;
                                                                                            if (this.g1.m5()) {
                                                                                                this.y0 = true;
                                                                                                SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder(charSequence31);
                                                                                                spannableStringBuilder7.insert(0, (CharSequence) str2);
                                                                                                do2 do2Var = new do2(getContext().getDrawable(R.drawable.mini_forwarded).mutate());
                                                                                                do2Var.x = 0.9f;
                                                                                                spannableStringBuilder7.setSpan(do2Var, 0, 1, 0);
                                                                                                charSequence8 = spannableStringBuilder7;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    str2 = str5;
                                                                                }
                                                                                int i23 = -1;
                                                                                if (U2 == null) {
                                                                                    U2 = getMessageNameString();
                                                                                }
                                                                                String U3 = hm.U(U2);
                                                                                TLRPC.Chat chat9 = this.h2;
                                                                                if (chat9 != null && chat9.forum && !this.Q && !this.P) {
                                                                                    CharSequence i24 = ye7.t1(this.G0).h4.i(this.h2, this.g1, this.b0);
                                                                                    if (!TextUtils.isEmpty(i24)) {
                                                                                        SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder("-");
                                                                                        do2 do2Var2 = new do2(a.b.getDrawable(R.drawable.msg_mini_forumarrow).mutate());
                                                                                        if (!this.s2 && !rha.l1) {
                                                                                            i23 = brb.k9;
                                                                                        }
                                                                                        do2Var2.a(i23);
                                                                                        spannableStringBuilder8.setSpan(do2Var2, 0, 1, 0);
                                                                                        ?? spannableStringBuilder9 = new SpannableStringBuilder();
                                                                                        spannableStringBuilder9.append(U3).append((CharSequence) spannableStringBuilder8).append(i24);
                                                                                        str7 = spannableStringBuilder9;
                                                                                        SpannableStringBuilder T3 = T(i, str7, F1, false);
                                                                                        if (!this.P || ((this.s2 || rha.l1) && (this.K0 == 0 || T3.length() <= 0))) {
                                                                                            i6 = 0;
                                                                                        } else {
                                                                                            try {
                                                                                                kp4Var = new kp4(brb.k9, this.K4);
                                                                                                i6 = str7.length() + 1;
                                                                                            } catch (Exception e) {
                                                                                                e = e;
                                                                                                i6 = 0;
                                                                                            }
                                                                                            try {
                                                                                                T3.setSpan(kp4Var, 0, i6, 33);
                                                                                            } catch (Exception e2) {
                                                                                                e = e2;
                                                                                                fd4.f(e);
                                                                                                l = uw3.l(T3, brb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                                if (this.g1.r2()) {
                                                                                                }
                                                                                                if (this.S1 > 0) {
                                                                                                }
                                                                                                charSequence12 = l;
                                                                                                str8 = str7;
                                                                                                z3 = false;
                                                                                                charSequence14 = charSequence12;
                                                                                                str10 = str8;
                                                                                                if (this.L0 == 0) {
                                                                                                }
                                                                                                CharSequence charSequence34 = charSequence14;
                                                                                                charSequence4 = charSequence2;
                                                                                                charSequence5 = charSequence34;
                                                                                                z16 = z3;
                                                                                                i4 = i3;
                                                                                                L0 = str12;
                                                                                                z5 = z18;
                                                                                                str27 = null;
                                                                                                if (!this.y0) {
                                                                                                }
                                                                                                if (TextUtils.isEmpty(this.J0)) {
                                                                                                }
                                                                                                str13 = "";
                                                                                                s67Var4 = this.g1;
                                                                                                if (s67Var4 != null) {
                                                                                                }
                                                                                                this.R2 = false;
                                                                                                this.S2 = false;
                                                                                                this.T2 = s67Var4 == null && s67Var4.n4() && this.I0 == aec.h(this.G0).e();
                                                                                                z7 = false;
                                                                                                this.H3 = false;
                                                                                                this.c4 = false;
                                                                                                this.d4 = false;
                                                                                                this.e4 = false;
                                                                                                this.u3 = false;
                                                                                                str14 = str3;
                                                                                                str15 = str14;
                                                                                                this.Q2 = z7;
                                                                                                t1 = ye7.t1(this.G0);
                                                                                                if (this.k1 == 0) {
                                                                                                }
                                                                                                str16 = str13;
                                                                                                str17 = this.M0;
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
                                                                                                if (M()) {
                                                                                                }
                                                                                                if (nd6.a0) {
                                                                                                }
                                                                                                if (this.H2) {
                                                                                                }
                                                                                                if (this.T2) {
                                                                                                }
                                                                                                if (this.a1) {
                                                                                                }
                                                                                                if (!this.m4) {
                                                                                                }
                                                                                                if (z11) {
                                                                                                }
                                                                                                if (this.l4) {
                                                                                                }
                                                                                                L7 = this.z2 - hm.L(12.0f);
                                                                                                if (L7 < 0) {
                                                                                                }
                                                                                                if (charSequence16 instanceof String) {
                                                                                                }
                                                                                                if (this.E2) {
                                                                                                }
                                                                                                float f10 = L7;
                                                                                                this.S = brb.A0[this.F0 ? 1 : 0].measureText(charSequence16.toString()) > f10;
                                                                                                if (!this.R) {
                                                                                                }
                                                                                                CharSequence l3 = uw3.l(charSequence16, brb.A0[this.F0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                                s67 s67Var22 = this.g1;
                                                                                                if (s67Var22 == null) {
                                                                                                }
                                                                                                if (this.R) {
                                                                                                }
                                                                                                this.C2 = (this.E2 || !staticLayout3.isRtlCharAt(0)) ? 0.0f : -hm.L(f3);
                                                                                                this.D2 = this.A2.isRtlCharAt(0);
                                                                                                this.q3 = hn.update(0, (View) this, this.q3, this.A2);
                                                                                                if (this.s2) {
                                                                                                }
                                                                                                f4 = 39.0f;
                                                                                                f5 = 8.0f;
                                                                                                f6 = 13.0f;
                                                                                                L = hm.L(11.0f);
                                                                                                this.r3 = hm.L(32.0f);
                                                                                                this.N2 = hm.L(13.0f);
                                                                                                this.v3 = hm.L(42.33f);
                                                                                                this.D3 = hm.L(43.0f);
                                                                                                this.N3 = hm.L(42.33f);
                                                                                                this.X2 = hm.L(13.0f);
                                                                                                int measuredWidth4 = getMeasuredWidth() - hm.L(this.J + 21);
                                                                                                if (nd6.a0) {
                                                                                                }
                                                                                                this.v0.F.set(L2, L, hm.L(56.0f) + L2, hm.L(56.0f) + L);
                                                                                                i11 = 0;
                                                                                                while (true) {
                                                                                                    imageReceiverArr = this.W1;
                                                                                                    if (i11 < imageReceiverArr.length) {
                                                                                                    }
                                                                                                    imageReceiverArr[i11].i0(((this.M4 + 2) * i11) + L3, ((hm.L(31.0f) + L) + (this.R ? hm.L(20.0f) : 0)) - ((this.s2 || rha.l1 || (t1dVar = this.u0) == null || t1dVar.D()) ? 0 : hm.L(9.0f)), hm.L(18.0f), hm.L(18.0f));
                                                                                                    i11++;
                                                                                                }
                                                                                                i12 = measuredWidth4;
                                                                                                i13 = L;
                                                                                                if (nd6.a0) {
                                                                                                }
                                                                                                if (this.R) {
                                                                                                }
                                                                                                if (!this.s2) {
                                                                                                }
                                                                                                this.N2 -= hm.L(6.0f);
                                                                                                this.X2 -= hm.L(6.0f);
                                                                                                if (getIsPinned()) {
                                                                                                }
                                                                                                if (this.u3) {
                                                                                                }
                                                                                                if (this.u3) {
                                                                                                }
                                                                                                this.I3 = z12;
                                                                                                if (z12) {
                                                                                                }
                                                                                                if (z16) {
                                                                                                }
                                                                                                max = Math.max(hm.L(12.0f), i12);
                                                                                                this.h3 = hm.L((!this.s2 || rha.l1) ? 58.0f : 62.0f);
                                                                                                if (!this.s2) {
                                                                                                }
                                                                                                this.h3 -= hm.L(!Z() ? 10.0f : 12.0f);
                                                                                                Z2 = Z();
                                                                                                boolean z25 = this.s2;
                                                                                                if (!Z2) {
                                                                                                }
                                                                                                if (this.R) {
                                                                                                }
                                                                                                this.o3 = hn.update(0, (View) this, this.o3, this.t3);
                                                                                                if (TextUtils.isEmpty(str19)) {
                                                                                                }
                                                                                                this.p3 = hn.update(0, (View) this, this.p3, this.i3);
                                                                                                if (!TextUtils.isEmpty(charSequence15)) {
                                                                                                }
                                                                                                if (charSequence17 instanceof Spannable) {
                                                                                                }
                                                                                                if (this.s2) {
                                                                                                }
                                                                                                this.b0 = brb.E0[this.F0 ? 1 : 0];
                                                                                                charSequence21 = charSequence18;
                                                                                                charSequence22 = null;
                                                                                                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                                                                                                if (this.s2) {
                                                                                                }
                                                                                                if (this.S1 > 0) {
                                                                                                }
                                                                                                int i25 = max;
                                                                                                TextPaint textPaint6 = this.b0;
                                                                                                float L9 = hm.L(1.0f);
                                                                                                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                                                                                this.f3 = i3b.b(charSequence21, textPaint6, i25, L9, i25, charSequence22 == null ? 1 : 2);
                                                                                                max = i25;
                                                                                                this.j3.addAll(this.k3);
                                                                                                this.k3.clear();
                                                                                                b2 = 3;
                                                                                                isa.b(this, this.f3, -2, -2, this.j3, this.k3);
                                                                                                this.n3 = hn.update(0, (View) this, this.n3, this.f3);
                                                                                                z13 = nd6.a0;
                                                                                                StaticLayout staticLayout4 = this.A2;
                                                                                                if (z13) {
                                                                                                }
                                                                                                staticLayout2 = this.g3;
                                                                                                if (staticLayout2 != null) {
                                                                                                }
                                                                                                n0();
                                                                                            }
                                                                                        }
                                                                                        l = uw3.l(T3, brb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                        if (this.g1.r2() && (v1 = hm.v1(l, this.g1.a2, this.K4)) != null) {
                                                                                            l = v1;
                                                                                        }
                                                                                        if (this.S1 > 0) {
                                                                                            if (!(l instanceof SpannableStringBuilder)) {
                                                                                                l = new SpannableStringBuilder(l);
                                                                                            }
                                                                                            SpannableStringBuilder spannableStringBuilder10 = (SpannableStringBuilder) l;
                                                                                            if (i6 >= spannableStringBuilder10.length()) {
                                                                                                spannableStringBuilder10.append((CharSequence) " ");
                                                                                                spannableStringBuilder10.setSpan(new vg3(hm.L(((this.M4 + 2) * this.S1) + 3)), spannableStringBuilder10.length() - 1, spannableStringBuilder10.length(), 33);
                                                                                            } else {
                                                                                                spannableStringBuilder10.insert(i6, (CharSequence) " ");
                                                                                                spannableStringBuilder10.setSpan(new vg3(hm.L(((this.M4 + 2) * this.S1) + 3)), i6, i6 + 1, 33);
                                                                                            }
                                                                                        }
                                                                                        charSequence12 = l;
                                                                                        str8 = str7;
                                                                                        z3 = false;
                                                                                        charSequence14 = charSequence12;
                                                                                        str10 = str8;
                                                                                        if (this.L0 == 0) {
                                                                                            str12 = P();
                                                                                        } else if (this.K0 != 0) {
                                                                                            str12 = O();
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
                                                                                str7 = U3;
                                                                                SpannableStringBuilder T32 = T(i, str7, F1, false);
                                                                                if (this.P) {
                                                                                }
                                                                                i6 = 0;
                                                                                l = uw3.l(T32, brb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), false);
                                                                                if (this.g1.r2()) {
                                                                                    l = v1;
                                                                                }
                                                                                if (this.S1 > 0) {
                                                                                }
                                                                                charSequence12 = l;
                                                                                str8 = str7;
                                                                                z3 = false;
                                                                                charSequence14 = charSequence12;
                                                                                str10 = str8;
                                                                                if (this.L0 == 0) {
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
                                                                                s67 s67Var23 = this.g1;
                                                                                TLRPC.MessageAction messageAction = s67Var23.k.action;
                                                                                if (messageAction instanceof TLRPC.TL_messageActionPhoneCall) {
                                                                                    boolean O3 = s67Var23.O3();
                                                                                    boolean z26 = ((TLRPC.TL_messageActionPhoneCall) messageAction).video;
                                                                                    charSequence13 = O3 ? eh3.a(z26 ? R.drawable.dialog_media_outgoing_video_call_20 : R.drawable.dialog_media_outgoing_call_20, charSequence, false) : eh3.a(z26 ? R.drawable.dialog_media_incoming_video_call_20 : R.drawable.dialog_media_incoming_call_20, charSequence, false);
                                                                                } else if (de2.V(this.h2) && (this.g1.k.action instanceof TLRPC.TL_messageActionChannelMigrateFrom)) {
                                                                                    charSequence13 = "";
                                                                                    z17 = false;
                                                                                } else {
                                                                                    CharSequence charSequence36 = this.g1.w;
                                                                                    charSequence13 = charSequence36;
                                                                                    if (charSequence36 == null) {
                                                                                        charSequence13 = charSequence;
                                                                                    }
                                                                                }
                                                                                this.b0 = brb.G0[this.F0 ? 1 : 0];
                                                                                charSequence8 = charSequence13;
                                                                                if (this.g1.D == 21) {
                                                                                    l0();
                                                                                    charSequence8 = y(charSequence13);
                                                                                }
                                                                            }
                                                                        } else {
                                                                            O = O();
                                                                        }
                                                                        charSequence12 = O;
                                                                        str8 = null;
                                                                        z3 = false;
                                                                        charSequence14 = charSequence12;
                                                                        str10 = str8;
                                                                        if (this.L0 == 0) {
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
                                                                    if (this.L0 == 0) {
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
                                                                if (this.L0 == 0) {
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
                                                            if (this.L0 == 0) {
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
                                                chat2 = N0;
                                                str4 = "";
                                                z6 = false;
                                                if (z6) {
                                                }
                                                str10 = null;
                                                charSequence14 = charSequence8;
                                                if (this.L0 == 0) {
                                                }
                                                CharSequence charSequence342222222 = charSequence14;
                                                charSequence4 = charSequence2;
                                                charSequence5 = charSequence342222222;
                                                z16 = z3;
                                                i4 = i3;
                                                L0 = str12;
                                                z5 = z18;
                                                str27 = null;
                                            } else if (this.L0 != 0) {
                                                Z = P();
                                            } else if (this.K0 != 0) {
                                                Z = O();
                                            } else {
                                                TLRPC.EncryptedChat encryptedChat2 = this.i2;
                                                if (encryptedChat2 != null) {
                                                    this.b0 = brb.G0[this.F0 ? 1 : 0];
                                                    if (encryptedChat2 instanceof TLRPC.TL_encryptedChatRequested) {
                                                        Z = nd6.L0(2131751062);
                                                    } else if (encryptedChat2 instanceof TLRPC.TL_encryptedChatWaiting) {
                                                        Z = nd6.Z(2131753718, nec.j(this.g2));
                                                    } else if (encryptedChat2 instanceof TLRPC.TL_encryptedChatDiscarded) {
                                                        Z = nd6.L0(2131751061);
                                                    } else if (encryptedChat2 instanceof TLRPC.TL_encryptedChat) {
                                                        Z = encryptedChat2.admin_id == aec.h(this.G0).e() ? nd6.Z(2131751073, nec.j(this.g2)) : nd6.L0(2131751074);
                                                    }
                                                } else if (this.k1 == 3 && nec.D(this.g2)) {
                                                    bl3 bl3Var2 = this.E4;
                                                    int i26 = (bl3Var2 == null || !bl3Var2.P0) ? 2131745592 : 2131745591;
                                                    charSequence4 = charSequence2;
                                                    charSequence5 = nd6.L0(i26);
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
                                    this.m2 = null;
                                    this.l2 = false;
                                    charSequence5 = this.J0;
                                    this.b0 = brb.E0[this.F0 ? 1 : 0];
                                    L0 = null;
                                    str3 = null;
                                    z5 = z18;
                                    charSequence4 = "";
                                    i4 = -1;
                                }
                                if (!this.y0 && !Y() && !Z() && !W() && this.m2 == null && (s67Var5 = this.g1) != null && (message2 = s67Var5.k) != null && (message2.action instanceof TLRPC.TL_messageActionStarGift)) {
                                    this.z0 = true;
                                    SpannableStringBuilder spannableStringBuilder11 = new SpannableStringBuilder(charSequence5);
                                    spannableStringBuilder11.insert(0, (CharSequence) str2);
                                    do2 do2Var3 = new do2(getContext().getDrawable(R.drawable.mini_gift).mutate());
                                    do2Var3.I = 1.25f;
                                    do2Var3.J = 1.25f;
                                    do2Var3.H = 0.9f;
                                    do2Var3.x = 0.9f;
                                    spannableStringBuilder11.setSpan(do2Var3, 0, 1, 0);
                                    tL_textWithEntities = ((TLRPC.TL_messageActionStarGift) this.g1.k.action).message;
                                    if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                                        this.b0 = brb.E0[this.F0 ? 1 : 0];
                                    }
                                    charSequence5 = spannableStringBuilder11;
                                }
                                if (TextUtils.isEmpty(this.J0)) {
                                    if (this.m2 != null) {
                                        str13 = nd6.e1(r6.date);
                                    } else {
                                        int i27 = this.S0;
                                        if (i27 != 0) {
                                            str13 = nd6.e1(i27);
                                        } else {
                                            if (this.g1 != null) {
                                                str13 = nd6.e1(r6.k.date);
                                            }
                                        }
                                    }
                                    s67Var4 = this.g1;
                                    if (s67Var4 != null || this.s0) {
                                        this.R2 = false;
                                        this.S2 = false;
                                        this.T2 = s67Var4 == null && s67Var4.n4() && this.I0 == aec.h(this.G0).e();
                                        z7 = false;
                                        this.H3 = false;
                                        this.c4 = false;
                                        this.d4 = false;
                                        this.e4 = false;
                                        this.u3 = false;
                                        str14 = str3;
                                        str15 = str14;
                                    } else {
                                        if (this.K0 != 0) {
                                            int i28 = this.T0;
                                            int i29 = this.V0;
                                            int i30 = i28 + i29;
                                            if (i30 <= 0) {
                                                z10 = false;
                                                this.H3 = false;
                                                this.c4 = false;
                                                str25 = str3;
                                                str24 = str25;
                                            } else if (i28 > i29) {
                                                this.H3 = true;
                                                z10 = false;
                                                this.c4 = false;
                                                str24 = String.format(str, Integer.valueOf(i30));
                                                str25 = str3;
                                            } else {
                                                z10 = false;
                                                this.H3 = false;
                                                this.c4 = true;
                                                str25 = String.format(str, Integer.valueOf(i30));
                                                str24 = str3;
                                            }
                                            this.d4 = z10;
                                            this.e4 = z10;
                                        } else {
                                            String str34 = str;
                                            if (this.i1) {
                                                this.H3 = false;
                                                z17 = false;
                                                str22 = str3;
                                                z8 = true;
                                            } else {
                                                int i31 = this.T0;
                                                z8 = true;
                                                if (i31 != 0) {
                                                    this.H3 = true;
                                                    str22 = String.format(str34, Integer.valueOf(i31));
                                                } else if (this.U0) {
                                                    this.H3 = true;
                                                    str22 = "";
                                                } else {
                                                    this.H3 = false;
                                                    str22 = str3;
                                                }
                                            }
                                            if (this.V0 != 0) {
                                                this.c4 = z8;
                                                str23 = "@";
                                            } else {
                                                this.c4 = false;
                                                str23 = str3;
                                            }
                                            this.d4 = this.W0 > 0;
                                            this.e4 = this.X0 > 0;
                                            str24 = str22;
                                            str25 = str23;
                                        }
                                        if (this.g1.N3() && this.m2 == null && z17) {
                                            s67 s67Var24 = this.g1;
                                            if (!(s67Var24.k.action instanceof TLRPC.TL_messageActionHistoryClear)) {
                                                if (s67Var24.n4()) {
                                                    z9 = false;
                                                    this.R2 = false;
                                                    this.S2 = false;
                                                    this.T2 = true;
                                                    this.u3 = false;
                                                } else {
                                                    z9 = false;
                                                    if (this.g1.m4()) {
                                                        this.R2 = false;
                                                        this.S2 = false;
                                                        this.T2 = false;
                                                        this.u3 = true;
                                                        this.H3 = false;
                                                        this.c4 = false;
                                                    } else if (this.g1.p4()) {
                                                        TLRPC.TL_forumTopic tL_forumTopic = this.O;
                                                        if (tL_forumTopic != null) {
                                                            this.R2 = tL_forumTopic.read_outbox_max_id >= this.g1.e1();
                                                        } else if (this.O0) {
                                                            int i32 = this.I4;
                                                            this.R2 = (i32 > 0 && i32 >= this.g1.e1()) || !this.g1.E4() || (de2.T(this.h2) && !this.h2.megagroup);
                                                        } else {
                                                            this.R2 = !this.g1.E4() || (de2.T(this.h2) && !this.h2.megagroup);
                                                        }
                                                        this.S2 = true;
                                                        z9 = false;
                                                        this.T2 = false;
                                                        this.u3 = false;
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
                                        this.R2 = false;
                                        this.S2 = false;
                                        this.T2 = false;
                                        this.u3 = false;
                                        str15 = str25;
                                        str14 = str24;
                                        z7 = z9;
                                    }
                                    this.Q2 = z7;
                                    t1 = ye7.t1(this.G0);
                                    if (this.k1 == 0 && t1.H2(this.I0, true)) {
                                        this.A3 = true;
                                        this.Q2 = true;
                                        i8 = t1.t2;
                                        if (i8 != 0) {
                                            str13 = nd6.L0(2131743404);
                                        } else if (i8 == 1) {
                                            str13 = nd6.N0("PsaType_" + t1.v2);
                                            if (TextUtils.isEmpty(str13)) {
                                                str13 = nd6.L0(2131746288);
                                            }
                                            if (!TextUtils.isEmpty(t1.u2)) {
                                                charSequence5 = t1.u2;
                                                this.S1 = 0;
                                            }
                                        }
                                    }
                                    str16 = str13;
                                    str17 = this.M0;
                                    if (str17 == null) {
                                        if (this.K0 == 0) {
                                            TLRPC.Chat chat10 = this.h2;
                                            if (chat10 != null) {
                                                if (this.P) {
                                                    Drawable[] drawableArr = this.i0;
                                                    ?? r6 = drawableArr;
                                                    if (drawableArr == null) {
                                                        Drawable[] drawableArr2 = new Drawable[1];
                                                        this.i0 = drawableArr2;
                                                        r6 = drawableArr2;
                                                    }
                                                    r6[0] = str3;
                                                    k = ye7.t1(this.G0).h4.j(this.h2, this.g1, this.b0, this.i0);
                                                    if (k == null) {
                                                        str18 = L0;
                                                        U = "";
                                                        if (U != null && U.length() == 0) {
                                                            U = nd6.L0(2131749050);
                                                        }
                                                        charSequence15 = charSequence4;
                                                        str19 = str27;
                                                        i7 = i4;
                                                        charSequence16 = U;
                                                        charSequence17 = charSequence5;
                                                        str27 = str15;
                                                        charSequence18 = str18;
                                                        str20 = str14;
                                                    }
                                                } else if (this.Q) {
                                                    Drawable[] drawableArr3 = this.i0;
                                                    ?? r62 = drawableArr3;
                                                    if (drawableArr3 == null) {
                                                        Drawable[] drawableArr4 = new Drawable[1];
                                                        this.i0 = drawableArr4;
                                                        r62 = drawableArr4;
                                                    }
                                                    r62[0] = str3;
                                                    boolean z27 = this.h0;
                                                    TLRPC.TL_forumTopic tL_forumTopic2 = this.O;
                                                    k = z27 ? up4.k(tL_forumTopic2, brb.A0[this.F0 ? 1 : 0], r62) : hm.U(tL_forumTopic2.title);
                                                } else {
                                                    if (!chat10.monoforum || chat10.linked_monoforum_id == 0) {
                                                        str18 = L0;
                                                        U = hm.U(chat10.title);
                                                    } else {
                                                        TLRPC.Chat N02 = ye7.t1(this.G0).N0(Long.valueOf(this.h2.linked_monoforum_id));
                                                        if (N02 != null) {
                                                            ?? spannableStringBuilder12 = new SpannableStringBuilder(hm.U(N02.title));
                                                            spannableStringBuilder12.append(" ");
                                                            int length4 = spannableStringBuilder12.length();
                                                            spannableStringBuilder12.append(nd6.L0(2131748069));
                                                            str18 = L0;
                                                            spannableStringBuilder12.setSpan(new qg4(nd6.L0(2131748069), brb.y6, this.K4), length4, spannableStringBuilder12.length(), 33);
                                                            str21 = spannableStringBuilder12;
                                                        } else {
                                                            str18 = L0;
                                                            str21 = hm.U(this.h2.title);
                                                        }
                                                        U = str21;
                                                    }
                                                    if (U != null) {
                                                        U = nd6.L0(2131749050);
                                                    }
                                                    charSequence15 = charSequence4;
                                                    str19 = str27;
                                                    i7 = i4;
                                                    charSequence16 = U;
                                                    charSequence17 = charSequence5;
                                                    str27 = str15;
                                                    charSequence18 = str18;
                                                    str20 = str14;
                                                }
                                                str18 = L0;
                                                U = k;
                                                if (U != null) {
                                                }
                                                charSequence15 = charSequence4;
                                                str19 = str27;
                                                i7 = i4;
                                                charSequence16 = U;
                                                charSequence17 = charSequence5;
                                                str27 = str15;
                                                charSequence18 = str18;
                                                str20 = str14;
                                            } else {
                                                str18 = L0;
                                                TLRPC.User user6 = this.g2;
                                                if (user6 != null) {
                                                    if (nec.B(user6)) {
                                                        U = nd6.L0(2131745961);
                                                    } else if (nec.u(this.g2)) {
                                                        U = nd6.L0(2131754213);
                                                    } else if (!nec.D(this.g2) || this.r0) {
                                                        if (this.Q) {
                                                            Drawable[] drawableArr5 = this.i0;
                                                            ?? r0 = drawableArr5;
                                                            if (drawableArr5 == null) {
                                                                Drawable[] drawableArr6 = new Drawable[1];
                                                                this.i0 = drawableArr6;
                                                                r0 = drawableArr6;
                                                            }
                                                            r0[0] = str3;
                                                            boolean z28 = this.h0;
                                                            TLRPC.TL_forumTopic tL_forumTopic3 = this.O;
                                                            U = z28 ? up4.k(tL_forumTopic3, brb.A0[this.F0 ? 1 : 0], r0) : hm.U(tL_forumTopic3.title);
                                                        } else {
                                                            U = hm.U(nec.r(this.g2));
                                                        }
                                                    } else if (this.s0) {
                                                        U = nd6.L0(2131748025);
                                                    } else if (this.v2) {
                                                        U = nd6.L0(2131750432);
                                                    } else {
                                                        if (this.k1 == 3) {
                                                            this.A3 = true;
                                                        }
                                                        U = nd6.L0(2131745597);
                                                    }
                                                    if (U != null) {
                                                    }
                                                    charSequence15 = charSequence4;
                                                    str19 = str27;
                                                    i7 = i4;
                                                    charSequence16 = U;
                                                    charSequence17 = charSequence5;
                                                    str27 = str15;
                                                    charSequence18 = str18;
                                                    str20 = str14;
                                                }
                                                U = "";
                                                if (U != null) {
                                                }
                                                charSequence15 = charSequence4;
                                                str19 = str27;
                                                i7 = i4;
                                                charSequence16 = U;
                                                charSequence17 = charSequence5;
                                                str27 = str15;
                                                charSequence18 = str18;
                                                str20 = str14;
                                            }
                                            if (z5) {
                                                TextPaint timeTextPaint = getTimeTextPaint();
                                                int ceil = (int) Math.ceil(timeTextPaint.measureText(str16));
                                                this.O2 = new StaticLayout(str16, timeTextPaint, ceil, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                i9 = hm.L(getIsPinned() ? 24.0f : 0.0f) + ceil;
                                                if (nd6.a0) {
                                                    this.M2 = hm.L(15.0f);
                                                } else {
                                                    this.M2 = ow6.x(15.0f, getMeasuredWidth(), i9);
                                                }
                                            } else {
                                                this.O2 = str3;
                                                this.M2 = 0;
                                                i9 = 0;
                                            }
                                            if (M()) {
                                                boolean z29 = nd6.a0;
                                                int i33 = this.M2;
                                                if (z29) {
                                                    this.P2 = hm.L(4.0f) + i33 + i9;
                                                } else {
                                                    this.P2 = (i33 - brb.a1.getIntrinsicWidth()) - hm.L(4.0f);
                                                }
                                                i10 = brb.a1.getIntrinsicWidth() + hm.L(4.0f);
                                                i9 += i10;
                                            } else {
                                                i10 = 0;
                                            }
                                            if (nd6.a0) {
                                                x = ow6.x(this.J + 13, getMeasuredWidth() - this.y2, i9);
                                                this.z2 = x;
                                                this.y2 += i9;
                                            } else {
                                                x = ow6.x(22.0f, getMeasuredWidth() - this.y2, i9);
                                                this.z2 = x;
                                            }
                                            if (this.H2) {
                                                this.z2 = x - (brb.Z0.getIntrinsicWidth() + hm.L(nd6.a0 ? 8.0f : 4.0f));
                                            }
                                            if (this.T2) {
                                                int L10 = hm.L(5.0f) + brb.W0.getIntrinsicWidth();
                                                this.z2 -= L10;
                                                boolean z30 = nd6.a0;
                                                int i34 = this.M2;
                                                if (z30) {
                                                    this.W2 = hm.L(5.0f) + i34 + i9;
                                                    this.y2 += L10;
                                                } else {
                                                    this.W2 = (i34 - i10) - L10;
                                                }
                                            } else if (this.S2) {
                                                int L11 = hm.L(5.0f) + brb.S0.getIntrinsicWidth();
                                                int i35 = this.z2 - L11;
                                                this.z2 = i35;
                                                if (this.R2) {
                                                    this.z2 = mk9.f(8.0f, brb.V0.getIntrinsicWidth(), i35);
                                                    boolean z31 = nd6.a0;
                                                    int i36 = this.M2;
                                                    if (z31) {
                                                        int L12 = hm.L(5.0f) + i36 + i9;
                                                        this.U2 = L12;
                                                        this.Y2 = hm.L(5.5f) + L12;
                                                        this.y2 = b10.A(8.0f, brb.V0.getIntrinsicWidth() + L11, this.y2);
                                                    } else {
                                                        int i37 = (i36 - i10) - L11;
                                                        this.Y2 = i37;
                                                        this.U2 = i37 - hm.L(5.5f);
                                                    }
                                                } else {
                                                    boolean z32 = nd6.a0;
                                                    int i38 = this.M2;
                                                    if (z32) {
                                                        this.V2 = hm.L(5.0f) + i38 + i9;
                                                        this.y2 += L11;
                                                    } else {
                                                        this.V2 = (i38 - i10) - L11;
                                                    }
                                                }
                                            }
                                            z11 = (!this.a1 || this.R0 || this.c1 || this.d1 > 0.0f) && !this.k4 && ((b = this.q4) == 0 || b == 3);
                                            if (!this.m4 && this.o4.c() != null) {
                                                int L13 = hm.L(36.0f);
                                                if (z11) {
                                                    L13 += brb.b1.getIntrinsicWidth() + hm.L(6.0f);
                                                }
                                                this.z2 -= L13;
                                                if (nd6.a0) {
                                                    this.y2 += L13;
                                                }
                                            } else if (z11) {
                                                int intrinsicWidth = brb.b1.getIntrinsicWidth() + hm.L(6.0f);
                                                if (this.m4) {
                                                    intrinsicWidth += hm.L(36.0f);
                                                } else if (this.q4 == 3) {
                                                    intrinsicWidth += brb.h1.getIntrinsicWidth() + hm.L(6.0f);
                                                }
                                                this.z2 -= intrinsicWidth;
                                                if (nd6.a0) {
                                                    this.y2 += intrinsicWidth;
                                                }
                                            } else if (this.k4) {
                                                int intrinsicWidth2 = brb.e1.getIntrinsicWidth() + hm.L(6.0f);
                                                this.z2 -= intrinsicWidth2;
                                                if (nd6.a0) {
                                                    this.y2 += intrinsicWidth2;
                                                }
                                            } else if (this.m4) {
                                                int L14 = hm.L(36.0f);
                                                this.z2 -= L14;
                                                if (nd6.a0) {
                                                    this.y2 += L14;
                                                }
                                            } else if (this.q4 != 0) {
                                                int L15 = hm.L(6.0f);
                                                byte b4 = this.q4;
                                                int intrinsicWidth3 = (b4 != 1 ? b4 != 3 ? brb.g1 : brb.h1 : brb.f1).getIntrinsicWidth() + L15;
                                                this.z2 -= intrinsicWidth3;
                                                if (nd6.a0) {
                                                    this.y2 += intrinsicWidth3;
                                                }
                                            }
                                            if (this.l4) {
                                                this.z2 -= hm.L(21.0f);
                                            }
                                            L7 = this.z2 - hm.L(12.0f);
                                            if (L7 < 0) {
                                                L7 = 0;
                                            }
                                            if (charSequence16 instanceof String) {
                                                charSequence16 = ((String) charSequence16).replace(c, ' ');
                                            }
                                            if (this.E2) {
                                                f3 = 36.0f;
                                                try {
                                                    this.B2 = charSequence16.length() == TextUtils.ellipsize(charSequence16, brb.A0[this.F0 ? 1 : 0], (float) L7, TextUtils.TruncateAt.END).length();
                                                    L7 += hm.L(48.0f);
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    fd4.f(e);
                                                    this.q3 = hn.update(0, (View) this, this.q3, this.A2);
                                                    if (this.s2) {
                                                    }
                                                    f4 = 39.0f;
                                                    f5 = 8.0f;
                                                    f6 = 13.0f;
                                                    L = hm.L(11.0f);
                                                    this.r3 = hm.L(32.0f);
                                                    this.N2 = hm.L(13.0f);
                                                    this.v3 = hm.L(42.33f);
                                                    this.D3 = hm.L(43.0f);
                                                    this.N3 = hm.L(42.33f);
                                                    this.X2 = hm.L(13.0f);
                                                    int measuredWidth42 = getMeasuredWidth() - hm.L(this.J + 21);
                                                    if (nd6.a0) {
                                                    }
                                                    this.v0.F.set(L2, L, hm.L(56.0f) + L2, hm.L(56.0f) + L);
                                                    i11 = 0;
                                                    while (true) {
                                                        imageReceiverArr = this.W1;
                                                        if (i11 < imageReceiverArr.length) {
                                                        }
                                                        imageReceiverArr[i11].i0(((this.M4 + 2) * i11) + L3, ((hm.L(31.0f) + L) + (this.R ? hm.L(20.0f) : 0)) - ((this.s2 || rha.l1 || (t1dVar = this.u0) == null || t1dVar.D()) ? 0 : hm.L(9.0f)), hm.L(18.0f), hm.L(18.0f));
                                                        i11++;
                                                    }
                                                    i12 = measuredWidth42;
                                                    i13 = L;
                                                    if (nd6.a0) {
                                                    }
                                                    if (this.R) {
                                                    }
                                                    if (!this.s2) {
                                                    }
                                                    this.N2 -= hm.L(6.0f);
                                                    this.X2 -= hm.L(6.0f);
                                                    if (getIsPinned()) {
                                                    }
                                                    if (this.u3) {
                                                    }
                                                    if (this.u3) {
                                                    }
                                                    this.I3 = z12;
                                                    if (z12) {
                                                    }
                                                    if (z16) {
                                                    }
                                                    max = Math.max(hm.L(12.0f), i12);
                                                    this.h3 = hm.L((!this.s2 || rha.l1) ? 58.0f : 62.0f);
                                                    if (!this.s2) {
                                                    }
                                                    this.h3 -= hm.L(!Z() ? 10.0f : 12.0f);
                                                    Z2 = Z();
                                                    boolean z252 = this.s2;
                                                    if (!Z2) {
                                                    }
                                                    if (this.R) {
                                                    }
                                                    this.o3 = hn.update(0, (View) this, this.o3, this.t3);
                                                    if (TextUtils.isEmpty(str19)) {
                                                    }
                                                    this.p3 = hn.update(0, (View) this, this.p3, this.i3);
                                                    if (!TextUtils.isEmpty(charSequence15)) {
                                                    }
                                                    if (charSequence17 instanceof Spannable) {
                                                    }
                                                    if (this.s2) {
                                                    }
                                                    this.b0 = brb.E0[this.F0 ? 1 : 0];
                                                    charSequence21 = charSequence18;
                                                    charSequence22 = null;
                                                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                                                    if (this.s2) {
                                                    }
                                                    if (this.S1 > 0) {
                                                    }
                                                    int i252 = max;
                                                    TextPaint textPaint62 = this.b0;
                                                    float L92 = hm.L(1.0f);
                                                    TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                                                    this.f3 = i3b.b(charSequence21, textPaint62, i252, L92, i252, charSequence22 == null ? 1 : 2);
                                                    max = i252;
                                                    this.j3.addAll(this.k3);
                                                    this.k3.clear();
                                                    b2 = 3;
                                                    isa.b(this, this.f3, -2, -2, this.j3, this.k3);
                                                    this.n3 = hn.update(0, (View) this, this.n3, this.f3);
                                                    z13 = nd6.a0;
                                                    StaticLayout staticLayout42 = this.A2;
                                                    if (z13) {
                                                    }
                                                    staticLayout2 = this.g3;
                                                    if (staticLayout2 != null) {
                                                    }
                                                    n0();
                                                }
                                            } else {
                                                f3 = 36.0f;
                                            }
                                            float f102 = L7;
                                            this.S = brb.A0[this.F0 ? 1 : 0].measureText(charSequence16.toString()) > f102;
                                            if (!this.R) {
                                                charSequence16 = TextUtils.ellipsize(charSequence16, brb.A0[this.F0 ? 1 : 0], f102, TextUtils.TruncateAt.END);
                                            }
                                            CharSequence l32 = uw3.l(charSequence16, brb.A0[this.F0 ? 1 : 0].getFontMetricsInt(), false);
                                            s67 s67Var222 = this.g1;
                                            CharSequence charSequence38 = (s67Var222 == null && s67Var222.r2() && (v13 = hm.v1(l32, this.g1.a2, this.K4)) != null) ? v13 : l32;
                                            if (this.R) {
                                                TextPaint textPaint7 = brb.A0[this.F0 ? 1 : 0];
                                                Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
                                                TextUtils.TruncateAt truncateAt3 = TextUtils.TruncateAt.END;
                                                staticLayout3 = i3b.b(charSequence38, textPaint7, L7, 0.0f, L7, 2);
                                                this.A2 = staticLayout3;
                                            } else {
                                                staticLayout3 = new StaticLayout(charSequence38, brb.A0[this.F0 ? 1 : 0], Math.max(L7, this.z2), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                this.A2 = staticLayout3;
                                            }
                                            this.C2 = (this.E2 || !staticLayout3.isRtlCharAt(0)) ? 0.0f : -hm.L(f3);
                                            this.D2 = this.A2.isRtlCharAt(0);
                                            this.q3 = hn.update(0, (View) this, this.q3, this.A2);
                                            if (this.s2 && !rha.l1) {
                                                int L16 = hm.L(9.0f);
                                                this.r3 = hm.L(31.0f);
                                                this.N2 = hm.L(f2);
                                                this.v3 = hm.L(38.0f);
                                                this.D3 = hm.L(39.0f);
                                                this.N3 = hm.L(this.Q ? 35.0f : 38.0f);
                                                this.X2 = hm.L(f);
                                                i12 = getMeasuredWidth() - hm.L((this.J + 20) - (nd6.a0 ? 0 : 12));
                                                if (nd6.a0) {
                                                    int L17 = hm.L(22.0f);
                                                    this.s3 = L17;
                                                    this.c3 = L17;
                                                    this.e3 = L17;
                                                    this.d3 = L17;
                                                    f4 = 39.0f;
                                                    L5 = getMeasuredWidth() - hm.L(this.I + 52);
                                                    f8 = 9.0f;
                                                    L6 = L5 - hm.L(((this.M4 + 2) * this.S1) + 9);
                                                } else {
                                                    f4 = 39.0f;
                                                    f8 = 9.0f;
                                                    int L18 = hm.L(this.J + 4);
                                                    this.s3 = L18;
                                                    this.c3 = L18;
                                                    this.e3 = L18;
                                                    this.d3 = L18;
                                                    L5 = hm.L(this.I);
                                                    L6 = hm.L(67.0f) + L5;
                                                }
                                                f6 = 13.0f;
                                                f5 = 8.0f;
                                                i13 = L16;
                                                this.v0.F.set(L5, L16, hm.L(52.0f) + L5, hm.L(52.0f) + i13);
                                                int i39 = 0;
                                                while (true) {
                                                    ImageReceiver[] imageReceiverArr3 = this.W1;
                                                    if (i39 >= imageReceiverArr3.length) {
                                                        break;
                                                    }
                                                    imageReceiverArr3[i39].i0(((this.M4 + 2) * i39) + L6, ((hm.L(30.0f) + i13) + (this.R ? hm.L(20.0f) : 0)) - ((this.s2 || rha.l1 || (t1dVar3 = this.u0) == null || t1dVar3.D()) ? 0 : hm.L(f8)), hm.L(this.M4), hm.L(this.M4));
                                                    i39++;
                                                }
                                            } else {
                                                f4 = 39.0f;
                                                f5 = 8.0f;
                                                f6 = 13.0f;
                                                L = hm.L(11.0f);
                                                this.r3 = hm.L(32.0f);
                                                this.N2 = hm.L(13.0f);
                                                this.v3 = hm.L(42.33f);
                                                this.D3 = hm.L(43.0f);
                                                this.N3 = hm.L(42.33f);
                                                this.X2 = hm.L(13.0f);
                                                int measuredWidth422 = getMeasuredWidth() - hm.L(this.J + 21);
                                                if (nd6.a0) {
                                                    int L19 = hm.L(this.J + 6);
                                                    this.s3 = L19;
                                                    this.c3 = L19;
                                                    this.e3 = L19;
                                                    this.d3 = L19;
                                                    L2 = hm.L(this.I);
                                                    L3 = hm.L(69.0f) + L2;
                                                } else {
                                                    int L20 = hm.L(f2);
                                                    this.s3 = L20;
                                                    this.c3 = L20;
                                                    this.e3 = L20;
                                                    this.d3 = L20;
                                                    L2 = getMeasuredWidth() - hm.L(this.I + 56);
                                                    L3 = L2 - hm.L(31.0f);
                                                }
                                                this.v0.F.set(L2, L, hm.L(56.0f) + L2, hm.L(56.0f) + L);
                                                i11 = 0;
                                                while (true) {
                                                    imageReceiverArr = this.W1;
                                                    if (i11 < imageReceiverArr.length) {
                                                        break;
                                                    }
                                                    imageReceiverArr[i11].i0(((this.M4 + 2) * i11) + L3, ((hm.L(31.0f) + L) + (this.R ? hm.L(20.0f) : 0)) - ((this.s2 || rha.l1 || (t1dVar = this.u0) == null || t1dVar.D()) ? 0 : hm.L(9.0f)), hm.L(18.0f), hm.L(18.0f));
                                                    i11++;
                                                }
                                                i12 = measuredWidth422;
                                                i13 = L;
                                            }
                                            if (nd6.a0) {
                                                this.Z2 = this.c3;
                                                this.a3 = getMeasuredWidth() - hm.L(64.0f);
                                            } else {
                                                this.a3 = getMeasuredWidth() - hm.L(this.J);
                                                this.Z2 = hm.L(64.0f);
                                            }
                                            if (this.R) {
                                                this.r3 = hm.L(20.0f) + this.r3;
                                            }
                                            if (((!this.s2 && !rha.l1) || Z()) && (t1dVar2 = this.u0) != null && !t1dVar2.D()) {
                                                this.N2 -= hm.L(6.0f);
                                                this.X2 -= hm.L(6.0f);
                                            }
                                            if (getIsPinned()) {
                                                if (nd6.a0) {
                                                    this.E3 = hm.L(14.0f);
                                                } else {
                                                    this.E3 = (getMeasuredWidth() - brb.j1.getIntrinsicWidth()) - hm.L(14.0f);
                                                }
                                            }
                                            if (this.u3) {
                                                int L21 = hm.L(29.0f);
                                                i12 -= L21;
                                                if (nd6.a0) {
                                                    this.w3 = hm.L(15.666f);
                                                    this.c3 += L21;
                                                    this.e3 += L21;
                                                    this.d3 += L21;
                                                    this.s3 += L21;
                                                } else {
                                                    this.w3 = getMeasuredWidth() - hm.L(36.3333f);
                                                }
                                                f7 = 25.0f;
                                            } else if (str20 != null || str27 != null || this.d4 || this.e4) {
                                                f7 = 25.0f;
                                                if (str20 != null) {
                                                    this.P3 = Math.max(hm.L(f5), (int) Math.ceil(brb.L0.measureText(str20)));
                                                    this.Y3 = new StaticLayout(str20, brb.L0, this.P3, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                                    int L22 = hm.L(f) + this.P3;
                                                    i12 -= L22;
                                                    if (nd6.a0) {
                                                        this.O3 = hm.L(15.666f);
                                                        this.c3 += L22;
                                                        this.e3 += L22;
                                                        this.d3 += L22;
                                                        this.s3 += L22;
                                                    } else {
                                                        this.O3 = um8.B(12.666f, this.P3, getMeasuredWidth() - hm.L(15.666f));
                                                    }
                                                    this.H3 = true;
                                                } else {
                                                    this.P3 = 0;
                                                }
                                                if (str27 != null) {
                                                    if (this.K0 != 0) {
                                                        this.i4 = Math.max(hm.L(f5), (int) Math.ceil(brb.L0.measureText(str27)));
                                                        this.j4 = new StaticLayout(str27, brb.L0, this.i4, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                                                    } else {
                                                        this.i4 = hm.L(f5);
                                                    }
                                                    int L23 = hm.L(f) + this.i4;
                                                    i12 -= L23;
                                                    if (nd6.a0) {
                                                        int L24 = hm.L(15.666f);
                                                        int i40 = this.P3;
                                                        this.f4 = L24 + (i40 != 0 ? i40 + hm.L(f) : 0);
                                                        this.c3 += L23;
                                                        this.e3 += L23;
                                                        this.d3 += L23;
                                                        this.s3 += L23;
                                                    } else {
                                                        int B = um8.B(12.666f, this.i4, getMeasuredWidth()) - hm.L(15.666f);
                                                        int i41 = this.P3;
                                                        this.f4 = B - (i41 != 0 ? i41 + hm.L(f) : 0);
                                                    }
                                                    this.c4 = true;
                                                } else {
                                                    this.i4 = 0;
                                                }
                                                if (this.d4) {
                                                    int L25 = hm.L(25.0f);
                                                    i12 -= L25;
                                                    if (nd6.a0) {
                                                        int L26 = hm.L(15.666f);
                                                        this.g4 = L26;
                                                        if (this.c4) {
                                                            int i42 = this.i4;
                                                            L26 += i42 != 0 ? i42 + hm.L(f) : 0;
                                                            this.g4 = L26;
                                                        }
                                                        if (this.H3) {
                                                            int i43 = this.P3;
                                                            this.g4 = L26 + (i43 != 0 ? i43 + hm.L(f) : 0);
                                                        }
                                                        this.c3 += L25;
                                                        this.e3 += L25;
                                                        this.d3 += L25;
                                                        this.s3 += L25;
                                                    } else {
                                                        int measuredWidth5 = getMeasuredWidth() - hm.L(36.332f);
                                                        this.g4 = measuredWidth5;
                                                        if (this.c4) {
                                                            int i44 = this.i4;
                                                            measuredWidth5 -= i44 != 0 ? i44 + hm.L(f) : 0;
                                                            this.g4 = measuredWidth5;
                                                        }
                                                        if (this.H3) {
                                                            int i45 = this.P3;
                                                            this.g4 = measuredWidth5 - (i45 != 0 ? i45 + hm.L(f) : 0);
                                                        }
                                                    }
                                                }
                                                if (this.e4) {
                                                    int L27 = hm.L(25.0f);
                                                    i12 -= L27;
                                                    if (nd6.a0) {
                                                        int L28 = hm.L(15.666f);
                                                        this.h4 = L28;
                                                        if (this.d4) {
                                                            L28 += hm.L(25.0f);
                                                            this.h4 = L28;
                                                        }
                                                        if (this.c4) {
                                                            int i46 = this.i4;
                                                            L28 += i46 != 0 ? i46 + hm.L(f) : 0;
                                                            this.h4 = L28;
                                                        }
                                                        if (this.H3) {
                                                            int i47 = this.P3;
                                                            this.h4 = L28 + (i47 != 0 ? i47 + hm.L(f) : 0);
                                                        }
                                                        this.c3 += L27;
                                                        this.e3 += L27;
                                                        this.d3 += L27;
                                                        this.s3 += L27;
                                                    } else {
                                                        int measuredWidth6 = getMeasuredWidth() - hm.L(36.332f);
                                                        this.h4 = measuredWidth6;
                                                        if (this.d4) {
                                                            measuredWidth6 -= hm.L(25.0f);
                                                            this.h4 = measuredWidth6;
                                                        }
                                                        if (this.c4) {
                                                            int i48 = this.i4;
                                                            measuredWidth6 -= i48 != 0 ? i48 + hm.L(f) : 0;
                                                            this.h4 = measuredWidth6;
                                                        }
                                                        if (this.H3) {
                                                            int i49 = this.P3;
                                                            this.h4 = measuredWidth6 - (i49 != 0 ? i49 + hm.L(f) : 0);
                                                        }
                                                    }
                                                }
                                            } else if (!this.K1 || Y() || Z() || W() || !nec.v(this.g2) || !this.g2.bot_has_main_app) {
                                                f7 = 25.0f;
                                                this.H3 = false;
                                                this.c4 = false;
                                            } else {
                                                setOpenBotButton(true);
                                                int L29 = (int) (hm.L(26.0f) + this.J1.c);
                                                int L30 = hm.L(f6);
                                                i12 -= L29;
                                                int L31 = (this.s2 || rha.l1) ? hm.L(40.0f) : this.Q ? hm.L(33.0f) : hm.L(f3);
                                                boolean z33 = nd6.a0;
                                                RectF rectF = this.I1;
                                                if (z33) {
                                                    int L32 = hm.L(f6);
                                                    f7 = 25.0f;
                                                    rectF.set(hm.L(f6), L31, L32 + L29, hm.L(28.0f) + L31);
                                                    int i50 = L29 + L30;
                                                    this.c3 += i50;
                                                    this.e3 += i50;
                                                    this.d3 += i50;
                                                    this.s3 += i50;
                                                } else {
                                                    rectF.set((getMeasuredWidth() - L29) - hm.L(f6), L31, getMeasuredWidth() - hm.L(f6), hm.L(28.0f) + L31);
                                                    f7 = 25.0f;
                                                }
                                                this.H3 = false;
                                                this.c4 = false;
                                            }
                                            z12 = this.u3 && this.H0 == null && !Y() && !Z() && !W() && (this.T0 > 0 || this.U0) && (s67Var8 = this.g1) != null && !s67Var8.O3() && (this.g1.k.action instanceof TLRPC.TL_messageActionGramTransfer);
                                            this.I3 = z12;
                                            if (z12) {
                                                int L33 = (this.H3 && this.M3) ? this.P3 + hm.L(f) : 0;
                                                if (this.c4 && this.M3) {
                                                    L33 = mk9.w(f, this.i4, L33);
                                                }
                                                if (this.d4) {
                                                    L33 += hm.L(f7);
                                                }
                                                if (this.e4) {
                                                    L33 += hm.L(f7);
                                                }
                                                if (this.F1) {
                                                    L33 = mk9.w(4.0f, (int) this.I1.width(), L33);
                                                }
                                                this.J3 = nd6.a0 ? hm.L(15.666f) + L33 : ow6.x(43.666f, getMeasuredWidth(), L33);
                                                i12 -= hm.L(32.0f);
                                                if (nd6.a0) {
                                                    this.c3 = hm.L(32.0f) + this.c3;
                                                    this.e3 = hm.L(32.0f) + this.e3;
                                                    this.d3 = hm.L(32.0f) + this.d3;
                                                    this.s3 = hm.L(32.0f) + this.s3;
                                                }
                                            }
                                            if (z16) {
                                                if (charSequence17 == null) {
                                                    charSequence17 = "";
                                                }
                                                int length5 = charSequence17.length();
                                                CharSequence charSequence39 = charSequence17;
                                                if (length5 > 150) {
                                                    charSequence39 = charSequence17.subSequence(0, op7.f2);
                                                }
                                                charSequence17 = uw3.l(((this.s2 || rha.l1) && !U() && charSequence18 == null) ? hm.T2(charSequence39) : hm.J2(charSequence39), brb.E0[this.F0 ? 1 : 0].getFontMetricsInt(), false);
                                                s67 s67Var25 = this.g1;
                                                if (s67Var25 != null && (v12 = hm.v1(charSequence17, s67Var25.a2, this.K4)) != null) {
                                                    charSequence17 = v12;
                                                }
                                            }
                                            max = Math.max(hm.L(12.0f), i12);
                                            this.h3 = hm.L((!this.s2 || rha.l1) ? 58.0f : 62.0f);
                                            if (((!this.s2 && !rha.l1) || Z()) && U()) {
                                                this.h3 -= hm.L(!Z() ? 10.0f : 12.0f);
                                            }
                                            Z2 = Z();
                                            boolean z2522 = this.s2;
                                            if (!Z2) {
                                                this.b3 = hm.L((z2522 || rha.l1) ? 34.0f : f4);
                                                int i51 = 0;
                                                while (true) {
                                                    ImageReceiver[] imageReceiverArr4 = this.W1;
                                                    if (i51 >= imageReceiverArr4.length) {
                                                        break;
                                                    }
                                                    imageReceiverArr4[i51].M0 = this.h3;
                                                    i51++;
                                                }
                                            } else if ((z2522 || rha.l1) && !U() && charSequence18 != null && (this.K0 == 0 || this.N0 == 1)) {
                                                try {
                                                    s67Var7 = this.g1;
                                                } catch (Exception e4) {
                                                    e = e4;
                                                }
                                                if (s67Var7 != null && s67Var7.r2()) {
                                                    CharSequence v15 = hm.v1(charSequence18, this.g1.a2, this.K4);
                                                    if (v15 != null) {
                                                        charSequence20 = v15;
                                                        TextPaint textPaint8 = brb.F0;
                                                        Layout.Alignment alignment4 = Layout.Alignment.ALIGN_NORMAL;
                                                        TextUtils.TruncateAt truncateAt4 = TextUtils.TruncateAt.END;
                                                        this.t3 = i3b.b(charSequence20, textPaint8, max, 0.0f, max, 1);
                                                        charSequence18 = charSequence20;
                                                        this.b3 = hm.L(51.0f);
                                                        L4 = (this.S || !this.Q) ? 0 : hm.L(20.0f);
                                                        i14 = 0;
                                                        while (true) {
                                                            imageReceiverArr2 = this.W1;
                                                            if (i14 >= imageReceiverArr2.length) {
                                                                break;
                                                            }
                                                            imageReceiverArr2[i14].M0 = hm.L(40.0f) + i13 + L4;
                                                            i14++;
                                                        }
                                                    }
                                                }
                                                charSequence20 = charSequence18;
                                                TextPaint textPaint82 = brb.F0;
                                                Layout.Alignment alignment42 = Layout.Alignment.ALIGN_NORMAL;
                                                TextUtils.TruncateAt truncateAt42 = TextUtils.TruncateAt.END;
                                                this.t3 = i3b.b(charSequence20, textPaint82, max, 0.0f, max, 1);
                                                charSequence18 = charSequence20;
                                                this.b3 = hm.L(51.0f);
                                                if (this.S) {
                                                }
                                                i14 = 0;
                                                while (true) {
                                                    imageReceiverArr2 = this.W1;
                                                    if (i14 >= imageReceiverArr2.length) {
                                                    }
                                                    imageReceiverArr2[i14].M0 = hm.L(40.0f) + i13 + L4;
                                                    i14++;
                                                }
                                            } else {
                                                this.t3 = null;
                                                if (this.s2 || rha.l1) {
                                                    this.b3 = hm.L(32.0f);
                                                    int L34 = (this.S && this.Q) ? hm.L(20.0f) : 0;
                                                    int i52 = 0;
                                                    while (true) {
                                                        ImageReceiver[] imageReceiverArr5 = this.W1;
                                                        if (i52 >= imageReceiverArr5.length) {
                                                            break;
                                                        }
                                                        imageReceiverArr5[i52].M0 = hm.L(21.0f) + i13 + L34;
                                                        i52++;
                                                    }
                                                } else {
                                                    this.b3 = hm.L(f4);
                                                }
                                            }
                                            if (this.R) {
                                                this.b3 = hm.L(20.0f) + this.b3;
                                            }
                                            this.o3 = hn.update(0, (View) this, this.o3, this.t3);
                                            if (TextUtils.isEmpty(str19)) {
                                                this.i3 = null;
                                            } else {
                                                this.i3 = new StaticLayout(TextUtils.ellipsize(uw3.l(str19, this.b0.getFontMetricsInt(), false), this.b0, max - hm.L(26.0f), TextUtils.TruncateAt.END), this.b0, max - hm.L(20.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                this.l3.addAll(this.m3);
                                                this.m3.clear();
                                                isa.c(this, this.i3, this.l3, this.m3);
                                            }
                                            this.p3 = hn.update(0, (View) this, this.p3, this.i3);
                                            if (!TextUtils.isEmpty(charSequence15)) {
                                                if ((this.s2 || rha.l1) && !U()) {
                                                    TextPaint textPaint9 = brb.G0[this.F0 ? 1 : 0];
                                                    Layout.Alignment alignment5 = Layout.Alignment.ALIGN_NORMAL;
                                                    float L35 = hm.L(1.0f);
                                                    TextUtils.TruncateAt truncateAt5 = TextUtils.TruncateAt.END;
                                                    this.g3 = i3b.b(charSequence15, textPaint9, max, L35, max, 1);
                                                } else {
                                                    int i53 = max;
                                                    try {
                                                        this.g3 = new StaticLayout(TextUtils.ellipsize(charSequence15, this.b0, max - hm.L(12.0f), TextUtils.TruncateAt.END), brb.G0[this.F0 ? 1 : 0], i53, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                                    } catch (Exception e5) {
                                                        e = e5;
                                                        max = i53;
                                                        fd4.f(e);
                                                        if (charSequence17 instanceof Spannable) {
                                                        }
                                                        if (this.s2) {
                                                        }
                                                        this.b0 = brb.E0[this.F0 ? 1 : 0];
                                                        charSequence21 = charSequence18;
                                                        charSequence22 = null;
                                                        Layout.Alignment alignment22 = Layout.Alignment.ALIGN_NORMAL;
                                                        if (this.s2) {
                                                        }
                                                        if (this.S1 > 0) {
                                                        }
                                                        int i2522 = max;
                                                        TextPaint textPaint622 = this.b0;
                                                        float L922 = hm.L(1.0f);
                                                        TextUtils.TruncateAt truncateAt22 = TextUtils.TruncateAt.END;
                                                        this.f3 = i3b.b(charSequence21, textPaint622, i2522, L922, i2522, charSequence22 == null ? 1 : 2);
                                                        max = i2522;
                                                        this.j3.addAll(this.k3);
                                                        this.k3.clear();
                                                        b2 = 3;
                                                        isa.b(this, this.f3, -2, -2, this.j3, this.k3);
                                                        this.n3 = hn.update(0, (View) this, this.n3, this.f3);
                                                        z13 = nd6.a0;
                                                        StaticLayout staticLayout422 = this.A2;
                                                        if (z13) {
                                                        }
                                                        staticLayout2 = this.g3;
                                                        if (staticLayout2 != null) {
                                                        }
                                                        n0();
                                                    }
                                                }
                                            }
                                            if (charSequence17 instanceof Spannable) {
                                                try {
                                                    Spannable spannable = (Spannable) charSequence17;
                                                    for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
                                                        if ((obj instanceof ClickableSpan) || (obj instanceof ql2) || ((this.L0 == 0 && !Y() && (obj instanceof bbc)) || (obj instanceof ml2) || (obj instanceof g49) || (obj instanceof f49) || ((obj instanceof StyleSpan) && ((StyleSpan) obj).getStyle() == 1))) {
                                                            spannable.removeSpan(obj);
                                                        }
                                                    }
                                                } catch (Exception e6) {
                                                    e = e6;
                                                    staticLayout = null;
                                                    b2 = 3;
                                                    this.f3 = staticLayout;
                                                    fd4.f(e);
                                                    this.n3 = hn.update(0, (View) this, this.n3, this.f3);
                                                    z13 = nd6.a0;
                                                    StaticLayout staticLayout4222 = this.A2;
                                                    if (z13) {
                                                    }
                                                    staticLayout2 = this.g3;
                                                    if (staticLayout2 != null) {
                                                    }
                                                    n0();
                                                }
                                            }
                                            if ((!this.s2 || rha.l1) && !U() && this.K0 != 0 && this.N0 > 1) {
                                                this.b0 = brb.E0[this.F0 ? 1 : 0];
                                                charSequence21 = charSequence18;
                                                charSequence22 = null;
                                            } else {
                                                if ((this.s2 || rha.l1) && !U() && charSequence18 == null) {
                                                    charSequence23 = charSequence17;
                                                    if (de2.p0(this.h2)) {
                                                        charSequence23 = charSequence17;
                                                    }
                                                    charSequence22 = charSequence18;
                                                    charSequence21 = charSequence23;
                                                }
                                                charSequence23 = (Z() || !(charSequence17 instanceof Spanned) || ((vg3[]) ((Spanned) charSequence17).getSpans(0, charSequence17.length(), vg3.class)).length > 0) ? TextUtils.ellipsize(charSequence17, this.b0, max - hm.L(12.0f), TextUtils.TruncateAt.END) : TextUtils.ellipsize(charSequence17, this.b0, max - hm.L(((this.M4 + 2) * this.S1) + 15), TextUtils.TruncateAt.END);
                                                charSequence22 = charSequence18;
                                                charSequence21 = charSequence23;
                                            }
                                            Layout.Alignment alignment222 = Layout.Alignment.ALIGN_NORMAL;
                                            if ((!this.s2 || rha.l1) && !U()) {
                                                if (this.S1 > 0 && charSequence22 != null) {
                                                    max += hm.L(5.0f);
                                                }
                                                int i25222 = max;
                                                TextPaint textPaint6222 = this.b0;
                                                float L9222 = hm.L(1.0f);
                                                TextUtils.TruncateAt truncateAt222 = TextUtils.TruncateAt.END;
                                                this.f3 = i3b.b(charSequence21, textPaint6222, i25222, L9222, i25222, charSequence22 == null ? 1 : 2);
                                                max = i25222;
                                            } else {
                                                if (this.S1 > 0) {
                                                    max += hm.L(((this.M4 + 2) * r0) + 3);
                                                    if (nd6.a0 && !Z()) {
                                                        this.c3 -= hm.L(((this.M4 + 2) * this.S1) + 3);
                                                    }
                                                }
                                                int i54 = max;
                                                try {
                                                    this.f3 = new StaticLayout(charSequence21, this.b0, i54, alignment222, 1.0f, 0.0f, false);
                                                    max = i54;
                                                } catch (Exception e7) {
                                                    e = e7;
                                                    b2 = 3;
                                                    max = i54;
                                                    staticLayout = null;
                                                    this.f3 = staticLayout;
                                                    fd4.f(e);
                                                    this.n3 = hn.update(0, (View) this, this.n3, this.f3);
                                                    z13 = nd6.a0;
                                                    StaticLayout staticLayout42222 = this.A2;
                                                    if (z13) {
                                                    }
                                                    staticLayout2 = this.g3;
                                                    if (staticLayout2 != null) {
                                                    }
                                                    n0();
                                                }
                                            }
                                            this.j3.addAll(this.k3);
                                            this.k3.clear();
                                            b2 = 3;
                                            isa.b(this, this.f3, -2, -2, this.j3, this.k3);
                                            this.n3 = hn.update(0, (View) this, this.n3, this.f3);
                                            z13 = nd6.a0;
                                            StaticLayout staticLayout422222 = this.A2;
                                            if (z13) {
                                                if (staticLayout422222 != null && staticLayout422222.getLineCount() > 0) {
                                                    float lineRight = this.A2.getLineRight(0);
                                                    if (this.E2) {
                                                        lineRight = Math.min(this.z2, lineRight);
                                                    }
                                                    if (lineRight == this.z2) {
                                                        double ceil2 = Math.ceil(this.A2.getLineWidth(0));
                                                        if (this.E2) {
                                                            ceil2 = Math.min(this.z2, ceil2);
                                                        }
                                                        double d2 = this.z2;
                                                        if (ceil2 < d2) {
                                                            this.y2 = (int) (this.y2 - (d2 - ceil2));
                                                        }
                                                    }
                                                    if (this.l4) {
                                                        this.y2 = hm.L(21.0f) + this.y2;
                                                    }
                                                    int L36 = (int) (this.y2 + lineRight + hm.L(6.0f));
                                                    this.I2 = L36;
                                                    if (this.m4) {
                                                        this.J2 = hm.L(30.0f) + L36;
                                                    } else if (this.q4 == b2) {
                                                        this.J2 = hm.L(6.0f) + brb.h1.getIntrinsicWidth() + L36;
                                                    }
                                                }
                                                StaticLayout staticLayout5 = this.f3;
                                                float f11 = 2.1474836E9f;
                                                if (staticLayout5 != null && (lineCount3 = staticLayout5.getLineCount()) > 0) {
                                                    float f12 = 2.1474836E9f;
                                                    for (int i55 = 0; i55 < lineCount3; i55++) {
                                                        f12 = Math.min(f12, this.f3.getLineLeft(i55));
                                                    }
                                                    this.c3 = (int) (this.c3 - f12);
                                                }
                                                StaticLayout staticLayout6 = this.i3;
                                                if (staticLayout6 != null && (lineCount2 = staticLayout6.getLineCount()) > 0) {
                                                    float f13 = 2.1474836E9f;
                                                    for (int i56 = 0; i56 < lineCount2; i56++) {
                                                        f13 = Math.min(f13, this.i3.getLineLeft(i56));
                                                    }
                                                    this.d3 = (int) (this.d3 - f13);
                                                }
                                                StaticLayout staticLayout7 = this.g3;
                                                if (staticLayout7 != null && (lineCount = staticLayout7.getLineCount()) > 0) {
                                                    for (int i57 = 0; i57 < lineCount; i57++) {
                                                        f11 = Math.min(f11, this.g3.getLineLeft(i57));
                                                    }
                                                    this.e3 = (int) (this.e3 - f11);
                                                }
                                                StaticLayout staticLayout8 = this.t3;
                                                if (staticLayout8 != null && staticLayout8.getLineCount() > 0) {
                                                    this.s3 = (int) (this.s3 - this.t3.getLineLeft(0));
                                                }
                                            } else {
                                                if (staticLayout422222 != null && staticLayout422222.getLineCount() > 0) {
                                                    float lineLeft = this.A2.getLineLeft(0);
                                                    double ceil3 = Math.ceil(this.A2.getLineWidth(0));
                                                    int L37 = hm.L(12.0f) + this.y2;
                                                    this.y2 = L37;
                                                    if (this.l4) {
                                                        this.y2 = hm.L(21.0f) + L37;
                                                    }
                                                    if (this.E2) {
                                                        ceil3 = Math.min(this.z2, ceil3);
                                                    }
                                                    boolean z34 = this.a1;
                                                    if ((z34 || this.c1 || this.d1 > 0.0f) && this.q4 == b2) {
                                                        int L38 = (int) ((((this.z2 - ceil3) + this.y2) - hm.L(6.0f)) - brb.h1.getIntrinsicWidth());
                                                        this.I2 = L38;
                                                        this.J2 = (L38 - hm.L(6.0f)) - brb.b1.getIntrinsicWidth();
                                                    } else if ((z34 || this.c1 || this.d1 > 0.0f) && !this.k4 && this.q4 == 0) {
                                                        boolean z35 = this.m4;
                                                        int i58 = this.y2;
                                                        int i59 = this.z2;
                                                        if (z35) {
                                                            int L39 = (int) ((((i59 - ceil3) - lineLeft) + i58) - hm.L(24.0f));
                                                            this.I2 = L39;
                                                            this.J2 = (L39 - hm.L(6.0f)) - brb.b1.getIntrinsicWidth();
                                                        } else {
                                                            this.I2 = (int) ((((i59 - ceil3) + i58) - hm.L(6.0f)) - brb.b1.getIntrinsicWidth());
                                                        }
                                                    } else if (this.k4) {
                                                        this.I2 = (int) ((((this.z2 - ceil3) + this.y2) - hm.L(6.0f)) - brb.e1.getIntrinsicWidth());
                                                    } else if (this.m4) {
                                                        int L40 = (int) ((((this.z2 - ceil3) - lineLeft) + this.y2) - hm.L(24.0f));
                                                        this.I2 = L40;
                                                        this.J2 = (L40 - hm.L(6.0f)) - brb.b1.getIntrinsicWidth();
                                                    } else {
                                                        byte b5 = this.q4;
                                                        int i60 = this.y2;
                                                        int i61 = this.z2;
                                                        if (b5 != 0) {
                                                            double L41 = ((i61 - ceil3) + i60) - hm.L(6.0f);
                                                            byte b6 = this.q4;
                                                            this.I2 = (int) (L41 - (b6 != 1 ? b6 != b2 ? brb.g1 : brb.h1 : brb.f1).getIntrinsicWidth());
                                                        } else {
                                                            this.I2 = (int) ((((i61 - ceil3) + i60) - hm.L(6.0f)) - brb.b1.getIntrinsicWidth());
                                                        }
                                                    }
                                                    if (lineLeft == 0.0f) {
                                                        double d3 = this.z2;
                                                        if (ceil3 < d3) {
                                                            this.y2 = (int) ((d3 - ceil3) + this.y2);
                                                        }
                                                    }
                                                }
                                                StaticLayout staticLayout9 = this.f3;
                                                int i62 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                if (staticLayout9 != null && (lineCount6 = staticLayout9.getLineCount()) > 0) {
                                                    int i63 = Integer.MAX_VALUE;
                                                    int i64 = 0;
                                                    while (true) {
                                                        if (i64 >= lineCount6) {
                                                            break;
                                                        }
                                                        if (this.f3.getLineLeft(i64) != 0.0f) {
                                                            i63 = 0;
                                                            break;
                                                        } else {
                                                            i63 = Math.min(i63, (int) (max - Math.ceil(this.f3.getLineWidth(i64))));
                                                            i64++;
                                                        }
                                                    }
                                                    if (i63 != Integer.MAX_VALUE) {
                                                        this.c3 += i63;
                                                    }
                                                }
                                                StaticLayout staticLayout10 = this.g3;
                                                if (staticLayout10 != null && (lineCount5 = staticLayout10.getLineCount()) > 0) {
                                                    int i65 = Integer.MAX_VALUE;
                                                    int i66 = 0;
                                                    while (true) {
                                                        if (i66 >= lineCount5) {
                                                            break;
                                                        }
                                                        if (this.g3.getLineLeft(i66) != 0.0f) {
                                                            i65 = 0;
                                                            break;
                                                        } else {
                                                            i65 = Math.min(i65, (int) (max - Math.ceil(this.g3.getLineWidth(i66))));
                                                            i66++;
                                                        }
                                                    }
                                                    if (i65 != Integer.MAX_VALUE) {
                                                        this.e3 += i65;
                                                    }
                                                }
                                                StaticLayout staticLayout11 = this.t3;
                                                if (staticLayout11 != null && staticLayout11.getLineCount() > 0 && this.t3.getLineLeft(0) == 0.0f) {
                                                    double ceil4 = Math.ceil(this.t3.getLineWidth(0));
                                                    double d4 = max;
                                                    if (ceil4 < d4) {
                                                        this.s3 = (int) ((d4 - ceil4) + this.s3);
                                                    }
                                                }
                                                StaticLayout staticLayout12 = this.i3;
                                                if (staticLayout12 != null && (lineCount4 = staticLayout12.getLineCount()) > 0) {
                                                    for (int i67 = 0; i67 < lineCount4; i67++) {
                                                        i62 = (int) Math.min(i62, this.i3.getWidth() - this.i3.getLineRight(i67));
                                                    }
                                                    this.d3 += i62;
                                                }
                                            }
                                            staticLayout2 = this.g3;
                                            if (staticLayout2 != null && this.k2 >= 0 && staticLayout2.getText().length() > 0) {
                                                if (i7 >= 0 || (i15 = i7 + 1) >= this.g3.getText().length()) {
                                                    primaryHorizontal = this.g3.getPrimaryHorizontal(0);
                                                    primaryHorizontal2 = this.g3.getPrimaryHorizontal(1);
                                                } else {
                                                    primaryHorizontal = this.g3.getPrimaryHorizontal(i7);
                                                    primaryHorizontal2 = this.g3.getPrimaryHorizontal(i15);
                                                }
                                                int i68 = this.e3;
                                                if (primaryHorizontal >= primaryHorizontal2) {
                                                    this.D4 = (int) (i68 + primaryHorizontal);
                                                } else {
                                                    this.D4 = (int) (i68 + primaryHorizontal2 + hm.L(3.0f));
                                                }
                                            }
                                            n0();
                                        }
                                        str17 = nd6.L0(2131754097);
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
                                s67Var4 = this.g1;
                                if (s67Var4 != null) {
                                }
                                this.R2 = false;
                                this.S2 = false;
                                this.T2 = s67Var4 == null && s67Var4.n4() && this.I0 == aec.h(this.G0).e();
                                z7 = false;
                                this.H3 = false;
                                this.c4 = false;
                                this.d4 = false;
                                this.e4 = false;
                                this.u3 = false;
                                str14 = str3;
                                str15 = str14;
                                this.Q2 = z7;
                                t1 = ye7.t1(this.G0);
                                if (this.k1 == 0) {
                                    this.A3 = true;
                                    this.Q2 = true;
                                    i8 = t1.t2;
                                    if (i8 != 0) {
                                    }
                                }
                                str16 = str13;
                                str17 = this.M0;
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
                    if (de2.T(this.h2)) {
                        TLRPC.Chat chat11 = this.h2;
                        if (!chat11.megagroup) {
                            if (!chat11.creator) {
                                TLRPC.TL_chatAdminRights tL_chatAdminRights = chat11.admin_rights;
                                if (tL_chatAdminRights != null) {
                                }
                                this.m2 = null;
                                this.l2 = false;
                                str2 = "d ";
                                if (!Z()) {
                                }
                                if (!this.y0) {
                                    this.z0 = true;
                                    SpannableStringBuilder spannableStringBuilder112 = new SpannableStringBuilder(charSequence5);
                                    spannableStringBuilder112.insert(0, (CharSequence) str2);
                                    do2 do2Var32 = new do2(getContext().getDrawable(R.drawable.mini_gift).mutate());
                                    do2Var32.I = 1.25f;
                                    do2Var32.J = 1.25f;
                                    do2Var32.H = 0.9f;
                                    do2Var32.x = 0.9f;
                                    spannableStringBuilder112.setSpan(do2Var32, 0, 1, 0);
                                    tL_textWithEntities = ((TLRPC.TL_messageActionStarGift) this.g1.k.action).message;
                                    if (tL_textWithEntities != null) {
                                        this.b0 = brb.E0[this.F0 ? 1 : 0];
                                    }
                                    charSequence5 = spannableStringBuilder112;
                                }
                                if (TextUtils.isEmpty(this.J0)) {
                                }
                                str13 = "";
                                s67Var4 = this.g1;
                                if (s67Var4 != null) {
                                }
                                this.R2 = false;
                                this.S2 = false;
                                this.T2 = s67Var4 == null && s67Var4.n4() && this.I0 == aec.h(this.G0).e();
                                z7 = false;
                                this.H3 = false;
                                this.c4 = false;
                                this.d4 = false;
                                this.e4 = false;
                                this.u3 = false;
                                str14 = str3;
                                str15 = str14;
                                this.Q2 = z7;
                                t1 = ye7.t1(this.G0);
                                if (this.k1 == 0) {
                                }
                                str16 = str13;
                                str17 = this.M0;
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
                    chat = this.h2;
                    if (chat != null) {
                        if (chat.left) {
                        }
                        this.m2 = null;
                        this.l2 = false;
                        str2 = "d ";
                        if (!Z()) {
                        }
                        if (!this.y0) {
                        }
                        if (TextUtils.isEmpty(this.J0)) {
                        }
                        str13 = "";
                        s67Var4 = this.g1;
                        if (s67Var4 != null) {
                        }
                        this.R2 = false;
                        this.S2 = false;
                        this.T2 = s67Var4 == null && s67Var4.n4() && this.I0 == aec.h(this.G0).e();
                        z7 = false;
                        this.H3 = false;
                        this.c4 = false;
                        this.d4 = false;
                        this.e4 = false;
                        this.u3 = false;
                        str14 = str3;
                        str15 = str14;
                        this.Q2 = z7;
                        t1 = ye7.t1(this.G0);
                        if (this.k1 == 0) {
                        }
                        str16 = str13;
                        str17 = this.M0;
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
                    if (de2.c0(chat)) {
                    }
                    str2 = "d ";
                    if (!Z()) {
                    }
                    if (!this.y0) {
                    }
                    if (TextUtils.isEmpty(this.J0)) {
                    }
                    str13 = "";
                    s67Var4 = this.g1;
                    if (s67Var4 != null) {
                    }
                    this.R2 = false;
                    this.S2 = false;
                    this.T2 = s67Var4 == null && s67Var4.n4() && this.I0 == aec.h(this.G0).e();
                    z7 = false;
                    this.H3 = false;
                    this.c4 = false;
                    this.d4 = false;
                    this.e4 = false;
                    this.u3 = false;
                    str14 = str3;
                    str15 = str14;
                    this.Q2 = z7;
                    t1 = ye7.t1(this.G0);
                    if (this.k1 == 0) {
                    }
                    str16 = str13;
                    str17 = this.M0;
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
                draftMessage = this.m2;
                if (draftMessage != null) {
                    if (i2 > draftMessage.date) {
                    }
                }
                if (de2.T(this.h2)) {
                }
                chat = this.h2;
                if (chat != null) {
                }
                if (de2.c0(chat)) {
                }
                str2 = "d ";
                if (!Z()) {
                }
                if (!this.y0) {
                }
                if (TextUtils.isEmpty(this.J0)) {
                }
                str13 = "";
                s67Var4 = this.g1;
                if (s67Var4 != null) {
                }
                this.R2 = false;
                this.S2 = false;
                this.T2 = s67Var4 == null && s67Var4.n4() && this.I0 == aec.h(this.G0).e();
                z7 = false;
                this.H3 = false;
                this.c4 = false;
                this.d4 = false;
                this.e4 = false;
                this.u3 = false;
                str14 = str3;
                str15 = str14;
                this.Q2 = z7;
                t1 = ye7.t1(this.G0);
                if (this.k1 == 0) {
                }
                str16 = str13;
                str17 = this.M0;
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
            i2 = this.S0;
            if (i2 == 0) {
                i2 = s67Var6.k.date;
            }
            if (!this.Q) {
            }
            if (!this.l2) {
            }
            draftMessage = this.m2;
            if (draftMessage != null) {
            }
            if (de2.T(this.h2)) {
            }
            chat = this.h2;
            if (chat != null) {
            }
            if (de2.c0(chat)) {
            }
            str2 = "d ";
            if (!Z()) {
            }
            if (!this.y0) {
            }
            if (TextUtils.isEmpty(this.J0)) {
            }
            str13 = "";
            s67Var4 = this.g1;
            if (s67Var4 != null) {
            }
            this.R2 = false;
            this.S2 = false;
            this.T2 = s67Var4 == null && s67Var4.n4() && this.I0 == aec.h(this.G0).e();
            z7 = false;
            this.H3 = false;
            this.c4 = false;
            this.d4 = false;
            this.e4 = false;
            this.u3 = false;
            str14 = str3;
            str15 = str14;
            this.Q2 = z7;
            t1 = ye7.t1(this.G0);
            if (this.k1 == 0) {
            }
            str16 = str13;
            str17 = this.M0;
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
        if (M()) {
        }
        if (nd6.a0) {
        }
        if (this.H2) {
        }
        if (this.T2) {
        }
        if (this.a1) {
        }
        if (!this.m4) {
        }
        if (z11) {
        }
        if (this.l4) {
        }
        L7 = this.z2 - hm.L(12.0f);
        if (L7 < 0) {
        }
        if (charSequence16 instanceof String) {
        }
        if (this.E2) {
        }
        float f1022 = L7;
        this.S = brb.A0[this.F0 ? 1 : 0].measureText(charSequence16.toString()) > f1022;
        if (!this.R) {
        }
        CharSequence l322 = uw3.l(charSequence16, brb.A0[this.F0 ? 1 : 0].getFontMetricsInt(), false);
        s67 s67Var2222 = this.g1;
        if (s67Var2222 == null) {
        }
        if (this.R) {
        }
        this.C2 = (this.E2 || !staticLayout3.isRtlCharAt(0)) ? 0.0f : -hm.L(f3);
        this.D2 = this.A2.isRtlCharAt(0);
        this.q3 = hn.update(0, (View) this, this.q3, this.A2);
        if (this.s2) {
        }
        f4 = 39.0f;
        f5 = 8.0f;
        f6 = 13.0f;
        L = hm.L(11.0f);
        this.r3 = hm.L(32.0f);
        this.N2 = hm.L(13.0f);
        this.v3 = hm.L(42.33f);
        this.D3 = hm.L(43.0f);
        this.N3 = hm.L(42.33f);
        this.X2 = hm.L(13.0f);
        int measuredWidth4222 = getMeasuredWidth() - hm.L(this.J + 21);
        if (nd6.a0) {
        }
        this.v0.F.set(L2, L, hm.L(56.0f) + L2, hm.L(56.0f) + L);
        i11 = 0;
        while (true) {
            imageReceiverArr = this.W1;
            if (i11 < imageReceiverArr.length) {
            }
            imageReceiverArr[i11].i0(((this.M4 + 2) * i11) + L3, ((hm.L(31.0f) + L) + (this.R ? hm.L(20.0f) : 0)) - ((this.s2 || rha.l1 || (t1dVar = this.u0) == null || t1dVar.D()) ? 0 : hm.L(9.0f)), hm.L(18.0f), hm.L(18.0f));
            i11++;
        }
        i12 = measuredWidth4222;
        i13 = L;
        if (nd6.a0) {
        }
        if (this.R) {
        }
        if (!this.s2) {
            this.N2 -= hm.L(6.0f);
            this.X2 -= hm.L(6.0f);
            if (getIsPinned()) {
            }
            if (this.u3) {
            }
            if (this.u3) {
            }
            this.I3 = z12;
            if (z12) {
            }
            if (z16) {
            }
            max = Math.max(hm.L(12.0f), i12);
            this.h3 = hm.L((!this.s2 || rha.l1) ? 58.0f : 62.0f);
            if (!this.s2) {
                this.h3 -= hm.L(!Z() ? 10.0f : 12.0f);
                Z2 = Z();
                boolean z25222 = this.s2;
                if (!Z2) {
                }
                if (this.R) {
                }
                this.o3 = hn.update(0, (View) this, this.o3, this.t3);
                if (TextUtils.isEmpty(str19)) {
                }
                this.p3 = hn.update(0, (View) this, this.p3, this.i3);
                if (!TextUtils.isEmpty(charSequence15)) {
                }
                if (charSequence17 instanceof Spannable) {
                }
                if (this.s2) {
                }
                this.b0 = brb.E0[this.F0 ? 1 : 0];
                charSequence21 = charSequence18;
                charSequence22 = null;
                Layout.Alignment alignment2222 = Layout.Alignment.ALIGN_NORMAL;
                if (this.s2) {
                }
                if (this.S1 > 0) {
                    max += hm.L(5.0f);
                }
                int i252222 = max;
                TextPaint textPaint62222 = this.b0;
                float L92222 = hm.L(1.0f);
                TextUtils.TruncateAt truncateAt2222 = TextUtils.TruncateAt.END;
                this.f3 = i3b.b(charSequence21, textPaint62222, i252222, L92222, i252222, charSequence22 == null ? 1 : 2);
                max = i252222;
                this.j3.addAll(this.k3);
                this.k3.clear();
                b2 = 3;
                isa.b(this, this.f3, -2, -2, this.j3, this.k3);
                this.n3 = hn.update(0, (View) this, this.n3, this.f3);
                z13 = nd6.a0;
                StaticLayout staticLayout4222222 = this.A2;
                if (z13) {
                }
                staticLayout2 = this.g3;
                if (staticLayout2 != null) {
                    if (i7 >= 0) {
                    }
                    primaryHorizontal = this.g3.getPrimaryHorizontal(0);
                    primaryHorizontal2 = this.g3.getPrimaryHorizontal(1);
                    int i682 = this.e3;
                    if (primaryHorizontal >= primaryHorizontal2) {
                    }
                }
                n0();
            }
            this.h3 -= hm.L(!Z() ? 10.0f : 12.0f);
            Z2 = Z();
            boolean z252222 = this.s2;
            if (!Z2) {
            }
            if (this.R) {
            }
            this.o3 = hn.update(0, (View) this, this.o3, this.t3);
            if (TextUtils.isEmpty(str19)) {
            }
            this.p3 = hn.update(0, (View) this, this.p3, this.i3);
            if (!TextUtils.isEmpty(charSequence15)) {
            }
            if (charSequence17 instanceof Spannable) {
            }
            if (this.s2) {
            }
            this.b0 = brb.E0[this.F0 ? 1 : 0];
            charSequence21 = charSequence18;
            charSequence22 = null;
            Layout.Alignment alignment22222 = Layout.Alignment.ALIGN_NORMAL;
            if (this.s2) {
            }
            if (this.S1 > 0) {
            }
            int i2522222 = max;
            TextPaint textPaint622222 = this.b0;
            float L922222 = hm.L(1.0f);
            TextUtils.TruncateAt truncateAt22222 = TextUtils.TruncateAt.END;
            this.f3 = i3b.b(charSequence21, textPaint622222, i2522222, L922222, i2522222, charSequence22 == null ? 1 : 2);
            max = i2522222;
            this.j3.addAll(this.k3);
            this.k3.clear();
            b2 = 3;
            isa.b(this, this.f3, -2, -2, this.j3, this.k3);
            this.n3 = hn.update(0, (View) this, this.n3, this.f3);
            z13 = nd6.a0;
            StaticLayout staticLayout42222222 = this.A2;
            if (z13) {
            }
            staticLayout2 = this.g3;
            if (staticLayout2 != null) {
            }
            n0();
        }
        this.N2 -= hm.L(6.0f);
        this.X2 -= hm.L(6.0f);
        if (getIsPinned()) {
        }
        if (this.u3) {
        }
        if (this.u3) {
        }
        this.I3 = z12;
        if (z12) {
        }
        if (z16) {
        }
        max = Math.max(hm.L(12.0f), i12);
        this.h3 = hm.L((!this.s2 || rha.l1) ? 58.0f : 62.0f);
        if (!this.s2) {
        }
        this.h3 -= hm.L(!Z() ? 10.0f : 12.0f);
        Z2 = Z();
        boolean z2522222 = this.s2;
        if (!Z2) {
        }
        if (this.R) {
        }
        this.o3 = hn.update(0, (View) this, this.o3, this.t3);
        if (TextUtils.isEmpty(str19)) {
        }
        this.p3 = hn.update(0, (View) this, this.p3, this.i3);
        if (!TextUtils.isEmpty(charSequence15)) {
        }
        if (charSequence17 instanceof Spannable) {
        }
        if (this.s2) {
        }
        this.b0 = brb.E0[this.F0 ? 1 : 0];
        charSequence21 = charSequence18;
        charSequence22 = null;
        Layout.Alignment alignment222222 = Layout.Alignment.ALIGN_NORMAL;
        if (this.s2) {
        }
        if (this.S1 > 0) {
        }
        int i25222222 = max;
        TextPaint textPaint6222222 = this.b0;
        float L9222222 = hm.L(1.0f);
        TextUtils.TruncateAt truncateAt222222 = TextUtils.TruncateAt.END;
        this.f3 = i3b.b(charSequence21, textPaint6222222, i25222222, L9222222, i25222222, charSequence22 == null ? 1 : 2);
        max = i25222222;
        this.j3.addAll(this.k3);
        this.k3.clear();
        b2 = 3;
        isa.b(this, this.f3, -2, -2, this.j3, this.k3);
        this.n3 = hn.update(0, (View) this, this.n3, this.f3);
        z13 = nd6.a0;
        StaticLayout staticLayout422222222 = this.A2;
        if (z13) {
        }
        staticLayout2 = this.g3;
        if (staticLayout2 != null) {
        }
        n0();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (lfb.x1) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    public xg3(Context context, boolean z) {
        this(null, context, z, aec.t0, null);
    }
}
