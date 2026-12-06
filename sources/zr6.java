// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class zr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ wd c;

    public /* synthetic */ zr6(wd wdVar, boolean[] zArr, byte b) {
        this.a = b;
        this.c = wdVar;
        this.b = zArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean[] zArr = this.b;
        wd wdVar = this.c;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (!zArr[0]) {
                    wdVar.show();
                    break;
                }
                break;
            case 1:
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                if (!zArr[0]) {
                    wdVar.show();
                    break;
                }
                break;
            case 2:
                ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                try {
                    if (wdVar.isShowing()) {
                        wdVar.dismiss();
                    } else {
                        zArr[0] = true;
                    }
                    break;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            default:
                ConcurrentHashMap concurrentHashMap4 = MediaController.W1;
                try {
                    if (wdVar.isShowing()) {
                        wdVar.dismiss();
                    } else {
                        zArr[0] = true;
                    }
                    break;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
        }
    }

    public /* synthetic */ zr6(boolean[] zArr, wd wdVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = wdVar;
    }
}
