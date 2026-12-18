// default package

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class vnd extends und {
    public vnd(cod codVar, WindowInsets windowInsets) {
        super(codVar, windowInsets);
    }

    @Override // znd
    public cod a() {
        return cod.h(null, this.c.consumeDisplayCutout());
    }

    @Override // znd
    public ru3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new ru3(displayCutout);
    }

    @Override // tnd, znd
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vnd)) {
            return false;
        }
        vnd vndVar = (vnd) obj;
        return Objects.equals(this.c, vndVar.c) && Objects.equals(this.g, vndVar.g) && tnd.B(this.h, vndVar.h);
    }

    @Override // znd
    public int hashCode() {
        return this.c.hashCode();
    }
}
