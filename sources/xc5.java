// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class xc5 extends FrameLayout implements hqb {
    public final rb0 E;
    public dd2 F;
    public TLRPC.GroupCallParticipant G;
    public TLRPC.User H;
    public TLRPC.Chat I;
    public final Paint J;
    public boolean K;
    public boolean L;
    public int M;
    public k5 N;
    public boolean O;
    public boolean P;
    public byte Q;
    public long R;
    public final sc5 S;
    public final sc5 T;
    public int U;
    public final sc5 V;
    public final sc5 W;
    public final wc5 a;
    public boolean a0;
    public final de0 b;
    public boolean b0;
    public final qoa c;
    public boolean c0;
    public final qoa[] d;
    public final Drawable d0;
    public final qoa e;
    public AnimatorSet e0;
    public final m49 f;
    public float f0;
    public int g0;
    public final j49 h;
    public final j49 n;
    public final tl r;
    public final tl s;
    public ih5 w;
    public Drawable x;
    public final tc5 y;

    /* JADX WARN: Type inference failed for: r3v1, types: [sc5] */
    /* JADX WARN: Type inference failed for: r3v2, types: [sc5] */
    /* JADX WARN: Type inference failed for: r3v4, types: [sc5] */
    /* JADX WARN: Type inference failed for: r3v5, types: [sc5] */
    public xc5(Context context) {
        super(context);
        this.d = new qoa[5];
        final byte b = 0;
        this.S = new Runnable(this) { // from class: sc5
            public final /* synthetic */ xc5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i = 0;
                xc5 xc5Var = this.b;
                switch (b2) {
                    case 0:
                        xc5Var.n.N(0, null);
                        j49 j49Var = xc5Var.h;
                        j49Var.N(0, null);
                        xc5Var.f.setAnimation(j49Var);
                        break;
                    case 1:
                        m49 m49Var = xc5Var.f;
                        j49 j49Var2 = xc5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ep7.E1;
                        if (nextInt >= 32) {
                            int i3 = ep7.O3;
                            if (nextInt >= 64) {
                                if (nextInt >= 97) {
                                    i3 = 540;
                                    i2 = nextInt != 98 ? 720 : 420;
                                }
                                i = i3;
                            }
                            i = i2;
                            i2 = i3;
                        }
                        j49Var2.K(i2);
                        j49Var2.N(i2 - 1, xc5Var.S);
                        m49Var.setAnimation(j49Var2);
                        j49Var2.H(i);
                        m49Var.d();
                        break;
                    case 2:
                        xc5Var.a(true, true);
                        break;
                    case 3:
                        xc5Var.b0 = false;
                        xc5Var.a(true, true);
                        xc5Var.a.c(0.0d);
                        xc5Var.a0 = false;
                        break;
                    default:
                        xc5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.T = new Runnable(this) { // from class: sc5
            public final /* synthetic */ xc5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i = 0;
                xc5 xc5Var = this.b;
                switch (b22) {
                    case 0:
                        xc5Var.n.N(0, null);
                        j49 j49Var = xc5Var.h;
                        j49Var.N(0, null);
                        xc5Var.f.setAnimation(j49Var);
                        break;
                    case 1:
                        m49 m49Var = xc5Var.f;
                        j49 j49Var2 = xc5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ep7.E1;
                        if (nextInt >= 32) {
                            int i3 = ep7.O3;
                            if (nextInt >= 64) {
                                if (nextInt >= 97) {
                                    i3 = 540;
                                    i2 = nextInt != 98 ? 720 : 420;
                                }
                                i = i3;
                            }
                            i = i2;
                            i2 = i3;
                        }
                        j49Var2.K(i2);
                        j49Var2.N(i2 - 1, xc5Var.S);
                        m49Var.setAnimation(j49Var2);
                        j49Var2.H(i);
                        m49Var.d();
                        break;
                    case 2:
                        xc5Var.a(true, true);
                        break;
                    case 3:
                        xc5Var.b0 = false;
                        xc5Var.a(true, true);
                        xc5Var.a.c(0.0d);
                        xc5Var.a0 = false;
                        break;
                    default:
                        xc5Var.a(true, true);
                        break;
                }
            }
        };
        this.U = pqb.ih;
        final byte b3 = 2;
        this.V = new Runnable(this) { // from class: sc5
            public final /* synthetic */ xc5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                int i = 0;
                xc5 xc5Var = this.b;
                switch (b22) {
                    case 0:
                        xc5Var.n.N(0, null);
                        j49 j49Var = xc5Var.h;
                        j49Var.N(0, null);
                        xc5Var.f.setAnimation(j49Var);
                        break;
                    case 1:
                        m49 m49Var = xc5Var.f;
                        j49 j49Var2 = xc5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ep7.E1;
                        if (nextInt >= 32) {
                            int i3 = ep7.O3;
                            if (nextInt >= 64) {
                                if (nextInt >= 97) {
                                    i3 = 540;
                                    i2 = nextInt != 98 ? 720 : 420;
                                }
                                i = i3;
                            }
                            i = i2;
                            i2 = i3;
                        }
                        j49Var2.K(i2);
                        j49Var2.N(i2 - 1, xc5Var.S);
                        m49Var.setAnimation(j49Var2);
                        j49Var2.H(i);
                        m49Var.d();
                        break;
                    case 2:
                        xc5Var.a(true, true);
                        break;
                    case 3:
                        xc5Var.b0 = false;
                        xc5Var.a(true, true);
                        xc5Var.a.c(0.0d);
                        xc5Var.a0 = false;
                        break;
                    default:
                        xc5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.W = new Runnable(this) { // from class: sc5
            public final /* synthetic */ xc5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b4;
                int i = 0;
                xc5 xc5Var = this.b;
                switch (b22) {
                    case 0:
                        xc5Var.n.N(0, null);
                        j49 j49Var = xc5Var.h;
                        j49Var.N(0, null);
                        xc5Var.f.setAnimation(j49Var);
                        break;
                    case 1:
                        m49 m49Var = xc5Var.f;
                        j49 j49Var2 = xc5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ep7.E1;
                        if (nextInt >= 32) {
                            int i3 = ep7.O3;
                            if (nextInt >= 64) {
                                if (nextInt >= 97) {
                                    i3 = 540;
                                    i2 = nextInt != 98 ? 720 : 420;
                                }
                                i = i3;
                            }
                            i = i2;
                            i2 = i3;
                        }
                        j49Var2.K(i2);
                        j49Var2.N(i2 - 1, xc5Var.S);
                        m49Var.setAnimation(j49Var2);
                        j49Var2.H(i);
                        m49Var.d();
                        break;
                    case 2:
                        xc5Var.a(true, true);
                        break;
                    case 3:
                        xc5Var.b0 = false;
                        xc5Var.a(true, true);
                        xc5Var.a.c(0.0d);
                        xc5Var.a0 = false;
                        break;
                    default:
                        xc5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b5 = 4;
        new Runnable(this) { // from class: sc5
            public final /* synthetic */ xc5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b5;
                int i = 0;
                xc5 xc5Var = this.b;
                switch (b22) {
                    case 0:
                        xc5Var.n.N(0, null);
                        j49 j49Var = xc5Var.h;
                        j49Var.N(0, null);
                        xc5Var.f.setAnimation(j49Var);
                        break;
                    case 1:
                        m49 m49Var = xc5Var.f;
                        j49 j49Var2 = xc5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ep7.E1;
                        if (nextInt >= 32) {
                            int i3 = ep7.O3;
                            if (nextInt >= 64) {
                                if (nextInt >= 97) {
                                    i3 = 540;
                                    i2 = nextInt != 98 ? 720 : 420;
                                }
                                i = i3;
                            }
                            i = i2;
                            i2 = i3;
                        }
                        j49Var2.K(i2);
                        j49Var2.N(i2 - 1, xc5Var.S);
                        m49Var.setAnimation(j49Var2);
                        j49Var2.H(i);
                        m49Var.d();
                        break;
                    case 2:
                        xc5Var.a(true, true);
                        break;
                    case 3:
                        xc5Var.b0 = false;
                        xc5Var.a(true, true);
                        xc5Var.a.c(0.0d);
                        xc5Var.a0 = false;
                        break;
                    default:
                        xc5Var.a(true, true);
                        break;
                }
            }
        };
        this.g0 = -1;
        Paint paint = new Paint();
        this.J = paint;
        paint.setColor(pqb.w0(null, pqb.Xg, false));
        this.E = new rb0((kqb) null);
        setClipChildren(false);
        de0 de0Var = new de0(context);
        this.b = de0Var;
        de0Var.setRoundRadius(gl.M(24.0f));
        boolean z = sc6.a0;
        addView(de0Var, que.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
        tc5 tc5Var = new tc5(this, context);
        this.y = tc5Var;
        tc5Var.setSize(gl.M(26.0f));
        tc5Var.setProgressColor(-1);
        tc5Var.setNoProgress(false);
        boolean z2 = sc6.a0;
        addView(tc5Var, que.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 11.0f, 6.0f, z2 ? 11.0f : 0.0f, 0.0f));
        gl.U3(tc5Var, false, 1.0f, true, false);
        qoa qoaVar = new qoa(context);
        this.c = qoaVar;
        nrb.W(qoaVar, pqb.eh, null);
        qoaVar.setTypeface(gl.o());
        qoaVar.setTextSize(16);
        qoaVar.setDrawablePadding(gl.M(6.0f));
        qoaVar.setGravity((sc6.a0 ? 5 : 3) | 48);
        boolean z3 = sc6.a0;
        addView(qoaVar, que.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 10.0f, z3 ? 67.0f : 54.0f, 0.0f));
        this.r = new tl(gl.M(20.0f), 9, qoaVar, false);
        this.s = new tl(gl.M(20.0f), 9, qoaVar, false);
        Drawable drawable = context.getResources().getDrawable(R.drawable.voice_volume_mini);
        this.d0 = drawable;
        nrb.x(this, drawable, pqb.hh, null, PorterDuff.Mode.MULTIPLY);
        int i = 0;
        while (true) {
            qoa[] qoaVarArr = this.d;
            if (i >= qoaVarArr.length) {
                break;
            }
            qoaVarArr[i] = new uc5(this, context, i);
            this.d[i].setTextSize(15);
            this.d[i].setGravity((sc6.a0 ? 5 : 3) | 48);
            if (i == 4) {
                this.d[i].setBuildFullLayout(true);
                nrb.W(this.d[i], pqb.ih, null);
                View view = this.d[i];
                boolean z4 = sc6.a0;
                addView(view, que.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 54.0f : 67.0f, 32.0f, z4 ? 67.0f : 54.0f, 0.0f));
            } else {
                if (i == 0) {
                    nrb.W(this.d[i], pqb.gh, null);
                    this.d[i].k(sc6.M0(2131748623, null));
                } else if (i == 1) {
                    nrb.W(this.d[i], pqb.hh, null);
                    this.d[i].k(sc6.M0(2131744991, null));
                    this.d[i].setDrawablePadding(gl.M(2.0f));
                } else if (i == 2) {
                    nrb.W(this.d[i], pqb.jh, null);
                    this.d[i].k(sc6.M0(2131743001, null));
                } else if (i == 3) {
                    nrb.W(this.d[i], pqb.gh, null);
                    this.d[i].k(sc6.M0(2131742573, null));
                }
                View view2 = this.d[i];
                boolean z5 = sc6.a0;
                addView(view2, que.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 54.0f : 67.0f, 32.0f, z5 ? 67.0f : 54.0f, 0.0f));
            }
            i++;
        }
        qoa qoaVar2 = new qoa(context);
        this.e = qoaVar2;
        qoaVar2.setMaxLines(3);
        qoaVar2.setTextSize(15);
        nrb.W(qoaVar2, pqb.ih, null);
        qoaVar2.setVisibility(8);
        addView(qoaVar2, que.d(-1, 60.0f, (sc6.a0 ? 5 : 3) | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        j49 j49Var = new j49(R.raw.voice_outlined2, gl.M(34.0f), gl.M(32.0f), true, null);
        this.h = j49Var;
        this.n = new j49(R.raw.hand_1, gl.M(34.0f), gl.M(32.0f), true, null);
        m49 m49Var = new m49(context);
        this.f = m49Var;
        m49Var.setScaleType(ImageView.ScaleType.CENTER);
        m49Var.setAnimation(j49Var);
        hf0 f0 = pqb.f0(pqb.w0(null, this.U, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(f0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        m49Var.setBackground(f0);
        m49Var.setImportantForAccessibility(2);
        addView(m49Var, que.d(48, -1.0f, (sc6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        m49Var.setOnClickListener(new qb5(this, b4));
        this.a = new wc5(gl.M(26.0f), gl.M(29.0f));
        setWillNotDraw(false);
        setFocusable(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:230:0x0121, code lost:
    
        if (r9 == false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x0132, code lost:
    
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x0130, code lost:
    
        r7 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x012e, code lost:
    
        if (r9 == false) goto L90;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0242 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02da  */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, android.widget.FrameLayout, java.lang.Object, xc5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z, boolean z2) {
        int w0;
        byte b;
        byte b2;
        boolean z3;
        boolean c;
        boolean c2;
        AnimatorSet animatorSet;
        ArrayList arrayList;
        int i;
        float M;
        int i2;
        boolean K;
        ?? r11;
        boolean z4;
        boolean z5;
        int w02;
        if (this.F == null) {
            return;
        }
        boolean z6 = true;
        boolean z7 = (c() && this.G.raise_hand_rating == 0) ? false : true;
        m49 m49Var = this.f;
        m49Var.setEnabled(z7);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        TLRPC.GroupCallParticipant groupCallParticipant = this.G;
        boolean z8 = elapsedRealtime - groupCallParticipant.lastVoiceUpdateTime < 500 ? groupCallParticipant.hasVoiceDelayed : groupCallParticipant.hasVoice;
        if (!z2) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.G.lastSpeakTime;
            boolean z9 = uptimeMillis < 500;
            if (!this.b0 || !z9 || z8) {
                this.b0 = z9;
                boolean z10 = this.a0;
                sc5 sc5Var = this.W;
                if (z10) {
                    gl.r(sc5Var);
                    this.a0 = false;
                }
                if (this.b0) {
                    gl.e3(sc5Var, 500 - uptimeMillis);
                    this.a0 = true;
                }
            }
        }
        TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) this.F.d.f(y57.B1(this.G.peer));
        if (groupCallParticipant2 != null) {
            this.G = groupCallParticipant2;
        }
        boolean z11 = this.G.muted_by_you && !c();
        boolean z12 = !c() ? (!this.G.muted || (this.b0 && z8)) && !z11 : VoIPService.getSharedInstance() == null || !VoIPService.getSharedInstance().isMicMute() || (this.b0 && z8);
        if (z12) {
            boolean z13 = this.G.can_self_unmute;
        }
        boolean isEmpty = TextUtils.isEmpty(this.G.about);
        this.P = false;
        sc5 sc5Var2 = this.V;
        gl.r(sc5Var2);
        TLRPC.GroupCallParticipant groupCallParticipant3 = this.G;
        if ((groupCallParticipant3.muted && !this.b0) || z11) {
            if (groupCallParticipant3.can_self_unmute) {
                if (!z11) {
                    w0 = pqb.w0(null, this.U, false);
                    this.P = true;
                    b = !isEmpty ? (byte) 4 : (byte) 0;
                }
            } else if (groupCallParticipant3.raise_hand_rating != 0) {
                z5 = true;
                if (z5) {
                    w02 = pqb.w0(null, pqb.jh, false);
                    if (!z11) {
                    }
                    b2 = 2;
                } else {
                    w02 = pqb.w0(null, pqb.gh, false);
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    long j = this.G.lastRaiseHandDate;
                    long j2 = elapsedRealtime2 - j;
                    if (j == 0 || j2 > 5000) {
                        if (!z11) {
                        }
                        b2 = 2;
                    } else {
                        gl.e3(sc5Var2, 5000 - j2);
                        b2 = 3;
                    }
                }
                int i3 = w02;
                z3 = z5;
                w0 = i3;
                c = c();
                qoa[] qoaVarArr = this.d;
                if (!c) {
                }
                c2 = c();
                qoa qoaVar = this.e;
                if (!c2) {
                }
                animatorSet = this.e0;
                if (animatorSet == null) {
                }
                if (z) {
                }
                animatorSet.cancel();
                this.e0 = null;
                if (z) {
                }
                if (!z) {
                }
            }
            z5 = false;
            if (z5) {
            }
            int i32 = w02;
            z3 = z5;
            w0 = i32;
            c = c();
            qoa[] qoaVarArr2 = this.d;
            if (!c) {
            }
            c2 = c();
            qoa qoaVar2 = this.e;
            if (!c2) {
            }
            animatorSet = this.e0;
            if (animatorSet == null) {
            }
            if (z) {
            }
            animatorSet.cancel();
            this.e0 = null;
            if (z) {
            }
            if (!z) {
            }
        } else {
            if (this.b0 && z8) {
                w0 = pqb.w0(null, pqb.hh, false);
                b2 = 1;
                z3 = false;
                c = c();
                qoa[] qoaVarArr22 = this.d;
                if (!c) {
                    nrb.W(qoaVarArr22[4], this.U, null);
                }
                c2 = c();
                qoa qoaVar22 = this.e;
                if (!c2) {
                    boolean z14 = this.c0;
                    if (isEmpty) {
                        TLRPC.User user = this.H;
                        if (z14) {
                            if (user != null) {
                                qoaVarArr22[4].k(sc6.M0(2131743911, null));
                            } else {
                                qoaVarArr22[4].k(sc6.M0(2131743910, null));
                            }
                            nrb.W(qoaVarArr22[4], this.U, null);
                        } else {
                            if (user != null) {
                                qoaVarArr22[4].k(sc6.M0(2131743908, null));
                            } else {
                                qoaVarArr22[4].k(sc6.M0(2131743907, null));
                            }
                            nrb.W(qoaVarArr22[4], this.U, null);
                        }
                    } else if (z14) {
                        qoaVarArr22[4].k(sc6.M0(2131743788, null));
                        nrb.W(qoaVarArr22[4], pqb.gh, null);
                    } else {
                        qoaVarArr22[4].k(sc6.M0(2131743909, null));
                        nrb.W(qoaVarArr22[4], this.U, null);
                    }
                    if (isEmpty) {
                        qoaVar22.l(qoaVarArr22[b2].getText(), false);
                        this.g0 = b2;
                        qoaVar22.setTag(R.id.theme_bind, null);
                        qoaVar22.setTextColor(qoaVarArr22[b2].getTextColor());
                    } else {
                        qoaVar22.l(gl.K2(this.G.about), false);
                        this.g0 = -1;
                        nrb.W(qoaVar22, pqb.ih, null);
                    }
                } else if (isEmpty) {
                    qoaVarArr22[4].k("");
                    qoaVar22.l("", false);
                } else {
                    qoaVarArr22[4].k(gl.K2(this.G.about));
                    qoaVar22.l("", false);
                }
                animatorSet = this.e0;
                boolean z15 = animatorSet == null && !(b2 == this.Q && this.M == w0);
                if ((z || z15) && animatorSet != null) {
                    animatorSet.cancel();
                    this.e0 = null;
                }
                if (z || this.M != w0 || z15) {
                    if (!z) {
                        arrayList = new ArrayList();
                        int i4 = this.M;
                        this.M = w0;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new bn(this, i4, w0, z6 ? 1 : 0));
                        arrayList.add(ofFloat);
                        if (b2 != 1) {
                            int H = fd2.H(this.G);
                            int i5 = H / 100;
                            if (i5 != 100) {
                                i = 0;
                                qoaVarArr22[1].setLeftDrawable(this.d0);
                                qoa qoaVar3 = qoaVarArr22[1];
                                if (H < 100) {
                                    i5 = 1;
                                }
                                qoaVar3.k(sc6.a0("SpeakingWithVolume", null, 2131744990, Integer.valueOf(i5)));
                            } else {
                                i = 0;
                                qoaVarArr22[1].setLeftDrawable((Drawable) null);
                                qoaVarArr22[1].k(sc6.M0(2131744991, null));
                            }
                        } else {
                            i = 0;
                        }
                        if (!c()) {
                            b(4);
                        } else if (!z || b2 != this.Q || z15) {
                            if (z) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                Property property = View.ALPHA;
                                float f = -2.0f;
                                Property property2 = View.TRANSLATION_Y;
                                if (b2 == 0) {
                                    int i6 = i;
                                    while (i6 < qoaVarArr22.length) {
                                        qoa qoaVar4 = qoaVarArr22[i6];
                                        float M2 = i6 == b2 ? 0.0f : gl.M(f);
                                        float[] fArr = new float[1];
                                        fArr[i] = M2;
                                        arrayList.add(ObjectAnimator.ofFloat(qoaVar4, (Property<qoa, Float>) property2, fArr));
                                        qoa qoaVar5 = qoaVarArr22[i6];
                                        float[] fArr2 = new float[1];
                                        fArr2[i] = i6 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(qoaVar5, (Property<qoa, Float>) property, fArr2));
                                        i6++;
                                        f = -2.0f;
                                    }
                                } else {
                                    int i7 = i;
                                    while (i7 < qoaVarArr22.length) {
                                        qoa qoaVar6 = qoaVarArr22[i7];
                                        if (i7 == b2) {
                                            M = 0.0f;
                                        } else {
                                            M = gl.M(i7 == 0 ? 2.0f : -2.0f);
                                        }
                                        float[] fArr3 = new float[1];
                                        fArr3[i] = M;
                                        arrayList.add(ObjectAnimator.ofFloat(qoaVar6, (Property<qoa, Float>) property2, fArr3));
                                        qoa qoaVar7 = qoaVarArr22[i7];
                                        float[] fArr4 = new float[1];
                                        fArr4[i] = i7 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(qoaVar7, (Property<qoa, Float>) property, fArr4));
                                        i7++;
                                    }
                                }
                            } else {
                                b(b2);
                            }
                            this.Q = b2;
                        }
                        wc5 wc5Var = this.a;
                        wc5Var.i = b2;
                        if (!z) {
                            wc5Var.j = b2 != 1 ? 1.0f : 0.0f;
                        }
                        if (arrayList != null) {
                            AnimatorSet animatorSet2 = this.e0;
                            if (animatorSet2 != null) {
                                animatorSet2.cancel();
                                this.e0 = null;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.e0 = animatorSet3;
                            animatorSet3.addListener(new uy1(this, b2, (byte) 2));
                            this.e0.playTogether(arrayList);
                            this.e0.setDuration(180L);
                            this.e0.start();
                        }
                        if (!z && this.K == z12 && this.L == z3) {
                            z4 = i;
                        } else {
                            j49 j49Var = this.h;
                            if (z3) {
                                m49Var.setAnimation(j49Var);
                                j49Var.N(i, null);
                                if (!z12) {
                                    i2 = 42;
                                } else if (this.L) {
                                    K = j49Var.K(21);
                                } else {
                                    i2 = 64;
                                }
                                K = j49Var.K(i2);
                            } else {
                                K = j49Var.K(84);
                                if (z) {
                                    j49Var.N(83, this.T);
                                } else {
                                    j49Var.N(i, null);
                                }
                            }
                            if (z) {
                                r11 = 0;
                                j49Var.I(j49Var.f - 1, false, true);
                                m49Var.invalidate();
                            } else {
                                if (K) {
                                    if (b2 == 3) {
                                        j49Var.H(63);
                                    } else if (z12 && this.L && !z3) {
                                        j49Var.H(0);
                                    } else if (z12) {
                                        j49Var.H(43);
                                    } else {
                                        j49Var.H(21);
                                    }
                                }
                                m49Var.d();
                                r11 = 0;
                            }
                            this.K = z12;
                            this.L = z3;
                            z4 = r11;
                        }
                        if (!this.b0) {
                            wc5Var.c(0.0d);
                        }
                        wc5Var.e(this, (this.b0 || this.f0 != 0.0f) ? z4 : true);
                        return;
                    }
                    this.M = w0;
                    m49Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
                    pqb.F1(m49Var.getDrawable(), w0 & 620756991, true);
                }
                arrayList = null;
                if (b2 != 1) {
                }
                if (!c()) {
                }
                wc5 wc5Var2 = this.a;
                wc5Var2.i = b2;
                if (!z) {
                }
                if (arrayList != null) {
                }
                if (!z) {
                }
                j49 j49Var2 = this.h;
                if (z3) {
                }
                if (z) {
                }
                this.K = z12;
                this.L = z3;
                z4 = r11;
                if (!this.b0) {
                }
                wc5Var2.e(this, (this.b0 || this.f0 != 0.0f) ? z4 : true);
                return;
            }
            w0 = pqb.w0(null, this.U, false);
            b = !isEmpty ? (byte) 4 : (byte) 0;
            this.P = true;
        }
        b2 = b;
        z3 = false;
        c = c();
        qoa[] qoaVarArr222 = this.d;
        if (!c) {
        }
        c2 = c();
        qoa qoaVar222 = this.e;
        if (!c2) {
        }
        animatorSet = this.e0;
        if (animatorSet == null) {
        }
        if (z) {
        }
        animatorSet.cancel();
        this.e0 = null;
        if (z) {
        }
        if (!z) {
        }
    }

    public final void b(int i) {
        qoa[] qoaVarArr;
        float M;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            qoaVarArr = this.d;
            if (i3 >= qoaVarArr.length) {
                break;
            }
            qoaVarArr[i3].setImportantForAccessibility(i3 == i ? 1 : 2);
            i3++;
        }
        if (i == 0) {
            while (i2 < qoaVarArr.length) {
                qoaVarArr[i2].setTranslationY(i2 == i ? 0.0f : gl.M(-2.0f));
                qoaVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
                i2++;
            }
            return;
        }
        while (i2 < qoaVarArr.length) {
            qoa qoaVar = qoaVarArr[i2];
            if (i2 == i) {
                M = 0.0f;
            } else {
                M = gl.M(i2 == 0 ? 2.0f : -2.0f);
            }
            qoaVar.setTranslationY(M);
            qoaVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
            i2++;
        }
    }

    public final boolean c() {
        long j = this.R;
        if (j > 0) {
            TLRPC.User user = this.H;
            return user != null && user.id == j;
        }
        TLRPC.Chat chat = this.I;
        return chat != null && chat.id == (-j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.O) {
            Paint paint = this.J;
            int alpha = paint.getAlpha();
            float f = this.f0;
            if (f != 0.0f) {
                paint.setAlpha((int) ((1.0f - f) * alpha));
            } else {
                paint.setAlpha((int) ((1.0f - this.d[4].getFullAlpha()) * alpha));
            }
            float M = sc6.a0 ? 0.0f : gl.M(68.0f);
            canvas2 = canvas;
            canvas2.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth() - (sc6.a0 ? gl.M(68.0f) : 0), getMeasuredHeight() - 1, paint);
            paint.setAlpha(alpha);
        } else {
            canvas2 = canvas;
        }
        de0 de0Var = this.b;
        int measuredWidth = (de0Var.getMeasuredWidth() / 2) + de0Var.getLeft();
        int measuredHeight = (de0Var.getMeasuredHeight() / 2) + de0Var.getTop();
        wc5 wc5Var = this.a;
        wc5Var.f();
        if (this.f0 == 0.0f) {
            wc5Var.a(canvas2, measuredWidth, measuredHeight, this);
        }
        de0Var.setScaleX(wc5Var.b());
        de0Var.setScaleY(wc5Var.b());
        float b = wc5Var.b();
        tc5 tc5Var = this.y;
        tc5Var.setScaleX(b);
        tc5Var.setScaleY(wc5Var.b());
        super.dispatchDraw(canvas2);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(k5 k5Var, TLRPC.GroupCallParticipant groupCallParticipant, dd2 dd2Var, long j, TLRPC.FileLocation fileLocation, boolean z) {
        long c;
        this.F = dd2Var;
        this.N = k5Var;
        this.R = j;
        this.G = groupCallParticipant;
        long B1 = y57.B1(groupCallParticipant.peer);
        k5 k5Var2 = this.N;
        qoa qoaVar = this.c;
        de0 de0Var = this.b;
        rb0 rb0Var = this.E;
        tl tlVar = this.s;
        if (B1 > 0) {
            TLRPC.User X1 = ce7.s1(k5Var2.a).X1(Long.valueOf(B1));
            this.H = X1;
            this.I = null;
            int i = this.N.a;
            rb0Var.q(X1);
            qoaVar.l(cec.r(this.H), false);
            c = fg3.c(this.H);
            TLRPC.User user = this.H;
            if (user != null) {
                if (user.verified) {
                    ih5 ih5Var = this.w;
                    if (ih5Var == null) {
                        ih5Var = new ih5(getContext());
                    }
                    this.w = ih5Var;
                    tlVar.g(ih5Var, z);
                } else if (fg3.f(user.emoji_status) != 0) {
                    tlVar.j(fg3.f(this.H.emoji_status), z);
                }
                tlVar.k(Integer.valueOf(pqb.w0(null, pqb.Ck, false)));
                qoaVar.i(tlVar);
                ImageReceiver imageReceiver = de0Var.getImageReceiver();
                int i2 = k5Var.a;
                imageReceiver.d = i2;
                if (fileLocation == null) {
                    this.c0 = true;
                    de0Var.n(io5.e(fileLocation), "50_50", rb0Var, null);
                } else {
                    io5 l = io5.l(i2, 1, this.H);
                    this.c0 = l != null;
                    de0Var.n(l, "50_50", rb0Var, this.H);
                }
            }
            TLRPC.User user2 = this.H;
            if (user2 == null || !user2.premium) {
                tlVar.g(null, z);
            } else {
                if (this.x == null) {
                    this.x = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                    this.x = new vc5(gl.M(14.0f), gl.M(14.0f), this.x);
                }
                tlVar.g(this.x, z);
            }
            tlVar.k(Integer.valueOf(pqb.w0(null, pqb.Ck, false)));
            qoaVar.i(tlVar);
            ImageReceiver imageReceiver2 = de0Var.getImageReceiver();
            int i22 = k5Var.a;
            imageReceiver2.d = i22;
            if (fileLocation == null) {
            }
        } else {
            TLRPC.Chat M0 = ce7.s1(k5Var2.a).M0(Long.valueOf(-B1));
            this.I = M0;
            this.H = null;
            int i3 = this.N.a;
            rb0Var.p(M0);
            c = fg3.c(this.I);
            TLRPC.Chat chat = this.I;
            if (chat != null) {
                qoaVar.l(chat.title, false);
                TLRPC.Chat chat2 = this.I;
                if (chat2.verified) {
                    ih5 ih5Var2 = this.w;
                    if (ih5Var2 == null) {
                        ih5Var2 = new ih5(getContext());
                    }
                    this.w = ih5Var2;
                    tlVar.g(ih5Var2, z);
                } else if (fg3.f(chat2.emoji_status) != 0) {
                    tlVar.j(fg3.f(this.I.emoji_status), z);
                } else {
                    tlVar.g(null, z);
                }
                de0Var.getImageReceiver().d = k5Var.a;
                if (fileLocation != null) {
                    this.c0 = true;
                    de0Var.n(io5.e(fileLocation), "50_50", rb0Var, null);
                } else {
                    io5 a = io5.a(1, this.I);
                    this.c0 = a != null;
                    de0Var.n(a, "50_50", rb0Var, this.I);
                }
            }
        }
        tl tlVar2 = this.r;
        if (c != 0) {
            tlVar2.j(c, z);
            qoaVar.setLeftDrawable(tlVar2);
            tlVar2.k(Integer.valueOf(pqb.w0(null, pqb.Ck, false)));
        } else {
            tlVar2.g(null, z);
            qoaVar.setLeftDrawable((Drawable) null);
        }
        a(z, false);
    }

    public final void f(int i, int i2) {
        if (this.U != i) {
            if (this.P) {
                this.M = pqb.w0(null, i, false);
            }
            this.U = i;
        }
        if (this.P) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            m49 m49Var = this.f;
            m49Var.setColorFilter(porterDuffColorFilter);
            pqb.F1(m49Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public de0 getAvatarImageView() {
        return this.b;
    }

    public wc5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        qoa qoaVar = this.e;
        if (TextUtils.isEmpty(qoaVar.getText()) || !this.c0) {
            qoaVar = this.d[4];
        }
        if (qoaVar.getLineCount() <= 1) {
            return getMeasuredHeight();
        }
        return gl.M(8.0f) + qoaVar.getTop() + qoaVar.getTextHeight();
    }

    public CharSequence getName() {
        return this.c.getText();
    }

    public TLRPC.GroupCallParticipant getParticipant() {
        return this.G;
    }

    public long getPeerId() {
        TLRPC.GroupCallParticipant groupCallParticipant = this.G;
        if (groupCallParticipant == null) {
            return 0L;
        }
        return y57.B1(groupCallParticipant.peer);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false, false);
        tl tlVar = this.s;
        if (tlVar != null) {
            tlVar.a();
        }
        tl tlVar2 = this.r;
        if (tlVar2 != null) {
            tlVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.a0) {
            gl.r(this.W);
            this.a0 = false;
        }
        AnimatorSet animatorSet = this.e0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        tl tlVar = this.s;
        if (tlVar != null) {
            tlVar.b();
        }
        tl tlVar2 = this.r;
        if (tlVar2 != null) {
            tlVar2.b();
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo.isEnabled()) {
            TLRPC.GroupCallParticipant groupCallParticipant = this.G;
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, sc6.M0((!groupCallParticipant.muted || groupCallParticipant.can_self_unmute) ? 2131742937 : 2131742874, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(58.0f), TLObject.FLAG_30));
    }

    public void setAboutVisible(boolean z) {
        qoa[] qoaVarArr = this.d;
        if (z) {
            qoaVarArr[4].setTranslationY(0.0f);
        } else {
            qoaVarArr[4].setFullAlpha(0.0f);
        }
        invalidate();
    }

    public void setAmplitude(double d) {
        wc5 wc5Var = this.a;
        if (d <= 1.5d) {
            wc5Var.c(0.0d);
            return;
        }
        boolean z = this.a0;
        sc5 sc5Var = this.W;
        if (z) {
            gl.r(sc5Var);
        }
        if (!this.b0) {
            this.b0 = true;
            a(true, false);
        }
        wc5Var.c(d);
        gl.e3(sc5Var, 500L);
        this.a0 = true;
    }

    public void setDrawAvatar(boolean z) {
        de0 de0Var = this.b;
        if (de0Var.getImageReceiver().R0 != z) {
            de0Var.getImageReceiver().v0(z, true);
        }
    }

    public void setDrawDivider(boolean z) {
        this.O = z;
        invalidate();
    }

    public void setProgressToAvatarPreview(float f) {
        this.f0 = f;
        this.c.setTranslationX((sc6.a0 ? gl.M(53.0f) : -gl.M(53.0f)) * f);
        boolean c = c();
        qoa qoaVar = this.e;
        qoa[] qoaVarArr = this.d;
        if (!c || f <= 0.0f) {
            qoaVar.setVisibility(8);
            for (int i = 0; i < qoaVarArr.length; i++) {
                if (TextUtils.isEmpty(qoaVarArr[4].getText()) || qoaVarArr[4].getLineCount() <= 1) {
                    qoaVarArr[i].setTranslationX((sc6.a0 ? gl.M(53.0f) : -gl.M(53.0f)) * f);
                    qoaVarArr[i].h(0, 0);
                } else {
                    qoaVarArr[i].h(gl.M(92.0f), sc6.a0 ? gl.M(48.0f) : gl.M(53.0f));
                    qoaVarArr[i].setFullAlpha(f);
                    qoaVarArr[i].setTranslationX(0.0f);
                    qoaVarArr[i].invalidate();
                }
            }
        } else {
            float f2 = 1.0f - f;
            qoaVar.setTranslationX((sc6.a0 ? -gl.M(53.0f) : gl.M(53.0f)) * f2);
            qoaVar.setVisibility(0);
            qoaVar.setAlpha(f);
            qoaVarArr[4].setAlpha(f2);
            qoa qoaVar2 = qoaVarArr[4];
            boolean z = sc6.a0;
            int M = gl.M(53.0f);
            if (!z) {
                M = -M;
            }
            qoaVar2.setTranslationX(M * f);
        }
        this.b.setAlpha(f == 0.0f ? 1.0f : 0.0f);
        this.a.e(this, this.b0 && f == 0.0f);
        float f3 = 1.0f - f;
        m49 m49Var = this.f;
        m49Var.setAlpha(f3);
        float f4 = (f3 * 0.4f) + 0.6f;
        m49Var.setScaleX(f4);
        m49Var.setScaleY(f4);
        invalidate();
    }

    @Override // hqb
    public final void updateColors() {
        qoa qoaVar;
        qoa[] qoaVarArr;
        qoa qoaVar2;
        try {
            this.J.setColor(pqb.w0(null, pqb.Xg, false));
            int i = this.g0;
            if (i >= 0 && (qoaVar = this.e) != null && (qoaVarArr = this.d) != null && i < qoaVarArr.length && (qoaVar2 = qoaVarArr[i]) != null) {
                nrb.a0(qoaVar2);
                qoaVar.setTextColor(qoaVarArr[this.g0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(xc5 xc5Var) {
    }
}
