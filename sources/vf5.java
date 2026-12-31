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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class vf5 extends FrameLayout implements tue {
    public final nd0 H;
    public ed2 I;
    public xyb J;
    public s8d K;
    public iqb L;
    public final Paint M;
    public boolean N;
    public boolean O;
    public int P;
    public l5 Q;
    public boolean R;
    public boolean S;
    public byte T;
    public long U;
    public final qf5 V;
    public final qf5 W;
    public final uf5 a;
    public int a0;
    public final wf0 b;
    public final qf5 b0;
    public final kpa c;
    public final qf5 c0;
    public final kpa[] d;
    public boolean d0;
    public final kpa e;
    public boolean e0;
    public final d79 f;
    public boolean f0;
    public final Drawable g0;
    public final a79 h;
    public AnimatorSet h0;
    public float i0;
    public int j0;
    public final a79 n;
    public final cn r;
    public final cn s;
    public vj5 w;
    public Drawable x;
    public final rf5 y;

    /* JADX WARN: Type inference failed for: r3v1, types: [qf5] */
    /* JADX WARN: Type inference failed for: r3v2, types: [qf5] */
    /* JADX WARN: Type inference failed for: r3v4, types: [qf5] */
    /* JADX WARN: Type inference failed for: r3v5, types: [qf5] */
    public vf5(Context context) {
        super(context);
        this.d = new kpa[5];
        final byte b = 0;
        this.V = new Runnable(this) { // from class: qf5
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
                        a79 a79Var = vf5Var.h;
                        a79Var.O(0, null);
                        vf5Var.f.setAnimation(a79Var);
                        break;
                    case 1:
                        d79 d79Var = vf5Var.f;
                        a79 a79Var2 = vf5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ws7.E1;
                        if (nextInt >= 32) {
                            int i3 = 240;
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
                        a79Var2.L(i2);
                        a79Var2.O(i2 - 1, vf5Var.V);
                        d79Var.setAnimation(a79Var2);
                        a79Var2.I(i);
                        d79Var.d();
                        break;
                    case 2:
                        vf5Var.a(true, true);
                        break;
                    case 3:
                        vf5Var.e0 = false;
                        vf5Var.a(true, true);
                        vf5Var.a.c(0.0d);
                        vf5Var.d0 = false;
                        break;
                    default:
                        vf5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.W = new Runnable(this) { // from class: qf5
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
                        a79 a79Var = vf5Var.h;
                        a79Var.O(0, null);
                        vf5Var.f.setAnimation(a79Var);
                        break;
                    case 1:
                        d79 d79Var = vf5Var.f;
                        a79 a79Var2 = vf5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ws7.E1;
                        if (nextInt >= 32) {
                            int i3 = 240;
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
                        a79Var2.L(i2);
                        a79Var2.O(i2 - 1, vf5Var.V);
                        d79Var.setAnimation(a79Var2);
                        a79Var2.I(i);
                        d79Var.d();
                        break;
                    case 2:
                        vf5Var.a(true, true);
                        break;
                    case 3:
                        vf5Var.e0 = false;
                        vf5Var.a(true, true);
                        vf5Var.a.c(0.0d);
                        vf5Var.d0 = false;
                        break;
                    default:
                        vf5Var.a(true, true);
                        break;
                }
            }
        };
        this.a0 = ave.ah;
        final byte b3 = 2;
        this.b0 = new Runnable(this) { // from class: qf5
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
                        a79 a79Var = vf5Var.h;
                        a79Var.O(0, null);
                        vf5Var.f.setAnimation(a79Var);
                        break;
                    case 1:
                        d79 d79Var = vf5Var.f;
                        a79 a79Var2 = vf5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ws7.E1;
                        if (nextInt >= 32) {
                            int i3 = 240;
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
                        a79Var2.L(i2);
                        a79Var2.O(i2 - 1, vf5Var.V);
                        d79Var.setAnimation(a79Var2);
                        a79Var2.I(i);
                        d79Var.d();
                        break;
                    case 2:
                        vf5Var.a(true, true);
                        break;
                    case 3:
                        vf5Var.e0 = false;
                        vf5Var.a(true, true);
                        vf5Var.a.c(0.0d);
                        vf5Var.d0 = false;
                        break;
                    default:
                        vf5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.c0 = new Runnable(this) { // from class: qf5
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
                        a79 a79Var = vf5Var.h;
                        a79Var.O(0, null);
                        vf5Var.f.setAnimation(a79Var);
                        break;
                    case 1:
                        d79 d79Var = vf5Var.f;
                        a79 a79Var2 = vf5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ws7.E1;
                        if (nextInt >= 32) {
                            int i3 = 240;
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
                        a79Var2.L(i2);
                        a79Var2.O(i2 - 1, vf5Var.V);
                        d79Var.setAnimation(a79Var2);
                        a79Var2.I(i);
                        d79Var.d();
                        break;
                    case 2:
                        vf5Var.a(true, true);
                        break;
                    case 3:
                        vf5Var.e0 = false;
                        vf5Var.a(true, true);
                        vf5Var.a.c(0.0d);
                        vf5Var.d0 = false;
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
                        a79 a79Var = vf5Var.h;
                        a79Var.O(0, null);
                        vf5Var.f.setAnimation(a79Var);
                        break;
                    case 1:
                        d79 d79Var = vf5Var.f;
                        a79 a79Var2 = vf5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ws7.E1;
                        if (nextInt >= 32) {
                            int i3 = 240;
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
                        a79Var2.L(i2);
                        a79Var2.O(i2 - 1, vf5Var.V);
                        d79Var.setAnimation(a79Var2);
                        a79Var2.I(i);
                        d79Var.d();
                        break;
                    case 2:
                        vf5Var.a(true, true);
                        break;
                    case 3:
                        vf5Var.e0 = false;
                        vf5Var.a(true, true);
                        vf5Var.a.c(0.0d);
                        vf5Var.d0 = false;
                        break;
                    default:
                        vf5Var.a(true, true);
                        break;
                }
            }
        };
        this.j0 = -1;
        Paint paint = new Paint();
        this.M = paint;
        paint.setColor(ave.v0(null, ave.Pg, false));
        this.H = new nd0((wue) null);
        setClipChildren(false);
        wf0 wf0Var = new wf0(context);
        this.b = wf0Var;
        wf0Var.setRoundRadius(pm.M(24.0f));
        boolean z = rf6.a0;
        addView(wf0Var, g2i.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
        rf5 rf5Var = new rf5(this, context);
        this.y = rf5Var;
        rf5Var.setSize(pm.M(26.0f));
        rf5Var.setProgressColor(-1);
        rf5Var.setNoProgress(false);
        boolean z2 = rf6.a0;
        addView(rf5Var, g2i.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 11.0f, 6.0f, z2 ? 11.0f : 0.0f, 0.0f));
        pm.Y3(rf5Var, false, 1.0f, true, false);
        kpa kpaVar = new kpa(context);
        this.c = kpaVar;
        bwe.W(kpaVar, ave.Wg, null);
        kpaVar.setTypeface(pm.o());
        kpaVar.setTextSize(16);
        kpaVar.setDrawablePadding(pm.M(6.0f));
        kpaVar.setGravity((rf6.a0 ? 5 : 3) | 48);
        boolean z3 = rf6.a0;
        addView(kpaVar, g2i.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 10.0f, z3 ? 67.0f : 54.0f, 0.0f));
        this.r = new cn(pm.M(20.0f), 9, kpaVar, false);
        this.s = new cn(pm.M(20.0f), 9, kpaVar, false);
        Drawable drawable = context.getResources().getDrawable(R.drawable.voice_volume_mini);
        this.g0 = drawable;
        bwe.x(this, drawable, ave.Zg, null, PorterDuff.Mode.MULTIPLY);
        int i = 0;
        while (true) {
            kpa[] kpaVarArr = this.d;
            if (i >= kpaVarArr.length) {
                break;
            }
            kpaVarArr[i] = new sf5(this, context, i);
            this.d[i].setTextSize(15);
            this.d[i].setGravity((rf6.a0 ? 5 : 3) | 48);
            if (i == 4) {
                this.d[i].setBuildFullLayout(true);
                bwe.W(this.d[i], ave.ah, null);
                View view = this.d[i];
                boolean z4 = rf6.a0;
                addView(view, g2i.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 54.0f : 67.0f, 32.0f, z4 ? 67.0f : 54.0f, 0.0f));
            } else {
                if (i == 0) {
                    bwe.W(this.d[i], ave.Yg, null);
                    this.d[i].k(rf6.M0(2131748513, null));
                } else if (i == 1) {
                    bwe.W(this.d[i], ave.Zg, null);
                    this.d[i].k(rf6.M0(2131744763, null));
                    this.d[i].setDrawablePadding(pm.M(2.0f));
                } else if (i == 2) {
                    bwe.W(this.d[i], ave.bh, null);
                    this.d[i].k(rf6.M0(2131742765, null));
                } else if (i == 3) {
                    bwe.W(this.d[i], ave.Yg, null);
                    this.d[i].k(rf6.M0(2131742259, null));
                }
                View view2 = this.d[i];
                boolean z5 = rf6.a0;
                addView(view2, g2i.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 54.0f : 67.0f, 32.0f, z5 ? 67.0f : 54.0f, 0.0f));
            }
            i++;
        }
        kpa kpaVar2 = new kpa(context);
        this.e = kpaVar2;
        kpaVar2.setMaxLines(3);
        kpaVar2.setTextSize(15);
        bwe.W(kpaVar2, ave.ah, null);
        byte b6 = 8;
        kpaVar2.setVisibility(8);
        addView(kpaVar2, g2i.d(-1, 60.0f, (rf6.a0 ? 5 : 3) | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        a79 a79Var = new a79(R.raw.voice_outlined2, pm.M(34.0f), pm.M(32.0f), true, null);
        this.h = a79Var;
        this.n = new a79(R.raw.hand_1, pm.M(34.0f), pm.M(32.0f), true, null);
        d79 d79Var = new d79(context);
        this.f = d79Var;
        d79Var.setScaleType(ImageView.ScaleType.CENTER);
        d79Var.setAnimation(a79Var);
        rq9 d0 = ave.d0(ave.v0(null, this.a0, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(d0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        d79Var.setBackground(d0);
        d79Var.setImportantForAccessibility(2);
        addView(d79Var, g2i.d(48, -1.0f, (rf6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        d79Var.setOnClickListener(new c15(this, b6));
        this.a = new uf5(pm.M(26.0f), pm.M(29.0f));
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
        int v0;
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
        int v02;
        if (this.I == null) {
            return;
        }
        boolean z6 = true;
        boolean z7 = (c() && this.J.raise_hand_rating == 0) ? false : true;
        d79 d79Var = this.f;
        d79Var.setEnabled(z7);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        xyb xybVar = this.J;
        boolean z8 = elapsedRealtime - xybVar.lastVoiceUpdateTime < 500 ? xybVar.hasVoiceDelayed : xybVar.hasVoice;
        if (!z2) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.J.lastSpeakTime;
            boolean z9 = uptimeMillis < 500;
            if (!this.e0 || !z9 || z8) {
                this.e0 = z9;
                boolean z10 = this.d0;
                qf5 qf5Var = this.c0;
                if (z10) {
                    pm.r(qf5Var);
                    this.d0 = false;
                }
                if (this.e0) {
                    pm.i3(qf5Var, 500 - uptimeMillis);
                    this.d0 = true;
                }
            }
        }
        xyb xybVar2 = (xyb) this.I.d.f(z77.G1(this.J.peer));
        if (xybVar2 != null) {
            this.J = xybVar2;
        }
        boolean z11 = this.J.muted_by_you && !c();
        boolean z12 = !c() ? (!this.J.muted || (this.e0 && z8)) && !z11 : VoIPService.getSharedInstance() == null || !VoIPService.getSharedInstance().isMicMute() || (this.e0 && z8);
        if (z12) {
            boolean z13 = this.J.can_self_unmute;
        }
        boolean isEmpty = TextUtils.isEmpty(this.J.about);
        this.S = false;
        qf5 qf5Var2 = this.b0;
        pm.r(qf5Var2);
        xyb xybVar3 = this.J;
        if ((xybVar3.muted && !this.e0) || z11) {
            if (xybVar3.can_self_unmute) {
                if (!z11) {
                    v0 = ave.v0(null, this.a0, false);
                    this.S = true;
                    b = !isEmpty ? (byte) 4 : (byte) 0;
                }
            } else if (xybVar3.raise_hand_rating != 0) {
                z5 = true;
                if (z5) {
                    v02 = ave.v0(null, ave.bh, false);
                    if (!z11) {
                    }
                    b2 = 2;
                } else {
                    v02 = ave.v0(null, ave.Yg, false);
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    long j = this.J.lastRaiseHandDate;
                    long j2 = elapsedRealtime2 - j;
                    if (j == 0 || j2 > 5000) {
                        if (!z11) {
                        }
                        b2 = 2;
                    } else {
                        pm.i3(qf5Var2, 5000 - j2);
                        b2 = 3;
                    }
                }
                int i3 = v02;
                z3 = z5;
                v0 = i3;
                c = c();
                kpa[] kpaVarArr = this.d;
                if (!c) {
                }
                c2 = c();
                kpa kpaVar = this.e;
                if (!c2) {
                }
                animatorSet = this.h0;
                if (animatorSet == null) {
                }
                if (z) {
                }
                animatorSet.cancel();
                this.h0 = null;
                if (z) {
                }
                if (!z) {
                }
            }
            z5 = false;
            if (z5) {
            }
            int i32 = v02;
            z3 = z5;
            v0 = i32;
            c = c();
            kpa[] kpaVarArr2 = this.d;
            if (!c) {
            }
            c2 = c();
            kpa kpaVar2 = this.e;
            if (!c2) {
            }
            animatorSet = this.h0;
            if (animatorSet == null) {
            }
            if (z) {
            }
            animatorSet.cancel();
            this.h0 = null;
            if (z) {
            }
            if (!z) {
            }
        } else {
            if (this.e0 && z8) {
                v0 = ave.v0(null, ave.Zg, false);
                b2 = 1;
                z3 = false;
                c = c();
                kpa[] kpaVarArr22 = this.d;
                if (!c) {
                    bwe.W(kpaVarArr22[4], this.a0, null);
                }
                c2 = c();
                kpa kpaVar22 = this.e;
                if (!c2) {
                    boolean z14 = this.f0;
                    if (isEmpty) {
                        s8d s8dVar = this.K;
                        if (z14) {
                            if (s8dVar != null) {
                                kpaVarArr22[4].k(rf6.M0(2131743679, null));
                            } else {
                                kpaVarArr22[4].k(rf6.M0(2131743678, null));
                            }
                            bwe.W(kpaVarArr22[4], this.a0, null);
                        } else {
                            if (s8dVar != null) {
                                kpaVarArr22[4].k(rf6.M0(2131743676, null));
                            } else {
                                kpaVarArr22[4].k(rf6.M0(2131743675, null));
                            }
                            bwe.W(kpaVarArr22[4], this.a0, null);
                        }
                    } else if (z14) {
                        kpaVarArr22[4].k(rf6.M0(2131743556, null));
                        bwe.W(kpaVarArr22[4], ave.Yg, null);
                    } else {
                        kpaVarArr22[4].k(rf6.M0(2131743677, null));
                        bwe.W(kpaVarArr22[4], this.a0, null);
                    }
                    if (isEmpty) {
                        kpaVar22.l(kpaVarArr22[b2].getText(), false);
                        this.j0 = b2;
                        kpaVar22.setTag(R.id.theme_bind, null);
                        kpaVar22.setTextColor(kpaVarArr22[b2].getTextColor());
                    } else {
                        kpaVar22.l(pm.O2(this.J.about), false);
                        this.j0 = -1;
                        bwe.W(kpaVar22, ave.ah, null);
                    }
                } else if (isEmpty) {
                    kpaVarArr22[4].k("");
                    kpaVar22.l("", false);
                } else {
                    kpaVarArr22[4].k(pm.O2(this.J.about));
                    kpaVar22.l("", false);
                }
                animatorSet = this.h0;
                boolean z15 = animatorSet == null && !(b2 == this.T && this.P == v0);
                if ((z || z15) && animatorSet != null) {
                    animatorSet.cancel();
                    this.h0 = null;
                }
                if (z || this.P != v0 || z15) {
                    if (!z) {
                        arrayList = new ArrayList();
                        int i4 = this.P;
                        this.P = v0;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new ro(this, i4, v0, z6 ? 1 : 0));
                        arrayList.add(ofFloat);
                        if (b2 != 1) {
                            int H = gd2.H(this.J);
                            int i5 = H / 100;
                            if (i5 != 100) {
                                i = 0;
                                kpaVarArr22[1].setLeftDrawable(this.g0);
                                kpa kpaVar3 = kpaVarArr22[1];
                                if (H < 100) {
                                    i5 = 1;
                                }
                                kpaVar3.k(rf6.a0("SpeakingWithVolume", null, 2131744762, Integer.valueOf(i5)));
                            } else {
                                i = 0;
                                kpaVarArr22[1].setLeftDrawable((Drawable) null);
                                kpaVarArr22[1].k(rf6.M0(2131744763, null));
                            }
                        } else {
                            i = 0;
                        }
                        if (!c()) {
                            b(4);
                        } else if (!z || b2 != this.T || z15) {
                            if (z) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                Property property = View.ALPHA;
                                float f = -2.0f;
                                Property property2 = View.TRANSLATION_Y;
                                if (b2 == 0) {
                                    int i6 = i;
                                    while (i6 < kpaVarArr22.length) {
                                        kpa kpaVar4 = kpaVarArr22[i6];
                                        float M2 = i6 == b2 ? 0.0f : pm.M(f);
                                        float[] fArr = new float[1];
                                        fArr[i] = M2;
                                        arrayList.add(ObjectAnimator.ofFloat(kpaVar4, (Property<kpa, Float>) property2, fArr));
                                        kpa kpaVar5 = kpaVarArr22[i6];
                                        float[] fArr2 = new float[1];
                                        fArr2[i] = i6 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(kpaVar5, (Property<kpa, Float>) property, fArr2));
                                        i6++;
                                        f = -2.0f;
                                    }
                                } else {
                                    int i7 = i;
                                    while (i7 < kpaVarArr22.length) {
                                        kpa kpaVar6 = kpaVarArr22[i7];
                                        if (i7 == b2) {
                                            M = 0.0f;
                                        } else {
                                            M = pm.M(i7 == 0 ? 2.0f : -2.0f);
                                        }
                                        float[] fArr3 = new float[1];
                                        fArr3[i] = M;
                                        arrayList.add(ObjectAnimator.ofFloat(kpaVar6, (Property<kpa, Float>) property2, fArr3));
                                        kpa kpaVar7 = kpaVarArr22[i7];
                                        float[] fArr4 = new float[1];
                                        fArr4[i] = i7 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(kpaVar7, (Property<kpa, Float>) property, fArr4));
                                        i7++;
                                    }
                                }
                            } else {
                                b(b2);
                            }
                            this.T = b2;
                        }
                        uf5 uf5Var = this.a;
                        uf5Var.i = b2;
                        if (!z) {
                            uf5Var.j = b2 != 1 ? 1.0f : 0.0f;
                        }
                        if (arrayList != null) {
                            AnimatorSet animatorSet2 = this.h0;
                            if (animatorSet2 != null) {
                                animatorSet2.cancel();
                                this.h0 = null;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.h0 = animatorSet3;
                            animatorSet3.addListener(new nw1(this, b2, (byte) 2));
                            this.h0.playTogether(arrayList);
                            this.h0.setDuration(180L);
                            this.h0.start();
                        }
                        if (!z && this.N == z12 && this.O == z3) {
                            z4 = i;
                        } else {
                            a79 a79Var = this.h;
                            if (z3) {
                                d79Var.setAnimation(a79Var);
                                a79Var.O(i, null);
                                if (!z12) {
                                    i2 = 42;
                                } else if (this.O) {
                                    L = a79Var.L(21);
                                } else {
                                    i2 = 64;
                                }
                                L = a79Var.L(i2);
                            } else {
                                L = a79Var.L(84);
                                if (z) {
                                    a79Var.O(83, this.W);
                                } else {
                                    a79Var.O(i, null);
                                }
                            }
                            if (z) {
                                r11 = 0;
                                a79Var.J(a79Var.f - 1, false, true);
                                d79Var.invalidate();
                            } else {
                                if (L) {
                                    if (b2 == 3) {
                                        a79Var.I(63);
                                    } else if (z12 && this.O && !z3) {
                                        a79Var.I(0);
                                    } else if (z12) {
                                        a79Var.I(43);
                                    } else {
                                        a79Var.I(21);
                                    }
                                }
                                d79Var.d();
                                r11 = 0;
                            }
                            this.N = z12;
                            this.O = z3;
                            z4 = r11;
                        }
                        if (!this.e0) {
                            uf5Var.c(0.0d);
                        }
                        uf5Var.e(this, (this.e0 || this.i0 != 0.0f) ? z4 : true);
                        return;
                    }
                    this.P = v0;
                    d79Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                    ave.G1(d79Var.getDrawable(), v0 & 620756991, true);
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
                a79 a79Var2 = this.h;
                if (z3) {
                }
                if (z) {
                }
                this.N = z12;
                this.O = z3;
                z4 = r11;
                if (!this.e0) {
                }
                uf5Var2.e(this, (this.e0 || this.i0 != 0.0f) ? z4 : true);
                return;
            }
            v0 = ave.v0(null, this.a0, false);
            b = !isEmpty ? (byte) 4 : (byte) 0;
            this.S = true;
        }
        b2 = b;
        z3 = false;
        c = c();
        kpa[] kpaVarArr222 = this.d;
        if (!c) {
        }
        c2 = c();
        kpa kpaVar222 = this.e;
        if (!c2) {
        }
        animatorSet = this.h0;
        if (animatorSet == null) {
        }
        if (z) {
        }
        animatorSet.cancel();
        this.h0 = null;
        if (z) {
        }
        if (!z) {
        }
    }

    public final void b(int i) {
        kpa[] kpaVarArr;
        float M;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            kpaVarArr = this.d;
            if (i3 >= kpaVarArr.length) {
                break;
            }
            kpaVarArr[i3].setImportantForAccessibility(i3 == i ? 1 : 2);
            i3++;
        }
        if (i == 0) {
            while (i2 < kpaVarArr.length) {
                kpaVarArr[i2].setTranslationY(i2 == i ? 0.0f : pm.M(-2.0f));
                kpaVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
                i2++;
            }
            return;
        }
        while (i2 < kpaVarArr.length) {
            kpa kpaVar = kpaVarArr[i2];
            if (i2 == i) {
                M = 0.0f;
            } else {
                M = pm.M(i2 == 0 ? 2.0f : -2.0f);
            }
            kpaVar.setTranslationY(M);
            kpaVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
            i2++;
        }
    }

    public final boolean c() {
        long j = this.U;
        if (j > 0) {
            s8d s8dVar = this.K;
            return s8dVar != null && s8dVar.id == j;
        }
        iqb iqbVar = this.L;
        return iqbVar != null && iqbVar.id == (-j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.R) {
            Paint paint = this.M;
            int alpha = paint.getAlpha();
            float f = this.i0;
            if (f != 0.0f) {
                paint.setAlpha((int) ((1.0f - f) * alpha));
            } else {
                paint.setAlpha((int) ((1.0f - this.d[4].getFullAlpha()) * alpha));
            }
            float M = rf6.a0 ? 0.0f : pm.M(68.0f);
            canvas2 = canvas;
            canvas2.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth() - (rf6.a0 ? pm.M(68.0f) : 0), getMeasuredHeight() - 1, paint);
            paint.setAlpha(alpha);
        } else {
            canvas2 = canvas;
        }
        wf0 wf0Var = this.b;
        int measuredWidth = (wf0Var.getMeasuredWidth() / 2) + wf0Var.getLeft();
        int measuredHeight = (wf0Var.getMeasuredHeight() / 2) + wf0Var.getTop();
        uf5 uf5Var = this.a;
        uf5Var.f();
        if (this.i0 == 0.0f) {
            uf5Var.a(canvas2, measuredWidth, measuredHeight, this);
        }
        wf0Var.setScaleX(uf5Var.b());
        wf0Var.setScaleY(uf5Var.b());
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
    public final void e(l5 l5Var, xyb xybVar, ed2 ed2Var, long j, TLRPC.FileLocation fileLocation, boolean z) {
        long c;
        this.I = ed2Var;
        this.Q = l5Var;
        this.U = j;
        this.J = xybVar;
        long G1 = z77.G1(xybVar.peer);
        l5 l5Var2 = this.Q;
        kpa kpaVar = this.c;
        wf0 wf0Var = this.b;
        nd0 nd0Var = this.H;
        cn cnVar = this.s;
        if (G1 > 0) {
            s8d b2 = gg7.w1(l5Var2.a).b2(Long.valueOf(G1));
            this.K = b2;
            this.L = null;
            int i = this.Q.a;
            nd0Var.p(b2);
            kpaVar.l(iif.r(this.K), false);
            c = nth.c(this.K);
            s8d s8dVar = this.K;
            if (s8dVar != null) {
                if (s8dVar.verified) {
                    vj5 vj5Var = this.w;
                    if (vj5Var == null) {
                        vj5Var = new vj5(getContext());
                    }
                    this.w = vj5Var;
                    cnVar.g(vj5Var, z);
                } else if (nth.f(s8dVar.emoji_status) != 0) {
                    cnVar.j(nth.f(this.K.emoji_status), z);
                }
                cnVar.k(Integer.valueOf(ave.v0(null, ave.uk, false)));
                kpaVar.i(cnVar);
                ImageReceiver imageReceiver = wf0Var.getImageReceiver();
                int i2 = l5Var.a;
                imageReceiver.d = i2;
                if (fileLocation == null) {
                    this.f0 = true;
                    wf0Var.n(tq5.e(fileLocation), "50_50", nd0Var, null);
                } else {
                    tq5 l = tq5.l(i2, 1, this.K);
                    this.f0 = l != null;
                    wf0Var.n(l, "50_50", nd0Var, this.K);
                }
            }
            s8d s8dVar2 = this.K;
            if (s8dVar2 == null || !s8dVar2.premium) {
                cnVar.g(null, z);
            } else {
                if (this.x == null) {
                    this.x = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                    this.x = new tf5(pm.M(14.0f), pm.M(14.0f), this.x);
                }
                cnVar.g(this.x, z);
            }
            cnVar.k(Integer.valueOf(ave.v0(null, ave.uk, false)));
            kpaVar.i(cnVar);
            ImageReceiver imageReceiver2 = wf0Var.getImageReceiver();
            int i22 = l5Var.a;
            imageReceiver2.d = i22;
            if (fileLocation == null) {
            }
        } else {
            iqb O0 = gg7.w1(l5Var2.a).O0(Long.valueOf(-G1));
            this.L = O0;
            this.K = null;
            int i3 = this.Q.a;
            nd0Var.o(O0);
            c = nth.c(this.L);
            iqb iqbVar = this.L;
            if (iqbVar != null) {
                kpaVar.l(iqbVar.title, false);
                iqb iqbVar2 = this.L;
                if (iqbVar2.verified) {
                    vj5 vj5Var2 = this.w;
                    if (vj5Var2 == null) {
                        vj5Var2 = new vj5(getContext());
                    }
                    this.w = vj5Var2;
                    cnVar.g(vj5Var2, z);
                } else if (nth.f(iqbVar2.emoji_status) != 0) {
                    cnVar.j(nth.f(this.L.emoji_status), z);
                } else {
                    cnVar.g(null, z);
                }
                wf0Var.getImageReceiver().d = l5Var.a;
                if (fileLocation != null) {
                    this.f0 = true;
                    wf0Var.n(tq5.e(fileLocation), "50_50", nd0Var, null);
                } else {
                    tq5 a = tq5.a(1, this.L);
                    this.f0 = a != null;
                    wf0Var.n(a, "50_50", nd0Var, this.L);
                }
            }
        }
        cn cnVar2 = this.r;
        if (c != 0) {
            cnVar2.j(c, z);
            kpaVar.setLeftDrawable(cnVar2);
            cnVar2.k(Integer.valueOf(ave.v0(null, ave.uk, false)));
        } else {
            cnVar2.g(null, z);
            kpaVar.setLeftDrawable((Drawable) null);
        }
        a(z, false);
    }

    public final void f(int i, int i2) {
        if (this.a0 != i) {
            if (this.S) {
                this.P = ave.v0(null, i, false);
            }
            this.a0 = i;
        }
        if (this.S) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            d79 d79Var = this.f;
            d79Var.setColorFilter(porterDuffColorFilter);
            ave.G1(d79Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public wf0 getAvatarImageView() {
        return this.b;
    }

    public uf5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        kpa kpaVar = this.e;
        if (TextUtils.isEmpty(kpaVar.getText()) || !this.f0) {
            kpaVar = this.d[4];
        }
        if (kpaVar.getLineCount() <= 1) {
            return getMeasuredHeight();
        }
        return pm.M(8.0f) + kpaVar.getTop() + kpaVar.getTextHeight();
    }

    public CharSequence getName() {
        return this.c.getText();
    }

    public xyb getParticipant() {
        return this.J;
    }

    public long getPeerId() {
        xyb xybVar = this.J;
        if (xybVar == null) {
            return 0L;
        }
        return z77.G1(xybVar.peer);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false, false);
        cn cnVar = this.s;
        if (cnVar != null) {
            cnVar.a();
        }
        cn cnVar2 = this.r;
        if (cnVar2 != null) {
            cnVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.d0) {
            pm.r(this.c0);
            this.d0 = false;
        }
        AnimatorSet animatorSet = this.h0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        cn cnVar = this.s;
        if (cnVar != null) {
            cnVar.b();
        }
        cn cnVar2 = this.r;
        if (cnVar2 != null) {
            cnVar2.b();
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo.isEnabled()) {
            xyb xybVar = this.J;
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, rf6.M0((!xybVar.muted || xybVar.can_self_unmute) ? 2131742701 : 2131742638, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(58.0f), TLObject.FLAG_30));
    }

    public void setAboutVisible(boolean z) {
        kpa[] kpaVarArr = this.d;
        if (z) {
            kpaVarArr[4].setTranslationY(0.0f);
        } else {
            kpaVarArr[4].setFullAlpha(0.0f);
        }
        invalidate();
    }

    public void setAmplitude(double d) {
        uf5 uf5Var = this.a;
        if (d <= 1.5d) {
            uf5Var.c(0.0d);
            return;
        }
        boolean z = this.d0;
        qf5 qf5Var = this.c0;
        if (z) {
            pm.r(qf5Var);
        }
        if (!this.e0) {
            this.e0 = true;
            a(true, false);
        }
        uf5Var.c(d);
        pm.i3(qf5Var, 500L);
        this.d0 = true;
    }

    public void setDrawAvatar(boolean z) {
        wf0 wf0Var = this.b;
        if (wf0Var.getImageReceiver().U0 != z) {
            wf0Var.getImageReceiver().t0(z, true);
        }
    }

    public void setDrawDivider(boolean z) {
        this.R = z;
        invalidate();
    }

    public void setProgressToAvatarPreview(float f) {
        this.i0 = f;
        this.c.setTranslationX((rf6.a0 ? pm.M(53.0f) : -pm.M(53.0f)) * f);
        boolean c = c();
        kpa kpaVar = this.e;
        kpa[] kpaVarArr = this.d;
        if (!c || f <= 0.0f) {
            kpaVar.setVisibility(8);
            for (int i = 0; i < kpaVarArr.length; i++) {
                if (TextUtils.isEmpty(kpaVarArr[4].getText()) || kpaVarArr[4].getLineCount() <= 1) {
                    kpaVarArr[i].setTranslationX((rf6.a0 ? pm.M(53.0f) : -pm.M(53.0f)) * f);
                    kpaVarArr[i].h(0, 0);
                } else {
                    kpaVarArr[i].h(pm.M(92.0f), rf6.a0 ? pm.M(48.0f) : pm.M(53.0f));
                    kpaVarArr[i].setFullAlpha(f);
                    kpaVarArr[i].setTranslationX(0.0f);
                    kpaVarArr[i].invalidate();
                }
            }
        } else {
            float f2 = 1.0f - f;
            kpaVar.setTranslationX((rf6.a0 ? -pm.M(53.0f) : pm.M(53.0f)) * f2);
            kpaVar.setVisibility(0);
            kpaVar.setAlpha(f);
            kpaVarArr[4].setAlpha(f2);
            kpa kpaVar2 = kpaVarArr[4];
            boolean z = rf6.a0;
            int M = pm.M(53.0f);
            if (!z) {
                M = -M;
            }
            kpaVar2.setTranslationX(M * f);
        }
        this.b.setAlpha(f == 0.0f ? 1.0f : 0.0f);
        this.a.e(this, this.e0 && f == 0.0f);
        float f3 = 1.0f - f;
        d79 d79Var = this.f;
        d79Var.setAlpha(f3);
        float f4 = (f3 * 0.4f) + 0.6f;
        d79Var.setScaleX(f4);
        d79Var.setScaleY(f4);
        invalidate();
    }

    @Override // tue
    public final void updateColors() {
        kpa kpaVar;
        kpa[] kpaVarArr;
        kpa kpaVar2;
        try {
            this.M.setColor(ave.v0(null, ave.Pg, false));
            int i = this.j0;
            if (i >= 0 && (kpaVar = this.e) != null && (kpaVarArr = this.d) != null && i < kpaVarArr.length && (kpaVar2 = kpaVarArr[i]) != null) {
                bwe.a0(kpaVar2);
                kpaVar.setTextColor(kpaVarArr[this.j0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(vf5 vf5Var) {
    }
}
