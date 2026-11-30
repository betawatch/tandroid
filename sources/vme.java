// default package

import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class vme extends gne {
    public final String a;

    public vme(String str) {
        this.a = str;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        gne gneVar = (gne) obj;
        int zza = gneVar.zza();
        int c = gne.c((byte) 96);
        if (c != zza) {
            return c - gneVar.zza();
        }
        String str = ((vme) gneVar).a;
        int length = str.length();
        String str2 = this.a;
        if (str2.length() == length) {
            return str2.compareTo(str);
        }
        return str2.length() - str.length();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || vme.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((vme) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(gne.c((byte) 96)), this.a});
    }

    public final String toString() {
        return b00.k(new StringBuilder("\""), this.a, "\"");
    }

    @Override // gne
    public final int zza() {
        return gne.c((byte) 96);
    }
}
