// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zog extends xpg {
    public final long a;

    public zog(long j) {
        this.a = j;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        xpg xpgVar = (xpg) obj;
        if (zza() != xpgVar.zza()) {
            return zza() - xpgVar.zza();
        }
        long abs = Math.abs(this.a);
        long abs2 = Math.abs(((zog) xpgVar).a);
        if (abs < abs2) {
            return -1;
        }
        return abs > abs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && zog.class == obj.getClass() && this.a == ((zog) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zza()), Long.valueOf(this.a)});
    }

    public final String toString() {
        return Long.toString(this.a);
    }

    @Override // xpg
    public final int zza() {
        return xpg.c(this.a >= 0 ? (byte) 0 : (byte) 32);
    }
}
