// default package

import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zqe extends pse {
    public final boolean a;

    public zqe(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        pse pseVar = (pse) obj;
        int zza = pseVar.zza();
        int c = pse.c((byte) -32);
        if (c != zza) {
            return c - pseVar.zza();
        }
        return (true != this.a ? 20 : 21) - (true != ((zqe) pseVar).a ? 20 : 21);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && zqe.class == obj.getClass() && this.a == ((zqe) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(pse.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override // pse
    public final int zza() {
        return pse.c((byte) -32);
    }
}
