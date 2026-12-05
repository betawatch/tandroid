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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class vq6 extends br6 implements sq6 {
    public final Context a1;
    public final aj2 b1;
    public final v40 c1;
    public final rm6 d1;
    public final AtomicBoolean e1;
    public int f1;
    public boolean g1;
    public boolean h1;
    public mr4 i1;
    public mr4 j1;
    public long k1;
    public boolean l1;
    public boolean m1;
    public boolean n1;
    public boolean o1;
    public int p1;
    public boolean q1;
    public long r1;
    public long s1;
    public boolean t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vq6(Context context, tq6 tq6Var, Handler handler, o84 o84Var, v40 v40Var) {
        super(context.getApplicationContext(), 1, tq6Var);
        rm6 rm6Var = Build.VERSION.SDK_INT >= 35 ? new rm6() : null;
        this.a1 = context.getApplicationContext();
        this.c1 = v40Var;
        this.d1 = rm6Var;
        this.p1 = -1000;
        this.b1 = new aj2(handler, o84Var);
        this.e1 = new AtomicBoolean();
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    public static yf9 L0(mr4 mr4Var, boolean z, v40 v40Var) {
        if (mr4Var.t == null) {
            ps5 ps5Var = rs5.b;
            return yf9.e;
        }
        if (((ic3) v40Var).j(mr4Var) != 0) {
            List e = hr6.e("audio/raw", false, false);
            yq6 yq6Var = e.isEmpty() ? null : (yq6) e.get(0);
            if (yq6Var != null) {
                return rs5.u(yq6Var);
            }
        }
        return hr6.g(mr4Var, z, false);
    }

    @Override // br6
    public final boolean E0(mr4 mr4Var) {
        fh9 fh9Var = this.d;
        fh9Var.getClass();
        if (fh9Var.a != 0) {
            int J0 = J0(mr4Var);
            if ((J0 & 512) != 0) {
                fh9 fh9Var2 = this.d;
                fh9Var2.getClass();
                if (fh9Var2.a == 2 || (J0 & 1024) != 0 || (mr4Var.R == 0 && mr4Var.S == 0)) {
                    return true;
                }
            }
        }
        return ((ic3) this.c1).j(mr4Var) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if ((r4.isEmpty() ? null : (yq6) r4.get(0)) != null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    @Override // br6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int F0(mr4 mr4Var) {
        int i;
        boolean z;
        boolean z2 = true;
        int a = wx6.a(1, 0, 0, 0);
        if (!uk7.i(mr4Var.t)) {
            return wx6.a(0, 0, 0, 0);
        }
        int i2 = mr4Var.X;
        boolean z3 = i2 != 0;
        boolean z4 = i2 == 0 || i2 == 2;
        int i3 = 8;
        v40 v40Var = this.c1;
        if (z4) {
            if (z3) {
                List e = hr6.e("audio/raw", false, false);
            }
            i = J0(mr4Var);
            if (((ic3) v40Var).j(mr4Var) != 0) {
                return wx6.a(4, 8, 32, i);
            }
            if ("audio/raw".equals(mr4Var.t) || ((ic3) v40Var).j(mr4Var) != 0) {
                if (((ic3) v40Var).j(wjc.G(2, mr4Var.N, mr4Var.P)) != 0) {
                    yf9 L0 = L0(mr4Var, false, v40Var);
                    if (!L0.isEmpty()) {
                        if (!z4) {
                            return wx6.a(2, 0, 0, 0);
                        }
                        yq6 yq6Var = (yq6) L0.get(0);
                        Context context = this.a1;
                        boolean e2 = yq6Var.e(context, mr4Var);
                        if (!e2) {
                            for (int i4 = 1; i4 < L0.d; i4++) {
                                yq6 yq6Var2 = (yq6) L0.get(i4);
                                if (yq6Var2.e(context, mr4Var)) {
                                    z = false;
                                    yq6Var = yq6Var2;
                                    break;
                                }
                            }
                        }
                        z = true;
                        z2 = e2;
                        int i5 = z2 ? 4 : 3;
                        if (z2 && yq6Var.f(mr4Var)) {
                            i3 = 16;
                        }
                        return i5 | i3 | 32 | (yq6Var.g ? 64 : 0) | (z ? 128 : 0) | i;
                    }
                }
            }
            return a;
        }
        i = 0;
        if ("audio/raw".equals(mr4Var.t)) {
        }
        if (((ic3) v40Var).j(wjc.G(2, mr4Var.N, mr4Var.P)) != 0) {
        }
        return a;
    }

    public final int J0(mr4 mr4Var) {
        j10 a;
        ic3 ic3Var = (ic3) this.c1;
        if (ic3Var.a0) {
            a = j10.d;
        } else {
            n10 b = ((k50) ic3Var.r).b(ic3Var.i(mr4Var));
            i10 i10Var = new i10();
            i10Var.a = b.a;
            i10Var.b = b.b;
            i10Var.c = b.c;
            a = i10Var.a();
        }
        if (!a.a) {
            return 0;
        }
        int i = a.b ? 1536 : 512;
        return a.c ? i | 2048 : i;
    }

    public final int K0(yq6 yq6Var, mr4 mr4Var) {
        if ("OMX.google.raw.decoder".equals(yq6Var.a) && Build.VERSION.SDK_INT == 23 && !wjc.Q(this.a1)) {
            return -1;
        }
        return mr4Var.u;
    }

    @Override // br6
    public vb3 M(yq6 yq6Var, mr4 mr4Var, mr4 mr4Var2, boolean z) {
        vb3 b = yq6Var.b(mr4Var, mr4Var2);
        int i = b.e;
        if (this.X == null && E0(mr4Var2)) {
            i |= 32768;
        }
        if (K0(yq6Var, mr4Var2) > this.f1) {
            i |= 64;
        }
        int i2 = i;
        return new vb3(yq6Var.a, mr4Var, mr4Var2, i2 != 0 ? (byte) 0 : b.d, i2);
    }

    public final void M0() {
        n();
        long h = ((ic3) this.c1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.l1) {
                h = Math.max(this.k1, h);
            }
            this.k1 = h;
            this.l1 = false;
        }
    }

    @Override // br6
    public final ArrayList W(mr4 mr4Var, boolean z) {
        yf9 L0 = L0(mr4Var, z, this.c1);
        HashMap hashMap = hr6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new i01(new cr6(this.a1, mr4Var, (byte) 0), (byte) 6));
        return arrayList;
    }

    @Override // br6
    public final long X(long j, long j2, boolean z) {
        ic3 ic3Var = (ic3) this.c1;
        boolean z2 = ic3Var.n() && this.r1 != -9223372036854775807L;
        if (this.q1) {
            long g = ic3Var.g();
            if (this.o1 && z2 && g != -9223372036854775807L) {
                return Math.max(10000L, (long) ((Math.min(g, this.r1 - j) / (i() != null ? i().a : 1.0f)) / 2.0f));
            }
        } else if (z2 || this.K0) {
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
    @Override // br6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rp Z(yq6 yq6Var, mr4 mr4Var, MediaCrypto mediaCrypto, float f) {
        boolean z;
        String str;
        int i;
        mr4[] mr4VarArr = this.s;
        mr4VarArr.getClass();
        int K0 = K0(yq6Var, mr4Var);
        String str2 = yq6Var.a;
        int i2 = 0;
        if (mr4VarArr.length != 1) {
            for (mr4 mr4Var2 : mr4VarArr) {
                if (yq6Var.b(mr4Var, mr4Var2).d != 0) {
                    K0 = Math.max(K0, K0(yq6Var, mr4Var2));
                }
            }
        }
        this.f1 = K0;
        HashSet hashSet = ox6.a;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 24 && "OMX.SEC.aac.dec".equals(str2) && "samsung".equals(Build.MANUFACTURER)) {
            String str3 = Build.DEVICE;
            if (str3.startsWith("zeroflte") || str3.startsWith("herolte") || str3.startsWith("heroqlte")) {
                z = true;
                this.g1 = z;
                this.h1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
                String str4 = yq6Var.c;
                int i4 = this.f1;
                MediaFormat mediaFormat = new MediaFormat();
                mediaFormat.setString("mime", str4);
                int i5 = mr4Var.N;
                str = mr4Var.t;
                mediaFormat.setInteger("channel-count", i5);
                int i6 = mr4Var.P;
                mediaFormat.setInteger("sample-rate", i6);
                v1f.b(mediaFormat, mr4Var.w);
                v1f.a(mediaFormat, "max-input-size", i4);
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
                    Pair b = im2.b(mr4Var);
                    if (b != null) {
                        v1f.a(mediaFormat, "profile", ((Integer) b.first).intValue());
                        v1f.a(mediaFormat, "level", ((Integer) b.second).intValue());
                    }
                    if (i3 <= 28) {
                        mediaFormat.setInteger("ac4-is-sync", 1);
                    }
                }
                v40 v40Var = this.c1;
                if (i3 >= 24) {
                    if (((ic3) v40Var).j(wjc.G(4, mr4Var.N, i6)) == 2) {
                        mediaFormat.setInteger("pcm-encoding", 4);
                    }
                }
                if (i3 >= 32) {
                    mediaFormat.setInteger("max-output-channel-count", 99);
                }
                if (i3 >= 35) {
                    mediaFormat.setInteger("importance", Math.max(0, -this.p1));
                }
                if (Objects.equals(str, "audio/iamf")) {
                    r10 r10Var = ((ic3) v40Var).r;
                    r00 r00Var = r10Var instanceof k50 ? ((k50) r10Var).g : null;
                    int i7 = 12;
                    if (r00Var == null) {
                        qnd.f("MediaCodecAudioRenderer", "AudioCapabilities from the AudioSink are null, using default stereo output layout.");
                        mediaFormat.setInteger("channel-mask", 12);
                        mediaFormat.setInteger("max-output-channel-count", 2);
                    } else {
                        dt5 dt5Var = pp5.a;
                        rs5 rs5Var = r00Var.d;
                        int size = rs5Var.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 >= size) {
                                i = 0;
                                break;
                            }
                            Object obj = rs5Var.get(i8);
                            i8++;
                            Integer num = (Integer) obj;
                            i = num.intValue();
                            if (pp5.a.contains(num)) {
                                break;
                            }
                        }
                        if (i != 0) {
                            i7 = i;
                        } else {
                            rs5 rs5Var2 = r00Var.c;
                            int size2 = rs5Var2.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 >= size2) {
                                    break;
                                }
                                Object obj2 = rs5Var2.get(i9);
                                i9++;
                                Integer num2 = (Integer) obj2;
                                int intValue = num2.intValue();
                                if (pp5.a.contains(num2)) {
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
                this.j1 = ("audio/raw".equals(yq6Var.b) || "audio/raw".equals(str)) ? null : mr4Var;
                return new rp(yq6Var, mediaFormat, mr4Var, null, mediaCrypto, this.d1);
            }
        }
        z = false;
        this.g1 = z;
        this.h1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
        String str42 = yq6Var.c;
        int i42 = this.f1;
        MediaFormat mediaFormat2 = new MediaFormat();
        mediaFormat2.setString("mime", str42);
        int i52 = mr4Var.N;
        str = mr4Var.t;
        mediaFormat2.setInteger("channel-count", i52);
        int i62 = mr4Var.P;
        mediaFormat2.setInteger("sample-rate", i62);
        v1f.b(mediaFormat2, mr4Var.w);
        v1f.a(mediaFormat2, "max-input-size", i42);
        mediaFormat2.setInteger("priority", 0);
        if (f != -1.0f) {
        }
        if ("audio/ac4".equals(str)) {
        }
        v40 v40Var2 = this.c1;
        if (i3 >= 24) {
        }
        if (i3 >= 32) {
        }
        if (i3 >= 35) {
        }
        if (Objects.equals(str, "audio/iamf")) {
        }
        K(mediaFormat2);
        this.j1 = ("audio/raw".equals(yq6Var.b) || "audio/raw".equals(str)) ? null : mr4Var;
        return new rp(yq6Var, mediaFormat2, mr4Var, null, mediaCrypto, this.d1);
    }

    @Override // br6
    public final void a0(rb3 rb3Var) {
        mr4 mr4Var;
        dj2 dj2Var;
        if (Build.VERSION.SDK_INT < 29 || (mr4Var = rb3Var.a) == null || !Objects.equals(mr4Var.t, "audio/opus") || !this.x0) {
            return;
        }
        ByteBuffer byteBuffer = rb3Var.f;
        byteBuffer.getClass();
        mr4 mr4Var2 = rb3Var.a;
        mr4Var2.getClass();
        int i = mr4Var2.R;
        if (byteBuffer.remaining() == 8) {
            int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
            ic3 ic3Var = (ic3) this.c1;
            i50 i50Var = ic3Var.t;
            if (i50Var == null || !i50Var.c() || (dj2Var = ic3Var.p) == null || !((q10) dj2Var.e).k) {
                return;
            }
            ic3Var.t.d(i, i2);
        }
    }

    @Override // sq6
    public final void c(bm8 bm8Var) {
        ((ic3) this.c1).C(bm8Var);
    }

    @Override // br6, th0, ym8
    public final void d(int i, Object obj) {
        rm6 rm6Var;
        v40 v40Var = this.c1;
        if (i == 2) {
            obj.getClass();
            float floatValue = ((Float) obj).floatValue();
            ic3 ic3Var = (ic3) v40Var;
            if (ic3Var.K != floatValue) {
                ic3Var.K = floatValue;
                if (ic3Var.p()) {
                    ic3Var.t.a.setVolume(ic3Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            o00 o00Var = (o00) obj;
            o00Var.getClass();
            ic3 ic3Var2 = (ic3) v40Var;
            if (ic3Var2.u.equals(o00Var)) {
                return;
            }
            ic3Var2.u = o00Var;
            if (ic3Var2.Y) {
                return;
            }
            ic3Var2.v();
            return;
        }
        if (i == 6) {
            tb0 tb0Var = (tb0) obj;
            tb0Var.getClass();
            ((ic3) v40Var).A(tb0Var);
            return;
        }
        if (i == 12) {
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
            ic3 ic3Var3 = (ic3) v40Var;
            ic3Var3.W = audioDeviceInfo;
            i50 i50Var = ic3Var3.t;
            if (i50Var != null) {
                i50Var.a.setPreferredDevice(audioDeviceInfo);
                return;
            }
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.p1 = ((Integer) obj).intValue();
            uq6 uq6Var = this.c0;
            if (uq6Var == null || Build.VERSION.SDK_INT < 35) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.p1));
            uq6Var.setParameters(bundle);
            return;
        }
        if (i == 9) {
            obj.getClass();
            ic3 ic3Var4 = (ic3) v40Var;
            ic3Var4.y = ((Boolean) obj).booleanValue();
            hc3 hc3Var = new hc3(ic3Var4.E() ? bm8.d : ic3Var4.x, -9223372036854775807L, -9223372036854775807L);
            if (ic3Var4.p()) {
                ic3Var4.v = hc3Var;
                return;
            } else {
                ic3Var4.w = hc3Var;
                return;
            }
        }
        if (i == 10) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            ((ic3) v40Var).z(intValue);
            if (Build.VERSION.SDK_INT < 35 || (rm6Var = this.d1) == null) {
                return;
            }
            rm6Var.d(intValue);
            return;
        }
        if (i != 19) {
            if (i != 20) {
                super.d(i, obj);
                return;
            } else {
                obj.getClass();
                ((ic3) v40Var).y((r10) obj);
                return;
            }
        }
        obj.getClass();
        int intValue2 = ((Integer) obj).intValue();
        ic3 ic3Var5 = (ic3) v40Var;
        if (intValue2 == 0 || intValue2 == -1) {
            intValue2 = -1;
        }
        if (ic3Var5.X != intValue2) {
            ic3Var5.X = intValue2;
            ic3Var5.v();
        }
    }

    @Override // br6
    public final void g0(Exception exc) {
        qnd.d("MediaCodecAudioRenderer", "Audio codec error", exc);
        aj2 aj2Var = this.b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new h40(aj2Var, exc, (byte) 0));
        }
    }

    @Override // br6
    public final void h0(long j, long j2, String str) {
        aj2 aj2Var = this.b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new l40((Object) aj2Var, (Object) str, j, j2, (byte) 0));
        }
    }

    @Override // sq6
    public final bm8 i() {
        return ((ic3) this.c1).x;
    }

    @Override // br6
    public final void i0(gm2 gm2Var) {
        aj2 aj2Var = this.b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new x30(aj2Var, gm2Var, (byte) 2));
        }
    }

    @Override // sq6
    public final long j() {
        if (this.n == 2) {
            M0();
        }
        return this.k1;
    }

    @Override // br6
    public final void j0(String str) {
        aj2 aj2Var = this.b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new x30(aj2Var, str, (byte) 1));
        }
    }

    @Override // sq6
    public final boolean k() {
        boolean z = this.n1;
        this.n1 = false;
        return z;
    }

    @Override // br6
    public final vb3 k0(nm4 nm4Var) {
        mr4 mr4Var = (mr4) nm4Var.c;
        mr4Var.getClass();
        this.i1 = mr4Var;
        vb3 k0 = super.k0(nm4Var);
        aj2 aj2Var = this.b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new lw6((Object) aj2Var, (Object) mr4Var, (Object) k0, (byte) 13));
        }
        return k0;
    }

    @Override // th0
    public final String l() {
        return "MediaCodecAudioRenderer";
    }

    @Override // br6
    public final void l0(mr4 mr4Var, MediaFormat mediaFormat) {
        int integer;
        mr4 mr4Var2 = this.j1;
        ns5 ns5Var = null;
        if (mr4Var2 != null) {
            mr4Var = mr4Var2;
        } else if (this.c0 != null) {
            mediaFormat.getClass();
            String str = mr4Var.t;
            int i = mr4Var.N;
            int F = "audio/raw".equals(str) ? mr4Var.Q : (Build.VERSION.SDK_INT < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey("v-bits-per-sample") ? wjc.F(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2 : mediaFormat.getInteger("pcm-encoding");
            int integer2 = mediaFormat.getInteger("channel-count");
            int i2 = mr4Var.O;
            if (i2 == -1 || i != integer2) {
                i2 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i2 = integer;
            }
            lr4 lr4Var = new lr4();
            lr4Var.s = uk7.n("audio/raw");
            lr4Var.P = F;
            lr4Var.Q = mr4Var.R;
            lr4Var.R = mr4Var.S;
            lr4Var.l = mr4Var.m;
            lr4Var.a = mr4Var.a;
            lr4Var.b = mr4Var.b;
            lr4Var.c = rs5.q(mr4Var.c);
            lr4Var.d = mr4Var.d;
            lr4Var.e = mr4Var.e;
            lr4Var.f = mr4Var.f;
            lr4Var.M = integer2;
            lr4Var.N = i2;
            lr4Var.O = mediaFormat.getInteger("sample-rate");
            mr4Var = new mr4(lr4Var);
            boolean z = this.g1;
            int i3 = mr4Var.N;
            if (z && i3 == 6 && i < 6) {
                q4f.c(i, "Invalid initialCapacity: %s", i >= 0);
                int[] iArr = new int[i];
                int i4 = 0;
                int i5 = 0;
                while (i4 < i) {
                    int i6 = i5 + 1;
                    if (i6 > iArr.length) {
                        int length = iArr.length;
                        if (i6 < 0) {
                            m37.b("cannot store more than MAX_VALUE elements");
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
                ns5Var = i5 == 0 ? ns5.c : new ns5(iArr, i5);
            } else if (this.h1) {
                if (i3 == 3) {
                    ns5Var = fwc.a;
                } else if (i3 == 5) {
                    ns5Var = fwc.b;
                } else if (i3 == 6) {
                    ns5Var = fwc.c;
                } else if (i3 == 7) {
                    ns5Var = fwc.d;
                } else if (i3 != 8) {
                    ns5 ns5Var2 = fwc.a;
                } else {
                    ns5Var = fwc.e;
                }
            }
        }
        try {
            int i8 = Build.VERSION.SDK_INT;
            v40 v40Var = this.c1;
            if (i8 >= 29) {
                if (this.x0) {
                    fh9 fh9Var = this.d;
                    fh9Var.getClass();
                    if (fh9Var.a != 0) {
                        fh9 fh9Var2 = this.d;
                        fh9Var2.getClass();
                        byte b = fh9Var2.a;
                        ic3 ic3Var = (ic3) v40Var;
                        q4f.p(i8 >= 29);
                        ic3Var.i = b;
                    }
                }
                ic3 ic3Var2 = (ic3) v40Var;
                q4f.p(i8 >= 29);
                ic3Var2.i = (byte) 0;
            }
            ofa ofaVar = new ofa(mr4Var);
            ofaVar.b = ns5Var;
            ofaVar.c = this.G;
            ofaVar.d = this.H;
            ((ic3) v40Var).c(ofaVar.h());
            G0(this.d0);
        } catch (q40 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override // br6
    public final void m0(long j) {
        ((ic3) this.c1).J = j;
    }

    @Override // th0
    public final boolean n() {
        if (!this.K0) {
            return false;
        }
        ic3 ic3Var = (ic3) this.c1;
        if (ic3Var.p()) {
            return ic3Var.O && !ic3Var.n();
        }
        return true;
    }

    @Override // th0
    public final boolean o() {
        if (((ic3) this.c1).n()) {
            this.s1 = -9223372036854775807L;
            this.t1 = true;
            return true;
        }
        if (!this.t1 || !this.q1 || !p() || m()) {
            return false;
        }
        this.h.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.s1;
        if (j != -9223372036854775807L) {
            return elapsedRealtime - j < 100;
        }
        this.s1 = elapsedRealtime;
        return true;
    }

    @Override // br6
    public final void o0() {
        ((ic3) this.c1).G = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        r0.t(r3.O0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        throw r1;
     */
    @Override // br6, th0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q() {
        aj2 aj2Var = this.b1;
        this.m1 = true;
        this.i1 = null;
        this.r1 = -9223372036854775807L;
        this.o1 = false;
        try {
            ((ic3) this.c1).f();
        } finally {
            super.q();
        }
    }

    @Override // th0
    public final void r(boolean z, boolean z2) {
        ob3 ob3Var = new ob3();
        this.O0 = ob3Var;
        aj2 aj2Var = this.b1;
        Handler handler = (Handler) aj2Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new i40(aj2Var, ob3Var, b));
        }
        fh9 fh9Var = this.d;
        fh9Var.getClass();
        boolean z3 = fh9Var.b;
        v40 v40Var = this.c1;
        if (z3) {
            ic3 ic3Var = (ic3) v40Var;
            q4f.p(ic3Var.S);
            if (!ic3Var.Y) {
                ic3Var.Y = true;
                ic3Var.v();
            }
        } else {
            ic3 ic3Var2 = (ic3) v40Var;
            if (ic3Var2.Y) {
                ic3Var2.Y = false;
                ic3Var2.v();
            }
        }
        vm8 vm8Var = this.f;
        vm8Var.getClass();
        ic3 ic3Var3 = (ic3) v40Var;
        ic3Var3.m = vm8Var;
        eob eobVar = this.h;
        eobVar.getClass();
        ((k50) ic3Var3.r).f = eobVar;
        ic3Var3.n = new qj4((Object) this, (byte) 15);
    }

    @Override // br6
    public final boolean r0(long j, long j2, uq6 uq6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, mr4 mr4Var) {
        vq6 vq6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.r1 = -9223372036854775807L;
        if (this.j1 != null && (i2 & 2) != 0) {
            uq6Var.getClass();
            uq6Var.c(i);
            return true;
        }
        if (z) {
            if (uq6Var != null) {
                uq6Var.c(i);
            }
            this.O0.f += i3;
            ((ic3) this.c1).G = true;
            return true;
        }
        try {
            try {
                vq6Var = this;
                try {
                    of ofVar = new of(vq6Var, byteBuffer, j3, i3);
                    if (uq6Var != null) {
                        uq6Var.h(ofVar);
                    } else {
                        ofVar.run();
                    }
                    if (!vq6Var.e1.get()) {
                        vq6Var.r1 = j3;
                        return false;
                    }
                    if (uq6Var != null) {
                        uq6Var.c(i);
                    }
                    vq6Var.O0.e += i3;
                    return true;
                } catch (r40 e) {
                    e = e;
                    r40 r40Var = e;
                    mr4 mr4Var2 = vq6Var.i1;
                    if (vq6Var.x0) {
                        fh9 fh9Var = vq6Var.d;
                        fh9Var.getClass();
                        if (fh9Var.a != 0) {
                            i5 = 5004;
                            throw vq6Var.e(r40Var, mr4Var2, r40Var.a, i5);
                        }
                    }
                    i5 = 5001;
                    throw vq6Var.e(r40Var, mr4Var2, r40Var.a, i5);
                } catch (u40 e2) {
                    e = e2;
                    u40 u40Var = e;
                    if (vq6Var.x0) {
                        fh9 fh9Var2 = vq6Var.d;
                        fh9Var2.getClass();
                        if (fh9Var2.a != 0) {
                            i4 = 5003;
                            throw vq6Var.e(u40Var, mr4Var, u40Var.b, i4);
                        }
                    }
                    i4 = 5002;
                    throw vq6Var.e(u40Var, mr4Var, u40Var.b, i4);
                }
            } catch (RuntimeException e3) {
                throw e3;
            } catch (Exception e4) {
                rla.l(e4);
                return false;
            }
        } catch (r40 e5) {
            e = e5;
            vq6Var = this;
        } catch (u40 e6) {
            e = e6;
            vq6Var = this;
        }
    }

    @Override // br6, th0
    public final void s(long j, boolean z, boolean z2) {
        super.s(j, z, z2);
        ((ic3) this.c1).f();
        this.k1 = j;
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
        this.n1 = false;
        this.o1 = false;
        this.l1 = true;
    }

    @Override // th0
    public final void t() {
        rm6 rm6Var;
        ((k50) ((ic3) this.c1).r).d();
        if (Build.VERSION.SDK_INT < 35 || (rm6Var = this.d1) == null) {
            return;
        }
        rm6Var.b();
    }

    @Override // br6
    public final void u0() {
        try {
            ((ic3) this.c1).t();
            long j = this.P0.h;
            if (j != -9223372036854775807L) {
                this.r1 = j;
            }
        } catch (u40 e) {
            throw e(e, e.c, e.b, this.x0 ? 5003 : 5002);
        }
    }

    @Override // th0
    public final void v() {
        v40 v40Var = this.c1;
        this.n1 = false;
        this.o1 = false;
        this.r1 = -9223372036854775807L;
        try {
            try {
                this.x0 = false;
                v0();
                t0();
            } finally {
                zt2.C(this.X, null);
                this.X = null;
            }
        } finally {
            if (this.m1) {
                this.m1 = false;
                ((ic3) v40Var).w();
            }
        }
    }

    @Override // th0
    public final void w() {
        ((ic3) this.c1).r();
        this.q1 = true;
    }

    @Override // th0
    public final void x() {
        M0();
        this.q1 = false;
        ((ic3) this.c1).q();
        this.o1 = false;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    @Override // th0
    public final sq6 h() {
        return this;
    }
}
