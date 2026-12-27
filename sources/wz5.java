// default package

import android.graphics.Bitmap;
import android.os.Trace;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wz5 extends nj0 {
    public final om0 N;
    public final se3 O;
    public final ArrayDeque P;
    public boolean Q;
    public boolean R;
    public vz5 S;
    public long T;
    public long U;
    public byte V;
    public int W;
    public bx4 X;
    public pm0 Y;
    public se3 Z;
    public vd4 a0;
    public Bitmap b0;
    public boolean c0;
    public pg1 d0;
    public pg1 e0;
    public int f0;
    public boolean g0;

    public wz5(om0 om0Var) {
        super(4);
        this.N = om0Var;
        this.O = new se3(0, 0);
        this.S = vz5.c;
        this.P = new ArrayDeque();
        this.U = -9223372036854775807L;
        this.T = -9223372036854775807L;
        this.V = (byte) 0;
        this.W = 1;
    }

    @Override // nj0
    public final void B(long j, long j2) {
        if (this.R) {
            return;
        }
        if (this.X == null) {
            si4 si4Var = this.c;
            si4Var.k();
            se3 se3Var = this.O;
            se3Var.clear();
            int A = A(si4Var, se3Var, 2);
            if (A != -5) {
                if (A == -4) {
                    v2h.q(se3Var.isEndOfStream());
                    this.Q = true;
                    this.R = true;
                    return;
                }
                return;
            }
            bx4 bx4Var = (bx4) si4Var.c;
            bx4Var.getClass();
            this.X = bx4Var;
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
        } catch (iy5 e) {
            throw e(e, null, false, 4003);
        }
    }

    @Override // nj0
    public final int G(bx4 bx4Var) {
        return om0.f(bx4Var);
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
                nm0 nm0Var = (nm0) this.Y.c();
                if (nm0Var != null) {
                    if (!nm0Var.isEndOfStream()) {
                        v2h.l(nm0Var.a, "Non-EOS buffer came back from the decoder without bitmap.");
                        this.b0 = nm0Var.a;
                        nm0Var.release();
                    } else {
                        if (this.V == 3) {
                            N();
                            this.X.getClass();
                            M();
                            return false;
                        }
                        nm0Var.release();
                        if (arrayDeque.isEmpty()) {
                            this.R = true;
                            return false;
                        }
                    }
                }
            }
            if (this.c0 && this.b0 != null && this.d0 != null) {
                this.X.getClass();
                bx4 bx4Var = this.X;
                int i = bx4Var.V;
                int i2 = bx4Var.W;
                boolean z = ((i == 1 && i2 == 1) || i == -1 || i2 == -1) ? false : true;
                pg1 pg1Var = this.d0;
                if (((Bitmap) pg1Var.c) == null) {
                    if (z) {
                        int i3 = pg1Var.a;
                        this.b0.getClass();
                        int width = this.b0.getWidth();
                        bx4 bx4Var2 = this.X;
                        bx4Var2.getClass();
                        int i4 = width / bx4Var2.V;
                        int height = this.b0.getHeight();
                        bx4 bx4Var3 = this.X;
                        bx4Var3.getClass();
                        int i5 = height / bx4Var3.W;
                        int i6 = this.X.V;
                        bitmap = Bitmap.createBitmap(this.b0, (i3 % i6) * i4, (i3 / i6) * i5, i4, i5);
                    } else {
                        bitmap = this.b0;
                        bitmap.getClass();
                    }
                    pg1Var.c = bitmap;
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
                            ujd.a();
                            return false;
                        }
                        z2 = false;
                    }
                }
                if (z2 || j2 < 30000) {
                    vd4 vd4Var = this.a0;
                    if (vd4Var != null) {
                        long j3 = this.S.b;
                        this.X.getClass();
                        ce4 ce4Var = vd4Var.a;
                        if (ce4Var.Y) {
                            ce4Var.h.a(37).b();
                        }
                    }
                    long j4 = this.S.b;
                    pg1 pg1Var2 = this.d0;
                    pg1Var2.getClass();
                    long j5 = pg1Var2.b;
                    this.T = j5;
                    while (!arrayDeque.isEmpty() && j5 >= ((vz5) arrayDeque.peek()).a) {
                        this.S = (vz5) arrayDeque.removeFirst();
                    }
                    this.W = 3;
                    if (z) {
                        pg1 pg1Var3 = this.d0;
                        pg1Var3.getClass();
                        int i8 = pg1Var3.a;
                        bx4 bx4Var4 = this.X;
                        bx4Var4.getClass();
                        int i9 = bx4Var4.W;
                        bx4 bx4Var5 = this.X;
                        bx4Var5.getClass();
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
        se3 se3Var;
        bx4 bx4Var;
        int i;
        se3 se3Var2;
        if (!this.c0 || this.d0 == null) {
            si4 si4Var = this.c;
            si4Var.k();
            pm0 pm0Var = this.Y;
            if (pm0Var != null && this.V != 3 && !this.Q) {
                se3 se3Var3 = this.Z;
                if (se3Var3 == null) {
                    se3Var3 = (se3) pm0Var.d();
                    this.Z = se3Var3;
                }
                se3 se3Var4 = se3Var3;
                if (this.V == 2) {
                    se3Var4.setFlags(4);
                    pm0 pm0Var2 = this.Y;
                    pm0Var2.getClass();
                    pm0Var2.e(this.Z);
                    this.Z = null;
                    this.V = (byte) 3;
                    return false;
                }
                int A = A(si4Var, se3Var3, 0);
                if (A == -5) {
                    bx4 bx4Var2 = (bx4) si4Var.c;
                    bx4Var2.getClass();
                    this.X = bx4Var2;
                    this.g0 = true;
                    this.V = (byte) 2;
                    return true;
                }
                if (A == -4) {
                    this.Z.c();
                    ByteBuffer byteBuffer = this.Z.c;
                    if (byteBuffer == null || byteBuffer.remaining() <= 0) {
                        se3 se3Var5 = this.Z;
                        se3Var5.getClass();
                        if (!se3Var5.isEndOfStream()) {
                            z = false;
                            if (z) {
                                se3 se3Var6 = this.Z;
                                se3Var6.getClass();
                                se3Var6.a = this.X;
                                pm0 pm0Var3 = this.Y;
                                pm0Var3.getClass();
                                se3 se3Var7 = this.Z;
                                se3Var7.getClass();
                                pm0Var3.e(se3Var7);
                                this.f0 = 0;
                            }
                            se3Var = this.Z;
                            se3Var.getClass();
                            if (se3Var.isEndOfStream()) {
                                int i2 = this.f0;
                                long j2 = se3Var.e;
                                pg1 pg1Var = new pg1();
                                pg1Var.a = i2;
                                pg1Var.b = j2;
                                this.e0 = pg1Var;
                                this.f0 = i2 + 1;
                                if (!this.c0) {
                                    boolean z2 = j2 - 30000 <= j && j <= 30000 + j2;
                                    pg1 pg1Var2 = this.d0;
                                    boolean z3 = pg1Var2 != null && pg1Var2.b <= j && j < j2;
                                    bx4 bx4Var3 = this.X;
                                    bx4Var3.getClass();
                                    this.c0 = z2 || z3 || (bx4Var3.V == -1 || (i = (bx4Var = this.X).W) == -1 || i2 == (i * bx4Var.V) - 1);
                                    if (z3) {
                                    }
                                }
                                this.d0 = this.e0;
                                this.e0 = null;
                            } else {
                                this.c0 = true;
                            }
                            se3Var2 = this.Z;
                            se3Var2.getClass();
                            if (!se3Var2.isEndOfStream()) {
                                this.Q = true;
                                this.Z = null;
                                return false;
                            }
                            long j3 = this.U;
                            se3 se3Var8 = this.Z;
                            se3Var8.getClass();
                            this.U = Math.max(j3, se3Var8.e);
                            if (z) {
                                this.Z = null;
                            } else {
                                se3 se3Var9 = this.Z;
                                se3Var9.getClass();
                                se3Var9.clear();
                            }
                            return !this.c0;
                        }
                    }
                    z = true;
                    if (z) {
                    }
                    se3Var = this.Z;
                    se3Var.getClass();
                    if (se3Var.isEndOfStream()) {
                    }
                    se3Var2 = this.Z;
                    se3Var2.getClass();
                    if (!se3Var2.isEndOfStream()) {
                    }
                } else if (A != -3) {
                    ujd.a();
                    return false;
                }
            }
        }
        return false;
    }

    public final void M() {
        if (this.g0) {
            bx4 bx4Var = this.X;
            bx4Var.getClass();
            int f = om0.f(bx4Var);
            if (f != dd9.b(4, 0, 0, 0) && f != dd9.b(3, 0, 0, 0)) {
                throw e(new iy5("Provided decoder factory can't create decoder for format."), this.X, false, 4005);
            }
            pm0 pm0Var = this.Y;
            if (pm0Var != null) {
                pm0Var.release();
            }
            this.Y = new pm0(this.N.a);
            this.g0 = false;
        }
    }

    public final void N() {
        this.Z = null;
        this.V = (byte) 0;
        this.U = -9223372036854775807L;
        pm0 pm0Var = this.Y;
        if (pm0Var != null) {
            pm0Var.release();
            this.Y = null;
        }
    }

    @Override // nj0, hw8
    public final void d(int i, Object obj) {
        if (i == 15 || i != 23) {
            return;
        }
        this.a0 = (vd4) obj;
    }

    @Override // nj0
    public final String i() {
        return "ImageRenderer";
    }

    @Override // nj0
    public final boolean l() {
        return this.R;
    }

    @Override // nj0
    public final boolean m() {
        int i = this.W;
        if (i != 3) {
            return i == 0 && this.c0;
        }
        return true;
    }

    @Override // nj0
    public final void p() {
        this.X = null;
        this.S = vz5.c;
        this.P.clear();
        N();
    }

    @Override // nj0
    public final void r(boolean z, boolean z2) {
        this.W = z2 ? 1 : 0;
    }

    @Override // nj0
    public final void s(long j, boolean z, boolean z2) {
        this.W = Math.min(this.W, 1);
        this.R = false;
        this.Q = false;
        this.b0 = null;
        this.d0 = null;
        this.e0 = null;
        this.c0 = false;
        this.Z = null;
        pm0 pm0Var = this.Y;
        if (pm0Var != null) {
            pm0Var.flush();
        }
        this.P.clear();
    }

    @Override // nj0
    public final void t() {
        N();
    }

    @Override // nj0
    public final void v() {
        N();
        this.W = Math.min(this.W, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        if (r2 >= r6) goto L14;
     */
    @Override // nj0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(bx4[] bx4VarArr, long j, long j2, jc7 jc7Var) {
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
            arrayDeque.add(new vz5(this.U, j2));
            return;
        }
        this.S = new vz5(-9223372036854775807L, j2);
    }
}
