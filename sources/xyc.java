// default package

import android.media.VolumeProvider;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class xyc extends VolumeProvider {
    public final /* synthetic */ p14 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xyc(p14 p14Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = p14Var;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(int i) {
        p14 p14Var = this.a;
        ((y55) ((lp3) p14Var.f).d).a.post(new w55(p14Var, i, (byte) 1));
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(int i) {
        p14 p14Var = this.a;
        ((y55) ((lp3) p14Var.f).d).a.post(new w55(p14Var, i, (byte) 0));
    }
}
