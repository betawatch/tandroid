// default package

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class zhb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dib b;
    public final /* synthetic */ lb7 c;

    public /* synthetic */ zhb(dib dibVar, lb7 lb7Var, byte b) {
        this.a = b;
        this.b = dibVar;
        this.c = lb7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zhb zhbVar;
        byte b = this.a;
        lb7 lb7Var = this.c;
        dib dibVar = this.b;
        switch (b) {
            case 0:
                lb7Var.a(dibVar.d1);
                return;
            default:
                dibVar.getClass();
                byte b2 = 0;
                try {
                    try {
                        cib cibVar = dibVar.d1;
                        if (cibVar == null) {
                            cibVar = new cib();
                            dibVar.d1 = cibVar;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(dibVar.L.getAbsolutePath());
                        int s = MediaController.s(mediaExtractor, false);
                        mediaExtractor.selectTrack(s);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(s);
                        if (trackFormat.containsKey("color-transfer")) {
                            cibVar.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            cibVar.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        dibVar.d1 = dibVar.d1;
                        zhbVar = new zhb(dibVar, lb7Var, b2);
                    } catch (Exception e) {
                        bg4.g(e, true);
                        dibVar.d1 = dibVar.d1;
                        zhbVar = new zhb(dibVar, lb7Var, b2);
                    }
                    bm.f3(zhbVar);
                    return;
                } catch (Throwable th) {
                    dibVar.d1 = dibVar.d1;
                    bm.f3(new zhb(dibVar, lb7Var, b2));
                    throw th;
                }
        }
    }
}
