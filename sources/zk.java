// default package

import android.net.Uri;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class zk implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bl b;

    public /* synthetic */ zk(bl blVar, byte b) {
        this.a = b;
        this.b = blVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bl blVar = this.b;
        switch (b) {
            case 0:
                blVar.a.unregisterReceiver(blVar.d);
                break;
            case 1:
                blVar.a();
                break;
            default:
                Uri uri = bl.g;
                blVar.b();
                break;
        }
    }
}
