// default package

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class xrb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bsb b;
    public final /* synthetic */ sj7 c;

    public /* synthetic */ xrb(bsb bsbVar, sj7 sj7Var, byte b) {
        this.a = b;
        this.b = bsbVar;
        this.c = sj7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xrb xrbVar;
        byte b = this.a;
        sj7 sj7Var = this.c;
        bsb bsbVar = this.b;
        switch (b) {
            case 0:
                sj7Var.a(bsbVar.d1);
                return;
            default:
                bsbVar.getClass();
                byte b2 = 0;
                try {
                    try {
                        asb asbVar = bsbVar.d1;
                        if (asbVar == null) {
                            asbVar = new asb();
                            bsbVar.d1 = asbVar;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(bsbVar.L.getAbsolutePath());
                        int r = MediaController.r(mediaExtractor, false);
                        mediaExtractor.selectTrack(r);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(r);
                        if (trackFormat.containsKey("color-transfer")) {
                            asbVar.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            asbVar.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        bsbVar.d1 = bsbVar.d1;
                        xrbVar = new xrb(bsbVar, sj7Var, b2);
                    } catch (Exception e) {
                        tk4.g(e, true);
                        bsbVar.d1 = bsbVar.d1;
                        xrbVar = new xrb(bsbVar, sj7Var, b2);
                    }
                    cn.g3(xrbVar);
                    return;
                } catch (Throwable th) {
                    bsbVar.d1 = bsbVar.d1;
                    cn.g3(new xrb(bsbVar, sj7Var, b2));
                    throw th;
                }
        }
    }
}
