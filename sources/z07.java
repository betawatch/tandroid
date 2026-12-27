// default package

import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z07 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qhe b;
    public final /* synthetic */ Uri c;

    public /* synthetic */ z07(qhe qheVar, Uri uri, byte b) {
        this.a = b;
        this.b = qheVar;
        this.c = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Uri uri = this.c;
        qhe qheVar = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                qheVar.a(uri);
                break;
            default:
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                qheVar.a(uri);
                break;
        }
    }
}
