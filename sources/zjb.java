// default package

import j$.util.Objects;
import java.util.HashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zjb {
    public final String a;
    public final yz5 b;
    public final yz5 c;
    public final yz5 d;

    public zjb(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = yz5.b(hashMap);
        this.c = yz5.b(hashMap2);
        this.d = yz5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zjb)) {
            return false;
        }
        zjb zjbVar = (zjb) obj;
        return Objects.equals(this.a, zjbVar.a) && this.b.equals(zjbVar.b) && this.c.equals(zjbVar.c) && this.d.equals(zjbVar.d);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d);
    }
}
