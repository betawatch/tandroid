// default package

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class yx9 implements VideoSink {
    public volatile xk8 a;
    public volatile ytc b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final ax9 f = new ax9(this, 1);
    public final /* synthetic */ by9 h;

    public yx9(by9 by9Var) {
        this.h = by9Var;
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
            pl.e3(this.f);
        }
        xk8 xk8Var = this.a;
        ytc ytcVar = this.b;
        if (xk8Var != null) {
            xk8Var.onFrame(videoFrame);
        }
        if (ytcVar != null) {
            ytcVar.onFrame(videoFrame);
        }
    }
}
