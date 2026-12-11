// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class zs6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ ce c;

    public /* synthetic */ zs6(ce ceVar, boolean[] zArr, byte b) {
        this.a = b;
        this.c = ceVar;
        this.b = zArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean[] zArr = this.b;
        ce ceVar = this.c;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.J1;
                if (!zArr[0]) {
                    ceVar.show();
                    break;
                }
                break;
            case 1:
                ConcurrentHashMap concurrentHashMap2 = MediaController.J1;
                if (!zArr[0]) {
                    ceVar.show();
                    break;
                }
                break;
            case 2:
                ConcurrentHashMap concurrentHashMap3 = MediaController.J1;
                try {
                    if (ceVar.isShowing()) {
                        ceVar.dismiss();
                    } else {
                        zArr[0] = true;
                    }
                    break;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            default:
                ConcurrentHashMap concurrentHashMap4 = MediaController.J1;
                try {
                    if (ceVar.isShowing()) {
                        ceVar.dismiss();
                    } else {
                        zArr[0] = true;
                    }
                    break;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
        }
    }

    public /* synthetic */ zs6(boolean[] zArr, ce ceVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = ceVar;
    }
}
