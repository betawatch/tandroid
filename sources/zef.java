// default package

import java.util.Arrays;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
