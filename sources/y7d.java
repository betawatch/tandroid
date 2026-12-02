// default package

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public class y7d extends x7d {
    public y7d(f8d f8dVar, WindowInsets windowInsets) {
        super(f8dVar, windowInsets);
    }

    @Override // c8d
    public f8d a() {
        return f8d.h(null, this.c.consumeDisplayCutout());
    }

    @Override // c8d
    public iq3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new iq3(displayCutout);
    }

    @Override // w7d, c8d
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y7d)) {
            return false;
        }
        y7d y7dVar = (y7d) obj;
        return Objects.equals(this.c, y7dVar.c) && Objects.equals(this.g, y7dVar.g) && w7d.B(this.h, y7dVar.h);
    }

    @Override // c8d
    public int hashCode() {
        return this.c.hashCode();
    }
}
