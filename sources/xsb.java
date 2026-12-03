// default package

import org.telegram.messenger.voip.OrientationHelper;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
