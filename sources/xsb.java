// default package

import org.telegram.messenger.voip.OrientationHelper;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
