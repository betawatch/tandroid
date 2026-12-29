// default package

import org.telegram.messenger.voip.OrientationHelper;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zke extends OrientationHelper {
    public final /* synthetic */ ble a;

    public zke(ble bleVar) {
        this.a = bleVar;
    }

    @Override // org.telegram.messenger.voip.OrientationHelper
    public final void onOrientationUpdate(int i) {
        ble bleVar = this.a;
        if (bleVar.x) {
            return;
        }
        bleVar.f();
    }
}
