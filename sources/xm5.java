// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xm5 {
    public final bi9 a = new bi9(R.raw.voice_mini, cm.M(24.0f), cm.M(24.0f), true, null);
    public final bi9 b = new bi9(R.raw.hand_2, cm.M(15.0f), cm.M(15.0f), true, null);
    public ei9 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public wm5 g;
    public TLRPC.GroupCallParticipant h;
    public final vm5 i;
    public final vm5 j;
    public boolean k;
    public final vm5 l;
    public final vm5 m;

    /* JADX WARN: Type inference failed for: r0v0, types: [vm5] */
    /* JADX WARN: Type inference failed for: r0v1, types: [vm5] */
    /* JADX WARN: Type inference failed for: r0v2, types: [vm5] */
    /* JADX WARN: Type inference failed for: r0v3, types: [vm5] */
    public xm5() {
        final byte b = 0;
        this.i = new Runnable(this) { // from class: vm5
            public final /* synthetic */ xm5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i = 0;
                xm5 xm5Var = this.b;
                switch (b2) {
                    case 0:
                        xm5Var.b.O(0, null);
                        bi9 bi9Var = xm5Var.a;
                        bi9Var.O(0, null);
                        ei9 ei9Var = xm5Var.c;
                        if (ei9Var != null) {
                            ei9Var.setAnimation(bi9Var);
                            break;
                        }
                        break;
                    case 1:
                        bi9 bi9Var2 = xm5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = v18.E1;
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
                        bi9Var2.L(i2);
                        bi9Var2.O(i2 - 1, xm5Var.i);
                        bi9Var2.I(i);
                        ei9 ei9Var2 = xm5Var.c;
                        if (ei9Var2 != null) {
                            ei9Var2.setAnimation(bi9Var2);
                            xm5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        xm5Var.e = false;
                        wm5 wm5Var = xm5Var.g;
                        if (wm5Var != null) {
                            wm5Var.a();
                        }
                        xm5Var.d = false;
                        break;
                    default:
                        xm5Var.c(true);
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.j = new Runnable(this) { // from class: vm5
            public final /* synthetic */ xm5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i = 0;
                xm5 xm5Var = this.b;
                switch (b22) {
                    case 0:
                        xm5Var.b.O(0, null);
                        bi9 bi9Var = xm5Var.a;
                        bi9Var.O(0, null);
                        ei9 ei9Var = xm5Var.c;
                        if (ei9Var != null) {
                            ei9Var.setAnimation(bi9Var);
                            break;
                        }
                        break;
                    case 1:
                        bi9 bi9Var2 = xm5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = v18.E1;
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
                        bi9Var2.L(i2);
                        bi9Var2.O(i2 - 1, xm5Var.i);
                        bi9Var2.I(i);
                        ei9 ei9Var2 = xm5Var.c;
                        if (ei9Var2 != null) {
                            ei9Var2.setAnimation(bi9Var2);
                            xm5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        xm5Var.e = false;
                        wm5 wm5Var = xm5Var.g;
                        if (wm5Var != null) {
                            wm5Var.a();
                        }
                        xm5Var.d = false;
                        break;
                    default:
                        xm5Var.c(true);
                        break;
                }
            }
        };
        final byte b3 = 2;
        this.l = new Runnable(this) { // from class: vm5
            public final /* synthetic */ xm5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                int i = 0;
                xm5 xm5Var = this.b;
                switch (b22) {
                    case 0:
                        xm5Var.b.O(0, null);
                        bi9 bi9Var = xm5Var.a;
                        bi9Var.O(0, null);
                        ei9 ei9Var = xm5Var.c;
                        if (ei9Var != null) {
                            ei9Var.setAnimation(bi9Var);
                            break;
                        }
                        break;
                    case 1:
                        bi9 bi9Var2 = xm5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = v18.E1;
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
                        bi9Var2.L(i2);
                        bi9Var2.O(i2 - 1, xm5Var.i);
                        bi9Var2.I(i);
                        ei9 ei9Var2 = xm5Var.c;
                        if (ei9Var2 != null) {
                            ei9Var2.setAnimation(bi9Var2);
                            xm5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        xm5Var.e = false;
                        wm5 wm5Var = xm5Var.g;
                        if (wm5Var != null) {
                            wm5Var.a();
                        }
                        xm5Var.d = false;
                        break;
                    default:
                        xm5Var.c(true);
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.m = new Runnable(this) { // from class: vm5
            public final /* synthetic */ xm5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b4;
                int i = 0;
                xm5 xm5Var = this.b;
                switch (b22) {
                    case 0:
                        xm5Var.b.O(0, null);
                        bi9 bi9Var = xm5Var.a;
                        bi9Var.O(0, null);
                        ei9 ei9Var = xm5Var.c;
                        if (ei9Var != null) {
                            ei9Var.setAnimation(bi9Var);
                            break;
                        }
                        break;
                    case 1:
                        bi9 bi9Var2 = xm5Var.b;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = v18.E1;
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
                        bi9Var2.L(i2);
                        bi9Var2.O(i2 - 1, xm5Var.i);
                        bi9Var2.I(i);
                        ei9 ei9Var2 = xm5Var.c;
                        if (ei9Var2 != null) {
                            ei9Var2.setAnimation(bi9Var2);
                            xm5Var.c.d();
                            break;
                        }
                        break;
                    case 2:
                        xm5Var.e = false;
                        wm5 wm5Var = xm5Var.g;
                        if (wm5Var != null) {
                            wm5Var.a();
                        }
                        xm5Var.d = false;
                        break;
                    default:
                        xm5Var.c(true);
                        break;
                }
            }
        };
    }

    public final void a(double d) {
        if (d > 1.5d) {
            boolean z = this.d;
            vm5 vm5Var = this.l;
            if (z) {
                cm.r(vm5Var);
            }
            if (!this.e) {
                this.e = true;
                wm5 wm5Var = this.g;
                if (wm5Var != null) {
                    wm5Var.a();
                }
            }
            cm.g3(vm5Var, 500L);
            this.d = true;
        }
    }

    public final void b() {
        this.g = null;
        this.e = false;
        cm.r(this.l);
        cm.r(this.j);
        cm.r(this.m);
        this.a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
    }

    public final void c(boolean z) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        bi9 bi9Var;
        int i;
        boolean L;
        if (this.c == null || (groupCallParticipant = this.h) == null || (bi9Var = this.a) == null) {
            return;
        }
        boolean z2 = groupCallParticipant.muted_by_you && !groupCallParticipant.self;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        TLRPC.GroupCallParticipant groupCallParticipant2 = this.h;
        boolean z3 = elapsedRealtime - groupCallParticipant2.lastVoiceUpdateTime < 500 ? groupCallParticipant2.hasVoiceDelayed : groupCallParticipant2.hasVoice;
        boolean z4 = !groupCallParticipant2.self ? (!groupCallParticipant2.muted || (this.e && z3)) && !z2 : VoIPService.getSharedInstance() == null || !VoIPService.getSharedInstance().isMicMute() || (this.e && z3);
        TLRPC.GroupCallParticipant groupCallParticipant3 = this.h;
        boolean z5 = (((!groupCallParticipant3.muted || this.e) && !z2) || groupCallParticipant3.can_self_unmute || groupCallParticipant3.raise_hand_rating == 0) ? false : true;
        if (z5) {
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            long j = this.h.lastRaiseHandDate;
            long j2 = elapsedRealtime2 - j;
            if (j != 0 && j2 <= 5000) {
                cm.g3(this.m, 5000 - j2);
            }
            L = bi9Var.L(136);
        } else {
            this.c.setAnimation(bi9Var);
            bi9Var.O(0, null);
            if (!z4) {
                i = 69;
            } else if (this.f) {
                L = bi9Var.L(36);
            } else {
                i = 99;
            }
            L = bi9Var.L(i);
        }
        if (!z) {
            bi9Var.J(bi9Var.f - 1, false, true);
            this.c.invalidate();
        } else if (L) {
            if (z5) {
                bi9Var.I(99);
                bi9Var.L(136);
            } else if (z4 && this.f && !z5) {
                bi9Var.I(0);
                bi9Var.L(36);
            } else if (z4) {
                bi9Var.I(69);
                bi9Var.L(99);
            } else {
                bi9Var.I(36);
                bi9Var.L(69);
            }
            this.c.d();
            this.c.invalidate();
        }
        this.c.setAnimation(bi9Var);
        this.f = z5;
        if (this.k != z2) {
            this.k = z2;
            wm5 wm5Var = this.g;
            if (wm5Var != null) {
                wm5Var.a();
            }
        }
    }
}
