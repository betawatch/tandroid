// default package

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Trace;
import android.view.Surface;
import j$.util.Objects;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class we3 {
    public final MediaCodec.BufferInfo a;
    public final MediaFormat b;
    public final ew4 c;
    public final MediaCodec d;
    public final Surface e;
    public final int f;
    public final boolean g;
    public final boolean h;
    public final AtomicBoolean i;
    public ew4 j;
    public ByteBuffer k;
    public int l;
    public int m;
    public boolean n;
    public boolean o;

    /* JADX WARN: Multi-variable type inference failed */
    public we3(Context context, ew4 ew4Var, MediaFormat mediaFormat, String str, boolean z, Surface surface) {
        MediaCodec mediaCodec;
        this.c = ew4Var;
        this.b = mediaFormat;
        this.g = z;
        String str2 = ew4Var.t;
        str2.getClass();
        boolean m = ns7.m(str2);
        this.h = m;
        this.a = new MediaCodec.BufferInfo();
        this.l = -1;
        this.m = -1;
        this.i = new AtomicBoolean();
        nd3.a(z, m);
        int i = Build.VERSION.SDK_INT;
        boolean z2 = false;
        Object[] objArr = i >= 31 && ud.j(mediaFormat, "color-transfer-request", 0) == 3;
        Surface surface2 = null;
        try {
            mediaCodec = MediaCodec.createByCodecName(str);
        } catch (Exception e) {
            e = e;
            mediaCodec = null;
        }
        try {
            Trace.beginSection("configureCodec");
            mediaCodec.configure(mediaFormat, surface, (MediaCrypto) null, !z ? 1 : 0);
            Trace.endSection();
            if (objArr != false) {
                MediaFormat inputFormat = mediaCodec.getInputFormat();
                if (i >= 31 && ud.j(inputFormat, "color-transfer-request", 0) == 3) {
                    z2 = true;
                }
                nif.e("Tone-mapping requested but not supported by the decoder.", z2);
            }
            if (m && !z) {
                surface2 = mediaCodec.createInputSurface();
            }
            Trace.beginSection("startCodec");
            mediaCodec.start();
            Trace.endSection();
            this.d = mediaCodec;
            this.e = surface2;
            this.f = ovc.Q(context) ? 1 : 5;
        } catch (Exception e2) {
            e = e2;
            v0e.c("DefaultCodec", "MediaCodec error", e);
            if (surface2 != null) {
                surface2.release();
            }
            if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw td4.c(e, ((e instanceof IOException) || (e instanceof MediaCodec.CodecException)) ? z ? 3001 : 4001 : e instanceof IllegalArgumentException ? z ? 3003 : 4003 : 1001, new w84(mediaFormat.toString(), str, this.h, z));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x034f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ew4 a(MediaFormat mediaFormat, boolean z, es7 es7Var) {
        String string;
        int i;
        int i2;
        rp2 rp2Var;
        int j;
        int j2;
        int j3;
        Object[] objArr;
        int i3;
        ByteBuffer byteBuffer;
        byte[] bArr;
        int i4;
        dw4 dw4Var = new dw4();
        dw4Var.s = ns7.n(mediaFormat.getString("mime"));
        dw4Var.d = mediaFormat.getString("language");
        dw4Var.j = ud.j(mediaFormat, "max-bitrate", -1);
        dw4Var.i = ud.j(mediaFormat, "bitrate", -1);
        if (Objects.equals(mediaFormat.getString("mime"), "video/3gpp") && mediaFormat.containsKey("profile") && mediaFormat.containsKey("level")) {
            int integer = mediaFormat.getInteger("profile");
            byte[] bArr2 = go2.a;
            int i5 = integer != 1 ? integer != 2 ? integer != 4 ? integer != 8 ? integer != 16 ? integer != 32 ? integer != 64 ? integer != 128 ? integer != 256 ? -1 : 8 : 7 : 6 : 5 : 4 : 3 : 2 : 1 : 0;
            int integer2 = mediaFormat.getInteger("level");
            int i6 = integer2 != 1 ? integer2 != 2 ? integer2 != 4 ? integer2 != 8 ? integer2 != 16 ? integer2 != 32 ? integer2 != 64 ? integer2 != 128 ? -1 : 70 : 60 : 50 : 45 : 40 : 30 : 20 : 10;
            String str = ovc.a;
            Locale locale = Locale.US;
            string = y40.h(i5, i6, "s263.", ".");
        } else if (Objects.equals(mediaFormat.getString("mime"), "video/dolby-vision") && mediaFormat.containsKey("profile")) {
            int j4 = ud.j(mediaFormat, "level", -1);
            if (j4 == -1) {
                int j5 = ud.j(mediaFormat, "width", -1);
                int j6 = ud.j(mediaFormat, "height", -1);
                float i7 = ud.i(mediaFormat);
                byte[] bArr3 = go2.a;
                int max = Math.max(j5, j6);
                nif.q(max <= 7680);
                float f = j5 * j6 * i7;
                j4 = max <= 1280 ? f <= 2.21184E7f ? 1 : 2 : (max > 1920 || f > 4.97664E7f) ? (max > 2560 || f > 6.2208E7f) ? max <= 3840 ? f <= 1.24416E8f ? 16 : f <= 1.990656E8f ? 32 : f <= 2.48832E8f ? 64 : f <= 3.981312E8f ? 128 : f <= 4.97664E8f ? 256 : 512 : max <= 7680 ? f <= 9.95328E8f ? 1024 : 2048 : -1 : 8 : 4;
            }
            int integer3 = mediaFormat.getInteger("profile");
            byte[] bArr4 = go2.a;
            if (integer3 == 1) {
                i = 0;
            } else if (integer3 == 2) {
                i = 1;
            } else if (integer3 == 4) {
                i = 2;
            } else if (integer3 == 8) {
                i = 3;
            } else if (integer3 == 16) {
                i = 4;
            } else if (integer3 == 32) {
                i = 5;
            } else if (integer3 == 64) {
                i = 6;
            } else if (integer3 == 128) {
                i = 7;
            } else if (integer3 == 256) {
                i = 8;
            } else if (integer3 == 512) {
                i = 9;
            } else {
                if (integer3 != 1024) {
                    nn6.k(le9.l(integer3, "Unknown Dolby Vision profile: "));
                    return null;
                }
                i = 10;
            }
            if (j4 == 1) {
                i2 = 1;
            } else if (j4 != 2) {
                switch (j4) {
                    case 4:
                        i2 = 3;
                        break;
                    case 8:
                        i2 = 4;
                        break;
                    case 16:
                        i2 = 5;
                        break;
                    case 32:
                        i2 = 6;
                        break;
                    case 64:
                        i2 = 7;
                        break;
                    case 128:
                        i2 = 8;
                        break;
                    case 256:
                        i2 = 9;
                        break;
                    case 512:
                        i2 = 10;
                        break;
                    case 1024:
                        i2 = 11;
                        break;
                    case 2048:
                        i2 = 12;
                        break;
                    case TLObject.FLAG_12 /* 4096 */:
                        i2 = 13;
                        break;
                    default:
                        nn6.k(le9.l(j4, "Unknown Dolby Vision level: "));
                        return null;
                }
            } else {
                i2 = 2;
            }
            if (i > 9) {
                Object[] objArr2 = {Integer.valueOf(i), Integer.valueOf(i2)};
                String str2 = ovc.a;
                string = String.format(Locale.US, "dvh1.%02d.%02d", objArr2);
            } else if (i > 8) {
                Object[] objArr3 = {Integer.valueOf(i), Integer.valueOf(i2)};
                String str3 = ovc.a;
                string = String.format(Locale.US, "dvav.%02d.%02d", objArr3);
            } else {
                Object[] objArr4 = {Integer.valueOf(i), Integer.valueOf(i2)};
                String str4 = ovc.a;
                string = String.format(Locale.US, "dvhe.%02d.%02d", objArr4);
            }
        } else {
            string = mediaFormat.getString("codecs-string");
        }
        dw4Var.k = string;
        float i8 = ud.i(mediaFormat);
        if (i8 <= 0.0f) {
            i8 = -1.0f;
        }
        dw4Var.a(i8);
        dw4Var.z = ud.j(mediaFormat, "width", -1);
        dw4Var.A = ud.j(mediaFormat, "height", -1);
        dw4Var.H = (mediaFormat.containsKey("sar-width") && mediaFormat.containsKey("sar-height")) ? mediaFormat.getInteger("sar-width") / mediaFormat.getInteger("sar-height") : 1.0f;
        dw4Var.t = ud.j(mediaFormat, "max-input-size", -1);
        int i9 = 0;
        dw4Var.F = ud.j(mediaFormat, "rotation-degrees", 0);
        if (Build.VERSION.SDK_INT >= 24) {
            int j7 = ud.j(mediaFormat, "color-standard", -1);
            int j8 = ud.j(mediaFormat, "color-range", -1);
            int j9 = ud.j(mediaFormat, "color-transfer", -1);
            ByteBuffer byteBuffer2 = mediaFormat.getByteBuffer("hdr-static-info");
            if (byteBuffer2 != null) {
                byte[] bArr5 = new byte[byteBuffer2.remaining()];
                byteBuffer2.get(bArr5);
                bArr = bArr5;
            } else {
                bArr = null;
            }
            if (j7 == 2 || j7 == 1 || j7 == 6) {
                i4 = -1;
            } else {
                i4 = -1;
                if (j7 != -1) {
                    j7 = -1;
                }
            }
            if (j8 != 2 && j8 != 1 && j8 != i4) {
                j8 = i4;
            }
            if (j9 != 1 && j9 != 3 && j9 != 2 && j9 != 6 && j9 != 7 && j9 != i4) {
                j9 = i4;
            }
            if (j7 != i4 || j8 != i4 || j9 != i4 || bArr != null) {
                rp2Var = new rp2(j7, j8, j9, bArr, -1, -1);
                dw4Var.K = rp2Var;
                dw4Var.O = ud.j(mediaFormat, "sample-rate", -1);
                j = ud.j(mediaFormat, "exo-pcm-encoding-int", -1);
                if (j == -1) {
                    j = ud.j(mediaFormat, "pcm-encoding", -1);
                }
                dw4Var.P = j;
                j2 = ud.j(mediaFormat, "channel-count", -1);
                j3 = ud.j(mediaFormat, "channel-mask", -1);
                if (j2 != -1 && j3 != -1 && Integer.bitCount(j3) != j2) {
                    j3 = -1;
                }
                dw4Var.M = j2;
                dw4Var.N = j3;
                sje.b(4, "initialCapacity");
                objArr = new Object[4];
                i3 = 0;
                while (true) {
                    byteBuffer = mediaFormat.getByteBuffer("csd-" + i9);
                    if (byteBuffer != null) {
                        dw4Var.v = uz5.o(i3, objArr);
                        if (mediaFormat.containsKey("track-id")) {
                            dw4Var.a = Integer.toString(mediaFormat.getInteger("track-id"));
                        }
                        ew4 ew4Var = new ew4(dw4Var);
                        dw4 a = ew4Var.a();
                        a.l = es7Var;
                        if (z && ew4Var.Q == -1 && Objects.equals(ew4Var.t, "audio/raw")) {
                            a.P = 2;
                        }
                        return new ew4(a);
                    }
                    byte[] bArr6 = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr6);
                    byteBuffer.rewind();
                    int i10 = i3 + 1;
                    int b = oz5.b(objArr.length, i10);
                    if (b > objArr.length) {
                        objArr = Arrays.copyOf(objArr, b);
                    }
                    objArr[i3] = bArr6;
                    i9++;
                    i3 = i10;
                }
            }
        }
        rp2Var = null;
        dw4Var.K = rp2Var;
        dw4Var.O = ud.j(mediaFormat, "sample-rate", -1);
        j = ud.j(mediaFormat, "exo-pcm-encoding-int", -1);
        if (j == -1) {
        }
        dw4Var.P = j;
        j2 = ud.j(mediaFormat, "channel-count", -1);
        j3 = ud.j(mediaFormat, "channel-mask", -1);
        if (j2 != -1) {
            j3 = -1;
        }
        dw4Var.M = j2;
        dw4Var.N = j3;
        sje.b(4, "initialCapacity");
        objArr = new Object[4];
        i3 = 0;
        while (true) {
            byteBuffer = mediaFormat.getByteBuffer("csd-" + i9);
            if (byteBuffer != null) {
            }
            objArr[i3] = bArr6;
            i9++;
            i3 = i10;
        }
    }

    public final td4 b(RuntimeException runtimeException) {
        boolean z = this.g;
        return td4.c(runtimeException, z ? 3002 : 4002, new w84(this.b.toString(), c(), this.h, z));
    }

    public final String c() {
        int i = Build.VERSION.SDK_INT;
        MediaCodec mediaCodec = this.d;
        return i >= 29 ? ud.f(mediaCodec) : mediaCodec.getName();
    }

    public final ByteBuffer d() {
        if (!g(true)) {
            return null;
        }
        long j = this.a.presentationTimeUs;
        nd3.a(this.g, this.h);
        return this.k;
    }

    public final boolean e() {
        return this.o && this.m == -1;
    }

    public final boolean f(xd3 xd3Var) {
        MediaCodec mediaCodec = this.d;
        if (this.n) {
            return false;
        }
        if (this.l < 0) {
            try {
                int dequeueInputBuffer = mediaCodec.dequeueInputBuffer(0L);
                this.l = dequeueInputBuffer;
                if (dequeueInputBuffer < 0) {
                    return false;
                }
                try {
                    xd3Var.c = mediaCodec.getInputBuffer(dequeueInputBuffer);
                    xd3Var.clear();
                } catch (RuntimeException e) {
                    v0e.c("DefaultCodec", "MediaCodec error", e);
                    throw b(e);
                }
            } catch (RuntimeException e2) {
                v0e.c("DefaultCodec", "MediaCodec error", e2);
                throw b(e2);
            }
        }
        xd3Var.c.getClass();
        return true;
    }

    public final boolean g(boolean z) {
        MediaCodec mediaCodec = this.d;
        MediaCodec.BufferInfo bufferInfo = this.a;
        if (this.m < 0) {
            if (!this.o) {
                try {
                    int dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
                    this.m = dequeueOutputBuffer;
                    boolean z2 = this.h;
                    boolean z3 = this.g;
                    if (dequeueOutputBuffer >= 0) {
                        int i = bufferInfo.flags;
                        if ((i & 4) != 0) {
                            this.o = true;
                            nd3.a(z3, z2);
                            if (bufferInfo.size == 0) {
                                j();
                                return false;
                            }
                            i = bufferInfo.flags & (-5);
                            bufferInfo.flags = i;
                        }
                        if ((i & 2) != 0) {
                            j();
                            return false;
                        }
                        if (z) {
                            try {
                                ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(this.m);
                                outputBuffer.getClass();
                                this.k = outputBuffer;
                                outputBuffer.position(bufferInfo.offset);
                                this.k.limit(bufferInfo.offset + bufferInfo.size);
                                return true;
                            } catch (RuntimeException e) {
                                v0e.c("DefaultCodec", "MediaCodec error", e);
                                throw b(e);
                            }
                        }
                    } else if (dequeueOutputBuffer == -2) {
                        MediaFormat outputFormat = mediaCodec.getOutputFormat();
                        ew4 ew4Var = this.c;
                        this.j = a(outputFormat, z3, ew4Var.m);
                        if (z3) {
                            if (Objects.equals(ew4Var.t, "audio/raw")) {
                                dw4 a = this.j.a();
                                a.M = ew4Var.N;
                                a.P = ew4Var.Q;
                                this.j = new ew4(a);
                            }
                        } else if (z2) {
                            this.i.set(true);
                        } else if (Objects.equals(c(), "c2.android.aac.encoder")) {
                            dw4 a2 = this.j.a();
                            a2.Q = 1600;
                            this.j = new ew4(a2);
                        }
                        long j = bufferInfo.presentationTimeUs;
                        nd3.a(z3, z2);
                    }
                } catch (RuntimeException e2) {
                    v0e.c("DefaultCodec", "MediaCodec error", e2);
                    throw b(e2);
                }
            }
            return false;
        }
        return true;
    }

    public final void h(xd3 xd3Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        long j;
        boolean z = true;
        nif.p("Input buffer can not be queued after the input stream has ended.", !this.n);
        ByteBuffer byteBuffer = xd3Var.c;
        if (byteBuffer == null || !byteBuffer.hasRemaining()) {
            i = 0;
            i2 = 0;
        } else {
            i = xd3Var.c.position();
            i2 = xd3Var.c.remaining();
        }
        long j2 = xd3Var.e;
        boolean isEndOfStream = xd3Var.isEndOfStream();
        boolean z2 = this.h;
        boolean z3 = this.g;
        if (isEndOfStream) {
            this.n = true;
            nd3.a(z3, z2);
            if (z3) {
                ByteBuffer byteBuffer2 = xd3Var.c;
                if (byteBuffer2 != null && byteBuffer2.hasRemaining()) {
                    z = false;
                }
                nif.q(z);
                j2 = 0;
                i3 = 0;
                i5 = 0;
            } else {
                i3 = i;
                i5 = i2;
            }
            j = j2;
            i4 = 4;
        } else {
            i3 = i;
            i4 = 0;
            i5 = i2;
            j = j2;
        }
        try {
            this.d.queueInputBuffer(this.l, i3, i5, j, i4);
            nd3.a(z3, z2);
            this.l = -1;
            xd3Var.c = null;
        } catch (RuntimeException e) {
            v0e.c("DefaultCodec", "MediaCodec error", e);
            throw b(e);
        }
    }

    public final void i() {
        this.k = null;
        Surface surface = this.e;
        if (surface != null) {
            surface.release();
        }
        this.d.release();
    }

    public final void j() {
        MediaCodec.BufferInfo bufferInfo = this.a;
        bufferInfo.getClass();
        k(bufferInfo.presentationTimeUs, false);
    }

    public final void k(long j, boolean z) {
        this.k = null;
        try {
            MediaCodec mediaCodec = this.d;
            int i = this.m;
            if (z) {
                mediaCodec.releaseOutputBuffer(i, j * 1000);
                nd3.a(this.g, this.h);
            } else {
                mediaCodec.releaseOutputBuffer(i, false);
            }
            this.m = -1;
        } catch (RuntimeException e) {
            v0e.c("DefaultCodec", "MediaCodec error", e);
            throw b(e);
        }
    }
}
