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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public class vf5 extends FrameLayout implements ptb {
    public final pc0 E;
    public me2 F;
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
    public final qf5 S;
    public final qf5 T;
    public int U;
    public final qf5 V;
    public final qf5 W;
    public final uf5 a;
    public boolean a0;
    public final bf0 b;
    public boolean b0;
    public final ura c;
    public boolean c0;
    public final ura[] d;
    public final Drawable d0;
    public final ura e;
    public AnimatorSet e0;
    public final o79 f;
    public float f0;
    public int g0;
    public final l79 h;
    public final l79 n;
    public final cm r;
    public final cm s;
    public fk5 w;
    public Drawable x;
    public final rf5 y;

    /* JADX WARN: Type inference failed for: r3v1, types: [qf5] */
    /* JADX WARN: Type inference failed for: r3v2, types: [qf5] */
    /* JADX WARN: Type inference failed for: r3v4, types: [qf5] */
    /* JADX WARN: Type inference failed for: r3v5, types: [qf5] */
    public vf5(Context context) {
        super(context);
        this.d = new ura[5];
        final byte b = 0;
        this.S = new Runnable(this) { // from class: qf5
            public final /* synthetic */ vf5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i = 0;
                vf5 vf5Var = this.b;
                switch (b2) {
                    case 0:
                        vf5Var.n.O(0, null);
                        l79 l79Var = vf5Var.h;
                        l79Var.O(0, null);
                        vf5Var.f.setAnimation(l79Var);
                        break;
                    case 1:
                        o79 o79Var = vf5Var.f;
                        l79 l79Var2 = vf5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = es7.E1;
                        if (nextInt >= 32) {
                            int i3 = es7.O3;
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
                        l79Var2.L(i2);
                        l79Var2.O(i2 - 1, vf5Var.S);
                        o79Var.setAnimation(l79Var2);
                        l79Var2.I(i);
                        o79Var.d();
                        break;
                    case 2:
                        vf5Var.a(true, true);
                        break;
                    case 3:
                        vf5Var.b0 = false;
                        vf5Var.a(true, true);
                        vf5Var.a.c(0.0d);
                        vf5Var.a0 = false;
                        break;
                    default:
                        vf5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.T = new Runnable(this) { // from class: qf5
            public final /* synthetic */ vf5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i = 0;
                vf5 vf5Var = this.b;
                switch (b22) {
                    case 0:
                        vf5Var.n.O(0, null);
                        l79 l79Var = vf5Var.h;
                        l79Var.O(0, null);
                        vf5Var.f.setAnimation(l79Var);
                        break;
                    case 1:
                        o79 o79Var = vf5Var.f;
                        l79 l79Var2 = vf5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = es7.E1;
                        if (nextInt >= 32) {
                            int i3 = es7.O3;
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
                        l79Var2.L(i2);
                        l79Var2.O(i2 - 1, vf5Var.S);
                        o79Var.setAnimation(l79Var2);
                        l79Var2.I(i);
                        o79Var.d();
                        break;
                    case 2:
                        vf5Var.a(true, true);
                        break;
                    case 3:
                        vf5Var.b0 = false;
                        vf5Var.a(true, true);
                        vf5Var.a.c(0.0d);
                        vf5Var.a0 = false;
                        break;
                    default:
                        vf5Var.a(true, true);
                        break;
                }
            }
        };
        this.U = wtb.ih;
        final byte b3 = 2;
        this.V = new Runnable(this) { // from class: qf5
            public final /* synthetic */ vf5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                int i = 0;
                vf5 vf5Var = this.b;
                switch (b22) {
                    case 0:
                        vf5Var.n.O(0, null);
                        l79 l79Var = vf5Var.h;
                        l79Var.O(0, null);
                        vf5Var.f.setAnimation(l79Var);
                        break;
                    case 1:
                        o79 o79Var = vf5Var.f;
                        l79 l79Var2 = vf5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = es7.E1;
                        if (nextInt >= 32) {
                            int i3 = es7.O3;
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
                        l79Var2.L(i2);
                        l79Var2.O(i2 - 1, vf5Var.S);
                        o79Var.setAnimation(l79Var2);
                        l79Var2.I(i);
                        o79Var.d();
                        break;
                    case 2:
                        vf5Var.a(true, true);
                        break;
                    case 3:
                        vf5Var.b0 = false;
                        vf5Var.a(true, true);
                        vf5Var.a.c(0.0d);
                        vf5Var.a0 = false;
                        break;
                    default:
                        vf5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.W = new Runnable(this) { // from class: qf5
            public final /* synthetic */ vf5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b4;
                int i = 0;
                vf5 vf5Var = this.b;
                switch (b22) {
                    case 0:
                        vf5Var.n.O(0, null);
                        l79 l79Var = vf5Var.h;
                        l79Var.O(0, null);
                        vf5Var.f.setAnimation(l79Var);
                        break;
                    case 1:
                        o79 o79Var = vf5Var.f;
                        l79 l79Var2 = vf5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = es7.E1;
                        if (nextInt >= 32) {
                            int i3 = es7.O3;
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
                        l79Var2.L(i2);
                        l79Var2.O(i2 - 1, vf5Var.S);
                        o79Var.setAnimation(l79Var2);
                        l79Var2.I(i);
                        o79Var.d();
                        break;
                    case 2:
                        vf5Var.a(true, true);
                        break;
                    case 3:
                        vf5Var.b0 = false;
                        vf5Var.a(true, true);
                        vf5Var.a.c(0.0d);
                        vf5Var.a0 = false;
                        break;
                    default:
                        vf5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b5 = 4;
        new Runnable(this) { // from class: qf5
            public final /* synthetic */ vf5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b5;
                int i = 0;
                vf5 vf5Var = this.b;
                switch (b22) {
                    case 0:
                        vf5Var.n.O(0, null);
                        l79 l79Var = vf5Var.h;
                        l79Var.O(0, null);
                        vf5Var.f.setAnimation(l79Var);
                        break;
                    case 1:
                        o79 o79Var = vf5Var.f;
                        l79 l79Var2 = vf5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = es7.E1;
                        if (nextInt >= 32) {
                            int i3 = es7.O3;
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
                        l79Var2.L(i2);
                        l79Var2.O(i2 - 1, vf5Var.S);
                        o79Var.setAnimation(l79Var2);
                        l79Var2.I(i);
                        o79Var.d();
                        break;
                    case 2:
                        vf5Var.a(true, true);
                        break;
                    case 3:
                        vf5Var.b0 = false;
                        vf5Var.a(true, true);
                        vf5Var.a.c(0.0d);
                        vf5Var.a0 = false;
                        break;
                    default:
                        vf5Var.a(true, true);
                        break;
                }
            }
        };
        this.g0 = -1;
        Paint paint = new Paint();
        this.J = paint;
        paint.setColor(wtb.w0(null, wtb.Xg, false));
        this.E = new pc0((stb) null);
        setClipChildren(false);
        bf0 bf0Var = new bf0(context);
        this.b = bf0Var;
        bf0Var.setRoundRadius(pl.M(24.0f));
        boolean z = qf6.a0;
        addView(bf0Var, sye.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
        rf5 rf5Var = new rf5(this, context);
        this.y = rf5Var;
        rf5Var.setSize(pl.M(26.0f));
        rf5Var.setProgressColor(-1);
        rf5Var.setNoProgress(false);
        boolean z2 = qf6.a0;
        addView(rf5Var, sye.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 11.0f, 6.0f, z2 ? 11.0f : 0.0f, 0.0f));
        pl.V3(rf5Var, false, 1.0f, true, false);
        ura uraVar = new ura(context);
        this.c = uraVar;
        uub.W(uraVar, wtb.eh, null);
        uraVar.setTypeface(pl.o());
        uraVar.setTextSize(16);
        uraVar.setDrawablePadding(pl.M(6.0f));
        uraVar.setGravity((qf6.a0 ? 5 : 3) | 48);
        boolean z3 = qf6.a0;
        addView(uraVar, sye.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 10.0f, z3 ? 67.0f : 54.0f, 0.0f));
        this.r = new cm(pl.M(20.0f), 9, uraVar, false);
        this.s = new cm(pl.M(20.0f), 9, uraVar, false);
        Drawable drawable = context.getResources().getDrawable(R.drawable.voice_volume_mini);
        this.d0 = drawable;
        uub.x(this, drawable, wtb.hh, null, PorterDuff.Mode.MULTIPLY);
        int i = 0;
        while (true) {
            ura[] uraVarArr = this.d;
            if (i >= uraVarArr.length) {
                break;
            }
            uraVarArr[i] = new sf5(this, context, i);
            this.d[i].setTextSize(15);
            this.d[i].setGravity((qf6.a0 ? 5 : 3) | 48);
            if (i == 4) {
                this.d[i].setBuildFullLayout(true);
                uub.W(this.d[i], wtb.ih, null);
                View view = this.d[i];
                boolean z4 = qf6.a0;
                addView(view, sye.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 54.0f : 67.0f, 32.0f, z4 ? 67.0f : 54.0f, 0.0f));
            } else {
                if (i == 0) {
                    uub.W(this.d[i], wtb.gh, null);
                    this.d[i].k(qf6.M0(2131748620, null));
                } else if (i == 1) {
                    uub.W(this.d[i], wtb.hh, null);
                    this.d[i].k(qf6.M0(2131744984, null));
                    this.d[i].setDrawablePadding(pl.M(2.0f));
                } else if (i == 2) {
                    uub.W(this.d[i], wtb.jh, null);
                    this.d[i].k(qf6.M0(2131742993, null));
                } else if (i == 3) {
                    uub.W(this.d[i], wtb.gh, null);
                    this.d[i].k(qf6.M0(2131742492, null));
                }
                View view2 = this.d[i];
                boolean z5 = qf6.a0;
                addView(view2, sye.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 54.0f : 67.0f, 32.0f, z5 ? 67.0f : 54.0f, 0.0f));
            }
            i++;
        }
        ura uraVar2 = new ura(context);
        this.e = uraVar2;
        uraVar2.setMaxLines(3);
        uraVar2.setTextSize(15);
        uub.W(uraVar2, wtb.ih, null);
        uraVar2.setVisibility(8);
        addView(uraVar2, sye.d(-1, 60.0f, (qf6.a0 ? 5 : 3) | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        l79 l79Var = new l79(R.raw.voice_outlined2, pl.M(34.0f), pl.M(32.0f), true, null);
        this.h = l79Var;
        this.n = new l79(R.raw.hand_1, pl.M(34.0f), pl.M(32.0f), true, null);
        o79 o79Var = new o79(context);
        this.f = o79Var;
        o79Var.setScaleType(ImageView.ScaleType.CENTER);
        o79Var.setAnimation(l79Var);
        fg0 f0 = wtb.f0(wtb.w0(null, this.U, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(f0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        o79Var.setBackground(f0);
        o79Var.setImportantForAccessibility(2);
        addView(o79Var, sye.d(48, -1.0f, (qf6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        o79Var.setOnClickListener(new oe5(this, b4));
        this.a = new uf5(pl.M(26.0f), pl.M(29.0f));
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
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, android.widget.FrameLayout, java.lang.Object, vf5] */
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
        boolean L;
        ?? r11;
        boolean z4;
        boolean z5;
        int w02;
        if (this.F == null) {
            return;
        }
        boolean z6 = true;
        boolean z7 = (c() && this.G.raise_hand_rating == 0) ? false : true;
        o79 o79Var = this.f;
        o79Var.setEnabled(z7);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        TLRPC.GroupCallParticipant groupCallParticipant = this.G;
        boolean z8 = elapsedRealtime - groupCallParticipant.lastVoiceUpdateTime < 500 ? groupCallParticipant.hasVoiceDelayed : groupCallParticipant.hasVoice;
        if (!z2) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.G.lastSpeakTime;
            boolean z9 = uptimeMillis < 500;
            if (!this.b0 || !z9 || z8) {
                this.b0 = z9;
                boolean z10 = this.a0;
                qf5 qf5Var = this.W;
                if (z10) {
                    pl.r(qf5Var);
                    this.a0 = false;
                }
                if (this.b0) {
                    pl.f3(qf5Var, 500 - uptimeMillis);
                    this.a0 = true;
                }
            }
        }
        TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) this.F.d.f(u87.C1(this.G.peer));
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
        qf5 qf5Var2 = this.V;
        pl.r(qf5Var2);
        TLRPC.GroupCallParticipant groupCallParticipant3 = this.G;
        if ((groupCallParticipant3.muted && !this.b0) || z11) {
            if (groupCallParticipant3.can_self_unmute) {
                if (!z11) {
                    w0 = wtb.w0(null, this.U, false);
                    this.P = true;
                    b = !isEmpty ? (byte) 4 : (byte) 0;
                }
            } else if (groupCallParticipant3.raise_hand_rating != 0) {
                z5 = true;
                if (z5) {
                    w02 = wtb.w0(null, wtb.jh, false);
                    if (!z11) {
                    }
                    b2 = 2;
                } else {
                    w02 = wtb.w0(null, wtb.gh, false);
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    long j = this.G.lastRaiseHandDate;
                    long j2 = elapsedRealtime2 - j;
                    if (j == 0 || j2 > 5000) {
                        if (!z11) {
                        }
                        b2 = 2;
                    } else {
                        pl.f3(qf5Var2, 5000 - j2);
                        b2 = 3;
                    }
                }
                int i3 = w02;
                z3 = z5;
                w0 = i3;
                c = c();
                ura[] uraVarArr = this.d;
                if (!c) {
                }
                c2 = c();
                ura uraVar = this.e;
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
            ura[] uraVarArr2 = this.d;
            if (!c) {
            }
            c2 = c();
            ura uraVar2 = this.e;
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
                w0 = wtb.w0(null, wtb.hh, false);
                b2 = 1;
                z3 = false;
                c = c();
                ura[] uraVarArr22 = this.d;
                if (!c) {
                    uub.W(uraVarArr22[4], this.U, null);
                }
                c2 = c();
                ura uraVar22 = this.e;
                if (!c2) {
                    boolean z14 = this.c0;
                    if (isEmpty) {
                        TLRPC.User user = this.H;
                        if (z14) {
                            if (user != null) {
                                uraVarArr22[4].k(qf6.M0(2131743903, null));
                            } else {
                                uraVarArr22[4].k(qf6.M0(2131743902, null));
                            }
                            uub.W(uraVarArr22[4], this.U, null);
                        } else {
                            if (user != null) {
                                uraVarArr22[4].k(qf6.M0(2131743900, null));
                            } else {
                                uraVarArr22[4].k(qf6.M0(2131743899, null));
                            }
                            uub.W(uraVarArr22[4], this.U, null);
                        }
                    } else if (z14) {
                        uraVarArr22[4].k(qf6.M0(2131743780, null));
                        uub.W(uraVarArr22[4], wtb.gh, null);
                    } else {
                        uraVarArr22[4].k(qf6.M0(2131743901, null));
                        uub.W(uraVarArr22[4], this.U, null);
                    }
                    if (isEmpty) {
                        uraVar22.l(uraVarArr22[b2].getText(), false);
                        this.g0 = b2;
                        uraVar22.setTag(R.id.theme_bind, null);
                        uraVar22.setTextColor(uraVarArr22[b2].getTextColor());
                    } else {
                        uraVar22.l(pl.L2(this.G.about), false);
                        this.g0 = -1;
                        uub.W(uraVar22, wtb.ih, null);
                    }
                } else if (isEmpty) {
                    uraVarArr22[4].k("");
                    uraVar22.l("", false);
                } else {
                    uraVarArr22[4].k(pl.L2(this.G.about));
                    uraVar22.l("", false);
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
                        ofFloat.addUpdateListener(new pn(this, i4, w0, z6 ? 1 : 0));
                        arrayList.add(ofFloat);
                        if (b2 != 1) {
                            int H = oe2.H(this.G);
                            int i5 = H / 100;
                            if (i5 != 100) {
                                i = 0;
                                uraVarArr22[1].setLeftDrawable(this.d0);
                                ura uraVar3 = uraVarArr22[1];
                                if (H < 100) {
                                    i5 = 1;
                                }
                                uraVar3.k(qf6.a0("SpeakingWithVolume", null, 2131744983, Integer.valueOf(i5)));
                            } else {
                                i = 0;
                                uraVarArr22[1].setLeftDrawable((Drawable) null);
                                uraVarArr22[1].k(qf6.M0(2131744984, null));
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
                                    while (i6 < uraVarArr22.length) {
                                        ura uraVar4 = uraVarArr22[i6];
                                        float M2 = i6 == b2 ? 0.0f : pl.M(f);
                                        float[] fArr = new float[1];
                                        fArr[i] = M2;
                                        arrayList.add(ObjectAnimator.ofFloat(uraVar4, (Property<ura, Float>) property2, fArr));
                                        ura uraVar5 = uraVarArr22[i6];
                                        float[] fArr2 = new float[1];
                                        fArr2[i] = i6 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(uraVar5, (Property<ura, Float>) property, fArr2));
                                        i6++;
                                        f = -2.0f;
                                    }
                                } else {
                                    int i7 = i;
                                    while (i7 < uraVarArr22.length) {
                                        ura uraVar6 = uraVarArr22[i7];
                                        if (i7 == b2) {
                                            M = 0.0f;
                                        } else {
                                            M = pl.M(i7 == 0 ? 2.0f : -2.0f);
                                        }
                                        float[] fArr3 = new float[1];
                                        fArr3[i] = M;
                                        arrayList.add(ObjectAnimator.ofFloat(uraVar6, (Property<ura, Float>) property2, fArr3));
                                        ura uraVar7 = uraVarArr22[i7];
                                        float[] fArr4 = new float[1];
                                        fArr4[i] = i7 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(uraVar7, (Property<ura, Float>) property, fArr4));
                                        i7++;
                                    }
                                }
                            } else {
                                b(b2);
                            }
                            this.Q = b2;
                        }
                        uf5 uf5Var = this.a;
                        uf5Var.i = b2;
                        if (!z) {
                            uf5Var.j = b2 != 1 ? 1.0f : 0.0f;
                        }
                        if (arrayList != null) {
                            AnimatorSet animatorSet2 = this.e0;
                            if (animatorSet2 != null) {
                                animatorSet2.cancel();
                                this.e0 = null;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.e0 = animatorSet3;
                            animatorSet3.addListener(new uz1(this, b2, (byte) 2));
                            this.e0.playTogether(arrayList);
                            this.e0.setDuration(180L);
                            this.e0.start();
                        }
                        if (!z && this.K == z12 && this.L == z3) {
                            z4 = i;
                        } else {
                            l79 l79Var = this.h;
                            if (z3) {
                                o79Var.setAnimation(l79Var);
                                l79Var.O(i, null);
                                if (!z12) {
                                    i2 = 42;
                                } else if (this.L) {
                                    L = l79Var.L(21);
                                } else {
                                    i2 = 64;
                                }
                                L = l79Var.L(i2);
                            } else {
                                L = l79Var.L(84);
                                if (z) {
                                    l79Var.O(83, this.T);
                                } else {
                                    l79Var.O(i, null);
                                }
                            }
                            if (z) {
                                r11 = 0;
                                l79Var.J(l79Var.f - 1, false, true);
                                o79Var.invalidate();
                            } else {
                                if (L) {
                                    if (b2 == 3) {
                                        l79Var.I(63);
                                    } else if (z12 && this.L && !z3) {
                                        l79Var.I(0);
                                    } else if (z12) {
                                        l79Var.I(43);
                                    } else {
                                        l79Var.I(21);
                                    }
                                }
                                o79Var.d();
                                r11 = 0;
                            }
                            this.K = z12;
                            this.L = z3;
                            z4 = r11;
                        }
                        if (!this.b0) {
                            uf5Var.c(0.0d);
                        }
                        uf5Var.e(this, (this.b0 || this.f0 != 0.0f) ? z4 : true);
                        return;
                    }
                    this.M = w0;
                    o79Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
                    wtb.F1(o79Var.getDrawable(), w0 & 620756991, true);
                }
                arrayList = null;
                if (b2 != 1) {
                }
                if (!c()) {
                }
                uf5 uf5Var2 = this.a;
                uf5Var2.i = b2;
                if (!z) {
                }
                if (arrayList != null) {
                }
                if (!z) {
                }
                l79 l79Var2 = this.h;
                if (z3) {
                }
                if (z) {
                }
                this.K = z12;
                this.L = z3;
                z4 = r11;
                if (!this.b0) {
                }
                uf5Var2.e(this, (this.b0 || this.f0 != 0.0f) ? z4 : true);
                return;
            }
            w0 = wtb.w0(null, this.U, false);
            b = !isEmpty ? (byte) 4 : (byte) 0;
            this.P = true;
        }
        b2 = b;
        z3 = false;
        c = c();
        ura[] uraVarArr222 = this.d;
        if (!c) {
        }
        c2 = c();
        ura uraVar222 = this.e;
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
        ura[] uraVarArr;
        float M;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            uraVarArr = this.d;
            if (i3 >= uraVarArr.length) {
                break;
            }
            uraVarArr[i3].setImportantForAccessibility(i3 == i ? 1 : 2);
            i3++;
        }
        if (i == 0) {
            while (i2 < uraVarArr.length) {
                uraVarArr[i2].setTranslationY(i2 == i ? 0.0f : pl.M(-2.0f));
                uraVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
                i2++;
            }
            return;
        }
        while (i2 < uraVarArr.length) {
            ura uraVar = uraVarArr[i2];
            if (i2 == i) {
                M = 0.0f;
            } else {
                M = pl.M(i2 == 0 ? 2.0f : -2.0f);
            }
            uraVar.setTranslationY(M);
            uraVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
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
            float M = qf6.a0 ? 0.0f : pl.M(68.0f);
            canvas2 = canvas;
            canvas2.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth() - (qf6.a0 ? pl.M(68.0f) : 0), getMeasuredHeight() - 1, paint);
            paint.setAlpha(alpha);
        } else {
            canvas2 = canvas;
        }
        bf0 bf0Var = this.b;
        int measuredWidth = (bf0Var.getMeasuredWidth() / 2) + bf0Var.getLeft();
        int measuredHeight = (bf0Var.getMeasuredHeight() / 2) + bf0Var.getTop();
        uf5 uf5Var = this.a;
        uf5Var.f();
        if (this.f0 == 0.0f) {
            uf5Var.a(canvas2, measuredWidth, measuredHeight, this);
        }
        bf0Var.setScaleX(uf5Var.b());
        bf0Var.setScaleY(uf5Var.b());
        float b = uf5Var.b();
        rf5 rf5Var = this.y;
        rf5Var.setScaleX(b);
        rf5Var.setScaleY(uf5Var.b());
        super.dispatchDraw(canvas2);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(k5 k5Var, TLRPC.GroupCallParticipant groupCallParticipant, me2 me2Var, long j, TLRPC.FileLocation fileLocation, boolean z) {
        long c;
        this.F = me2Var;
        this.N = k5Var;
        this.R = j;
        this.G = groupCallParticipant;
        long C1 = u87.C1(groupCallParticipant.peer);
        k5 k5Var2 = this.N;
        ura uraVar = this.c;
        bf0 bf0Var = this.b;
        pc0 pc0Var = this.E;
        cm cmVar = this.s;
        if (C1 > 0) {
            TLRPC.User X1 = ah7.s1(k5Var2.a).X1(Long.valueOf(C1));
            this.H = X1;
            this.I = null;
            int i = this.N.a;
            pc0Var.q(X1);
            uraVar.l(mhc.r(this.H), false);
            c = vh3.c(this.H);
            TLRPC.User user = this.H;
            if (user != null) {
                if (user.verified) {
                    fk5 fk5Var = this.w;
                    if (fk5Var == null) {
                        fk5Var = new fk5(getContext());
                    }
                    this.w = fk5Var;
                    cmVar.g(fk5Var, z);
                } else if (vh3.f(user.emoji_status) != 0) {
                    cmVar.j(vh3.f(this.H.emoji_status), z);
                }
                cmVar.k(Integer.valueOf(wtb.w0(null, wtb.Ck, false)));
                uraVar.i(cmVar);
                ImageReceiver imageReceiver = bf0Var.getImageReceiver();
                int i2 = k5Var.a;
                imageReceiver.d = i2;
                if (fileLocation == null) {
                    this.c0 = true;
                    bf0Var.n(er5.e(fileLocation), "50_50", pc0Var, null);
                } else {
                    er5 l = er5.l(i2, 1, this.H);
                    this.c0 = l != null;
                    bf0Var.n(l, "50_50", pc0Var, this.H);
                }
            }
            TLRPC.User user2 = this.H;
            if (user2 == null || !user2.premium) {
                cmVar.g(null, z);
            } else {
                if (this.x == null) {
                    this.x = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                    this.x = new tf5(pl.M(14.0f), pl.M(14.0f), this.x);
                }
                cmVar.g(this.x, z);
            }
            cmVar.k(Integer.valueOf(wtb.w0(null, wtb.Ck, false)));
            uraVar.i(cmVar);
            ImageReceiver imageReceiver2 = bf0Var.getImageReceiver();
            int i22 = k5Var.a;
            imageReceiver2.d = i22;
            if (fileLocation == null) {
            }
        } else {
            TLRPC.Chat M0 = ah7.s1(k5Var2.a).M0(Long.valueOf(-C1));
            this.I = M0;
            this.H = null;
            int i3 = this.N.a;
            pc0Var.p(M0);
            c = vh3.c(this.I);
            TLRPC.Chat chat = this.I;
            if (chat != null) {
                uraVar.l(chat.title, false);
                TLRPC.Chat chat2 = this.I;
                if (chat2.verified) {
                    fk5 fk5Var2 = this.w;
                    if (fk5Var2 == null) {
                        fk5Var2 = new fk5(getContext());
                    }
                    this.w = fk5Var2;
                    cmVar.g(fk5Var2, z);
                } else if (vh3.f(chat2.emoji_status) != 0) {
                    cmVar.j(vh3.f(this.I.emoji_status), z);
                } else {
                    cmVar.g(null, z);
                }
                bf0Var.getImageReceiver().d = k5Var.a;
                if (fileLocation != null) {
                    this.c0 = true;
                    bf0Var.n(er5.e(fileLocation), "50_50", pc0Var, null);
                } else {
                    er5 a = er5.a(1, this.I);
                    this.c0 = a != null;
                    bf0Var.n(a, "50_50", pc0Var, this.I);
                }
            }
        }
        cm cmVar2 = this.r;
        if (c != 0) {
            cmVar2.j(c, z);
            uraVar.setLeftDrawable(cmVar2);
            cmVar2.k(Integer.valueOf(wtb.w0(null, wtb.Ck, false)));
        } else {
            cmVar2.g(null, z);
            uraVar.setLeftDrawable((Drawable) null);
        }
        a(z, false);
    }

    public final void f(int i, int i2) {
        if (this.U != i) {
            if (this.P) {
                this.M = wtb.w0(null, i, false);
            }
            this.U = i;
        }
        if (this.P) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            o79 o79Var = this.f;
            o79Var.setColorFilter(porterDuffColorFilter);
            wtb.F1(o79Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public bf0 getAvatarImageView() {
        return this.b;
    }

    public uf5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        ura uraVar = this.e;
        if (TextUtils.isEmpty(uraVar.getText()) || !this.c0) {
            uraVar = this.d[4];
        }
        if (uraVar.getLineCount() <= 1) {
            return getMeasuredHeight();
        }
        return pl.M(8.0f) + uraVar.getTop() + uraVar.getTextHeight();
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
        return u87.C1(groupCallParticipant.peer);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false, false);
        cm cmVar = this.s;
        if (cmVar != null) {
            cmVar.a();
        }
        cm cmVar2 = this.r;
        if (cmVar2 != null) {
            cmVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.a0) {
            pl.r(this.W);
            this.a0 = false;
        }
        AnimatorSet animatorSet = this.e0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        cm cmVar = this.s;
        if (cmVar != null) {
            cmVar.b();
        }
        cm cmVar2 = this.r;
        if (cmVar2 != null) {
            cmVar2.b();
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo.isEnabled()) {
            TLRPC.GroupCallParticipant groupCallParticipant = this.G;
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, qf6.M0((!groupCallParticipant.muted || groupCallParticipant.can_self_unmute) ? 2131742929 : 2131742866, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(58.0f), TLObject.FLAG_30));
    }

    public void setAboutVisible(boolean z) {
        ura[] uraVarArr = this.d;
        if (z) {
            uraVarArr[4].setTranslationY(0.0f);
        } else {
            uraVarArr[4].setFullAlpha(0.0f);
        }
        invalidate();
    }

    public void setAmplitude(double d) {
        uf5 uf5Var = this.a;
        if (d <= 1.5d) {
            uf5Var.c(0.0d);
            return;
        }
        boolean z = this.a0;
        qf5 qf5Var = this.W;
        if (z) {
            pl.r(qf5Var);
        }
        if (!this.b0) {
            this.b0 = true;
            a(true, false);
        }
        uf5Var.c(d);
        pl.f3(qf5Var, 500L);
        this.a0 = true;
    }

    public void setDrawAvatar(boolean z) {
        bf0 bf0Var = this.b;
        if (bf0Var.getImageReceiver().R0 != z) {
            bf0Var.getImageReceiver().v0(z, true);
        }
    }

    public void setDrawDivider(boolean z) {
        this.O = z;
        invalidate();
    }

    public void setProgressToAvatarPreview(float f) {
        this.f0 = f;
        this.c.setTranslationX((qf6.a0 ? pl.M(53.0f) : -pl.M(53.0f)) * f);
        boolean c = c();
        ura uraVar = this.e;
        ura[] uraVarArr = this.d;
        if (!c || f <= 0.0f) {
            uraVar.setVisibility(8);
            for (int i = 0; i < uraVarArr.length; i++) {
                if (TextUtils.isEmpty(uraVarArr[4].getText()) || uraVarArr[4].getLineCount() <= 1) {
                    uraVarArr[i].setTranslationX((qf6.a0 ? pl.M(53.0f) : -pl.M(53.0f)) * f);
                    uraVarArr[i].h(0, 0);
                } else {
                    uraVarArr[i].h(pl.M(92.0f), qf6.a0 ? pl.M(48.0f) : pl.M(53.0f));
                    uraVarArr[i].setFullAlpha(f);
                    uraVarArr[i].setTranslationX(0.0f);
                    uraVarArr[i].invalidate();
                }
            }
        } else {
            float f2 = 1.0f - f;
            uraVar.setTranslationX((qf6.a0 ? -pl.M(53.0f) : pl.M(53.0f)) * f2);
            uraVar.setVisibility(0);
            uraVar.setAlpha(f);
            uraVarArr[4].setAlpha(f2);
            ura uraVar2 = uraVarArr[4];
            boolean z = qf6.a0;
            int M = pl.M(53.0f);
            if (!z) {
                M = -M;
            }
            uraVar2.setTranslationX(M * f);
        }
        this.b.setAlpha(f == 0.0f ? 1.0f : 0.0f);
        this.a.e(this, this.b0 && f == 0.0f);
        float f3 = 1.0f - f;
        o79 o79Var = this.f;
        o79Var.setAlpha(f3);
        float f4 = (f3 * 0.4f) + 0.6f;
        o79Var.setScaleX(f4);
        o79Var.setScaleY(f4);
        invalidate();
    }

    @Override // ptb
    public final void updateColors() {
        ura uraVar;
        ura[] uraVarArr;
        ura uraVar2;
        try {
            this.J.setColor(wtb.w0(null, wtb.Xg, false));
            int i = this.g0;
            if (i >= 0 && (uraVar = this.e) != null && (uraVarArr = this.d) != null && i < uraVarArr.length && (uraVar2 = uraVarArr[i]) != null) {
                uub.a0(uraVar2);
                uraVar.setTextColor(uraVarArr[this.g0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(vf5 vf5Var) {
    }
}
