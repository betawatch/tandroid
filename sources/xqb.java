// default package

import org.telegram.messenger.voip.OrientationHelper;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class xqb extends OrientationHelper {
    public final /* synthetic */ zqb a;

    public xqb(zqb zqbVar) {
        this.a = zqbVar;
    }

    @Override // org.telegram.messenger.voip.OrientationHelper
    public final void onOrientationUpdate(int i) {
        zqb zqbVar = this.a;
        if (zqbVar.x) {
            return;
        }
        zqbVar.f();
    }
}
