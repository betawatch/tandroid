// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yg7 extends ni0 implements Handler.Callback {
    public final kfi N;
    public final g64 O;
    public final Handler P;
    public final vg7 Q;
    public abi R;
    public boolean S;
    public boolean T;
    public long U;
    public tg7 V;
    public long W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yg7(g64 g64Var, Looper looper) {
        super(5);
        Handler handler;
        kfi kfiVar = kfi.c;
        this.O = g64Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = ojf.a;
            handler = new Handler(looper, this);
        }
        this.P = handler;
        this.N = kfiVar;
        this.Q = new vg7();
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
        r15.d();
        r1 = r11.R;
        r2 = ojf.a;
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
    
        r11.V = new tg7(L(r15.e), (rg7[]) r2.toArray(new rg7[0]));
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a0, code lost:
    
        if (r2 != (-5)) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a2, code lost:
    
        r15 = (wo4) r1.c;
        r15.getClass();
        r11.U = r15.y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x004e, code lost:
    
        if (r7 >= (r2 - 1000000)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x003a, code lost:
    
        if (r2 == (-3)) goto L20;
     */
    @Override // ni0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(long j, long j2) {
        boolean z = true;
        while (z) {
            if (!this.S && this.V == null) {
                vg7 vg7Var = this.Q;
                vg7Var.clear();
                nf3 nf3Var = this.c;
                nf3Var.t();
                int A = A(nf3Var, vg7Var, 5);
                if (A != -3 || vg7Var.isEndOfStream()) {
                    if (A == -4) {
                        if (!vg7Var.isEndOfStream()) {
                        }
                        long j3 = this.L;
                        long j4 = j - this.w;
                        if (j3 != -9223372036854775807L) {
                        }
                    }
                }
            }
            tg7 tg7Var = this.V;
            if (tg7Var == null || tg7Var.b > L(j)) {
                z = false;
            } else {
                tg7 tg7Var2 = this.V;
                Handler handler = this.P;
                if (handler != null) {
                    handler.obtainMessage(1, tg7Var2).sendToTarget();
                } else {
                    M(tg7Var2);
                }
                this.V = null;
                z = true;
            }
            if (this.S && this.V == null) {
                this.T = true;
            }
        }
    }

    @Override // ni0
    public final int G(wo4 wo4Var) {
        if (this.N.k(wo4Var)) {
            return s98.b(wo4Var.X == 0 ? 4 : 2, 0, 0, 0);
        }
        return s98.b(0, 0, 0, 0);
    }

    public final void K(tg7 tg7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            rg7[] rg7VarArr = tg7Var.a;
            if (i >= rg7VarArr.length) {
                return;
            }
            wo4 a = rg7VarArr[i].a();
            if (a != null) {
                kfi kfiVar = this.N;
                if (kfiVar.k(a)) {
                    abi c = kfiVar.c(a);
                    byte[] c2 = rg7VarArr[i].c();
                    c2.getClass();
                    vg7 vg7Var = this.Q;
                    vg7Var.clear();
                    vg7Var.c(c2.length);
                    ByteBuffer byteBuffer = vg7Var.c;
                    String str = ojf.a;
                    byteBuffer.put(c2);
                    vg7Var.d();
                    tg7 a2 = c.a(vg7Var);
                    if (a2 != null) {
                        K(a2, arrayList);
                    }
                    i++;
                }
            }
            arrayList.add(rg7VarArr[i]);
            i++;
        }
    }

    public final long L(long j) {
        d7i.q(j != -9223372036854775807L);
        d7i.q(this.W != -9223372036854775807L);
        return j - this.W;
    }

    public final void M(tg7 tg7Var) {
        g64 g64Var = this.O;
        m64 m64Var = g64Var.a;
        xu6 xu6Var = m64Var.o0;
        m96 m96Var = m64Var.m;
        vu6 a = xu6Var.a();
        int i = 0;
        while (true) {
            rg7[] rg7VarArr = tg7Var.a;
            if (i >= rg7VarArr.length) {
                break;
            }
            rg7VarArr[i].b(a);
            i++;
        }
        m64Var.o0 = new xu6(a);
        xu6 S0 = m64Var.S0();
        if (!S0.equals(m64Var.Q)) {
            m64Var.Q = S0;
            m96Var.c(14, new ur3(g64Var, (byte) 14));
        }
        m96Var.c(28, new ur3(tg7Var, (byte) 15));
        m96Var.b();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((tg7) message.obj);
            return true;
        }
        fce.a();
        return false;
    }

    @Override // ni0
    public final String j() {
        return "MetadataRenderer";
    }

    @Override // ni0
    public final boolean l() {
        return this.T;
    }

    @Override // ni0
    public final boolean m() {
        return true;
    }

    @Override // ni0
    public final void o() {
        this.V = null;
        this.R = null;
        this.W = -9223372036854775807L;
    }

    @Override // ni0
    public final void q(long j, boolean z, boolean z2) {
        this.V = null;
        this.S = false;
        this.T = false;
    }

    @Override // ni0
    public final void y(wo4[] wo4VarArr, long j, long j2, c17 c17Var) {
        this.R = this.N.c(wo4VarArr[0]);
        tg7 tg7Var = this.V;
        if (tg7Var != null) {
            long j3 = tg7Var.b;
            long j4 = (this.W + j3) - j2;
            if (j3 != j4) {
                tg7Var = new tg7(j4, tg7Var.a);
            }
            this.V = tg7Var;
        }
        this.W = j2;
    }
}
