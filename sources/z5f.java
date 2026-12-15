// default package

import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class z5f {
    public final p5f a;
    public final Integer b;

    public /* synthetic */ z5f(jgc jgcVar) {
        this.a = (p5f) jgcVar.b;
        this.b = (Integer) jgcVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z5f)) {
            return false;
        }
        z5f z5fVar = (z5f) obj;
        return x5f.a(this.a, z5fVar.a) && x5f.a(this.b, z5fVar.b) && x5f.a(null, null) && x5f.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
