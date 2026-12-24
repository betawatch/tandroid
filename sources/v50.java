// default package

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import j$.util.Objects;
import java.math.RoundingMode;
import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class v50 implements a20 {
    public static final zrb k = hef.a(new u50((byte) 0));
    public final Context a;
    public final mo7 b;
    public final vc3 c;
    public final cq6 d;
    public jf6 e;
    public itb f;
    public c10 g;
    public f10 h;
    public Looper i;
    public Context j;

    public v50(xcd xcdVar) {
        Context context = (Context) xcdVar.a;
        this.a = context;
        vc3 vc3Var = (vc3) xcdVar.b;
        vc3Var.getClass();
        this.c = vc3Var;
        this.b = (mo7) xcdVar.c;
        this.g = (c10) xcdVar.d;
        this.d = context == null ? null : new cq6(this, (byte) 6);
        this.f = itb.a;
    }

    public final t50 a(z10 z10Var) {
        Context context;
        Context context2;
        try {
            int i = z10Var.h;
            int i2 = z10Var.i;
            if (i2 == -1 || (context2 = this.a) == null || Build.VERSION.SDK_INT < 34) {
                context = null;
            } else {
                Context context3 = this.j;
                if (context3 == null || context3.getDeviceId() != i2) {
                    this.j = context2.createDeviceContext(i2);
                }
                context = this.j;
                i = 0;
            }
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(z10Var.d ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : z10Var.g.b()).setAudioFormat(new AudioFormat.Builder().setSampleRate(z10Var.b).setChannelMask(z10Var.c).setEncoding(z10Var.a).build()).setTransferMode(1).setBufferSizeInBytes(z10Var.f).setSessionId(i);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                sessionId.setOffloadedPlayback(z10Var.e);
            }
            if (i3 >= 34 && context != null) {
                sessionId.setContext(context);
            }
            AudioTrack build = sessionId.build();
            if (build.getState() == 1) {
                return new t50(build, z10Var, this.d, this.f);
            }
            try {
                build.release();
            } catch (Exception unused) {
            }
            throw new x10();
        } catch (IllegalArgumentException | UnsupportedOperationException e) {
            throw new x10(e);
        }
    }

    public final w10 b(v10 v10Var) {
        e(v10Var);
        is4 is4Var = (is4) v10Var.a;
        z00 z00Var = (z00) v10Var.b;
        s10 a = this.c.a(z00Var, is4Var);
        w10 w10Var = new w10();
        byte b = 0;
        w10Var.d = (byte) 0;
        String str = is4Var.t;
        int i = is4Var.Q;
        if (!Objects.equals(str, "audio/raw") ? this.g.c(z00Var, is4Var) != null : i == 2) {
            b = 2;
        }
        w10Var.d = b;
        boolean z = a.a;
        w10Var.a = z;
        boolean z2 = a.b;
        w10Var.b = z2;
        boolean z3 = a.c;
        w10Var.c = z3;
        if (!z && (z2 || z3)) {
            cub.b("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
            return null;
        }
        w10 w10Var2 = new w10();
        w10Var2.a = w10Var.a;
        w10Var2.b = w10Var.b;
        w10Var2.c = w10Var.c;
        w10Var2.d = w10Var.d;
        return w10Var2;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final z10 c(v10 v10Var) {
        char c;
        int i;
        boolean z;
        boolean z2;
        int i2;
        boolean z3;
        int b;
        int i3;
        is4 is4Var = (is4) v10Var.a;
        boolean z4 = v10Var.d;
        z00 z00Var = (z00) v10Var.b;
        e(v10Var);
        String str = is4Var.t;
        int i4 = is4Var.O;
        int i5 = is4Var.N;
        int i6 = is4Var.P;
        int i7 = is4Var.Q;
        if (Objects.equals(str, "audio/raw")) {
            vaf.f(spc.N(i7));
            if (i4 == -1) {
                i4 = spc.t(i5);
            }
            i = spc.u(i7) * i5;
            z = false;
            c = 0;
        } else {
            s10 a = z4 ? this.c.a(z00Var, is4Var) : s10.d;
            if (z4 && a.a) {
                str.getClass();
                int c2 = yn7.c(str, is4Var.l);
                if (i4 == -1) {
                    i4 = spc.t(i5);
                }
                if ((c2 == 11 || c2 == 12) && i6 >= 16000 && !((Boolean) k.get()).booleanValue()) {
                    if (c2 == 12 && i5 == 2) {
                        i4 = 4;
                    }
                    i6 /= 2;
                    c2 = 10;
                }
                z = a.b;
                i7 = c2;
                i = -1;
                c = 1;
                z2 = true;
                i2 = is4Var.k;
                if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr") && i2 == -1) {
                    i2 = 768000;
                }
                vaf.p(AudioTrack.getMinBufferSize(i6, i4, i7) == -2);
                if (i == -1) {
                    i = 1;
                }
                double d = !z2 ? 8.0d : 1.0d;
                this.b.getClass();
                if (c != 0) {
                    z3 = true;
                    b = p4f.b(((500000 * i6) * i) / 1000000);
                } else if (c == 1) {
                    z3 = true;
                    int b2 = gze.b(i7);
                    vaf.p(b2 != -2147483647);
                    b = p4f.b((50000000 * b2) / 1000000);
                } else {
                    if (c != 2) {
                        ze8.h();
                        return null;
                    }
                    int i8 = i7 == 5 ? 500000 : i7 == 8 ? 1000000 : 250000;
                    if (i2 != -1) {
                        RoundingMode roundingMode = RoundingMode.CEILING;
                        i3 = l4f.b(i2, 8);
                    } else {
                        int b3 = gze.b(i7);
                        vaf.p(b3 != -2147483647);
                        i3 = b3;
                    }
                    z3 = true;
                    b = p4f.b((i8 * i3) / 1000000);
                }
                int max = (((Math.max(r5, (int) (b * d)) + i) - 1) / i) * i;
                y10 y10Var = new y10();
                z00 z00Var2 = z00.i;
                y10Var.i = -1;
                y10Var.b = i6;
                y10Var.c = i4;
                y10Var.a = i7;
                y10Var.f = max;
                y10Var.h = v10Var.e;
                y10Var.g = z00Var;
                boolean z5 = z3;
                y10Var.e = c != z5 ? z5 : false;
                y10Var.d = v10Var.g;
                y10Var.j = z2;
                y10Var.k = z;
                y10Var.i = v10Var.f;
                return new z10(y10Var);
            }
            Pair c3 = this.g.c(z00Var, is4Var);
            if (c3 == null) {
                throw new u10("Unable to configure passthrough for: " + is4Var);
            }
            i7 = ((Integer) c3.first).intValue();
            i4 = ((Integer) c3.second).intValue();
            c = 2;
            i = -1;
            z = false;
        }
        z2 = false;
        i2 = is4Var.k;
        if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr")) {
            i2 = 768000;
        }
        vaf.p(AudioTrack.getMinBufferSize(i6, i4, i7) == -2);
        if (i == -1) {
        }
        if (!z2) {
        }
        this.b.getClass();
        if (c != 0) {
        }
        int max2 = (((Math.max(r5, (int) (b * d)) + i) - 1) / i) * i;
        y10 y10Var2 = new y10();
        z00 z00Var22 = z00.i;
        y10Var2.i = -1;
        y10Var2.b = i6;
        y10Var2.c = i4;
        y10Var2.a = i7;
        y10Var2.f = max2;
        y10Var2.h = v10Var.e;
        y10Var2.g = z00Var;
        boolean z52 = z3;
        y10Var2.e = c != z52 ? z52 : false;
        y10Var2.d = v10Var.g;
        y10Var2.j = z2;
        y10Var2.k = z;
        y10Var2.i = v10Var.f;
        return new z10(y10Var2);
    }

    public final void d() {
        d0b d0bVar;
        jf6 jf6Var = this.e;
        if (jf6Var != null) {
            jf6Var.d();
        }
        f10 f10Var = this.h;
        if (f10Var != null) {
            Context context = (Context) f10Var.b;
            if (f10Var.a) {
                f10Var.r = null;
                q10.e(context).unregisterAudioDeviceCallback((d10) f10Var.e);
                if (Build.VERSION.SDK_INT >= 32 && (d0bVar = (d0b) f10Var.n) != null) {
                    d0bVar.e();
                    f10Var.n = null;
                }
                context.unregisterReceiver((uk) f10Var.f);
                e10 e10Var = (e10) f10Var.h;
                if (e10Var != null) {
                    e10Var.a.unregisterContentObserver(e10Var);
                }
                f10Var.a = false;
            }
        }
    }

    public final void e(v10 v10Var) {
        c10 b;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) v10Var.c;
        z00 z00Var = (z00) v10Var.b;
        f();
        f10 f10Var = this.h;
        if (f10Var == null) {
            Context context = this.a;
            if (context != null) {
                f10 f10Var2 = new f10(context, new m0(this, (byte) 24), z00Var, audioDeviceInfo);
                this.h = f10Var2;
                Handler handler = (Handler) f10Var2.d;
                Context context2 = (Context) f10Var2.b;
                if (f10Var2.a) {
                    b = (c10) f10Var2.r;
                    b.getClass();
                } else {
                    f10Var2.a = true;
                    e10 e10Var = (e10) f10Var2.h;
                    if (e10Var != null) {
                        e10Var.a.registerContentObserver(e10Var.b, false, e10Var);
                    }
                    q10.e(context2).registerAudioDeviceCallback((d10) f10Var2.e, handler);
                    if (Build.VERSION.SDK_INT >= 32 && ((d0b) f10Var2.n) == null) {
                        f10Var2.n = new d0b(context2, new vz(f10Var2, (byte) 4), Boolean.valueOf(spc.Q(context2)));
                    }
                    b = c10.b(context2, context2.registerReceiver((uk) f10Var2.f, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), (z00) f10Var2.w, (AudioDeviceInfo) f10Var2.s, f10Var2.m());
                    f10Var2.r = b;
                }
                this.g = b;
            }
        } else {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals((AudioDeviceInfo) f10Var.s)) {
                f10Var.s = audioDeviceInfo;
                Context context3 = (Context) f10Var.b;
                z00 z00Var2 = (z00) f10Var.w;
                List m = f10Var.m();
                gk9 gk9Var = c10.e;
                f10Var.n(c10.b(context3, context3.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), z00Var2, audioDeviceInfo, m));
            }
            f10 f10Var3 = this.h;
            if (!Objects.equals(z00Var, (z00) f10Var3.w)) {
                f10Var3.w = z00Var;
                Context context4 = (Context) f10Var3.b;
                AudioDeviceInfo audioDeviceInfo2 = (AudioDeviceInfo) f10Var3.s;
                List m2 = f10Var3.m();
                gk9 gk9Var2 = c10.e;
                f10Var3.n(c10.b(context4, context4.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), z00Var, audioDeviceInfo2, m2));
            }
        }
        this.g.getClass();
    }

    public final void f() {
        if (this.a == null) {
            return;
        }
        Looper myLooper = Looper.myLooper();
        Looper looper = this.i;
        boolean z = looper == null || looper == myLooper;
        String name = looper == null ? "null" : looper.getThread().getName();
        String name2 = myLooper != null ? myLooper.getThread().getName() : "null";
        if (z) {
            this.i = myLooper;
        } else {
            cub.b(zdf.a("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, name2));
        }
    }
}
