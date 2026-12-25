// default package

import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class yhf {
    public final ohf a;
    public final Integer b;

    public /* synthetic */ yhf(f5b f5bVar) {
        this.a = (ohf) f5bVar.b;
        this.b = (Integer) f5bVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof yhf)) {
            return false;
        }
        yhf yhfVar = (yhf) obj;
        return lif.a(this.a, yhfVar.a) && lif.a(this.b, yhfVar.b) && lif.a(null, null) && lif.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
