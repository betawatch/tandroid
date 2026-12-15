// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class vgb extends hf8 {
    public final /* synthetic */ wgb G3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vgb(wgb wgbVar, Context context, smb smbVar, ff8 ff8Var, s83 s83Var) {
        super(context, smbVar, ff8Var, s83Var);
        this.G3 = wgbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (ep5.c) {
            ep5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // hf8
    public final boolean w0() {
        return getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.G3.f.getCurrentItem();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (ep5.c) {
            ep5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
