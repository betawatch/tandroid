// default package

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class zzf extends yzf {
    public zzf(g0g g0gVar, WindowInsets windowInsets) {
        super(g0gVar, windowInsets);
    }

    @Override // d0g
    public g0g a() {
        return g0g.h(null, this.c.consumeDisplayCutout());
    }

    @Override // d0g
    public rs3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new rs3(displayCutout);
    }

    @Override // xzf, d0g
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzf)) {
            return false;
        }
        zzf zzfVar = (zzf) obj;
        return Objects.equals(this.c, zzfVar.c) && Objects.equals(this.g, zzfVar.g) && xzf.B(this.h, zzfVar.h);
    }

    @Override // d0g
    public int hashCode() {
        return this.c.hashCode();
    }
}
