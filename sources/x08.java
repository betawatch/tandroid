// default package

import org.telegram.messenger.PushListenerController;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class x08 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;

    public /* synthetic */ x08(int i, String str) {
        this.c = i;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                e41 t = e18.h().t(ii6.a0(null, null, i, str), null);
                t.u = true;
                t.j();
                break;
            default:
                PushListenerController.lambda$sendRegistrationToServer$1(str, i);
                break;
        }
    }

    public /* synthetic */ x08(String str, int i) {
        this.b = str;
        this.c = i;
    }
}
