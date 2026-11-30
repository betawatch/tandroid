// default package

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class xu9 implements VideoSink {
    public volatile uh8 a;
    public volatile jqc b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final j99 f = new j99(this, 23);
    public final /* synthetic */ av9 h;

    public xu9(av9 av9Var) {
        this.h = av9Var;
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
            hl.d3(this.f);
        }
        uh8 uh8Var = this.a;
        jqc jqcVar = this.b;
        if (uh8Var != null) {
            uh8Var.onFrame(videoFrame);
        }
        if (jqcVar != null) {
            jqcVar.onFrame(videoFrame);
        }
    }
}
