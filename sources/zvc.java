// default package

import android.media.VolumeProvider;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zvc extends VolumeProvider {
    public final /* synthetic */ s04 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zvc(s04 s04Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = s04Var;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(int i) {
        s04 s04Var = this.a;
        ((t35) ((oo3) s04Var.f).d).a.post(new r35(s04Var, i, (byte) 1));
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(int i) {
        s04 s04Var = this.a;
        ((t35) ((oo3) s04Var.f).d).a.post(new r35(s04Var, i, (byte) 0));
    }
}
