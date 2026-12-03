// default package

import org.telegram.messenger.voip.OrientationHelper;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class wsb extends OrientationHelper {
    public final /* synthetic */ ysb a;

    public wsb(ysb ysbVar) {
        this.a = ysbVar;
    }

    @Override // org.telegram.messenger.voip.OrientationHelper
    public final void onOrientationUpdate(int i) {
        ysb ysbVar = this.a;
        if (ysbVar.x) {
            return;
        }
        ysbVar.f();
    }
}
