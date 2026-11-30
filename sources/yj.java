// default package

import android.net.Uri;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
