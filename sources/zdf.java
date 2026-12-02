// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
