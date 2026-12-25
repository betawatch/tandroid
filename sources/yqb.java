// default package

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class yqb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ crb b;
    public final /* synthetic */ bi7 c;

    public /* synthetic */ yqb(crb crbVar, bi7 bi7Var, byte b) {
        this.a = b;
        this.b = crbVar;
        this.c = bi7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yqb yqbVar;
        byte b = this.a;
        bi7 bi7Var = this.c;
        crb crbVar = this.b;
        switch (b) {
            case 0:
                bi7Var.a(crbVar.d1);
                return;
            default:
                crbVar.getClass();
                byte b2 = 0;
                try {
                    try {
                        brb brbVar = crbVar.d1;
                        if (brbVar == null) {
                            brbVar = new brb();
                            crbVar.d1 = brbVar;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(crbVar.L.getAbsolutePath());
                        int r = MediaController.r(mediaExtractor, false);
                        mediaExtractor.selectTrack(r);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(r);
                        if (trackFormat.containsKey("color-transfer")) {
                            brbVar.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            brbVar.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        crbVar.d1 = crbVar.d1;
                        yqbVar = new yqb(crbVar, bi7Var, b2);
                    } catch (Exception e) {
                        rk4.g(e, true);
                        crbVar.d1 = crbVar.d1;
                        yqbVar = new yqb(crbVar, bi7Var, b2);
                    }
                    cn.g3(yqbVar);
                    return;
                } catch (Throwable th) {
                    crbVar.d1 = crbVar.d1;
                    cn.g3(new yqb(crbVar, bi7Var, b2));
                    throw th;
                }
        }
    }
}
