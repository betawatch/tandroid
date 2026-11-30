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
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class xo6 extends vg0 {
    public static final byte[] Z0 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    public boolean A0;
    public byte B0;
    public byte C0;
    public byte D0;
    public boolean E0;
    public boolean F0;
    public boolean G0;
    public long H0;
    public long I0;
    public boolean J0;
    public final Context K;
    public boolean K0;
    public final po6 L;
    public boolean L0;
    public final ea3 M;
    public boolean M0;
    public final ea3 N;
    public p64 N0;
    public final ea3 O;
    public ba3 O0;
    public final ah0 P;
    public wo6 P0;
    public final MediaCodec.BufferInfo Q;
    public long Q0;
    public final ArrayDeque R;
    public boolean R0;
    public final lu7 S;
    public boolean S0;
    public final AtomicInteger T;
    public boolean T0;
    public np4 U;
    public long U0;
    public np4 V;
    public long V0;
    public wr3 W;
    public zk2 W0;
    public wr3 X;
    public zk2 X0;
    public h74 Y;
    public er5 Y0;
    public MediaCrypto Z;
    public float a0;
    public float b0;
    public qo6 c0;
    public np4 d0;
    public MediaFormat e0;
    public boolean f0;
    public float g0;
    public ArrayDeque h0;
    public vo6 i0;
    public uo6 j0;
    public byte k0;
    public boolean l0;
    public boolean m0;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public long q0;
    public boolean r0;
    public long s0;
    public int t0;
    public int u0;
    public ByteBuffer v0;
    public boolean w0;
    public boolean x0;
    public boolean y0;
    public boolean z0;

    public xo6(Context context, int i, po6 po6Var) {
        super(i);
        this.K = context.getApplicationContext();
        this.L = po6Var;
        this.T = new AtomicInteger();
        this.M = new ea3(0, 0);
        this.N = new ea3(0, 0);
        this.O = new ea3(2, 0);
        ah0 ah0Var = new ah0(2, 0);
        ah0Var.w = (byte) 32;
        this.P = ah0Var;
        this.Q = new MediaCodec.BufferInfo();
        this.a0 = 1.0f;
        this.b0 = 1.0f;
        this.R = new ArrayDeque();
        this.P0 = wo6.i;
        ah0Var.c(0);
        ah0Var.c.order(ByteOrder.nativeOrder());
        lu7 lu7Var = new lu7();
        lu7Var.a = p20.a;
        lu7Var.c = 0;
        lu7Var.b = 2;
        this.S = lu7Var;
        this.g0 = -1.0f;
        this.k0 = (byte) 0;
        this.B0 = (byte) 0;
        this.t0 = -1;
        this.u0 = -1;
        this.s0 = -9223372036854775807L;
        this.H0 = -9223372036854775807L;
        this.I0 = -9223372036854775807L;
        this.Q0 = -9223372036854775807L;
        this.q0 = -9223372036854775807L;
        this.C0 = (byte) 0;
        this.D0 = (byte) 0;
        this.O0 = new ba3();
        this.T0 = false;
        this.U0 = 0L;
        this.V0 = -9223372036854775807L;
        int i2 = er5.c;
        this.Y0 = fd9.s;
        zk2 zk2Var = zk2.b;
        this.W0 = zk2Var;
        this.X0 = zk2Var;
    }

    public boolean A0(ea3 ea3Var) {
        return false;
    }

    @Override // vg0
    public void B(long j, long j2) {
        boolean z = false;
        if (this.M0) {
            this.M0 = false;
            q0();
        }
        p64 p64Var = this.N0;
        if (p64Var != null) {
            this.N0 = null;
            throw p64Var;
        }
        try {
            if (this.K0) {
                u0();
                return;
            }
            if (this.U != null || s0(2)) {
                d0();
                if (this.x0) {
                    Trace.beginSection("bypassRender");
                    while (L(j, j2)) {
                    }
                    Trace.endSection();
                } else if (this.c0 != null) {
                    this.h.getClass();
                    SystemClock.elapsedRealtime();
                    Trace.beginSection("drainAndFeed");
                    while (P(j, j2)) {
                    }
                    while (Q()) {
                    }
                    Trace.endSection();
                } else {
                    this.O0.d += F(j);
                    s0(1);
                }
                synchronized (this.O0) {
                }
            }
        } catch (MediaCodec.CryptoException e) {
            throw e(e, this.U, false, egc.A(e.getErrorCode()));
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
            to6 N = N(e2, this.j0);
            throw e(N, this.U, z, N.a == 1101 ? 4006 : 4003);
        }
    }

    public boolean B0() {
        return this.E0;
    }

    public boolean C0(uo6 uo6Var) {
        return true;
    }

    public boolean D0() {
        byte b = this.D0;
        if (b == 3 || ((this.l0 && !this.G0) || (this.m0 && (this.F0 || this.C0 == 1)))) {
            return true;
        }
        if (b != 2) {
            return false;
        }
        try {
            H0();
            return false;
        } catch (p64 e) {
            xjd.g("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
            return true;
        }
    }

    @Override // vg0
    public void E(float f, float f2) {
        this.a0 = f;
        this.b0 = f2;
        G0(this.d0);
    }

    public boolean E0(np4 np4Var) {
        return false;
    }

    public abstract int F0(np4 np4Var);

    @Override // vg0
    public final int G(np4 np4Var) {
        try {
            return F0(np4Var);
        } catch (ap6 e) {
            throw this.e(e, np4Var, false, 4002);
        }
    }

    public final void G0(np4 np4Var) {
        if (this.c0 == null || this.D0 == 3 || this.n == 0) {
            return;
        }
        float f = this.b0;
        np4Var.getClass();
        np4[] np4VarArr = this.s;
        np4VarArr.getClass();
        float V = V(f, np4Var, np4VarArr);
        float f2 = this.g0;
        if (f2 == V || V == -1.0f) {
            return;
        }
        if (f2 != -1.0f || V > 0.0f) {
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", V);
            qo6 qo6Var = this.c0;
            qo6Var.getClass();
            qo6Var.setParameters(bundle);
            this.g0 = V;
        }
    }

    @Override // vg0
    public final int H() {
        return 8;
    }

    public final void H0() {
        wr3 wr3Var = this.X;
        wr3Var.getClass();
        qs4 h = wr3Var.h();
        if (h != null) {
            try {
                MediaCrypto mediaCrypto = this.Z;
                mediaCrypto.getClass();
                mediaCrypto.setMediaDrmSession(h.b);
            } catch (MediaCryptoException e) {
                throw e(e, this.U, false, 6006);
            }
        }
        y0(this.X);
        this.C0 = (byte) 0;
        this.D0 = (byte) 0;
    }

    public final void I0(long j) {
        np4 np4Var = (np4) this.P0.d.j(j);
        if (np4Var == null && this.R0 && this.e0 != null) {
            np4Var = (np4) this.P0.d.i();
        }
        if (np4Var != null) {
            this.V = np4Var;
        } else if (!this.f0 || (np4Var = this.V) == null) {
            return;
        }
        l0(np4Var, this.e0);
        this.f0 = false;
        this.R0 = false;
    }

    public final void K(MediaFormat mediaFormat) {
        if (Build.VERSION.SDK_INT >= 29) {
            for (Map.Entry entry : this.W0.a.entrySet()) {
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
        ah0 ah0Var;
        int i;
        int i2;
        int i3;
        u0f.p(!this.K0);
        ah0 ah0Var2 = this.P;
        if (ah0Var2.f()) {
            ByteBuffer byteBuffer = ah0Var2.c;
            int i4 = this.u0;
            int i5 = ah0Var2.s;
            long j3 = ah0Var2.e;
            boolean c0 = c0(this.x, ah0Var2.r);
            boolean isEndOfStream = ah0Var2.isEndOfStream();
            np4 np4Var = this.V;
            np4Var.getClass();
            ah0Var = ah0Var2;
            if (r0(j, j2, null, byteBuffer, i4, 0, i5, j3, c0, isEndOfStream, np4Var)) {
                n0(ah0Var.r);
                ah0Var.clear();
            }
        }
        ah0Var = ah0Var2;
        if (this.J0) {
            this.K0 = true;
            return false;
        }
        ?? r1 = 0;
        boolean z = this.y0;
        ea3 ea3Var = this.O;
        if (z) {
            u0f.p(ah0Var.e(ea3Var));
            this.y0 = false;
        }
        if (this.z0) {
            if (ah0Var.f()) {
                return true;
            }
            this.x0 = false;
            v0();
            this.z0 = false;
            d0();
            if (!this.x0) {
                return false;
            }
        }
        u0f.p(!this.J0);
        ao4 ao4Var = this.c;
        ao4Var.s();
        ea3Var.clear();
        while (true) {
            ea3Var.clear();
            int A = A(ao4Var, ea3Var, r1);
            if (A == -5) {
                k0(ao4Var);
                break;
            }
            if (A != -4) {
                if (A != -3) {
                    llb.c();
                    return r1;
                }
                if (m()) {
                    Y().h = this.H0;
                }
            } else {
                if (ea3Var.isEndOfStream()) {
                    this.J0 = true;
                    Y().h = this.H0;
                    break;
                }
                this.H0 = Math.max(this.H0, ea3Var.e);
                if (m() || this.N.isLastSample()) {
                    Y().h = this.H0;
                }
                byte[] bArr = null;
                if (this.L0) {
                    np4 np4Var2 = this.U;
                    np4Var2.getClass();
                    this.V = np4Var2;
                    if (Objects.equals(np4Var2.t, "audio/opus") && !this.V.w.isEmpty()) {
                        byte[] bArr2 = (byte[]) this.V.w.get(r1);
                        int i6 = ((bArr2[11] & 255) << 8) | (bArr2[10] & 255);
                        mp4 a = this.V.a();
                        a.Q = i6;
                        this.V = new np4(a);
                    }
                    l0(this.V, null);
                    this.L0 = r1;
                }
                ea3Var.d();
                np4 np4Var3 = this.V;
                if (np4Var3 != null && Objects.equals(np4Var3.t, "audio/opus")) {
                    if (ea3Var.hasSupplementalData()) {
                        ea3Var.a = this.V;
                        a0(ea3Var);
                    }
                    if (this.x - ea3Var.e <= 80000) {
                        List list = this.V.w;
                        ea3Var.c.getClass();
                        if (ea3Var.c.limit() - ea3Var.c.position() != 0) {
                            lu7 lu7Var = this.S;
                            if (lu7Var.b == 2 && (list.size() == 1 || list.size() == 3)) {
                                bArr = (byte[]) list.get(r1);
                            }
                            ByteBuffer byteBuffer2 = ea3Var.c;
                            int position = byteBuffer2.position();
                            int limit = byteBuffer2.limit();
                            int i7 = limit - position;
                            int i8 = (i7 + lq7.d4) / lq7.d4;
                            int i9 = i8 + 27 + i7;
                            if (lu7Var.b == 2) {
                                i = bArr != null ? bArr.length + 28 : 47;
                                i9 = i + 44 + i9;
                            } else {
                                i = r1;
                            }
                            if (lu7Var.a.capacity() < i9) {
                                lu7Var.a = ByteBuffer.allocate(i9).order(ByteOrder.LITTLE_ENDIAN);
                            } else {
                                lu7Var.a.clear();
                            }
                            ByteBuffer byteBuffer3 = lu7Var.a;
                            if (lu7Var.b == 2) {
                                if (bArr != null) {
                                    lu7.d(byteBuffer3, 0L, 0, 1, true);
                                    i3 = limit;
                                    byteBuffer3.put(t6f.a(bArr.length));
                                    byteBuffer3.put(bArr);
                                    i2 = position;
                                    byteBuffer3.putInt(22, egc.p(byteBuffer3.arrayOffset(), bArr.length + 28, 0, byteBuffer3.array()));
                                    byteBuffer3.position(bArr.length + 28);
                                } else {
                                    i2 = position;
                                    i3 = limit;
                                    byteBuffer3.put(lu7.d);
                                }
                                byteBuffer3.put(lu7.e);
                            } else {
                                i2 = position;
                                i3 = limit;
                            }
                            int b = lu7Var.c + ((int) ((tze.b(byteBuffer2.get(0), byteBuffer2.limit() > 1 ? byteBuffer2.get(1) : (byte) 0) * 48000) / 1000000));
                            lu7Var.c = b;
                            lu7.d(byteBuffer3, b, lu7Var.b, i8, false);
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
                            if (lu7Var.b == 2) {
                                byteBuffer3.putInt(i + 66, egc.p(byteBuffer3.arrayOffset() + i + 44, byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                            } else {
                                byteBuffer3.putInt(22, egc.p(byteBuffer3.arrayOffset(), byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                            }
                            lu7Var.b++;
                            lu7Var.a = byteBuffer3;
                            ea3Var.clear();
                            ea3Var.c(lu7Var.a.remaining());
                            ea3Var.c.put(lu7Var.a);
                            ea3Var.d();
                        }
                    }
                }
                if (ah0Var.f()) {
                    long j4 = this.x;
                    if (c0(j4, ah0Var.r) != c0(j4, ea3Var.e)) {
                        break;
                    }
                }
                if (!ah0Var.e(ea3Var)) {
                    break;
                }
                r1 = 0;
            }
        }
        this.y0 = true;
        if (ah0Var.f()) {
            ah0Var.d();
        }
        return ah0Var.f() || this.J0 || this.z0;
    }

    public abstract ia3 M(uo6 uo6Var, np4 np4Var, np4 np4Var2, boolean z);

    public to6 N(IllegalStateException illegalStateException, uo6 uo6Var) {
        return new to6(illegalStateException, uo6Var);
    }

    public final boolean O() {
        if (!this.E0) {
            H0();
            return true;
        }
        this.C0 = (byte) 1;
        if (D0()) {
            this.D0 = (byte) 3;
            return false;
        }
        this.D0 = (byte) 2;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0149  */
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
        np4 np4Var;
        qo6 qo6Var = this.c0;
        qo6Var.getClass();
        int i3 = this.u0;
        MediaCodec.BufferInfo bufferInfo = this.Q;
        if (i3 < 0) {
            int g = qo6Var.g(bufferInfo);
            if (g < 0) {
                if (g != -2) {
                    if (this.p0 && (this.J0 || this.C0 == 2)) {
                        q0();
                    }
                    long j4 = this.q0;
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
                this.G0 = true;
                qo6 qo6Var2 = this.c0;
                qo6Var2.getClass();
                MediaFormat outputFormat = qo6Var2.getOutputFormat();
                if (this.k0 != 0 && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
                    this.o0 = true;
                    return true;
                }
                if (Build.VERSION.SDK_INT >= 29 && !this.Y0.isEmpty()) {
                    zk2 zk2Var = new zk2(zk2.a(outputFormat, this.Y0).a);
                    if (!zk2Var.equals(this.X0)) {
                        this.X0 = zk2Var;
                        i0(zk2Var);
                    }
                }
                this.e0 = outputFormat;
                this.f0 = true;
                return true;
            }
            long j6 = this.V0;
            this.w0 = j6 != -9223372036854775807L && bufferInfo.presentationTimeUs <= j6;
            bufferInfo.presentationTimeUs -= this.U0;
            if (this.o0) {
                this.o0 = false;
                qo6Var.c(g);
                return true;
            }
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                q0();
                return false;
            }
            this.u0 = g;
            ByteBuffer outputBuffer = qo6Var.getOutputBuffer(g);
            this.v0 = outputBuffer;
            if (outputBuffer != null) {
                outputBuffer.position(bufferInfo.offset);
                this.v0.limit(bufferInfo.offset + bufferInfo.size);
            }
            I0(bufferInfo.presentationTimeUs);
        }
        wo6 wo6Var = this.P0;
        wo6 wo6Var2 = wo6.i;
        if ((wo6Var.f & 1) != 0) {
            long j7 = wo6Var.e;
            if (j7 != -9223372036854775807L && bufferInfo.presentationTimeUs - wo6Var.c >= j7) {
                z = true;
                z2 = !this.w0 || this.T0 || bufferInfo.presentationTimeUs < this.x || z;
                long j8 = wo6Var.h;
                z3 = j8 == -9223372036854775807L && j8 <= bufferInfo.presentationTimeUs && !z;
                byteBuffer = this.v0;
                i = this.u0;
                i2 = bufferInfo.flags;
                j3 = bufferInfo.presentationTimeUs;
                np4Var = this.V;
                np4Var.getClass();
                if (r0(j, j2, qo6Var, byteBuffer, i, i2, 1, j3, z2, z3, np4Var)) {
                    return false;
                }
                n0(bufferInfo.presentationTimeUs);
                boolean z4 = (bufferInfo.flags & 4) != 0;
                if (!z4 && this.F0 && z3) {
                    this.h.getClass();
                    this.q0 = System.currentTimeMillis();
                }
                this.u0 = -1;
                this.v0 = null;
                if (!z4) {
                    return true;
                }
                q0();
                return false;
            }
        }
        z = false;
        if (this.w0) {
        }
        long j82 = wo6Var.h;
        if (j82 == -9223372036854775807L) {
        }
        byteBuffer = this.v0;
        i = this.u0;
        i2 = bufferInfo.flags;
        j3 = bufferInfo.presentationTimeUs;
        np4Var = this.V;
        np4Var.getClass();
        if (r0(j, j2, qo6Var, byteBuffer, i, i2, 1, j3, z2, z3, np4Var)) {
        }
    }

    public final boolean Q() {
        wo6 Y = Y();
        rw9 rw9Var = this.r;
        rw9Var.getClass();
        Y.f = rw9Var.a();
        qo6 qo6Var = this.c0;
        if (qo6Var != null && this.C0 != 2 && !this.J0) {
            int i = this.t0;
            ea3 ea3Var = this.N;
            if (i < 0) {
                int f = qo6Var.f();
                this.t0 = f;
                if (f >= 0) {
                    ea3Var.c = qo6Var.getInputBuffer(f);
                    ea3Var.clear();
                }
            }
            if (this.C0 == 1) {
                if (!this.p0) {
                    this.F0 = true;
                    qo6Var.b(this.t0, 0, 4, 0L);
                    this.t0 = -1;
                    ea3Var.c = null;
                }
                this.C0 = (byte) 2;
                return false;
            }
            if (this.n0) {
                this.n0 = false;
                ByteBuffer byteBuffer = ea3Var.c;
                byteBuffer.getClass();
                byteBuffer.put(Z0);
                qo6Var.b(this.t0, 38, 0, 0L);
                this.t0 = -1;
                ea3Var.c = null;
                this.E0 = true;
                return true;
            }
            if (this.B0 == 1) {
                int i2 = 0;
                while (true) {
                    np4 np4Var = this.d0;
                    np4Var.getClass();
                    if (i2 >= np4Var.w.size()) {
                        break;
                    }
                    byte[] bArr = (byte[]) this.d0.w.get(i2);
                    ByteBuffer byteBuffer2 = ea3Var.c;
                    byteBuffer2.getClass();
                    byteBuffer2.put(bArr);
                    i2++;
                }
                this.B0 = (byte) 2;
            }
            ByteBuffer byteBuffer3 = ea3Var.c;
            byteBuffer3.getClass();
            int position = byteBuffer3.position();
            ao4 ao4Var = this.c;
            ao4Var.s();
            try {
                qo6Var.i(new g44(this, ao4Var, (byte) 29));
                int i3 = this.T.get();
                if (i3 == -3) {
                    if (m()) {
                        wo6 Y2 = Y();
                        wo6 Y3 = Y();
                        wo6 wo6Var = wo6.i;
                        Y2.h = (Y3.f & 1) != 0 ? this.I0 : this.H0;
                        return false;
                    }
                } else {
                    if (i3 == -5) {
                        if (this.B0 == 2) {
                            ea3Var.clear();
                            this.B0 = (byte) 1;
                        }
                        k0(ao4Var);
                        return true;
                    }
                    if (!ea3Var.isEndOfStream()) {
                        if (this.E0 || ea3Var.isKeyFrame()) {
                            long j = ea3Var.e;
                            if (!A0(ea3Var)) {
                                boolean flag = ea3Var.getFlag(TLObject.FLAG_30);
                                if (flag) {
                                    r43 r43Var = ea3Var.b;
                                    if (position == 0) {
                                        r43Var.getClass();
                                    } else {
                                        int[] iArr = r43Var.d;
                                        if (iArr == null) {
                                            iArr = new int[1];
                                            r43Var.d = iArr;
                                            r43Var.i.numBytesOfClearData = iArr;
                                        }
                                        iArr[0] = iArr[0] + position;
                                    }
                                }
                                if (this.L0) {
                                    wo6 Y4 = Y();
                                    iq iqVar = Y4.d;
                                    np4 np4Var2 = this.U;
                                    np4Var2.getClass();
                                    iqVar.a(j, np4Var2);
                                    Y4.g = true;
                                    this.L0 = false;
                                }
                                if (this.T0) {
                                    long j2 = this.H0;
                                    long j3 = this.U0;
                                    this.V0 = j2 + j3;
                                    if (j <= j2) {
                                        this.U0 = (j2 - j) + 1 + j3;
                                    }
                                    this.H0 = j;
                                    this.I0 = j;
                                    this.T0 = false;
                                }
                                this.H0 = Math.max(this.H0, j);
                                long j4 = this.I;
                                if (j4 == -9223372036854775807L || j - Y().c < j4) {
                                    this.I0 = Math.max(this.I0, j);
                                }
                                if (m() || ea3Var.isLastSample()) {
                                    wo6 Y5 = Y();
                                    wo6 Y6 = Y();
                                    wo6 wo6Var2 = wo6.i;
                                    Y5.h = (Y6.f & 1) != 0 ? this.I0 : this.H0;
                                }
                                ea3Var.d();
                                if (ea3Var.hasSupplementalData()) {
                                    a0(ea3Var);
                                }
                                p0(ea3Var);
                                int U = U(ea3Var);
                                long j5 = j + this.U0;
                                int i4 = this.t0;
                                if (flag) {
                                    qo6Var.a(i4, ea3Var.b, j5, U);
                                } else {
                                    ByteBuffer byteBuffer4 = ea3Var.c;
                                    byteBuffer4.getClass();
                                    qo6Var.b(i4, byteBuffer4.limit(), U, j5);
                                }
                                this.t0 = -1;
                                ea3Var.c = null;
                                this.E0 = true;
                                this.B0 = (byte) 0;
                                this.O0.c++;
                                return true;
                            }
                        } else {
                            ea3Var.clear();
                            this.O0.d++;
                            if (this.B0 == 2) {
                                this.B0 = (byte) 1;
                                return true;
                            }
                        }
                        return true;
                    }
                    wo6 Y7 = Y();
                    wo6 Y8 = Y();
                    wo6 wo6Var3 = wo6.i;
                    Y7.h = (Y8.f & 1) != 0 ? this.I0 : this.H0;
                    if (this.B0 == 2) {
                        ea3Var.clear();
                        this.B0 = (byte) 1;
                    }
                    this.J0 = true;
                    if (!this.E0) {
                        q0();
                        return false;
                    }
                    if (!this.p0) {
                        this.F0 = true;
                        qo6Var.b(this.t0, 0, 4, 0L);
                        this.t0 = -1;
                        ea3Var.c = null;
                        return false;
                    }
                }
            } catch (da3 e) {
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
            qo6 qo6Var = this.c0;
            qo6Var.getClass();
            qo6Var.flush();
        } finally {
            w0();
        }
    }

    public final boolean S() {
        if (this.c0 != null) {
            if (D0()) {
                t0();
                return true;
            }
            if (B0()) {
                R();
                return false;
            }
            if (this.E0) {
                this.T0 = true;
            }
        }
        return false;
    }

    public final List T(boolean z) {
        np4 np4Var = this.U;
        np4Var.getClass();
        ArrayList W = W(np4Var, z);
        if (!W.isEmpty() || !z) {
            return W;
        }
        ArrayList W2 = W(np4Var, false);
        if (!W2.isEmpty()) {
            xjd.f("MediaCodecRenderer", "Drm session requires secure decoder for " + np4Var.t + ", but no secure decoder available. Trying to proceed with " + W2 + ".");
        }
        return W2;
    }

    public int U(ea3 ea3Var) {
        return 0;
    }

    public float V(float f, np4 np4Var, np4[] np4VarArr) {
        MediaFormat mediaFormat;
        int i = -1;
        for (np4 np4Var2 : np4VarArr) {
            int i2 = np4Var2.P;
            if (i2 != -1) {
                i = Math.max(i, i2);
            }
        }
        if (i == -1 && (mediaFormat = this.e0) != null && mediaFormat.containsKey("sample-rate")) {
            i = mediaFormat.getInteger("sample-rate");
        }
        if (i == -1) {
            return -1.0f;
        }
        return i * f;
    }

    public abstract ArrayList W(np4 np4Var, boolean z);

    public long X(long j, long j2, boolean z) {
        return super.j(j, j2);
    }

    public final wo6 Y() {
        ArrayDeque arrayDeque = this.R;
        return !arrayDeque.isEmpty() ? (wo6) arrayDeque.getLast() : this.P0;
    }

    public abstract ep Z(uo6 uo6Var, np4 np4Var, MediaCrypto mediaCrypto, float f);

    public abstract void a0(ea3 ea3Var);

    /* JADX WARN: Removed duplicated region for block: B:27:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0197  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0(uo6 uo6Var, MediaCrypto mediaCrypto) {
        byte b;
        this.j0 = uo6Var;
        np4 np4Var = this.U;
        np4Var.getClass();
        String str = uo6Var.a;
        float f = this.b0;
        np4[] np4VarArr = this.s;
        np4VarArr.getClass();
        float V = V(f, np4Var, np4VarArr);
        if (V <= 0.0f) {
            V = -1.0f;
        }
        this.h.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ep Z = Z(uo6Var, np4Var, mediaCrypto, V);
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            sj8 sj8Var = this.f;
            sj8Var.getClass();
            yz.y(Z, sj8Var);
        }
        try {
            Trace.beginSection("createCodec:" + str);
            qo6 a = this.L.a(Z);
            this.c0 = a;
            this.r0 = a.h(new h44((Object) this, (byte) 18));
            Trace.endSection();
            this.h.getClass();
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (!uo6Var.e(this.K, np4Var)) {
                String c = np4.c(np4Var);
                Locale locale = Locale.US;
                xjd.f("MediaCodecRenderer", b00.j("Format exceeds selected codec's capabilities [", c, ", ", str, "]"));
            }
            this.g0 = V;
            this.d0 = np4Var;
            HashSet hashSet = mv6.a;
            boolean z = false;
            if (i <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
                String str2 = Build.MODEL;
                if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                    b = 2;
                    this.k0 = b;
                    this.l0 = i != 29 && "c2.android.aac.decoder".equals(str);
                    this.m0 = i != 23 && "OMX.google.vorbis.decoder".equals(str);
                    String str3 = uo6Var.a;
                    if ((i <= 25 && "OMX.rk.video_decoder.avc".equals(str3)) || ((i <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str3) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str3) || "OMX.bcm.vdec.avc.tunnel".equals(str3) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str3) || "OMX.bcm.vdec.hevc.tunnel".equals(str3) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str3))) || ("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && uo6Var.f))) {
                        z = true;
                    }
                    this.p0 = z;
                    this.c0.getClass();
                    if (this.n == 2) {
                        this.h.getClass();
                        this.s0 = SystemClock.elapsedRealtime() + 1000;
                    }
                    this.O0.a++;
                    long j = elapsedRealtime2 - elapsedRealtime;
                    if (i >= 31 && !this.Y0.isEmpty()) {
                        qo6 qo6Var = this.c0;
                        qo6Var.getClass();
                        qo6Var.l(new ArrayList(this.Y0));
                    }
                    h0(elapsedRealtime2, j, str);
                }
            }
            if (i < 24 && ("OMX.Nvidia.h264.decode".equals(str) || "OMX.Nvidia.h264.decode.secure".equals(str))) {
                String str4 = Build.DEVICE;
                if ("flounder".equals(str4) || "flounder_lte".equals(str4) || "grouper".equals(str4) || "tilapia".equals(str4)) {
                    b = 1;
                    this.k0 = b;
                    this.l0 = i != 29 && "c2.android.aac.decoder".equals(str);
                    this.m0 = i != 23 && "OMX.google.vorbis.decoder".equals(str);
                    String str32 = uo6Var.a;
                    if (i <= 25) {
                        z = true;
                        this.p0 = z;
                        this.c0.getClass();
                        if (this.n == 2) {
                        }
                        this.O0.a++;
                        long j2 = elapsedRealtime2 - elapsedRealtime;
                        if (i >= 31) {
                            qo6 qo6Var2 = this.c0;
                            qo6Var2.getClass();
                            qo6Var2.l(new ArrayList(this.Y0));
                        }
                        h0(elapsedRealtime2, j2, str);
                    }
                    z = true;
                    this.p0 = z;
                    this.c0.getClass();
                    if (this.n == 2) {
                    }
                    this.O0.a++;
                    long j22 = elapsedRealtime2 - elapsedRealtime;
                    if (i >= 31) {
                    }
                    h0(elapsedRealtime2, j22, str);
                }
            }
            b = 0;
            this.k0 = b;
            this.l0 = i != 29 && "c2.android.aac.decoder".equals(str);
            this.m0 = i != 23 && "OMX.google.vorbis.decoder".equals(str);
            String str322 = uo6Var.a;
            if (i <= 25) {
            }
            z = true;
            this.p0 = z;
            this.c0.getClass();
            if (this.n == 2) {
            }
            this.O0.a++;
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
        np4 np4Var = this.V;
        return np4Var == null || !Objects.equals(np4Var.t, "audio/opus") || j - j2 > 80000;
    }

    @Override // vg0, vj8
    public void d(int i, Object obj) {
        int i2;
        if (i == 11) {
            h74 h74Var = (h74) obj;
            h74Var.getClass();
            this.Y = h74Var;
            return;
        }
        if (i != 21) {
            if (i != 22 || (i2 = Build.VERSION.SDK_INT) < 29) {
                return;
            }
            obj.getClass();
            er5 er5Var = (er5) obj;
            if (this.Y0.equals(er5Var)) {
                return;
            }
            if (i2 >= 31) {
                HashSet hashSet = new HashSet(er5Var);
                HashSet hashSet2 = new HashSet();
                tdc it = this.Y0.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (!hashSet.remove(str)) {
                        hashSet2.add(str);
                    }
                }
                qo6 qo6Var = this.c0;
                if (qo6Var != null) {
                    if (!hashSet2.isEmpty()) {
                        qo6Var.n(new ArrayList(hashSet2));
                    }
                    if (!hashSet.isEmpty()) {
                        qo6Var.l(new ArrayList(hashSet));
                    }
                }
            }
            this.Y0 = er5Var;
            return;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            obj.getClass();
            zk2 zk2Var = (zk2) obj;
            this.W0 = zk2Var;
            qo6 qo6Var2 = this.c0;
            if (qo6Var2 != null) {
                Bundle bundle = new Bundle();
                for (Map.Entry entry : zk2Var.a.entrySet()) {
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
                qo6Var2.setParameters(bundle);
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
        np4 np4Var;
        if (this.c0 != null || this.x0 || (np4Var = this.U) == null) {
            return;
        }
        String str = np4Var.t;
        boolean z = true;
        if (this.X == null && E0(np4Var)) {
            this.x0 = false;
            v0();
            boolean equals = "audio/mp4a-latm".equals(str);
            ah0 ah0Var = this.P;
            if (equals || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
                ah0Var.w = (byte) 32;
            } else {
                ah0Var.w = (byte) 1;
            }
            this.x0 = true;
            return;
        }
        y0(this.X);
        if (this.W != null) {
            u0f.p(this.Z == null);
            wr3 wr3Var = this.W;
            qs4 h = wr3Var.h();
            HashSet hashSet = mv6.a;
            if (qs4.c && h != null) {
                int e = wr3Var.e();
                if (e == 1) {
                    vr3 g = wr3Var.g();
                    g.getClass();
                    throw e(g, this.U, false, g.a);
                }
            }
            if (h != null) {
                try {
                    this.Z = new MediaCrypto(h.a, h.b);
                } catch (MediaCryptoException e2) {
                    throw e(e2, this.U, false, 6006);
                }
            }
        }
        try {
            wr3 wr3Var2 = this.W;
            if (wr3Var2 != null && (wr3Var2.e() == 3 || this.W.e() == 4)) {
                wr3 wr3Var3 = this.W;
                str.getClass();
            }
            z = false;
            e0(this.Z, z);
            MediaCrypto mediaCrypto = this.Z;
            if (mediaCrypto == null || this.c0 != null) {
                return;
            }
            mediaCrypto.release();
            this.Z = null;
        } catch (vo6 e3) {
            throw e(e3, np4Var, false, 4001);
        }
    }

    public final void e0(MediaCrypto mediaCrypto, boolean z) {
        np4 np4Var = this.U;
        np4Var.getClass();
        if (this.h0 == null) {
            try {
                List T = T(z);
                this.h0 = new ArrayDeque();
                ArrayList arrayList = (ArrayList) T;
                if (!arrayList.isEmpty()) {
                    this.h0.add((uo6) arrayList.get(0));
                }
                this.i0 = null;
            } catch (ap6 e) {
                throw new vo6(np4Var, e, z, -49998);
            }
        }
        if (this.h0.isEmpty()) {
            throw new vo6(np4Var, null, z, -49999);
        }
        ArrayDeque arrayDeque = this.h0;
        arrayDeque.getClass();
        while (this.c0 == null) {
            uo6 uo6Var = (uo6) arrayDeque.peekFirst();
            uo6Var.getClass();
            if (!f0(np4Var) || !C0(uo6Var)) {
                return;
            }
            try {
                b0(uo6Var, mediaCrypto);
            } catch (Exception e2) {
                xjd.g("MediaCodecRenderer", "Failed to initialize decoder: " + uo6Var, e2);
                arrayDeque.removeFirst();
                vo6 vo6Var = new vo6("Decoder init failed: " + uo6Var.a + ", " + np4Var, e2, np4Var.t, z, uo6Var, e2 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e2).getDiagnosticInfo() : null);
                g0(vo6Var);
                vo6 vo6Var2 = this.i0;
                if (vo6Var2 == null) {
                    this.i0 = vo6Var;
                } else {
                    this.i0 = new vo6(vo6Var2.getMessage(), vo6Var2.getCause(), vo6Var2.a, vo6Var2.b, vo6Var2.c, vo6Var2.d);
                }
                if (arrayDeque.isEmpty()) {
                    throw this.i0;
                }
            }
        }
        this.h0 = null;
    }

    public boolean f0(np4 np4Var) {
        return true;
    }

    public abstract void g0(Exception exc);

    public abstract void h0(long j, long j2, String str);

    public abstract void i0(zk2 zk2Var);

    @Override // vg0
    public final long j(long j, long j2) {
        return X(j, j2, this.r0);
    }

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
    public ia3 k0(ao4 ao4Var) {
        np4 np4Var;
        int i;
        String str;
        Pair b;
        boolean z = true;
        this.L0 = true;
        np4 np4Var2 = (np4) ao4Var.c;
        np4Var2.getClass();
        String str2 = np4Var2.t;
        if (str2 == null) {
            throw e(new IllegalArgumentException("Sample MIME type is null."), np4Var2, false, 4005);
        }
        if (!str2.equals("video/av01") && !str2.equals("video/x-vnd.on2.vp9")) {
            if (str2.equals("video/dolby-vision")) {
                byte[] bArr = bl2.a;
                if (str2.equals("video/dolby-vision") && (b = bl2.b(np4Var2)) != null) {
                    int intValue = ((Integer) b.first).intValue();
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
            np4Var = np4Var2;
            wr3 wr3Var = (wr3) ao4Var.b;
            ls2.C(this.X, wr3Var);
            this.X = wr3Var;
            this.U = np4Var;
            if (this.x0) {
                this.z0 = true;
                return null;
            }
            qo6 qo6Var = this.c0;
            if (qo6Var == null) {
                this.h0 = null;
                d0();
                return null;
            }
            uo6 uo6Var = this.j0;
            uo6Var.getClass();
            np4 np4Var3 = this.d0;
            np4Var3.getClass();
            wr3 wr3Var2 = this.W;
            wr3 wr3Var3 = this.X;
            if (wr3Var2 != wr3Var3) {
                if (wr3Var3 != null && wr3Var2 != null && wr3Var3.h() != null && wr3Var2.h() != null && qs4.class.equals(qs4.class) && wr3Var3.a().equals(wr3Var2.a())) {
                    UUID uuid = p51.f;
                    if (!uuid.equals(wr3Var2.a()) && !uuid.equals(wr3Var3.a())) {
                        if (!uo6Var.f) {
                            if (wr3Var3.e() != 2) {
                                if (wr3Var3.e() == 3 || wr3Var3.e() == 4) {
                                    String str3 = np4Var.t;
                                    str3.getClass();
                                }
                            }
                        }
                    }
                }
                if (this.E0) {
                    this.C0 = (byte) 1;
                    this.D0 = (byte) 3;
                } else {
                    t0();
                    d0();
                }
                return new ia3(uo6Var.a, np4Var3, np4Var, 0, 128);
            }
            boolean z2 = this.X != this.W;
            ia3 M = M(uo6Var, np4Var3, np4Var, Y().g);
            byte b2 = M.d;
            if (b2 != 0) {
                if (b2 == 1) {
                    G0(np4Var);
                    this.d0 = np4Var;
                    if (!z2) {
                        if (this.E0) {
                            this.C0 = (byte) 1;
                            if (D0()) {
                                this.D0 = (byte) 3;
                                i = 2;
                            } else {
                                this.D0 = (byte) 1;
                            }
                        }
                    }
                } else if (b2 == 2) {
                    G0(np4Var);
                    this.A0 = true;
                    this.B0 = (byte) 1;
                    byte b3 = this.k0;
                    if (b3 != 2 && (b3 != 1 || np4Var.A != np4Var3.A || np4Var.B != np4Var3.B)) {
                        z = false;
                    }
                    this.n0 = z;
                    this.d0 = np4Var;
                    if (z2) {
                    }
                } else {
                    if (b2 != 3) {
                        llb.c();
                        return null;
                    }
                    G0(np4Var);
                    this.d0 = np4Var;
                    if (z2) {
                    }
                }
                return (b2 != 0 || (this.c0 == qo6Var && this.D0 != 3)) ? M : new ia3(uo6Var.a, np4Var3, np4Var, 0, i);
            }
            if (this.E0) {
                this.C0 = (byte) 1;
                this.D0 = (byte) 3;
            } else {
                t0();
                d0();
            }
            i = 0;
            if (b2 != 0) {
            }
        }
        if (!np4Var2.w.isEmpty()) {
            mp4 a = np4Var2.a();
            a.v = null;
            np4Var = new np4(a);
            wr3 wr3Var4 = (wr3) ao4Var.b;
            ls2.C(this.X, wr3Var4);
            this.X = wr3Var4;
            this.U = np4Var;
            if (this.x0) {
            }
        }
        np4Var = np4Var2;
        wr3 wr3Var42 = (wr3) ao4Var.b;
        ls2.C(this.X, wr3Var42);
        this.X = wr3Var42;
        this.U = np4Var;
        if (this.x0) {
        }
    }

    public abstract void l0(np4 np4Var, MediaFormat mediaFormat);

    public void n0(long j) {
        this.Q0 = Math.max(j, this.Q0);
        while (true) {
            ArrayDeque arrayDeque = this.R;
            if (arrayDeque.isEmpty() || j < ((wo6) arrayDeque.peek()).a) {
                return;
            }
            wo6 wo6Var = (wo6) arrayDeque.poll();
            wo6Var.getClass();
            z0(wo6Var);
            o0();
        }
    }

    public abstract void o0();

    @Override // vg0
    public void q() {
        this.U = null;
        z0(wo6.i);
        this.R.clear();
        if (!this.x0) {
            S();
        } else {
            this.x0 = false;
            v0();
        }
    }

    public final void q0() {
        byte b = this.D0;
        if (b == 1) {
            R();
            return;
        }
        if (b == 2) {
            R();
            H0();
        } else if (b != 3) {
            this.K0 = true;
            u0();
        } else {
            t0();
            d0();
        }
    }

    public abstract boolean r0(long j, long j2, qo6 qo6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, np4 np4Var);

    @Override // vg0
    public void s(long j, boolean z, boolean z2) {
        ArrayDeque arrayDeque = this.R;
        if (!arrayDeque.isEmpty()) {
            this.P0 = (wo6) arrayDeque.getLast();
        }
        arrayDeque.clear();
        if (z2) {
            this.J0 = false;
            this.K0 = false;
            this.M0 = false;
            if (this.x0) {
                v0();
            } else if (S()) {
                d0();
            }
            if (this.P0.d.p() > 0) {
                this.L0 = true;
            }
            this.P0.d.c();
            this.P0.g = false;
        }
    }

    public final boolean s0(int i) {
        ao4 ao4Var = this.c;
        ao4Var.s();
        ea3 ea3Var = this.M;
        ea3Var.clear();
        int A = A(ao4Var, ea3Var, i | 4);
        if (A == -5) {
            k0(ao4Var);
            return true;
        }
        if (A != -4 || !ea3Var.isEndOfStream()) {
            return false;
        }
        this.J0 = true;
        q0();
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0040, code lost:
    
        r3.Z = null;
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
            qo6 qo6Var = this.c0;
            if (qo6Var != null) {
                qo6Var.release();
                this.O0.b++;
                uo6 uo6Var = this.j0;
                uo6Var.getClass();
                j0(uo6Var.a);
            }
        } finally {
            this.c0 = null;
            MediaCrypto mediaCrypto = this.Z;
            if (mediaCrypto != null) {
                mediaCrypto.release();
            }
        }
    }

    public abstract void u0();

    public final void v0() {
        this.H0 = -9223372036854775807L;
        this.I0 = -9223372036854775807L;
        Y().h = -9223372036854775807L;
        this.Q0 = -9223372036854775807L;
        this.z0 = false;
        this.P.clear();
        this.O.clear();
        this.y0 = false;
        ByteBuffer byteBuffer = p20.a;
        lu7 lu7Var = this.S;
        lu7Var.a = byteBuffer;
        lu7Var.c = 0;
        lu7Var.b = 2;
    }

    public void w0() {
        this.t0 = -1;
        this.N.c = null;
        this.u0 = -1;
        this.v0 = null;
        this.H0 = -9223372036854775807L;
        this.I0 = -9223372036854775807L;
        Y().h = -9223372036854775807L;
        this.Q0 = -9223372036854775807L;
        this.s0 = -9223372036854775807L;
        this.F0 = false;
        this.q0 = -9223372036854775807L;
        this.E0 = false;
        this.n0 = false;
        this.o0 = false;
        this.w0 = false;
        this.C0 = (byte) 0;
        this.D0 = (byte) 0;
        this.B0 = this.A0 ? (byte) 1 : (byte) 0;
        this.T0 = false;
        this.U0 = 0L;
        this.V0 = -9223372036854775807L;
    }

    public final void x0() {
        w0();
        this.N0 = null;
        this.h0 = null;
        this.j0 = null;
        this.d0 = null;
        this.e0 = null;
        this.f0 = false;
        this.G0 = false;
        this.g0 = -1.0f;
        this.k0 = (byte) 0;
        this.l0 = false;
        this.m0 = false;
        this.p0 = false;
        this.r0 = false;
        this.A0 = false;
        this.B0 = (byte) 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
    
        if (r2 >= r0) goto L16;
     */
    @Override // vg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void y(np4[] np4VarArr, long j, long j2, a27 a27Var) {
        long j3 = this.I;
        rw9 rw9Var = this.r;
        rw9Var.getClass();
        int a = rw9Var.a();
        if (this.P0.c == -9223372036854775807L) {
            z0(new wo6(-9223372036854775807L, j, j2, j3, a));
            if (this.S0) {
                o0();
                return;
            }
            return;
        }
        ArrayDeque arrayDeque = this.R;
        if (arrayDeque.isEmpty()) {
            long j4 = this.H0;
            if (j4 != -9223372036854775807L) {
                long j5 = this.Q0;
                if (j5 != -9223372036854775807L) {
                }
            }
            z0(new wo6(-9223372036854775807L, j, j2, j3, a));
            if (this.P0.c != -9223372036854775807L) {
                o0();
                return;
            }
            return;
        }
        arrayDeque.add(new wo6(this.H0, j, j2, j3, a));
    }

    public final void y0(wr3 wr3Var) {
        ls2.C(this.W, wr3Var);
        this.W = wr3Var;
    }

    @Override // vg0
    public final void z() {
        Y().e = this.I;
    }

    public final void z0(wo6 wo6Var) {
        this.P0 = wo6Var;
        long j = wo6Var.c;
        if (j != -9223372036854775807L) {
            this.R0 = true;
            m0(j);
        }
    }

    public void m0(long j) {
    }

    public void p0(ea3 ea3Var) {
    }
}
