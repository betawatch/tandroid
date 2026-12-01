// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class zdf {
    public final wdf a;
    public final Integer b;

    public /* synthetic */ zdf(qob qobVar) {
        this.a = (wdf) qobVar.b;
        this.b = (Integer) qobVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zdf)) {
            return false;
        }
        zdf zdfVar = (zdf) obj;
        return s0f.a(this.a, zdfVar.a) && s0f.a(this.b, zdfVar.b) && s0f.a(null, null) && s0f.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
