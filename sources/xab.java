// default package

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class xab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bbb b;
    public final /* synthetic */ i87 c;

    public /* synthetic */ xab(bbb bbbVar, i87 i87Var, byte b) {
        this.a = b;
        this.b = bbbVar;
        this.c = i87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xab xabVar;
        byte b = this.a;
        i87 i87Var = this.c;
        bbb bbbVar = this.b;
        switch (b) {
            case 0:
                i87Var.a(bbbVar.d1);
                return;
            default:
                bbbVar.getClass();
                byte b2 = 0;
                try {
                    try {
                        abb abbVar = bbbVar.d1;
                        if (abbVar == null) {
                            abbVar = new abb();
                            bbbVar.d1 = abbVar;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(bbbVar.L.getAbsolutePath());
                        int r = MediaController.r(mediaExtractor, false);
                        mediaExtractor.selectTrack(r);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(r);
                        if (trackFormat.containsKey("color-transfer")) {
                            abbVar.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            abbVar.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        bbbVar.d1 = bbbVar.d1;
                        xabVar = new xab(bbbVar, i87Var, b2);
                    } catch (Exception e) {
                        qe4.g(e, true);
                        bbbVar.d1 = bbbVar.d1;
                        xabVar = new xab(bbbVar, i87Var, b2);
                    }
                    pm.h3(xabVar);
                    return;
                } catch (Throwable th) {
                    bbbVar.d1 = bbbVar.d1;
                    pm.h3(new xab(bbbVar, i87Var, b2));
                    throw th;
                }
        }
    }
}
