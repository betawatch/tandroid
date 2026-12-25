// default package

import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class z5f extends x6f {
    public final long a;

    public z5f(long j) {
        this.a = j;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        x6f x6fVar = (x6f) obj;
        if (zza() != x6fVar.zza()) {
            return zza() - x6fVar.zza();
        }
        long abs = Math.abs(this.a);
        long abs2 = Math.abs(((z5f) x6fVar).a);
        if (abs < abs2) {
            return -1;
        }
        return abs > abs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && z5f.class == obj.getClass() && this.a == ((z5f) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zza()), Long.valueOf(this.a)});
    }

    public final String toString() {
        return Long.toString(this.a);
    }

    @Override // x6f
    public final int zza() {
        return x6f.c(this.a >= 0 ? (byte) 0 : (byte) 32);
    }
}
