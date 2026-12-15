// default package

import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class wif {
    public final tif a;
    public final Integer b;

    public /* synthetic */ wif(bza bzaVar) {
        this.a = (tif) bzaVar.b;
        this.b = (Integer) bzaVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wif)) {
            return false;
        }
        wif wifVar = (wif) obj;
        return x5f.a(this.a, wifVar.a) && x5f.a(this.b, wifVar.b) && x5f.a(null, null) && x5f.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
