// default package

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class vz6 extends nj0 {
    public static final byte[] c1 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public byte E0;
    public byte F0;
    public byte G0;
    public boolean H0;
    public boolean I0;
    public boolean J0;
    public long K0;
    public long L0;
    public boolean M0;
    public final Context N;
    public boolean N0;
    public final nz6 O;
    public boolean O0;
    public final se3 P;
    public boolean P0;
    public final se3 Q;
    public bd4 Q0;
    public final se3 R;
    public pe3 R0;
    public final sj0 S;
    public uz6 S0;
    public final MediaCodec.BufferInfo T;
    public long T0;
    public final ArrayDeque U;
    public boolean U0;
    public final q68 V;
    public boolean V0;
    public final AtomicInteger W;
    public boolean W0;
    public bx4 X;
    public long X0;
    public bx4 Y;
    public long Y0;
    public yx3 Z;
    public xo2 Z0;
    public yx3 a0;
    public xo2 a1;
    public wd4 b0;
    public d16 b1;
    public MediaCrypto c0;
    public float d0;
    public float e0;
    public oz6 f0;
    public bx4 g0;
    public MediaFormat h0;
    public boolean i0;
    public float j0;
    public ArrayDeque k0;
    public tz6 l0;
    public sz6 m0;
    public byte n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public boolean s0;
    public long t0;
    public boolean u0;
    public long v0;
    public int w0;
    public int x0;
    public ByteBuffer y0;
    public boolean z0;

    public vz6(Context context, int i, nz6 nz6Var) {
        super(i);
        this.N = context.getApplicationContext();
        this.O = nz6Var;
        this.W = new AtomicInteger();
        this.P = new se3(0, 0);
        this.Q = new se3(0, 0);
        this.R = new se3(2, 0);
        sj0 sj0Var = new sj0(2, 0);
        sj0Var.w = (byte) 32;
        this.S = sj0Var;
        this.T = new MediaCodec.BufferInfo();
        this.d0 = 1.0f;
        this.e0 = 1.0f;
        this.U = new ArrayDeque();
        this.S0 = uz6.i;
        sj0Var.b(0);
        sj0Var.c.order(ByteOrder.nativeOrder());
        q68 q68Var = new q68();
        q68Var.a = f50.a;
        q68Var.c = 0;
        q68Var.b = 2;
        this.V = q68Var;
        this.j0 = -1.0f;
        this.n0 = (byte) 0;
        this.E0 = (byte) 0;
        this.w0 = -1;
        this.x0 = -1;
        this.v0 = -9223372036854775807L;
        this.K0 = -9223372036854775807L;
        this.L0 = -9223372036854775807L;
        this.T0 = -9223372036854775807L;
        this.t0 = -9223372036854775807L;
        this.F0 = (byte) 0;
        this.G0 = (byte) 0;
        this.R0 = new pe3();
        this.W0 = false;
        this.X0 = 0L;
        this.Y0 = -9223372036854775807L;
        int i2 = d16.c;
        this.b1 = bq9.s;
        xo2 xo2Var = xo2.b;
        this.Z0 = xo2Var;
        this.a1 = xo2Var;
    }

    public boolean A0(se3 se3Var) {
        return false;
    }

    @Override // nj0
    public void B(long j, long j2) {
        boolean z = false;
        if (this.P0) {
            this.P0 = false;
            q0();
        }
        bd4 bd4Var = this.Q0;
        if (bd4Var != null) {
            this.Q0 = null;
            throw bd4Var;
        }
        try {
            if (this.N0) {
                u0();
                return;
            }
            if (this.X != null || s0(2)) {
                d0();
                if (this.A0) {
                    Trace.beginSection("bypassRender");
                    while (L(j, j2)) {
                    }
                    Trace.endSection();
                } else if (this.f0 != null) {
                    this.h.getClass();
                    SystemClock.elapsedRealtime();
                    Trace.beginSection("drainAndFeed");
                    while (P(j, j2)) {
                    }
                    while (Q()) {
                    }
                    Trace.endSection();
                } else {
                    this.R0.d += F(j);
                    s0(1);
                }
                synchronized (this.R0) {
                }
            }
        } catch (MediaCodec.CryptoException e) {
            throw e(e, this.X, false, ufe.C(e.getErrorCode()));
        } catch (IllegalStateException e2) {
            boolean z2 = e2 instanceof MediaCodec.CodecException;
            if (!z2) {
                StackTraceElement[] stackTrace = e2.getStackTrace();
                if (stackTrace.length <= 0 || !stackTrace[0].getClassName().equals("android.media.MediaCodec")) {
                    throw e2;
                }
            }
            g0(e2);
            if (z2 && ((MediaCodec.CodecException) e2).isRecoverable()) {
                z = true;
            }
            if (z) {
                t0();
            }
            rz6 N = N(e2, this.m0);
            throw e(N, this.X, z, N.a == 1101 ? 4006 : 4003);
        }
    }

    public boolean B0() {
        return this.H0;
    }

    public boolean C0(sz6 sz6Var) {
        return true;
    }

    public boolean D0() {
        byte b = this.G0;
        if (b == 3 || ((this.o0 && !this.J0) || (this.p0 && (this.I0 || this.F0 == 1)))) {
            return true;
        }
        if (b != 2) {
            return false;
        }
        try {
            H0();
            return false;
        } catch (bd4 e) {
            flf.h("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
            return true;
        }
    }

    @Override // nj0
    public void E(float f, float f2) {
        this.d0 = f;
        this.e0 = f2;
        G0(this.g0);
    }

    public boolean E0(bx4 bx4Var) {
        return false;
    }

    public abstract int F0(bx4 bx4Var);

    @Override // nj0
    public final int G(bx4 bx4Var) {
        try {
            return F0(bx4Var);
        } catch (yz6 e) {
            throw this.e(e, bx4Var, false, 4002);
        }
    }

    public final void G0(bx4 bx4Var) {
        if (this.f0 == null || this.G0 == 3 || this.n == 0) {
            return;
        }
        float f = this.e0;
        bx4Var.getClass();
        bx4[] bx4VarArr = this.s;
        bx4VarArr.getClass();
        float V = V(f, bx4Var, bx4VarArr);
        float f2 = this.j0;
        if (f2 == V || V == -1.0f) {
            return;
        }
        if (f2 != -1.0f || V > 0.0f) {
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", V);
            oz6 oz6Var = this.f0;
            oz6Var.getClass();
            oz6Var.setParameters(bundle);
            this.j0 = V;
        }
    }

    @Override // nj0
    public final int H() {
        return 8;
    }

    public final void H0() {
        yx3 yx3Var = this.a0;
        yx3Var.getClass();
        o05 h = yx3Var.h();
        if (h != null) {
            try {
                MediaCrypto mediaCrypto = this.c0;
                mediaCrypto.getClass();
                mediaCrypto.setMediaDrmSession(h.b);
            } catch (MediaCryptoException e) {
                throw e(e, this.X, false, 6006);
            }
        }
        y0(this.a0);
        this.F0 = (byte) 0;
        this.G0 = (byte) 0;
    }

    public final void I0(long j) {
        bx4 bx4Var = (bx4) this.S0.d.n(j);
        if (bx4Var == null && this.U0 && this.h0 != null) {
            bx4Var = (bx4) this.S0.d.m();
        }
        if (bx4Var != null) {
            this.Y = bx4Var;
        } else if (!this.i0 || (bx4Var = this.Y) == null) {
            return;
        }
        l0(bx4Var, this.h0);
        this.i0 = false;
        this.U0 = false;
    }

    public final void K(MediaFormat mediaFormat) {
        if (Build.VERSION.SDK_INT >= 29) {
            for (Map.Entry entry : this.Z0.a.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value == null) {
                    mediaFormat.setString(str, null);
                } else if (value instanceof Integer) {
                    mediaFormat.setInteger(str, ((Integer) value).intValue());
                } else if (value instanceof Long) {
                    mediaFormat.setLong(str, ((Long) value).longValue());
                } else if (value instanceof Float) {
                    mediaFormat.setFloat(str, ((Float) value).floatValue());
                } else if (value instanceof String) {
                    mediaFormat.setString(str, (String) value);
                } else if (value instanceof ByteBuffer) {
                    mediaFormat.setByteBuffer(str, (ByteBuffer) value);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    public final boolean L(long j, long j2) {
        sj0 sj0Var;
        int i;
        int i2;
        int i3;
        v2h.q(!this.N0);
        sj0 sj0Var2 = this.S;
        if (sj0Var2.f()) {
            ByteBuffer byteBuffer = sj0Var2.c;
            int i4 = this.x0;
            int i5 = sj0Var2.s;
            long j3 = sj0Var2.e;
            boolean c0 = c0(this.x, sj0Var2.r);
            boolean isEndOfStream = sj0Var2.isEndOfStream();
            bx4 bx4Var = this.Y;
            bx4Var.getClass();
            sj0Var = sj0Var2;
            if (r0(j, j2, null, byteBuffer, i4, 0, i5, j3, c0, isEndOfStream, bx4Var)) {
                n0(sj0Var.r);
                sj0Var.clear();
            }
        }
        sj0Var = sj0Var2;
        if (this.M0) {
            this.N0 = true;
            return false;
        }
        ?? r1 = 0;
        boolean z = this.B0;
        se3 se3Var = this.R;
        if (z) {
            v2h.q(sj0Var.e(se3Var));
            this.B0 = false;
        }
        if (this.C0) {
            if (sj0Var.f()) {
                return true;
            }
            this.A0 = false;
            v0();
            this.C0 = false;
            d0();
            if (!this.A0) {
                return false;
            }
        }
        v2h.q(!this.M0);
        si4 si4Var = this.c;
        si4Var.k();
        se3Var.clear();
        while (true) {
            se3Var.clear();
            int A = A(si4Var, se3Var, r1);
            if (A == -5) {
                k0(si4Var);
                break;
            }
            if (A != -4) {
                if (A != -3) {
                    ujd.a();
                    return r1;
                }
                if (j()) {
                    Y().h = this.K0;
                }
            } else {
                if (se3Var.isEndOfStream()) {
                    this.M0 = true;
                    Y().h = this.K0;
                    break;
                }
                this.K0 = Math.max(this.K0, se3Var.e);
                if (j() || this.Q.isLastSample()) {
                    Y().h = this.K0;
                }
                byte[] bArr = null;
                if (this.O0) {
                    bx4 bx4Var2 = this.X;
                    bx4Var2.getClass();
                    this.Y = bx4Var2;
                    if (Objects.equals(bx4Var2.t, "audio/opus") && !this.Y.w.isEmpty()) {
                        byte[] bArr2 = (byte[]) this.Y.w.get(r1);
                        int i6 = ((bArr2[11] & 255) << 8) | (bArr2[10] & 255);
                        ax4 a = this.Y.a();
                        a.Q = i6;
                        this.Y = new bx4(a);
                    }
                    l0(this.Y, null);
                    this.O0 = r1;
                }
                se3Var.c();
                bx4 bx4Var3 = this.Y;
                if (bx4Var3 != null && Objects.equals(bx4Var3.t, "audio/opus")) {
                    if (se3Var.hasSupplementalData()) {
                        se3Var.a = this.Y;
                        a0(se3Var);
                    }
                    if (this.x - se3Var.e <= 80000) {
                        List list = this.Y.w;
                        se3Var.c.getClass();
                        if (se3Var.c.limit() - se3Var.c.position() != 0) {
                            q68 q68Var = this.V;
                            if (q68Var.b == 2 && (list.size() == 1 || list.size() == 3)) {
                                bArr = (byte[]) list.get(r1);
                            }
                            ByteBuffer byteBuffer2 = se3Var.c;
                            int position = byteBuffer2.position();
                            int limit = byteBuffer2.limit();
                            int i7 = limit - position;
                            int i8 = (i7 + q28.d4) / q28.d4;
                            int i9 = i8 + 27 + i7;
                            if (q68Var.b == 2) {
                                i = bArr != null ? bArr.length + 28 : 47;
                                i9 = i + 44 + i9;
                            } else {
                                i = r1;
                            }
                            if (q68Var.a.capacity() < i9) {
                                q68Var.a = ByteBuffer.allocate(i9).order(ByteOrder.LITTLE_ENDIAN);
                            } else {
                                q68Var.a.clear();
                            }
                            ByteBuffer byteBuffer3 = q68Var.a;
                            if (q68Var.b == 2) {
                                if (bArr != null) {
                                    q68.d(byteBuffer3, 0L, 0, 1, true);
                                    i3 = limit;
                                    byteBuffer3.put(z8h.a(bArr.length));
                                    byteBuffer3.put(bArr);
                                    i2 = position;
                                    byteBuffer3.putInt(22, ufe.q(byteBuffer3.arrayOffset(), bArr.length + 28, 0, byteBuffer3.array()));
                                    byteBuffer3.position(bArr.length + 28);
                                } else {
                                    i2 = position;
                                    i3 = limit;
                                    byteBuffer3.put(q68.d);
                                }
                                byteBuffer3.put(q68.e);
                            } else {
                                i2 = position;
                                i3 = limit;
                            }
                            int b = q68Var.c + ((int) ((t1h.b(byteBuffer2.get(0), byteBuffer2.limit() > 1 ? byteBuffer2.get(1) : (byte) 0) * 48000) / 1000000));
                            q68Var.c = b;
                            q68.d(byteBuffer3, b, q68Var.b, i8, false);
                            for (int i10 = 0; i10 < i8; i10++) {
                                if (i7 >= 255) {
                                    byteBuffer3.put((byte) -1);
                                    i7 -= 255;
                                } else {
                                    byteBuffer3.put((byte) i7);
                                    i7 = 0;
                                }
                            }
                            int i11 = i3;
                            for (int i12 = i2; i12 < i11; i12++) {
                                byteBuffer3.put(byteBuffer2.get(i12));
                            }
                            byteBuffer2.position(byteBuffer2.limit());
                            byteBuffer3.flip();
                            if (q68Var.b == 2) {
                                byteBuffer3.putInt(i + 66, ufe.q(byteBuffer3.arrayOffset() + i + 44, byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                            } else {
                                byteBuffer3.putInt(22, ufe.q(byteBuffer3.arrayOffset(), byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                            }
                            q68Var.b++;
                            q68Var.a = byteBuffer3;
                            se3Var.clear();
                            se3Var.b(q68Var.a.remaining());
                            se3Var.c.put(q68Var.a);
                            se3Var.c();
                        }
                    }
                }
                if (sj0Var.f()) {
                    long j4 = this.x;
                    if (c0(j4, sj0Var.r) != c0(j4, se3Var.e)) {
                        break;
                    }
                }
                if (!sj0Var.e(se3Var)) {
                    break;
                }
                r1 = 0;
            }
        }
        this.B0 = true;
        if (sj0Var.f()) {
            sj0Var.c();
        }
        return sj0Var.f() || this.M0 || this.C0;
    }

    public abstract we3 M(sz6 sz6Var, bx4 bx4Var, bx4 bx4Var2, boolean z);

    public rz6 N(IllegalStateException illegalStateException, sz6 sz6Var) {
        return new rz6(illegalStateException, sz6Var);
    }

    public final boolean O() {
        if (!this.H0) {
            H0();
            return true;
        }
        this.F0 = (byte) 1;
        if (D0()) {
            this.G0 = (byte) 3;
            return false;
        }
        this.G0 = (byte) 2;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean P(long j, long j2) {
        boolean z;
        boolean z2;
        boolean z3;
        ByteBuffer byteBuffer;
        int i;
        int i2;
        long j3;
        bx4 bx4Var;
        oz6 oz6Var = this.f0;
        oz6Var.getClass();
        int i3 = this.x0;
        MediaCodec.BufferInfo bufferInfo = this.T;
        if (i3 < 0) {
            int m = oz6Var.m(bufferInfo);
            if (m < 0) {
                if (m != -2) {
                    if (this.s0 && (this.M0 || this.F0 == 2)) {
                        q0();
                    }
                    long j4 = this.t0;
                    if (j4 != -9223372036854775807L) {
                        long j5 = j4 + 100;
                        this.h.getClass();
                        if (j5 < System.currentTimeMillis()) {
                            q0();
                            return false;
                        }
                    }
                    return false;
                }
                this.J0 = true;
                oz6 oz6Var2 = this.f0;
                oz6Var2.getClass();
                MediaFormat outputFormat = oz6Var2.getOutputFormat();
                if (this.n0 != 0 && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
                    this.r0 = true;
                    return true;
                }
                if (Build.VERSION.SDK_INT >= 29 && !this.b1.isEmpty()) {
                    xo2 xo2Var = new xo2((HashMap) xo2.a(outputFormat, this.b1).b);
                    if (!xo2Var.equals(this.a1)) {
                        this.a1 = xo2Var;
                        i0(xo2Var);
                    }
                }
                this.h0 = outputFormat;
                this.i0 = true;
                return true;
            }
            long j6 = this.Y0;
            this.z0 = j6 != -9223372036854775807L && bufferInfo.presentationTimeUs <= j6;
            bufferInfo.presentationTimeUs -= this.X0;
            if (this.r0) {
                this.r0 = false;
                oz6Var.i(m);
                return true;
            }
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                q0();
                return false;
            }
            this.x0 = m;
            ByteBuffer outputBuffer = oz6Var.getOutputBuffer(m);
            this.y0 = outputBuffer;
            if (outputBuffer != null) {
                outputBuffer.position(bufferInfo.offset);
                this.y0.limit(bufferInfo.offset + bufferInfo.size);
            }
            I0(bufferInfo.presentationTimeUs);
        }
        uz6 uz6Var = this.S0;
        uz6 uz6Var2 = uz6.i;
        if ((uz6Var.f & 1) != 0) {
            long j7 = uz6Var.e;
            if (j7 != -9223372036854775807L && bufferInfo.presentationTimeUs - uz6Var.c >= j7) {
                z = true;
                z2 = !this.z0 || this.W0 || bufferInfo.presentationTimeUs < this.x || z;
                long j8 = uz6Var.h;
                z3 = j8 == -9223372036854775807L && j8 <= bufferInfo.presentationTimeUs && !z;
                byteBuffer = this.y0;
                i = this.x0;
                i2 = bufferInfo.flags;
                j3 = bufferInfo.presentationTimeUs;
                bx4Var = this.Y;
                bx4Var.getClass();
                if (r0(j, j2, oz6Var, byteBuffer, i, i2, 1, j3, z2, z3, bx4Var)) {
                    return false;
                }
                n0(bufferInfo.presentationTimeUs);
                boolean z4 = (bufferInfo.flags & 4) != 0;
                if (!z4 && this.I0 && z3) {
                    this.h.getClass();
                    this.t0 = System.currentTimeMillis();
                }
                this.x0 = -1;
                this.y0 = null;
                if (!z4) {
                    return true;
                }
                q0();
                return false;
            }
        }
        z = false;
        if (this.z0) {
        }
        long j82 = uz6Var.h;
        if (j82 == -9223372036854775807L) {
        }
        byteBuffer = this.y0;
        i = this.x0;
        i2 = bufferInfo.flags;
        j3 = bufferInfo.presentationTimeUs;
        bx4Var = this.Y;
        bx4Var.getClass();
        if (r0(j, j2, oz6Var, byteBuffer, i, i2, 1, j3, z2, z3, bx4Var)) {
        }
    }

    public final boolean Q() {
        uz6 Y = Y();
        v9a v9aVar = this.r;
        v9aVar.getClass();
        Y.f = v9aVar.a();
        oz6 oz6Var = this.f0;
        if (oz6Var != null && this.F0 != 2 && !this.M0) {
            int i = this.w0;
            se3 se3Var = this.Q;
            if (i < 0) {
                int l = oz6Var.l();
                this.w0 = l;
                if (l >= 0) {
                    se3Var.c = oz6Var.getInputBuffer(l);
                    se3Var.clear();
                }
            }
            if (this.F0 == 1) {
                if (!this.s0) {
                    this.I0 = true;
                    oz6Var.h(this.w0, 0, 4, 0L);
                    this.w0 = -1;
                    se3Var.c = null;
                }
                this.F0 = (byte) 2;
                return false;
            }
            if (this.q0) {
                this.q0 = false;
                ByteBuffer byteBuffer = se3Var.c;
                byteBuffer.getClass();
                byteBuffer.put(c1);
                oz6Var.h(this.w0, 38, 0, 0L);
                this.w0 = -1;
                se3Var.c = null;
                this.H0 = true;
                return true;
            }
            if (this.E0 == 1) {
                int i2 = 0;
                while (true) {
                    bx4 bx4Var = this.g0;
                    bx4Var.getClass();
                    if (i2 >= bx4Var.w.size()) {
                        break;
                    }
                    byte[] bArr = (byte[]) this.g0.w.get(i2);
                    ByteBuffer byteBuffer2 = se3Var.c;
                    byteBuffer2.getClass();
                    byteBuffer2.put(bArr);
                    i2++;
                }
                this.E0 = (byte) 2;
            }
            ByteBuffer byteBuffer3 = se3Var.c;
            byteBuffer3.getClass();
            int position = byteBuffer3.position();
            si4 si4Var = this.c;
            si4Var.k();
            try {
                oz6Var.o(new rt6(this, si4Var, (byte) 4));
                int i3 = this.W.get();
                if (i3 == -3) {
                    if (j()) {
                        uz6 Y2 = Y();
                        uz6 Y3 = Y();
                        uz6 uz6Var = uz6.i;
                        Y2.h = (Y3.f & 1) != 0 ? this.L0 : this.K0;
                        return false;
                    }
                } else {
                    if (i3 == -5) {
                        if (this.E0 == 2) {
                            se3Var.clear();
                            this.E0 = (byte) 1;
                        }
                        k0(si4Var);
                        return true;
                    }
                    if (!se3Var.isEndOfStream()) {
                        if (this.H0 || se3Var.isKeyFrame()) {
                            long j = se3Var.e;
                            if (!A0(se3Var)) {
                                boolean flag = se3Var.getFlag(TLObject.FLAG_30);
                                if (flag) {
                                    y83 y83Var = se3Var.b;
                                    if (position == 0) {
                                        y83Var.getClass();
                                    } else {
                                        int[] iArr = y83Var.d;
                                        if (iArr == null) {
                                            iArr = new int[1];
                                            y83Var.d = iArr;
                                            y83Var.i.numBytesOfClearData = iArr;
                                        }
                                        iArr[0] = iArr[0] + position;
                                    }
                                }
                                if (this.O0) {
                                    uz6 Y4 = Y();
                                    hs hsVar = Y4.d;
                                    bx4 bx4Var2 = this.X;
                                    bx4Var2.getClass();
                                    hsVar.b(j, bx4Var2);
                                    Y4.g = true;
                                    this.O0 = false;
                                }
                                if (this.W0) {
                                    long j2 = this.K0;
                                    long j3 = this.X0;
                                    this.Y0 = j2 + j3;
                                    if (j <= j2) {
                                        this.X0 = (j2 - j) + 1 + j3;
                                    }
                                    this.K0 = j;
                                    this.L0 = j;
                                    this.W0 = false;
                                }
                                this.K0 = Math.max(this.K0, j);
                                long j4 = this.L;
                                if (j4 == -9223372036854775807L || j - Y().c < j4) {
                                    this.L0 = Math.max(this.L0, j);
                                }
                                if (j() || se3Var.isLastSample()) {
                                    uz6 Y5 = Y();
                                    uz6 Y6 = Y();
                                    uz6 uz6Var2 = uz6.i;
                                    Y5.h = (Y6.f & 1) != 0 ? this.L0 : this.K0;
                                }
                                se3Var.c();
                                if (se3Var.hasSupplementalData()) {
                                    a0(se3Var);
                                }
                                p0(se3Var);
                                int U = U(se3Var);
                                long j5 = j + this.X0;
                                int i4 = this.w0;
                                if (flag) {
                                    oz6Var.c(i4, se3Var.b, j5, U);
                                } else {
                                    ByteBuffer byteBuffer4 = se3Var.c;
                                    byteBuffer4.getClass();
                                    oz6Var.h(i4, byteBuffer4.limit(), U, j5);
                                }
                                this.w0 = -1;
                                se3Var.c = null;
                                this.H0 = true;
                                this.E0 = (byte) 0;
                                this.R0.c++;
                                return true;
                            }
                        } else {
                            se3Var.clear();
                            this.R0.d++;
                            if (this.E0 == 2) {
                                this.E0 = (byte) 1;
                                return true;
                            }
                        }
                        return true;
                    }
                    uz6 Y7 = Y();
                    uz6 Y8 = Y();
                    uz6 uz6Var3 = uz6.i;
                    Y7.h = (Y8.f & 1) != 0 ? this.L0 : this.K0;
                    if (this.E0 == 2) {
                        se3Var.clear();
                        this.E0 = (byte) 1;
                    }
                    this.M0 = true;
                    if (!this.H0) {
                        q0();
                        return false;
                    }
                    if (!this.s0) {
                        this.I0 = true;
                        oz6Var.h(this.w0, 0, 4, 0L);
                        this.w0 = -1;
                        se3Var.c = null;
                        return false;
                    }
                }
            } catch (re3 e) {
                g0(e);
                s0(0);
                R();
                return true;
            }
        }
        return false;
    }

    public final void R() {
        try {
            oz6 oz6Var = this.f0;
            oz6Var.getClass();
            oz6Var.flush();
        } finally {
            w0();
        }
    }

    public final boolean S() {
        if (this.f0 != null) {
            if (D0()) {
                t0();
                return true;
            }
            if (B0()) {
                R();
                return false;
            }
            if (this.H0) {
                this.W0 = true;
            }
        }
        return false;
    }

    public final List T(boolean z) {
        bx4 bx4Var = this.X;
        bx4Var.getClass();
        ArrayList W = W(bx4Var, z);
        if (!W.isEmpty() || !z) {
            return W;
        }
        ArrayList W2 = W(bx4Var, false);
        if (!W2.isEmpty()) {
            flf.g("MediaCodecRenderer", "Drm session requires secure decoder for " + bx4Var.t + ", but no secure decoder available. Trying to proceed with " + W2 + ".");
        }
        return W2;
    }

    public int U(se3 se3Var) {
        return 0;
    }

    public float V(float f, bx4 bx4Var, bx4[] bx4VarArr) {
        MediaFormat mediaFormat;
        int i = -1;
        for (bx4 bx4Var2 : bx4VarArr) {
            int i2 = bx4Var2.P;
            if (i2 != -1) {
                i = Math.max(i, i2);
            }
        }
        if (i == -1 && (mediaFormat = this.h0) != null && mediaFormat.containsKey("sample-rate")) {
            i = mediaFormat.getInteger("sample-rate");
        }
        if (i == -1) {
            return -1.0f;
        }
        return i * f;
    }

    public abstract ArrayList W(bx4 bx4Var, boolean z);

    public long X(long j, long j2, boolean z) {
        return super.g(j, j2);
    }

    public final uz6 Y() {
        ArrayDeque arrayDeque = this.U;
        return !arrayDeque.isEmpty() ? (uz6) arrayDeque.getLast() : this.S0;
    }

    public abstract dr Z(sz6 sz6Var, bx4 bx4Var, MediaCrypto mediaCrypto, float f);

    public abstract void a0(se3 se3Var);

    /* JADX WARN: Removed duplicated region for block: B:27:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0195  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0(sz6 sz6Var, MediaCrypto mediaCrypto) {
        byte b;
        this.m0 = sz6Var;
        bx4 bx4Var = this.X;
        bx4Var.getClass();
        String str = sz6Var.a;
        float f = this.e0;
        bx4[] bx4VarArr = this.s;
        bx4VarArr.getClass();
        float V = V(f, bx4Var, bx4VarArr);
        if (V <= 0.0f) {
            V = -1.0f;
        }
        this.h.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        dr Z = Z(sz6Var, bx4Var, mediaCrypto, V);
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            ew8 ew8Var = this.f;
            ew8Var.getClass();
            k00.A(Z, ew8Var);
        }
        try {
            Trace.beginSection("createCodec:" + str);
            oz6 b2 = this.O.b(Z);
            this.f0 = b2;
            this.u0 = b2.n(new gk3((Object) this, (byte) 23));
            Trace.endSection();
            this.h.getClass();
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (!sz6Var.e(this.N, bx4Var)) {
                String d = bx4.d(bx4Var);
                Locale locale = Locale.US;
                flf.g("MediaCodecRenderer", w50.j("Format exceeds selected codec's capabilities [", d, ", ", str, "]"));
            }
            this.j0 = V;
            this.g0 = bx4Var;
            HashSet hashSet = y57.a;
            boolean z = false;
            if (i <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
                String str2 = Build.MODEL;
                if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                    b = 2;
                    this.n0 = b;
                    this.o0 = i != 29 && "c2.android.aac.decoder".equals(str);
                    this.p0 = i != 23 && "OMX.google.vorbis.decoder".equals(str);
                    String str3 = sz6Var.a;
                    if ((i <= 25 && "OMX.rk.video_decoder.avc".equals(str3)) || ((i <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str3) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str3) || "OMX.bcm.vdec.avc.tunnel".equals(str3) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str3) || "OMX.bcm.vdec.hevc.tunnel".equals(str3) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str3))) || ("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && sz6Var.f))) {
                        z = true;
                    }
                    this.s0 = z;
                    this.f0.getClass();
                    if (this.n == 2) {
                        this.h.getClass();
                        this.v0 = SystemClock.elapsedRealtime() + 1000;
                    }
                    this.R0.a++;
                    long j = elapsedRealtime2 - elapsedRealtime;
                    if (i >= 31 && !this.b1.isEmpty()) {
                        oz6 oz6Var = this.f0;
                        oz6Var.getClass();
                        oz6Var.r(new ArrayList(this.b1));
                    }
                    h0(elapsedRealtime2, j, str);
                }
            }
            if (i < 24 && ("OMX.Nvidia.h264.decode".equals(str) || "OMX.Nvidia.h264.decode.secure".equals(str))) {
                String str4 = Build.DEVICE;
                if ("flounder".equals(str4) || "flounder_lte".equals(str4) || "grouper".equals(str4) || "tilapia".equals(str4)) {
                    b = 1;
                    this.n0 = b;
                    this.o0 = i != 29 && "c2.android.aac.decoder".equals(str);
                    this.p0 = i != 23 && "OMX.google.vorbis.decoder".equals(str);
                    String str32 = sz6Var.a;
                    if (i <= 25) {
                        z = true;
                        this.s0 = z;
                        this.f0.getClass();
                        if (this.n == 2) {
                        }
                        this.R0.a++;
                        long j2 = elapsedRealtime2 - elapsedRealtime;
                        if (i >= 31) {
                            oz6 oz6Var2 = this.f0;
                            oz6Var2.getClass();
                            oz6Var2.r(new ArrayList(this.b1));
                        }
                        h0(elapsedRealtime2, j2, str);
                    }
                    z = true;
                    this.s0 = z;
                    this.f0.getClass();
                    if (this.n == 2) {
                    }
                    this.R0.a++;
                    long j22 = elapsedRealtime2 - elapsedRealtime;
                    if (i >= 31) {
                    }
                    h0(elapsedRealtime2, j22, str);
                }
            }
            b = 0;
            this.n0 = b;
            this.o0 = i != 29 && "c2.android.aac.decoder".equals(str);
            this.p0 = i != 23 && "OMX.google.vorbis.decoder".equals(str);
            String str322 = sz6Var.a;
            if (i <= 25) {
            }
            z = true;
            this.s0 = z;
            this.f0.getClass();
            if (this.n == 2) {
            }
            this.R0.a++;
            long j222 = elapsedRealtime2 - elapsedRealtime;
            if (i >= 31) {
            }
            h0(elapsedRealtime2, j222, str);
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final boolean c0(long j, long j2) {
        if (j2 >= j) {
            return false;
        }
        bx4 bx4Var = this.Y;
        return bx4Var == null || !Objects.equals(bx4Var.t, "audio/opus") || j - j2 > 80000;
    }

    @Override // nj0, hw8
    public void d(int i, Object obj) {
        int i2;
        if (i == 11) {
            wd4 wd4Var = (wd4) obj;
            wd4Var.getClass();
            this.b0 = wd4Var;
            return;
        }
        if (i != 21) {
            if (i != 22 || (i2 = Build.VERSION.SDK_INT) < 29) {
                return;
            }
            obj.getClass();
            d16 d16Var = (d16) obj;
            if (this.b1.equals(d16Var)) {
                return;
            }
            if (i2 >= 31) {
                HashSet hashSet = new HashSet(d16Var);
                HashSet hashSet2 = new HashSet();
                xce it = this.b1.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (!hashSet.remove(str)) {
                        hashSet2.add(str);
                    }
                }
                oz6 oz6Var = this.f0;
                if (oz6Var != null) {
                    if (!hashSet2.isEmpty()) {
                        oz6Var.t(new ArrayList(hashSet2));
                    }
                    if (!hashSet.isEmpty()) {
                        oz6Var.r(new ArrayList(hashSet));
                    }
                }
            }
            this.b1 = d16Var;
            return;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            obj.getClass();
            xo2 xo2Var = (xo2) obj;
            this.Z0 = xo2Var;
            oz6 oz6Var2 = this.f0;
            if (oz6Var2 != null) {
                Bundle bundle = new Bundle();
                for (Map.Entry entry : xo2Var.a.entrySet()) {
                    String str2 = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value != null) {
                        if (value instanceof Integer) {
                            bundle.putInt(str2, ((Integer) value).intValue());
                        } else if (value instanceof Long) {
                            bundle.putLong(str2, ((Long) value).longValue());
                        } else if (value instanceof Float) {
                            bundle.putFloat(str2, ((Float) value).floatValue());
                        } else if (value instanceof String) {
                            bundle.putString(str2, (String) value);
                        } else if (value instanceof ByteBuffer) {
                            ByteBuffer byteBuffer = (ByteBuffer) value;
                            byte[] bArr = new byte[byteBuffer.remaining()];
                            byteBuffer.duplicate().get(bArr);
                            bundle.putByteArray(str2, bArr);
                        }
                    }
                }
                oz6Var2.setParameters(bundle);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x006b, code lost:
    
        if (r7 != 4) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0084, code lost:
    
        if (r2.g() != null) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00b9, code lost:
    
        if (r2.f(r1) == false) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d0() {
        bx4 bx4Var;
        if (this.f0 != null || this.A0 || (bx4Var = this.X) == null) {
            return;
        }
        String str = bx4Var.t;
        boolean z = true;
        if (this.a0 == null && E0(bx4Var)) {
            this.A0 = false;
            v0();
            boolean equals = "audio/mp4a-latm".equals(str);
            sj0 sj0Var = this.S;
            if (equals || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
                sj0Var.w = (byte) 32;
            } else {
                sj0Var.w = (byte) 1;
            }
            this.A0 = true;
            return;
        }
        y0(this.a0);
        if (this.Z != null) {
            v2h.q(this.c0 == null);
            yx3 yx3Var = this.Z;
            o05 h = yx3Var.h();
            HashSet hashSet = y57.a;
            if (o05.c && h != null) {
                int e = yx3Var.e();
                if (e == 1) {
                    xx3 g = yx3Var.g();
                    g.getClass();
                    throw e(g, this.X, false, g.a);
                }
            }
            if (h != null) {
                try {
                    this.c0 = new MediaCrypto(h.a, h.b);
                } catch (MediaCryptoException e2) {
                    throw e(e2, this.X, false, 6006);
                }
            }
        }
        try {
            yx3 yx3Var2 = this.Z;
            if (yx3Var2 != null && (yx3Var2.e() == 3 || this.Z.e() == 4)) {
                yx3 yx3Var3 = this.Z;
                str.getClass();
            }
            z = false;
            e0(this.c0, z);
            MediaCrypto mediaCrypto = this.c0;
            if (mediaCrypto == null || this.f0 != null) {
                return;
            }
            mediaCrypto.release();
            this.c0 = null;
        } catch (tz6 e3) {
            throw e(e3, bx4Var, false, 4001);
        }
    }

    public final void e0(MediaCrypto mediaCrypto, boolean z) {
        bx4 bx4Var = this.X;
        bx4Var.getClass();
        if (this.k0 == null) {
            try {
                List T = T(z);
                this.k0 = new ArrayDeque();
                ArrayList arrayList = (ArrayList) T;
                if (!arrayList.isEmpty()) {
                    this.k0.add((sz6) arrayList.get(0));
                }
                this.l0 = null;
            } catch (yz6 e) {
                throw new tz6(bx4Var, e, z, -49998);
            }
        }
        if (this.k0.isEmpty()) {
            throw new tz6(bx4Var, null, z, -49999);
        }
        ArrayDeque arrayDeque = this.k0;
        arrayDeque.getClass();
        while (this.f0 == null) {
            sz6 sz6Var = (sz6) arrayDeque.peekFirst();
            sz6Var.getClass();
            if (!f0(bx4Var) || !C0(sz6Var)) {
                return;
            }
            try {
                b0(sz6Var, mediaCrypto);
            } catch (Exception e2) {
                flf.h("MediaCodecRenderer", "Failed to initialize decoder: " + sz6Var, e2);
                arrayDeque.removeFirst();
                tz6 tz6Var = new tz6("Decoder init failed: " + sz6Var.a + ", " + bx4Var, e2, bx4Var.t, z, sz6Var, e2 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e2).getDiagnosticInfo() : null);
                g0(tz6Var);
                tz6 tz6Var2 = this.l0;
                if (tz6Var2 == null) {
                    this.l0 = tz6Var;
                } else {
                    this.l0 = new tz6(tz6Var2.getMessage(), tz6Var2.getCause(), tz6Var2.a, tz6Var2.b, tz6Var2.c, tz6Var2.d);
                }
                if (arrayDeque.isEmpty()) {
                    throw this.l0;
                }
            }
        }
        this.k0 = null;
    }

    public boolean f0(bx4 bx4Var) {
        return true;
    }

    @Override // nj0
    public final long g(long j, long j2) {
        return X(j, j2, this.u0);
    }

    public abstract void g0(Exception exc);

    public abstract void h0(long j, long j2, String str);

    public abstract void i0(xo2 xo2Var);

    public abstract void j0(String str);

    /* JADX WARN: Code restructure failed: missing block: B:106:0x0158, code lost:
    
        if (O() == false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0166, code lost:
    
        if (O() == false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005f, code lost:
    
        if (j$.util.Objects.equals(r2, "video/av01") == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0103, code lost:
    
        if (r4.f(r2) == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x012d, code lost:
    
        if (O() == false) goto L101;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public we3 k0(si4 si4Var) {
        bx4 bx4Var;
        int i;
        String str;
        Pair c;
        boolean z = true;
        this.O0 = true;
        bx4 bx4Var2 = (bx4) si4Var.c;
        bx4Var2.getClass();
        String str2 = bx4Var2.t;
        if (str2 == null) {
            throw e(new IllegalArgumentException("Sample MIME type is null."), bx4Var2, false, 4005);
        }
        if (!str2.equals("video/av01") && !str2.equals("video/x-vnd.on2.vp9")) {
            if (str2.equals("video/dolby-vision")) {
                byte[] bArr = zo2.a;
                if (str2.equals("video/dolby-vision") && (c = zo2.c(bx4Var2)) != null) {
                    int intValue = ((Integer) c.first).intValue();
                    if (intValue == 16 || intValue == 32 || intValue == 256) {
                        str = "video/hevc";
                    } else if (intValue == 512) {
                        str = "video/avc";
                    } else if (intValue == 1024) {
                        str = "video/av01";
                    }
                }
                str = null;
            }
            bx4Var = bx4Var2;
            yx3 yx3Var = (yx3) si4Var.b;
            rw2.D(this.a0, yx3Var);
            this.a0 = yx3Var;
            this.X = bx4Var;
            if (this.A0) {
                this.C0 = true;
                return null;
            }
            oz6 oz6Var = this.f0;
            if (oz6Var == null) {
                this.k0 = null;
                d0();
                return null;
            }
            sz6 sz6Var = this.m0;
            sz6Var.getClass();
            bx4 bx4Var3 = this.g0;
            bx4Var3.getClass();
            yx3 yx3Var2 = this.Z;
            yx3 yx3Var3 = this.a0;
            if (yx3Var2 != yx3Var3) {
                if (yx3Var3 != null && yx3Var2 != null && yx3Var3.h() != null && yx3Var2.h() != null && o05.class.equals(o05.class) && yx3Var3.a().equals(yx3Var2.a())) {
                    UUID uuid = k81.f;
                    if (!uuid.equals(yx3Var2.a()) && !uuid.equals(yx3Var3.a())) {
                        if (!sz6Var.f) {
                            if (yx3Var3.e() != 2) {
                                if (yx3Var3.e() == 3 || yx3Var3.e() == 4) {
                                    String str3 = bx4Var.t;
                                    str3.getClass();
                                }
                            }
                        }
                    }
                }
                if (this.H0) {
                    this.F0 = (byte) 1;
                    this.G0 = (byte) 3;
                } else {
                    t0();
                    d0();
                }
                return new we3(sz6Var.a, bx4Var3, bx4Var, 0, 128);
            }
            boolean z2 = this.a0 != this.Z;
            we3 M = M(sz6Var, bx4Var3, bx4Var, Y().g);
            byte b = M.d;
            if (b != 0) {
                if (b == 1) {
                    G0(bx4Var);
                    this.g0 = bx4Var;
                    if (!z2) {
                        if (this.H0) {
                            this.F0 = (byte) 1;
                            if (D0()) {
                                this.G0 = (byte) 3;
                                i = 2;
                            } else {
                                this.G0 = (byte) 1;
                            }
                        }
                    }
                } else if (b == 2) {
                    G0(bx4Var);
                    this.D0 = true;
                    this.E0 = (byte) 1;
                    byte b2 = this.n0;
                    if (b2 != 2 && (b2 != 1 || bx4Var.A != bx4Var3.A || bx4Var.B != bx4Var3.B)) {
                        z = false;
                    }
                    this.q0 = z;
                    this.g0 = bx4Var;
                    if (z2) {
                    }
                } else {
                    if (b != 3) {
                        ujd.a();
                        return null;
                    }
                    G0(bx4Var);
                    this.g0 = bx4Var;
                    if (z2) {
                    }
                }
                return (b != 0 || (this.f0 == oz6Var && this.G0 != 3)) ? M : new we3(sz6Var.a, bx4Var3, bx4Var, 0, i);
            }
            if (this.H0) {
                this.F0 = (byte) 1;
                this.G0 = (byte) 3;
            } else {
                t0();
                d0();
            }
            i = 0;
            if (b != 0) {
            }
        }
        if (!bx4Var2.w.isEmpty()) {
            ax4 a = bx4Var2.a();
            a.v = null;
            bx4Var = new bx4(a);
            yx3 yx3Var4 = (yx3) si4Var.b;
            rw2.D(this.a0, yx3Var4);
            this.a0 = yx3Var4;
            this.X = bx4Var;
            if (this.A0) {
            }
        }
        bx4Var = bx4Var2;
        yx3 yx3Var42 = (yx3) si4Var.b;
        rw2.D(this.a0, yx3Var42);
        this.a0 = yx3Var42;
        this.X = bx4Var;
        if (this.A0) {
        }
    }

    public abstract void l0(bx4 bx4Var, MediaFormat mediaFormat);

    public void n0(long j) {
        this.T0 = Math.max(j, this.T0);
        while (true) {
            ArrayDeque arrayDeque = this.U;
            if (arrayDeque.isEmpty() || j < ((uz6) arrayDeque.peek()).a) {
                return;
            }
            uz6 uz6Var = (uz6) arrayDeque.poll();
            uz6Var.getClass();
            z0(uz6Var);
            o0();
        }
    }

    public abstract void o0();

    @Override // nj0
    public void p() {
        this.X = null;
        z0(uz6.i);
        this.U.clear();
        if (!this.A0) {
            S();
        } else {
            this.A0 = false;
            v0();
        }
    }

    public final void q0() {
        byte b = this.G0;
        if (b == 1) {
            R();
            return;
        }
        if (b == 2) {
            R();
            H0();
        } else if (b != 3) {
            this.N0 = true;
            u0();
        } else {
            t0();
            d0();
        }
    }

    public abstract boolean r0(long j, long j2, oz6 oz6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, bx4 bx4Var);

    @Override // nj0
    public void s(long j, boolean z, boolean z2) {
        ArrayDeque arrayDeque = this.U;
        if (!arrayDeque.isEmpty()) {
            this.S0 = (uz6) arrayDeque.getLast();
        }
        arrayDeque.clear();
        if (z2) {
            this.M0 = false;
            this.N0 = false;
            this.P0 = false;
            if (this.A0) {
                v0();
            } else if (S()) {
                d0();
            }
            if (this.S0.d.u() > 0) {
                this.O0 = true;
            }
            this.S0.d.g();
            this.S0.g = false;
        }
    }

    public final boolean s0(int i) {
        si4 si4Var = this.c;
        si4Var.k();
        se3 se3Var = this.P;
        se3Var.clear();
        int A = A(si4Var, se3Var, i | 4);
        if (A == -5) {
            k0(si4Var);
            return true;
        }
        if (A != -4 || !se3Var.isEndOfStream()) {
            return false;
        }
        this.M0 = true;
        q0();
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0040, code lost:
    
        r3.c0 = null;
        y0(null);
        x0();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0048, code lost:
    
        throw r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t0() {
        try {
            oz6 oz6Var = this.f0;
            if (oz6Var != null) {
                oz6Var.release();
                this.R0.b++;
                sz6 sz6Var = this.m0;
                sz6Var.getClass();
                j0(sz6Var.a);
            }
        } finally {
            this.f0 = null;
            MediaCrypto mediaCrypto = this.c0;
            if (mediaCrypto != null) {
                mediaCrypto.release();
            }
        }
    }

    public abstract void u0();

    public final void v0() {
        this.K0 = -9223372036854775807L;
        this.L0 = -9223372036854775807L;
        Y().h = -9223372036854775807L;
        this.T0 = -9223372036854775807L;
        this.C0 = false;
        this.S.clear();
        this.R.clear();
        this.B0 = false;
        ByteBuffer byteBuffer = f50.a;
        q68 q68Var = this.V;
        q68Var.a = byteBuffer;
        q68Var.c = 0;
        q68Var.b = 2;
    }

    public void w0() {
        this.w0 = -1;
        this.Q.c = null;
        this.x0 = -1;
        this.y0 = null;
        this.K0 = -9223372036854775807L;
        this.L0 = -9223372036854775807L;
        Y().h = -9223372036854775807L;
        this.T0 = -9223372036854775807L;
        this.v0 = -9223372036854775807L;
        this.I0 = false;
        this.t0 = -9223372036854775807L;
        this.H0 = false;
        this.q0 = false;
        this.r0 = false;
        this.z0 = false;
        this.F0 = (byte) 0;
        this.G0 = (byte) 0;
        this.E0 = this.D0 ? (byte) 1 : (byte) 0;
        this.W0 = false;
        this.X0 = 0L;
        this.Y0 = -9223372036854775807L;
    }

    public final void x0() {
        w0();
        this.Q0 = null;
        this.k0 = null;
        this.m0 = null;
        this.g0 = null;
        this.h0 = null;
        this.i0 = false;
        this.J0 = false;
        this.j0 = -1.0f;
        this.n0 = (byte) 0;
        this.o0 = false;
        this.p0 = false;
        this.s0 = false;
        this.u0 = false;
        this.D0 = false;
        this.E0 = (byte) 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
    
        if (r2 >= r0) goto L16;
     */
    @Override // nj0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void y(bx4[] bx4VarArr, long j, long j2, jc7 jc7Var) {
        long j3 = this.L;
        v9a v9aVar = this.r;
        v9aVar.getClass();
        int a = v9aVar.a();
        if (this.S0.c == -9223372036854775807L) {
            z0(new uz6(-9223372036854775807L, j, j2, j3, a));
            if (this.V0) {
                o0();
                return;
            }
            return;
        }
        ArrayDeque arrayDeque = this.U;
        if (arrayDeque.isEmpty()) {
            long j4 = this.K0;
            if (j4 != -9223372036854775807L) {
                long j5 = this.T0;
                if (j5 != -9223372036854775807L) {
                }
            }
            z0(new uz6(-9223372036854775807L, j, j2, j3, a));
            if (this.S0.c != -9223372036854775807L) {
                o0();
                return;
            }
            return;
        }
        arrayDeque.add(new uz6(this.K0, j, j2, j3, a));
    }

    public final void y0(yx3 yx3Var) {
        rw2.D(this.Z, yx3Var);
        this.Z = yx3Var;
    }

    @Override // nj0
    public final void z() {
        Y().e = this.L;
    }

    public final void z0(uz6 uz6Var) {
        this.S0 = uz6Var;
        long j = uz6Var.c;
        if (j != -9223372036854775807L) {
            this.U0 = true;
            m0(j);
        }
    }

    public void m0(long j) {
    }

    public void p0(se3 se3Var) {
    }
}
