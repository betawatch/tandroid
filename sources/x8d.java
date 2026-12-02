// default package

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public class x8d extends w8d {
    public x8d(e9d e9dVar, WindowInsets windowInsets) {
        super(e9dVar, windowInsets);
    }

    @Override // b9d
    public e9d a() {
        return e9d.h(null, this.c.consumeDisplayCutout());
    }

    @Override // b9d
    public dr3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new dr3(displayCutout);
    }

    @Override // v8d, b9d
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x8d)) {
            return false;
        }
        x8d x8dVar = (x8d) obj;
        return Objects.equals(this.c, x8dVar.c) && Objects.equals(this.g, x8dVar.g) && v8d.B(this.h, x8dVar.h);
    }

    @Override // b9d
    public int hashCode() {
        return this.c.hashCode();
    }
}
