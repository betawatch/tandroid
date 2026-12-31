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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class vq6 extends oi0 {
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
    public final nq6 O;
    public boolean O0;
    public final ia3 P;
    public boolean P0;
    public final ia3 Q;
    public n74 Q0;
    public final ia3 R;
    public fa3 R0;
    public final ti0 S;
    public uq6 S0;
    public final MediaCodec.BufferInfo T;
    public long T0;
    public final ArrayDeque U;
    public boolean U0;
    public final gx7 V;
    public boolean V0;
    public final AtomicInteger W;
    public boolean W0;
    public qq4 X;
    public long X0;
    public qq4 Y;
    public long Y0;
    public jt3 Z;
    public xk2 Z0;
    public jt3 a0;
    public xk2 a1;
    public i84 b0;
    public hs5 b1;
    public MediaCrypto c0;
    public float d0;
    public float e0;
    public oq6 f0;
    public qq4 g0;
    public MediaFormat h0;
    public boolean i0;
    public float j0;
    public ArrayDeque k0;
    public tq6 l0;
    public sq6 m0;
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

    public vq6(Context context, int i, nq6 nq6Var) {
        super(i);
        this.N = context.getApplicationContext();
        this.O = nq6Var;
        this.W = new AtomicInteger();
        this.P = new ia3(0, 0);
        this.Q = new ia3(0, 0);
        this.R = new ia3(2, 0);
        ti0 ti0Var = new ti0(2, 0);
        ti0Var.w = (byte) 32;
        this.S = ti0Var;
        this.T = new MediaCodec.BufferInfo();
        this.d0 = 1.0f;
        this.e0 = 1.0f;
        this.U = new ArrayDeque();
        this.S0 = uq6.i;
        ti0Var.b(0);
        ti0Var.c.order(ByteOrder.nativeOrder());
        gx7 gx7Var = new gx7();
        gx7Var.a = l40.a;
        gx7Var.c = 0;
        gx7Var.b = 2;
        this.V = gx7Var;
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
        this.R0 = new fa3();
        this.W0 = false;
        this.X0 = 0L;
        this.Y0 = -9223372036854775807L;
        int i2 = hs5.c;
        this.b1 = de9.s;
        xk2 xk2Var = xk2.b;
        this.Z0 = xk2Var;
        this.a1 = xk2Var;
    }

    public boolean A0(ia3 ia3Var) {
        return false;
    }

    @Override // oi0
    public void B(long j, long j2) {
        boolean z = false;
        if (this.P0) {
            this.P0 = false;
            q0();
        }
        n74 n74Var = this.Q0;
        if (n74Var != null) {
            this.Q0 = null;
            throw n74Var;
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
            throw e(e, this.X, false, pjf.C(e.getErrorCode()));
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
            rq6 N = N(e2, this.m0);
            throw e(N, this.X, z, N.a == 1101 ? 4006 : 4003);
        }
    }

    public boolean B0() {
        return this.H0;
    }

    public boolean C0(sq6 sq6Var) {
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
        } catch (n74 e) {
            log.h("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
            return true;
        }
    }

    @Override // oi0
    public void E(float f, float f2) {
        this.d0 = f;
        this.e0 = f2;
        G0(this.g0);
    }

    public boolean E0(qq4 qq4Var) {
        return false;
    }

    public abstract int F0(qq4 qq4Var);

    @Override // oi0
    public final int G(qq4 qq4Var) {
        try {
            return F0(qq4Var);
        } catch (yq6 e) {
            throw this.e(e, qq4Var, false, 4002);
        }
    }

    public final void G0(qq4 qq4Var) {
        if (this.f0 == null || this.G0 == 3 || this.n == 0) {
            return;
        }
        float f = this.e0;
        qq4Var.getClass();
        qq4[] qq4VarArr = this.s;
        qq4VarArr.getClass();
        float V = V(f, qq4Var, qq4VarArr);
        float f2 = this.j0;
        if (f2 == V || V == -1.0f) {
            return;
        }
        if (f2 != -1.0f || V > 0.0f) {
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", V);
            oq6 oq6Var = this.f0;
            oq6Var.getClass();
            oq6Var.setParameters(bundle);
            this.j0 = V;
        }
    }

    @Override // oi0
    public final int H() {
        return 8;
    }

    public final void H0() {
        jt3 jt3Var = this.a0;
        jt3Var.getClass();
        au4 h = jt3Var.h();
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
        qq4 qq4Var = (qq4) this.S0.d.n(j);
        if (qq4Var == null && this.U0 && this.h0 != null) {
            qq4Var = (qq4) this.S0.d.m();
        }
        if (qq4Var != null) {
            this.Y = qq4Var;
        } else if (!this.i0 || (qq4Var = this.Y) == null) {
            return;
        }
        l0(qq4Var, this.h0);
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
        ti0 ti0Var;
        int i;
        int i2;
        int i3;
        a7i.q(!this.N0);
        ti0 ti0Var2 = this.S;
        if (ti0Var2.f()) {
            ByteBuffer byteBuffer = ti0Var2.c;
            int i4 = this.x0;
            int i5 = ti0Var2.s;
            long j3 = ti0Var2.e;
            boolean c0 = c0(this.x, ti0Var2.r);
            boolean isEndOfStream = ti0Var2.isEndOfStream();
            qq4 qq4Var = this.Y;
            qq4Var.getClass();
            ti0Var = ti0Var2;
            if (r0(j, j2, null, byteBuffer, i4, 0, i5, j3, c0, isEndOfStream, qq4Var)) {
                n0(ti0Var.r);
                ti0Var.clear();
            }
        }
        ti0Var = ti0Var2;
        if (this.M0) {
            this.N0 = true;
            return false;
        }
        ?? r1 = 0;
        boolean z = this.B0;
        ia3 ia3Var = this.R;
        if (z) {
            a7i.q(ti0Var.d(ia3Var));
            this.B0 = false;
        }
        if (this.C0) {
            if (ti0Var.f()) {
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
        a7i.q(!this.M0);
        oj3 oj3Var = this.c;
        oj3Var.j();
        ia3Var.clear();
        while (true) {
            ia3Var.clear();
            int A = A(oj3Var, ia3Var, r1);
            if (A == -5) {
                k0(oj3Var);
                break;
            }
            if (A != -4) {
                if (A != -3) {
                    une.a();
                    return r1;
                }
                if (k()) {
                    Y().h = this.K0;
                }
            } else {
                if (ia3Var.isEndOfStream()) {
                    this.M0 = true;
                    Y().h = this.K0;
                    break;
                }
                this.K0 = Math.max(this.K0, ia3Var.e);
                if (k() || this.Q.isLastSample()) {
                    Y().h = this.K0;
                }
                byte[] bArr = null;
                if (this.O0) {
                    qq4 qq4Var2 = this.X;
                    qq4Var2.getClass();
                    this.Y = qq4Var2;
                    if (Objects.equals(qq4Var2.t, "audio/opus") && !this.Y.w.isEmpty()) {
                        byte[] bArr2 = (byte[]) this.Y.w.get(r1);
                        int i6 = ((bArr2[11] & 255) << 8) | (bArr2[10] & 255);
                        pq4 a = this.Y.a();
                        a.Q = i6;
                        this.Y = new qq4(a);
                    }
                    l0(this.Y, null);
                    this.O0 = r1;
                }
                ia3Var.c();
                qq4 qq4Var3 = this.Y;
                if (qq4Var3 != null && Objects.equals(qq4Var3.t, "audio/opus")) {
                    if (ia3Var.hasSupplementalData()) {
                        ia3Var.a = this.Y;
                        a0(ia3Var);
                    }
                    if (this.x - ia3Var.e <= 80000) {
                        List list = this.Y.w;
                        ia3Var.c.getClass();
                        if (ia3Var.c.limit() - ia3Var.c.position() != 0) {
                            gx7 gx7Var = this.V;
                            if (gx7Var.b == 2 && (list.size() == 1 || list.size() == 3)) {
                                bArr = (byte[]) list.get(r1);
                            }
                            ByteBuffer byteBuffer2 = ia3Var.c;
                            int position = byteBuffer2.position();
                            int limit = byteBuffer2.limit();
                            int i7 = limit - position;
                            int i8 = (i7 + ws7.d4) / ws7.d4;
                            int i9 = i8 + 27 + i7;
                            if (gx7Var.b == 2) {
                                i = bArr != null ? bArr.length + 28 : 47;
                                i9 = i + 44 + i9;
                            } else {
                                i = r1;
                            }
                            if (gx7Var.a.capacity() < i9) {
                                gx7Var.a = ByteBuffer.allocate(i9).order(ByteOrder.LITTLE_ENDIAN);
                            } else {
                                gx7Var.a.clear();
                            }
                            ByteBuffer byteBuffer3 = gx7Var.a;
                            if (gx7Var.b == 2) {
                                if (bArr != null) {
                                    gx7.d(byteBuffer3, 0L, 0, 1, true);
                                    i3 = limit;
                                    byteBuffer3.put(dei.a(bArr.length));
                                    byteBuffer3.put(bArr);
                                    i2 = position;
                                    byteBuffer3.putInt(22, pjf.q(byteBuffer3.arrayOffset(), bArr.length + 28, 0, byteBuffer3.array()));
                                    byteBuffer3.position(bArr.length + 28);
                                } else {
                                    i2 = position;
                                    i3 = limit;
                                    byteBuffer3.put(gx7.d);
                                }
                                byteBuffer3.put(gx7.e);
                            } else {
                                i2 = position;
                                i3 = limit;
                            }
                            int b = gx7Var.c + ((int) ((x5i.b(byteBuffer2.get(0), byteBuffer2.limit() > 1 ? byteBuffer2.get(1) : (byte) 0) * 48000) / 1000000));
                            gx7Var.c = b;
                            gx7.d(byteBuffer3, b, gx7Var.b, i8, false);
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
                            if (gx7Var.b == 2) {
                                byteBuffer3.putInt(i + 66, pjf.q(byteBuffer3.arrayOffset() + i + 44, byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                            } else {
                                byteBuffer3.putInt(22, pjf.q(byteBuffer3.arrayOffset(), byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                            }
                            gx7Var.b++;
                            gx7Var.a = byteBuffer3;
                            ia3Var.clear();
                            ia3Var.b(gx7Var.a.remaining());
                            ia3Var.c.put(gx7Var.a);
                            ia3Var.c();
                        }
                    }
                }
                if (ti0Var.f()) {
                    long j4 = this.x;
                    if (c0(j4, ti0Var.r) != c0(j4, ia3Var.e)) {
                        break;
                    }
                }
                if (!ti0Var.d(ia3Var)) {
                    break;
                }
                r1 = 0;
            }
        }
        this.B0 = true;
        if (ti0Var.f()) {
            ti0Var.c();
        }
        return ti0Var.f() || this.M0 || this.C0;
    }

    public abstract ma3 M(sq6 sq6Var, qq4 qq4Var, qq4 qq4Var2, boolean z);

    public rq6 N(IllegalStateException illegalStateException, sq6 sq6Var) {
        return new rq6(illegalStateException, sq6Var);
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
        qq4 qq4Var;
        oq6 oq6Var = this.f0;
        oq6Var.getClass();
        int i3 = this.x0;
        MediaCodec.BufferInfo bufferInfo = this.T;
        if (i3 < 0) {
            int h = oq6Var.h(bufferInfo);
            if (h < 0) {
                if (h != -2) {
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
                oq6 oq6Var2 = this.f0;
                oq6Var2.getClass();
                MediaFormat outputFormat = oq6Var2.getOutputFormat();
                if (this.n0 != 0 && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
                    this.r0 = true;
                    return true;
                }
                if (Build.VERSION.SDK_INT >= 29 && !this.b1.isEmpty()) {
                    xk2 xk2Var = new xk2((HashMap) xk2.a(outputFormat, this.b1).b);
                    if (!xk2Var.equals(this.a1)) {
                        this.a1 = xk2Var;
                        i0(xk2Var);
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
                oq6Var.c(h);
                return true;
            }
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                q0();
                return false;
            }
            this.x0 = h;
            ByteBuffer outputBuffer = oq6Var.getOutputBuffer(h);
            this.y0 = outputBuffer;
            if (outputBuffer != null) {
                outputBuffer.position(bufferInfo.offset);
                this.y0.limit(bufferInfo.offset + bufferInfo.size);
            }
            I0(bufferInfo.presentationTimeUs);
        }
        uq6 uq6Var = this.S0;
        uq6 uq6Var2 = uq6.i;
        if ((uq6Var.f & 1) != 0) {
            long j7 = uq6Var.e;
            if (j7 != -9223372036854775807L && bufferInfo.presentationTimeUs - uq6Var.c >= j7) {
                z = true;
                z2 = !this.z0 || this.W0 || bufferInfo.presentationTimeUs < this.x || z;
                long j8 = uq6Var.h;
                z3 = j8 == -9223372036854775807L && j8 <= bufferInfo.presentationTimeUs && !z;
                byteBuffer = this.y0;
                i = this.x0;
                i2 = bufferInfo.flags;
                j3 = bufferInfo.presentationTimeUs;
                qq4Var = this.Y;
                qq4Var.getClass();
                if (r0(j, j2, oq6Var, byteBuffer, i, i2, 1, j3, z2, z3, qq4Var)) {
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
        long j82 = uq6Var.h;
        if (j82 == -9223372036854775807L) {
        }
        byteBuffer = this.y0;
        i = this.x0;
        i2 = bufferInfo.flags;
        j3 = bufferInfo.presentationTimeUs;
        qq4Var = this.Y;
        qq4Var.getClass();
        if (r0(j, j2, oq6Var, byteBuffer, i, i2, 1, j3, z2, z3, qq4Var)) {
        }
    }

    public final boolean Q() {
        uq6 Y = Y();
        ax9 ax9Var = this.r;
        ax9Var.getClass();
        Y.f = ax9Var.a();
        oq6 oq6Var = this.f0;
        if (oq6Var != null && this.F0 != 2 && !this.M0) {
            int i = this.w0;
            ia3 ia3Var = this.Q;
            if (i < 0) {
                int g = oq6Var.g();
                this.w0 = g;
                if (g >= 0) {
                    ia3Var.c = oq6Var.getInputBuffer(g);
                    ia3Var.clear();
                }
            }
            if (this.F0 == 1) {
                if (!this.s0) {
                    this.I0 = true;
                    oq6Var.b(this.w0, 0, 4, 0L);
                    this.w0 = -1;
                    ia3Var.c = null;
                }
                this.F0 = (byte) 2;
                return false;
            }
            if (this.q0) {
                this.q0 = false;
                ByteBuffer byteBuffer = ia3Var.c;
                byteBuffer.getClass();
                byteBuffer.put(c1);
                oq6Var.b(this.w0, 38, 0, 0L);
                this.w0 = -1;
                ia3Var.c = null;
                this.H0 = true;
                return true;
            }
            if (this.E0 == 1) {
                int i2 = 0;
                while (true) {
                    qq4 qq4Var = this.g0;
                    qq4Var.getClass();
                    if (i2 >= qq4Var.w.size()) {
                        break;
                    }
                    byte[] bArr = (byte[]) this.g0.w.get(i2);
                    ByteBuffer byteBuffer2 = ia3Var.c;
                    byteBuffer2.getClass();
                    byteBuffer2.put(bArr);
                    i2++;
                }
                this.E0 = (byte) 2;
            }
            ByteBuffer byteBuffer3 = ia3Var.c;
            byteBuffer3.getClass();
            int position = byteBuffer3.position();
            oj3 oj3Var = this.c;
            oj3Var.j();
            try {
                oq6Var.i(new jk6(this, oj3Var, (byte) 4));
                int i3 = this.W.get();
                if (i3 == -3) {
                    if (k()) {
                        uq6 Y2 = Y();
                        uq6 Y3 = Y();
                        uq6 uq6Var = uq6.i;
                        Y2.h = (Y3.f & 1) != 0 ? this.L0 : this.K0;
                        return false;
                    }
                } else {
                    if (i3 == -5) {
                        if (this.E0 == 2) {
                            ia3Var.clear();
                            this.E0 = (byte) 1;
                        }
                        k0(oj3Var);
                        return true;
                    }
                    if (!ia3Var.isEndOfStream()) {
                        if (this.H0 || ia3Var.isKeyFrame()) {
                            long j = ia3Var.e;
                            if (!A0(ia3Var)) {
                                boolean flag = ia3Var.getFlag(TLObject.FLAG_30);
                                if (flag) {
                                    p43 p43Var = ia3Var.b;
                                    if (position == 0) {
                                        p43Var.getClass();
                                    } else {
                                        int[] iArr = p43Var.d;
                                        if (iArr == null) {
                                            iArr = new int[1];
                                            p43Var.d = iArr;
                                            p43Var.i.numBytesOfClearData = iArr;
                                        }
                                        iArr[0] = iArr[0] + position;
                                    }
                                }
                                if (this.O0) {
                                    uq6 Y4 = Y();
                                    wr wrVar = Y4.d;
                                    qq4 qq4Var2 = this.X;
                                    qq4Var2.getClass();
                                    wrVar.b(j, qq4Var2);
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
                                if (k() || ia3Var.isLastSample()) {
                                    uq6 Y5 = Y();
                                    uq6 Y6 = Y();
                                    uq6 uq6Var2 = uq6.i;
                                    Y5.h = (Y6.f & 1) != 0 ? this.L0 : this.K0;
                                }
                                ia3Var.c();
                                if (ia3Var.hasSupplementalData()) {
                                    a0(ia3Var);
                                }
                                p0(ia3Var);
                                int U = U(ia3Var);
                                long j5 = j + this.X0;
                                int i4 = this.w0;
                                if (flag) {
                                    oq6Var.a(i4, ia3Var.b, j5, U);
                                } else {
                                    ByteBuffer byteBuffer4 = ia3Var.c;
                                    byteBuffer4.getClass();
                                    oq6Var.b(i4, byteBuffer4.limit(), U, j5);
                                }
                                this.w0 = -1;
                                ia3Var.c = null;
                                this.H0 = true;
                                this.E0 = (byte) 0;
                                this.R0.c++;
                                return true;
                            }
                        } else {
                            ia3Var.clear();
                            this.R0.d++;
                            if (this.E0 == 2) {
                                this.E0 = (byte) 1;
                                return true;
                            }
                        }
                        return true;
                    }
                    uq6 Y7 = Y();
                    uq6 Y8 = Y();
                    uq6 uq6Var3 = uq6.i;
                    Y7.h = (Y8.f & 1) != 0 ? this.L0 : this.K0;
                    if (this.E0 == 2) {
                        ia3Var.clear();
                        this.E0 = (byte) 1;
                    }
                    this.M0 = true;
                    if (!this.H0) {
                        q0();
                        return false;
                    }
                    if (!this.s0) {
                        this.I0 = true;
                        oq6Var.b(this.w0, 0, 4, 0L);
                        this.w0 = -1;
                        ia3Var.c = null;
                        return false;
                    }
                }
            } catch (ha3 e) {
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
            oq6 oq6Var = this.f0;
            oq6Var.getClass();
            oq6Var.flush();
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
        qq4 qq4Var = this.X;
        qq4Var.getClass();
        ArrayList W = W(qq4Var, z);
        if (!W.isEmpty() || !z) {
            return W;
        }
        ArrayList W2 = W(qq4Var, false);
        if (!W2.isEmpty()) {
            log.g("MediaCodecRenderer", "Drm session requires secure decoder for " + qq4Var.t + ", but no secure decoder available. Trying to proceed with " + W2 + ".");
        }
        return W2;
    }

    public int U(ia3 ia3Var) {
        return 0;
    }

    public float V(float f, qq4 qq4Var, qq4[] qq4VarArr) {
        MediaFormat mediaFormat;
        int i = -1;
        for (qq4 qq4Var2 : qq4VarArr) {
            int i2 = qq4Var2.P;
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

    public abstract ArrayList W(qq4 qq4Var, boolean z);

    public long X(long j, long j2, boolean z) {
        return super.g(j, j2);
    }

    public final uq6 Y() {
        ArrayDeque arrayDeque = this.U;
        return !arrayDeque.isEmpty() ? (uq6) arrayDeque.getLast() : this.S0;
    }

    public abstract sq Z(sq6 sq6Var, qq4 qq4Var, MediaCrypto mediaCrypto, float f);

    public abstract void a0(ia3 ia3Var);

    /* JADX WARN: Removed duplicated region for block: B:27:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0195  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0(sq6 sq6Var, MediaCrypto mediaCrypto) {
        byte b;
        this.m0 = sq6Var;
        qq4 qq4Var = this.X;
        qq4Var.getClass();
        String str = sq6Var.a;
        float f = this.e0;
        qq4[] qq4VarArr = this.s;
        qq4VarArr.getClass();
        float V = V(f, qq4Var, qq4VarArr);
        if (V <= 0.0f) {
            V = -1.0f;
        }
        this.h.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        sq Z = Z(sq6Var, qq4Var, mediaCrypto, V);
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            sl8 sl8Var = this.f;
            sl8Var.getClass();
            rz.A(Z, sl8Var);
        }
        try {
            Trace.beginSection("createCodec:" + str);
            oq6 a = this.O.a(Z);
            this.f0 = a;
            this.u0 = a.d(new b93(this));
            Trace.endSection();
            this.h.getClass();
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (!sq6Var.e(this.N, qq4Var)) {
                String d = qq4.d(qq4Var);
                Locale locale = Locale.US;
                log.g("MediaCodecRenderer", c50.j("Format exceeds selected codec's capabilities [", d, ", ", str, "]"));
            }
            this.j0 = V;
            this.g0 = qq4Var;
            HashSet hashSet = xw6.a;
            boolean z = false;
            if (i <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
                String str2 = Build.MODEL;
                if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                    b = 2;
                    this.n0 = b;
                    this.o0 = i != 29 && "c2.android.aac.decoder".equals(str);
                    this.p0 = i != 23 && "OMX.google.vorbis.decoder".equals(str);
                    String str3 = sq6Var.a;
                    if ((i <= 25 && "OMX.rk.video_decoder.avc".equals(str3)) || ((i <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str3) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str3) || "OMX.bcm.vdec.avc.tunnel".equals(str3) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str3) || "OMX.bcm.vdec.hevc.tunnel".equals(str3) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str3))) || ("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && sq6Var.f))) {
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
                        oq6 oq6Var = this.f0;
                        oq6Var.getClass();
                        oq6Var.l(new ArrayList(this.b1));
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
                    String str32 = sq6Var.a;
                    if (i <= 25) {
                        z = true;
                        this.s0 = z;
                        this.f0.getClass();
                        if (this.n == 2) {
                        }
                        this.R0.a++;
                        long j2 = elapsedRealtime2 - elapsedRealtime;
                        if (i >= 31) {
                            oq6 oq6Var2 = this.f0;
                            oq6Var2.getClass();
                            oq6Var2.l(new ArrayList(this.b1));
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
            String str322 = sq6Var.a;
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
        qq4 qq4Var = this.Y;
        return qq4Var == null || !Objects.equals(qq4Var.t, "audio/opus") || j - j2 > 80000;
    }

    @Override // oi0, vl8
    public void d(int i, Object obj) {
        int i2;
        if (i == 11) {
            i84 i84Var = (i84) obj;
            i84Var.getClass();
            this.b0 = i84Var;
            return;
        }
        if (i != 21) {
            if (i != 22 || (i2 = Build.VERSION.SDK_INT) < 29) {
                return;
            }
            obj.getClass();
            hs5 hs5Var = (hs5) obj;
            if (this.b1.equals(hs5Var)) {
                return;
            }
            if (i2 >= 31) {
                HashSet hashSet = new HashSet(hs5Var);
                HashSet hashSet2 = new HashSet();
                vgf it = this.b1.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (!hashSet.remove(str)) {
                        hashSet2.add(str);
                    }
                }
                oq6 oq6Var = this.f0;
                if (oq6Var != null) {
                    if (!hashSet2.isEmpty()) {
                        oq6Var.n(new ArrayList(hashSet2));
                    }
                    if (!hashSet.isEmpty()) {
                        oq6Var.l(new ArrayList(hashSet));
                    }
                }
            }
            this.b1 = hs5Var;
            return;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            obj.getClass();
            xk2 xk2Var = (xk2) obj;
            this.Z0 = xk2Var;
            oq6 oq6Var2 = this.f0;
            if (oq6Var2 != null) {
                Bundle bundle = new Bundle();
                for (Map.Entry entry : xk2Var.a.entrySet()) {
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
                oq6Var2.setParameters(bundle);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x006b, code lost:
    
        if (r7 != 4) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0084, code lost:
    
        if (r2.g() != null) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00b9, code lost:
    
        if (r2.f(r1) == false) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d0() {
        qq4 qq4Var;
        if (this.f0 != null || this.A0 || (qq4Var = this.X) == null) {
            return;
        }
        String str = qq4Var.t;
        boolean z = true;
        if (this.a0 == null && E0(qq4Var)) {
            this.A0 = false;
            v0();
            boolean equals = "audio/mp4a-latm".equals(str);
            ti0 ti0Var = this.S;
            if (equals || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
                ti0Var.w = (byte) 32;
            } else {
                ti0Var.w = (byte) 1;
            }
            this.A0 = true;
            return;
        }
        y0(this.a0);
        if (this.Z != null) {
            a7i.q(this.c0 == null);
            jt3 jt3Var = this.Z;
            au4 h = jt3Var.h();
            HashSet hashSet = xw6.a;
            if (au4.c && h != null) {
                int e = jt3Var.e();
                if (e == 1) {
                    it3 g = jt3Var.g();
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
            jt3 jt3Var2 = this.Z;
            if (jt3Var2 != null && (jt3Var2.e() == 3 || this.Z.e() == 4)) {
                jt3 jt3Var3 = this.Z;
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
        } catch (tq6 e3) {
            throw e(e3, qq4Var, false, 4001);
        }
    }

    public final void e0(MediaCrypto mediaCrypto, boolean z) {
        qq4 qq4Var = this.X;
        qq4Var.getClass();
        if (this.k0 == null) {
            try {
                List T = T(z);
                this.k0 = new ArrayDeque();
                ArrayList arrayList = (ArrayList) T;
                if (!arrayList.isEmpty()) {
                    this.k0.add((sq6) arrayList.get(0));
                }
                this.l0 = null;
            } catch (yq6 e) {
                throw new tq6(qq4Var, e, z, -49998);
            }
        }
        if (this.k0.isEmpty()) {
            throw new tq6(qq4Var, null, z, -49999);
        }
        ArrayDeque arrayDeque = this.k0;
        arrayDeque.getClass();
        while (this.f0 == null) {
            sq6 sq6Var = (sq6) arrayDeque.peekFirst();
            sq6Var.getClass();
            if (!f0(qq4Var) || !C0(sq6Var)) {
                return;
            }
            try {
                b0(sq6Var, mediaCrypto);
            } catch (Exception e2) {
                log.h("MediaCodecRenderer", "Failed to initialize decoder: " + sq6Var, e2);
                arrayDeque.removeFirst();
                tq6 tq6Var = new tq6("Decoder init failed: " + sq6Var.a + ", " + qq4Var, e2, qq4Var.t, z, sq6Var, e2 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e2).getDiagnosticInfo() : null);
                g0(tq6Var);
                tq6 tq6Var2 = this.l0;
                if (tq6Var2 == null) {
                    this.l0 = tq6Var;
                } else {
                    this.l0 = new tq6(tq6Var2.getMessage(), tq6Var2.getCause(), tq6Var2.a, tq6Var2.b, tq6Var2.c, tq6Var2.d);
                }
                if (arrayDeque.isEmpty()) {
                    throw this.l0;
                }
            }
        }
        this.k0 = null;
    }

    public boolean f0(qq4 qq4Var) {
        return true;
    }

    @Override // oi0
    public final long g(long j, long j2) {
        return X(j, j2, this.u0);
    }

    public abstract void g0(Exception exc);

    public abstract void h0(long j, long j2, String str);

    public abstract void i0(xk2 xk2Var);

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
    public ma3 k0(oj3 oj3Var) {
        qq4 qq4Var;
        int i;
        String str;
        Pair c;
        boolean z = true;
        this.O0 = true;
        qq4 qq4Var2 = (qq4) oj3Var.c;
        qq4Var2.getClass();
        String str2 = qq4Var2.t;
        if (str2 == null) {
            throw e(new IllegalArgumentException("Sample MIME type is null."), qq4Var2, false, 4005);
        }
        if (!str2.equals("video/av01") && !str2.equals("video/x-vnd.on2.vp9")) {
            if (str2.equals("video/dolby-vision")) {
                byte[] bArr = zk2.a;
                if (str2.equals("video/dolby-vision") && (c = zk2.c(qq4Var2)) != null) {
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
            qq4Var = qq4Var2;
            jt3 jt3Var = (jt3) oj3Var.b;
            os2.D(this.a0, jt3Var);
            this.a0 = jt3Var;
            this.X = qq4Var;
            if (this.A0) {
                this.C0 = true;
                return null;
            }
            oq6 oq6Var = this.f0;
            if (oq6Var == null) {
                this.k0 = null;
                d0();
                return null;
            }
            sq6 sq6Var = this.m0;
            sq6Var.getClass();
            qq4 qq4Var3 = this.g0;
            qq4Var3.getClass();
            jt3 jt3Var2 = this.Z;
            jt3 jt3Var3 = this.a0;
            if (jt3Var2 != jt3Var3) {
                if (jt3Var3 != null && jt3Var2 != null && jt3Var3.h() != null && jt3Var2.h() != null && au4.class.equals(au4.class) && jt3Var3.a().equals(jt3Var2.a())) {
                    UUID uuid = w61.f;
                    if (!uuid.equals(jt3Var2.a()) && !uuid.equals(jt3Var3.a())) {
                        if (!sq6Var.f) {
                            if (jt3Var3.e() != 2) {
                                if (jt3Var3.e() == 3 || jt3Var3.e() == 4) {
                                    String str3 = qq4Var.t;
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
                return new ma3(sq6Var.a, qq4Var3, qq4Var, 0, 128);
            }
            boolean z2 = this.a0 != this.Z;
            ma3 M = M(sq6Var, qq4Var3, qq4Var, Y().g);
            byte b = M.d;
            if (b != 0) {
                if (b == 1) {
                    G0(qq4Var);
                    this.g0 = qq4Var;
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
                    G0(qq4Var);
                    this.D0 = true;
                    this.E0 = (byte) 1;
                    byte b2 = this.n0;
                    if (b2 != 2 && (b2 != 1 || qq4Var.A != qq4Var3.A || qq4Var.B != qq4Var3.B)) {
                        z = false;
                    }
                    this.q0 = z;
                    this.g0 = qq4Var;
                    if (z2) {
                    }
                } else {
                    if (b != 3) {
                        une.a();
                        return null;
                    }
                    G0(qq4Var);
                    this.g0 = qq4Var;
                    if (z2) {
                    }
                }
                return (b != 0 || (this.f0 == oq6Var && this.G0 != 3)) ? M : new ma3(sq6Var.a, qq4Var3, qq4Var, 0, i);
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
        if (!qq4Var2.w.isEmpty()) {
            pq4 a = qq4Var2.a();
            a.v = null;
            qq4Var = new qq4(a);
            jt3 jt3Var4 = (jt3) oj3Var.b;
            os2.D(this.a0, jt3Var4);
            this.a0 = jt3Var4;
            this.X = qq4Var;
            if (this.A0) {
            }
        }
        qq4Var = qq4Var2;
        jt3 jt3Var42 = (jt3) oj3Var.b;
        os2.D(this.a0, jt3Var42);
        this.a0 = jt3Var42;
        this.X = qq4Var;
        if (this.A0) {
        }
    }

    public abstract void l0(qq4 qq4Var, MediaFormat mediaFormat);

    public void n0(long j) {
        this.T0 = Math.max(j, this.T0);
        while (true) {
            ArrayDeque arrayDeque = this.U;
            if (arrayDeque.isEmpty() || j < ((uq6) arrayDeque.peek()).a) {
                return;
            }
            uq6 uq6Var = (uq6) arrayDeque.poll();
            uq6Var.getClass();
            z0(uq6Var);
            o0();
        }
    }

    @Override // oi0
    public void o() {
        this.X = null;
        z0(uq6.i);
        this.U.clear();
        if (!this.A0) {
            S();
        } else {
            this.A0 = false;
            v0();
        }
    }

    public abstract void o0();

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

    @Override // oi0
    public void r(long j, boolean z, boolean z2) {
        ArrayDeque arrayDeque = this.U;
        if (!arrayDeque.isEmpty()) {
            this.S0 = (uq6) arrayDeque.getLast();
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

    public abstract boolean r0(long j, long j2, oq6 oq6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, qq4 qq4Var);

    public final boolean s0(int i) {
        oj3 oj3Var = this.c;
        oj3Var.j();
        ia3 ia3Var = this.P;
        ia3Var.clear();
        int A = A(oj3Var, ia3Var, i | 4);
        if (A == -5) {
            k0(oj3Var);
            return true;
        }
        if (A != -4 || !ia3Var.isEndOfStream()) {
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
            oq6 oq6Var = this.f0;
            if (oq6Var != null) {
                oq6Var.release();
                this.R0.b++;
                sq6 sq6Var = this.m0;
                sq6Var.getClass();
                j0(sq6Var.a);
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
        ByteBuffer byteBuffer = l40.a;
        gx7 gx7Var = this.V;
        gx7Var.a = byteBuffer;
        gx7Var.c = 0;
        gx7Var.b = 2;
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
    @Override // oi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void y(qq4[] qq4VarArr, long j, long j2, k37 k37Var) {
        long j3 = this.L;
        ax9 ax9Var = this.r;
        ax9Var.getClass();
        int a = ax9Var.a();
        if (this.S0.c == -9223372036854775807L) {
            z0(new uq6(-9223372036854775807L, j, j2, j3, a));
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
            z0(new uq6(-9223372036854775807L, j, j2, j3, a));
            if (this.S0.c != -9223372036854775807L) {
                o0();
                return;
            }
            return;
        }
        arrayDeque.add(new uq6(this.K0, j, j2, j3, a));
    }

    public final void y0(jt3 jt3Var) {
        os2.D(this.Z, jt3Var);
        this.Z = jt3Var;
    }

    @Override // oi0
    public final void z() {
        Y().e = this.L;
    }

    public final void z0(uq6 uq6Var) {
        this.S0 = uq6Var;
        long j = uq6Var.c;
        if (j != -9223372036854775807L) {
            this.U0 = true;
            m0(j);
        }
    }

    public void m0(long j) {
    }

    public void p0(ia3 ia3Var) {
    }
}
