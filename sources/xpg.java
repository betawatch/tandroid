// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class xpg extends mrg {
    public final kmg a;

    public xpg(kmg kmgVar) {
        this.a = kmgVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        mrg mrgVar = (mrg) obj;
        int zza = mrgVar.zza();
        int c = mrg.c((byte) 64);
        if (c != zza) {
            return c - mrgVar.zza();
        }
        kmg kmgVar = ((xpg) mrgVar).a;
        kmg kmgVar2 = this.a;
        byte[] bArr = kmgVar2.b;
        int length = bArr.length;
        byte[] bArr2 = kmgVar.b;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return lkg.a.compare(kmgVar2.p(), kmgVar.p());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xpg.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((xpg) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(mrg.c((byte) 64)), this.a});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        jig jigVar;
        int i;
        boolean z;
        pig pigVar = gjg.d;
        gjg gjgVar = pigVar.c;
        if (gjgVar == null) {
            jig jigVar2 = pigVar.a;
            char[] cArr = jigVar2.b;
            int i2 = 0;
            while (true) {
                if (i2 >= cArr.length) {
                    jigVar = jigVar2;
                    break;
                }
                char c = cArr[i2];
                if (c < 'a' || c > 'z') {
                    i2++;
                } else {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= cArr.length) {
                            z = false;
                            break;
                        }
                        char c2 = cArr[i3];
                        if (c2 >= 'A' && c2 <= 'Z') {
                            z = true;
                            break;
                        }
                        i3++;
                    }
                    if (z) {
                        dld.b("Cannot call upperCase() on a mixed-case alphabet");
                        return null;
                    }
                    char[] cArr2 = new char[cArr.length];
                    for (int i4 = 0; i4 < cArr.length; i4++) {
                        char c3 = cArr[i4];
                        if (c3 >= 97 && c3 <= 122) {
                            c3 ^= 32;
                        }
                        cArr2[i4] = (char) c3;
                    }
                    jigVar = new jig(jigVar2.a.concat(".upperCase()"), cArr2);
                    byte[] bArr = jigVar.g;
                    if (jigVar2.h && !jigVar.h) {
                        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                        for (i = 65; i <= 90; i++) {
                            int i5 = i | 32;
                            byte b = bArr[i];
                            byte b2 = bArr[i5];
                            if (b == -1) {
                                copyOf[i] = b2;
                            } else {
                                char c4 = (char) i;
                                char c5 = (char) i5;
                                if (b2 != -1) {
                                    dld.b(hdh.a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                                    return null;
                                }
                                copyOf[i5] = b;
                            }
                        }
                        jigVar = new jig(jigVar.a.concat(".ignoreCase()"), jigVar.b, copyOf, true);
                    }
                }
            }
            gjgVar = jigVar == jigVar2 ? pigVar : new pig(jigVar);
            pigVar.c = gjgVar;
        }
        byte[] p = this.a.p();
        return qz6.n("h'", gjgVar.c(p.length, p), "'");
    }

    @Override // mrg
    public final int zza() {
        return mrg.c((byte) 64);
    }
}
