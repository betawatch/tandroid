// default package

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class xt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xmc b;
    public final /* synthetic */ Uri c;

    public /* synthetic */ xt6(xmc xmcVar, Uri uri, byte b) {
        this.a = b;
        this.b = xmcVar;
        this.c = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        xmc xmcVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                xmcVar.a(uri);
                break;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.K1;
                xmcVar.a(uri);
                break;
        }
    }
}
