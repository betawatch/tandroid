// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class zqb extends fh0 implements Handler.Callback {
    public final q9f K;
    public final ya3 L;
    public u53 M;
    public final ic9 N;
    public boolean O;
    public byte P;
    public ljb Q;
    public qjb R;
    public rjb S;
    public rjb T;
    public int U;
    public final Handler V;
    public final u74 W;
    public final jl4 X;
    public boolean Y;
    public boolean Z;
    public kq4 a0;
    public long b0;
    public long c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zqb(u74 u74Var, Looper looper) {
        super(3);
        Handler handler;
        ic9 ic9Var = njb.A;
        byte b = 3;
        this.W = u74Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = jhc.a;
            handler = new Handler(looper, this);
        }
        this.V = handler;
        this.N = ic9Var;
        this.K = new q9f((byte) 16);
        this.L = new ya3(1, 0);
        this.X = new jl4(b, false);
        this.c0 = -9223372036854775807L;
        this.b0 = -9223372036854775807L;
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
    
        r22.Y = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0086, code lost:
    
        r0.c();
        r5 = r0.c;
        r5.getClass();
        r11 = r0.e;
        r6 = r5.array();
        r8 = r5.arrayOffset();
        r5 = r5.limit();
        r22.K.getClass();
        r10 = android.os.Parcel.obtain();
        r10.unmarshall(r6, r8, r5);
        r10.setDataPosition(0);
        r5 = r10.readBundle(android.os.Bundle.class.getClassLoader());
        r10.recycle();
        r6 = r5.getParcelableArrayList("c");
        r6.getClass();
        r10 = new v53(r11, r5.getLong("d"), q31.b(new b41((byte) 1), r6));
        r0.clear();
        r9 = r22.M.b(r10, r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0075, code lost:
    
        if (r13 >= (r5 - 1000000)) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0063, code lost:
    
        if (r8 == (-3)) goto L26;
     */
    @Override // fh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(long j, long j2) {
        boolean z;
        boolean z2;
        long j3;
        ya3 ya3Var;
        int A;
        if (this.E) {
            long j4 = this.c0;
            if (j4 != -9223372036854775807L && j >= j4) {
                Q();
                this.Z = true;
            }
        }
        if (this.Z) {
            return;
        }
        kq4 kq4Var = this.a0;
        kq4Var.getClass();
        boolean equals = Objects.equals(kq4Var.t, "application/x-media3-cues");
        Handler handler = this.V;
        int i = 5;
        boolean z3 = false;
        jl4 jl4Var = this.X;
        if (equals) {
            this.M.getClass();
            if (!this.Y && ((A = A(jl4Var, (ya3Var = this.L), 5)) != -3 || ya3Var.isEndOfStream())) {
                if (A == -4) {
                    if (!ya3Var.isEndOfStream()) {
                    }
                    long j5 = this.I;
                    long j6 = j - this.w;
                    if (j5 != -9223372036854775807L) {
                    }
                }
            }
            long a = this.M.a(this.b0);
            if (a == Long.MIN_VALUE && this.Y && !z3) {
                this.Z = true;
            }
            if (a != Long.MIN_VALUE && a <= j) {
                z3 = true;
            }
            if (z3) {
                pr5 c = this.M.c(j);
                long d = this.M.d(j);
                t53 t53Var = new t53(N(d), c);
                if (handler != null) {
                    handler.obtainMessage(1, t53Var).sendToTarget();
                } else {
                    P(t53Var);
                }
                this.M.e(d);
            }
            this.b0 = j;
            return;
        }
        K();
        this.b0 = j;
        if (this.T == null) {
            ljb ljbVar = this.Q;
            ljbVar.getClass();
            ljbVar.b(j);
            try {
                ljb ljbVar2 = this.Q;
                ljbVar2.getClass();
                this.T = (rjb) ljbVar2.c();
            } catch (mjb e) {
                ald.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.a0, e);
                L();
                Q();
                ljb ljbVar3 = this.Q;
                ljbVar3.getClass();
                ljbVar3.release();
                this.Q = null;
                this.P = (byte) 0;
                O();
                return;
            }
        }
        if (this.n == 2) {
            if (this.S != null) {
                long M = M();
                z = false;
                while (M <= j) {
                    this.U++;
                    M = M();
                    z = true;
                }
            } else {
                z = false;
            }
            rjb rjbVar = this.T;
            if (rjbVar != null) {
                if (rjbVar.isEndOfStream()) {
                    if (!z && M() == Long.MAX_VALUE) {
                        if (this.P == 2) {
                            Q();
                            ljb ljbVar4 = this.Q;
                            ljbVar4.getClass();
                            ljbVar4.release();
                            this.Q = null;
                            this.P = (byte) 0;
                            O();
                        } else {
                            Q();
                            this.Z = true;
                        }
                    }
                } else if (rjbVar.timeUs <= j) {
                    rjb rjbVar2 = this.S;
                    if (rjbVar2 != null) {
                        rjbVar2.release();
                    }
                    this.U = rjbVar.h(j);
                    this.S = rjbVar;
                    this.T = null;
                    z = true;
                }
            }
            if (z) {
                this.S.getClass();
                int h = this.S.h(j);
                if (h == 0 || this.S.y() == 0) {
                    j3 = this.S.timeUs;
                } else {
                    rjb rjbVar3 = this.S;
                    j3 = h == -1 ? rjbVar3.u(rjbVar3.y() - 1) : rjbVar3.u(h - 1);
                }
                t53 t53Var2 = new t53(N(j3), this.S.w(j));
                if (handler != null) {
                    handler.obtainMessage(1, t53Var2).sendToTarget();
                } else {
                    P(t53Var2);
                }
            }
            if (this.P != 2) {
                while (!this.Y) {
                    try {
                        qjb qjbVar = this.R;
                        if (qjbVar == null) {
                            ljb ljbVar5 = this.Q;
                            ljbVar5.getClass();
                            qjbVar = (qjb) ljbVar5.d();
                            if (qjbVar == null) {
                                return;
                            } else {
                                this.R = qjbVar;
                            }
                        }
                        if (this.P == 1) {
                            qjbVar.setFlags(4);
                            ljb ljbVar6 = this.Q;
                            ljbVar6.getClass();
                            ljbVar6.e(qjbVar);
                            this.R = null;
                            this.P = (byte) 2;
                            return;
                        }
                        int A2 = A(jl4Var, qjbVar, i);
                        if (A2 == -3 && !qjbVar.isEndOfStream()) {
                            return;
                        }
                        if (A2 == -4) {
                            if (!qjbVar.isEndOfStream()) {
                                if (j < qjbVar.e - 1000000) {
                                    return;
                                }
                            }
                            long j7 = this.I;
                            long j8 = j - this.w;
                            if (j7 == -9223372036854775807L || j8 < j7 - 1000000) {
                                return;
                            }
                        }
                        int A3 = A(jl4Var, qjbVar, 0);
                        if (A3 == -4) {
                            if (qjbVar.isEndOfStream()) {
                                this.Y = true;
                                this.O = false;
                                z2 = false;
                            } else {
                                kq4 kq4Var2 = (kq4) jl4Var.c;
                                if (kq4Var2 == null) {
                                    return;
                                }
                                qjbVar.r = kq4Var2.y;
                                qjbVar.c();
                                z2 = this.O & (!qjbVar.isKeyFrame());
                                this.O = z2;
                            }
                            if (!z2) {
                                ljb ljbVar7 = this.Q;
                                ljbVar7.getClass();
                                ljbVar7.e(qjbVar);
                                this.R = null;
                            }
                        } else if (A3 == -3) {
                            return;
                        }
                        i = 5;
                    } catch (mjb e2) {
                        ald.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.a0, e2);
                        L();
                        Q();
                        ljb ljbVar8 = this.Q;
                        ljbVar8.getClass();
                        ljbVar8.release();
                        this.Q = null;
                        this.P = (byte) 0;
                        O();
                        return;
                    }
                }
            }
        }
    }

    @Override // fh0
    public final int G(kq4 kq4Var) {
        boolean equals = Objects.equals(kq4Var.t, "application/x-media3-cues");
        String str = kq4Var.t;
        if (!equals) {
            ic9 ic9Var = this.N;
            ic9Var.getClass();
            if (!((lof) ic9Var.b).i(kq4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                return pj7.l(str) ? sw6.a(1, 0, 0, 0) : sw6.a(0, 0, 0, 0);
            }
        }
        return sw6.a(kq4Var.X == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void K() {
        boolean z = Objects.equals(this.a0.t, "application/cea-608") || Objects.equals(this.a0.t, "application/x-mp4-cea-608") || Objects.equals(this.a0.t, "application/cea-708");
        String str = this.a0.t;
        if (z) {
            return;
        }
        qmb.g(b5f.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        nr5 nr5Var = pr5.b;
        t53 t53Var = new t53(N(this.b0), ce9.e);
        Handler handler = this.V;
        if (handler != null) {
            handler.obtainMessage(1, t53Var).sendToTarget();
        } else {
            P(t53Var);
        }
    }

    public final long M() {
        if (this.U == -1) {
            return Long.MAX_VALUE;
        }
        this.S.getClass();
        if (this.U >= this.S.y()) {
            return Long.MAX_VALUE;
        }
        return this.S.u(this.U);
    }

    public final long N(long j) {
        x1f.p(j != -9223372036854775807L);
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
        ljb kf3Var;
        char c = 1;
        this.O = true;
        kq4 kq4Var = this.a0;
        kq4Var.getClass();
        lof lofVar = (lof) this.N.b;
        String str = kq4Var.t;
        int i = kq4Var.T;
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
                    kf3Var = new ke1(str, i);
                    break;
                case 2:
                    kf3Var = new oe1(i, kq4Var.w);
                    break;
            }
            this.Q = kf3Var;
            kf3Var.a(this.x);
        }
        if (!lofVar.i(kq4Var)) {
            ue6.j(m00.i("Attempted to create decoder for unsupported MIME type: ", str));
            return;
        }
        ujb v = lofVar.v(kq4Var);
        kf3Var = new kf3(v.getClass().getSimpleName().concat("Decoder"), v);
        this.Q = kf3Var;
        kf3Var.a(this.x);
    }

    public final void P(t53 t53Var) {
        ce9 ce9Var = t53Var.a;
        u74 u74Var = this.W;
        u74Var.a.m.e(27, new pv3(ce9Var, (byte) 14));
        z74 z74Var = u74Var.a;
        z74Var.e0 = t53Var;
        z74Var.m.e(27, new pv3(t53Var, (byte) 11));
    }

    public final void Q() {
        this.R = null;
        this.U = -1;
        rjb rjbVar = this.S;
        if (rjbVar != null) {
            rjbVar.release();
            this.S = null;
        }
        rjb rjbVar2 = this.T;
        if (rjbVar2 != null) {
            rjbVar2.release();
            this.T = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((t53) message.obj);
            return true;
        }
        qmb.c();
        return false;
    }

    @Override // fh0
    public final String l() {
        return "TextRenderer";
    }

    @Override // fh0
    public final boolean n() {
        return this.Z;
    }

    @Override // fh0
    public final boolean o() {
        kq4 kq4Var = this.a0;
        if (kq4Var != null) {
            if (Objects.equals(kq4Var.t, "application/x-media3-cues")) {
                u53 u53Var = this.M;
                u53Var.getClass();
                if (u53Var.a(this.b0) == Long.MIN_VALUE) {
                    try {
                        tx9 tx9Var = this.r;
                        tx9Var.getClass();
                        tx9Var.g();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else {
                if (this.Z) {
                    return false;
                }
                if (this.Y) {
                    rjb rjbVar = this.S;
                    long j = this.b0;
                    if (rjbVar == null || rjbVar.y() <= 0 || rjbVar.u(rjbVar.y() - 1) <= j) {
                        rjb rjbVar2 = this.T;
                        long j2 = this.b0;
                        if ((rjbVar2 == null || rjbVar2.y() <= 0 || rjbVar2.u(rjbVar2.y() - 1) <= j2) && this.R != null) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // fh0
    public final void q() {
        this.a0 = null;
        this.c0 = -9223372036854775807L;
        L();
        this.b0 = -9223372036854775807L;
        if (this.Q != null) {
            Q();
            ljb ljbVar = this.Q;
            ljbVar.getClass();
            ljbVar.release();
            this.Q = null;
            this.P = (byte) 0;
        }
    }

    @Override // fh0
    public final void s(long j, boolean z, boolean z2) {
        this.b0 = j;
        u53 u53Var = this.M;
        if (u53Var != null) {
            u53Var.clear();
        }
        L();
        this.Y = false;
        this.Z = false;
        this.c0 = -9223372036854775807L;
        kq4 kq4Var = this.a0;
        if (kq4Var == null || Objects.equals(kq4Var.t, "application/x-media3-cues")) {
            return;
        }
        if (this.P == 0) {
            Q();
            ljb ljbVar = this.Q;
            ljbVar.getClass();
            ljbVar.flush();
            ljbVar.a(this.x);
            return;
        }
        Q();
        ljb ljbVar2 = this.Q;
        ljbVar2.getClass();
        ljbVar2.release();
        this.Q = null;
        this.P = (byte) 0;
        O();
    }

    @Override // fh0
    public final void y(kq4[] kq4VarArr, long j, long j2, z27 z27Var) {
        kq4 kq4Var = kq4VarArr[0];
        this.a0 = kq4Var;
        if (Objects.equals(kq4Var.t, "application/x-media3-cues")) {
            this.M = this.a0.U == 1 ? new j67() : new im4((byte) 1);
            return;
        }
        K();
        if (this.Q != null) {
            this.P = (byte) 1;
        } else {
            O();
        }
    }
}
