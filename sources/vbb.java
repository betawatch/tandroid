// default package

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class vbb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zbb b;
    public final /* synthetic */ uk7 c;

    public /* synthetic */ vbb(zbb zbbVar, uk7 uk7Var, byte b) {
        this.a = b;
        this.b = zbbVar;
        this.c = uk7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vbb vbbVar;
        byte b = this.a;
        uk7 uk7Var = this.c;
        zbb zbbVar = this.b;
        switch (b) {
            case 0:
                uk7Var.a(zbbVar.d1);
                return;
            default:
                zbbVar.getClass();
                byte b2 = 0;
                try {
                    try {
                        ybb ybbVar = zbbVar.d1;
                        if (ybbVar == null) {
                            ybbVar = new ybb();
                            zbbVar.d1 = ybbVar;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(zbbVar.L.getAbsolutePath());
                        int t = MediaController.t(mediaExtractor, false);
                        mediaExtractor.selectTrack(t);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(t);
                        if (trackFormat.containsKey("color-transfer")) {
                            ybbVar.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            ybbVar.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        zbbVar.d1 = zbbVar.d1;
                        vbbVar = new vbb(zbbVar, uk7Var, b2);
                    } catch (Exception e) {
                        ed4.g(e, true);
                        zbbVar.d1 = zbbVar.d1;
                        vbbVar = new vbb(zbbVar, uk7Var, b2);
                    }
                    hl.d3(vbbVar);
                    return;
                } catch (Throwable th) {
                    zbbVar.d1 = zbbVar.d1;
                    hl.d3(new vbb(zbbVar, uk7Var, b2));
                    throw th;
                }
        }
    }
}
