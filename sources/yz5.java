// default package

import android.graphics.Bitmap;
import android.os.Trace;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class yz5 extends nj0 {
    public final om0 N;
    public final te3 O;
    public final ArrayDeque P;
    public boolean Q;
    public boolean R;
    public xz5 S;
    public long T;
    public long U;
    public byte V;
    public int W;
    public cx4 X;
    public pm0 Y;
    public te3 Z;
    public wd4 a0;
    public Bitmap b0;
    public boolean c0;
    public qg1 d0;
    public qg1 e0;
    public int f0;
    public boolean g0;

    public yz5(om0 om0Var) {
        super(4);
        this.N = om0Var;
        this.O = new te3(0, 0);
        this.S = xz5.c;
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
            ti4 ti4Var = this.c;
            ti4Var.k();
            te3 te3Var = this.O;
            te3Var.clear();
            int A = A(ti4Var, te3Var, 2);
            if (A != -5) {
                if (A == -4) {
                    i4h.q(te3Var.isEndOfStream());
                    this.Q = true;
                    this.R = true;
                    return;
                }
                return;
            }
            cx4 cx4Var = (cx4) ti4Var.c;
            cx4Var.getClass();
            this.X = cx4Var;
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
        } catch (ky5 e) {
            throw e(e, null, false, 4003);
        }
    }

    @Override // nj0
    public final int G(cx4 cx4Var) {
        return om0.f(cx4Var);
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
                        i4h.l(nm0Var.a, "Non-EOS buffer came back from the decoder without bitmap.");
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
                cx4 cx4Var = this.X;
                int i = cx4Var.V;
                int i2 = cx4Var.W;
                boolean z = ((i == 1 && i2 == 1) || i == -1 || i2 == -1) ? false : true;
                qg1 qg1Var = this.d0;
                if (((Bitmap) qg1Var.c) == null) {
                    if (z) {
                        int i3 = qg1Var.a;
                        this.b0.getClass();
                        int width = this.b0.getWidth();
                        cx4 cx4Var2 = this.X;
                        cx4Var2.getClass();
                        int i4 = width / cx4Var2.V;
                        int height = this.b0.getHeight();
                        cx4 cx4Var3 = this.X;
                        cx4Var3.getClass();
                        int i5 = height / cx4Var3.W;
                        int i6 = this.X.V;
                        bitmap = Bitmap.createBitmap(this.b0, (i3 % i6) * i4, (i3 / i6) * i5, i4, i5);
                    } else {
                        bitmap = this.b0;
                        bitmap.getClass();
                    }
                    qg1Var.c = bitmap;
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
                            dld.a();
                            return false;
                        }
                        z2 = false;
                    }
                }
                if (z2 || j2 < 30000) {
                    wd4 wd4Var = this.a0;
                    if (wd4Var != null) {
                        long j3 = this.S.b;
                        this.X.getClass();
                        de4 de4Var = wd4Var.a;
                        if (de4Var.Y) {
                            de4Var.h.a(37).b();
                        }
                    }
                    long j4 = this.S.b;
                    qg1 qg1Var2 = this.d0;
                    qg1Var2.getClass();
                    long j5 = qg1Var2.b;
                    this.T = j5;
                    while (!arrayDeque.isEmpty() && j5 >= ((xz5) arrayDeque.peek()).a) {
                        this.S = (xz5) arrayDeque.removeFirst();
                    }
                    this.W = 3;
                    if (z) {
                        qg1 qg1Var3 = this.d0;
                        qg1Var3.getClass();
                        int i8 = qg1Var3.a;
                        cx4 cx4Var4 = this.X;
                        cx4Var4.getClass();
                        int i9 = cx4Var4.W;
                        cx4 cx4Var5 = this.X;
                        cx4Var5.getClass();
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
        te3 te3Var;
        cx4 cx4Var;
        int i;
        te3 te3Var2;
        if (!this.c0 || this.d0 == null) {
            ti4 ti4Var = this.c;
            ti4Var.k();
            pm0 pm0Var = this.Y;
            if (pm0Var != null && this.V != 3 && !this.Q) {
                te3 te3Var3 = this.Z;
                if (te3Var3 == null) {
                    te3Var3 = (te3) pm0Var.d();
                    this.Z = te3Var3;
                }
                te3 te3Var4 = te3Var3;
                if (this.V == 2) {
                    te3Var4.setFlags(4);
                    pm0 pm0Var2 = this.Y;
                    pm0Var2.getClass();
                    pm0Var2.e(this.Z);
                    this.Z = null;
                    this.V = (byte) 3;
                    return false;
                }
                int A = A(ti4Var, te3Var3, 0);
                if (A == -5) {
                    cx4 cx4Var2 = (cx4) ti4Var.c;
                    cx4Var2.getClass();
                    this.X = cx4Var2;
                    this.g0 = true;
                    this.V = (byte) 2;
                    return true;
                }
                if (A == -4) {
                    this.Z.c();
                    ByteBuffer byteBuffer = this.Z.c;
                    if (byteBuffer == null || byteBuffer.remaining() <= 0) {
                        te3 te3Var5 = this.Z;
                        te3Var5.getClass();
                        if (!te3Var5.isEndOfStream()) {
                            z = false;
                            if (z) {
                                te3 te3Var6 = this.Z;
                                te3Var6.getClass();
                                te3Var6.a = this.X;
                                pm0 pm0Var3 = this.Y;
                                pm0Var3.getClass();
                                te3 te3Var7 = this.Z;
                                te3Var7.getClass();
                                pm0Var3.e(te3Var7);
                                this.f0 = 0;
                            }
                            te3Var = this.Z;
                            te3Var.getClass();
                            if (te3Var.isEndOfStream()) {
                                int i2 = this.f0;
                                long j2 = te3Var.e;
                                qg1 qg1Var = new qg1();
                                qg1Var.a = i2;
                                qg1Var.b = j2;
                                this.e0 = qg1Var;
                                this.f0 = i2 + 1;
                                if (!this.c0) {
                                    boolean z2 = j2 - 30000 <= j && j <= 30000 + j2;
                                    qg1 qg1Var2 = this.d0;
                                    boolean z3 = qg1Var2 != null && qg1Var2.b <= j && j < j2;
                                    cx4 cx4Var3 = this.X;
                                    cx4Var3.getClass();
                                    this.c0 = z2 || z3 || (cx4Var3.V == -1 || (i = (cx4Var = this.X).W) == -1 || i2 == (i * cx4Var.V) - 1);
                                    if (z3) {
                                    }
                                }
                                this.d0 = this.e0;
                                this.e0 = null;
                            } else {
                                this.c0 = true;
                            }
                            te3Var2 = this.Z;
                            te3Var2.getClass();
                            if (!te3Var2.isEndOfStream()) {
                                this.Q = true;
                                this.Z = null;
                                return false;
                            }
                            long j3 = this.U;
                            te3 te3Var8 = this.Z;
                            te3Var8.getClass();
                            this.U = Math.max(j3, te3Var8.e);
                            if (z) {
                                this.Z = null;
                            } else {
                                te3 te3Var9 = this.Z;
                                te3Var9.getClass();
                                te3Var9.clear();
                            }
                            return !this.c0;
                        }
                    }
                    z = true;
                    if (z) {
                    }
                    te3Var = this.Z;
                    te3Var.getClass();
                    if (te3Var.isEndOfStream()) {
                    }
                    te3Var2 = this.Z;
                    te3Var2.getClass();
                    if (!te3Var2.isEndOfStream()) {
                    }
                } else if (A != -3) {
                    dld.a();
                    return false;
                }
            }
        }
        return false;
    }

    public final void M() {
        if (this.g0) {
            cx4 cx4Var = this.X;
            cx4Var.getClass();
            int f = om0.f(cx4Var);
            if (f != de9.b(4, 0, 0, 0) && f != de9.b(3, 0, 0, 0)) {
                throw e(new ky5("Provided decoder factory can't create decoder for format."), this.X, false, 4005);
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

    @Override // nj0, hx8
    public final void d(int i, Object obj) {
        if (i == 15 || i != 23) {
            return;
        }
        this.a0 = (wd4) obj;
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
        this.S = xz5.c;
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
    public final void y(cx4[] cx4VarArr, long j, long j2, xc7 xc7Var) {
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
            arrayDeque.add(new xz5(this.U, j2));
            return;
        }
        this.S = new xz5(-9223372036854775807L, j2);
    }
}
