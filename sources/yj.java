// default package

import android.net.Uri;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class yj implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ak b;

    public /* synthetic */ yj(ak akVar, byte b) {
        this.a = b;
        this.b = akVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ak akVar = this.b;
        switch (b) {
            case 0:
                akVar.a.unregisterReceiver(akVar.d);
                break;
            case 1:
                akVar.a();
                break;
            default:
                Uri uri = ak.g;
                akVar.b();
                break;
        }
    }
}
