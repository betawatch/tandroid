// default package

import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class v4f extends t5f {
    public final long a;

    public v4f(long j) {
        this.a = j;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        t5f t5fVar = (t5f) obj;
        if (zza() != t5fVar.zza()) {
            return zza() - t5fVar.zza();
        }
        long abs = Math.abs(this.a);
        long abs2 = Math.abs(((v4f) t5fVar).a);
        if (abs < abs2) {
            return -1;
        }
        return abs > abs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && v4f.class == obj.getClass() && this.a == ((v4f) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zza()), Long.valueOf(this.a)});
    }

    public final String toString() {
        return Long.toString(this.a);
    }

    @Override // t5f
    public final int zza() {
        return t5f.c(this.a >= 0 ? (byte) 0 : (byte) 32);
    }
}
