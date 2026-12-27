// default package

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.util.Pair;
import android.view.Surface;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class xc4 extends wc4 {
    public final fa7 Z;
    public final int a0;
    public final ArrayList b0;
    public final long c0;
    public final LogSessionId d0;
    public int e0;
    public long f0;

    public xc4(fa7 fa7Var, int i, fl2 fl2Var, kz kzVar, LogSessionId logSessionId, int i2) {
        super(2, fl2Var, kzVar);
        this.Z = fa7Var;
        this.a0 = i;
        this.d0 = logSessionId;
        this.b0 = new ArrayList();
        this.e0 = -1;
        this.f0 = -9223372036854775807L;
        this.c0 = i2 != -2147483647 ? 1000000 / i2 : -9223372036854775807L;
    }

    @Override // wc4
    public final boolean L() {
        if (this.P.e()) {
            this.O.f();
            this.Q = true;
            return false;
        }
        qf3 qf3Var = this.P;
        MediaCodec.BufferInfo bufferInfo = qf3Var.g(false) ? qf3Var.a : null;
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
    @Override // wc4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M(bx4 bx4Var) {
        boolean z;
        String str;
        this.O.getClass();
        boolean z2 = kq2.h(bx4Var.L) && this.a0 == 1;
        Surface a = this.O.a();
        a.getClass();
        LogSessionId logSessionId = this.d0;
        fa7 fa7Var = this.Z;
        om0 om0Var = (om0) fa7Var.b;
        if (kq2.h(bx4Var.L)) {
            if (z2) {
                int i = Build.VERSION.SDK_INT;
                if (i >= 31) {
                    kq2 kq2Var = bx4Var.L;
                    kq2Var.getClass();
                    int i2 = kq2Var.c;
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
                throw om0.d(bx4Var, "Tone-mapping HDR is not supported on this device.");
            }
            if (Build.VERSION.SDK_INT < 29) {
                throw om0.d(bx4Var, "Decoding HDR is not supported on this device.");
            }
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 31 && bx4Var.A >= 7680 && bx4Var.B >= 4320 && (str = bx4Var.t) != null && str.equals("video/hevc")) {
            String str3 = Build.MODEL;
            if (str3.equals("SM-F711U1") || str3.equals("SM-F926U1")) {
                throw om0.d(bx4Var, "Decoding 8k is not supported on this device.");
            }
        }
        if (i3 < 30 && Build.DEVICE.equals("joyeuse")) {
            ax4 a2 = bx4Var.a();
            a2.a(-1.0f);
            bx4Var = new bx4(a2);
        }
        MediaFormat d = te.d(bx4Var);
        Context context = om0Var.a;
        if (i3 >= 29 && context.getApplicationInfo().targetSdkVersion >= 29) {
            d.setInteger("allow-frame-drop", 0);
        }
        if (i3 >= 31 && z2) {
            d.setInteger("color-transfer-request", 3);
        }
        Pair c = zo2.c(bx4Var);
        if (c != null) {
            te.s(d, "profile", ((Integer) c.first).intValue());
            te.s(d, "level", ((Integer) c.second).intValue());
        }
        if (i3 >= 35) {
            d.setInteger("importance", 2000);
        }
        if (bx4Var.A * bx4Var.B >= 2073600) {
            String str4 = Build.MODEL;
            if (jyf.a(str4, "vivo 1906") || jyf.a(str4, "redmi 7a") || jyf.a(str4, "redmi 8")) {
                z = true;
                qf3 b = om0Var.b(d, bx4Var, a, z, logSessionId);
                fa7Var.d = b.c();
                this.P = b;
                this.e0 = b.f;
            }
        }
        z = false;
        qf3 b2 = om0Var.b(d, bx4Var, a, z, logSessionId);
        fa7Var.d = b2.c();
        this.P = b2;
        this.e0 = b2.f;
    }

    @Override // wc4
    public final void N(se3 se3Var) {
        long j = this.L;
        v9a v9aVar = this.r;
        v9aVar.getClass();
        boolean z = ((v9aVar.a() & 1) == 0 || j == -9223372036854775807L || se3Var.e - this.w < j) ? false : true;
        long j2 = se3Var.e;
        if (j2 < this.x || z) {
            this.b0.add(Long.valueOf(j2));
        }
    }

    @Override // wc4
    public final bx4 P(bx4 bx4Var) {
        if (this.a0 != 3 || !kq2.h(bx4Var.L)) {
            return bx4Var;
        }
        ax4 a = bx4Var.a();
        a.K = kq2.h;
        return new bx4(a);
    }

    @Override // wc4
    public final bx4 Q(bx4 bx4Var) {
        kq2 kq2Var = bx4Var.L;
        if (kq2Var == null || !kq2Var.f()) {
            kq2Var = kq2.h;
        }
        if (this.a0 == 1 && kq2.h(kq2Var)) {
            kq2Var = kq2.h;
        }
        ax4 a = bx4Var.a();
        a.K = kq2Var;
        return new bx4(a);
    }

    @Override // wc4
    public final boolean T(se3 se3Var) {
        if (!se3Var.isEndOfStream()) {
            se3Var.c.getClass();
            if (this.P == null) {
                se3Var.e -= this.N;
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

    @Override // wc4
    public final void O(bx4 bx4Var) {
    }
}
