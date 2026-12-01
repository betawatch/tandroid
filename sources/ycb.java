// default package

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ycb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cdb b;
    public final /* synthetic */ vl7 c;

    public /* synthetic */ ycb(cdb cdbVar, vl7 vl7Var, byte b) {
        this.a = b;
        this.b = cdbVar;
        this.c = vl7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ycb ycbVar;
        byte b = this.a;
        vl7 vl7Var = this.c;
        cdb cdbVar = this.b;
        switch (b) {
            case 0:
                vl7Var.a(cdbVar.d1);
                return;
            default:
                cdbVar.getClass();
                byte b2 = 0;
                try {
                    try {
                        bdb bdbVar = cdbVar.d1;
                        if (bdbVar == null) {
                            bdbVar = new bdb();
                            cdbVar.d1 = bdbVar;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(cdbVar.L.getAbsolutePath());
                        int t = MediaController.t(mediaExtractor, false);
                        mediaExtractor.selectTrack(t);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(t);
                        if (trackFormat.containsKey("color-transfer")) {
                            bdbVar.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            bdbVar.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        cdbVar.d1 = cdbVar.d1;
                        ycbVar = new ycb(cdbVar, vl7Var, b2);
                    } catch (Exception e) {
                        ae4.g(e, true);
                        cdbVar.d1 = cdbVar.d1;
                        ycbVar = new ycb(cdbVar, vl7Var, b2);
                    }
                    gl.d3(ycbVar);
                    return;
                } catch (Throwable th) {
                    cdbVar.d1 = cdbVar.d1;
                    gl.d3(new ycb(cdbVar, vl7Var, b2));
                    throw th;
                }
        }
    }
}
