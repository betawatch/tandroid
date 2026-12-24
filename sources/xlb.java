// default package

import j$.util.Objects;
import java.util.HashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class xlb {
    public final String a;
    public final f16 b;
    public final f16 c;
    public final f16 d;

    public xlb(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = f16.b(hashMap);
        this.c = f16.b(hashMap2);
        this.d = f16.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xlb)) {
            return false;
        }
        xlb xlbVar = (xlb) obj;
        return Objects.equals(this.a, xlbVar.a) && this.b.equals(xlbVar.b) && this.c.equals(xlbVar.c) && this.d.equals(xlbVar.d);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d);
    }
}
