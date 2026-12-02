// default package

import org.telegram.messenger.voip.OrientationHelper;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class xsb extends OrientationHelper {
    public final /* synthetic */ zsb a;

    public xsb(zsb zsbVar) {
        this.a = zsbVar;
    }

    @Override // org.telegram.messenger.voip.OrientationHelper
    public final void onOrientationUpdate(int i) {
        zsb zsbVar = this.a;
        if (zsbVar.x) {
            return;
        }
        zsbVar.f();
    }
}
