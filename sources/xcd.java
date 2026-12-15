// default package

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class xcd extends wcd {
    public xcd(edd eddVar, WindowInsets windowInsets) {
        super(eddVar, windowInsets);
    }

    @Override // bdd
    public edd a() {
        return edd.h(null, this.c.consumeDisplayCutout());
    }

    @Override // bdd
    public zr3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new zr3(displayCutout);
    }

    @Override // vcd, bdd
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xcd)) {
            return false;
        }
        xcd xcdVar = (xcd) obj;
        return Objects.equals(this.c, xcdVar.c) && Objects.equals(this.g, xcdVar.g) && vcd.B(this.h, xcdVar.h);
    }

    @Override // bdd
    public int hashCode() {
        return this.c.hashCode();
    }
}
