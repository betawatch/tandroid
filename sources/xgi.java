// default package

import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class xgi {
    public final ugi a;
    public final Integer b;

    public /* synthetic */ xgi(mqg mqgVar) {
        this.a = (ugi) mqgVar.a;
        this.b = (Integer) mqgVar.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof xgi)) {
            return false;
        }
        xgi xgiVar = (xgi) obj;
        return t5i.a(this.a, xgiVar.a) && t5i.a(this.b, xgiVar.b) && t5i.a(null, null) && t5i.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
