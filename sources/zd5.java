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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class zd5 extends FrameLayout implements xue {
    public final md0 H;
    public jc2 I;
    public pwb J;
    public w8d K;
    public jlb L;
    public final Paint M;
    public boolean N;
    public boolean O;
    public int P;
    public l5 Q;
    public boolean R;
    public boolean S;
    public byte T;
    public long U;
    public final ud5 V;
    public final ud5 W;
    public final yd5 a;
    public int a0;
    public final vf0 b;
    public final ud5 b0;
    public final nka c;
    public final ud5 c0;
    public final nka[] d;
    public boolean d0;
    public final nka e;
    public boolean e0;
    public final p39 f;
    public boolean f0;
    public final Drawable g0;
    public final n39 h;
    public AnimatorSet h0;
    public float i0;
    public int j0;
    public final n39 n;
    public final cn r;
    public final cn s;
    public xh5 w;
    public Drawable x;
    public final vd5 y;

    /* JADX WARN: Type inference failed for: r3v1, types: [ud5] */
    /* JADX WARN: Type inference failed for: r3v2, types: [ud5] */
    /* JADX WARN: Type inference failed for: r3v4, types: [ud5] */
    /* JADX WARN: Type inference failed for: r3v5, types: [ud5] */
    public zd5(Context context) {
        super(context);
        this.d = new nka[5];
        final byte b = 0;
        this.V = new Runnable(this) { // from class: ud5
            public final /* synthetic */ zd5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i = 0;
                zd5 zd5Var = this.b;
                switch (b2) {
                    case 0:
                        zd5Var.n.O(0, null);
                        n39 n39Var = zd5Var.h;
                        n39Var.O(0, null);
                        zd5Var.f.setAnimation(n39Var);
                        break;
                    case 1:
                        p39 p39Var = zd5Var.f;
                        n39 n39Var2 = zd5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = jq7.E1;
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
                        n39Var2.L(i2);
                        n39Var2.O(i2 - 1, zd5Var.V);
                        p39Var.setAnimation(n39Var2);
                        n39Var2.I(i);
                        p39Var.d();
                        break;
                    case 2:
                        zd5Var.a(true, true);
                        break;
                    case 3:
                        zd5Var.e0 = false;
                        zd5Var.a(true, true);
                        zd5Var.a.c(0.0d);
                        zd5Var.d0 = false;
                        break;
                    default:
                        zd5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.W = new Runnable(this) { // from class: ud5
            public final /* synthetic */ zd5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i = 0;
                zd5 zd5Var = this.b;
                switch (b22) {
                    case 0:
                        zd5Var.n.O(0, null);
                        n39 n39Var = zd5Var.h;
                        n39Var.O(0, null);
                        zd5Var.f.setAnimation(n39Var);
                        break;
                    case 1:
                        p39 p39Var = zd5Var.f;
                        n39 n39Var2 = zd5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = jq7.E1;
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
                        n39Var2.L(i2);
                        n39Var2.O(i2 - 1, zd5Var.V);
                        p39Var.setAnimation(n39Var2);
                        n39Var2.I(i);
                        p39Var.d();
                        break;
                    case 2:
                        zd5Var.a(true, true);
                        break;
                    case 3:
                        zd5Var.e0 = false;
                        zd5Var.a(true, true);
                        zd5Var.a.c(0.0d);
                        zd5Var.d0 = false;
                        break;
                    default:
                        zd5Var.a(true, true);
                        break;
                }
            }
        };
        this.a0 = eve.ah;
        final byte b3 = 2;
        this.b0 = new Runnable(this) { // from class: ud5
            public final /* synthetic */ zd5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                int i = 0;
                zd5 zd5Var = this.b;
                switch (b22) {
                    case 0:
                        zd5Var.n.O(0, null);
                        n39 n39Var = zd5Var.h;
                        n39Var.O(0, null);
                        zd5Var.f.setAnimation(n39Var);
                        break;
                    case 1:
                        p39 p39Var = zd5Var.f;
                        n39 n39Var2 = zd5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = jq7.E1;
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
                        n39Var2.L(i2);
                        n39Var2.O(i2 - 1, zd5Var.V);
                        p39Var.setAnimation(n39Var2);
                        n39Var2.I(i);
                        p39Var.d();
                        break;
                    case 2:
                        zd5Var.a(true, true);
                        break;
                    case 3:
                        zd5Var.e0 = false;
                        zd5Var.a(true, true);
                        zd5Var.a.c(0.0d);
                        zd5Var.d0 = false;
                        break;
                    default:
                        zd5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.c0 = new Runnable(this) { // from class: ud5
            public final /* synthetic */ zd5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b4;
                int i = 0;
                zd5 zd5Var = this.b;
                switch (b22) {
                    case 0:
                        zd5Var.n.O(0, null);
                        n39 n39Var = zd5Var.h;
                        n39Var.O(0, null);
                        zd5Var.f.setAnimation(n39Var);
                        break;
                    case 1:
                        p39 p39Var = zd5Var.f;
                        n39 n39Var2 = zd5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = jq7.E1;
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
                        n39Var2.L(i2);
                        n39Var2.O(i2 - 1, zd5Var.V);
                        p39Var.setAnimation(n39Var2);
                        n39Var2.I(i);
                        p39Var.d();
                        break;
                    case 2:
                        zd5Var.a(true, true);
                        break;
                    case 3:
                        zd5Var.e0 = false;
                        zd5Var.a(true, true);
                        zd5Var.a.c(0.0d);
                        zd5Var.d0 = false;
                        break;
                    default:
                        zd5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b5 = 4;
        new Runnable(this) { // from class: ud5
            public final /* synthetic */ zd5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b5;
                int i = 0;
                zd5 zd5Var = this.b;
                switch (b22) {
                    case 0:
                        zd5Var.n.O(0, null);
                        n39 n39Var = zd5Var.h;
                        n39Var.O(0, null);
                        zd5Var.f.setAnimation(n39Var);
                        break;
                    case 1:
                        p39 p39Var = zd5Var.f;
                        n39 n39Var2 = zd5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = jq7.E1;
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
                        n39Var2.L(i2);
                        n39Var2.O(i2 - 1, zd5Var.V);
                        p39Var.setAnimation(n39Var2);
                        n39Var2.I(i);
                        p39Var.d();
                        break;
                    case 2:
                        zd5Var.a(true, true);
                        break;
                    case 3:
                        zd5Var.e0 = false;
                        zd5Var.a(true, true);
                        zd5Var.a.c(0.0d);
                        zd5Var.d0 = false;
                        break;
                    default:
                        zd5Var.a(true, true);
                        break;
                }
            }
        };
        this.j0 = -1;
        Paint paint = new Paint();
        this.M = paint;
        paint.setColor(eve.v0(null, eve.Pg, false));
        this.H = new md0((ave) null);
        setClipChildren(false);
        vf0 vf0Var = new vf0(context);
        this.b = vf0Var;
        vf0Var.setRoundRadius(pm.M(24.0f));
        boolean z = md6.a0;
        addView(vf0Var, f2i.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
        vd5 vd5Var = new vd5(this, context);
        this.y = vd5Var;
        vd5Var.setSize(pm.M(26.0f));
        vd5Var.setProgressColor(-1);
        vd5Var.setNoProgress(false);
        boolean z2 = md6.a0;
        addView(vd5Var, f2i.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 11.0f, 6.0f, z2 ? 11.0f : 0.0f, 0.0f));
        pm.Y3(vd5Var, false, 1.0f, true, false);
        nka nkaVar = new nka(context);
        this.c = nkaVar;
        fwe.W(nkaVar, eve.Wg, null);
        nkaVar.setTypeface(pm.o());
        nkaVar.setTextSize(16);
        nkaVar.setDrawablePadding(pm.M(6.0f));
        nkaVar.setGravity((md6.a0 ? 5 : 3) | 48);
        boolean z3 = md6.a0;
        addView(nkaVar, f2i.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 10.0f, z3 ? 67.0f : 54.0f, 0.0f));
        this.r = new cn(pm.M(20.0f), 9, nkaVar, false);
        this.s = new cn(pm.M(20.0f), 9, nkaVar, false);
        Drawable drawable = context.getResources().getDrawable(R.drawable.voice_volume_mini);
        this.g0 = drawable;
        fwe.x(this, drawable, eve.Zg, null, PorterDuff.Mode.MULTIPLY);
        int i = 0;
        while (true) {
            nka[] nkaVarArr = this.d;
            if (i >= nkaVarArr.length) {
                break;
            }
            nkaVarArr[i] = new wd5(this, context, i);
            this.d[i].setTextSize(15);
            this.d[i].setGravity((md6.a0 ? 5 : 3) | 48);
            if (i == 4) {
                this.d[i].setBuildFullLayout(true);
                fwe.W(this.d[i], eve.ah, null);
                View view = this.d[i];
                boolean z4 = md6.a0;
                addView(view, f2i.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 54.0f : 67.0f, 32.0f, z4 ? 67.0f : 54.0f, 0.0f));
            } else {
                if (i == 0) {
                    fwe.W(this.d[i], eve.Yg, null);
                    this.d[i].k(md6.M0(2131748513, null));
                } else if (i == 1) {
                    fwe.W(this.d[i], eve.Zg, null);
                    this.d[i].k(md6.M0(2131744762, null));
                    this.d[i].setDrawablePadding(pm.M(2.0f));
                } else if (i == 2) {
                    fwe.W(this.d[i], eve.bh, null);
                    this.d[i].k(md6.M0(2131742703, null));
                } else if (i == 3) {
                    fwe.W(this.d[i], eve.Yg, null);
                    this.d[i].k(md6.M0(2131742197, null));
                }
                View view2 = this.d[i];
                boolean z5 = md6.a0;
                addView(view2, f2i.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 54.0f : 67.0f, 32.0f, z5 ? 67.0f : 54.0f, 0.0f));
            }
            i++;
        }
        nka nkaVar2 = new nka(context);
        this.e = nkaVar2;
        nkaVar2.setMaxLines(3);
        nkaVar2.setTextSize(15);
        fwe.W(nkaVar2, eve.ah, null);
        byte b6 = 8;
        nkaVar2.setVisibility(8);
        addView(nkaVar2, f2i.d(-1, 60.0f, (md6.a0 ? 5 : 3) | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        n39 n39Var = new n39(R.raw.voice_outlined2, pm.M(34.0f), pm.M(32.0f), true, null);
        this.h = n39Var;
        this.n = new n39(R.raw.hand_1, pm.M(34.0f), pm.M(32.0f), true, null);
        p39 p39Var = new p39(context);
        this.f = p39Var;
        p39Var.setScaleType(ImageView.ScaleType.CENTER);
        p39Var.setAnimation(n39Var);
        km9 d0 = eve.d0(eve.v0(null, this.a0, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(d0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        p39Var.setBackground(d0);
        p39Var.setImportantForAccessibility(2);
        addView(p39Var, f2i.d(48, -1.0f, (md6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        p39Var.setOnClickListener(new gz4(this, b6));
        this.a = new yd5(pm.M(26.0f), pm.M(29.0f));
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
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, android.widget.FrameLayout, java.lang.Object, zd5] */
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
        p39 p39Var = this.f;
        p39Var.setEnabled(z7);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        pwb pwbVar = this.J;
        boolean z8 = elapsedRealtime - pwbVar.lastVoiceUpdateTime < 500 ? pwbVar.hasVoiceDelayed : pwbVar.hasVoice;
        if (!z2) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.J.lastSpeakTime;
            boolean z9 = uptimeMillis < 500;
            if (!this.e0 || !z9 || z8) {
                this.e0 = z9;
                boolean z10 = this.d0;
                ud5 ud5Var = this.c0;
                if (z10) {
                    pm.r(ud5Var);
                    this.d0 = false;
                }
                if (this.e0) {
                    pm.i3(ud5Var, 500 - uptimeMillis);
                    this.d0 = true;
                }
            }
        }
        pwb pwbVar2 = (pwb) this.I.d.f(n57.G1(this.J.peer));
        if (pwbVar2 != null) {
            this.J = pwbVar2;
        }
        boolean z11 = this.J.muted_by_you && !c();
        boolean z12 = !c() ? (!this.J.muted || (this.e0 && z8)) && !z11 : VoIPService.getSharedInstance() == null || !VoIPService.getSharedInstance().isMicMute() || (this.e0 && z8);
        if (z12) {
            boolean z13 = this.J.can_self_unmute;
        }
        boolean isEmpty = TextUtils.isEmpty(this.J.about);
        this.S = false;
        ud5 ud5Var2 = this.b0;
        pm.r(ud5Var2);
        pwb pwbVar3 = this.J;
        if ((pwbVar3.muted && !this.e0) || z11) {
            if (pwbVar3.can_self_unmute) {
                if (!z11) {
                    v0 = eve.v0(null, this.a0, false);
                    this.S = true;
                    b = !isEmpty ? (byte) 4 : (byte) 0;
                }
            } else if (pwbVar3.raise_hand_rating != 0) {
                z5 = true;
                if (z5) {
                    v02 = eve.v0(null, eve.bh, false);
                    if (!z11) {
                    }
                    b2 = 2;
                } else {
                    v02 = eve.v0(null, eve.Yg, false);
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    long j = this.J.lastRaiseHandDate;
                    long j2 = elapsedRealtime2 - j;
                    if (j == 0 || j2 > 5000) {
                        if (!z11) {
                        }
                        b2 = 2;
                    } else {
                        pm.i3(ud5Var2, 5000 - j2);
                        b2 = 3;
                    }
                }
                int i3 = v02;
                z3 = z5;
                v0 = i3;
                c = c();
                nka[] nkaVarArr = this.d;
                if (!c) {
                }
                c2 = c();
                nka nkaVar = this.e;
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
            nka[] nkaVarArr2 = this.d;
            if (!c) {
            }
            c2 = c();
            nka nkaVar2 = this.e;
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
                v0 = eve.v0(null, eve.Zg, false);
                b2 = 1;
                z3 = false;
                c = c();
                nka[] nkaVarArr22 = this.d;
                if (!c) {
                    fwe.W(nkaVarArr22[4], this.a0, null);
                }
                c2 = c();
                nka nkaVar22 = this.e;
                if (!c2) {
                    boolean z14 = this.f0;
                    if (isEmpty) {
                        w8d w8dVar = this.K;
                        if (z14) {
                            if (w8dVar != null) {
                                nkaVarArr22[4].k(md6.M0(2131743617, null));
                            } else {
                                nkaVarArr22[4].k(md6.M0(2131743616, null));
                            }
                            fwe.W(nkaVarArr22[4], this.a0, null);
                        } else {
                            if (w8dVar != null) {
                                nkaVarArr22[4].k(md6.M0(2131743614, null));
                            } else {
                                nkaVarArr22[4].k(md6.M0(2131743613, null));
                            }
                            fwe.W(nkaVarArr22[4], this.a0, null);
                        }
                    } else if (z14) {
                        nkaVarArr22[4].k(md6.M0(2131743494, null));
                        fwe.W(nkaVarArr22[4], eve.Yg, null);
                    } else {
                        nkaVarArr22[4].k(md6.M0(2131743615, null));
                        fwe.W(nkaVarArr22[4], this.a0, null);
                    }
                    if (isEmpty) {
                        nkaVar22.l(nkaVarArr22[b2].getText(), false);
                        this.j0 = b2;
                        nkaVar22.setTag(R.id.theme_bind, null);
                        nkaVar22.setTextColor(nkaVarArr22[b2].getTextColor());
                    } else {
                        nkaVar22.l(pm.O2(this.J.about), false);
                        this.j0 = -1;
                        fwe.W(nkaVar22, eve.ah, null);
                    }
                } else if (isEmpty) {
                    nkaVarArr22[4].k("");
                    nkaVar22.l("", false);
                } else {
                    nkaVarArr22[4].k(pm.O2(this.J.about));
                    nkaVar22.l("", false);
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
                            int H = lc2.H(this.J);
                            int i5 = H / 100;
                            if (i5 != 100) {
                                i = 0;
                                nkaVarArr22[1].setLeftDrawable(this.g0);
                                nka nkaVar3 = nkaVarArr22[1];
                                if (H < 100) {
                                    i5 = 1;
                                }
                                nkaVar3.k(md6.a0("SpeakingWithVolume", null, 2131744761, Integer.valueOf(i5)));
                            } else {
                                i = 0;
                                nkaVarArr22[1].setLeftDrawable((Drawable) null);
                                nkaVarArr22[1].k(md6.M0(2131744762, null));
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
                                    while (i6 < nkaVarArr22.length) {
                                        nka nkaVar4 = nkaVarArr22[i6];
                                        float M2 = i6 == b2 ? 0.0f : pm.M(f);
                                        float[] fArr = new float[1];
                                        fArr[i] = M2;
                                        arrayList.add(ObjectAnimator.ofFloat(nkaVar4, (Property<nka, Float>) property2, fArr));
                                        nka nkaVar5 = nkaVarArr22[i6];
                                        float[] fArr2 = new float[1];
                                        fArr2[i] = i6 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(nkaVar5, (Property<nka, Float>) property, fArr2));
                                        i6++;
                                        f = -2.0f;
                                    }
                                } else {
                                    int i7 = i;
                                    while (i7 < nkaVarArr22.length) {
                                        nka nkaVar6 = nkaVarArr22[i7];
                                        if (i7 == b2) {
                                            M = 0.0f;
                                        } else {
                                            M = pm.M(i7 == 0 ? 2.0f : -2.0f);
                                        }
                                        float[] fArr3 = new float[1];
                                        fArr3[i] = M;
                                        arrayList.add(ObjectAnimator.ofFloat(nkaVar6, (Property<nka, Float>) property2, fArr3));
                                        nka nkaVar7 = nkaVarArr22[i7];
                                        float[] fArr4 = new float[1];
                                        fArr4[i] = i7 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(nkaVar7, (Property<nka, Float>) property, fArr4));
                                        i7++;
                                    }
                                }
                            } else {
                                b(b2);
                            }
                            this.T = b2;
                        }
                        yd5 yd5Var = this.a;
                        yd5Var.i = b2;
                        if (!z) {
                            yd5Var.j = b2 != 1 ? 1.0f : 0.0f;
                        }
                        if (arrayList != null) {
                            AnimatorSet animatorSet2 = this.h0;
                            if (animatorSet2 != null) {
                                animatorSet2.cancel();
                                this.h0 = null;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.h0 = animatorSet3;
                            animatorSet3.addListener(new bw1(this, b2, (byte) 2));
                            this.h0.playTogether(arrayList);
                            this.h0.setDuration(180L);
                            this.h0.start();
                        }
                        if (!z && this.N == z12 && this.O == z3) {
                            z4 = i;
                        } else {
                            n39 n39Var = this.h;
                            if (z3) {
                                p39Var.setAnimation(n39Var);
                                n39Var.O(i, null);
                                if (!z12) {
                                    i2 = 42;
                                } else if (this.O) {
                                    L = n39Var.L(21);
                                } else {
                                    i2 = 64;
                                }
                                L = n39Var.L(i2);
                            } else {
                                L = n39Var.L(84);
                                if (z) {
                                    n39Var.O(83, this.W);
                                } else {
                                    n39Var.O(i, null);
                                }
                            }
                            if (z) {
                                r11 = 0;
                                n39Var.J(n39Var.f - 1, false, true);
                                p39Var.invalidate();
                            } else {
                                if (L) {
                                    if (b2 == 3) {
                                        n39Var.I(63);
                                    } else if (z12 && this.O && !z3) {
                                        n39Var.I(0);
                                    } else if (z12) {
                                        n39Var.I(43);
                                    } else {
                                        n39Var.I(21);
                                    }
                                }
                                p39Var.d();
                                r11 = 0;
                            }
                            this.N = z12;
                            this.O = z3;
                            z4 = r11;
                        }
                        if (!this.e0) {
                            yd5Var.c(0.0d);
                        }
                        yd5Var.e(this, (this.e0 || this.i0 != 0.0f) ? z4 : true);
                        return;
                    }
                    this.P = v0;
                    p39Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                    eve.G1(p39Var.getDrawable(), v0 & 620756991, true);
                }
                arrayList = null;
                if (b2 != 1) {
                }
                if (!c()) {
                }
                yd5 yd5Var2 = this.a;
                yd5Var2.i = b2;
                if (!z) {
                }
                if (arrayList != null) {
                }
                if (!z) {
                }
                n39 n39Var2 = this.h;
                if (z3) {
                }
                if (z) {
                }
                this.N = z12;
                this.O = z3;
                z4 = r11;
                if (!this.e0) {
                }
                yd5Var2.e(this, (this.e0 || this.i0 != 0.0f) ? z4 : true);
                return;
            }
            v0 = eve.v0(null, this.a0, false);
            b = !isEmpty ? (byte) 4 : (byte) 0;
            this.S = true;
        }
        b2 = b;
        z3 = false;
        c = c();
        nka[] nkaVarArr222 = this.d;
        if (!c) {
        }
        c2 = c();
        nka nkaVar222 = this.e;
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
        nka[] nkaVarArr;
        float M;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            nkaVarArr = this.d;
            if (i3 >= nkaVarArr.length) {
                break;
            }
            nkaVarArr[i3].setImportantForAccessibility(i3 == i ? 1 : 2);
            i3++;
        }
        if (i == 0) {
            while (i2 < nkaVarArr.length) {
                nkaVarArr[i2].setTranslationY(i2 == i ? 0.0f : pm.M(-2.0f));
                nkaVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
                i2++;
            }
            return;
        }
        while (i2 < nkaVarArr.length) {
            nka nkaVar = nkaVarArr[i2];
            if (i2 == i) {
                M = 0.0f;
            } else {
                M = pm.M(i2 == 0 ? 2.0f : -2.0f);
            }
            nkaVar.setTranslationY(M);
            nkaVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
            i2++;
        }
    }

    public final boolean c() {
        long j = this.U;
        if (j > 0) {
            w8d w8dVar = this.K;
            return w8dVar != null && w8dVar.id == j;
        }
        jlb jlbVar = this.L;
        return jlbVar != null && jlbVar.id == (-j);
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
            float M = md6.a0 ? 0.0f : pm.M(68.0f);
            canvas2 = canvas;
            canvas2.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth() - (md6.a0 ? pm.M(68.0f) : 0), getMeasuredHeight() - 1, paint);
            paint.setAlpha(alpha);
        } else {
            canvas2 = canvas;
        }
        vf0 vf0Var = this.b;
        int measuredWidth = (vf0Var.getMeasuredWidth() / 2) + vf0Var.getLeft();
        int measuredHeight = (vf0Var.getMeasuredHeight() / 2) + vf0Var.getTop();
        yd5 yd5Var = this.a;
        yd5Var.f();
        if (this.i0 == 0.0f) {
            yd5Var.a(measuredWidth, measuredHeight, canvas2, this);
        }
        vf0Var.setScaleX(yd5Var.b());
        vf0Var.setScaleY(yd5Var.b());
        float b = yd5Var.b();
        vd5 vd5Var = this.y;
        vd5Var.setScaleX(b);
        vd5Var.setScaleY(yd5Var.b());
        super.dispatchDraw(canvas2);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(l5 l5Var, pwb pwbVar, jc2 jc2Var, long j, TLRPC.FileLocation fileLocation, boolean z) {
        long c;
        this.I = jc2Var;
        this.Q = l5Var;
        this.U = j;
        this.J = pwbVar;
        long G1 = n57.G1(pwbVar.peer);
        l5 l5Var2 = this.Q;
        nka nkaVar = this.c;
        vf0 vf0Var = this.b;
        md0 md0Var = this.H;
        cn cnVar = this.s;
        if (G1 > 0) {
            w8d b2 = rd7.w1(l5Var2.a).b2(Long.valueOf(G1));
            this.K = b2;
            this.L = null;
            int i = this.Q.a;
            md0Var.p(b2);
            nkaVar.l(hif.r(this.K), false);
            c = pth.c(this.K);
            w8d w8dVar = this.K;
            if (w8dVar != null) {
                if (w8dVar.verified) {
                    xh5 xh5Var = this.w;
                    if (xh5Var == null) {
                        xh5Var = new xh5(getContext());
                    }
                    this.w = xh5Var;
                    cnVar.i(xh5Var, z);
                } else if (pth.f(w8dVar.emoji_status) != 0) {
                    cnVar.j(pth.f(this.K.emoji_status), z);
                }
                cnVar.k(Integer.valueOf(eve.v0(null, eve.uk, false)));
                nkaVar.i(cnVar);
                ImageReceiver imageReceiver = vf0Var.getImageReceiver();
                int i2 = l5Var.a;
                imageReceiver.d = i2;
                if (fileLocation == null) {
                    this.f0 = true;
                    vf0Var.m(vo5.e(fileLocation), "50_50", md0Var, null);
                } else {
                    vo5 l = vo5.l(i2, 1, this.K);
                    this.f0 = l != null;
                    vf0Var.m(l, "50_50", md0Var, this.K);
                }
            }
            w8d w8dVar2 = this.K;
            if (w8dVar2 == null || !w8dVar2.premium) {
                cnVar.i(null, z);
            } else {
                if (this.x == null) {
                    this.x = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                    this.x = new xd5(pm.M(14.0f), pm.M(14.0f), this.x);
                }
                cnVar.i(this.x, z);
            }
            cnVar.k(Integer.valueOf(eve.v0(null, eve.uk, false)));
            nkaVar.i(cnVar);
            ImageReceiver imageReceiver2 = vf0Var.getImageReceiver();
            int i22 = l5Var.a;
            imageReceiver2.d = i22;
            if (fileLocation == null) {
            }
        } else {
            jlb O0 = rd7.w1(l5Var2.a).O0(Long.valueOf(-G1));
            this.L = O0;
            this.K = null;
            int i3 = this.Q.a;
            md0Var.o(O0);
            c = pth.c(this.L);
            jlb jlbVar = this.L;
            if (jlbVar != null) {
                nkaVar.l(jlbVar.title, false);
                jlb jlbVar2 = this.L;
                if (jlbVar2.verified) {
                    xh5 xh5Var2 = this.w;
                    if (xh5Var2 == null) {
                        xh5Var2 = new xh5(getContext());
                    }
                    this.w = xh5Var2;
                    cnVar.i(xh5Var2, z);
                } else if (pth.f(jlbVar2.emoji_status) != 0) {
                    cnVar.j(pth.f(this.L.emoji_status), z);
                } else {
                    cnVar.i(null, z);
                }
                vf0Var.getImageReceiver().d = l5Var.a;
                if (fileLocation != null) {
                    this.f0 = true;
                    vf0Var.m(vo5.e(fileLocation), "50_50", md0Var, null);
                } else {
                    vo5 a = vo5.a(1, this.L);
                    this.f0 = a != null;
                    vf0Var.m(a, "50_50", md0Var, this.L);
                }
            }
        }
        cn cnVar2 = this.r;
        if (c != 0) {
            cnVar2.j(c, z);
            nkaVar.setLeftDrawable(cnVar2);
            cnVar2.k(Integer.valueOf(eve.v0(null, eve.uk, false)));
        } else {
            cnVar2.i(null, z);
            nkaVar.setLeftDrawable((Drawable) null);
        }
        a(z, false);
    }

    public final void f(int i, int i2) {
        if (this.a0 != i) {
            if (this.S) {
                this.P = eve.v0(null, i, false);
            }
            this.a0 = i;
        }
        if (this.S) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            p39 p39Var = this.f;
            p39Var.setColorFilter(porterDuffColorFilter);
            eve.G1(p39Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public vf0 getAvatarImageView() {
        return this.b;
    }

    public yd5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        nka nkaVar = this.e;
        if (TextUtils.isEmpty(nkaVar.getText()) || !this.f0) {
            nkaVar = this.d[4];
        }
        if (nkaVar.getLineCount() <= 1) {
            return getMeasuredHeight();
        }
        return pm.M(8.0f) + nkaVar.getTop() + nkaVar.getTextHeight();
    }

    public CharSequence getName() {
        return this.c.getText();
    }

    public pwb getParticipant() {
        return this.J;
    }

    public long getPeerId() {
        pwb pwbVar = this.J;
        if (pwbVar == null) {
            return 0L;
        }
        return n57.G1(pwbVar.peer);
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
            pwb pwbVar = this.J;
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, md6.M0((!pwbVar.muted || pwbVar.can_self_unmute) ? 2131742639 : 2131742576, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(58.0f), TLObject.FLAG_30));
    }

    public void setAboutVisible(boolean z) {
        nka[] nkaVarArr = this.d;
        if (z) {
            nkaVarArr[4].setTranslationY(0.0f);
        } else {
            nkaVarArr[4].setFullAlpha(0.0f);
        }
        invalidate();
    }

    public void setAmplitude(double d) {
        yd5 yd5Var = this.a;
        if (d <= 1.5d) {
            yd5Var.c(0.0d);
            return;
        }
        boolean z = this.d0;
        ud5 ud5Var = this.c0;
        if (z) {
            pm.r(ud5Var);
        }
        if (!this.e0) {
            this.e0 = true;
            a(true, false);
        }
        yd5Var.c(d);
        pm.i3(ud5Var, 500L);
        this.d0 = true;
    }

    public void setDrawAvatar(boolean z) {
        vf0 vf0Var = this.b;
        if (vf0Var.getImageReceiver().U0 != z) {
            vf0Var.getImageReceiver().t0(z, true);
        }
    }

    public void setDrawDivider(boolean z) {
        this.R = z;
        invalidate();
    }

    public void setProgressToAvatarPreview(float f) {
        this.i0 = f;
        this.c.setTranslationX((md6.a0 ? pm.M(53.0f) : -pm.M(53.0f)) * f);
        boolean c = c();
        nka nkaVar = this.e;
        nka[] nkaVarArr = this.d;
        if (!c || f <= 0.0f) {
            nkaVar.setVisibility(8);
            for (int i = 0; i < nkaVarArr.length; i++) {
                if (TextUtils.isEmpty(nkaVarArr[4].getText()) || nkaVarArr[4].getLineCount() <= 1) {
                    nkaVarArr[i].setTranslationX((md6.a0 ? pm.M(53.0f) : -pm.M(53.0f)) * f);
                    nkaVarArr[i].h(0, 0);
                } else {
                    nkaVarArr[i].h(pm.M(92.0f), md6.a0 ? pm.M(48.0f) : pm.M(53.0f));
                    nkaVarArr[i].setFullAlpha(f);
                    nkaVarArr[i].setTranslationX(0.0f);
                    nkaVarArr[i].invalidate();
                }
            }
        } else {
            float f2 = 1.0f - f;
            nkaVar.setTranslationX((md6.a0 ? -pm.M(53.0f) : pm.M(53.0f)) * f2);
            nkaVar.setVisibility(0);
            nkaVar.setAlpha(f);
            nkaVarArr[4].setAlpha(f2);
            nka nkaVar2 = nkaVarArr[4];
            boolean z = md6.a0;
            int M = pm.M(53.0f);
            if (!z) {
                M = -M;
            }
            nkaVar2.setTranslationX(M * f);
        }
        this.b.setAlpha(f == 0.0f ? 1.0f : 0.0f);
        this.a.e(this, this.e0 && f == 0.0f);
        float f3 = 1.0f - f;
        p39 p39Var = this.f;
        p39Var.setAlpha(f3);
        float f4 = (f3 * 0.4f) + 0.6f;
        p39Var.setScaleX(f4);
        p39Var.setScaleY(f4);
        invalidate();
    }

    @Override // xue
    public final void updateColors() {
        nka nkaVar;
        nka[] nkaVarArr;
        nka nkaVar2;
        try {
            this.M.setColor(eve.v0(null, eve.Pg, false));
            int i = this.j0;
            if (i >= 0 && (nkaVar = this.e) != null && (nkaVarArr = this.d) != null && i < nkaVarArr.length && (nkaVar2 = nkaVarArr[i]) != null) {
                fwe.a0(nkaVar2);
                nkaVar.setTextColor(nkaVarArr[this.j0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(zd5 zd5Var) {
    }
}
