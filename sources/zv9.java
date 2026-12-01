// default package

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class zv9 implements VideoSink {
    public volatile yi8 a;
    public volatile mrc b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final ba9 f = new ba9(this, 25);
    public final /* synthetic */ cw9 h;

    public zv9(cw9 cw9Var) {
        this.h = cw9Var;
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
            gl.d3(this.f);
        }
        yi8 yi8Var = this.a;
        mrc mrcVar = this.b;
        if (yi8Var != null) {
            yi8Var.onFrame(videoFrame);
        }
        if (mrcVar != null) {
            mrcVar.onFrame(videoFrame);
        }
    }
}
