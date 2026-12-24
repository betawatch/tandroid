// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vt7 extends qj0 implements Handler.Callback {
    public final wuf N;
    public final ud4 O;
    public final Handler P;
    public final st7 Q;
    public pnf R;
    public boolean S;
    public boolean T;
    public long U;
    public qt7 V;
    public long W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vt7(ud4 ud4Var, Looper looper) {
        super(5);
        Handler handler;
        wuf wufVar = wuf.d;
        this.O = ud4Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = ayc.a;
            handler = new Handler(looper, this);
        }
        this.P = handler;
        this.N = wufVar;
        this.Q = new st7();
        this.W = -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
    
        if (r12 < (r15.e - 1000000)) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0050, code lost:
    
        r2 = A(r1, r15, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0054, code lost:
    
        if (r2 != (-4)) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
    
        if (r15.isEndOfStream() == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
    
        r11.S = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0065, code lost:
    
        if (r15.e < r11.x) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0067, code lost:
    
        r15.r = r11.U;
        r15.c();
        r1 = r11.R;
        r2 = ayc.a;
        r1 = r1.a(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0076, code lost:
    
        if (r1 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0078, code lost:
    
        r2 = new java.util.ArrayList(r1.a.length);
        K(r1, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0087, code lost:
    
        if (r2.isEmpty() != false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0089, code lost:
    
        r11.V = new qt7(L(r15.e), (ot7[]) r2.toArray(new ot7[0]));
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a0, code lost:
    
        if (r2 != (-5)) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a2, code lost:
    
        r15 = (ix4) r1.c;
        r15.getClass();
        r11.U = r15.y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x004e, code lost:
    
        if (r7 >= (r2 - 1000000)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x003a, code lost:
    
        if (r2 == (-3)) goto L20;
     */
    @Override // qj0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(long j, long j2) {
        boolean z = true;
        while (z) {
            if (!this.S && this.V == null) {
                st7 st7Var = this.Q;
                st7Var.clear();
                aj4 aj4Var = this.c;
                aj4Var.k();
                int A = A(aj4Var, st7Var, 5);
                if (A != -3 || st7Var.isEndOfStream()) {
                    if (A == -4) {
                        if (!st7Var.isEndOfStream()) {
                        }
                        long j3 = this.L;
                        long j4 = j - this.w;
                        if (j3 != -9223372036854775807L) {
                        }
                    }
                }
            }
            qt7 qt7Var = this.V;
            if (qt7Var == null || qt7Var.b > L(j)) {
                z = false;
            } else {
                qt7 qt7Var2 = this.V;
                Handler handler = this.P;
                if (handler != null) {
                    handler.obtainMessage(1, qt7Var2).sendToTarget();
                } else {
                    M(qt7Var2);
                }
                this.V = null;
                z = true;
            }
            if (this.S && this.V == null) {
                this.T = true;
            }
        }
    }

    @Override // qj0
    public final int G(ix4 ix4Var) {
        if (this.N.t(ix4Var)) {
            return dg9.b(ix4Var.X == 0 ? 4 : 2, 0, 0, 0);
        }
        return dg9.b(0, 0, 0, 0);
    }

    public final void K(qt7 qt7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            ot7[] ot7VarArr = qt7Var.a;
            if (i >= ot7VarArr.length) {
                return;
            }
            ix4 a = ot7VarArr[i].a();
            if (a != null) {
                wuf wufVar = this.N;
                if (wufVar.t(a)) {
                    pnf i1 = wufVar.i1(a);
                    byte[] c = ot7VarArr[i].c();
                    c.getClass();
                    st7 st7Var = this.Q;
                    st7Var.clear();
                    st7Var.b(c.length);
                    ByteBuffer byteBuffer = st7Var.c;
                    String str = ayc.a;
                    byteBuffer.put(c);
                    st7Var.c();
                    qt7 a2 = i1.a(st7Var);
                    if (a2 != null) {
                        K(a2, arrayList);
                    }
                    i++;
                }
            }
            arrayList.add(ot7VarArr[i]);
            i++;
        }
    }

    public final long L(long j) {
        alf.q(j != -9223372036854775807L);
        alf.q(this.W != -9223372036854775807L);
        return j - this.W;
    }

    public final void M(qt7 qt7Var) {
        ud4 ud4Var = this.O;
        ae4 ae4Var = ud4Var.a;
        a77 a77Var = ae4Var.o0;
        kl6 kl6Var = ae4Var.m;
        y67 a = a77Var.a();
        int i = 0;
        while (true) {
            ot7[] ot7VarArr = qt7Var.a;
            if (i >= ot7VarArr.length) {
                break;
            }
            ot7VarArr[i].b(a);
            i++;
        }
        ae4Var.o0 = new a77(a);
        a77 S0 = ae4Var.S0();
        if (!S0.equals(ae4Var.Q)) {
            ae4Var.Q = S0;
            kl6Var.c(14, new ay3(ud4Var, (byte) 14));
        }
        kl6Var.c(28, new ay3(qt7Var, (byte) 15));
        kl6Var.b();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((qt7) message.obj);
            return true;
        }
        w5c.e();
        return false;
    }

    @Override // qj0
    public final String i() {
        return "MetadataRenderer";
    }

    @Override // qj0
    public final boolean l() {
        return this.T;
    }

    @Override // qj0
    public final boolean m() {
        return true;
    }

    @Override // qj0
    public final void o() {
        this.V = null;
        this.R = null;
        this.W = -9223372036854775807L;
    }

    @Override // qj0
    public final void r(long j, boolean z, boolean z2) {
        this.V = null;
        this.S = false;
        this.T = false;
    }

    @Override // qj0
    public final void y(ix4[] ix4VarArr, long j, long j2, fd7 fd7Var) {
        this.R = this.N.i1(ix4VarArr[0]);
        qt7 qt7Var = this.V;
        if (qt7Var != null) {
            long j3 = qt7Var.b;
            long j4 = (this.W + j3) - j2;
            if (j3 != j4) {
                qt7Var = new qt7(j4, qt7Var.a);
            }
            this.V = qt7Var;
        }
        this.W = j2;
    }
}
