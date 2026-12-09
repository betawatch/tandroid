// default package

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
                    bm.f3(((za1) this.b).y);
                    break;
                }
                break;
            default:
                ((og5) this.b).s = SystemClock.elapsedRealtime();
                ((og5) this.b).w = videoFrame.getRotatedWidth();
                ((og5) this.b).x = videoFrame.getRotatedHeight();
                yuc yucVar = ((og5) this.b).c;
                if (yucVar != null) {
                    yucVar.d.onFrame(videoFrame);
                    break;
                }
                break;
        }
    }
}
