// default package

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class w8d extends v8d {
    public w8d(d9d d9dVar, WindowInsets windowInsets) {
        super(d9dVar, windowInsets);
    }

    @Override // a9d
    public d9d a() {
        return d9d.h(null, this.c.consumeDisplayCutout());
    }

    @Override // a9d
    public dr3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new dr3(displayCutout);
    }

    @Override // u8d, a9d
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w8d)) {
            return false;
        }
        w8d w8dVar = (w8d) obj;
        return Objects.equals(this.c, w8dVar.c) && Objects.equals(this.g, w8dVar.g) && u8d.B(this.h, w8dVar.h);
    }

    @Override // a9d
    public int hashCode() {
        return this.c.hashCode();
    }
}
