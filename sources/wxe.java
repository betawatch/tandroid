// default package

import java.util.Arrays;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class wxe extends uye {
    public final long a;

    public wxe(long j) {
        this.a = j;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        uye uyeVar = (uye) obj;
        if (zza() != uyeVar.zza()) {
            return zza() - uyeVar.zza();
        }
        long abs = Math.abs(this.a);
        long abs2 = Math.abs(((wxe) uyeVar).a);
        if (abs < abs2) {
            return -1;
        }
        return abs > abs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && wxe.class == obj.getClass() && this.a == ((wxe) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zza()), Long.valueOf(this.a)});
    }

    public final String toString() {
        return Long.toString(this.a);
    }

    @Override // uye
    public final int zza() {
        return uye.c(this.a >= 0 ? (byte) 0 : (byte) 32);
    }
}
