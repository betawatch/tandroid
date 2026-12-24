// default package

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class z1a implements VideoSink {
    public volatile xo8 a;
    public volatile b0d b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final gx9 f = new gx9(this, 8);
    public final /* synthetic */ c2a h;

    public z1a(c2a c2aVar) {
        this.h = c2aVar;
    }

    public final boolean a(long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        return this.e < j ? elapsedRealtime - j < 700 : elapsedRealtime - this.e < 5000;
    }

    @Override // org.webrtc.VideoSink
    public final void onFrame(VideoFrame videoFrame) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = elapsedRealtime - this.e > 5000;
        this.e = elapsedRealtime;
        int rotatedWidth = videoFrame.getRotatedWidth();
        int rotatedHeight = videoFrame.getRotatedHeight();
        if (rotatedWidth != this.c || rotatedHeight != this.d || z) {
            this.c = rotatedWidth;
            this.d = rotatedHeight;
            bm.g3(this.f);
        }
        xo8 xo8Var = this.a;
        b0d b0dVar = this.b;
        if (xo8Var != null) {
            xo8Var.onFrame(videoFrame);
        }
        if (b0dVar != null) {
            b0dVar.onFrame(videoFrame);
        }
    }
}
