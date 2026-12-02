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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public class ze5 extends FrameLayout implements xsb {
    public final bc0 E;
    public yd2 F;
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
    public final ue5 S;
    public final ue5 T;
    public int U;
    public final ue5 V;
    public final ue5 W;
    public final ye5 a;
    public boolean a0;
    public final ne0 b;
    public boolean b0;
    public final era c;
    public boolean c0;
    public final era[] d;
    public final Drawable d0;
    public final era e;
    public AnimatorSet e0;
    public final w69 f;
    public float f0;
    public int g0;
    public final t69 h;
    public final t69 n;
    public final tl r;
    public final tl s;
    public jj5 w;
    public Drawable x;
    public final ve5 y;

    /* JADX WARN: Type inference failed for: r3v1, types: [ue5] */
    /* JADX WARN: Type inference failed for: r3v2, types: [ue5] */
    /* JADX WARN: Type inference failed for: r3v4, types: [ue5] */
    /* JADX WARN: Type inference failed for: r3v5, types: [ue5] */
    public ze5(Context context) {
        super(context);
        this.d = new era[5];
        final byte b = 0;
        this.S = new Runnable(this) { // from class: ue5
            public final /* synthetic */ ze5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i = 0;
                ze5 ze5Var = this.b;
                switch (b2) {
                    case 0:
                        ze5Var.n.N(0, null);
                        t69 t69Var = ze5Var.h;
                        t69Var.N(0, null);
                        ze5Var.f.setAnimation(t69Var);
                        break;
                    case 1:
                        w69 w69Var = ze5Var.f;
                        t69 t69Var2 = ze5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = or7.E1;
                        if (nextInt >= 32) {
                            int i3 = or7.O3;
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
                        t69Var2.K(i2);
                        t69Var2.N(i2 - 1, ze5Var.S);
                        w69Var.setAnimation(t69Var2);
                        t69Var2.H(i);
                        w69Var.d();
                        break;
                    case 2:
                        ze5Var.a(true, true);
                        break;
                    case 3:
                        ze5Var.b0 = false;
                        ze5Var.a(true, true);
                        ze5Var.a.c(0.0d);
                        ze5Var.a0 = false;
                        break;
                    default:
                        ze5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.T = new Runnable(this) { // from class: ue5
            public final /* synthetic */ ze5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i = 0;
                ze5 ze5Var = this.b;
                switch (b22) {
                    case 0:
                        ze5Var.n.N(0, null);
                        t69 t69Var = ze5Var.h;
                        t69Var.N(0, null);
                        ze5Var.f.setAnimation(t69Var);
                        break;
                    case 1:
                        w69 w69Var = ze5Var.f;
                        t69 t69Var2 = ze5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = or7.E1;
                        if (nextInt >= 32) {
                            int i3 = or7.O3;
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
                        t69Var2.K(i2);
                        t69Var2.N(i2 - 1, ze5Var.S);
                        w69Var.setAnimation(t69Var2);
                        t69Var2.H(i);
                        w69Var.d();
                        break;
                    case 2:
                        ze5Var.a(true, true);
                        break;
                    case 3:
                        ze5Var.b0 = false;
                        ze5Var.a(true, true);
                        ze5Var.a.c(0.0d);
                        ze5Var.a0 = false;
                        break;
                    default:
                        ze5Var.a(true, true);
                        break;
                }
            }
        };
        this.U = etb.ih;
        final byte b3 = 2;
        this.V = new Runnable(this) { // from class: ue5
            public final /* synthetic */ ze5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                int i = 0;
                ze5 ze5Var = this.b;
                switch (b22) {
                    case 0:
                        ze5Var.n.N(0, null);
                        t69 t69Var = ze5Var.h;
                        t69Var.N(0, null);
                        ze5Var.f.setAnimation(t69Var);
                        break;
                    case 1:
                        w69 w69Var = ze5Var.f;
                        t69 t69Var2 = ze5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = or7.E1;
                        if (nextInt >= 32) {
                            int i3 = or7.O3;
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
                        t69Var2.K(i2);
                        t69Var2.N(i2 - 1, ze5Var.S);
                        w69Var.setAnimation(t69Var2);
                        t69Var2.H(i);
                        w69Var.d();
                        break;
                    case 2:
                        ze5Var.a(true, true);
                        break;
                    case 3:
                        ze5Var.b0 = false;
                        ze5Var.a(true, true);
                        ze5Var.a.c(0.0d);
                        ze5Var.a0 = false;
                        break;
                    default:
                        ze5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.W = new Runnable(this) { // from class: ue5
            public final /* synthetic */ ze5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b4;
                int i = 0;
                ze5 ze5Var = this.b;
                switch (b22) {
                    case 0:
                        ze5Var.n.N(0, null);
                        t69 t69Var = ze5Var.h;
                        t69Var.N(0, null);
                        ze5Var.f.setAnimation(t69Var);
                        break;
                    case 1:
                        w69 w69Var = ze5Var.f;
                        t69 t69Var2 = ze5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = or7.E1;
                        if (nextInt >= 32) {
                            int i3 = or7.O3;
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
                        t69Var2.K(i2);
                        t69Var2.N(i2 - 1, ze5Var.S);
                        w69Var.setAnimation(t69Var2);
                        t69Var2.H(i);
                        w69Var.d();
                        break;
                    case 2:
                        ze5Var.a(true, true);
                        break;
                    case 3:
                        ze5Var.b0 = false;
                        ze5Var.a(true, true);
                        ze5Var.a.c(0.0d);
                        ze5Var.a0 = false;
                        break;
                    default:
                        ze5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b5 = 4;
        new Runnable(this) { // from class: ue5
            public final /* synthetic */ ze5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b5;
                int i = 0;
                ze5 ze5Var = this.b;
                switch (b22) {
                    case 0:
                        ze5Var.n.N(0, null);
                        t69 t69Var = ze5Var.h;
                        t69Var.N(0, null);
                        ze5Var.f.setAnimation(t69Var);
                        break;
                    case 1:
                        w69 w69Var = ze5Var.f;
                        t69 t69Var2 = ze5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = or7.E1;
                        if (nextInt >= 32) {
                            int i3 = or7.O3;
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
                        t69Var2.K(i2);
                        t69Var2.N(i2 - 1, ze5Var.S);
                        w69Var.setAnimation(t69Var2);
                        t69Var2.H(i);
                        w69Var.d();
                        break;
                    case 2:
                        ze5Var.a(true, true);
                        break;
                    case 3:
                        ze5Var.b0 = false;
                        ze5Var.a(true, true);
                        ze5Var.a.c(0.0d);
                        ze5Var.a0 = false;
                        break;
                    default:
                        ze5Var.a(true, true);
                        break;
                }
            }
        };
        this.g0 = -1;
        Paint paint = new Paint();
        this.J = paint;
        paint.setColor(etb.w0(null, etb.Xg, false));
        this.E = new bc0((atb) null);
        setClipChildren(false);
        ne0 ne0Var = new ne0(context);
        this.b = ne0Var;
        ne0Var.setRoundRadius(gl.M(24.0f));
        boolean z = ue6.a0;
        addView(ne0Var, vxe.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
        ve5 ve5Var = new ve5(this, context);
        this.y = ve5Var;
        ve5Var.setSize(gl.M(26.0f));
        ve5Var.setProgressColor(-1);
        ve5Var.setNoProgress(false);
        boolean z2 = ue6.a0;
        addView(ve5Var, vxe.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 11.0f, 6.0f, z2 ? 11.0f : 0.0f, 0.0f));
        gl.U3(ve5Var, false, 1.0f, true, false);
        era eraVar = new era(context);
        this.c = eraVar;
        cub.W(eraVar, etb.eh, null);
        eraVar.setTypeface(gl.o());
        eraVar.setTextSize(16);
        eraVar.setDrawablePadding(gl.M(6.0f));
        eraVar.setGravity((ue6.a0 ? 5 : 3) | 48);
        boolean z3 = ue6.a0;
        addView(eraVar, vxe.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 10.0f, z3 ? 67.0f : 54.0f, 0.0f));
        this.r = new tl(gl.M(20.0f), 9, eraVar, false);
        this.s = new tl(gl.M(20.0f), 9, eraVar, false);
        Drawable drawable = context.getResources().getDrawable(R.drawable.voice_volume_mini);
        this.d0 = drawable;
        cub.x(this, drawable, etb.hh, null, PorterDuff.Mode.MULTIPLY);
        int i = 0;
        while (true) {
            era[] eraVarArr = this.d;
            if (i >= eraVarArr.length) {
                break;
            }
            eraVarArr[i] = new we5(this, context, i);
            this.d[i].setTextSize(15);
            this.d[i].setGravity((ue6.a0 ? 5 : 3) | 48);
            if (i == 4) {
                this.d[i].setBuildFullLayout(true);
                cub.W(this.d[i], etb.ih, null);
                View view = this.d[i];
                boolean z4 = ue6.a0;
                addView(view, vxe.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 54.0f : 67.0f, 32.0f, z4 ? 67.0f : 54.0f, 0.0f));
            } else {
                if (i == 0) {
                    cub.W(this.d[i], etb.gh, null);
                    this.d[i].k(ue6.M0(2131748620, null));
                } else if (i == 1) {
                    cub.W(this.d[i], etb.hh, null);
                    this.d[i].k(ue6.M0(2131744986, null));
                    this.d[i].setDrawablePadding(gl.M(2.0f));
                } else if (i == 2) {
                    cub.W(this.d[i], etb.jh, null);
                    this.d[i].k(ue6.M0(2131742996, null));
                } else if (i == 3) {
                    cub.W(this.d[i], etb.gh, null);
                    this.d[i].k(ue6.M0(2131742495, null));
                }
                View view2 = this.d[i];
                boolean z5 = ue6.a0;
                addView(view2, vxe.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 54.0f : 67.0f, 32.0f, z5 ? 67.0f : 54.0f, 0.0f));
            }
            i++;
        }
        era eraVar2 = new era(context);
        this.e = eraVar2;
        eraVar2.setMaxLines(3);
        eraVar2.setTextSize(15);
        cub.W(eraVar2, etb.ih, null);
        eraVar2.setVisibility(8);
        addView(eraVar2, vxe.d(-1, 60.0f, (ue6.a0 ? 5 : 3) | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        t69 t69Var = new t69(R.raw.voice_outlined2, gl.M(34.0f), gl.M(32.0f), true, null);
        this.h = t69Var;
        this.n = new t69(R.raw.hand_1, gl.M(34.0f), gl.M(32.0f), true, null);
        w69 w69Var = new w69(context);
        this.f = w69Var;
        w69Var.setScaleType(ImageView.ScaleType.CENTER);
        w69Var.setAnimation(t69Var);
        rf0 f0 = etb.f0(etb.w0(null, this.U, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(f0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        w69Var.setBackground(f0);
        w69Var.setImportantForAccessibility(2);
        addView(w69Var, vxe.d(48, -1.0f, (ue6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        w69Var.setOnClickListener(new sd5(this, b4));
        this.a = new ye5(gl.M(26.0f), gl.M(29.0f));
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
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, android.widget.FrameLayout, java.lang.Object, ze5] */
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
        w69 w69Var = this.f;
        w69Var.setEnabled(z7);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        TLRPC.GroupCallParticipant groupCallParticipant = this.G;
        boolean z8 = elapsedRealtime - groupCallParticipant.lastVoiceUpdateTime < 500 ? groupCallParticipant.hasVoiceDelayed : groupCallParticipant.hasVoice;
        if (!z2) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.G.lastSpeakTime;
            boolean z9 = uptimeMillis < 500;
            if (!this.b0 || !z9 || z8) {
                this.b0 = z9;
                boolean z10 = this.a0;
                ue5 ue5Var = this.W;
                if (z10) {
                    gl.r(ue5Var);
                    this.a0 = false;
                }
                if (this.b0) {
                    gl.e3(ue5Var, 500 - uptimeMillis);
                    this.a0 = true;
                }
            }
        }
        TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) this.F.d.f(z77.B1(this.G.peer));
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
        ue5 ue5Var2 = this.V;
        gl.r(ue5Var2);
        TLRPC.GroupCallParticipant groupCallParticipant3 = this.G;
        if ((groupCallParticipant3.muted && !this.b0) || z11) {
            if (groupCallParticipant3.can_self_unmute) {
                if (!z11) {
                    w0 = etb.w0(null, this.U, false);
                    this.P = true;
                    b = !isEmpty ? (byte) 4 : (byte) 0;
                }
            } else if (groupCallParticipant3.raise_hand_rating != 0) {
                z5 = true;
                if (z5) {
                    w02 = etb.w0(null, etb.jh, false);
                    if (!z11) {
                    }
                    b2 = 2;
                } else {
                    w02 = etb.w0(null, etb.gh, false);
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    long j = this.G.lastRaiseHandDate;
                    long j2 = elapsedRealtime2 - j;
                    if (j == 0 || j2 > 5000) {
                        if (!z11) {
                        }
                        b2 = 2;
                    } else {
                        gl.e3(ue5Var2, 5000 - j2);
                        b2 = 3;
                    }
                }
                int i3 = w02;
                z3 = z5;
                w0 = i3;
                c = c();
                era[] eraVarArr = this.d;
                if (!c) {
                }
                c2 = c();
                era eraVar = this.e;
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
            era[] eraVarArr2 = this.d;
            if (!c) {
            }
            c2 = c();
            era eraVar2 = this.e;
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
                w0 = etb.w0(null, etb.hh, false);
                b2 = 1;
                z3 = false;
                c = c();
                era[] eraVarArr22 = this.d;
                if (!c) {
                    cub.W(eraVarArr22[4], this.U, null);
                }
                c2 = c();
                era eraVar22 = this.e;
                if (!c2) {
                    boolean z14 = this.c0;
                    if (isEmpty) {
                        TLRPC.User user = this.H;
                        if (z14) {
                            if (user != null) {
                                eraVarArr22[4].k(ue6.M0(2131743906, null));
                            } else {
                                eraVarArr22[4].k(ue6.M0(2131743905, null));
                            }
                            cub.W(eraVarArr22[4], this.U, null);
                        } else {
                            if (user != null) {
                                eraVarArr22[4].k(ue6.M0(2131743903, null));
                            } else {
                                eraVarArr22[4].k(ue6.M0(2131743902, null));
                            }
                            cub.W(eraVarArr22[4], this.U, null);
                        }
                    } else if (z14) {
                        eraVarArr22[4].k(ue6.M0(2131743783, null));
                        cub.W(eraVarArr22[4], etb.gh, null);
                    } else {
                        eraVarArr22[4].k(ue6.M0(2131743904, null));
                        cub.W(eraVarArr22[4], this.U, null);
                    }
                    if (isEmpty) {
                        eraVar22.l(eraVarArr22[b2].getText(), false);
                        this.g0 = b2;
                        eraVar22.setTag(R.id.theme_bind, null);
                        eraVar22.setTextColor(eraVarArr22[b2].getTextColor());
                    } else {
                        eraVar22.l(gl.K2(this.G.about), false);
                        this.g0 = -1;
                        cub.W(eraVar22, etb.ih, null);
                    }
                } else if (isEmpty) {
                    eraVarArr22[4].k("");
                    eraVar22.l("", false);
                } else {
                    eraVarArr22[4].k(gl.K2(this.G.about));
                    eraVar22.l("", false);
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
                            int H = ae2.H(this.G);
                            int i5 = H / 100;
                            if (i5 != 100) {
                                i = 0;
                                eraVarArr22[1].setLeftDrawable(this.d0);
                                era eraVar3 = eraVarArr22[1];
                                if (H < 100) {
                                    i5 = 1;
                                }
                                eraVar3.k(ue6.a0("SpeakingWithVolume", null, 2131744985, Integer.valueOf(i5)));
                            } else {
                                i = 0;
                                eraVarArr22[1].setLeftDrawable((Drawable) null);
                                eraVarArr22[1].k(ue6.M0(2131744986, null));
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
                                    while (i6 < eraVarArr22.length) {
                                        era eraVar4 = eraVarArr22[i6];
                                        float M2 = i6 == b2 ? 0.0f : gl.M(f);
                                        float[] fArr = new float[1];
                                        fArr[i] = M2;
                                        arrayList.add(ObjectAnimator.ofFloat(eraVar4, (Property<era, Float>) property2, fArr));
                                        era eraVar5 = eraVarArr22[i6];
                                        float[] fArr2 = new float[1];
                                        fArr2[i] = i6 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(eraVar5, (Property<era, Float>) property, fArr2));
                                        i6++;
                                        f = -2.0f;
                                    }
                                } else {
                                    int i7 = i;
                                    while (i7 < eraVarArr22.length) {
                                        era eraVar6 = eraVarArr22[i7];
                                        if (i7 == b2) {
                                            M = 0.0f;
                                        } else {
                                            M = gl.M(i7 == 0 ? 2.0f : -2.0f);
                                        }
                                        float[] fArr3 = new float[1];
                                        fArr3[i] = M;
                                        arrayList.add(ObjectAnimator.ofFloat(eraVar6, (Property<era, Float>) property2, fArr3));
                                        era eraVar7 = eraVarArr22[i7];
                                        float[] fArr4 = new float[1];
                                        fArr4[i] = i7 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(eraVar7, (Property<era, Float>) property, fArr4));
                                        i7++;
                                    }
                                }
                            } else {
                                b(b2);
                            }
                            this.Q = b2;
                        }
                        ye5 ye5Var = this.a;
                        ye5Var.i = b2;
                        if (!z) {
                            ye5Var.j = b2 != 1 ? 1.0f : 0.0f;
                        }
                        if (arrayList != null) {
                            AnimatorSet animatorSet2 = this.e0;
                            if (animatorSet2 != null) {
                                animatorSet2.cancel();
                                this.e0 = null;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.e0 = animatorSet3;
                            animatorSet3.addListener(new gz1(this, b2, (byte) 2));
                            this.e0.playTogether(arrayList);
                            this.e0.setDuration(180L);
                            this.e0.start();
                        }
                        if (!z && this.K == z12 && this.L == z3) {
                            z4 = i;
                        } else {
                            t69 t69Var = this.h;
                            if (z3) {
                                w69Var.setAnimation(t69Var);
                                t69Var.N(i, null);
                                if (!z12) {
                                    i2 = 42;
                                } else if (this.L) {
                                    K = t69Var.K(21);
                                } else {
                                    i2 = 64;
                                }
                                K = t69Var.K(i2);
                            } else {
                                K = t69Var.K(84);
                                if (z) {
                                    t69Var.N(83, this.T);
                                } else {
                                    t69Var.N(i, null);
                                }
                            }
                            if (z) {
                                r11 = 0;
                                t69Var.I(t69Var.f - 1, false, true);
                                w69Var.invalidate();
                            } else {
                                if (K) {
                                    if (b2 == 3) {
                                        t69Var.H(63);
                                    } else if (z12 && this.L && !z3) {
                                        t69Var.H(0);
                                    } else if (z12) {
                                        t69Var.H(43);
                                    } else {
                                        t69Var.H(21);
                                    }
                                }
                                w69Var.d();
                                r11 = 0;
                            }
                            this.K = z12;
                            this.L = z3;
                            z4 = r11;
                        }
                        if (!this.b0) {
                            ye5Var.c(0.0d);
                        }
                        ye5Var.e(this, (this.b0 || this.f0 != 0.0f) ? z4 : true);
                        return;
                    }
                    this.M = w0;
                    w69Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
                    etb.F1(w69Var.getDrawable(), w0 & 620756991, true);
                }
                arrayList = null;
                if (b2 != 1) {
                }
                if (!c()) {
                }
                ye5 ye5Var2 = this.a;
                ye5Var2.i = b2;
                if (!z) {
                }
                if (arrayList != null) {
                }
                if (!z) {
                }
                t69 t69Var2 = this.h;
                if (z3) {
                }
                if (z) {
                }
                this.K = z12;
                this.L = z3;
                z4 = r11;
                if (!this.b0) {
                }
                ye5Var2.e(this, (this.b0 || this.f0 != 0.0f) ? z4 : true);
                return;
            }
            w0 = etb.w0(null, this.U, false);
            b = !isEmpty ? (byte) 4 : (byte) 0;
            this.P = true;
        }
        b2 = b;
        z3 = false;
        c = c();
        era[] eraVarArr222 = this.d;
        if (!c) {
        }
        c2 = c();
        era eraVar222 = this.e;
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
        era[] eraVarArr;
        float M;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            eraVarArr = this.d;
            if (i3 >= eraVarArr.length) {
                break;
            }
            eraVarArr[i3].setImportantForAccessibility(i3 == i ? 1 : 2);
            i3++;
        }
        if (i == 0) {
            while (i2 < eraVarArr.length) {
                eraVarArr[i2].setTranslationY(i2 == i ? 0.0f : gl.M(-2.0f));
                eraVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
                i2++;
            }
            return;
        }
        while (i2 < eraVarArr.length) {
            era eraVar = eraVarArr[i2];
            if (i2 == i) {
                M = 0.0f;
            } else {
                M = gl.M(i2 == 0 ? 2.0f : -2.0f);
            }
            eraVar.setTranslationY(M);
            eraVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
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
            float M = ue6.a0 ? 0.0f : gl.M(68.0f);
            canvas2 = canvas;
            canvas2.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth() - (ue6.a0 ? gl.M(68.0f) : 0), getMeasuredHeight() - 1, paint);
            paint.setAlpha(alpha);
        } else {
            canvas2 = canvas;
        }
        ne0 ne0Var = this.b;
        int measuredWidth = (ne0Var.getMeasuredWidth() / 2) + ne0Var.getLeft();
        int measuredHeight = (ne0Var.getMeasuredHeight() / 2) + ne0Var.getTop();
        ye5 ye5Var = this.a;
        ye5Var.f();
        if (this.f0 == 0.0f) {
            ye5Var.a(canvas2, measuredWidth, measuredHeight, this);
        }
        ne0Var.setScaleX(ye5Var.b());
        ne0Var.setScaleY(ye5Var.b());
        float b = ye5Var.b();
        ve5 ve5Var = this.y;
        ve5Var.setScaleX(b);
        ve5Var.setScaleY(ye5Var.b());
        super.dispatchDraw(canvas2);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(k5 k5Var, TLRPC.GroupCallParticipant groupCallParticipant, yd2 yd2Var, long j, TLRPC.FileLocation fileLocation, boolean z) {
        long c;
        this.F = yd2Var;
        this.N = k5Var;
        this.R = j;
        this.G = groupCallParticipant;
        long B1 = z77.B1(groupCallParticipant.peer);
        k5 k5Var2 = this.N;
        era eraVar = this.c;
        ne0 ne0Var = this.b;
        bc0 bc0Var = this.E;
        tl tlVar = this.s;
        if (B1 > 0) {
            TLRPC.User X1 = fg7.s1(k5Var2.a).X1(Long.valueOf(B1));
            this.H = X1;
            this.I = null;
            int i = this.N.a;
            bc0Var.q(X1);
            eraVar.l(rgc.r(this.H), false);
            c = bh3.c(this.H);
            TLRPC.User user = this.H;
            if (user != null) {
                if (user.verified) {
                    jj5 jj5Var = this.w;
                    if (jj5Var == null) {
                        jj5Var = new jj5(getContext());
                    }
                    this.w = jj5Var;
                    tlVar.g(jj5Var, z);
                } else if (bh3.f(user.emoji_status) != 0) {
                    tlVar.j(bh3.f(this.H.emoji_status), z);
                }
                tlVar.k(Integer.valueOf(etb.w0(null, etb.Ck, false)));
                eraVar.i(tlVar);
                ImageReceiver imageReceiver = ne0Var.getImageReceiver();
                int i2 = k5Var.a;
                imageReceiver.d = i2;
                if (fileLocation == null) {
                    this.c0 = true;
                    ne0Var.n(iq5.e(fileLocation), "50_50", bc0Var, null);
                } else {
                    iq5 l = iq5.l(i2, 1, this.H);
                    this.c0 = l != null;
                    ne0Var.n(l, "50_50", bc0Var, this.H);
                }
            }
            TLRPC.User user2 = this.H;
            if (user2 == null || !user2.premium) {
                tlVar.g(null, z);
            } else {
                if (this.x == null) {
                    this.x = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                    this.x = new xe5(gl.M(14.0f), gl.M(14.0f), this.x);
                }
                tlVar.g(this.x, z);
            }
            tlVar.k(Integer.valueOf(etb.w0(null, etb.Ck, false)));
            eraVar.i(tlVar);
            ImageReceiver imageReceiver2 = ne0Var.getImageReceiver();
            int i22 = k5Var.a;
            imageReceiver2.d = i22;
            if (fileLocation == null) {
            }
        } else {
            TLRPC.Chat M0 = fg7.s1(k5Var2.a).M0(Long.valueOf(-B1));
            this.I = M0;
            this.H = null;
            int i3 = this.N.a;
            bc0Var.p(M0);
            c = bh3.c(this.I);
            TLRPC.Chat chat = this.I;
            if (chat != null) {
                eraVar.l(chat.title, false);
                TLRPC.Chat chat2 = this.I;
                if (chat2.verified) {
                    jj5 jj5Var2 = this.w;
                    if (jj5Var2 == null) {
                        jj5Var2 = new jj5(getContext());
                    }
                    this.w = jj5Var2;
                    tlVar.g(jj5Var2, z);
                } else if (bh3.f(chat2.emoji_status) != 0) {
                    tlVar.j(bh3.f(this.I.emoji_status), z);
                } else {
                    tlVar.g(null, z);
                }
                ne0Var.getImageReceiver().d = k5Var.a;
                if (fileLocation != null) {
                    this.c0 = true;
                    ne0Var.n(iq5.e(fileLocation), "50_50", bc0Var, null);
                } else {
                    iq5 a = iq5.a(1, this.I);
                    this.c0 = a != null;
                    ne0Var.n(a, "50_50", bc0Var, this.I);
                }
            }
        }
        tl tlVar2 = this.r;
        if (c != 0) {
            tlVar2.j(c, z);
            eraVar.setLeftDrawable(tlVar2);
            tlVar2.k(Integer.valueOf(etb.w0(null, etb.Ck, false)));
        } else {
            tlVar2.g(null, z);
            eraVar.setLeftDrawable((Drawable) null);
        }
        a(z, false);
    }

    public final void f(int i, int i2) {
        if (this.U != i) {
            if (this.P) {
                this.M = etb.w0(null, i, false);
            }
            this.U = i;
        }
        if (this.P) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            w69 w69Var = this.f;
            w69Var.setColorFilter(porterDuffColorFilter);
            etb.F1(w69Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public ne0 getAvatarImageView() {
        return this.b;
    }

    public ye5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        era eraVar = this.e;
        if (TextUtils.isEmpty(eraVar.getText()) || !this.c0) {
            eraVar = this.d[4];
        }
        if (eraVar.getLineCount() <= 1) {
            return getMeasuredHeight();
        }
        return gl.M(8.0f) + eraVar.getTop() + eraVar.getTextHeight();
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
        return z77.B1(groupCallParticipant.peer);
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
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, ue6.M0((!groupCallParticipant.muted || groupCallParticipant.can_self_unmute) ? 2131742932 : 2131742869, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(58.0f), TLObject.FLAG_30));
    }

    public void setAboutVisible(boolean z) {
        era[] eraVarArr = this.d;
        if (z) {
            eraVarArr[4].setTranslationY(0.0f);
        } else {
            eraVarArr[4].setFullAlpha(0.0f);
        }
        invalidate();
    }

    public void setAmplitude(double d) {
        ye5 ye5Var = this.a;
        if (d <= 1.5d) {
            ye5Var.c(0.0d);
            return;
        }
        boolean z = this.a0;
        ue5 ue5Var = this.W;
        if (z) {
            gl.r(ue5Var);
        }
        if (!this.b0) {
            this.b0 = true;
            a(true, false);
        }
        ye5Var.c(d);
        gl.e3(ue5Var, 500L);
        this.a0 = true;
    }

    public void setDrawAvatar(boolean z) {
        ne0 ne0Var = this.b;
        if (ne0Var.getImageReceiver().R0 != z) {
            ne0Var.getImageReceiver().v0(z, true);
        }
    }

    public void setDrawDivider(boolean z) {
        this.O = z;
        invalidate();
    }

    public void setProgressToAvatarPreview(float f) {
        this.f0 = f;
        this.c.setTranslationX((ue6.a0 ? gl.M(53.0f) : -gl.M(53.0f)) * f);
        boolean c = c();
        era eraVar = this.e;
        era[] eraVarArr = this.d;
        if (!c || f <= 0.0f) {
            eraVar.setVisibility(8);
            for (int i = 0; i < eraVarArr.length; i++) {
                if (TextUtils.isEmpty(eraVarArr[4].getText()) || eraVarArr[4].getLineCount() <= 1) {
                    eraVarArr[i].setTranslationX((ue6.a0 ? gl.M(53.0f) : -gl.M(53.0f)) * f);
                    eraVarArr[i].h(0, 0);
                } else {
                    eraVarArr[i].h(gl.M(92.0f), ue6.a0 ? gl.M(48.0f) : gl.M(53.0f));
                    eraVarArr[i].setFullAlpha(f);
                    eraVarArr[i].setTranslationX(0.0f);
                    eraVarArr[i].invalidate();
                }
            }
        } else {
            float f2 = 1.0f - f;
            eraVar.setTranslationX((ue6.a0 ? -gl.M(53.0f) : gl.M(53.0f)) * f2);
            eraVar.setVisibility(0);
            eraVar.setAlpha(f);
            eraVarArr[4].setAlpha(f2);
            era eraVar2 = eraVarArr[4];
            boolean z = ue6.a0;
            int M = gl.M(53.0f);
            if (!z) {
                M = -M;
            }
            eraVar2.setTranslationX(M * f);
        }
        this.b.setAlpha(f == 0.0f ? 1.0f : 0.0f);
        this.a.e(this, this.b0 && f == 0.0f);
        float f3 = 1.0f - f;
        w69 w69Var = this.f;
        w69Var.setAlpha(f3);
        float f4 = (f3 * 0.4f) + 0.6f;
        w69Var.setScaleX(f4);
        w69Var.setScaleY(f4);
        invalidate();
    }

    @Override // xsb
    public final void updateColors() {
        era eraVar;
        era[] eraVarArr;
        era eraVar2;
        try {
            this.J.setColor(etb.w0(null, etb.Xg, false));
            int i = this.g0;
            if (i >= 0 && (eraVar = this.e) != null && (eraVarArr = this.d) != null && i < eraVarArr.length && (eraVar2 = eraVarArr[i]) != null) {
                cub.a0(eraVar2);
                eraVar.setTextColor(eraVarArr[this.g0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(ze5 ze5Var) {
    }
}
