// default package

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class yt9 implements VideoSink {
    public volatile vg8 a;
    public volatile jpc b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final j89 f = new j89(this, 24);
    public final /* synthetic */ bu9 h;

    public yt9(bu9 bu9Var) {
        this.h = bu9Var;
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
            hm.c3(this.f);
        }
        vg8 vg8Var = this.a;
        jpc jpcVar = this.b;
        if (vg8Var != null) {
            vg8Var.onFrame(videoFrame);
        }
        if (jpcVar != null) {
            jpcVar.onFrame(videoFrame);
        }
    }
}
