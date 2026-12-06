// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class wk7 extends yh0 implements Handler.Callback {
    public final lcf K;
    public final s84 L;
    public final Handler M;
    public final tk7 N;
    public q7f O;
    public boolean P;
    public boolean Q;
    public long R;
    public rk7 S;
    public long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wk7(s84 s84Var, Looper looper) {
        super(5);
        Handler handler;
        lcf lcfVar = lcf.d;
        this.L = s84Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = dkc.a;
            handler = new Handler(looper, this);
        }
        this.M = handler;
        this.K = lcfVar;
        this.N = new tk7();
        this.T = -9223372036854775807L;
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
    
        r11.P = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0065, code lost:
    
        if (r15.e < r11.x) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0067, code lost:
    
        r15.r = r11.R;
        r15.e();
        r1 = r11.O;
        r2 = dkc.a;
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
    
        r11.S = new rk7(L(r15.e), (pk7[]) r2.toArray(new pk7[0]));
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a0, code lost:
    
        if (r2 != (-5)) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a2, code lost:
    
        r15 = (or4) r1.c;
        r15.getClass();
        r11.R = r15.y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x004e, code lost:
    
        if (r7 >= (r2 - 1000000)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x003a, code lost:
    
        if (r2 == (-3)) goto L20;
     */
    @Override // yh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(long j, long j2) {
        boolean z = true;
        while (z) {
            if (!this.P && this.S == null) {
                tk7 tk7Var = this.N;
                tk7Var.clear();
                xp4 xp4Var = this.c;
                xp4Var.b();
                int A = A(xp4Var, tk7Var, 5);
                if (A != -3 || tk7Var.isEndOfStream()) {
                    if (A == -4) {
                        if (!tk7Var.isEndOfStream()) {
                        }
                        long j3 = this.I;
                        long j4 = j - this.w;
                        if (j3 != -9223372036854775807L) {
                        }
                    }
                }
            }
            rk7 rk7Var = this.S;
            if (rk7Var == null || rk7Var.b > L(j)) {
                z = false;
            } else {
                rk7 rk7Var2 = this.S;
                Handler handler = this.M;
                if (handler != null) {
                    handler.obtainMessage(1, rk7Var2).sendToTarget();
                } else {
                    M(rk7Var2);
                }
                this.S = null;
                z = true;
            }
            if (this.P && this.S == null) {
                this.Q = true;
            }
        }
    }

    @Override // yh0
    public final int G(or4 or4Var) {
        if (this.K.l(or4Var)) {
            return ez6.a(or4Var.X == 0 ? 4 : 2, 0, 0, 0);
        }
        return ez6.a(0, 0, 0, 0);
    }

    public final void K(rk7 rk7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            pk7[] pk7VarArr = rk7Var.a;
            if (i >= pk7VarArr.length) {
                return;
            }
            or4 a = pk7VarArr[i].a();
            if (a != null) {
                lcf lcfVar = this.K;
                if (lcfVar.l(a)) {
                    q7f c = lcfVar.c(a);
                    byte[] c2 = pk7VarArr[i].c();
                    c2.getClass();
                    tk7 tk7Var = this.N;
                    tk7Var.clear();
                    tk7Var.c(c2.length);
                    ByteBuffer byteBuffer = tk7Var.c;
                    String str = dkc.a;
                    byteBuffer.put(c2);
                    tk7Var.e();
                    rk7 a2 = c.a(tk7Var);
                    if (a2 != null) {
                        K(a2, arrayList);
                    }
                    i++;
                }
            }
            arrayList.add(pk7VarArr[i]);
            i++;
        }
    }

    public final long L(long j) {
        u4f.p(j != -9223372036854775807L);
        u4f.p(this.T != -9223372036854775807L);
        return j - this.T;
    }

    public final void M(rk7 rk7Var) {
        s84 s84Var = this.L;
        x84 x84Var = s84Var.a;
        by6 by6Var = x84Var.o0;
        sc6 sc6Var = x84Var.m;
        zx6 a = by6Var.a();
        int i = 0;
        while (true) {
            pk7[] pk7VarArr = rk7Var.a;
            if (i >= pk7VarArr.length) {
                break;
            }
            pk7VarArr[i].b(a);
            i++;
        }
        x84Var.o0 = new by6(a);
        by6 S0 = x84Var.S0();
        if (!S0.equals(x84Var.Q)) {
            x84Var.Q = S0;
            sc6Var.c(14, new ow3(s84Var, (byte) 12));
        }
        sc6Var.c(28, new ow3(rk7Var, (byte) 13));
        sc6Var.b();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((rk7) message.obj);
            return true;
        }
        fpb.b();
        return false;
    }

    @Override // yh0
    public final String i() {
        return "MetadataRenderer";
    }

    @Override // yh0
    public final boolean n() {
        return this.Q;
    }

    @Override // yh0
    public final boolean o() {
        return true;
    }

    @Override // yh0
    public final void q() {
        this.S = null;
        this.O = null;
        this.T = -9223372036854775807L;
    }

    @Override // yh0
    public final void s(long j, boolean z, boolean z2) {
        this.S = null;
        this.P = false;
        this.Q = false;
    }

    @Override // yh0
    public final void y(or4[] or4VarArr, long j, long j2, j47 j47Var) {
        this.O = this.K.c(or4VarArr[0]);
        rk7 rk7Var = this.S;
        if (rk7Var != null) {
            long j3 = rk7Var.b;
            long j4 = (this.T + j3) - j2;
            if (j3 != j4) {
                rk7Var = new rk7(j4, rk7Var.a);
            }
            this.S = rk7Var;
        }
        this.T = j2;
    }
}
