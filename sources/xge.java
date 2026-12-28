// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class xge extends ui0 implements Handler.Callback {
    public final dm5 N;
    public final wb3 O;
    public l63 P;
    public final x6b Q;
    public boolean R;
    public byte S;
    public omb T;
    public tmb U;
    public umb V;
    public umb W;
    public int X;
    public final Handler Y;
    public final y94 Z;
    public final dy3 a0;
    public boolean b0;
    public boolean c0;
    public dt4 d0;
    public long e0;
    public long f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xge(y94 y94Var, Looper looper) {
        super(3);
        Handler handler;
        x6b x6bVar = qmb.D;
        this.Z = y94Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = t7f.a;
            handler = new Handler(looper, this);
        }
        this.Y = handler;
        this.Q = x6bVar;
        this.N = new dm5((byte) 17);
        this.O = new wb3(1, 0);
        this.a0 = new dy3((byte) 9, false);
        this.f0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:159:0x0282, code lost:
    
        if (r7 == (-3)) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005f, code lost:
    
        if (r23 < (r0.e - 1000000)) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007b, code lost:
    
        if (A(r11, r0, 0) != (-4)) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0081, code lost:
    
        if (r0.isEndOfStream() == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0083, code lost:
    
        r22.b0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0086, code lost:
    
        r0.c();
        r5 = r0.c;
        r5.getClass();
        r11 = r0.e;
        r6 = r5.array();
        r8 = r5.arrayOffset();
        r5 = r5.limit();
        r22.N.getClass();
        r10 = android.os.Parcel.obtain();
        r10.unmarshall(r6, r8, r5);
        r10.setDataPosition(0);
        r5 = r10.readBundle(android.os.Bundle.class.getClassLoader());
        r10.recycle();
        r6 = r5.getParcelableArrayList("c");
        r6.getClass();
        r10 = new m63(r11, r5.getLong("d"), v41.b(new g51((byte) 1), r6));
        r0.clear();
        r9 = r22.P.j(r10, r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0075, code lost:
    
        if (r13 >= (r5 - 1000000)) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0063, code lost:
    
        if (r8 == (-3)) goto L26;
     */
    @Override // ui0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(long j, long j2) {
        boolean z;
        boolean z2;
        long j3;
        wb3 wb3Var;
        int A;
        if (this.H) {
            long j4 = this.f0;
            if (j4 != -9223372036854775807L && j >= j4) {
                Q();
                this.c0 = true;
            }
        }
        if (this.c0) {
            return;
        }
        dt4 dt4Var = this.d0;
        dt4Var.getClass();
        boolean equals = Objects.equals(dt4Var.t, "application/x-media3-cues");
        Handler handler = this.Y;
        int i = 5;
        boolean z3 = false;
        dy3 dy3Var = this.a0;
        if (equals) {
            this.P.getClass();
            if (!this.b0 && ((A = A(dy3Var, (wb3Var = this.O), 5)) != -3 || wb3Var.isEndOfStream())) {
                if (A == -4) {
                    if (!wb3Var.isEndOfStream()) {
                    }
                    long j5 = this.L;
                    long j6 = j - this.w;
                    if (j5 != -9223372036854775807L) {
                    }
                }
            }
            long f = this.P.f(this.e0);
            if (f == Long.MIN_VALUE && this.b0 && !z3) {
                this.c0 = true;
            }
            if (f != Long.MIN_VALUE && f <= j) {
                z3 = true;
            }
            if (z3) {
                dv5 C = this.P.C(j);
                long W = this.P.W(j);
                k63 k63Var = new k63(N(W), C);
                if (handler != null) {
                    handler.obtainMessage(1, k63Var).sendToTarget();
                } else {
                    P(k63Var);
                }
                this.P.n0(W);
            }
            this.e0 = j;
            return;
        }
        K();
        this.e0 = j;
        if (this.W == null) {
            omb ombVar = this.T;
            ombVar.getClass();
            ombVar.b(j);
            try {
                omb ombVar2 = this.T;
                ombVar2.getClass();
                this.W = (umb) ombVar2.c();
            } catch (pmb e) {
                cdg.e("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.d0, e);
                L();
                Q();
                omb ombVar3 = this.T;
                ombVar3.getClass();
                ombVar3.release();
                this.T = null;
                this.S = (byte) 0;
                O();
                return;
            }
        }
        if (this.n == 2) {
            if (this.V != null) {
                long M = M();
                z = false;
                while (M <= j) {
                    this.X++;
                    M = M();
                    z = true;
                }
            } else {
                z = false;
            }
            umb umbVar = this.W;
            if (umbVar != null) {
                if (umbVar.isEndOfStream()) {
                    if (!z && M() == Long.MAX_VALUE) {
                        if (this.S == 2) {
                            Q();
                            omb ombVar4 = this.T;
                            ombVar4.getClass();
                            ombVar4.release();
                            this.T = null;
                            this.S = (byte) 0;
                            O();
                        } else {
                            Q();
                            this.c0 = true;
                        }
                    }
                } else if (umbVar.timeUs <= j) {
                    umb umbVar2 = this.V;
                    if (umbVar2 != null) {
                        umbVar2.release();
                    }
                    this.X = umbVar.g(j);
                    this.V = umbVar;
                    this.W = null;
                    z = true;
                }
            }
            if (z) {
                this.V.getClass();
                int g = this.V.g(j);
                if (g == 0 || this.V.n0() == 0) {
                    j3 = this.V.timeUs;
                } else {
                    umb umbVar3 = this.V;
                    j3 = g == -1 ? umbVar3.G(umbVar3.n0() - 1) : umbVar3.G(g - 1);
                }
                k63 k63Var2 = new k63(N(j3), this.V.S(j));
                if (handler != null) {
                    handler.obtainMessage(1, k63Var2).sendToTarget();
                } else {
                    P(k63Var2);
                }
            }
            if (this.S != 2) {
                while (!this.b0) {
                    try {
                        tmb tmbVar = this.U;
                        if (tmbVar == null) {
                            omb ombVar5 = this.T;
                            ombVar5.getClass();
                            tmbVar = (tmb) ombVar5.d();
                            if (tmbVar == null) {
                                return;
                            } else {
                                this.U = tmbVar;
                            }
                        }
                        if (this.S == 1) {
                            tmbVar.setFlags(4);
                            omb ombVar6 = this.T;
                            ombVar6.getClass();
                            ombVar6.e(tmbVar);
                            this.U = null;
                            this.S = (byte) 2;
                            return;
                        }
                        int A2 = A(dy3Var, tmbVar, i);
                        if (A2 == -3 && !tmbVar.isEndOfStream()) {
                            return;
                        }
                        if (A2 == -4) {
                            if (!tmbVar.isEndOfStream()) {
                                if (j < tmbVar.e - 1000000) {
                                    return;
                                }
                            }
                            long j7 = this.L;
                            long j8 = j - this.w;
                            if (j7 == -9223372036854775807L || j8 < j7 - 1000000) {
                                return;
                            }
                        }
                        int A3 = A(dy3Var, tmbVar, 0);
                        if (A3 == -4) {
                            if (tmbVar.isEndOfStream()) {
                                this.b0 = true;
                                this.R = false;
                                z2 = false;
                            } else {
                                dt4 dt4Var2 = (dt4) dy3Var.c;
                                if (dt4Var2 == null) {
                                    return;
                                }
                                tmbVar.r = dt4Var2.y;
                                tmbVar.c();
                                z2 = this.R & (!tmbVar.isKeyFrame());
                                this.R = z2;
                            }
                            if (!z2) {
                                omb ombVar7 = this.T;
                                ombVar7.getClass();
                                ombVar7.e(tmbVar);
                                this.U = null;
                            }
                        } else if (A3 == -3) {
                            return;
                        }
                        i = 5;
                    } catch (pmb e2) {
                        cdg.e("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.d0, e2);
                        L();
                        Q();
                        omb ombVar8 = this.T;
                        ombVar8.getClass();
                        ombVar8.release();
                        this.T = null;
                        this.S = (byte) 0;
                        O();
                        return;
                    }
                }
            }
        }
    }

    @Override // ui0
    public final int G(dt4 dt4Var) {
        boolean equals = Objects.equals(dt4Var.t, "application/x-media3-cues");
        String str = dt4Var.t;
        if (!equals) {
            x6b x6bVar = this.Q;
            x6bVar.getClass();
            if (!((egi) x6bVar.b).h(dt4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                return sm7.l(str) ? g59.b(1, 0, 0, 0) : g59.b(0, 0, 0, 0);
            }
        }
        return g59.b(dt4Var.X == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void K() {
        boolean z = Objects.equals(this.d0.t, "application/cea-608") || Objects.equals(this.d0.t, "application/x-mp4-cea-608") || Objects.equals(this.d0.t, "application/cea-708");
        String str = this.d0.t;
        if (z) {
            return;
        }
        vce.b(yxh.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        xr4 xr4Var = dv5.b;
        k63 k63Var = new k63(N(this.e0), oh9.e);
        Handler handler = this.Y;
        if (handler != null) {
            handler.obtainMessage(1, k63Var).sendToTarget();
        } else {
            P(k63Var);
        }
    }

    public final long M() {
        if (this.X == -1) {
            return Long.MAX_VALUE;
        }
        this.V.getClass();
        if (this.X >= this.V.n0()) {
            return Long.MAX_VALUE;
        }
        return this.V.G(this.X);
    }

    public final long N(long j) {
        evh.q(j != -9223372036854775807L);
        return j - this.w;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        if (r3.equals("application/cea-608") == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O() {
        omb oh3Var;
        char c = 1;
        this.R = true;
        dt4 dt4Var = this.d0;
        dt4Var.getClass();
        egi egiVar = (egi) this.Q.b;
        String str = dt4Var.t;
        int i = dt4Var.T;
        if (str != null) {
            switch (str.hashCode()) {
                case 930165504:
                    if (str.equals("application/x-mp4-cea-608")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 1566015601:
                    break;
                case 1566016562:
                    if (str.equals("application/cea-708")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                case 1:
                    oh3Var = new lf1(str, i);
                    break;
                case 2:
                    oh3Var = new pf1(i, dt4Var.w);
                    break;
            }
            this.T = oh3Var;
            oh3Var.a(this.x);
        }
        if (!egiVar.h(dt4Var)) {
            ji6.l(h50.i("Attempted to create decoder for unsupported MIME type: ", str));
            return;
        }
        xmb m = egiVar.m(dt4Var);
        oh3Var = new oh3(m.getClass().getSimpleName().concat("Decoder"), m);
        this.T = oh3Var;
        oh3Var.a(this.x);
    }

    public final void P(k63 k63Var) {
        oh9 oh9Var = k63Var.a;
        y94 y94Var = this.Z;
        y94Var.a.m.e(27, new tu3(oh9Var, (byte) 16));
        ea4 ea4Var = y94Var.a;
        ea4Var.e0 = k63Var;
        ea4Var.m.e(27, new tu3(k63Var, (byte) 13));
    }

    public final void Q() {
        this.U = null;
        this.X = -1;
        umb umbVar = this.V;
        if (umbVar != null) {
            umbVar.release();
            this.V = null;
        }
        umb umbVar2 = this.W;
        if (umbVar2 != null) {
            umbVar2.release();
            this.W = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((k63) message.obj);
            return true;
        }
        vce.a();
        return false;
    }

    @Override // ui0
    public final String i() {
        return "TextRenderer";
    }

    @Override // ui0
    public final boolean l() {
        return this.c0;
    }

    @Override // ui0
    public final boolean m() {
        dt4 dt4Var = this.d0;
        if (dt4Var != null) {
            if (Objects.equals(dt4Var.t, "application/x-media3-cues")) {
                l63 l63Var = this.P;
                l63Var.getClass();
                if (l63Var.f(this.e0) == Long.MIN_VALUE) {
                    try {
                        f1a f1aVar = this.r;
                        f1aVar.getClass();
                        f1aVar.e();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else {
                if (this.c0) {
                    return false;
                }
                if (this.b0) {
                    umb umbVar = this.V;
                    long j = this.e0;
                    if (umbVar == null || umbVar.n0() <= 0 || umbVar.G(umbVar.n0() - 1) <= j) {
                        umb umbVar2 = this.W;
                        long j2 = this.e0;
                        if ((umbVar2 == null || umbVar2.n0() <= 0 || umbVar2.G(umbVar2.n0() - 1) <= j2) && this.U != null) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // ui0
    public final void p() {
        this.d0 = null;
        this.f0 = -9223372036854775807L;
        L();
        this.e0 = -9223372036854775807L;
        if (this.T != null) {
            Q();
            omb ombVar = this.T;
            ombVar.getClass();
            ombVar.release();
            this.T = null;
            this.S = (byte) 0;
        }
    }

    @Override // ui0
    public final void r(long j, boolean z, boolean z2) {
        this.e0 = j;
        l63 l63Var = this.P;
        if (l63Var != null) {
            l63Var.clear();
        }
        L();
        this.b0 = false;
        this.c0 = false;
        this.f0 = -9223372036854775807L;
        dt4 dt4Var = this.d0;
        if (dt4Var == null || Objects.equals(dt4Var.t, "application/x-media3-cues")) {
            return;
        }
        if (this.S == 0) {
            Q();
            omb ombVar = this.T;
            ombVar.getClass();
            ombVar.flush();
            ombVar.a(this.x);
            return;
        }
        Q();
        omb ombVar2 = this.T;
        ombVar2.getClass();
        ombVar2.release();
        this.T = null;
        this.S = (byte) 0;
        O();
    }

    @Override // ui0
    public final void y(dt4[] dt4VarArr, long j, long j2, a67 a67Var) {
        dt4 dt4Var = dt4VarArr[0];
        this.d0 = dt4Var;
        if (Objects.equals(dt4Var.t, "application/x-media3-cues")) {
            this.P = this.d0.U == 1 ? new i97() : new q19();
            return;
        }
        K();
        if (this.T != null) {
            this.S = (byte) 1;
        } else {
            O();
        }
    }
}
