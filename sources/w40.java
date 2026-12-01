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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class w40 implements d10 {
    public static final pkb k = k5f.a(new v40((byte) 0));
    public final Context a;
    public final dk7 b;
    public final lb3 c;
    public final xl6 d;
    public ib6 e;
    public ylb f;
    public d00 g;
    public g00 h;
    public Looper i;
    public Context j;

    public w40(e4d e4dVar) {
        Context context = (Context) e4dVar.b;
        this.a = context;
        lb3 lb3Var = (lb3) e4dVar.c;
        lb3Var.getClass();
        this.c = lb3Var;
        this.b = (dk7) e4dVar.d;
        this.g = (d00) e4dVar.e;
        this.d = context == null ? null : new xl6(this, (byte) 7);
        this.f = ylb.a;
    }

    public final u40 a(c10 c10Var) {
        Context context;
        Context context2;
        try {
            int i = c10Var.h;
            int i2 = c10Var.i;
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
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(c10Var.d ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : c10Var.g.b()).setAudioFormat(new AudioFormat.Builder().setSampleRate(c10Var.b).setChannelMask(c10Var.c).setEncoding(c10Var.a).build()).setTransferMode(1).setBufferSizeInBytes(c10Var.f).setSessionId(i);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                sessionId.setOffloadedPlayback(c10Var.e);
            }
            if (i3 >= 34 && context != null) {
                sessionId.setContext(context);
            }
            AudioTrack build = sessionId.build();
            if (build.getState() == 1) {
                return new u40(build, c10Var, this.d, this.f);
            }
            try {
                build.release();
            } catch (Exception unused) {
            }
            throw new a10();
        } catch (IllegalArgumentException | UnsupportedOperationException e) {
            throw new a10(e);
        }
    }

    public final z00 b(y00 y00Var) {
        e(y00Var);
        jq4 jq4Var = (jq4) y00Var.a;
        a00 a00Var = (a00) y00Var.b;
        v00 a = this.c.a(a00Var, jq4Var);
        z00 z00Var = new z00();
        byte b = 0;
        z00Var.d = (byte) 0;
        String str = jq4Var.t;
        int i = jq4Var.Q;
        if (!Objects.equals(str, "audio/raw") ? this.g.c(a00Var, jq4Var) != null : i == 2) {
            b = 2;
        }
        z00Var.d = b;
        boolean z = a.a;
        z00Var.a = z;
        boolean z2 = a.b;
        z00Var.b = z2;
        boolean z3 = a.c;
        z00Var.c = z3;
        if (!z && (z2 || z3)) {
            rmb.g("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
            return null;
        }
        z00 z00Var2 = new z00();
        z00Var2.a = z00Var.a;
        z00Var2.b = z00Var.b;
        z00Var2.c = z00Var.c;
        z00Var2.d = z00Var.d;
        return z00Var2;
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
    public final c10 c(y00 y00Var) {
        char c;
        int i;
        boolean z;
        boolean z2;
        int i2;
        boolean z3;
        int b;
        int i3;
        jq4 jq4Var = (jq4) y00Var.a;
        boolean z4 = y00Var.d;
        a00 a00Var = (a00) y00Var.b;
        e(y00Var);
        String str = jq4Var.t;
        int i4 = jq4Var.O;
        int i5 = jq4Var.N;
        int i6 = jq4Var.P;
        int i7 = jq4Var.Q;
        if (Objects.equals(str, "audio/raw")) {
            y1f.f(mhc.N(i7));
            if (i4 == -1) {
                i4 = mhc.t(i5);
            }
            i = mhc.u(i7) * i5;
            z = false;
            c = 0;
        } else {
            v00 a = z4 ? this.c.a(a00Var, jq4Var) : v00.d;
            if (z4 && a.a) {
                str.getClass();
                int c2 = pj7.c(str, jq4Var.l);
                if (i4 == -1) {
                    i4 = mhc.t(i5);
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
                i2 = jq4Var.k;
                if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr") && i2 == -1) {
                    i2 = 768000;
                }
                y1f.p(AudioTrack.getMinBufferSize(i6, i4, i7) == -2);
                if (i == -1) {
                    i = 1;
                }
                double d = !z2 ? 8.0d : 1.0d;
                this.b.getClass();
                if (c != 0) {
                    z3 = true;
                    b = wve.b(((500000 * i6) * i) / 1000000);
                } else if (c == 1) {
                    z3 = true;
                    int b2 = rqe.b(i7);
                    y1f.p(b2 != -2147483647);
                    b = wve.b((50000000 * b2) / 1000000);
                } else {
                    if (c != 2) {
                        af8.d();
                        return null;
                    }
                    int i8 = i7 == 5 ? 500000 : i7 == 8 ? 1000000 : 250000;
                    if (i2 != -1) {
                        RoundingMode roundingMode = RoundingMode.CEILING;
                        i3 = sve.b(i2, 8);
                    } else {
                        int b3 = rqe.b(i7);
                        y1f.p(b3 != -2147483647);
                        i3 = b3;
                    }
                    z3 = true;
                    b = wve.b((i8 * i3) / 1000000);
                }
                int max = (((Math.max(r5, (int) (b * d)) + i) - 1) / i) * i;
                b10 b10Var = new b10();
                a00 a00Var2 = a00.i;
                b10Var.i = -1;
                b10Var.b = i6;
                b10Var.c = i4;
                b10Var.a = i7;
                b10Var.f = max;
                b10Var.h = y00Var.e;
                b10Var.g = a00Var;
                boolean z5 = z3;
                b10Var.e = c != z5 ? z5 : false;
                b10Var.d = y00Var.g;
                b10Var.j = z2;
                b10Var.k = z;
                b10Var.i = y00Var.f;
                return new c10(b10Var);
            }
            Pair c3 = this.g.c(a00Var, jq4Var);
            if (c3 == null) {
                throw new x00("Unable to configure passthrough for: " + jq4Var);
            }
            i7 = ((Integer) c3.first).intValue();
            i4 = ((Integer) c3.second).intValue();
            c = 2;
            i = -1;
            z = false;
        }
        z2 = false;
        i2 = jq4Var.k;
        if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr")) {
            i2 = 768000;
        }
        y1f.p(AudioTrack.getMinBufferSize(i6, i4, i7) == -2);
        if (i == -1) {
        }
        if (!z2) {
        }
        this.b.getClass();
        if (c != 0) {
        }
        int max2 = (((Math.max(r5, (int) (b * d)) + i) - 1) / i) * i;
        b10 b10Var2 = new b10();
        a00 a00Var22 = a00.i;
        b10Var2.i = -1;
        b10Var2.b = i6;
        b10Var2.c = i4;
        b10Var2.a = i7;
        b10Var2.f = max2;
        b10Var2.h = y00Var.e;
        b10Var2.g = a00Var;
        boolean z52 = z3;
        b10Var2.e = c != z52 ? z52 : false;
        b10Var2.d = y00Var.g;
        b10Var2.j = z2;
        b10Var2.k = z;
        b10Var2.i = y00Var.f;
        return new c10(b10Var2);
    }

    public final void d() {
        mta mtaVar;
        ib6 ib6Var = this.e;
        if (ib6Var != null) {
            ib6Var.d();
        }
        g00 g00Var = this.h;
        if (g00Var != null) {
            Context context = (Context) g00Var.b;
            if (g00Var.a) {
                g00Var.r = null;
                t00.e(context).unregisterAudioDeviceCallback((e00) g00Var.e);
                if (Build.VERSION.SDK_INT >= 32 && (mtaVar = (mta) g00Var.n) != null) {
                    mtaVar.e();
                    g00Var.n = null;
                }
                context.unregisterReceiver((zj) g00Var.f);
                f00 f00Var = (f00) g00Var.h;
                if (f00Var != null) {
                    f00Var.a.unregisterContentObserver(f00Var);
                }
                g00Var.a = false;
            }
        }
    }

    public final void e(y00 y00Var) {
        d00 b;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) y00Var.c;
        a00 a00Var = (a00) y00Var.b;
        f();
        g00 g00Var = this.h;
        if (g00Var == null) {
            Context context = this.a;
            if (context != null) {
                g00 g00Var2 = new g00(context, new m0(this, (byte) 24), a00Var, audioDeviceInfo);
                this.h = g00Var2;
                Handler handler = (Handler) g00Var2.d;
                Context context2 = (Context) g00Var2.b;
                if (g00Var2.a) {
                    b = (d00) g00Var2.r;
                    b.getClass();
                } else {
                    g00Var2.a = true;
                    f00 f00Var = (f00) g00Var2.h;
                    if (f00Var != null) {
                        f00Var.a.registerContentObserver(f00Var.b, false, f00Var);
                    }
                    t00.e(context2).registerAudioDeviceCallback((e00) g00Var2.e, handler);
                    if (Build.VERSION.SDK_INT >= 32 && ((mta) g00Var2.n) == null) {
                        g00Var2.n = new mta(context2, new rz(g00Var2, (byte) 3), Boolean.valueOf(mhc.Q(context2)));
                    }
                    b = d00.b(context2, context2.registerReceiver((zj) g00Var2.f, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), (a00) g00Var2.w, (AudioDeviceInfo) g00Var2.s, g00Var2.m());
                    g00Var2.r = b;
                }
                this.g = b;
            }
        } else {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals((AudioDeviceInfo) g00Var.s)) {
                g00Var.s = audioDeviceInfo;
                Context context3 = (Context) g00Var.b;
                a00 a00Var2 = (a00) g00Var.w;
                List m = g00Var.m();
                de9 de9Var = d00.e;
                g00Var.n(d00.b(context3, context3.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), a00Var2, audioDeviceInfo, m));
            }
            g00 g00Var3 = this.h;
            if (!Objects.equals(a00Var, (a00) g00Var3.w)) {
                g00Var3.w = a00Var;
                Context context4 = (Context) g00Var3.b;
                AudioDeviceInfo audioDeviceInfo2 = (AudioDeviceInfo) g00Var3.s;
                List m2 = g00Var3.m();
                de9 de9Var2 = d00.e;
                g00Var3.n(d00.b(context4, context4.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), a00Var, audioDeviceInfo2, m2));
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
            rmb.g(c5f.a("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, name2));
        }
    }
}
