// default package

import android.media.VolumeProvider;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class zue extends VolumeProvider {
    public final /* synthetic */ l54 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zue(l54 l54Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = l54Var;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(int i) {
        l54 l54Var = this.a;
        ((pb5) ((t63) l54Var.f).d).a.post(new nb5(l54Var, i, (byte) 1));
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(int i) {
        l54 l54Var = this.a;
        ((pb5) ((t63) l54Var.f).d).a.post(new nb5(l54Var, i, (byte) 0));
    }
}
