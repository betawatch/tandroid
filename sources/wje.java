// default package

import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class wje implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ VideoEncodingService b;

    public /* synthetic */ wje(VideoEncodingService videoEncodingService, byte b) {
        this.a = b;
        this.b = videoEncodingService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        VideoEncodingService videoEncodingService = this.b;
        switch (b) {
            case 0:
                VideoEncodingService videoEncodingService2 = VideoEncodingService.e;
                videoEncodingService.b();
                break;
            default:
                VideoEncodingService videoEncodingService3 = VideoEncodingService.e;
                y17 y17Var = MediaController.x().e0;
                if (y17Var == null) {
                    videoEncodingService.stopSelf();
                    break;
                } else {
                    videoEncodingService.a(y17Var);
                    break;
                }
        }
    }
}
