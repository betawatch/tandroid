// default package

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yy implements io6 {
    public final MediaCodec a;
    public final bz b;
    public final ko6 c;
    public final dk6 d;
    public boolean e;
    public byte f = 0;

    public yy(MediaCodec mediaCodec, HandlerThread handlerThread, ko6 ko6Var, dk6 dk6Var) {
        this.a = mediaCodec;
        this.b = new bz(handlerThread);
        this.c = ko6Var;
        this.d = dk6Var;
    }

    public static String a(int i, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i == 1) {
            sb.append("Audio");
        } else if (i == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i);
            sb.append(")");
        }
        return sb.toString();
    }

    public final void b(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        dk6 dk6Var;
        bz bzVar = this.b;
        HandlerThread handlerThread = bzVar.b;
        d7i.q(bzVar.c == null);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = this.a;
        mediaCodec.setCallback(bzVar, handler);
        bzVar.c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i);
        Trace.endSection();
        this.c.start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (dk6Var = this.d) != null) {
            dk6Var.a(mediaCodec);
        }
        this.f = (byte) 1;
    }

    @Override // io6
    public final void c(int i, m33 m33Var, long j, int i2) {
        this.c.c(i, m33Var, j, i2);
    }

    @Override // io6
    public final void d(int i, int i2, int i3, long j) {
        this.c.d(i, i2, i3, j);
    }

    @Override // io6
    public final void e(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // io6
    public final void f() {
        this.a.detachOutputSurface();
    }

    @Override // io6
    public final void flush() {
        this.c.flush();
        this.a.flush();
        bz bzVar = this.b;
        synchronized (bzVar.a) {
            bzVar.l++;
            Handler handler = bzVar.c;
            String str = ojf.a;
            handler.post(new b1(bzVar, (byte) 29));
        }
        this.a.start();
    }

    @Override // io6
    public final void g(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // io6
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // io6
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // io6
    public final MediaFormat getOutputFormat() {
        MediaFormat mediaFormat;
        bz bzVar = this.b;
        synchronized (bzVar.a) {
            mediaFormat = bzVar.h;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    @Override // io6
    public final int h() {
        this.c.h();
        bz bzVar = this.b;
        synchronized (bzVar.a) {
            bzVar.b();
            int i = -1;
            if (bzVar.l > 0 || bzVar.m) {
                return -1;
            }
            ep epVar = bzVar.d;
            int i2 = epVar.c;
            int i3 = epVar.d;
            if (!(i2 == i3)) {
                if (i2 == i3) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                i = epVar.b[i2];
                epVar.c = (i2 + 1) & epVar.e;
            }
            return i;
        }
    }

    @Override // io6
    public final int i(MediaCodec.BufferInfo bufferInfo) {
        this.c.h();
        bz bzVar = this.b;
        synchronized (bzVar.a) {
            bzVar.b();
            if (bzVar.l > 0 || bzVar.m) {
                return -1;
            }
            ep epVar = bzVar.e;
            int i = epVar.c;
            int i2 = epVar.d;
            if (i == i2) {
                return -1;
            }
            if (i == i2) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i3 = epVar.b[i];
            epVar.c = (i + 1) & epVar.e;
            if (i3 >= 0) {
                bzVar.h.getClass();
                MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) bzVar.f.remove();
                bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
            } else if (i3 == -2) {
                bzVar.h = (MediaFormat) bzVar.g.remove();
            }
            return i3;
        }
    }

    @Override // io6
    public final boolean j(se3 se3Var) {
        bz bzVar = this.b;
        synchronized (bzVar.a) {
            bzVar.o = se3Var;
        }
        return true;
    }

    @Override // io6
    public final void k(iye iyeVar) {
        bz bzVar = this.b;
        synchronized (bzVar.a) {
            bzVar.b();
            this.c.h();
            iyeVar.run();
        }
    }

    @Override // io6
    public final void l(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // io6
    public final void m(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // io6
    public final void n(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // io6
    public final void o(zo6 zo6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new vy(this, zo6Var, (byte) 0), handler);
    }

    @Override // io6
    public final void p(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0051, code lost:
    
        if (r1 != null) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0081, code lost:
    
        r1.c(r7.a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x007f, code lost:
    
        if (r1 != null) goto L51;
     */
    @Override // io6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void release() {
        dk6 dk6Var;
        dk6 dk6Var2;
        dk6 dk6Var3;
        try {
            if (this.f == 1) {
                this.c.shutdown();
                bz bzVar = this.b;
                synchronized (bzVar.a) {
                    try {
                        bzVar.m = true;
                        bzVar.b.quit();
                        bzVar.a();
                    } finally {
                    }
                }
            }
            this.f = (byte) 2;
            if (this.e) {
                return;
            }
            try {
                int i = Build.VERSION.SDK_INT;
                if (i >= 30 && i < 33) {
                    this.a.stop();
                }
                if (i >= 35 && (dk6Var3 = this.d) != null) {
                    dk6Var3.c(this.a);
                }
                this.a.release();
                this.e = true;
            } catch (Throwable th) {
                th = th;
                if (Build.VERSION.SDK_INT >= 35) {
                    dk6Var = this.d;
                }
                this.a.release();
                this.e = true;
                throw th;
            }
        } catch (Throwable th2) {
            if (!this.e) {
                try {
                    int i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 30 && i2 < 33) {
                        this.a.stop();
                    }
                    if (i2 >= 35 && (dk6Var2 = this.d) != null) {
                        dk6Var2.c(this.a);
                    }
                    this.a.release();
                    this.e = true;
                } catch (Throwable th3) {
                    th = th3;
                    if (Build.VERSION.SDK_INT >= 35) {
                        dk6Var = this.d;
                    }
                    this.a.release();
                    this.e = true;
                    throw th;
                }
            }
            throw th2;
        }
    }

    @Override // io6
    public final void setParameters(Bundle bundle) {
        this.c.setParameters(bundle);
    }
}
