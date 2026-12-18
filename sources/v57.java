// default package

import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import android.util.SparseArray;
import j$.util.Objects;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class v57 implements qk {
    public dc4 I;
    public lq J;
    public lq K;
    public lq L;
    public ew4 M;
    public ew4 N;
    public ew4 O;
    public boolean P;
    public byte Q;
    public boolean R;
    public int S;
    public int T;
    public int U;
    public boolean V;
    public final Context a;
    public final fh3 c;
    public final PlaybackSession d;
    public String s;
    public PlaybackMetrics.Builder w;
    public byte x;
    public final Executor b = lf0.a();
    public final tac f = new tac();
    public final rac h = new rac();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte H = 0;

    public v57(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        fh3 fh3Var = new fh3();
        this.c = fh3Var;
        fh3Var.d = this;
    }

    public static v57 c(Context context) {
        MediaMetricsManager g = nn6.g(context.getSystemService("media_metrics"));
        if (g == null) {
            return null;
        }
        return new v57(context, g.createPlaybackSession());
    }

    @Override // qk
    public final void a(k57 k57Var) {
        this.Q = k57Var.a;
    }

    public final boolean b(lq lqVar) {
        String str;
        if (lqVar == null) {
            return false;
        }
        String str2 = (String) lqVar.d;
        fh3 fh3Var = this.c;
        synchronized (fh3Var) {
            str = fh3Var.f;
        }
        return str2.equals(str);
    }

    public final void d() {
        PlaybackMetrics.Builder builder = this.w;
        if (builder != null && this.V) {
            builder.setAudioUnderrunCount(this.U);
            this.w.setVideoFramesDropped(this.S);
            this.w.setVideoFramesPlayed(this.T);
            Long l = (Long) this.n.get(this.s);
            this.w.setNetworkTransferDurationMillis(l == null ? 0L : l.longValue());
            Long l2 = (Long) this.r.get(this.s);
            this.w.setNetworkBytesRead(l2 == null ? 0L : l2.longValue());
            this.w.setStreamSource((l2 == null || l2.longValue() <= 0) ? 0 : 1);
            final PlaybackMetrics build = this.w.build();
            this.b.execute(new Runnable() { // from class: t57
                @Override // java.lang.Runnable
                public final void run() {
                    v57.this.f(build);
                }
            });
        }
        this.w = null;
        this.s = null;
        this.U = 0;
        this.S = 0;
        this.T = 0;
        this.M = null;
        this.N = null;
        this.O = null;
        this.V = false;
    }

    public final LogSessionId e() {
        return this.d.getSessionId();
    }

    public final /* synthetic */ void f(PlaybackMetrics playbackMetrics) {
        this.d.reportPlaybackMetrics(playbackMetrics);
    }

    public final /* synthetic */ void g(NetworkEvent networkEvent) {
        this.d.reportNetworkEvent(networkEvent);
    }

    public final /* synthetic */ void h(PlaybackErrorEvent playbackErrorEvent) {
        this.d.reportPlaybackErrorEvent(playbackErrorEvent);
    }

    @Override // qk
    public final void i(ud3 ud3Var) {
        this.S += ud3Var.g;
        this.T += ud3Var.e;
    }

    public final /* synthetic */ void j(PlaybackStateEvent playbackStateEvent) {
        this.d.reportPlaybackStateEvent(playbackStateEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x05cc  */
    /* JADX WARN: Removed duplicated region for block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0540  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0506  */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16, types: [lq] */
    /* JADX WARN: Type inference failed for: r9v18 */
    @Override // qk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(vc4 vc4Var, o97 o97Var) {
        boolean z;
        int i;
        byte b;
        byte b2;
        byte b3;
        byte b4;
        byte b5;
        byte b6;
        mg9 mg9Var;
        mg9 mg9Var2;
        byte b7;
        byte b8;
        byte b9;
        byte b10;
        byte b11;
        int i2;
        int i3;
        byte b12;
        ?? r9;
        byte b13;
        byte b14;
        ew4 ew4Var;
        vw3 vw3Var;
        int i4;
        if (((bs4) o97Var.a).a.size() == 0) {
            return;
        }
        for (int i5 = 0; i5 < ((bs4) o97Var.a).a.size(); i5++) {
            int a = ((bs4) o97Var.a).a(i5);
            pk pkVar = (pk) ((SparseArray) o97Var.b).get(a);
            pkVar.getClass();
            fh3 fh3Var = this.c;
            if (a == 0) {
                synchronized (fh3Var) {
                    fh3Var.d.getClass();
                    uac uacVar = fh3Var.e;
                    fh3Var.e = pkVar.b;
                    Iterator it = fh3Var.c.values().iterator();
                    while (it.hasNext()) {
                        eh3 eh3Var = (eh3) it.next();
                        if (!eh3Var.b(uacVar, fh3Var.e) || eh3Var.a(pkVar)) {
                            it.remove();
                            if (eh3Var.a.equals(fh3Var.f)) {
                                fh3Var.a(eh3Var);
                            }
                            if (eh3Var.e) {
                                fh3Var.d.q(pkVar, eh3Var.a);
                            }
                        }
                    }
                    fh3Var.e(pkVar);
                }
            } else if (a == 11) {
                fh3Var.g(pkVar, this.x);
            } else {
                fh3Var.f(pkVar);
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (o97Var.u(0)) {
            pk pkVar2 = (pk) ((SparseArray) o97Var.b).get(0);
            pkVar2.getClass();
            if (this.w != null) {
                n(pkVar2.b, pkVar2.d);
            }
        }
        if (o97Var.u(2) && this.w != null) {
            xu4 listIterator = vc4Var.f0().a.listIterator(0);
            loop2: while (true) {
                if (!listIterator.hasNext()) {
                    vw3Var = null;
                    break;
                }
                xkc xkcVar = (xkc) listIterator.next();
                for (int i6 = 0; i6 < xkcVar.a; i6++) {
                    if (xkcVar.e[i6] && (vw3Var = xkcVar.b.d[i6].x) != null) {
                        break loop2;
                    }
                }
            }
            if (vw3Var != null) {
                PlaybackMetrics.Builder builder = this.w;
                String str = ovc.a;
                int i7 = 0;
                while (true) {
                    if (i7 >= vw3Var.d) {
                        i4 = 1;
                        break;
                    }
                    UUID uuid = vw3Var.a[i7].b;
                    if (uuid.equals(r71.e)) {
                        i4 = 3;
                        break;
                    } else if (uuid.equals(r71.f)) {
                        i4 = 2;
                        break;
                    } else {
                        if (uuid.equals(r71.d)) {
                            i4 = 6;
                            break;
                        }
                        i7++;
                    }
                }
                builder.setDrmType(i4);
            }
        }
        if (o97Var.u(1011)) {
            this.U++;
        }
        dc4 dc4Var = this.I;
        if (dc4Var == null) {
            b2 = 4;
            i3 = 2;
            b6 = 13;
            b = 8;
            b3 = 7;
            b4 = 6;
            b5 = 9;
        } else {
            int i8 = dc4Var.a;
            Context context = this.a;
            boolean z2 = this.Q == 4;
            if (i8 == 1001) {
                mg9Var = new mg9(20, 0, (byte) 1);
            } else {
                if (dc4Var instanceof dc4) {
                    z = dc4Var.d == 1;
                    i = dc4Var.n;
                } else {
                    z = false;
                    i = 0;
                }
                Throwable cause = dc4Var.getCause();
                cause.getClass();
                if (!(cause instanceof IOException)) {
                    int i9 = 28;
                    b = 8;
                    b2 = 4;
                    b3 = 7;
                    b4 = 6;
                    b5 = 9;
                    if (z) {
                        if (i == 0 || i == 1) {
                            mg9Var = new mg9(35, 0, (byte) 1);
                        } else if (i == 3) {
                            mg9Var = new mg9(15, 0, (byte) 1);
                        } else if (i == 2) {
                            mg9Var = new mg9(23, 0, (byte) 1);
                        }
                        b6 = 13;
                        final PlaybackErrorEvent build = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(mg9Var.b).setSubErrorCode(mg9Var.c).setException(dc4Var).build();
                        this.b.execute(new Runnable() { // from class: s57
                            @Override // java.lang.Runnable
                            public final void run() {
                                v57.this.h(build);
                            }
                        });
                        this.V = true;
                        this.I = null;
                        i3 = 2;
                    }
                    if (cause instanceof ez6) {
                        b6 = 13;
                        mg9Var2 = new mg9(13, ovc.D(((ez6) cause).d), (byte) 1);
                    } else {
                        b6 = 13;
                        if (cause instanceof cz6) {
                            mg9Var = new mg9(14, ((cz6) cause).a, (byte) 1);
                        } else if (cause instanceof OutOfMemoryError) {
                            mg9Var = new mg9(14, 0, (byte) 1);
                        } else if (cause instanceof n50) {
                            mg9Var = new mg9(17, 0, (byte) 1);
                        } else if (cause instanceof q50) {
                            mg9Var2 = new mg9(18, ((q50) cause).a, (byte) 1);
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            int errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            switch (ovc.C(errorCode)) {
                                case 6002:
                                    i9 = 24;
                                    break;
                                case 6003:
                                    break;
                                case 6004:
                                    i9 = 25;
                                    break;
                                case 6005:
                                    i9 = 26;
                                    break;
                                default:
                                    i9 = 27;
                                    break;
                            }
                            mg9Var2 = new mg9(i9, errorCode, (byte) 1);
                        } else {
                            mg9Var = new mg9(22, 0, (byte) 1);
                        }
                        final PlaybackErrorEvent build2 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(mg9Var.b).setSubErrorCode(mg9Var.c).setException(dc4Var).build();
                        this.b.execute(new Runnable() { // from class: s57
                            @Override // java.lang.Runnable
                            public final void run() {
                                v57.this.h(build2);
                            }
                        });
                        this.V = true;
                        this.I = null;
                        i3 = 2;
                    }
                    mg9Var = mg9Var2;
                    final PlaybackErrorEvent build22 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(mg9Var.b).setSubErrorCode(mg9Var.c).setException(dc4Var).build();
                    this.b.execute(new Runnable() { // from class: s57
                        @Override // java.lang.Runnable
                        public final void run() {
                            v57.this.h(build22);
                        }
                    });
                    this.V = true;
                    this.I = null;
                    i3 = 2;
                } else if (cause instanceof rt5) {
                    mg9Var = new mg9(5, ((rt5) cause).c, (byte) 1);
                } else {
                    if ((cause instanceof qt5) || (cause instanceof md8)) {
                        b7 = 9;
                        b8 = 7;
                        b9 = 6;
                        b10 = 4;
                        b11 = 8;
                        mg9Var = new mg9(z2 ? 10 : 11, 0, (byte) 1);
                    } else {
                        boolean z3 = cause instanceof pt5;
                        if (z3 || (cause instanceof hrc)) {
                            b7 = 9;
                            if (uz2.g(context).h() == 1) {
                                mg9Var = new mg9(3, 0, (byte) 1);
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    mg9Var = new mg9(6, 0, (byte) 1);
                                    b5 = 9;
                                    b4 = 6;
                                    b6 = 13;
                                    b = 8;
                                    b2 = 4;
                                    b3 = 7;
                                } else {
                                    b9 = 6;
                                    if (cause2 instanceof SocketTimeoutException) {
                                        mg9Var = new mg9(7, 0, (byte) 1);
                                        b5 = 9;
                                        b3 = 7;
                                        b4 = 6;
                                        b6 = 13;
                                        b = 8;
                                        b2 = 4;
                                    } else {
                                        b8 = 7;
                                        if (z3 && ((pt5) cause).b == 1) {
                                            mg9Var = new mg9(4, 0, (byte) 1);
                                            b5 = 9;
                                            b3 = 7;
                                            b4 = 6;
                                            b2 = 4;
                                            b6 = 13;
                                            b = 8;
                                        } else {
                                            b10 = 4;
                                            b11 = 8;
                                            mg9Var = new mg9(8, 0, (byte) 1);
                                        }
                                    }
                                }
                                final PlaybackErrorEvent build222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(mg9Var.b).setSubErrorCode(mg9Var.c).setException(dc4Var).build();
                                this.b.execute(new Runnable() { // from class: s57
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        v57.this.h(build222);
                                    }
                                });
                                this.V = true;
                                this.I = null;
                                i3 = 2;
                            }
                        } else if (i8 == 1002) {
                            mg9Var = new mg9(21, 0, (byte) 1);
                        } else if (cause instanceof ww3) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                int D = ovc.D(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                switch (ovc.C(D)) {
                                    case 6002:
                                        i2 = 24;
                                        break;
                                    case 6003:
                                        i2 = 28;
                                        break;
                                    case 6004:
                                        i2 = 25;
                                        break;
                                    case 6005:
                                        i2 = 26;
                                        break;
                                    default:
                                        i2 = 27;
                                        break;
                                }
                                mg9Var = new mg9(i2, D, (byte) 1);
                            } else {
                                mg9Var = cause3 instanceof MediaDrmResetException ? new mg9(27, 0, (byte) 1) : cause3 instanceof NotProvisionedException ? new mg9(24, 0, (byte) 1) : cause3 instanceof DeniedByServerException ? new mg9(29, 0, (byte) 1) : cause3 instanceof itc ? new mg9(23, 0, (byte) 1) : cause3 instanceof ff3 ? new mg9(28, 0, (byte) 1) : new mg9(30, 0, (byte) 1);
                            }
                        } else if ((cause instanceof ii4) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            cause4.getClass();
                            Throwable cause5 = cause4.getCause();
                            mg9Var = ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? new mg9(32, 0, (byte) 1) : new mg9(31, 0, (byte) 1);
                        } else {
                            b7 = 9;
                            mg9Var = new mg9(9, 0, (byte) 1);
                        }
                        b5 = b7;
                        b6 = 13;
                        b = 8;
                        b2 = 4;
                        b3 = 7;
                        b4 = 6;
                        final PlaybackErrorEvent build2222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(mg9Var.b).setSubErrorCode(mg9Var.c).setException(dc4Var).build();
                        this.b.execute(new Runnable() { // from class: s57
                            @Override // java.lang.Runnable
                            public final void run() {
                                v57.this.h(build2222);
                            }
                        });
                        this.V = true;
                        this.I = null;
                        i3 = 2;
                    }
                    b5 = b7;
                    b3 = b8;
                    b4 = b9;
                    b2 = b10;
                    b = b11;
                    b6 = 13;
                    final PlaybackErrorEvent build22222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(mg9Var.b).setSubErrorCode(mg9Var.c).setException(dc4Var).build();
                    this.b.execute(new Runnable() { // from class: s57
                        @Override // java.lang.Runnable
                        public final void run() {
                            v57.this.h(build22222);
                        }
                    });
                    this.V = true;
                    this.I = null;
                    i3 = 2;
                }
            }
            b6 = 13;
            b = 8;
            b2 = 4;
            b3 = 7;
            b4 = 6;
            b5 = 9;
            final PlaybackErrorEvent build222222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(mg9Var.b).setSubErrorCode(mg9Var.c).setException(dc4Var).build();
            this.b.execute(new Runnable() { // from class: s57
                @Override // java.lang.Runnable
                public final void run() {
                    v57.this.h(build222222);
                }
            });
            this.V = true;
            this.I = null;
            i3 = 2;
        }
        if (o97Var.u(i3)) {
            ykc f0 = vc4Var.f0();
            boolean a2 = f0.a(i3);
            boolean a3 = f0.a(1);
            boolean a4 = f0.a(3);
            if (a2 || a3 || a4) {
                if (a2) {
                    b12 = b2;
                    ew4Var = null;
                } else {
                    ew4Var = null;
                    if (Objects.equals(this.M, null)) {
                        b12 = b2;
                    } else {
                        int i10 = this.M == null ? 1 : 0;
                        this.M = null;
                        b12 = b2;
                        r(1, elapsedRealtime, null, i10);
                    }
                }
                if (!a3 && !Objects.equals(this.N, ew4Var)) {
                    int i11 = this.N == null ? 1 : 0;
                    this.N = ew4Var;
                    r(0, elapsedRealtime, ew4Var, i11);
                }
                if (!a4 && !Objects.equals(this.O, ew4Var)) {
                    int i12 = this.O == null ? 1 : 0;
                    this.O = ew4Var;
                    r(2, elapsedRealtime, ew4Var, i12);
                }
                r9 = ew4Var;
                if (b(this.J)) {
                    lq lqVar = this.J;
                    ew4 ew4Var2 = (ew4) lqVar.c;
                    if (ew4Var2.B != -1) {
                        int i13 = lqVar.b;
                        if (!Objects.equals(this.M, ew4Var2)) {
                            int i14 = (this.M == null && i13 == 0) ? 1 : i13;
                            this.M = ew4Var2;
                            r(1, elapsedRealtime, ew4Var2, i14);
                        }
                        this.J = r9;
                    }
                }
                if (b(this.K)) {
                    lq lqVar2 = this.K;
                    ew4 ew4Var3 = (ew4) lqVar2.c;
                    int i15 = lqVar2.b;
                    if (!Objects.equals(this.N, ew4Var3)) {
                        int i16 = (this.N == null && i15 == 0) ? 1 : i15;
                        this.N = ew4Var3;
                        r(0, elapsedRealtime, ew4Var3, i16);
                    }
                    this.K = r9;
                }
                if (b(this.L)) {
                    lq lqVar3 = this.L;
                    ew4 ew4Var4 = (ew4) lqVar3.c;
                    int i17 = lqVar3.b;
                    if (!Objects.equals(this.O, ew4Var4)) {
                        int i18 = (this.O == null && i17 == 0) ? 1 : i17;
                        this.O = ew4Var4;
                        r(2, elapsedRealtime, ew4Var4, i18);
                    }
                    this.L = r9;
                }
                switch (uz2.g(this.a).h()) {
                    case 0:
                        b13 = 0;
                        break;
                    case 1:
                        b13 = b5;
                        break;
                    case 2:
                        b13 = 2;
                        break;
                    case 3:
                        b13 = b12;
                        break;
                    case 4:
                        b13 = 5;
                        break;
                    case 5:
                        b13 = b4;
                        break;
                    case 6:
                    case 8:
                    default:
                        b13 = 1;
                        break;
                    case 7:
                        b13 = 3;
                        break;
                    case 9:
                        b13 = b;
                        break;
                    case 10:
                        b13 = b3;
                        break;
                }
                if (b13 != this.H) {
                    this.H = b13;
                    final NetworkEvent build3 = new NetworkEvent.Builder().setNetworkType(b13).setTimeSinceCreatedMillis(elapsedRealtime - this.e).build();
                    this.b.execute(new Runnable() { // from class: r57
                        @Override // java.lang.Runnable
                        public final void run() {
                            v57.this.g(build3);
                        }
                    });
                }
                if (vc4Var.h() != 2) {
                    this.P = false;
                }
                if (vc4Var.U() != null) {
                    this.R = false;
                    b14 = 10;
                } else {
                    b14 = 10;
                    if (o97Var.u(10)) {
                        this.R = true;
                    }
                }
                int h = vc4Var.h();
                if (!this.P) {
                    b6 = 5;
                } else if (!this.R) {
                    if (h == b12) {
                        b6 = 11;
                    } else {
                        b6 = 12;
                        if (h == 2) {
                            byte b15 = this.y;
                            if (b15 == 0 || b15 == 2 || b15 == 12) {
                                b6 = 2;
                            } else if (vc4Var.s()) {
                                if (vc4Var.v0() == 0) {
                                    b6 = b4;
                                }
                                b6 = b14;
                            } else {
                                b6 = b3;
                            }
                        } else {
                            b14 = 3;
                            if (h == 3) {
                                if (vc4Var.s()) {
                                    if (vc4Var.v0() != 0) {
                                        b6 = b5;
                                    }
                                    b6 = b14;
                                } else {
                                    b6 = b12;
                                }
                            } else if (h != 1 || this.y == 0) {
                                b6 = this.y;
                            }
                        }
                    }
                }
                if (this.y != b6) {
                    this.y = b6;
                    this.V = true;
                    final PlaybackStateEvent build4 = new PlaybackStateEvent.Builder().setState(this.y).setTimeSinceCreatedMillis(elapsedRealtime - this.e).build();
                    this.b.execute(new Runnable() { // from class: u57
                        @Override // java.lang.Runnable
                        public final void run() {
                            v57.this.j(build4);
                        }
                    });
                }
                if (o97Var.u(1028)) {
                    return;
                }
                fh3 fh3Var2 = this.c;
                pk pkVar3 = (pk) ((SparseArray) o97Var.b).get(1028);
                pkVar3.getClass();
                fh3Var2.b(pkVar3);
                return;
            }
        }
        b12 = b2;
        r9 = 0;
        if (b(this.J)) {
        }
        if (b(this.K)) {
        }
        if (b(this.L)) {
        }
        switch (uz2.g(this.a).h()) {
        }
        if (b13 != this.H) {
        }
        if (vc4Var.h() != 2) {
        }
        if (vc4Var.U() != null) {
        }
        int h2 = vc4Var.h();
        if (!this.P) {
        }
        if (this.y != b6) {
        }
        if (o97Var.u(1028)) {
        }
    }

    public final /* synthetic */ void l(TrackChangeEvent trackChangeEvent) {
        this.d.reportTrackChangeEvent(trackChangeEvent);
    }

    @Override // qk
    public final void m(pk pkVar, int i, long j) {
        sb7 sb7Var = pkVar.d;
        if (sb7Var != null) {
            String d = this.c.d(pkVar.b, sb7Var);
            HashMap hashMap = this.r;
            Long l = (Long) hashMap.get(d);
            HashMap hashMap2 = this.n;
            Long l2 = (Long) hashMap2.get(d);
            hashMap.put(d, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            hashMap2.put(d, Long.valueOf((l2 != null ? l2.longValue() : 0L) + i));
        }
    }

    public final void n(uac uacVar, sb7 sb7Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (sb7Var == null || (b = uacVar.b(sb7Var.a)) == -1) {
            return;
        }
        rac racVar = this.h;
        int i = 0;
        uacVar.f(b, racVar, false);
        int i2 = racVar.c;
        tac tacVar = this.f;
        uacVar.n(i2, tacVar);
        b57 b57Var = tacVar.b.b;
        if (b57Var != null) {
            int O = ovc.O(b57Var.a, b57Var.b);
            i = O != 0 ? O != 1 ? O != 2 ? 1 : 4 : 5 : 3;
        }
        builder.setStreamType(i);
        if (tacVar.l != -9223372036854775807L && !tacVar.j && !tacVar.h && !tacVar.a()) {
            builder.setMediaDurationMillis(ovc.n0(tacVar.l));
        }
        builder.setPlaybackType(tacVar.a() ? 2 : 1);
        this.V = true;
    }

    @Override // qk
    public final void o(b1d b1dVar) {
        lq lqVar = this.J;
        if (lqVar != null) {
            ew4 ew4Var = (ew4) lqVar.c;
            if (ew4Var.B == -1) {
                dw4 a = ew4Var.a();
                a.z = b1dVar.a;
                a.A = b1dVar.b;
                this.J = new lq(new ew4(a), lqVar.b, (String) lqVar.d);
            }
        }
    }

    public final void p(pk pkVar, String str) {
        sb7 sb7Var = pkVar.d;
        if (sb7Var == null || !sb7Var.c()) {
            d();
            this.s = str;
            this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
            n(pkVar.b, sb7Var);
        }
    }

    public final void q(pk pkVar, String str) {
        sb7 sb7Var = pkVar.d;
        if ((sb7Var == null || !sb7Var.c()) && str.equals(this.s)) {
            d();
        }
        this.n.remove(str);
        this.r.remove(str);
    }

    public final void r(int i, long j, ew4 ew4Var, int i2) {
        int i3;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (ew4Var != null) {
            timeSinceCreatedMillis.setTrackState(1);
            if (i2 != 1) {
                i3 = 3;
                if (i2 != 2) {
                    i3 = i2 != 3 ? 1 : 4;
                }
            } else {
                i3 = 2;
            }
            timeSinceCreatedMillis.setTrackChangeReason(i3);
            String str = ew4Var.s;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = ew4Var.t;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = ew4Var.l;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i4 = ew4Var.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = ew4Var.A;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = ew4Var.B;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = ew4Var.N;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = ew4Var.P;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str4 = ew4Var.d;
            if (str4 != null) {
                String str5 = ovc.a;
                String[] split = str4.split("-", -1);
                Pair create = Pair.create(split[0], split.length >= 2 ? split[1] : null);
                timeSinceCreatedMillis.setLanguage((String) create.first);
                Object obj = create.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = ew4Var.F;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.V = true;
        final TrackChangeEvent build = timeSinceCreatedMillis.build();
        this.b.execute(new Runnable() { // from class: q57
            @Override // java.lang.Runnable
            public final void run() {
                v57.this.l(build);
            }
        });
    }

    @Override // qk
    public final void t(dc4 dc4Var) {
        this.I = dc4Var;
    }

    @Override // qk
    public final void v(pk pkVar, k57 k57Var) {
        sb7 sb7Var = pkVar.d;
        if (sb7Var != null) {
            ew4 ew4Var = k57Var.c;
            ew4Var.getClass();
            int i = k57Var.d;
            uac uacVar = pkVar.b;
            sb7Var.getClass();
            lq lqVar = new lq(ew4Var, i, this.c.d(uacVar, sb7Var));
            int i2 = k57Var.b;
            if (i2 != 0) {
                if (i2 == 1) {
                    this.K = lqVar;
                    return;
                } else if (i2 != 2) {
                    if (i2 != 3) {
                        return;
                    }
                    this.L = lqVar;
                    return;
                }
            }
            this.J = lqVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // qk
    public final void x(pk pkVar, int i) {
        if (i == 1) {
            this.P = true;
        }
        this.x = i;
    }

    @Override // qk
    public final void onRenderedFirstFrame(pk pkVar) {
    }

    @Override // qk
    public final void onSeekStarted(pk pkVar) {
    }
}
