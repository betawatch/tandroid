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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class xz6 implements pk {
    public a94 F;
    public kq G;
    public kq H;
    public kq I;
    public fs4 J;
    public fs4 K;
    public fs4 L;
    public boolean M;
    public byte N;
    public boolean O;
    public int P;
    public int Q;
    public int R;
    public boolean S;
    public final Context a;
    public final jf3 c;
    public final PlaybackSession d;
    public String s;
    public PlaybackMetrics.Builder w;
    public byte x;
    public final Executor b = af0.a();
    public final z1c f = new z1c();
    public final x1c h = new x1c();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte E = 0;

    public xz6(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        jf3 jf3Var = new jf3();
        this.c = jf3Var;
        jf3Var.d = this;
    }

    public static xz6 c(Context context) {
        MediaMetricsManager mediaMetricsManager = (MediaMetricsManager) context.getSystemService("media_metrics");
        if (mediaMetricsManager == null) {
            return null;
        }
        return new xz6(context, mediaMetricsManager.createPlaybackSession());
    }

    @Override // pk
    public final void a(lz6 lz6Var) {
        this.N = lz6Var.a;
    }

    public final boolean b(kq kqVar) {
        String str;
        if (kqVar == null) {
            return false;
        }
        String str2 = (String) kqVar.d;
        jf3 jf3Var = this.c;
        synchronized (jf3Var) {
            str = jf3Var.f;
        }
        return str2.equals(str);
    }

    public final void d() {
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
            this.b.execute(new Runnable() { // from class: vz6
                @Override // java.lang.Runnable
                public final void run() {
                    xz6.this.f(build);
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

    @Override // pk
    public final void i(kc3 kc3Var) {
        this.P += kc3Var.g;
        this.Q += kc3Var.e;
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
    /* JADX WARN: Type inference failed for: r9v16, types: [kq] */
    /* JADX WARN: Type inference failed for: r9v18 */
    @Override // pk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(o94 o94Var, r37 r37Var) {
        boolean z;
        int i;
        byte b;
        byte b2;
        byte b3;
        byte b4;
        byte b5;
        byte b6;
        l99 l99Var;
        l99 l99Var2;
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
        fs4 fs4Var;
        eu3 eu3Var;
        int i4;
        if (((fo4) r37Var.b).a.size() == 0) {
            return;
        }
        for (int i5 = 0; i5 < ((fo4) r37Var.b).a.size(); i5++) {
            int a = ((fo4) r37Var.b).a(i5);
            ok okVar = (ok) ((SparseArray) r37Var.c).get(a);
            okVar.getClass();
            jf3 jf3Var = this.c;
            if (a == 0) {
                synchronized (jf3Var) {
                    jf3Var.d.getClass();
                    a2c a2cVar = jf3Var.e;
                    jf3Var.e = okVar.b;
                    Iterator it = jf3Var.c.values().iterator();
                    while (it.hasNext()) {
                        if3 if3Var = (if3) it.next();
                        if (!if3Var.b(a2cVar, jf3Var.e) || if3Var.a(okVar)) {
                            it.remove();
                            if (if3Var.a.equals(jf3Var.f)) {
                                jf3Var.a(if3Var);
                            }
                            if (if3Var.e) {
                                jf3Var.d.p(okVar, if3Var.a);
                            }
                        }
                    }
                    jf3Var.e(okVar);
                }
            } else if (a == 11) {
                jf3Var.g(okVar, this.x);
            } else {
                jf3Var.f(okVar);
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (r37Var.q(0)) {
            ok okVar2 = (ok) ((SparseArray) r37Var.c).get(0);
            okVar2.getClass();
            if (this.w != null) {
                m(okVar2.b, okVar2.d);
            }
        }
        if (r37Var.q(2) && this.w != null) {
            uu5 listIterator = o94Var.f0().a.listIterator(0);
            loop2: while (true) {
                if (!listIterator.hasNext()) {
                    eu3Var = null;
                    break;
                }
                dcc dccVar = (dcc) listIterator.next();
                for (int i6 = 0; i6 < dccVar.a; i6++) {
                    if (dccVar.e[i6] && (eu3Var = dccVar.b.d[i6].x) != null) {
                        break loop2;
                    }
                }
            }
            if (eu3Var != null) {
                PlaybackMetrics.Builder builder = this.w;
                String str = gmc.a;
                int i7 = 0;
                while (true) {
                    if (i7 >= eu3Var.d) {
                        i4 = 1;
                        break;
                    }
                    UUID uuid = eu3Var.a[i7].b;
                    if (uuid.equals(a71.e)) {
                        i4 = 3;
                        break;
                    } else if (uuid.equals(a71.f)) {
                        i4 = 2;
                        break;
                    } else {
                        if (uuid.equals(a71.d)) {
                            i4 = 6;
                            break;
                        }
                        i7++;
                    }
                }
                builder.setDrmType(i4);
            }
        }
        if (r37Var.q(1011)) {
            this.R++;
        }
        a94 a94Var = this.F;
        if (a94Var == null) {
            b2 = 4;
            i3 = 2;
            b6 = 13;
            b = 8;
            b3 = 7;
            b4 = 6;
            b5 = 9;
        } else {
            int i8 = a94Var.a;
            Context context = this.a;
            boolean z2 = this.N == 4;
            if (i8 == 1001) {
                l99Var = new l99(20, 0, (byte) 1);
            } else {
                if (a94Var instanceof a94) {
                    z = a94Var.d == 1;
                    i = a94Var.n;
                } else {
                    z = false;
                    i = 0;
                }
                Throwable cause = a94Var.getCause();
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
                            l99Var = new l99(35, 0, (byte) 1);
                        } else if (i == 3) {
                            l99Var = new l99(15, 0, (byte) 1);
                        } else if (i == 2) {
                            l99Var = new l99(23, 0, (byte) 1);
                        }
                        b6 = 13;
                        final PlaybackErrorEvent build = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(l99Var.b).setSubErrorCode(l99Var.c).setException(a94Var).build();
                        this.b.execute(new Runnable() { // from class: uz6
                            @Override // java.lang.Runnable
                            public final void run() {
                                xz6.this.h(build);
                            }
                        });
                        this.S = true;
                        this.F = null;
                        i3 = 2;
                    }
                    if (cause instanceof ft6) {
                        b6 = 13;
                        l99Var2 = new l99(13, gmc.B(((ft6) cause).d), (byte) 1);
                    } else {
                        b6 = 13;
                        if (cause instanceof ct6) {
                            l99Var = new l99(14, ((ct6) cause).a, (byte) 1);
                        } else if (cause instanceof OutOfMemoryError) {
                            l99Var = new l99(14, 0, (byte) 1);
                        } else if (cause instanceof c50) {
                            l99Var = new l99(17, 0, (byte) 1);
                        } else if (cause instanceof f50) {
                            l99Var2 = new l99(18, ((f50) cause).a, (byte) 1);
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            int errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            switch (gmc.A(errorCode)) {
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
                            l99Var2 = new l99(i9, errorCode, (byte) 1);
                        } else {
                            l99Var = new l99(22, 0, (byte) 1);
                        }
                        final PlaybackErrorEvent build2 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(l99Var.b).setSubErrorCode(l99Var.c).setException(a94Var).build();
                        this.b.execute(new Runnable() { // from class: uz6
                            @Override // java.lang.Runnable
                            public final void run() {
                                xz6.this.h(build2);
                            }
                        });
                        this.S = true;
                        this.F = null;
                        i3 = 2;
                    }
                    l99Var = l99Var2;
                    final PlaybackErrorEvent build22 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(l99Var.b).setSubErrorCode(l99Var.c).setException(a94Var).build();
                    this.b.execute(new Runnable() { // from class: uz6
                        @Override // java.lang.Runnable
                        public final void run() {
                            xz6.this.h(build22);
                        }
                    });
                    this.S = true;
                    this.F = null;
                    i3 = 2;
                } else if (cause instanceof uo5) {
                    l99Var = new l99(5, ((uo5) cause).c, (byte) 1);
                } else {
                    if ((cause instanceof to5) || (cause instanceof s68)) {
                        b7 = 9;
                        b8 = 7;
                        b9 = 6;
                        b10 = 4;
                        b11 = 8;
                        l99Var = new l99(z2 ? 10 : 11, 0, (byte) 1);
                    } else {
                        boolean z3 = cause instanceof so5;
                        if (z3 || (cause instanceof hic)) {
                            b7 = 9;
                            if (oy2.g(context).h() == 1) {
                                l99Var = new l99(3, 0, (byte) 1);
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    l99Var = new l99(6, 0, (byte) 1);
                                    b5 = 9;
                                    b4 = 6;
                                    b6 = 13;
                                    b = 8;
                                    b2 = 4;
                                    b3 = 7;
                                } else {
                                    b9 = 6;
                                    if (cause2 instanceof SocketTimeoutException) {
                                        l99Var = new l99(7, 0, (byte) 1);
                                        b5 = 9;
                                        b3 = 7;
                                        b4 = 6;
                                        b6 = 13;
                                        b = 8;
                                        b2 = 4;
                                    } else {
                                        b8 = 7;
                                        if (z3 && ((so5) cause).b == 1) {
                                            l99Var = new l99(4, 0, (byte) 1);
                                            b5 = 9;
                                            b3 = 7;
                                            b4 = 6;
                                            b2 = 4;
                                            b6 = 13;
                                            b = 8;
                                        } else {
                                            b10 = 4;
                                            b11 = 8;
                                            l99Var = new l99(8, 0, (byte) 1);
                                        }
                                    }
                                }
                                final PlaybackErrorEvent build222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(l99Var.b).setSubErrorCode(l99Var.c).setException(a94Var).build();
                                this.b.execute(new Runnable() { // from class: uz6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        xz6.this.h(build222);
                                    }
                                });
                                this.S = true;
                                this.F = null;
                                i3 = 2;
                            }
                        } else if (i8 == 1002) {
                            l99Var = new l99(21, 0, (byte) 1);
                        } else if (cause instanceof fu3) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                int B = gmc.B(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                switch (gmc.A(B)) {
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
                                l99Var = new l99(i2, B, (byte) 1);
                            } else {
                                l99Var = cause3 instanceof MediaDrmResetException ? new l99(27, 0, (byte) 1) : cause3 instanceof NotProvisionedException ? new l99(24, 0, (byte) 1) : cause3 instanceof DeniedByServerException ? new l99(29, 0, (byte) 1) : cause3 instanceof fkc ? new l99(23, 0, (byte) 1) : cause3 instanceof qd3 ? new l99(28, 0, (byte) 1) : new l99(30, 0, (byte) 1);
                            }
                        } else if ((cause instanceof se4) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            cause4.getClass();
                            Throwable cause5 = cause4.getCause();
                            l99Var = ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? new l99(32, 0, (byte) 1) : new l99(31, 0, (byte) 1);
                        } else {
                            b7 = 9;
                            l99Var = new l99(9, 0, (byte) 1);
                        }
                        b5 = b7;
                        b6 = 13;
                        b = 8;
                        b2 = 4;
                        b3 = 7;
                        b4 = 6;
                        final PlaybackErrorEvent build2222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(l99Var.b).setSubErrorCode(l99Var.c).setException(a94Var).build();
                        this.b.execute(new Runnable() { // from class: uz6
                            @Override // java.lang.Runnable
                            public final void run() {
                                xz6.this.h(build2222);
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
                    final PlaybackErrorEvent build22222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(l99Var.b).setSubErrorCode(l99Var.c).setException(a94Var).build();
                    this.b.execute(new Runnable() { // from class: uz6
                        @Override // java.lang.Runnable
                        public final void run() {
                            xz6.this.h(build22222);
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
            final PlaybackErrorEvent build222222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(l99Var.b).setSubErrorCode(l99Var.c).setException(a94Var).build();
            this.b.execute(new Runnable() { // from class: uz6
                @Override // java.lang.Runnable
                public final void run() {
                    xz6.this.h(build222222);
                }
            });
            this.S = true;
            this.F = null;
            i3 = 2;
        }
        if (r37Var.q(i3)) {
            ecc f0 = o94Var.f0();
            boolean a2 = f0.a(i3);
            boolean a3 = f0.a(1);
            boolean a4 = f0.a(3);
            if (a2 || a3 || a4) {
                if (a2) {
                    b12 = b2;
                    fs4Var = null;
                } else {
                    fs4Var = null;
                    if (Objects.equals(this.J, null)) {
                        b12 = b2;
                    } else {
                        int i10 = this.J == null ? 1 : 0;
                        this.J = null;
                        b12 = b2;
                        q(1, elapsedRealtime, null, i10);
                    }
                }
                if (!a3 && !Objects.equals(this.K, fs4Var)) {
                    int i11 = this.K == null ? 1 : 0;
                    this.K = fs4Var;
                    q(0, elapsedRealtime, fs4Var, i11);
                }
                if (!a4 && !Objects.equals(this.L, fs4Var)) {
                    int i12 = this.L == null ? 1 : 0;
                    this.L = fs4Var;
                    q(2, elapsedRealtime, fs4Var, i12);
                }
                r9 = fs4Var;
                if (b(this.G)) {
                    kq kqVar = this.G;
                    fs4 fs4Var2 = (fs4) kqVar.c;
                    if (fs4Var2.B != -1) {
                        int i13 = kqVar.b;
                        if (!Objects.equals(this.J, fs4Var2)) {
                            int i14 = (this.J == null && i13 == 0) ? 1 : i13;
                            this.J = fs4Var2;
                            q(1, elapsedRealtime, fs4Var2, i14);
                        }
                        this.G = r9;
                    }
                }
                if (b(this.H)) {
                    kq kqVar2 = this.H;
                    fs4 fs4Var3 = (fs4) kqVar2.c;
                    int i15 = kqVar2.b;
                    if (!Objects.equals(this.K, fs4Var3)) {
                        int i16 = (this.K == null && i15 == 0) ? 1 : i15;
                        this.K = fs4Var3;
                        q(0, elapsedRealtime, fs4Var3, i16);
                    }
                    this.H = r9;
                }
                if (b(this.I)) {
                    kq kqVar3 = this.I;
                    fs4 fs4Var4 = (fs4) kqVar3.c;
                    int i17 = kqVar3.b;
                    if (!Objects.equals(this.L, fs4Var4)) {
                        int i18 = (this.L == null && i17 == 0) ? 1 : i17;
                        this.L = fs4Var4;
                        q(2, elapsedRealtime, fs4Var4, i18);
                    }
                    this.I = r9;
                }
                switch (oy2.g(this.a).h()) {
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
                    this.b.execute(new Runnable() { // from class: tz6
                        @Override // java.lang.Runnable
                        public final void run() {
                            xz6.this.g(build3);
                        }
                    });
                }
                if (o94Var.h() != 2) {
                    this.M = false;
                }
                if (o94Var.U() != null) {
                    this.O = false;
                    b14 = 10;
                } else {
                    b14 = 10;
                    if (r37Var.q(10)) {
                        this.O = true;
                    }
                }
                int h = o94Var.h();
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
                            } else if (o94Var.s()) {
                                if (o94Var.v0() == 0) {
                                    b6 = b4;
                                }
                                b6 = b14;
                            } else {
                                b6 = b3;
                            }
                        } else {
                            b14 = 3;
                            if (h == 3) {
                                if (o94Var.s()) {
                                    if (o94Var.v0() != 0) {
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
                    this.b.execute(new Runnable() { // from class: wz6
                        @Override // java.lang.Runnable
                        public final void run() {
                            xz6.this.j(build4);
                        }
                    });
                }
                if (r37Var.q(1028)) {
                    return;
                }
                jf3 jf3Var2 = this.c;
                ok okVar3 = (ok) ((SparseArray) r37Var.c).get(1028);
                okVar3.getClass();
                jf3Var2.b(okVar3);
                return;
            }
        }
        b12 = b2;
        r9 = 0;
        if (b(this.G)) {
        }
        if (b(this.H)) {
        }
        if (b(this.I)) {
        }
        switch (oy2.g(this.a).h()) {
        }
        if (b13 != this.E) {
        }
        if (o94Var.h() != 2) {
        }
        if (o94Var.U() != null) {
        }
        int h2 = o94Var.h();
        if (!this.M) {
        }
        if (this.y != b6) {
        }
        if (r37Var.q(1028)) {
        }
    }

    public final /* synthetic */ void l(TrackChangeEvent trackChangeEvent) {
        this.d.reportTrackChangeEvent(trackChangeEvent);
    }

    public final void m(a2c a2cVar, w57 w57Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (w57Var == null || (b = a2cVar.b(w57Var.a)) == -1) {
            return;
        }
        x1c x1cVar = this.h;
        int i = 0;
        a2cVar.f(b, x1cVar, false);
        int i2 = x1cVar.c;
        z1c z1cVar = this.f;
        a2cVar.n(i2, z1cVar);
        cz6 cz6Var = z1cVar.b.b;
        if (cz6Var != null) {
            int M = gmc.M(cz6Var.a, cz6Var.b);
            i = M != 0 ? M != 1 ? M != 2 ? 1 : 4 : 5 : 3;
        }
        builder.setStreamType(i);
        if (z1cVar.l != -9223372036854775807L && !z1cVar.j && !z1cVar.h && !z1cVar.a()) {
            builder.setMediaDurationMillis(gmc.i0(z1cVar.l));
        }
        builder.setPlaybackType(z1cVar.a() ? 2 : 1);
        this.S = true;
    }

    @Override // pk
    public final void n(ok okVar, int i, long j) {
        w57 w57Var = okVar.d;
        if (w57Var != null) {
            String d = this.c.d(okVar.b, w57Var);
            HashMap hashMap = this.r;
            Long l = (Long) hashMap.get(d);
            HashMap hashMap2 = this.n;
            Long l2 = (Long) hashMap2.get(d);
            hashMap.put(d, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            hashMap2.put(d, Long.valueOf((l2 != null ? l2.longValue() : 0L) + i));
        }
    }

    public final void o(ok okVar, String str) {
        w57 w57Var = okVar.d;
        if (w57Var == null || !w57Var.c()) {
            d();
            this.s = str;
            this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
            m(okVar.b, w57Var);
        }
    }

    public final void p(ok okVar, String str) {
        w57 w57Var = okVar.d;
        if ((w57Var == null || !w57Var.c()) && str.equals(this.s)) {
            d();
        }
        this.n.remove(str);
        this.r.remove(str);
    }

    public final void q(int i, long j, fs4 fs4Var, int i2) {
        int i3;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (fs4Var != null) {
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
            String str = fs4Var.s;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = fs4Var.t;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = fs4Var.l;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i4 = fs4Var.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = fs4Var.A;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = fs4Var.B;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = fs4Var.N;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = fs4Var.P;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str4 = fs4Var.d;
            if (str4 != null) {
                String str5 = gmc.a;
                String[] split = str4.split("-", -1);
                Pair create = Pair.create(split[0], split.length >= 2 ? split[1] : null);
                timeSinceCreatedMillis.setLanguage((String) create.first);
                Object obj = create.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = fs4Var.F;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.S = true;
        final TrackChangeEvent build = timeSinceCreatedMillis.build();
        this.b.execute(new Runnable() { // from class: sz6
            @Override // java.lang.Runnable
            public final void run() {
                xz6.this.l(build);
            }
        });
    }

    @Override // pk
    public final void s(iqc iqcVar) {
        kq kqVar = this.G;
        if (kqVar != null) {
            fs4 fs4Var = (fs4) kqVar.c;
            if (fs4Var.B == -1) {
                es4 a = fs4Var.a();
                a.z = iqcVar.a;
                a.A = iqcVar.b;
                this.G = new kq(new fs4(a), kqVar.b, (String) kqVar.d);
            }
        }
    }

    @Override // pk
    public final void u(a94 a94Var) {
        this.F = a94Var;
    }

    @Override // pk
    public final void w(ok okVar, lz6 lz6Var) {
        w57 w57Var = okVar.d;
        if (w57Var != null) {
            fs4 fs4Var = lz6Var.c;
            fs4Var.getClass();
            int i = lz6Var.d;
            a2c a2cVar = okVar.b;
            w57Var.getClass();
            kq kqVar = new kq(fs4Var, i, this.c.d(a2cVar, w57Var));
            int i2 = lz6Var.b;
            if (i2 != 0) {
                if (i2 == 1) {
                    this.H = kqVar;
                    return;
                } else if (i2 != 2) {
                    if (i2 != 3) {
                        return;
                    }
                    this.I = kqVar;
                    return;
                }
            }
            this.G = kqVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // pk
    public final void y(ok okVar, int i) {
        if (i == 1) {
            this.M = true;
        }
        this.x = i;
    }

    @Override // pk
    public final void onRenderedFirstFrame(ok okVar) {
    }

    @Override // pk
    public final void onSeekStarted(ok okVar) {
    }
}
