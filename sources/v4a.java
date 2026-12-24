// default package

import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class v4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f5a b;

    public /* synthetic */ v4a(f5a f5aVar, byte b) {
        this.a = b;
        this.b = f5aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f5a f5aVar;
        long j;
        boolean z = false;
        switch (this.a) {
            case 0:
                MediaCodec mediaCodec = this.b.o;
                if (mediaCodec != null) {
                    try {
                        Bundle bundle = new Bundle();
                        bundle.putInt("request-sync", 0);
                        mediaCodec.setParameters(bundle);
                        return;
                    } catch (IllegalStateException unused) {
                        return;
                    }
                }
                return;
            case 1:
                f5aVar = this.b;
                f5aVar.getClass();
                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                boolean z2 = false;
                while (!z2) {
                    try {
                        try {
                        } catch (RuntimeException e) {
                            if (f5aVar.w) {
                                f5aVar.g.a("video drain failed while stopping", e);
                            } else {
                                f5aVar.q(e);
                            }
                        }
                        if (f5aVar.x) {
                            return;
                        }
                        int dequeueOutputBuffer = f5aVar.o.dequeueOutputBuffer(bufferInfo, 10000L);
                        if (dequeueOutputBuffer == -2) {
                            f5aVar.u(f5aVar.o.getOutputFormat(), true);
                        } else if (dequeueOutputBuffer >= 0) {
                            if (bufferInfo.size > 0 && (bufferInfo.flags & 2) == 0) {
                                if (bufferInfo.presentationTimeUs < f5aVar.C) {
                                    f5aVar.J++;
                                    f5aVar.H += bufferInfo.size;
                                    f5aVar.o(true, bufferInfo);
                                    f5aVar.n(bufferInfo.presentationTimeUs);
                                    f5aVar.x(true, f5aVar.o.getOutputBuffer(dequeueOutputBuffer), bufferInfo);
                                } else {
                                    f5aVar.c0++;
                                }
                            }
                            z2 = (bufferInfo.flags & 4) != 0;
                            f5aVar.o.releaseOutputBuffer(dequeueOutputBuffer, false);
                        }
                    } finally {
                    }
                }
                return;
            default:
                f5aVar = this.b;
                f5aVar.getClass();
                Process.setThreadPriority(-16);
                MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                long j2 = Long.MIN_VALUE;
                boolean z3 = false;
                long j3 = Long.MIN_VALUE;
                long j4 = 0;
                while (!z) {
                    try {
                        try {
                            if (!f5aVar.x) {
                                z = f5aVar.d(bufferInfo2, z3 ? 10000L : 0L);
                                if (!z) {
                                    int dequeueInputBuffer = f5aVar.p.dequeueInputBuffer(10000L);
                                    if (dequeueInputBuffer >= 0) {
                                        if (f5aVar.w) {
                                            f5aVar.p.queueInputBuffer(dequeueInputBuffer, 0, 0, j3 == j2 ? 0L : j3 + ((1000000 * j4) / 48000), 4);
                                            z3 = true;
                                        } else {
                                            ByteBuffer inputBuffer = f5aVar.p.getInputBuffer(dequeueInputBuffer);
                                            if (inputBuffer == null) {
                                                f5aVar.p.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 0);
                                            } else {
                                                inputBuffer.clear();
                                                j = j2;
                                                int read = f5aVar.q.read(inputBuffer, Math.min(inputBuffer.remaining(), 2048));
                                                if (read <= 0) {
                                                    if (read < 0) {
                                                        int i = f5aVar.Y + 1;
                                                        f5aVar.Y = i;
                                                        if (read == -6 || i >= 3) {
                                                            throw new IllegalStateException("AudioRecord read failed: " + read);
                                                        }
                                                    } else {
                                                        f5aVar.Z++;
                                                    }
                                                    f5aVar.p.queueInputBuffer(dequeueInputBuffer, 0, 0, j3 == j ? 0L : j3 + ((1000000 * j4) / 48000), 0);
                                                } else {
                                                    int i2 = read / 2;
                                                    if (j3 == j) {
                                                        long t = f5aVar.t(i2);
                                                        g5a g5aVar = f5aVar.g;
                                                        StringBuilder sb = new StringBuilder();
                                                        sb.append("first audio input: basePtsUs=");
                                                        sb.append(t);
                                                        sb.append(", frames=");
                                                        sb.append(i2);
                                                        sb.append(", timestampSource=");
                                                        sb.append(Build.VERSION.SDK_INT >= 24 ? "AudioTimestamp" : "read completion");
                                                        g5aVar.b(sb.toString());
                                                        j3 = t;
                                                    }
                                                    f5aVar.p.queueInputBuffer(dequeueInputBuffer, 0, i2 << 1, j3 + ((1000000 * j4) / 48000), 0);
                                                    j4 += i2;
                                                    f5aVar.i();
                                                }
                                                j2 = j;
                                            }
                                        }
                                    }
                                    j = j2;
                                    j2 = j;
                                }
                            }
                        } catch (RuntimeException e2) {
                            if (f5aVar.w) {
                                f5aVar.g.a("audio capture failed while stopping", e2);
                            } else {
                                f5aVar.q(e2);
                            }
                        }
                        return;
                    } finally {
                    }
                }
                return;
        }
    }
}
