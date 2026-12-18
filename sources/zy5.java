// default package

import android.graphics.Bitmap;
import android.os.Trace;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zy5 extends qi0 {
    public final rl0 N;
    public final xd3 O;
    public final ArrayDeque P;
    public boolean Q;
    public boolean R;
    public yy5 S;
    public long T;
    public long U;
    public byte V;
    public int W;
    public ew4 X;
    public sl0 Y;
    public xd3 Z;
    public yc4 a0;
    public Bitmap b0;
    public boolean c0;
    public xf1 d0;
    public xf1 e0;
    public int f0;
    public boolean g0;

    public zy5(rl0 rl0Var) {
        super(4);
        this.N = rl0Var;
        this.O = new xd3(0, 0);
        this.S = yy5.c;
        this.P = new ArrayDeque();
        this.U = -9223372036854775807L;
        this.T = -9223372036854775807L;
        this.V = (byte) 0;
        this.W = 1;
    }

    @Override // qi0
    public final void B(long j, long j2) {
        if (this.R) {
            return;
        }
        if (this.X == null) {
            bb4 bb4Var = this.c;
            bb4Var.b();
            xd3 xd3Var = this.O;
            xd3Var.clear();
            int A = A(bb4Var, xd3Var, 2);
            if (A != -5) {
                if (A == -4) {
                    nif.q(xd3Var.isEndOfStream());
                    this.Q = true;
                    this.R = true;
                    return;
                }
                return;
            }
            ew4 ew4Var = (ew4) bb4Var.c;
            ew4Var.getClass();
            this.X = ew4Var;
            this.g0 = true;
        }
        if (this.Y == null) {
            M();
        }
        try {
            Trace.beginSection("drainAndFeedDecoder");
            while (K(j)) {
            }
            while (L(j)) {
            }
            Trace.endSection();
        } catch (mx5 e) {
            throw e(e, null, false, 4003);
        }
    }

    @Override // qi0
    public final int G(ew4 ew4Var) {
        return rl0.c(ew4Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x014c, code lost:
    
        if (r14 == ((r0 * r1.V) - 1)) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean K(long j) {
        Bitmap bitmap;
        Bitmap bitmap2 = this.b0;
        if ((bitmap2 == null || this.d0 != null) && (this.W != 0 || this.n == 2)) {
            ArrayDeque arrayDeque = this.P;
            if (bitmap2 == null) {
                this.Y.getClass();
                ql0 ql0Var = (ql0) this.Y.c();
                if (ql0Var != null) {
                    if (!ql0Var.isEndOfStream()) {
                        nif.l(ql0Var.a, "Non-EOS buffer came back from the decoder without bitmap.");
                        this.b0 = ql0Var.a;
                        ql0Var.release();
                    } else {
                        if (this.V == 3) {
                            N();
                            this.X.getClass();
                            M();
                            return false;
                        }
                        ql0Var.release();
                        if (arrayDeque.isEmpty()) {
                            this.R = true;
                            return false;
                        }
                    }
                }
            }
            if (this.c0 && this.b0 != null && this.d0 != null) {
                this.X.getClass();
                ew4 ew4Var = this.X;
                int i = ew4Var.V;
                int i2 = ew4Var.W;
                boolean z = ((i == 1 && i2 == 1) || i == -1 || i2 == -1) ? false : true;
                xf1 xf1Var = this.d0;
                if (((Bitmap) xf1Var.c) == null) {
                    if (z) {
                        int i3 = xf1Var.a;
                        this.b0.getClass();
                        int width = this.b0.getWidth();
                        ew4 ew4Var2 = this.X;
                        ew4Var2.getClass();
                        int i4 = width / ew4Var2.V;
                        int height = this.b0.getHeight();
                        ew4 ew4Var3 = this.X;
                        ew4Var3.getClass();
                        int i5 = height / ew4Var3.W;
                        int i6 = this.X.V;
                        bitmap = Bitmap.createBitmap(this.b0, (i3 % i6) * i4, (i3 / i6) * i5, i4, i5);
                    } else {
                        bitmap = this.b0;
                        bitmap.getClass();
                    }
                    xf1Var.c = bitmap;
                }
                ((Bitmap) this.d0.c).getClass();
                long j2 = this.d0.b - j;
                boolean z2 = this.n == 2;
                int i7 = this.W;
                if (i7 != 0) {
                    if (i7 == 1) {
                        z2 = true;
                    } else {
                        if (i7 != 3) {
                            wzb.a();
                            return false;
                        }
                        z2 = false;
                    }
                }
                if (z2 || j2 < 30000) {
                    yc4 yc4Var = this.a0;
                    if (yc4Var != null) {
                        long j3 = this.S.b;
                        this.X.getClass();
                        fd4 fd4Var = yc4Var.a;
                        if (fd4Var.Y) {
                            fd4Var.h.a(37).b();
                        }
                    }
                    long j4 = this.S.b;
                    xf1 xf1Var2 = this.d0;
                    xf1Var2.getClass();
                    long j5 = xf1Var2.b;
                    this.T = j5;
                    while (!arrayDeque.isEmpty() && j5 >= ((yy5) arrayDeque.peek()).a) {
                        this.S = (yy5) arrayDeque.removeFirst();
                    }
                    this.W = 3;
                    if (z) {
                        xf1 xf1Var3 = this.d0;
                        xf1Var3.getClass();
                        int i8 = xf1Var3.a;
                        ew4 ew4Var4 = this.X;
                        ew4Var4.getClass();
                        int i9 = ew4Var4.W;
                        ew4 ew4Var5 = this.X;
                        ew4Var5.getClass();
                    }
                    this.b0 = null;
                    this.d0 = this.e0;
                    this.e0 = null;
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0028, code lost:
    
        if (r3 != null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00fc, code lost:
    
        if (r2 == false) goto L74;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L(long j) {
        boolean z;
        xd3 xd3Var;
        ew4 ew4Var;
        int i;
        xd3 xd3Var2;
        if (!this.c0 || this.d0 == null) {
            bb4 bb4Var = this.c;
            bb4Var.b();
            sl0 sl0Var = this.Y;
            if (sl0Var != null && this.V != 3 && !this.Q) {
                xd3 xd3Var3 = this.Z;
                if (xd3Var3 == null) {
                    xd3Var3 = (xd3) sl0Var.d();
                    this.Z = xd3Var3;
                }
                xd3 xd3Var4 = xd3Var3;
                if (this.V == 2) {
                    xd3Var4.setFlags(4);
                    sl0 sl0Var2 = this.Y;
                    sl0Var2.getClass();
                    sl0Var2.e(this.Z);
                    this.Z = null;
                    this.V = (byte) 3;
                    return false;
                }
                int A = A(bb4Var, xd3Var3, 0);
                if (A == -5) {
                    ew4 ew4Var2 = (ew4) bb4Var.c;
                    ew4Var2.getClass();
                    this.X = ew4Var2;
                    this.g0 = true;
                    this.V = (byte) 2;
                    return true;
                }
                if (A == -4) {
                    this.Z.e();
                    ByteBuffer byteBuffer = this.Z.c;
                    if (byteBuffer == null || byteBuffer.remaining() <= 0) {
                        xd3 xd3Var5 = this.Z;
                        xd3Var5.getClass();
                        if (!xd3Var5.isEndOfStream()) {
                            z = false;
                            if (z) {
                                xd3 xd3Var6 = this.Z;
                                xd3Var6.getClass();
                                xd3Var6.a = this.X;
                                sl0 sl0Var3 = this.Y;
                                sl0Var3.getClass();
                                xd3 xd3Var7 = this.Z;
                                xd3Var7.getClass();
                                sl0Var3.e(xd3Var7);
                                this.f0 = 0;
                            }
                            xd3Var = this.Z;
                            xd3Var.getClass();
                            if (xd3Var.isEndOfStream()) {
                                int i2 = this.f0;
                                long j2 = xd3Var.e;
                                xf1 xf1Var = new xf1();
                                xf1Var.a = i2;
                                xf1Var.b = j2;
                                this.e0 = xf1Var;
                                this.f0 = i2 + 1;
                                if (!this.c0) {
                                    boolean z2 = j2 - 30000 <= j && j <= 30000 + j2;
                                    xf1 xf1Var2 = this.d0;
                                    boolean z3 = xf1Var2 != null && xf1Var2.b <= j && j < j2;
                                    ew4 ew4Var3 = this.X;
                                    ew4Var3.getClass();
                                    this.c0 = z2 || z3 || (ew4Var3.V == -1 || (i = (ew4Var = this.X).W) == -1 || i2 == (i * ew4Var.V) - 1);
                                    if (z3) {
                                    }
                                }
                                this.d0 = this.e0;
                                this.e0 = null;
                            } else {
                                this.c0 = true;
                            }
                            xd3Var2 = this.Z;
                            xd3Var2.getClass();
                            if (!xd3Var2.isEndOfStream()) {
                                this.Q = true;
                                this.Z = null;
                                return false;
                            }
                            long j3 = this.U;
                            xd3 xd3Var8 = this.Z;
                            xd3Var8.getClass();
                            this.U = Math.max(j3, xd3Var8.e);
                            if (z) {
                                this.Z = null;
                            } else {
                                xd3 xd3Var9 = this.Z;
                                xd3Var9.getClass();
                                xd3Var9.clear();
                            }
                            return !this.c0;
                        }
                    }
                    z = true;
                    if (z) {
                    }
                    xd3Var = this.Z;
                    xd3Var.getClass();
                    if (xd3Var.isEndOfStream()) {
                    }
                    xd3Var2 = this.Z;
                    xd3Var2.getClass();
                    if (!xd3Var2.isEndOfStream()) {
                    }
                } else if (A != -3) {
                    wzb.a();
                    return false;
                }
            }
        }
        return false;
    }

    public final void M() {
        if (this.g0) {
            ew4 ew4Var = this.X;
            ew4Var.getClass();
            int c = rl0.c(ew4Var);
            if (c != le9.c(4, 0, 0, 0) && c != le9.c(3, 0, 0, 0)) {
                throw e(new mx5("Provided decoder factory can't create decoder for format."), this.X, false, 4005);
            }
            sl0 sl0Var = this.Y;
            if (sl0Var != null) {
                sl0Var.release();
            }
            this.Y = new sl0(this.N.a);
            this.g0 = false;
        }
    }

    public final void N() {
        this.Z = null;
        this.V = (byte) 0;
        this.U = -9223372036854775807L;
        sl0 sl0Var = this.Y;
        if (sl0Var != null) {
            sl0Var.release();
            this.Y = null;
        }
    }

    @Override // qi0, zv8
    public final void d(int i, Object obj) {
        if (i == 15 || i != 23) {
            return;
        }
        this.a0 = (yc4) obj;
    }

    @Override // qi0
    public final String i() {
        return "ImageRenderer";
    }

    @Override // qi0
    public final boolean l() {
        return this.R;
    }

    @Override // qi0
    public final boolean m() {
        int i = this.W;
        if (i != 3) {
            return i == 0 && this.c0;
        }
        return true;
    }

    @Override // qi0
    public final void o() {
        this.X = null;
        this.S = yy5.c;
        this.P.clear();
        N();
    }

    @Override // qi0
    public final void q(boolean z, boolean z2) {
        this.W = z2 ? 1 : 0;
    }

    @Override // qi0
    public final void s(long j, boolean z, boolean z2) {
        this.W = Math.min(this.W, 1);
        this.R = false;
        this.Q = false;
        this.b0 = null;
        this.d0 = null;
        this.e0 = null;
        this.c0 = false;
        this.Z = null;
        sl0 sl0Var = this.Y;
        if (sl0Var != null) {
            sl0Var.flush();
        }
        this.P.clear();
    }

    @Override // qi0
    public final void t() {
        N();
    }

    @Override // qi0
    public final void v() {
        N();
        this.W = Math.min(this.W, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        if (r2 >= r6) goto L14;
     */
    @Override // qi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(ew4[] ew4VarArr, long j, long j2, sb7 sb7Var) {
        if (this.S.b != -9223372036854775807L) {
            ArrayDeque arrayDeque = this.P;
            if (arrayDeque.isEmpty()) {
                long j3 = this.U;
                if (j3 != -9223372036854775807L) {
                    long j4 = this.T;
                    if (j4 != -9223372036854775807L) {
                    }
                }
            }
            arrayDeque.add(new yy5(this.U, j2));
            return;
        }
        this.S = new yy5(-9223372036854775807L, j2);
    }
}
