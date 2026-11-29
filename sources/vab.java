// default package

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class vab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zab b;
    public final /* synthetic */ nk7 c;

    public /* synthetic */ vab(zab zabVar, nk7 nk7Var, byte b) {
        this.a = b;
        this.b = zabVar;
        this.c = nk7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vab vabVar;
        byte b = this.a;
        nk7 nk7Var = this.c;
        zab zabVar = this.b;
        switch (b) {
            case 0:
                nk7Var.a(zabVar.d1);
                return;
            default:
                zabVar.getClass();
                byte b2 = 0;
                try {
                    try {
                        yab yabVar = zabVar.d1;
                        if (yabVar == null) {
                            yabVar = new yab();
                            zabVar.d1 = yabVar;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(zabVar.L.getAbsolutePath());
                        int t = MediaController.t(mediaExtractor, false);
                        mediaExtractor.selectTrack(t);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(t);
                        if (trackFormat.containsKey("color-transfer")) {
                            yabVar.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            yabVar.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        zabVar.d1 = zabVar.d1;
                        vabVar = new vab(zabVar, nk7Var, b2);
                    } catch (Exception e) {
                        fd4.g(e, true);
                        zabVar.d1 = zabVar.d1;
                        vabVar = new vab(zabVar, nk7Var, b2);
                    }
                    hm.c3(vabVar);
                    return;
                } catch (Throwable th) {
                    zabVar.d1 = zabVar.d1;
                    hm.c3(new vab(zabVar, nk7Var, b2));
                    throw th;
                }
        }
    }
}
