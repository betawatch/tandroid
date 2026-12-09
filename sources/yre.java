// default package

import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class yre extends nte {
    public final loe a;

    public yre(loe loeVar) {
        this.a = loeVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        nte nteVar = (nte) obj;
        int zza = nteVar.zza();
        int c = nte.c((byte) 64);
        if (c != zza) {
            return c - nteVar.zza();
        }
        loe loeVar = ((yre) nteVar).a;
        loe loeVar2 = this.a;
        byte[] bArr = loeVar2.b;
        int length = bArr.length;
        byte[] bArr2 = loeVar.b;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return mme.a.compare(loeVar2.p(), loeVar.p());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || yre.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((yre) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(nte.c((byte) 64)), this.a});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        kke kkeVar;
        int i;
        boolean z;
        qke qkeVar = hle.d;
        hle hleVar = qkeVar.c;
        if (hleVar == null) {
            kke kkeVar2 = qkeVar.a;
            char[] cArr = kkeVar2.b;
            int i2 = 0;
            while (true) {
                if (i2 >= cArr.length) {
                    kkeVar = kkeVar2;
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
                        bqb.d("Cannot call upperCase() on a mixed-case alphabet");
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
                    kkeVar = new kke(kkeVar2.a.concat(".upperCase()"), cArr2);
                    byte[] bArr = kkeVar.g;
                    if (kkeVar2.h && !kkeVar.h) {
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
                                    bqb.d(qef.a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                                    return null;
                                }
                                copyOf[i5] = b;
                            }
                        }
                        kkeVar = new kke(kkeVar.a.concat(".ignoreCase()"), kkeVar.b, copyOf, true);
                    }
                }
            }
            hleVar = kkeVar == kkeVar2 ? qkeVar : new qke(kkeVar);
            qkeVar.c = hleVar;
        }
        byte[] p = this.a.p();
        return bh4.y("h'", hleVar.c(p.length, p), "'");
    }

    @Override // nte
    public final int zza() {
        return nte.c((byte) 64);
    }
}
