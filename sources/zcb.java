// default package

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class zcb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ddb b;
    public final /* synthetic */ vl7 c;

    public /* synthetic */ zcb(ddb ddbVar, vl7 vl7Var, byte b) {
        this.a = b;
        this.b = ddbVar;
        this.c = vl7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zcb zcbVar;
        byte b = this.a;
        vl7 vl7Var = this.c;
        ddb ddbVar = this.b;
        switch (b) {
            case 0:
                vl7Var.a(ddbVar.d1);
                return;
            default:
                ddbVar.getClass();
                byte b2 = 0;
                try {
                    try {
                        cdb cdbVar = ddbVar.d1;
                        if (cdbVar == null) {
                            cdbVar = new cdb();
                            ddbVar.d1 = cdbVar;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(ddbVar.L.getAbsolutePath());
                        int t = MediaController.t(mediaExtractor, false);
                        mediaExtractor.selectTrack(t);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(t);
                        if (trackFormat.containsKey("color-transfer")) {
                            cdbVar.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            cdbVar.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        ddbVar.d1 = ddbVar.d1;
                        zcbVar = new zcb(ddbVar, vl7Var, b2);
                    } catch (Exception e) {
                        zd4.g(e, true);
                        ddbVar.d1 = ddbVar.d1;
                        zcbVar = new zcb(ddbVar, vl7Var, b2);
                    }
                    gl.d3(zcbVar);
                    return;
                } catch (Throwable th) {
                    ddbVar.d1 = ddbVar.d1;
                    gl.d3(new zcb(ddbVar, vl7Var, b2));
                    throw th;
                }
        }
    }
}
