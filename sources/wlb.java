// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class wlb implements ea4 {
    public final bmb a;
    public final mr4 b;
    public final ArrayList c;
    public j9c f;
    public ga4 g;
    public nt5 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = wjc.b;
    public final l48 d = new l48();

    public wlb(bmb bmbVar, mr4 mr4Var) {
        mr4 mr4Var2;
        this.a = bmbVar;
        if (mr4Var != null) {
            lr4 a = mr4Var.a();
            a.s = uk7.n("application/x-media3-cues");
            a.k = mr4Var.t;
            a.T = bmbVar.p();
            mr4Var2 = new mr4(a);
        } else {
            mr4Var2 = null;
        }
        this.b = mr4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = wjc.c;
        this.l = -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0078, code lost:
    
        if (r19.i != r13) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007d, code lost:
    
        if (r1 == (-1)) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x007f, code lost:
    
        r3 = r19.l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0083, code lost:
    
        if (r3 == (-9223372036854775807L)) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0085, code lost:
    
        r1 = new amb(r3, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x008d, code lost:
    
        r17 = r1;
        r1 = new java.util.concurrent.atomic.AtomicLong(-9223372036854775807L);
        r19.a.m(r19.e, 0, r19.i, r17, new q3a(r19, r1, (byte) 8));
        java.util.Collections.sort(r8);
        r19.k = new long[r8.size()];
        r3 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ba, code lost:
    
        if (r3 >= r8.size()) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00bc, code lost:
    
        r19.k[r3] = ((vlb) r8.get(r3)).a;
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00d1, code lost:
    
        if (r1.get() == (-9223372036854775807L)) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00d3, code lost:
    
        r3 = r19.f;
        r3.getClass();
        r3.d(r1.get());
        r3 = r19.h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00e1, code lost:
    
        if (r3 == null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00e3, code lost:
    
        r3.c = r1.get();
        r1 = r19.g;
        r1.getClass();
        r1.m0(r19.h);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00f3, code lost:
    
        r19.e = wjc.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f7, code lost:
    
        r19.j = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x008b, code lost:
    
        r1 = amb.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00fa, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0101, code lost:
    
        throw o48.a("SubtitleParser failed.", r0);
     */
    @Override // ea4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(fa4 fa4Var, u21 u21Var) {
        int i;
        byte b = this.j;
        q4f.p((b == 0 || b == 5) ? false : true);
        byte b2 = this.j;
        if (b2 == 1) {
            int b3 = ((bd3) fa4Var).c != -1 ? kye.b(((bd3) fa4Var).c) : 1024;
            if (b3 > this.e.length) {
                this.e = new byte[b3];
            }
            this.i = 0;
            this.j = (byte) 2;
            b2 = 2;
        }
        ArrayList arrayList = this.c;
        if (b2 == 2) {
            byte[] bArr = this.e;
            if (bArr.length == this.i) {
                bArr = Arrays.copyOf(bArr, bArr.length + 1024);
                this.e = bArr;
            }
            int i2 = this.i;
            bd3 bd3Var = (bd3) fa4Var;
            int read = bd3Var.read(bArr, i2, bArr.length - i2);
            if (read != -1) {
                this.i += read;
            }
            long j = bd3Var.c;
            if (j != -1) {
                i = 0;
            } else {
                i = 0;
            }
        } else {
            i = 0;
        }
        if (this.j == 3) {
            if (((bd3) fa4Var).k(((bd3) fa4Var).c != -1 ? kye.b(((bd3) fa4Var).c) : 1024) == -1) {
                long j2 = this.l;
                for (int f = j2 == -9223372036854775807L ? i : wjc.f(this.k, j2, true); f < arrayList.size(); f++) {
                    g((vlb) arrayList.get(f));
                }
                this.j = (byte) 4;
            }
        }
        if (this.j == 4) {
            return -1;
        }
        return i;
    }

    @Override // ea4
    public final boolean c(fa4 fa4Var) {
        return true;
    }

    @Override // ea4
    public final void d(long j, long j2) {
        byte b = this.j;
        byte b2 = 1;
        q4f.p((b == 0 || b == 5) ? false : true);
        this.l = j2;
        byte b3 = this.j;
        if (b3 == 2) {
            this.j = (byte) 1;
        } else {
            b2 = b3;
        }
        if (b2 == 4) {
            this.j = (byte) 3;
        }
    }

    @Override // ea4
    public final List e() {
        ps5 ps5Var = rs5.b;
        return yf9.e;
    }

    @Override // ea4
    public final void f(ga4 ga4Var) {
        q4f.p(this.j == 0);
        this.g = ga4Var;
        j9c e0 = ga4Var.e0(0, 3);
        this.f = e0;
        mr4 mr4Var = this.b;
        if (mr4Var != null) {
            e0.g(mr4Var);
            ga4Var.B();
            nt5 nt5Var = new nt5(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = nt5Var;
            ga4Var.m0(nt5Var);
        }
        this.j = (byte) 1;
    }

    public final void g(vlb vlbVar) {
        this.f.getClass();
        byte[] bArr = vlbVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        l48 l48Var = this.d;
        l48Var.L(length2, bArr);
        this.f.e(length, l48Var);
        this.f.a(vlbVar.a, 1, length, 0, null);
    }

    @Override // ea4
    public final void release() {
        if (this.j == 5) {
            return;
        }
        this.a.reset();
        this.j = (byte) 5;
    }

    @Override // ea4
    public final ea4 a() {
        return this;
    }
}
