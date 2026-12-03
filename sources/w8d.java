// default package

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
    public er3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new er3(displayCutout);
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
