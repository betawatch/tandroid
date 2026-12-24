// default package

import java.util.Arrays;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class v9f {
    public final l9f a;
    public final Integer b;

    public /* synthetic */ v9f(awb awbVar) {
        this.a = (l9f) awbVar.b;
        this.b = (Integer) awbVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v9f)) {
            return false;
        }
        v9f v9fVar = (v9f) obj;
        return o9f.a(this.a, v9fVar.a) && o9f.a(this.b, v9fVar.b) && o9f.a(null, null) && o9f.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
