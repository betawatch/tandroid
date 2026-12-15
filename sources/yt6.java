// default package

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class yt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zmc b;
    public final /* synthetic */ Uri c;

    public /* synthetic */ yt6(zmc zmcVar, Uri uri, byte b) {
        this.a = b;
        this.b = zmcVar;
        this.c = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        zmc zmcVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                zmcVar.a(uri);
                break;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.K1;
                zmcVar.a(uri);
                break;
        }
    }
}
