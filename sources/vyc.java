// default package

import android.media.VolumeProvider;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class vyc extends VolumeProvider {
    public final /* synthetic */ p14 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vyc(p14 p14Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = p14Var;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(int i) {
        p14 p14Var = this.a;
        ((w55) ((lp3) p14Var.f).d).a.post(new u55(p14Var, i, (byte) 1));
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(int i) {
        p14 p14Var = this.a;
        ((w55) ((lp3) p14Var.f).d).a.post(new u55(p14Var, i, (byte) 0));
    }
}
