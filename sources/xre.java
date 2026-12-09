// default package

import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class xre extends nte {
    public final boolean a;

    public xre(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        nte nteVar = (nte) obj;
        int zza = nteVar.zza();
        int c = nte.c((byte) -32);
        if (c != zza) {
            return c - nteVar.zza();
        }
        return (true != this.a ? 20 : 21) - (true != ((xre) nteVar).a ? 20 : 21);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && xre.class == obj.getClass() && this.a == ((xre) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(nte.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override // nte
    public final int zza() {
        return nte.c((byte) -32);
    }
}
