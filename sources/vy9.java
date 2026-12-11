// default package

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class vy9 implements VideoSink {
    public volatile bm8 a;
    public volatile ouc b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final mw9 f = new mw9(this, 5);
    public final /* synthetic */ yy9 h;

    public vy9(yy9 yy9Var) {
        this.h = yy9Var;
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
            am.f3(this.f);
        }
        bm8 bm8Var = this.a;
        ouc oucVar = this.b;
        if (bm8Var != null) {
            bm8Var.onFrame(videoFrame);
        }
        if (oucVar != null) {
            oucVar.onFrame(videoFrame);
        }
    }
}
