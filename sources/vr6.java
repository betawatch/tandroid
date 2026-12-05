// default package

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class vr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fkc b;
    public final /* synthetic */ Uri c;

    public /* synthetic */ vr6(fkc fkcVar, Uri uri, byte b) {
        this.a = b;
        this.b = fkcVar;
        this.c = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        fkc fkcVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                fkcVar.a(uri);
                break;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                fkcVar.a(uri);
                break;
        }
    }
}
