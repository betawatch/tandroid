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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class zw6 implements uj {
    public k74 F;
    public jp G;
    public jp H;
    public jp I;
    public jq4 J;
    public jq4 K;
    public jq4 L;
    public boolean M;
    public byte N;
    public boolean O;
    public int P;
    public int Q;
    public int R;
    public boolean S;
    public final Context a;
    public final td3 c;
    public final PlaybackSession d;
    public String s;
    public PlaybackMetrics.Builder w;
    public byte x;
    public final Executor b = be0.a();
    public final dxb f = new dxb();
    public final bxb h = new bxb();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte E = 0;

    public zw6(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        td3 td3Var = new td3();
        this.c = td3Var;
        td3Var.d = this;
    }

    public static zw6 b(Context context) {
        MediaMetricsManager mediaMetricsManager = (MediaMetricsManager) context.getSystemService("media_metrics");
        if (mediaMetricsManager == null) {
            return null;
        }
        return new zw6(context, mediaMetricsManager.createPlaybackSession());
    }

    public final boolean a(jp jpVar) {
        String str;
        if (jpVar == null) {
            return false;
        }
        String str2 = (String) jpVar.d;
        td3 td3Var = this.c;
        synchronized (td3Var) {
            str = td3Var.f;
        }
        return str2.equals(str);
    }

    public final void c() {
        PlaybackMetrics.Builder builder = this.w;
        if (builder != null && this.S) {
            builder.setAudioUnderrunCount(this.R);
            this.w.setVideoFramesDropped(this.P);
            this.w.setVideoFramesPlayed(this.Q);
            Long l = (Long) this.n.get(this.s);
            this.w.setNetworkTransferDurationMillis(l == null ? 0L : l.longValue());
            Long l2 = (Long) this.r.get(this.s);
            this.w.setNetworkBytesRead(l2 == null ? 0L : l2.longValue());
            this.w.setStreamSource((l2 == null || l2.longValue() <= 0) ? 0 : 1);
            final PlaybackMetrics build = this.w.build();
            this.b.execute(new Runnable() { // from class: xw6
                @Override // java.lang.Runnable
                public final void run() {
                    zw6.this.e(build);
                }
            });
        }
        this.w = null;
        this.s = null;
        this.R = 0;
        this.P = 0;
        this.Q = 0;
        this.J = null;
        this.K = null;
        this.L = null;
        this.S = false;
    }

    public final LogSessionId d() {
        return this.d.getSessionId();
    }

    public final /* synthetic */ void e(PlaybackMetrics playbackMetrics) {
        this.d.reportPlaybackMetrics(playbackMetrics);
    }

    public final /* synthetic */ void f(NetworkEvent networkEvent) {
        this.d.reportNetworkEvent(networkEvent);
    }

    public final /* synthetic */ void g(PlaybackErrorEvent playbackErrorEvent) {
        this.d.reportPlaybackErrorEvent(playbackErrorEvent);
    }

    @Override // uj
    public final void h(mw6 mw6Var) {
        this.N = mw6Var.a;
    }

    public final /* synthetic */ void i(PlaybackStateEvent playbackStateEvent) {
        this.d.reportPlaybackStateEvent(playbackStateEvent);
    }

    @Override // uj
    public final void j(va3 va3Var) {
        this.P += va3Var.g;
        this.Q += va3Var.e;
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
    /* JADX WARN: Type inference failed for: r9v16, types: [jp] */
    /* JADX WARN: Type inference failed for: r9v18 */
    @Override // uj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(y74 y74Var, t07 t07Var) {
        boolean z;
        int i;
        byte b;
        byte b2;
        byte b3;
        byte b4;
        byte b5;
        byte b6;
        e59 e59Var;
        e59 e59Var2;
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
        jq4 jq4Var;
        os3 os3Var;
        int i4;
        if (((jm4) t07Var.b).a.size() == 0) {
            return;
        }
        for (int i5 = 0; i5 < ((jm4) t07Var.b).a.size(); i5++) {
            int a = ((jm4) t07Var.b).a(i5);
            tj tjVar = (tj) ((SparseArray) t07Var.c).get(a);
            tjVar.getClass();
            td3 td3Var = this.c;
            if (a == 0) {
                synchronized (td3Var) {
                    td3Var.d.getClass();
                    exb exbVar = td3Var.e;
                    td3Var.e = tjVar.b;
                    Iterator it = td3Var.c.values().iterator();
                    while (it.hasNext()) {
                        sd3 sd3Var = (sd3) it.next();
                        if (!sd3Var.b(exbVar, td3Var.e) || sd3Var.a(tjVar)) {
                            it.remove();
                            if (sd3Var.a.equals(td3Var.f)) {
                                td3Var.a(sd3Var);
                            }
                            if (sd3Var.e) {
                                td3Var.d.p(tjVar, sd3Var.a);
                            }
                        }
                    }
                    td3Var.e(tjVar);
                }
            } else if (a == 11) {
                td3Var.g(tjVar, this.x);
            } else {
                td3Var.f(tjVar);
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (t07Var.z(0)) {
            tj tjVar2 = (tj) ((SparseArray) t07Var.c).get(0);
            tjVar2.getClass();
            if (this.w != null) {
                m(tjVar2.b, tjVar2.d);
            }
        }
        if (t07Var.z(2) && this.w != null) {
            mr5 listIterator = y74Var.f0().a.listIterator(0);
            loop2: while (true) {
                if (!listIterator.hasNext()) {
                    os3Var = null;
                    break;
                }
                j7c j7cVar = (j7c) listIterator.next();
                for (int i6 = 0; i6 < j7cVar.a; i6++) {
                    if (j7cVar.e[i6] && (os3Var = j7cVar.b.d[i6].x) != null) {
                        break loop2;
                    }
                }
            }
            if (os3Var != null) {
                PlaybackMetrics.Builder builder = this.w;
                String str = mhc.a;
                int i7 = 0;
                while (true) {
                    if (i7 >= os3Var.d) {
                        i4 = 1;
                        break;
                    }
                    UUID uuid = os3Var.a[i7].b;
                    if (uuid.equals(a61.e)) {
                        i4 = 3;
                        break;
                    } else if (uuid.equals(a61.f)) {
                        i4 = 2;
                        break;
                    } else {
                        if (uuid.equals(a61.d)) {
                            i4 = 6;
                            break;
                        }
                        i7++;
                    }
                }
                builder.setDrmType(i4);
            }
        }
        if (t07Var.z(1011)) {
            this.R++;
        }
        k74 k74Var = this.F;
        if (k74Var == null) {
            b2 = 4;
            i3 = 2;
            b6 = 13;
            b = 8;
            b3 = 7;
            b4 = 6;
            b5 = 9;
        } else {
            int i8 = k74Var.a;
            Context context = this.a;
            boolean z2 = this.N == 4;
            if (i8 == 1001) {
                e59Var = new e59(20, 0, (byte) 1);
            } else {
                if (k74Var instanceof k74) {
                    z = k74Var.d == 1;
                    i = k74Var.n;
                } else {
                    z = false;
                    i = 0;
                }
                Throwable cause = k74Var.getCause();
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
                            e59Var = new e59(35, 0, (byte) 1);
                        } else if (i == 3) {
                            e59Var = new e59(15, 0, (byte) 1);
                        } else if (i == 2) {
                            e59Var = new e59(23, 0, (byte) 1);
                        }
                        b6 = 13;
                        final PlaybackErrorEvent build = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(e59Var.b).setSubErrorCode(e59Var.c).setException(k74Var).build();
                        this.b.execute(new Runnable() { // from class: ww6
                            @Override // java.lang.Runnable
                            public final void run() {
                                zw6.this.g(build);
                            }
                        });
                        this.S = true;
                        this.F = null;
                        i3 = 2;
                    }
                    if (cause instanceof tp6) {
                        b6 = 13;
                        e59Var2 = new e59(13, mhc.B(((tp6) cause).d), (byte) 1);
                    } else {
                        b6 = 13;
                        if (cause instanceof rp6) {
                            e59Var = new e59(14, ((rp6) cause).a, (byte) 1);
                        } else if (cause instanceof OutOfMemoryError) {
                            e59Var = new e59(14, 0, (byte) 1);
                        } else if (cause instanceof d40) {
                            e59Var = new e59(17, 0, (byte) 1);
                        } else if (cause instanceof g40) {
                            e59Var2 = new e59(18, ((g40) cause).a, (byte) 1);
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            int errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            switch (mhc.A(errorCode)) {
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
                            e59Var2 = new e59(i9, errorCode, (byte) 1);
                        } else {
                            e59Var = new e59(22, 0, (byte) 1);
                        }
                        final PlaybackErrorEvent build2 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(e59Var.b).setSubErrorCode(e59Var.c).setException(k74Var).build();
                        this.b.execute(new Runnable() { // from class: ww6
                            @Override // java.lang.Runnable
                            public final void run() {
                                zw6.this.g(build2);
                            }
                        });
                        this.S = true;
                        this.F = null;
                        i3 = 2;
                    }
                    e59Var = e59Var2;
                    final PlaybackErrorEvent build22 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(e59Var.b).setSubErrorCode(e59Var.c).setException(k74Var).build();
                    this.b.execute(new Runnable() { // from class: ww6
                        @Override // java.lang.Runnable
                        public final void run() {
                            zw6.this.g(build22);
                        }
                    });
                    this.S = true;
                    this.F = null;
                    i3 = 2;
                } else if (cause instanceof nl5) {
                    e59Var = new e59(5, ((nl5) cause).c, (byte) 1);
                } else {
                    if ((cause instanceof ml5) || (cause instanceof q28)) {
                        b7 = 9;
                        b8 = 7;
                        b9 = 6;
                        b10 = 4;
                        b11 = 8;
                        e59Var = new e59(z2 ? 10 : 11, 0, (byte) 1);
                    } else {
                        boolean z3 = cause instanceof ll5;
                        if (z3 || (cause instanceof pdc)) {
                            b7 = 9;
                            if (cx2.g(context).h() == 1) {
                                e59Var = new e59(3, 0, (byte) 1);
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    e59Var = new e59(6, 0, (byte) 1);
                                    b5 = 9;
                                    b4 = 6;
                                    b6 = 13;
                                    b = 8;
                                    b2 = 4;
                                    b3 = 7;
                                } else {
                                    b9 = 6;
                                    if (cause2 instanceof SocketTimeoutException) {
                                        e59Var = new e59(7, 0, (byte) 1);
                                        b5 = 9;
                                        b3 = 7;
                                        b4 = 6;
                                        b6 = 13;
                                        b = 8;
                                        b2 = 4;
                                    } else {
                                        b8 = 7;
                                        if (z3 && ((ll5) cause).b == 1) {
                                            e59Var = new e59(4, 0, (byte) 1);
                                            b5 = 9;
                                            b3 = 7;
                                            b4 = 6;
                                            b2 = 4;
                                            b6 = 13;
                                            b = 8;
                                        } else {
                                            b10 = 4;
                                            b11 = 8;
                                            e59Var = new e59(8, 0, (byte) 1);
                                        }
                                    }
                                }
                                final PlaybackErrorEvent build222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(e59Var.b).setSubErrorCode(e59Var.c).setException(k74Var).build();
                                this.b.execute(new Runnable() { // from class: ww6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        zw6.this.g(build222);
                                    }
                                });
                                this.S = true;
                                this.F = null;
                                i3 = 2;
                            }
                        } else if (i8 == 1002) {
                            e59Var = new e59(21, 0, (byte) 1);
                        } else if (cause instanceof ps3) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                int B = mhc.B(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                switch (mhc.A(B)) {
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
                                e59Var = new e59(i2, B, (byte) 1);
                            } else {
                                e59Var = cause3 instanceof MediaDrmResetException ? new e59(27, 0, (byte) 1) : cause3 instanceof NotProvisionedException ? new e59(24, 0, (byte) 1) : cause3 instanceof DeniedByServerException ? new e59(29, 0, (byte) 1) : cause3 instanceof lfc ? new e59(23, 0, (byte) 1) : cause3 instanceof ac3 ? new e59(28, 0, (byte) 1) : new e59(30, 0, (byte) 1);
                            }
                        } else if ((cause instanceof sc4) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            cause4.getClass();
                            Throwable cause5 = cause4.getCause();
                            e59Var = ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? new e59(32, 0, (byte) 1) : new e59(31, 0, (byte) 1);
                        } else {
                            b7 = 9;
                            e59Var = new e59(9, 0, (byte) 1);
                        }
                        b5 = b7;
                        b6 = 13;
                        b = 8;
                        b2 = 4;
                        b3 = 7;
                        b4 = 6;
                        final PlaybackErrorEvent build2222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(e59Var.b).setSubErrorCode(e59Var.c).setException(k74Var).build();
                        this.b.execute(new Runnable() { // from class: ww6
                            @Override // java.lang.Runnable
                            public final void run() {
                                zw6.this.g(build2222);
                            }
                        });
                        this.S = true;
                        this.F = null;
                        i3 = 2;
                    }
                    b5 = b7;
                    b3 = b8;
                    b4 = b9;
                    b2 = b10;
                    b = b11;
                    b6 = 13;
                    final PlaybackErrorEvent build22222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(e59Var.b).setSubErrorCode(e59Var.c).setException(k74Var).build();
                    this.b.execute(new Runnable() { // from class: ww6
                        @Override // java.lang.Runnable
                        public final void run() {
                            zw6.this.g(build22222);
                        }
                    });
                    this.S = true;
                    this.F = null;
                    i3 = 2;
                }
            }
            b6 = 13;
            b = 8;
            b2 = 4;
            b3 = 7;
            b4 = 6;
            b5 = 9;
            final PlaybackErrorEvent build222222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(e59Var.b).setSubErrorCode(e59Var.c).setException(k74Var).build();
            this.b.execute(new Runnable() { // from class: ww6
                @Override // java.lang.Runnable
                public final void run() {
                    zw6.this.g(build222222);
                }
            });
            this.S = true;
            this.F = null;
            i3 = 2;
        }
        if (t07Var.z(i3)) {
            k7c f0 = y74Var.f0();
            boolean a2 = f0.a(i3);
            boolean a3 = f0.a(1);
            boolean a4 = f0.a(3);
            if (a2 || a3 || a4) {
                if (a2) {
                    b12 = b2;
                    jq4Var = null;
                } else {
                    jq4Var = null;
                    if (Objects.equals(this.J, null)) {
                        b12 = b2;
                    } else {
                        int i10 = this.J == null ? 1 : 0;
                        this.J = null;
                        b12 = b2;
                        q(1, elapsedRealtime, null, i10);
                    }
                }
                if (!a3 && !Objects.equals(this.K, jq4Var)) {
                    int i11 = this.K == null ? 1 : 0;
                    this.K = jq4Var;
                    q(0, elapsedRealtime, jq4Var, i11);
                }
                if (!a4 && !Objects.equals(this.L, jq4Var)) {
                    int i12 = this.L == null ? 1 : 0;
                    this.L = jq4Var;
                    q(2, elapsedRealtime, jq4Var, i12);
                }
                r9 = jq4Var;
                if (a(this.G)) {
                    jp jpVar = this.G;
                    jq4 jq4Var2 = (jq4) jpVar.c;
                    if (jq4Var2.B != -1) {
                        int i13 = jpVar.b;
                        if (!Objects.equals(this.J, jq4Var2)) {
                            int i14 = (this.J == null && i13 == 0) ? 1 : i13;
                            this.J = jq4Var2;
                            q(1, elapsedRealtime, jq4Var2, i14);
                        }
                        this.G = r9;
                    }
                }
                if (a(this.H)) {
                    jp jpVar2 = this.H;
                    jq4 jq4Var3 = (jq4) jpVar2.c;
                    int i15 = jpVar2.b;
                    if (!Objects.equals(this.K, jq4Var3)) {
                        int i16 = (this.K == null && i15 == 0) ? 1 : i15;
                        this.K = jq4Var3;
                        q(0, elapsedRealtime, jq4Var3, i16);
                    }
                    this.H = r9;
                }
                if (a(this.I)) {
                    jp jpVar3 = this.I;
                    jq4 jq4Var4 = (jq4) jpVar3.c;
                    int i17 = jpVar3.b;
                    if (!Objects.equals(this.L, jq4Var4)) {
                        int i18 = (this.L == null && i17 == 0) ? 1 : i17;
                        this.L = jq4Var4;
                        q(2, elapsedRealtime, jq4Var4, i18);
                    }
                    this.I = r9;
                }
                switch (cx2.g(this.a).h()) {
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
                if (b13 != this.E) {
                    this.E = b13;
                    final NetworkEvent build3 = new NetworkEvent.Builder().setNetworkType(b13).setTimeSinceCreatedMillis(elapsedRealtime - this.e).build();
                    this.b.execute(new Runnable() { // from class: vw6
                        @Override // java.lang.Runnable
                        public final void run() {
                            zw6.this.f(build3);
                        }
                    });
                }
                if (y74Var.h() != 2) {
                    this.M = false;
                }
                if (y74Var.U() != null) {
                    this.O = false;
                    b14 = 10;
                } else {
                    b14 = 10;
                    if (t07Var.z(10)) {
                        this.O = true;
                    }
                }
                int h = y74Var.h();
                if (!this.M) {
                    b6 = 5;
                } else if (!this.O) {
                    if (h == b12) {
                        b6 = 11;
                    } else {
                        b6 = 12;
                        if (h == 2) {
                            byte b15 = this.y;
                            if (b15 == 0 || b15 == 2 || b15 == 12) {
                                b6 = 2;
                            } else if (y74Var.s()) {
                                if (y74Var.v0() == 0) {
                                    b6 = b4;
                                }
                                b6 = b14;
                            } else {
                                b6 = b3;
                            }
                        } else {
                            b14 = 3;
                            if (h == 3) {
                                if (y74Var.s()) {
                                    if (y74Var.v0() != 0) {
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
                    this.S = true;
                    final PlaybackStateEvent build4 = new PlaybackStateEvent.Builder().setState(this.y).setTimeSinceCreatedMillis(elapsedRealtime - this.e).build();
                    this.b.execute(new Runnable() { // from class: yw6
                        @Override // java.lang.Runnable
                        public final void run() {
                            zw6.this.i(build4);
                        }
                    });
                }
                if (t07Var.z(1028)) {
                    return;
                }
                td3 td3Var2 = this.c;
                tj tjVar3 = (tj) ((SparseArray) t07Var.c).get(1028);
                tjVar3.getClass();
                td3Var2.b(tjVar3);
                return;
            }
        }
        b12 = b2;
        r9 = 0;
        if (a(this.G)) {
        }
        if (a(this.H)) {
        }
        if (a(this.I)) {
        }
        switch (cx2.g(this.a).h()) {
        }
        if (b13 != this.E) {
        }
        if (y74Var.h() != 2) {
        }
        if (y74Var.U() != null) {
        }
        int h2 = y74Var.h();
        if (!this.M) {
        }
        if (this.y != b6) {
        }
        if (t07Var.z(1028)) {
        }
    }

    public final /* synthetic */ void l(TrackChangeEvent trackChangeEvent) {
        this.d.reportTrackChangeEvent(trackChangeEvent);
    }

    public final void m(exb exbVar, y27 y27Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (y27Var == null || (b = exbVar.b(y27Var.a)) == -1) {
            return;
        }
        bxb bxbVar = this.h;
        int i = 0;
        exbVar.f(b, bxbVar, false);
        int i2 = bxbVar.c;
        dxb dxbVar = this.f;
        exbVar.n(i2, dxbVar);
        dw6 dw6Var = dxbVar.b.b;
        if (dw6Var != null) {
            int M = mhc.M(dw6Var.a, dw6Var.b);
            i = M != 0 ? M != 1 ? M != 2 ? 1 : 4 : 5 : 3;
        }
        builder.setStreamType(i);
        if (dxbVar.l != -9223372036854775807L && !dxbVar.j && !dxbVar.h && !dxbVar.a()) {
            builder.setMediaDurationMillis(mhc.i0(dxbVar.l));
        }
        builder.setPlaybackType(dxbVar.a() ? 2 : 1);
        this.S = true;
    }

    @Override // uj
    public final void n(tj tjVar, int i, long j) {
        y27 y27Var = tjVar.d;
        if (y27Var != null) {
            String d = this.c.d(tjVar.b, y27Var);
            HashMap hashMap = this.r;
            Long l = (Long) hashMap.get(d);
            HashMap hashMap2 = this.n;
            Long l2 = (Long) hashMap2.get(d);
            hashMap.put(d, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            hashMap2.put(d, Long.valueOf((l2 != null ? l2.longValue() : 0L) + i));
        }
    }

    public final void o(tj tjVar, String str) {
        y27 y27Var = tjVar.d;
        if (y27Var == null || !y27Var.c()) {
            c();
            this.s = str;
            this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
            m(tjVar.b, y27Var);
        }
    }

    public final void p(tj tjVar, String str) {
        y27 y27Var = tjVar.d;
        if ((y27Var == null || !y27Var.c()) && str.equals(this.s)) {
            c();
        }
        this.n.remove(str);
        this.r.remove(str);
    }

    public final void q(int i, long j, jq4 jq4Var, int i2) {
        int i3;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (jq4Var != null) {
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
            String str = jq4Var.s;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = jq4Var.t;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = jq4Var.l;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i4 = jq4Var.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = jq4Var.A;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = jq4Var.B;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = jq4Var.N;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = jq4Var.P;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str4 = jq4Var.d;
            if (str4 != null) {
                String str5 = mhc.a;
                String[] split = str4.split("-", -1);
                Pair create = Pair.create(split[0], split.length >= 2 ? split[1] : null);
                timeSinceCreatedMillis.setLanguage((String) create.first);
                Object obj = create.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = jq4Var.F;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.S = true;
        final TrackChangeEvent build = timeSinceCreatedMillis.build();
        this.b.execute(new Runnable() { // from class: uw6
            @Override // java.lang.Runnable
            public final void run() {
                zw6.this.l(build);
            }
        });
    }

    @Override // uj
    public final void s(nlc nlcVar) {
        jp jpVar = this.G;
        if (jpVar != null) {
            jq4 jq4Var = (jq4) jpVar.c;
            if (jq4Var.B == -1) {
                iq4 a = jq4Var.a();
                a.z = nlcVar.a;
                a.A = nlcVar.b;
                this.G = new jp(new jq4(a), jpVar.b, (String) jpVar.d);
            }
        }
    }

    @Override // uj
    public final void u(k74 k74Var) {
        this.F = k74Var;
    }

    @Override // uj
    public final void w(tj tjVar, mw6 mw6Var) {
        y27 y27Var = tjVar.d;
        if (y27Var != null) {
            jq4 jq4Var = mw6Var.c;
            jq4Var.getClass();
            int i = mw6Var.d;
            exb exbVar = tjVar.b;
            y27Var.getClass();
            jp jpVar = new jp(jq4Var, i, this.c.d(exbVar, y27Var));
            int i2 = mw6Var.b;
            if (i2 != 0) {
                if (i2 == 1) {
                    this.H = jpVar;
                    return;
                } else if (i2 != 2) {
                    if (i2 != 3) {
                        return;
                    }
                    this.I = jpVar;
                    return;
                }
            }
            this.G = jpVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // uj
    public final void y(tj tjVar, int i) {
        if (i == 1) {
            this.M = true;
        }
        this.x = i;
    }

    @Override // uj
    public final void onRenderedFirstFrame(tj tjVar) {
    }

    @Override // uj
    public final void onSeekStarted(tj tjVar) {
    }
}
