// default package

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
                    am.f3(((za1) this.b).y);
                    break;
                }
                break;
            default:
                ((og5) this.b).s = SystemClock.elapsedRealtime();
                ((og5) this.b).w = videoFrame.getRotatedWidth();
                ((og5) this.b).x = videoFrame.getRotatedHeight();
                puc pucVar = ((og5) this.b).c;
                if (pucVar != null) {
                    pucVar.d.onFrame(videoFrame);
                    break;
                }
                break;
        }
    }
}
