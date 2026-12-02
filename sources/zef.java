// default package

import java.util.Arrays;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class zef {
    public final wef a;
    public final Integer b;

    public /* synthetic */ zef(qib qibVar) {
        this.a = (wef) qibVar.b;
        this.b = (Integer) qibVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zef)) {
            return false;
        }
        zef zefVar = (zef) obj;
        return q1f.a(this.a, zefVar.a) && q1f.a(this.b, zefVar.b) && q1f.a(null, null) && q1f.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
