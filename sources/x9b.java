// default package

import j$.util.Objects;
import java.util.HashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class x9b {
    public final String a;
    public final ct5 b;
    public final ct5 c;
    public final ct5 d;

    public x9b(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = ct5.b(hashMap);
        this.c = ct5.b(hashMap2);
        this.d = ct5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x9b)) {
            return false;
        }
        x9b x9bVar = (x9b) obj;
        return Objects.equals(this.a, x9bVar.a) && this.b.equals(x9bVar.b) && this.c.equals(x9bVar.c) && this.d.equals(x9bVar.d);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d);
    }
}
