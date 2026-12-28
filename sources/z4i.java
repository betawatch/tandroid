// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class z4i {
    public final String a;
    public final String b;
    public final boolean c;

    public z4i(String str, String str2, boolean z) {
        dvh.f(str);
        this.a = str;
        dvh.f(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z4i)) {
            return false;
        }
        z4i z4iVar = (z4i) obj;
        return tth.a(this.a, z4iVar.a) && tth.a(this.b, z4iVar.b) && tth.a(null, null) && this.c == z4iVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, 4225, Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        dvh.h(null);
        throw null;
    }
}
