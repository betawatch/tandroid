// default package

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class wpb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aqb b;
    public final /* synthetic */ hi7 c;

    public /* synthetic */ wpb(aqb aqbVar, hi7 hi7Var, byte b) {
        this.a = b;
        this.b = aqbVar;
        this.c = hi7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wpb wpbVar;
        byte b = this.a;
        hi7 hi7Var = this.c;
        aqb aqbVar = this.b;
        switch (b) {
            case 0:
                hi7Var.a(aqbVar.d1);
                return;
            default:
                aqbVar.getClass();
                byte b2 = 0;
                try {
                    try {
                        zpb zpbVar = aqbVar.d1;
                        if (zpbVar == null) {
                            zpbVar = new zpb();
                            aqbVar.d1 = zpbVar;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(aqbVar.L.getAbsolutePath());
                        int r = MediaController.r(mediaExtractor, false);
                        mediaExtractor.selectTrack(r);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(r);
                        if (trackFormat.containsKey("color-transfer")) {
                            zpbVar.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            zpbVar.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        aqbVar.d1 = aqbVar.d1;
                        wpbVar = new wpb(aqbVar, hi7Var, b2);
                    } catch (Exception e) {
                        pj4.g(e, true);
                        aqbVar.d1 = aqbVar.d1;
                        wpbVar = new wpb(aqbVar, hi7Var, b2);
                    }
                    cm.f3(wpbVar);
                    return;
                } catch (Throwable th) {
                    aqbVar.d1 = aqbVar.d1;
                    cm.f3(new wpb(aqbVar, hi7Var, b2));
                    throw th;
                }
        }
    }
}
