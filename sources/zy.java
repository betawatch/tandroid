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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zy implements oq6 {
    public final MediaCodec a;
    public final cz b;
    public final qq6 c;
    public final hm6 d;
    public boolean e;
    public byte f = 0;

    public zy(MediaCodec mediaCodec, HandlerThread handlerThread, qq6 qq6Var, hm6 hm6Var) {
        this.a = mediaCodec;
        this.b = new cz(handlerThread);
        this.c = qq6Var;
        this.d = hm6Var;
    }

    public static String o(int i, String str) {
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

    @Override // oq6
    public final void a(int i, p43 p43Var, long j, int i2) {
        this.c.a(i, p43Var, j, i2);
    }

    @Override // oq6
    public final void b(int i, int i2, int i3, long j) {
        this.c.b(i, i2, i3, j);
    }

    @Override // oq6
    public final void c(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // oq6
    public final boolean d(b93 b93Var) {
        cz czVar = this.b;
        synchronized (czVar.a) {
            czVar.o = b93Var;
        }
        return true;
    }

    @Override // oq6
    public final void e() {
        this.a.detachOutputSurface();
    }

    @Override // oq6
    public final void f(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // oq6
    public final void flush() {
        this.c.flush();
        this.a.flush();
        cz czVar = this.b;
        synchronized (czVar.a) {
            czVar.l++;
            Handler handler = czVar.c;
            String str = pjf.a;
            handler.post(new b1(czVar, (byte) 29));
        }
        this.a.start();
    }

    @Override // oq6
    public final int g() {
        this.c.G();
        cz czVar = this.b;
        synchronized (czVar.a) {
            czVar.b();
            int i = -1;
            if (czVar.l > 0 || czVar.m) {
                return -1;
            }
            ep epVar = czVar.d;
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

    @Override // oq6
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // oq6
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // oq6
    public final MediaFormat getOutputFormat() {
        MediaFormat mediaFormat;
        cz czVar = this.b;
        synchronized (czVar.a) {
            mediaFormat = czVar.h;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    @Override // oq6
    public final int h(MediaCodec.BufferInfo bufferInfo) {
        this.c.G();
        cz czVar = this.b;
        synchronized (czVar.a) {
            czVar.b();
            if (czVar.l > 0 || czVar.m) {
                return -1;
            }
            ep epVar = czVar.e;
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
                czVar.h.getClass();
                MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) czVar.f.remove();
                bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
            } else if (i3 == -2) {
                czVar.h = (MediaFormat) czVar.g.remove();
            }
            return i3;
        }
    }

    @Override // oq6
    public final void i(eye eyeVar) {
        cz czVar = this.b;
        synchronized (czVar.a) {
            czVar.b();
            this.c.G();
            eyeVar.run();
        }
    }

    @Override // oq6
    public final void j(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // oq6
    public final void k(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // oq6
    public final void l(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // oq6
    public final void m(fr6 fr6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new wy(this, fr6Var, (byte) 0), handler);
    }

    @Override // oq6
    public final void n(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    public final void p(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        hm6 hm6Var;
        cz czVar = this.b;
        HandlerThread handlerThread = czVar.b;
        a7i.q(czVar.c == null);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = this.a;
        mediaCodec.setCallback(czVar, handler);
        czVar.c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i);
        Trace.endSection();
        this.c.start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (hm6Var = this.d) != null) {
            hm6Var.a(mediaCodec);
        }
        this.f = (byte) 1;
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
    @Override // oq6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void release() {
        hm6 hm6Var;
        hm6 hm6Var2;
        hm6 hm6Var3;
        try {
            if (this.f == 1) {
                this.c.shutdown();
                cz czVar = this.b;
                synchronized (czVar.a) {
                    try {
                        czVar.m = true;
                        czVar.b.quit();
                        czVar.a();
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
                if (i >= 35 && (hm6Var3 = this.d) != null) {
                    hm6Var3.c(this.a);
                }
                this.a.release();
                this.e = true;
            } catch (Throwable th) {
                th = th;
                if (Build.VERSION.SDK_INT >= 35) {
                    hm6Var = this.d;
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
                    if (i2 >= 35 && (hm6Var2 = this.d) != null) {
                        hm6Var2.c(this.a);
                    }
                    this.a.release();
                    this.e = true;
                } catch (Throwable th3) {
                    th = th3;
                    if (Build.VERSION.SDK_INT >= 35) {
                        hm6Var = this.d;
                    }
                    this.a.release();
                    this.e = true;
                    throw th;
                }
            }
            throw th2;
        }
    }

    @Override // oq6
    public final void setParameters(Bundle bundle) {
        this.c.setParameters(bundle);
    }
}
