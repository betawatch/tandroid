// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class xob extends vh0 implements Handler.Callback {
    public final i7f K;
    public final ab3 L;
    public v53 M;
    public final dr8 N;
    public boolean O;
    public byte P;
    public jhb Q;
    public ohb R;
    public phb S;
    public phb T;
    public int U;
    public final Handler V;
    public final q74 W;
    public final pk4 X;
    public boolean Y;
    public boolean Z;
    public np4 a0;
    public long b0;
    public long c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xob(q74 q74Var, Looper looper) {
        super(3);
        Handler handler;
        dr8 dr8Var = lhb.A;
        this.W = q74Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = ifc.a;
            handler = new Handler(looper, this);
        }
        this.V = handler;
        this.N = dr8Var;
        this.K = new i7f((byte) 16);
        this.L = new ab3(1, 0);
        this.X = new pk4((byte) 3, false);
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
    
        r0.d();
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
        r10 = new w53(r11, r5.getLong("d"), e41.b(new p41((byte) 1), r6));
        r0.clear();
        r9 = r22.M.b(r10, r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0075, code lost:
    
        if (r13 >= (r5 - 1000000)) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0063, code lost:
    
        if (r8 == (-3)) goto L26;
     */
    @Override // vh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(long j, long j2) {
        boolean z;
        boolean z2;
        long j3;
        ab3 ab3Var;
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
        np4 np4Var = this.a0;
        np4Var.getClass();
        boolean equals = Objects.equals(np4Var.t, "application/x-media3-cues");
        Handler handler = this.V;
        int i = 5;
        boolean z3 = false;
        pk4 pk4Var = this.X;
        if (equals) {
            this.M.getClass();
            if (!this.Y && ((A = A(pk4Var, (ab3Var = this.L), 5)) != -3 || ab3Var.isEndOfStream())) {
                if (A == -4) {
                    if (!ab3Var.isEndOfStream()) {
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
                kq5 c = this.M.c(j);
                long d = this.M.d(j);
                u53 u53Var = new u53(N(d), c);
                if (handler != null) {
                    handler.obtainMessage(1, u53Var).sendToTarget();
                } else {
                    P(u53Var);
                }
                this.M.e(d);
            }
            this.b0 = j;
            return;
        }
        K();
        this.b0 = j;
        if (this.T == null) {
            jhb jhbVar = this.Q;
            jhbVar.getClass();
            jhbVar.b(j);
            try {
                jhb jhbVar2 = this.Q;
                jhbVar2.getClass();
                this.T = (phb) jhbVar2.c();
            } catch (khb e) {
                rid.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.a0, e);
                L();
                Q();
                jhb jhbVar3 = this.Q;
                jhbVar3.getClass();
                jhbVar3.release();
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
            phb phbVar = this.T;
            if (phbVar != null) {
                if (phbVar.isEndOfStream()) {
                    if (!z && M() == Long.MAX_VALUE) {
                        if (this.P == 2) {
                            Q();
                            jhb jhbVar4 = this.Q;
                            jhbVar4.getClass();
                            jhbVar4.release();
                            this.Q = null;
                            this.P = (byte) 0;
                            O();
                        } else {
                            Q();
                            this.Z = true;
                        }
                    }
                } else if (phbVar.timeUs <= j) {
                    phb phbVar2 = this.S;
                    if (phbVar2 != null) {
                        phbVar2.release();
                    }
                    this.U = phbVar.b(j);
                    this.S = phbVar;
                    this.T = null;
                    z = true;
                }
            }
            if (z) {
                this.S.getClass();
                int b = this.S.b(j);
                if (b == 0 || this.S.q() == 0) {
                    j3 = this.S.timeUs;
                } else {
                    phb phbVar3 = this.S;
                    j3 = b == -1 ? phbVar3.i(phbVar3.q() - 1) : phbVar3.i(b - 1);
                }
                u53 u53Var2 = new u53(N(j3), this.S.m(j));
                if (handler != null) {
                    handler.obtainMessage(1, u53Var2).sendToTarget();
                } else {
                    P(u53Var2);
                }
            }
            if (this.P != 2) {
                while (!this.Y) {
                    try {
                        ohb ohbVar = this.R;
                        if (ohbVar == null) {
                            jhb jhbVar5 = this.Q;
                            jhbVar5.getClass();
                            ohbVar = (ohb) jhbVar5.d();
                            if (ohbVar == null) {
                                return;
                            } else {
                                this.R = ohbVar;
                            }
                        }
                        if (this.P == 1) {
                            ohbVar.setFlags(4);
                            jhb jhbVar6 = this.Q;
                            jhbVar6.getClass();
                            jhbVar6.e(ohbVar);
                            this.R = null;
                            this.P = (byte) 2;
                            return;
                        }
                        int A2 = A(pk4Var, ohbVar, i);
                        if (A2 == -3 && !ohbVar.isEndOfStream()) {
                            return;
                        }
                        if (A2 == -4) {
                            if (!ohbVar.isEndOfStream()) {
                                if (j < ohbVar.e - 1000000) {
                                    return;
                                }
                            }
                            long j7 = this.I;
                            long j8 = j - this.w;
                            if (j7 == -9223372036854775807L || j8 < j7 - 1000000) {
                                return;
                            }
                        }
                        int A3 = A(pk4Var, ohbVar, 0);
                        if (A3 == -4) {
                            if (ohbVar.isEndOfStream()) {
                                this.Y = true;
                                this.O = false;
                                z2 = false;
                            } else {
                                np4 np4Var2 = (np4) pk4Var.c;
                                if (np4Var2 == null) {
                                    return;
                                }
                                ohbVar.r = np4Var2.y;
                                ohbVar.d();
                                z2 = this.O & (!ohbVar.isKeyFrame());
                                this.O = z2;
                            }
                            if (!z2) {
                                jhb jhbVar7 = this.Q;
                                jhbVar7.getClass();
                                jhbVar7.e(ohbVar);
                                this.R = null;
                            }
                        } else if (A3 == -3) {
                            return;
                        }
                        i = 5;
                    } catch (khb e2) {
                        rid.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.a0, e2);
                        L();
                        Q();
                        jhb jhbVar8 = this.Q;
                        jhbVar8.getClass();
                        jhbVar8.release();
                        this.Q = null;
                        this.P = (byte) 0;
                        O();
                        return;
                    }
                }
            }
        }
    }

    @Override // vh0
    public final int G(np4 np4Var) {
        boolean equals = Objects.equals(np4Var.t, "application/x-media3-cues");
        String str = np4Var.t;
        if (!equals) {
            dr8 dr8Var = this.N;
            dr8Var.getClass();
            if (!((dmf) dr8Var.b).j(np4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                return hi7.l(str) ? ow6.a(1, 0, 0, 0) : ow6.a(0, 0, 0, 0);
            }
        }
        return ow6.a(np4Var.X == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void K() {
        boolean z = Objects.equals(this.a0.t, "application/cea-608") || Objects.equals(this.a0.t, "application/x-mp4-cea-608") || Objects.equals(this.a0.t, "application/cea-708");
        String str = this.a0.t;
        if (z) {
            return;
        }
        okb.g(p2f.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        iq5 iq5Var = kq5.b;
        u53 u53Var = new u53(N(this.b0), bc9.e);
        Handler handler = this.V;
        if (handler != null) {
            handler.obtainMessage(1, u53Var).sendToTarget();
        } else {
            P(u53Var);
        }
    }

    public final long M() {
        if (this.U == -1) {
            return Long.MAX_VALUE;
        }
        this.S.getClass();
        if (this.U >= this.S.q()) {
            return Long.MAX_VALUE;
        }
        return this.S.i(this.U);
    }

    public final long N(long j) {
        kze.p(j != -9223372036854775807L);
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
        jhb nf3Var;
        char c = 1;
        this.O = true;
        np4 np4Var = this.a0;
        np4Var.getClass();
        dmf dmfVar = (dmf) this.N.b;
        String str = np4Var.t;
        int i = np4Var.T;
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
                    nf3Var = new we1(str, i);
                    break;
                case 2:
                    nf3Var = new af1(i, np4Var.w);
                    break;
            }
            this.Q = nf3Var;
            nf3Var.a(this.x);
        }
        if (!dmfVar.j(np4Var)) {
            no5.i(b10.i("Attempted to create decoder for unsupported MIME type: ", str));
            return;
        }
        shb r = dmfVar.r(np4Var);
        nf3Var = new nf3(r.getClass().getSimpleName().concat("Decoder"), r);
        this.Q = nf3Var;
        nf3Var.a(this.x);
    }

    public final void P(u53 u53Var) {
        bc9 bc9Var = u53Var.a;
        q74 q74Var = this.W;
        q74Var.a.m.e(27, new ks3(bc9Var, (byte) 16));
        v74 v74Var = q74Var.a;
        v74Var.e0 = u53Var;
        v74Var.m.e(27, new ks3(u53Var, (byte) 13));
    }

    public final void Q() {
        this.R = null;
        this.U = -1;
        phb phbVar = this.S;
        if (phbVar != null) {
            phbVar.release();
            this.S = null;
        }
        phb phbVar2 = this.T;
        if (phbVar2 != null) {
            phbVar2.release();
            this.T = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((u53) message.obj);
            return true;
        }
        okb.c();
        return false;
    }

    @Override // vh0
    public final String l() {
        return "TextRenderer";
    }

    @Override // vh0
    public final boolean n() {
        return this.Z;
    }

    @Override // vh0
    public final boolean o() {
        np4 np4Var = this.a0;
        if (np4Var != null) {
            if (Objects.equals(np4Var.t, "application/x-media3-cues")) {
                v53 v53Var = this.M;
                v53Var.getClass();
                if (v53Var.a(this.b0) == Long.MIN_VALUE) {
                    try {
                        tv9 tv9Var = this.r;
                        tv9Var.getClass();
                        tv9Var.g();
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
                    phb phbVar = this.S;
                    long j = this.b0;
                    if (phbVar == null || phbVar.q() <= 0 || phbVar.i(phbVar.q() - 1) <= j) {
                        phb phbVar2 = this.T;
                        long j2 = this.b0;
                        if ((phbVar2 == null || phbVar2.q() <= 0 || phbVar2.i(phbVar2.q() - 1) <= j2) && this.R != null) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // vh0
    public final void q() {
        this.a0 = null;
        this.c0 = -9223372036854775807L;
        L();
        this.b0 = -9223372036854775807L;
        if (this.Q != null) {
            Q();
            jhb jhbVar = this.Q;
            jhbVar.getClass();
            jhbVar.release();
            this.Q = null;
            this.P = (byte) 0;
        }
    }

    @Override // vh0
    public final void s(long j, boolean z, boolean z2) {
        this.b0 = j;
        v53 v53Var = this.M;
        if (v53Var != null) {
            v53Var.clear();
        }
        L();
        this.Y = false;
        this.Z = false;
        this.c0 = -9223372036854775807L;
        np4 np4Var = this.a0;
        if (np4Var == null || Objects.equals(np4Var.t, "application/x-media3-cues")) {
            return;
        }
        if (this.P == 0) {
            Q();
            jhb jhbVar = this.Q;
            jhbVar.getClass();
            jhbVar.flush();
            jhbVar.a(this.x);
            return;
        }
        Q();
        jhb jhbVar2 = this.Q;
        jhbVar2.getClass();
        jhbVar2.release();
        this.Q = null;
        this.P = (byte) 0;
        O();
    }

    @Override // vh0
    public final void y(np4[] np4VarArr, long j, long j2, s17 s17Var) {
        np4 np4Var = np4VarArr[0];
        this.a0 = np4Var;
        if (Objects.equals(np4Var.t, "application/x-media3-cues")) {
            this.M = this.a0.U == 1 ? new c57() : new rd9((byte) 0);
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
