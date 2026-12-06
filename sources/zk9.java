// default package

import android.content.res.Resources;
import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zk9 {
    public final Resources a;
    public final Resources.Theme b;

    public zk9(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zk9.class == obj.getClass()) {
            zk9 zk9Var = (zk9) obj;
            if (this.a.equals(zk9Var.a) && Objects.equals(this.b, zk9Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
