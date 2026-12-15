// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class wt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ de c;

    public /* synthetic */ wt6(de deVar, boolean[] zArr, byte b) {
        this.a = b;
        this.c = deVar;
        this.b = zArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean[] zArr = this.b;
        de deVar = this.c;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                if (!zArr[0]) {
                    deVar.show();
                    break;
                }
                break;
            case 1:
                ConcurrentHashMap concurrentHashMap2 = MediaController.K1;
                if (!zArr[0]) {
                    deVar.show();
                    break;
                }
                break;
            case 2:
                ConcurrentHashMap concurrentHashMap3 = MediaController.K1;
                try {
                    if (deVar.isShowing()) {
                        deVar.dismiss();
                    } else {
                        zArr[0] = true;
                    }
                    break;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            default:
                ConcurrentHashMap concurrentHashMap4 = MediaController.K1;
                try {
                    if (deVar.isShowing()) {
                        deVar.dismiss();
                    } else {
                        zArr[0] = true;
                    }
                    break;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    return;
                }
        }
    }

    public /* synthetic */ wt6(boolean[] zArr, de deVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = deVar;
    }
}
