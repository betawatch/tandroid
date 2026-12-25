// default package

import j$.util.Objects;
import java.util.HashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ykb {
    public final String a;
    public final b16 b;
    public final b16 c;
    public final b16 d;

    public ykb(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = b16.b(hashMap);
        this.c = b16.b(hashMap2);
        this.d = b16.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ykb)) {
            return false;
        }
        ykb ykbVar = (ykb) obj;
        return Objects.equals(this.a, ykbVar.a) && this.b.equals(ykbVar.b) && this.c.equals(ykbVar.c) && this.d.equals(ykbVar.d);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d);
    }
}
