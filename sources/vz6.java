// default package

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class vz6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yvc b;
    public final /* synthetic */ Uri c;

    public /* synthetic */ vz6(yvc yvcVar, Uri uri, byte b) {
        this.a = b;
        this.b = yvcVar;
        this.c = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        yvc yvcVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                yvcVar.a(uri);
                break;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                yvcVar.a(uri);
                break;
        }
    }
}
