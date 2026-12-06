// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zo {
    public final int a;
    public final so b;
    public final po c;
    public final String d;

    public zo(so soVar, po poVar, String str) {
        this.b = soVar;
        this.c = poVar;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{soVar, poVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zo)) {
            return false;
        }
        zo zoVar = (zo) obj;
        return o3f.a(this.b, zoVar.b) && o3f.a(this.c, zoVar.c) && o3f.a(this.d, zoVar.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
