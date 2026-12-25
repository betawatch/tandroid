// default package

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class wz6 extends c07 implements tz6 {
    public final Context d1;
    public final la7 e1;
    public final r60 f1;
    public final pv6 g1;
    public final AtomicBoolean h1;
    public int i1;
    public boolean j1;
    public boolean k1;
    public gx4 l1;
    public gx4 m1;
    public long n1;
    public boolean o1;
    public boolean p1;
    public boolean q1;
    public boolean r1;
    public int s1;
    public boolean t1;
    public long u1;
    public long v1;
    public boolean w1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wz6(Context context, uz6 uz6Var, Handler handler, sd4 sd4Var, r60 r60Var) {
        super(context.getApplicationContext(), 1, uz6Var);
        pv6 pv6Var = Build.VERSION.SDK_INT >= 35 ? new pv6() : null;
        this.d1 = context.getApplicationContext();
        this.f1 = r60Var;
        this.g1 = pv6Var;
        this.s1 = -1000;
        this.e1 = new la7(handler, sd4Var);
        this.h1 = new AtomicBoolean();
        this.u1 = -9223372036854775807L;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
    }

    public static zp9 L0(gx4 gx4Var, boolean z, r60 r60Var) {
        if (gx4Var.t == null) {
            zv4 zv4Var = x06.b;
            return zp9.e;
        }
        if (((uf3) r60Var).j(gx4Var) != 0) {
            List e = i07.e("audio/raw", false, false);
            zz6 zz6Var = e.isEmpty() ? null : (zz6) e.get(0);
            if (zz6Var != null) {
                return x06.u(zz6Var);
            }
        }
        return i07.g(gx4Var, z, false);
    }

    @Override // c07
    public final boolean E0(gx4 gx4Var) {
        gr9 gr9Var = this.d;
        gr9Var.getClass();
        if (gr9Var.a != 0) {
            int J0 = J0(gx4Var);
            if ((J0 & 512) != 0) {
                gr9 gr9Var2 = this.d;
                gr9Var2.getClass();
                if (gr9Var2.a == 2 || (J0 & 1024) != 0 || (gx4Var.R == 0 && gx4Var.S == 0)) {
                    return true;
                }
            }
        }
        return ((uf3) this.f1).j(gx4Var) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if ((r4.isEmpty() ? null : (zz6) r4.get(0)) != null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    @Override // c07
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int F0(gx4 gx4Var) {
        int i;
        boolean z;
        boolean z2 = true;
        int b = hd9.b(1, 0, 0, 0);
        if (!lt7.i(gx4Var.t)) {
            return hd9.b(0, 0, 0, 0);
        }
        int i2 = gx4Var.X;
        boolean z3 = i2 != 0;
        boolean z4 = i2 == 0 || i2 == 2;
        int i3 = 8;
        r60 r60Var = this.f1;
        if (z4) {
            if (z3) {
                List e = i07.e("audio/raw", false, false);
            }
            i = J0(gx4Var);
            if (((uf3) r60Var).j(gx4Var) != 0) {
                return hd9.b(4, 8, 32, i);
            }
            if ("audio/raw".equals(gx4Var.t) || ((uf3) r60Var).j(gx4Var) != 0) {
                if (((uf3) r60Var).j(swc.I(2, gx4Var.N, gx4Var.P)) != 0) {
                    zp9 L0 = L0(gx4Var, false, r60Var);
                    if (!L0.isEmpty()) {
                        if (!z4) {
                            return hd9.b(2, 0, 0, 0);
                        }
                        zz6 zz6Var = (zz6) L0.get(0);
                        Context context = this.d1;
                        boolean e2 = zz6Var.e(context, gx4Var);
                        if (!e2) {
                            for (int i4 = 1; i4 < L0.d; i4++) {
                                zz6 zz6Var2 = (zz6) L0.get(i4);
                                if (zz6Var2.e(context, gx4Var)) {
                                    z = false;
                                    zz6Var = zz6Var2;
                                    break;
                                }
                            }
                        }
                        z = true;
                        z2 = e2;
                        int i5 = z2 ? 4 : 3;
                        if (z2 && zz6Var.f(gx4Var)) {
                            i3 = 16;
                        }
                        return i5 | i3 | 32 | (zz6Var.g ? 64 : 0) | (z ? 128 : 0) | i;
                    }
                }
            }
            return b;
        }
        i = 0;
        if ("audio/raw".equals(gx4Var.t)) {
        }
        if (((uf3) r60Var).j(swc.I(2, gx4Var.N, gx4Var.P)) != 0) {
        }
        return b;
    }

    public final int J0(gx4 gx4Var) {
        d30 a;
        uf3 uf3Var = (uf3) this.f1;
        if (uf3Var.a0) {
            a = d30.d;
        } else {
            h30 b = ((g70) uf3Var.r).b(uf3Var.i(gx4Var));
            c30 c30Var = new c30();
            c30Var.a = b.a;
            c30Var.b = b.b;
            c30Var.c = b.c;
            a = c30Var.a();
        }
        if (!a.a) {
            return 0;
        }
        int i = a.b ? 1536 : 512;
        return a.c ? i | 2048 : i;
    }

    public final int K0(zz6 zz6Var, gx4 gx4Var) {
        if ("OMX.google.raw.decoder".equals(zz6Var.a) && Build.VERSION.SDK_INT == 23 && !swc.T(this.d1)) {
            return -1;
        }
        return gx4Var.u;
    }

    @Override // c07
    public df3 M(zz6 zz6Var, gx4 gx4Var, gx4 gx4Var2, boolean z) {
        df3 b = zz6Var.b(gx4Var, gx4Var2);
        int i = b.e;
        if (this.a0 == null && E0(gx4Var2)) {
            i |= 32768;
        }
        if (K0(zz6Var, gx4Var2) > this.i1) {
            i |= 64;
        }
        int i2 = i;
        return new df3(zz6Var.a, gx4Var, gx4Var2, i2 != 0 ? (byte) 0 : b.d, i2);
    }

    public final void M0() {
        l();
        long h = ((uf3) this.f1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.o1) {
                h = Math.max(this.n1, h);
            }
            this.n1 = h;
            this.o1 = false;
        }
    }

    @Override // c07
    public final ArrayList W(gx4 gx4Var, boolean z) {
        zp9 L0 = L0(gx4Var, z, this.f1);
        HashMap hashMap = i07.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new g21(new d07(this.d1, gx4Var, (byte) 0), (byte) 7));
        return arrayList;
    }

    @Override // c07
    public final long X(long j, long j2, boolean z) {
        uf3 uf3Var = (uf3) this.f1;
        boolean z2 = uf3Var.n() && this.u1 != -9223372036854775807L;
        if (this.t1) {
            long g = uf3Var.g();
            if (this.r1 && z2 && g != -9223372036854775807L) {
                return Math.max(10000L, (long) ((Math.min(g, this.u1 - j) / (j() != null ? j().a : 1.0f)) / 2.0f));
            }
        } else if (z2 || this.N0) {
            return 1000000L;
        }
        return 10000L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d8, code lost:
    
        if ("AXON 7 mini".equals(r7) == false) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x014d  */
    @Override // c07
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fr Z(zz6 zz6Var, gx4 gx4Var, MediaCrypto mediaCrypto, float f) {
        boolean z;
        String str;
        int i;
        gx4[] gx4VarArr = this.s;
        gx4VarArr.getClass();
        int K0 = K0(zz6Var, gx4Var);
        String str2 = zz6Var.a;
        int i2 = 0;
        if (gx4VarArr.length != 1) {
            for (gx4 gx4Var2 : gx4VarArr) {
                if (zz6Var.b(gx4Var, gx4Var2).d != 0) {
                    K0 = Math.max(K0, K0(zz6Var, gx4Var2));
                }
            }
        }
        this.i1 = K0;
        HashSet hashSet = e67.a;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 24 && "OMX.SEC.aac.dec".equals(str2) && "samsung".equals(Build.MANUFACTURER)) {
            String str3 = Build.DEVICE;
            if (str3.startsWith("zeroflte") || str3.startsWith("herolte") || str3.startsWith("heroqlte")) {
                z = true;
                this.j1 = z;
                this.k1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
                String str4 = zz6Var.c;
                int i4 = this.i1;
                MediaFormat mediaFormat = new MediaFormat();
                mediaFormat.setString("mime", str4);
                int i5 = gx4Var.N;
                str = gx4Var.t;
                mediaFormat.setInteger("channel-count", i5);
                int i6 = gx4Var.P;
                mediaFormat.setInteger("sample-rate", i6);
                ue.B(mediaFormat, gx4Var.w);
                ue.s(mediaFormat, "max-input-size", i4);
                mediaFormat.setInteger("priority", 0);
                if (f != -1.0f) {
                    if (i3 == 23) {
                        String str5 = Build.MODEL;
                        if (!"ZTE B2017G".equals(str5)) {
                        }
                    }
                    mediaFormat.setFloat("operating-rate", f);
                }
                if ("audio/ac4".equals(str)) {
                    Pair c = gp2.c(gx4Var);
                    if (c != null) {
                        ue.s(mediaFormat, "profile", ((Integer) c.first).intValue());
                        ue.s(mediaFormat, "level", ((Integer) c.second).intValue());
                    }
                    if (i3 <= 28) {
                        mediaFormat.setInteger("ac4-is-sync", 1);
                    }
                }
                r60 r60Var = this.f1;
                if (i3 >= 24) {
                    if (((uf3) r60Var).j(swc.I(4, gx4Var.N, i6)) == 2) {
                        mediaFormat.setInteger("pcm-encoding", 4);
                    }
                }
                if (i3 >= 32) {
                    mediaFormat.setInteger("max-output-channel-count", 99);
                }
                if (i3 >= 35) {
                    mediaFormat.setInteger("importance", Math.max(0, -this.s1));
                }
                if (Objects.equals(str, "audio/iamf")) {
                    l30 l30Var = ((uf3) r60Var).r;
                    h20 h20Var = l30Var instanceof g70 ? ((g70) l30Var).g : null;
                    int i7 = 12;
                    if (h20Var == null) {
                        b2e.g("MediaCodecAudioRenderer", "AudioCapabilities from the AudioSink are null, using default stereo output layout.");
                        mediaFormat.setInteger("channel-mask", 12);
                        mediaFormat.setInteger("max-output-channel-count", 2);
                    } else {
                        j16 j16Var = ux5.a;
                        x06 x06Var = h20Var.d;
                        int size = x06Var.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 >= size) {
                                i = 0;
                                break;
                            }
                            Object obj = x06Var.get(i8);
                            i8++;
                            Integer num = (Integer) obj;
                            i = num.intValue();
                            if (ux5.a.contains(num)) {
                                break;
                            }
                        }
                        if (i != 0) {
                            i7 = i;
                        } else {
                            x06 x06Var2 = h20Var.c;
                            int size2 = x06Var2.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 >= size2) {
                                    break;
                                }
                                Object obj2 = x06Var2.get(i9);
                                i9++;
                                Integer num2 = (Integer) obj2;
                                int intValue = num2.intValue();
                                if (ux5.a.contains(num2)) {
                                    i2 = intValue;
                                    break;
                                }
                            }
                            if (i2 != 0) {
                                i7 = i2;
                            }
                        }
                        int bitCount = Integer.bitCount(i7);
                        mediaFormat.setInteger("channel-mask", i7);
                        mediaFormat.setInteger("max-output-channel-count", bitCount);
                    }
                }
                K(mediaFormat);
                this.m1 = ("audio/raw".equals(zz6Var.b) || "audio/raw".equals(str)) ? null : gx4Var;
                return new fr(zz6Var, mediaFormat, gx4Var, null, mediaCrypto, this.g1);
            }
        }
        z = false;
        this.j1 = z;
        this.k1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
        String str42 = zz6Var.c;
        int i42 = this.i1;
        MediaFormat mediaFormat2 = new MediaFormat();
        mediaFormat2.setString("mime", str42);
        int i52 = gx4Var.N;
        str = gx4Var.t;
        mediaFormat2.setInteger("channel-count", i52);
        int i62 = gx4Var.P;
        mediaFormat2.setInteger("sample-rate", i62);
        ue.B(mediaFormat2, gx4Var.w);
        ue.s(mediaFormat2, "max-input-size", i42);
        mediaFormat2.setInteger("priority", 0);
        if (f != -1.0f) {
        }
        if ("audio/ac4".equals(str)) {
        }
        r60 r60Var2 = this.f1;
        if (i3 >= 24) {
        }
        if (i3 >= 32) {
        }
        if (i3 >= 35) {
        }
        if (Objects.equals(str, "audio/iamf")) {
        }
        K(mediaFormat2);
        this.m1 = ("audio/raw".equals(zz6Var.b) || "audio/raw".equals(str)) ? null : gx4Var;
        return new fr(zz6Var, mediaFormat2, gx4Var, null, mediaCrypto, this.g1);
    }

    @Override // c07
    public final void a0(ze3 ze3Var) {
        gx4 gx4Var;
        cm2 cm2Var;
        if (Build.VERSION.SDK_INT < 29 || (gx4Var = ze3Var.a) == null || !Objects.equals(gx4Var.t, "audio/opus") || !this.A0) {
            return;
        }
        ByteBuffer byteBuffer = ze3Var.f;
        byteBuffer.getClass();
        gx4 gx4Var2 = ze3Var.a;
        gx4Var2.getClass();
        int i = gx4Var2.R;
        if (byteBuffer.remaining() == 8) {
            int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
            uf3 uf3Var = (uf3) this.f1;
            e70 e70Var = uf3Var.t;
            if (e70Var == null || !e70Var.c() || (cm2Var = uf3Var.p) == null || !((k30) cm2Var.e).k) {
                return;
            }
            uf3Var.t.d(i, i2);
        }
    }

    @Override // tz6
    public final void b(ov8 ov8Var) {
        ((uf3) this.f1).C(ov8Var);
    }

    @Override // c07, qj0, mw8
    public final void d(int i, Object obj) {
        pv6 pv6Var;
        r60 r60Var = this.f1;
        if (i == 2) {
            obj.getClass();
            float floatValue = ((Float) obj).floatValue();
            uf3 uf3Var = (uf3) r60Var;
            if (uf3Var.K != floatValue) {
                uf3Var.K = floatValue;
                if (uf3Var.p()) {
                    uf3Var.t.a.setVolume(uf3Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            e20 e20Var = (e20) obj;
            e20Var.getClass();
            uf3 uf3Var2 = (uf3) r60Var;
            if (uf3Var2.u.equals(e20Var)) {
                return;
            }
            uf3Var2.u = e20Var;
            if (uf3Var2.Y) {
                return;
            }
            uf3Var2.v();
            return;
        }
        if (i == 6) {
            pd0 pd0Var = (pd0) obj;
            pd0Var.getClass();
            ((uf3) r60Var).A(pd0Var);
            return;
        }
        if (i == 12) {
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
            uf3 uf3Var3 = (uf3) r60Var;
            uf3Var3.W = audioDeviceInfo;
            e70 e70Var = uf3Var3.t;
            if (e70Var != null) {
                e70Var.a.setPreferredDevice(audioDeviceInfo);
                return;
            }
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.s1 = ((Integer) obj).intValue();
            vz6 vz6Var = this.f0;
            if (vz6Var == null || Build.VERSION.SDK_INT < 35) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.s1));
            vz6Var.setParameters(bundle);
            return;
        }
        if (i == 9) {
            obj.getClass();
            uf3 uf3Var4 = (uf3) r60Var;
            uf3Var4.y = ((Boolean) obj).booleanValue();
            tf3 tf3Var = new tf3(uf3Var4.E() ? ov8.d : uf3Var4.x, -9223372036854775807L, -9223372036854775807L);
            if (uf3Var4.p()) {
                uf3Var4.v = tf3Var;
                return;
            } else {
                uf3Var4.w = tf3Var;
                return;
            }
        }
        if (i == 10) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            ((uf3) r60Var).z(intValue);
            if (Build.VERSION.SDK_INT < 35 || (pv6Var = this.g1) == null) {
                return;
            }
            pv6Var.d(intValue);
            return;
        }
        if (i != 19) {
            if (i != 20) {
                super.d(i, obj);
                return;
            } else {
                obj.getClass();
                ((uf3) r60Var).y((l30) obj);
                return;
            }
        }
        obj.getClass();
        int intValue2 = ((Integer) obj).intValue();
        uf3 uf3Var5 = (uf3) r60Var;
        if (intValue2 == 0 || intValue2 == -1) {
            intValue2 = -1;
        }
        if (uf3Var5.X != intValue2) {
            uf3Var5.X = intValue2;
            uf3Var5.v();
        }
    }

    @Override // c07
    public final void g0(Exception exc) {
        b2e.e("MediaCodecAudioRenderer", "Audio codec error", exc);
        la7 la7Var = this.e1;
        Handler handler = (Handler) la7Var.b;
        if (handler != null) {
            handler.post(new c60(la7Var, exc, (byte) 0));
        }
    }

    @Override // c07
    public final void h0(long j, long j2, String str) {
        la7 la7Var = this.e1;
        Handler handler = (Handler) la7Var.b;
        if (handler != null) {
            handler.post(new g60((Object) la7Var, (Object) str, j, j2, (byte) 0));
        }
    }

    @Override // qj0
    public final String i() {
        return "MediaCodecAudioRenderer";
    }

    @Override // c07
    public final void i0(ep2 ep2Var) {
        la7 la7Var = this.e1;
        Handler handler = (Handler) la7Var.b;
        if (handler != null) {
            handler.post(new a30(la7Var, ep2Var, (byte) 4));
        }
    }

    @Override // tz6
    public final ov8 j() {
        return ((uf3) this.f1).x;
    }

    @Override // c07
    public final void j0(String str) {
        la7 la7Var = this.e1;
        Handler handler = (Handler) la7Var.b;
        if (handler != null) {
            handler.post(new a30(la7Var, str, (byte) 3));
        }
    }

    @Override // c07
    public final df3 k0(yi4 yi4Var) {
        gx4 gx4Var = (gx4) yi4Var.c;
        gx4Var.getClass();
        this.l1 = gx4Var;
        df3 k0 = super.k0(yi4Var);
        la7 la7Var = this.e1;
        Handler handler = (Handler) la7Var.b;
        if (handler != null) {
            handler.post(new z47(la7Var, gx4Var, k0, (byte) 12));
        }
        return k0;
    }

    @Override // qj0
    public final boolean l() {
        if (!this.N0) {
            return false;
        }
        uf3 uf3Var = (uf3) this.f1;
        if (uf3Var.p()) {
            return uf3Var.O && !uf3Var.n();
        }
        return true;
    }

    @Override // c07
    public final void l0(gx4 gx4Var, MediaFormat mediaFormat) {
        int integer;
        gx4 gx4Var2 = this.m1;
        u06 u06Var = null;
        if (gx4Var2 != null) {
            gx4Var = gx4Var2;
        } else if (this.f0 != null) {
            mediaFormat.getClass();
            String str = gx4Var.t;
            int i = gx4Var.N;
            int H = "audio/raw".equals(str) ? gx4Var.Q : (Build.VERSION.SDK_INT < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey("v-bits-per-sample") ? swc.H(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2 : mediaFormat.getInteger("pcm-encoding");
            int integer2 = mediaFormat.getInteger("channel-count");
            int i2 = gx4Var.O;
            if (i2 == -1 || i != integer2) {
                i2 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i2 = integer;
            }
            fx4 fx4Var = new fx4();
            fx4Var.s = lt7.n("audio/raw");
            fx4Var.P = H;
            fx4Var.Q = gx4Var.R;
            fx4Var.R = gx4Var.S;
            fx4Var.l = gx4Var.m;
            fx4Var.a = gx4Var.a;
            fx4Var.b = gx4Var.b;
            fx4Var.c = x06.q(gx4Var.c);
            fx4Var.d = gx4Var.d;
            fx4Var.e = gx4Var.e;
            fx4Var.f = gx4Var.f;
            fx4Var.M = integer2;
            fx4Var.N = i2;
            fx4Var.O = mediaFormat.getInteger("sample-rate");
            gx4Var = new gx4(fx4Var);
            boolean z = this.j1;
            int i3 = gx4Var.N;
            if (z && i3 == 6 && i < 6) {
                tjf.c(i, "Invalid initialCapacity: %s", i >= 0);
                int[] iArr = new int[i];
                int i4 = 0;
                int i5 = 0;
                while (i4 < i) {
                    int i6 = i5 + 1;
                    if (i6 > iArr.length) {
                        int length = iArr.length;
                        if (i6 < 0) {
                            rs7.h("cannot store more than MAX_VALUE elements");
                            return;
                        }
                        int i7 = length + (length >> 1) + 1;
                        if (i7 < i6) {
                            i7 = Integer.highestOneBit(i5) << 1;
                        }
                        if (i7 < 0) {
                            i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        }
                        iArr = Arrays.copyOf(iArr, i7);
                    }
                    int[] iArr2 = iArr;
                    iArr[i5] = i4;
                    i4++;
                    i5 = i6;
                    iArr = iArr2;
                }
                u06Var = i5 == 0 ? u06.c : new u06(iArr, i5);
            } else if (this.k1) {
                if (i3 == 3) {
                    u06Var = oad.a;
                } else if (i3 == 5) {
                    u06Var = oad.b;
                } else if (i3 == 6) {
                    u06Var = oad.c;
                } else if (i3 == 7) {
                    u06Var = oad.d;
                } else if (i3 != 8) {
                    u06 u06Var2 = oad.a;
                } else {
                    u06Var = oad.e;
                }
            }
        }
        try {
            int i8 = Build.VERSION.SDK_INT;
            r60 r60Var = this.f1;
            if (i8 >= 29) {
                if (this.A0) {
                    gr9 gr9Var = this.d;
                    gr9Var.getClass();
                    if (gr9Var.a != 0) {
                        gr9 gr9Var2 = this.d;
                        gr9Var2.getClass();
                        byte b = gr9Var2.a;
                        uf3 uf3Var = (uf3) r60Var;
                        tjf.q(i8 >= 29);
                        uf3Var.i = b;
                    }
                }
                uf3 uf3Var2 = (uf3) r60Var;
                tjf.q(i8 >= 29);
                uf3Var2.i = (byte) 0;
            }
            qqa qqaVar = new qqa(gx4Var);
            qqaVar.c = u06Var;
            qqaVar.d = this.J;
            qqaVar.e = this.K;
            ((uf3) r60Var).c(qqaVar.i());
            G0(this.g0);
        } catch (m60 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override // qj0
    public final boolean m() {
        if (((uf3) this.f1).n()) {
            this.v1 = -9223372036854775807L;
            this.w1 = true;
            return true;
        }
        if (!this.w1 || !this.t1 || !n() || k()) {
            return false;
        }
        this.h.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.v1;
        if (j != -9223372036854775807L) {
            return elapsedRealtime - j < 100;
        }
        this.v1 = elapsedRealtime;
        return true;
    }

    @Override // c07
    public final void m0(long j) {
        ((uf3) this.f1).J = j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        r0.l(r3.R0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        throw r1;
     */
    @Override // c07, qj0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o() {
        la7 la7Var = this.e1;
        this.p1 = true;
        this.l1 = null;
        this.u1 = -9223372036854775807L;
        this.r1 = false;
        try {
            ((uf3) this.f1).f();
        } finally {
            super.o();
        }
    }

    @Override // c07
    public final void o0() {
        ((uf3) this.f1).G = true;
    }

    @Override // tz6
    public final long p() {
        if (this.n == 2) {
            M0();
        }
        return this.n1;
    }

    @Override // qj0
    public final void q(boolean z, boolean z2) {
        we3 we3Var = new we3();
        this.R0 = we3Var;
        la7 la7Var = this.e1;
        Handler handler = (Handler) la7Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new d60(la7Var, we3Var, b));
        }
        gr9 gr9Var = this.d;
        gr9Var.getClass();
        boolean z3 = gr9Var.b;
        r60 r60Var = this.f1;
        if (z3) {
            uf3 uf3Var = (uf3) r60Var;
            tjf.q(uf3Var.S);
            if (!uf3Var.Y) {
                uf3Var.Y = true;
                uf3Var.v();
            }
        } else {
            uf3 uf3Var2 = (uf3) r60Var;
            if (uf3Var2.Y) {
                uf3Var2.Y = false;
                uf3Var2.v();
            }
        }
        jw8 jw8Var = this.f;
        jw8Var.getClass();
        uf3 uf3Var3 = (uf3) r60Var;
        uf3Var3.m = jw8Var;
        yzb yzbVar = this.h;
        yzbVar.getClass();
        ((g70) uf3Var3.r).f = yzbVar;
        uf3Var3.n = new jo4(this, (byte) 17);
    }

    @Override // c07, qj0
    public final void r(long j, boolean z, boolean z2) {
        super.r(j, z, z2);
        ((uf3) this.f1).f();
        this.n1 = j;
        this.u1 = -9223372036854775807L;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
        this.q1 = false;
        this.r1 = false;
        this.o1 = true;
    }

    @Override // c07
    public final boolean r0(long j, long j2, vz6 vz6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, gx4 gx4Var) {
        wz6 wz6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.u1 = -9223372036854775807L;
        if (this.m1 != null && (i2 & 2) != 0) {
            vz6Var.getClass();
            vz6Var.f(i);
            return true;
        }
        if (z) {
            if (vz6Var != null) {
                vz6Var.f(i);
            }
            this.R0.f += i3;
            ((uf3) this.f1).G = true;
            return true;
        }
        try {
            try {
                wz6Var = this;
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception e2) {
                wfa.q(e2);
                return false;
            }
        } catch (n60 e3) {
            e = e3;
            wz6Var = this;
        } catch (q60 e4) {
            e = e4;
            wz6Var = this;
        }
        try {
            bh bhVar = new bh(wz6Var, byteBuffer, j3, i3);
            if (vz6Var != null) {
                vz6Var.l(bhVar);
            } else {
                bhVar.run();
            }
            if (!wz6Var.h1.get()) {
                wz6Var.u1 = j3;
                return false;
            }
            if (vz6Var != null) {
                vz6Var.f(i);
            }
            wz6Var.R0.e += i3;
            return true;
        } catch (n60 e5) {
            e = e5;
            n60 n60Var = e;
            gx4 gx4Var2 = wz6Var.l1;
            if (wz6Var.A0) {
                gr9 gr9Var = wz6Var.d;
                gr9Var.getClass();
                if (gr9Var.a != 0) {
                    i5 = 5004;
                    throw wz6Var.e(n60Var, gx4Var2, n60Var.a, i5);
                }
            }
            i5 = 5001;
            throw wz6Var.e(n60Var, gx4Var2, n60Var.a, i5);
        } catch (q60 e6) {
            e = e6;
            q60 q60Var = e;
            if (wz6Var.A0) {
                gr9 gr9Var2 = wz6Var.d;
                gr9Var2.getClass();
                if (gr9Var2.a != 0) {
                    i4 = 5003;
                    throw wz6Var.e(q60Var, gx4Var, q60Var.b, i4);
                }
            }
            i4 = 5002;
            throw wz6Var.e(q60Var, gx4Var, q60Var.b, i4);
        }
    }

    @Override // tz6
    public final boolean s() {
        boolean z = this.q1;
        this.q1 = false;
        return z;
    }

    @Override // qj0
    public final void t() {
        pv6 pv6Var;
        ((g70) ((uf3) this.f1).r).d();
        if (Build.VERSION.SDK_INT < 35 || (pv6Var = this.g1) == null) {
            return;
        }
        pv6Var.b();
    }

    @Override // c07
    public final void u0() {
        try {
            ((uf3) this.f1).t();
            long j = this.S0.h;
            if (j != -9223372036854775807L) {
                this.u1 = j;
            }
        } catch (q60 e) {
            throw e(e, e.c, e.b, this.A0 ? 5003 : 5002);
        }
    }

    @Override // qj0
    public final void v() {
        r60 r60Var = this.f1;
        this.q1 = false;
        this.r1 = false;
        this.u1 = -9223372036854775807L;
        try {
            try {
                this.A0 = false;
                v0();
                t0();
            } finally {
                yw2.D(this.a0, null);
                this.a0 = null;
            }
        } finally {
            if (this.p1) {
                this.p1 = false;
                ((uf3) r60Var).w();
            }
        }
    }

    @Override // qj0
    public final void w() {
        ((uf3) this.f1).r();
        this.t1 = true;
    }

    @Override // qj0
    public final void x() {
        M0();
        this.t1 = false;
        ((uf3) this.f1).q();
        this.r1 = false;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
    }

    @Override // qj0
    public final tz6 h() {
        return this;
    }
}
