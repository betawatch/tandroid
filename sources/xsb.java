// default package

import org.telegram.messenger.voip.OrientationHelper;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
