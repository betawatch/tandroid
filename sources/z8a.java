// default package

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class z8a implements VideoSink {
    public volatile fv8 a;
    public volatile wse b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final ay9 f = new ay9(this, 15);
    public final /* synthetic */ c9a h;

    public z8a(c9a c9aVar) {
        this.h = c9aVar;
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
            an.h3(this.f);
        }
        fv8 fv8Var = this.a;
        wse wseVar = this.b;
        if (fv8Var != null) {
            fv8Var.onFrame(videoFrame);
        }
        if (wseVar != null) {
            wseVar.onFrame(videoFrame);
        }
    }
}
