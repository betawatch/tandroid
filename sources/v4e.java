// default package

import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class v4e {
    public final q8f a;
    public final Boolean b;
    public final cdf c;

    public /* synthetic */ v4e(byd bydVar) {
        this.a = (q8f) bydVar.b;
        this.b = (Boolean) bydVar.c;
        this.c = (cdf) bydVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v4e)) {
            return false;
        }
        v4e v4eVar = (v4e) obj;
        return j6f.a(this.a, v4eVar.a) && j6f.a(this.b, v4eVar.b) && j6f.a(null, null) && j6f.a(this.c, v4eVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
