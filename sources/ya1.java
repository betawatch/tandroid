// default package

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ya1 implements VideoSink {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ ya1(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override // org.webrtc.VideoSink
    public final void onFrame(VideoFrame videoFrame) {
        switch (this.a) {
            case 0:
                boolean z = SystemClock.elapsedRealtime() - ((za1) this.b).r > 1000;
                ((za1) this.b).r = SystemClock.elapsedRealtime();
                ((za1) this.b).s = videoFrame.getRotatedWidth();
                ((za1) this.b).w = videoFrame.getRotatedHeight();
                ((za1) this.b).b.d.onFrame(videoFrame);
                if (z && !((za1) this.b).x) {
                    ((za1) this.b).x = true;
                    bm.g3(((za1) this.b).y);
                    break;
                }
                break;
            default:
                ((zh5) this.b).s = SystemClock.elapsedRealtime();
                ((zh5) this.b).w = videoFrame.getRotatedWidth();
                ((zh5) this.b).x = videoFrame.getRotatedHeight();
                c0d c0dVar = ((zh5) this.b).c;
                if (c0dVar != null) {
                    c0dVar.d.onFrame(videoFrame);
                    break;
                }
                break;
        }
    }
}
