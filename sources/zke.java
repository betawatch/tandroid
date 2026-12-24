// default package

import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zke {
    public final ayf a;
    public final Boolean b;
    public final a5g c;

    public /* synthetic */ zke(g5e g5eVar) {
        this.a = (ayf) g5eVar.b;
        this.b = (Boolean) g5eVar.c;
        this.c = (a5g) g5eVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zke)) {
            return false;
        }
        zke zkeVar = (zke) obj;
        return tjf.a(this.a, zkeVar.a) && tjf.a(this.b, zkeVar.b) && tjf.a(null, null) && tjf.a(this.c, zkeVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
