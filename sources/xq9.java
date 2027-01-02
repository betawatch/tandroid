// default package

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xq9 implements VideoSink {
    public volatile zg8 a;
    public volatile evf b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final vf9 f = new vf9(this, (byte) 16);
    public final /* synthetic */ ar9 h;

    public xq9(ar9 ar9Var) {
        this.h = ar9Var;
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
            pm.h3(this.f);
        }
        zg8 zg8Var = this.a;
        evf evfVar = this.b;
        if (zg8Var != null) {
            zg8Var.onFrame(videoFrame);
        }
        if (evfVar != null) {
            evfVar.onFrame(videoFrame);
        }
    }
}
