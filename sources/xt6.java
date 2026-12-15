// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class xt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ de c;

    public /* synthetic */ xt6(de deVar, boolean[] zArr, byte b) {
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
                    cg4.g(e, true);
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
                    cg4.g(e2, true);
                    return;
                }
        }
    }

    public /* synthetic */ xt6(boolean[] zArr, de deVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = deVar;
    }
}
