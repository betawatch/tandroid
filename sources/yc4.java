// default package

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.util.Pair;
import android.view.Surface;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class yc4 extends xc4 {
    public final ta7 Z;
    public final int a0;
    public final ArrayList b0;
    public final long c0;
    public final LogSessionId d0;
    public int e0;
    public long f0;

    public yc4(ta7 ta7Var, int i, gl2 gl2Var, kz kzVar, LogSessionId logSessionId, int i2) {
        super(2, gl2Var, kzVar);
        this.Z = ta7Var;
        this.a0 = i;
        this.d0 = logSessionId;
        this.b0 = new ArrayList();
        this.e0 = -1;
        this.f0 = -9223372036854775807L;
        this.c0 = i2 != -2147483647 ? 1000000 / i2 : -9223372036854775807L;
    }

    @Override // xc4
    public final boolean L() {
        if (this.P.e()) {
            this.O.f();
            this.Q = true;
            return false;
        }
        rf3 rf3Var = this.P;
        MediaCodec.BufferInfo bufferInfo = rf3Var.g(false) ? rf3Var.a : null;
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
    @Override // xc4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M(cx4 cx4Var) {
        boolean z;
        String str;
        this.O.getClass();
        boolean z2 = lq2.h(cx4Var.L) && this.a0 == 1;
        Surface a = this.O.a();
        a.getClass();
        LogSessionId logSessionId = this.d0;
        ta7 ta7Var = this.Z;
        om0 om0Var = (om0) ta7Var.b;
        if (lq2.h(cx4Var.L)) {
            if (z2) {
                int i = Build.VERSION.SDK_INT;
                if (i >= 31) {
                    lq2 lq2Var = cx4Var.L;
                    lq2Var.getClass();
                    int i2 = lq2Var.c;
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
                throw om0.d(cx4Var, "Tone-mapping HDR is not supported on this device.");
            }
            if (Build.VERSION.SDK_INT < 29) {
                throw om0.d(cx4Var, "Decoding HDR is not supported on this device.");
            }
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 31 && cx4Var.A >= 7680 && cx4Var.B >= 4320 && (str = cx4Var.t) != null && str.equals("video/hevc")) {
            String str3 = Build.MODEL;
            if (str3.equals("SM-F711U1") || str3.equals("SM-F926U1")) {
                throw om0.d(cx4Var, "Decoding 8k is not supported on this device.");
            }
        }
        if (i3 < 30 && Build.DEVICE.equals("joyeuse")) {
            bx4 a2 = cx4Var.a();
            a2.a(-1.0f);
            cx4Var = new cx4(a2);
        }
        MediaFormat d = te.d(cx4Var);
        Context context = om0Var.a;
        if (i3 >= 29 && context.getApplicationInfo().targetSdkVersion >= 29) {
            d.setInteger("allow-frame-drop", 0);
        }
        if (i3 >= 31 && z2) {
            d.setInteger("color-transfer-request", 3);
        }
        Pair c = ap2.c(cx4Var);
        if (c != null) {
            te.s(d, "profile", ((Integer) c.first).intValue());
            te.s(d, "level", ((Integer) c.second).intValue());
        }
        if (i3 >= 35) {
            d.setInteger("importance", 2000);
        }
        if (cx4Var.A * cx4Var.B >= 2073600) {
            String str4 = Build.MODEL;
            if (xzf.a(str4, "vivo 1906") || xzf.a(str4, "redmi 7a") || xzf.a(str4, "redmi 8")) {
                z = true;
                rf3 b = om0Var.b(d, cx4Var, a, z, logSessionId);
                ta7Var.d = b.c();
                this.P = b;
                this.e0 = b.f;
            }
        }
        z = false;
        rf3 b2 = om0Var.b(d, cx4Var, a, z, logSessionId);
        ta7Var.d = b2.c();
        this.P = b2;
        this.e0 = b2.f;
    }

    @Override // xc4
    public final void N(te3 te3Var) {
        long j = this.L;
        uaa uaaVar = this.r;
        uaaVar.getClass();
        boolean z = ((uaaVar.a() & 1) == 0 || j == -9223372036854775807L || te3Var.e - this.w < j) ? false : true;
        long j2 = te3Var.e;
        if (j2 < this.x || z) {
            this.b0.add(Long.valueOf(j2));
        }
    }

    @Override // xc4
    public final cx4 P(cx4 cx4Var) {
        if (this.a0 != 3 || !lq2.h(cx4Var.L)) {
            return cx4Var;
        }
        bx4 a = cx4Var.a();
        a.K = lq2.h;
        return new cx4(a);
    }

    @Override // xc4
    public final cx4 Q(cx4 cx4Var) {
        lq2 lq2Var = cx4Var.L;
        if (lq2Var == null || !lq2Var.f()) {
            lq2Var = lq2.h;
        }
        if (this.a0 == 1 && lq2.h(lq2Var)) {
            lq2Var = lq2.h;
        }
        bx4 a = cx4Var.a();
        a.K = lq2Var;
        return new cx4(a);
    }

    @Override // xc4
    public final boolean T(te3 te3Var) {
        if (!te3Var.isEndOfStream()) {
            te3Var.c.getClass();
            if (this.P == null) {
                te3Var.e -= this.N;
            }
        }
        return false;
    }

    @Override // nj0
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

    @Override // nj0
    public final String i() {
        return "ExoAssetLoaderVideoRenderer";
    }

    @Override // xc4
    public final void O(cx4 cx4Var) {
    }
}
