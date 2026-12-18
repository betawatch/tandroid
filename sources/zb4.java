// default package

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.util.Pair;
import android.view.Surface;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zb4 extends yb4 {
    public final p97 Z;
    public final int a0;
    public final ArrayList b0;
    public final long c0;
    public final LogSessionId d0;
    public int e0;
    public long f0;

    public zb4(p97 p97Var, int i, mk2 mk2Var, my myVar, LogSessionId logSessionId, int i2) {
        super(2, mk2Var, myVar);
        this.Z = p97Var;
        this.a0 = i;
        this.d0 = logSessionId;
        this.b0 = new ArrayList();
        this.e0 = -1;
        this.f0 = -9223372036854775807L;
        this.c0 = i2 != -2147483647 ? 1000000 / i2 : -9223372036854775807L;
    }

    @Override // yb4
    public final boolean L() {
        if (this.P.e()) {
            this.O.f();
            this.Q = true;
            return false;
        }
        we3 we3Var = this.P;
        MediaCodec.BufferInfo bufferInfo = we3Var.g(false) ? we3Var.a : null;
        if (bufferInfo != null) {
            long j = bufferInfo.presentationTimeUs;
            long j2 = j - this.N;
            if (j2 >= 0) {
                ArrayList arrayList = this.b0;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    if (((Long) arrayList.get(i)).longValue() == j) {
                        arrayList.remove(i);
                    }
                }
                long j3 = this.f0;
                long j4 = this.c0;
                if (j4 != -9223372036854775807L && j3 != -9223372036854775807L && j2 < j3) {
                    this.P.j();
                    return true;
                }
                if (this.O.d() != this.e0 && this.O.h(j2)) {
                    this.P.k(j2, true);
                    if (j4 != -9223372036854775807L) {
                        long j5 = this.f0;
                        this.f0 = j5 == -9223372036854775807L ? j2 + j4 : j5 + j4;
                    }
                    return true;
                }
            }
            this.P.j();
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0077, code lost:
    
        if (r11.equals("SM-X900") == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0086, code lost:
    
        if (android.os.Build.MODEL.startsWith("SM-F936") != false) goto L33;
     */
    @Override // yb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M(ew4 ew4Var) {
        boolean z;
        String str;
        this.O.getClass();
        boolean z2 = rp2.h(ew4Var.L) && this.a0 == 1;
        Surface a = this.O.a();
        a.getClass();
        LogSessionId logSessionId = this.d0;
        p97 p97Var = this.Z;
        f63 f63Var = (f63) p97Var.b;
        if (rp2.h(ew4Var.L)) {
            if (z2) {
                int i = Build.VERSION.SDK_INT;
                if (i >= 31) {
                    rp2 rp2Var = ew4Var.L;
                    rp2Var.getClass();
                    int i2 = rp2Var.c;
                    if (!Build.MANUFACTURER.equals("Google") || !Build.ID.startsWith("TP1A")) {
                        if (i2 == 7) {
                            String str2 = Build.MODEL;
                            if (!str2.startsWith("SM-F936")) {
                                if (!str2.startsWith("SM-F916")) {
                                    if (!str2.startsWith("SM-F721")) {
                                    }
                                }
                            }
                        }
                        if (i < 34) {
                            if (i2 == 6) {
                            }
                        }
                    }
                }
                throw f63.d(ew4Var, "Tone-mapping HDR is not supported on this device.");
            }
            if (Build.VERSION.SDK_INT < 29) {
                throw f63.d(ew4Var, "Decoding HDR is not supported on this device.");
            }
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 31 && ew4Var.A >= 7680 && ew4Var.B >= 4320 && (str = ew4Var.t) != null && str.equals("video/hevc")) {
            String str3 = Build.MODEL;
            if (str3.equals("SM-F711U1") || str3.equals("SM-F926U1")) {
                throw f63.d(ew4Var, "Decoding 8k is not supported on this device.");
            }
        }
        if (i3 < 30 && Build.DEVICE.equals("joyeuse")) {
            dw4 a2 = ew4Var.a();
            a2.a(-1.0f);
            ew4Var = new ew4(a2);
        }
        MediaFormat d = ud.d(ew4Var);
        Context context = f63Var.a;
        if (i3 >= 29 && context.getApplicationInfo().targetSdkVersion >= 29) {
            d.setInteger("allow-frame-drop", 0);
        }
        if (i3 >= 31 && z2) {
            d.setInteger("color-transfer-request", 3);
        }
        Pair c = go2.c(ew4Var);
        if (c != null) {
            ud.s(d, "profile", ((Integer) c.first).intValue());
            ud.s(d, "level", ((Integer) c.second).intValue());
        }
        if (i3 >= 35) {
            d.setInteger("importance", 2000);
        }
        if (ew4Var.A * ew4Var.B >= 2073600) {
            String str4 = Build.MODEL;
            if (vde.a(str4, "vivo 1906") || vde.a(str4, "redmi 7a") || vde.a(str4, "redmi 8")) {
                z = true;
                we3 b = f63Var.b(d, ew4Var, a, z, logSessionId);
                p97Var.d = b.c();
                this.P = b;
                this.e0 = b.f;
            }
        }
        z = false;
        we3 b2 = f63Var.b(d, ew4Var, a, z, logSessionId);
        p97Var.d = b2.c();
        this.P = b2;
        this.e0 = b2.f;
    }

    @Override // yb4
    public final void N(xd3 xd3Var) {
        long j = this.L;
        o9a o9aVar = this.r;
        o9aVar.getClass();
        boolean z = ((o9aVar.a() & 1) == 0 || j == -9223372036854775807L || xd3Var.e - this.w < j) ? false : true;
        long j2 = xd3Var.e;
        if (j2 < this.x || z) {
            this.b0.add(Long.valueOf(j2));
        }
    }

    @Override // yb4
    public final ew4 P(ew4 ew4Var) {
        if (this.a0 != 3 || !rp2.h(ew4Var.L)) {
            return ew4Var;
        }
        dw4 a = ew4Var.a();
        a.K = rp2.h;
        return new ew4(a);
    }

    @Override // yb4
    public final ew4 Q(ew4 ew4Var) {
        rp2 rp2Var = ew4Var.L;
        if (rp2Var == null || !rp2Var.f()) {
            rp2Var = rp2.h;
        }
        if (this.a0 == 1 && rp2.h(rp2Var)) {
            rp2Var = rp2.h;
        }
        dw4 a = ew4Var.a();
        a.K = rp2Var;
        return new ew4(a);
    }

    @Override // yb4
    public final boolean T(xd3 xd3Var) {
        if (!xd3Var.isEndOfStream()) {
            xd3Var.c.getClass();
            if (this.P == null) {
                xd3Var.e -= this.N;
            }
        }
        return false;
    }

    @Override // qi0
    public final long g(long j, long j2) {
        if (this.n == 1) {
            return 1000000L;
        }
        int i = this.e0;
        if (i == -1) {
            return 10000L;
        }
        return i * 2000;
    }

    @Override // qi0
    public final String i() {
        return "ExoAssetLoaderVideoRenderer";
    }

    @Override // yb4
    public final void O(ew4 ew4Var) {
    }
}
