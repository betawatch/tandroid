// default package

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class x7d extends w7d {
    public x7d(e8d e8dVar, WindowInsets windowInsets) {
        super(e8dVar, windowInsets);
    }

    @Override // b8d
    public e8d a() {
        return e8d.h(null, this.c.consumeDisplayCutout());
    }

    @Override // b8d
    public jq3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new jq3(displayCutout);
    }

    @Override // v7d, b8d
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x7d)) {
            return false;
        }
        x7d x7dVar = (x7d) obj;
        return Objects.equals(this.c, x7dVar.c) && Objects.equals(this.g, x7dVar.g) && v7d.B(this.h, x7dVar.h);
    }

    @Override // b8d
    public int hashCode() {
        return this.c.hashCode();
    }
}
