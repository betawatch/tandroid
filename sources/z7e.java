// default package

import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class z7e {
    public final clf a;
    public final Boolean b;
    public final esf c;

    public /* synthetic */ z7e(zxd zxdVar) {
        this.a = (clf) zxdVar.b;
        this.b = (Boolean) zxdVar.c;
        this.c = (esf) zxdVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z7e)) {
            return false;
        }
        z7e z7eVar = (z7e) obj;
        return h6f.a(this.a, z7eVar.a) && h6f.a(this.b, z7eVar.b) && h6f.a(null, null) && h6f.a(this.c, z7eVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
