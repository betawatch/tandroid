// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class vse extends oi0 implements Handler.Callback {
    public final bj5 N;
    public final ia3 O;
    public x43 P;
    public final w6b Q;
    public boolean R;
    public byte S;
    public lhb T;
    public qhb U;
    public rhb V;
    public rhb W;
    public int X;
    public final Handler Y;
    public final y74 Z;
    public final oj3 a0;
    public boolean b0;
    public boolean c0;
    public qq4 d0;
    public long e0;
    public long f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vse(y74 y74Var, Looper looper) {
        super(3);
        Handler handler;
        w6b w6bVar = nhb.D;
        this.Z = y74Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = pjf.a;
            handler = new Handler(looper, this);
        }
        this.Y = handler;
        this.Q = w6bVar;
        this.N = new bj5((byte) 17);
        this.O = new ia3(1, 0);
        this.a0 = new oj3((byte) 11, false);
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
        r10 = new y43(r11, r5.getLong("d"), k41.b(new v41((byte) 1), r6));
        r0.clear();
        r9 = r22.P.g(r10, r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0075, code lost:
    
        if (r13 >= (r5 - 1000000)) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0063, code lost:
    
        if (r8 == (-3)) goto L26;
     */
    @Override // oi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(long j, long j2) {
        boolean z;
        boolean z2;
        long j3;
        ia3 ia3Var;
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
        qq4 qq4Var = this.d0;
        qq4Var.getClass();
        boolean equals = Objects.equals(qq4Var.t, "application/x-media3-cues");
        Handler handler = this.Y;
        int i = 5;
        boolean z3 = false;
        oj3 oj3Var = this.a0;
        if (equals) {
            this.P.getClass();
            if (!this.b0 && ((A = A(oj3Var, (ia3Var = this.O), 5)) != -3 || ia3Var.isEndOfStream())) {
                if (A == -4) {
                    if (!ia3Var.isEndOfStream()) {
                    }
                    long j5 = this.L;
                    long j6 = j - this.w;
                    if (j5 != -9223372036854775807L) {
                    }
                }
            }
            long e = this.P.e(this.e0);
            if (e == Long.MIN_VALUE && this.b0 && !z3) {
                this.c0 = true;
            }
            if (e != Long.MIN_VALUE && e <= j) {
                z3 = true;
            }
            if (z3) {
                vr5 m = this.P.m(j);
                long o = this.P.o(j);
                w43 w43Var = new w43(N(o), m);
                if (handler != null) {
                    handler.obtainMessage(1, w43Var).sendToTarget();
                } else {
                    P(w43Var);
                }
                this.P.x(o);
            }
            this.e0 = j;
            return;
        }
        K();
        this.e0 = j;
        if (this.W == null) {
            lhb lhbVar = this.T;
            lhbVar.getClass();
            lhbVar.b(j);
            try {
                lhb lhbVar2 = this.T;
                lhbVar2.getClass();
                this.W = (rhb) lhbVar2.c();
            } catch (mhb e2) {
                log.e("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.d0, e2);
                L();
                Q();
                lhb lhbVar3 = this.T;
                lhbVar3.getClass();
                lhbVar3.release();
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
            rhb rhbVar = this.W;
            if (rhbVar != null) {
                if (rhbVar.isEndOfStream()) {
                    if (!z && M() == Long.MAX_VALUE) {
                        if (this.S == 2) {
                            Q();
                            lhb lhbVar4 = this.T;
                            lhbVar4.getClass();
                            lhbVar4.release();
                            this.T = null;
                            this.S = (byte) 0;
                            O();
                        } else {
                            Q();
                            this.c0 = true;
                        }
                    }
                } else if (rhbVar.timeUs <= j) {
                    rhb rhbVar2 = this.V;
                    if (rhbVar2 != null) {
                        rhbVar2.release();
                    }
                    this.X = rhbVar.e(j);
                    this.V = rhbVar;
                    this.W = null;
                    z = true;
                }
            }
            if (z) {
                this.V.getClass();
                int e3 = this.V.e(j);
                if (e3 == 0 || this.V.y0() == 0) {
                    j3 = this.V.timeUs;
                } else {
                    rhb rhbVar3 = this.V;
                    j3 = e3 == -1 ? rhbVar3.F(rhbVar3.y0() - 1) : rhbVar3.F(e3 - 1);
                }
                w43 w43Var2 = new w43(N(j3), this.V.Z(j));
                if (handler != null) {
                    handler.obtainMessage(1, w43Var2).sendToTarget();
                } else {
                    P(w43Var2);
                }
            }
            if (this.S != 2) {
                while (!this.b0) {
                    try {
                        qhb qhbVar = this.U;
                        if (qhbVar == null) {
                            lhb lhbVar5 = this.T;
                            lhbVar5.getClass();
                            qhbVar = (qhb) lhbVar5.d();
                            if (qhbVar == null) {
                                return;
                            } else {
                                this.U = qhbVar;
                            }
                        }
                        if (this.S == 1) {
                            qhbVar.setFlags(4);
                            lhb lhbVar6 = this.T;
                            lhbVar6.getClass();
                            lhbVar6.e(qhbVar);
                            this.U = null;
                            this.S = (byte) 2;
                            return;
                        }
                        int A2 = A(oj3Var, qhbVar, i);
                        if (A2 == -3 && !qhbVar.isEndOfStream()) {
                            return;
                        }
                        if (A2 == -4) {
                            if (!qhbVar.isEndOfStream()) {
                                if (j < qhbVar.e - 1000000) {
                                    return;
                                }
                            }
                            long j7 = this.L;
                            long j8 = j - this.w;
                            if (j7 == -9223372036854775807L || j8 < j7 - 1000000) {
                                return;
                            }
                        }
                        int A3 = A(oj3Var, qhbVar, 0);
                        if (A3 == -4) {
                            if (qhbVar.isEndOfStream()) {
                                this.b0 = true;
                                this.R = false;
                                z2 = false;
                            } else {
                                qq4 qq4Var2 = (qq4) oj3Var.c;
                                if (qq4Var2 == null) {
                                    return;
                                }
                                qhbVar.r = qq4Var2.y;
                                qhbVar.c();
                                z2 = this.R & (!qhbVar.isKeyFrame());
                                this.R = z2;
                            }
                            if (!z2) {
                                lhb lhbVar7 = this.T;
                                lhbVar7.getClass();
                                lhbVar7.e(qhbVar);
                                this.U = null;
                            }
                        } else if (A3 == -3) {
                            return;
                        }
                        i = 5;
                    } catch (mhb e4) {
                        log.e("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.d0, e4);
                        L();
                        Q();
                        lhb lhbVar8 = this.T;
                        lhbVar8.getClass();
                        lhbVar8.release();
                        this.T = null;
                        this.S = (byte) 0;
                        O();
                        return;
                    }
                }
            }
        }
    }

    @Override // oi0
    public final int G(qq4 qq4Var) {
        boolean equals = Objects.equals(qq4Var.t, "application/x-media3-cues");
        String str = qq4Var.t;
        if (!equals) {
            w6b w6bVar = this.Q;
            w6bVar.getClass();
            if (!((jri) w6bVar.b).l(qq4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                return rj7.l(str) ? dd8.b(1, 0, 0, 0) : dd8.b(0, 0, 0, 0);
            }
        }
        return dd8.b(qq4Var.X == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void K() {
        boolean z = Objects.equals(this.d0.t, "application/cea-608") || Objects.equals(this.d0.t, "application/x-mp4-cea-608") || Objects.equals(this.d0.t, "application/cea-708");
        String str = this.d0.t;
        if (z) {
            return;
        }
        une.b(pai.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        mp4 mp4Var = vr5.b;
        w43 w43Var = new w43(N(this.e0), wd9.e);
        Handler handler = this.Y;
        if (handler != null) {
            handler.obtainMessage(1, w43Var).sendToTarget();
        } else {
            P(w43Var);
        }
    }

    public final long M() {
        if (this.X == -1) {
            return Long.MAX_VALUE;
        }
        this.V.getClass();
        if (this.X >= this.V.y0()) {
            return Long.MAX_VALUE;
        }
        return this.V.F(this.X);
    }

    public final long N(long j) {
        a7i.q(j != -9223372036854775807L);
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
        lhb yf3Var;
        char c = 1;
        this.R = true;
        qq4 qq4Var = this.d0;
        qq4Var.getClass();
        jri jriVar = (jri) this.Q.b;
        String str = qq4Var.t;
        int i = qq4Var.T;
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
                    yf3Var = new xe1(str, i);
                    break;
                case 2:
                    yf3Var = new bf1(i, qq4Var.w);
                    break;
            }
            this.T = yf3Var;
            yf3Var.a(this.x);
        }
        if (!jriVar.l(qq4Var)) {
            qf6.j(c50.i("Attempted to create decoder for unsupported MIME type: ", str));
            return;
        }
        uhb v = jriVar.v(qq4Var);
        yf3Var = new yf3(v.getClass().getSimpleName().concat("Decoder"), v);
        this.T = yf3Var;
        yf3Var.a(this.x);
    }

    public final void P(w43 w43Var) {
        wd9 wd9Var = w43Var.a;
        y74 y74Var = this.Z;
        y74Var.a.m.e(27, new et3(wd9Var, (byte) 16));
        e84 e84Var = y74Var.a;
        e84Var.e0 = w43Var;
        e84Var.m.e(27, new et3(w43Var, (byte) 13));
    }

    public final void Q() {
        this.U = null;
        this.X = -1;
        rhb rhbVar = this.V;
        if (rhbVar != null) {
            rhbVar.release();
            this.V = null;
        }
        rhb rhbVar2 = this.W;
        if (rhbVar2 != null) {
            rhbVar2.release();
            this.W = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((w43) message.obj);
            return true;
        }
        une.a();
        return false;
    }

    @Override // oi0
    public final String i() {
        return "TextRenderer";
    }

    @Override // oi0
    public final boolean l() {
        return this.c0;
    }

    @Override // oi0
    public final boolean m() {
        qq4 qq4Var = this.d0;
        if (qq4Var != null) {
            if (Objects.equals(qq4Var.t, "application/x-media3-cues")) {
                x43 x43Var = this.P;
                x43Var.getClass();
                if (x43Var.e(this.e0) == Long.MIN_VALUE) {
                    try {
                        ax9 ax9Var = this.r;
                        ax9Var.getClass();
                        ax9Var.c();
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
                    rhb rhbVar = this.V;
                    long j = this.e0;
                    if (rhbVar == null || rhbVar.y0() <= 0 || rhbVar.F(rhbVar.y0() - 1) <= j) {
                        rhb rhbVar2 = this.W;
                        long j2 = this.e0;
                        if ((rhbVar2 == null || rhbVar2.y0() <= 0 || rhbVar2.F(rhbVar2.y0() - 1) <= j2) && this.U != null) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // oi0
    public final void o() {
        this.d0 = null;
        this.f0 = -9223372036854775807L;
        L();
        this.e0 = -9223372036854775807L;
        if (this.T != null) {
            Q();
            lhb lhbVar = this.T;
            lhbVar.getClass();
            lhbVar.release();
            this.T = null;
            this.S = (byte) 0;
        }
    }

    @Override // oi0
    public final void r(long j, boolean z, boolean z2) {
        this.e0 = j;
        x43 x43Var = this.P;
        if (x43Var != null) {
            x43Var.clear();
        }
        L();
        this.b0 = false;
        this.c0 = false;
        this.f0 = -9223372036854775807L;
        qq4 qq4Var = this.d0;
        if (qq4Var == null || Objects.equals(qq4Var.t, "application/x-media3-cues")) {
            return;
        }
        if (this.S == 0) {
            Q();
            lhb lhbVar = this.T;
            lhbVar.getClass();
            lhbVar.flush();
            lhbVar.a(this.x);
            return;
        }
        Q();
        lhb lhbVar2 = this.T;
        lhbVar2.getClass();
        lhbVar2.release();
        this.T = null;
        this.S = (byte) 0;
        O();
    }

    @Override // oi0
    public final void y(qq4[] qq4VarArr, long j, long j2, k37 k37Var) {
        qq4 qq4Var = qq4VarArr[0];
        this.d0 = qq4Var;
        if (Objects.equals(qq4Var.t, "application/x-media3-cues")) {
            this.P = this.d0.U == 1 ? new o67() : new m59((byte) 3);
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
