// default package

import android.graphics.Bitmap;
import android.os.Trace;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class wp5 extends vg0 {
    public final vj0 K;
    public final ea3 L;
    public final ArrayDeque M;
    public boolean N;
    public boolean O;
    public vp5 P;
    public long Q;
    public long R;
    public byte S;
    public int T;
    public np4 U;
    public wj0 V;
    public ea3 W;
    public g74 X;
    public Bitmap Y;
    public boolean Z;
    public td1 a0;
    public td1 b0;
    public int c0;
    public boolean d0;

    public wp5(vj0 vj0Var) {
        super(4);
        this.K = vj0Var;
        this.L = new ea3(0, 0);
        this.P = vp5.c;
        this.M = new ArrayDeque();
        this.R = -9223372036854775807L;
        this.Q = -9223372036854775807L;
        this.S = (byte) 0;
        this.T = 1;
    }

    @Override // vg0
    public final void B(long j, long j2) {
        if (this.O) {
            return;
        }
        if (this.U == null) {
            ao4 ao4Var = this.c;
            ao4Var.s();
            ea3 ea3Var = this.L;
            ea3Var.clear();
            int A = A(ao4Var, ea3Var, 2);
            if (A != -5) {
                if (A == -4) {
                    u0f.p(ea3Var.isEndOfStream());
                    this.N = true;
                    this.O = true;
                    return;
                }
                return;
            }
            np4 np4Var = (np4) ao4Var.c;
            np4Var.getClass();
            this.U = np4Var;
            this.d0 = true;
        }
        if (this.V == null) {
            M();
        }
        try {
            Trace.beginSection("drainAndFeedDecoder");
            while (K(j)) {
            }
            while (L(j)) {
            }
            Trace.endSection();
        } catch (io5 e) {
            throw e(e, null, false, 4003);
        }
    }

    @Override // vg0
    public final int G(np4 np4Var) {
        return vj0.f(np4Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x014c, code lost:
    
        if (r14 == ((r0 * r1.V) - 1)) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean K(long j) {
        Bitmap bitmap;
        Bitmap bitmap2 = this.Y;
        if ((bitmap2 == null || this.a0 != null) && (this.T != 0 || this.n == 2)) {
            ArrayDeque arrayDeque = this.M;
            if (bitmap2 == null) {
                this.V.getClass();
                uj0 uj0Var = (uj0) this.V.c();
                if (uj0Var != null) {
                    if (!uj0Var.isEndOfStream()) {
                        u0f.l(uj0Var.a, "Non-EOS buffer came back from the decoder without bitmap.");
                        this.Y = uj0Var.a;
                        uj0Var.release();
                    } else {
                        if (this.S == 3) {
                            N();
                            this.U.getClass();
                            M();
                            return false;
                        }
                        uj0Var.release();
                        if (arrayDeque.isEmpty()) {
                            this.O = true;
                            return false;
                        }
                    }
                }
            }
            if (this.Z && this.Y != null && this.a0 != null) {
                this.U.getClass();
                np4 np4Var = this.U;
                int i = np4Var.V;
                int i2 = np4Var.W;
                boolean z = ((i == 1 && i2 == 1) || i == -1 || i2 == -1) ? false : true;
                td1 td1Var = this.a0;
                if (((Bitmap) td1Var.c) == null) {
                    if (z) {
                        int i3 = td1Var.a;
                        this.Y.getClass();
                        int width = this.Y.getWidth();
                        np4 np4Var2 = this.U;
                        np4Var2.getClass();
                        int i4 = width / np4Var2.V;
                        int height = this.Y.getHeight();
                        np4 np4Var3 = this.U;
                        np4Var3.getClass();
                        int i5 = height / np4Var3.W;
                        int i6 = this.U.V;
                        bitmap = Bitmap.createBitmap(this.Y, (i3 % i6) * i4, (i3 / i6) * i5, i4, i5);
                    } else {
                        bitmap = this.Y;
                        bitmap.getClass();
                    }
                    td1Var.c = bitmap;
                }
                ((Bitmap) this.a0.c).getClass();
                long j2 = this.a0.b - j;
                boolean z2 = this.n == 2;
                int i7 = this.T;
                if (i7 != 0) {
                    if (i7 == 1) {
                        z2 = true;
                    } else {
                        if (i7 != 3) {
                            llb.c();
                            return false;
                        }
                        z2 = false;
                    }
                }
                if (z2 || j2 < 30000) {
                    g74 g74Var = this.X;
                    if (g74Var != null) {
                        long j3 = this.P.b;
                        this.U.getClass();
                        n74 n74Var = g74Var.a;
                        if (n74Var.V) {
                            n74Var.h.a(37).b();
                        }
                    }
                    long j4 = this.P.b;
                    td1 td1Var2 = this.a0;
                    td1Var2.getClass();
                    long j5 = td1Var2.b;
                    this.Q = j5;
                    while (!arrayDeque.isEmpty() && j5 >= ((vp5) arrayDeque.peek()).a) {
                        this.P = (vp5) arrayDeque.removeFirst();
                    }
                    this.T = 3;
                    if (z) {
                        td1 td1Var3 = this.a0;
                        td1Var3.getClass();
                        int i8 = td1Var3.a;
                        np4 np4Var4 = this.U;
                        np4Var4.getClass();
                        int i9 = np4Var4.W;
                        np4 np4Var5 = this.U;
                        np4Var5.getClass();
                    }
                    this.Y = null;
                    this.a0 = this.b0;
                    this.b0 = null;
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
        ea3 ea3Var;
        np4 np4Var;
        int i;
        ea3 ea3Var2;
        if (!this.Z || this.a0 == null) {
            ao4 ao4Var = this.c;
            ao4Var.s();
            wj0 wj0Var = this.V;
            if (wj0Var != null && this.S != 3 && !this.N) {
                ea3 ea3Var3 = this.W;
                if (ea3Var3 == null) {
                    ea3Var3 = (ea3) wj0Var.d();
                    this.W = ea3Var3;
                }
                ea3 ea3Var4 = ea3Var3;
                if (this.S == 2) {
                    ea3Var4.setFlags(4);
                    wj0 wj0Var2 = this.V;
                    wj0Var2.getClass();
                    wj0Var2.e(this.W);
                    this.W = null;
                    this.S = (byte) 3;
                    return false;
                }
                int A = A(ao4Var, ea3Var3, 0);
                if (A == -5) {
                    np4 np4Var2 = (np4) ao4Var.c;
                    np4Var2.getClass();
                    this.U = np4Var2;
                    this.d0 = true;
                    this.S = (byte) 2;
                    return true;
                }
                if (A == -4) {
                    this.W.d();
                    ByteBuffer byteBuffer = this.W.c;
                    if (byteBuffer == null || byteBuffer.remaining() <= 0) {
                        ea3 ea3Var5 = this.W;
                        ea3Var5.getClass();
                        if (!ea3Var5.isEndOfStream()) {
                            z = false;
                            if (z) {
                                ea3 ea3Var6 = this.W;
                                ea3Var6.getClass();
                                ea3Var6.a = this.U;
                                wj0 wj0Var3 = this.V;
                                wj0Var3.getClass();
                                ea3 ea3Var7 = this.W;
                                ea3Var7.getClass();
                                wj0Var3.e(ea3Var7);
                                this.c0 = 0;
                            }
                            ea3Var = this.W;
                            ea3Var.getClass();
                            if (ea3Var.isEndOfStream()) {
                                int i2 = this.c0;
                                long j2 = ea3Var.e;
                                td1 td1Var = new td1();
                                td1Var.a = i2;
                                td1Var.b = j2;
                                this.b0 = td1Var;
                                this.c0 = i2 + 1;
                                if (!this.Z) {
                                    boolean z2 = j2 - 30000 <= j && j <= 30000 + j2;
                                    td1 td1Var2 = this.a0;
                                    boolean z3 = td1Var2 != null && td1Var2.b <= j && j < j2;
                                    np4 np4Var3 = this.U;
                                    np4Var3.getClass();
                                    this.Z = z2 || z3 || (np4Var3.V == -1 || (i = (np4Var = this.U).W) == -1 || i2 == (i * np4Var.V) - 1);
                                    if (z3) {
                                    }
                                }
                                this.a0 = this.b0;
                                this.b0 = null;
                            } else {
                                this.Z = true;
                            }
                            ea3Var2 = this.W;
                            ea3Var2.getClass();
                            if (!ea3Var2.isEndOfStream()) {
                                this.N = true;
                                this.W = null;
                                return false;
                            }
                            long j3 = this.R;
                            ea3 ea3Var8 = this.W;
                            ea3Var8.getClass();
                            this.R = Math.max(j3, ea3Var8.e);
                            if (z) {
                                this.W = null;
                            } else {
                                ea3 ea3Var9 = this.W;
                                ea3Var9.getClass();
                                ea3Var9.clear();
                            }
                            return !this.Z;
                        }
                    }
                    z = true;
                    if (z) {
                    }
                    ea3Var = this.W;
                    ea3Var.getClass();
                    if (ea3Var.isEndOfStream()) {
                    }
                    ea3Var2 = this.W;
                    ea3Var2.getClass();
                    if (!ea3Var2.isEndOfStream()) {
                    }
                } else if (A != -3) {
                    llb.c();
                    return false;
                }
            }
        }
        return false;
    }

    public final void M() {
        if (this.d0) {
            np4 np4Var = this.U;
            np4Var.getClass();
            int f = vj0.f(np4Var);
            if (f != uv6.a(4, 0, 0, 0) && f != uv6.a(3, 0, 0, 0)) {
                throw e(new io5("Provided decoder factory can't create decoder for format."), this.U, false, 4005);
            }
            wj0 wj0Var = this.V;
            if (wj0Var != null) {
                wj0Var.release();
            }
            this.V = new wj0(this.K.a);
            this.d0 = false;
        }
    }

    public final void N() {
        this.W = null;
        this.S = (byte) 0;
        this.R = -9223372036854775807L;
        wj0 wj0Var = this.V;
        if (wj0Var != null) {
            wj0Var.release();
            this.V = null;
        }
    }

    @Override // vg0, vj8
    public final void d(int i, Object obj) {
        if (i == 15 || i != 23) {
            return;
        }
        this.X = (g74) obj;
    }

    @Override // vg0
    public final String l() {
        return "ImageRenderer";
    }

    @Override // vg0
    public final boolean n() {
        return this.O;
    }

    @Override // vg0
    public final boolean o() {
        int i = this.T;
        if (i != 3) {
            return i == 0 && this.Z;
        }
        return true;
    }

    @Override // vg0
    public final void q() {
        this.U = null;
        this.P = vp5.c;
        this.M.clear();
        N();
    }

    @Override // vg0
    public final void r(boolean z, boolean z2) {
        this.T = z2 ? 1 : 0;
    }

    @Override // vg0
    public final void s(long j, boolean z, boolean z2) {
        this.T = Math.min(this.T, 1);
        this.O = false;
        this.N = false;
        this.Y = null;
        this.a0 = null;
        this.b0 = null;
        this.Z = false;
        this.W = null;
        wj0 wj0Var = this.V;
        if (wj0Var != null) {
            wj0Var.flush();
        }
        this.M.clear();
    }

    @Override // vg0
    public final void t() {
        N();
    }

    @Override // vg0
    public final void v() {
        N();
        this.T = Math.min(this.T, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        if (r2 >= r6) goto L14;
     */
    @Override // vg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(np4[] np4VarArr, long j, long j2, a27 a27Var) {
        if (this.P.b != -9223372036854775807L) {
            ArrayDeque arrayDeque = this.M;
            if (arrayDeque.isEmpty()) {
                long j3 = this.R;
                if (j3 != -9223372036854775807L) {
                    long j4 = this.Q;
                    if (j4 != -9223372036854775807L) {
                    }
                }
            }
            arrayDeque.add(new vp5(this.R, j2));
            return;
        }
        this.P = new vp5(-9223372036854775807L, j2);
    }
}
