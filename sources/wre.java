// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class wre extends use {
    public final long a;

    public wre(long j) {
        this.a = j;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        use useVar = (use) obj;
        if (zza() != useVar.zza()) {
            return zza() - useVar.zza();
        }
        long abs = Math.abs(this.a);
        long abs2 = Math.abs(((wre) useVar).a);
        if (abs < abs2) {
            return -1;
        }
        return abs > abs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && wre.class == obj.getClass() && this.a == ((wre) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zza()), Long.valueOf(this.a)});
    }

    public final String toString() {
        return Long.toString(this.a);
    }

    @Override // use
    public final int zza() {
        return use.c(this.a >= 0 ? (byte) 0 : (byte) 32);
    }
}
