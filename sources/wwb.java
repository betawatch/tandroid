// default package

import org.telegram.messenger.voip.OrientationHelper;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class wwb extends OrientationHelper {
    public final /* synthetic */ ywb a;

    public wwb(ywb ywbVar) {
        this.a = ywbVar;
    }

    @Override // org.telegram.messenger.voip.OrientationHelper
    public final void onOrientationUpdate(int i) {
        ywb ywbVar = this.a;
        if (ywbVar.x) {
            return;
        }
        ywbVar.f();
    }
}
