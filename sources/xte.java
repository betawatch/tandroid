// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class xte extends mve {
    public final kqe a;

    public xte(kqe kqeVar) {
        this.a = kqeVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        mve mveVar = (mve) obj;
        int zza = mveVar.zza();
        int c = mve.c((byte) 64);
        if (c != zza) {
            return c - mveVar.zza();
        }
        kqe kqeVar = ((xte) mveVar).a;
        kqe kqeVar2 = this.a;
        byte[] bArr = kqeVar2.b;
        int length = bArr.length;
        byte[] bArr2 = kqeVar.b;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return loe.a.compare(kqeVar2.p(), kqeVar.p());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xte.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((xte) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(mve.c((byte) 64)), this.a});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        jme jmeVar;
        int i;
        boolean z;
        pme pmeVar = gne.d;
        gne gneVar = pmeVar.c;
        if (gneVar == null) {
            jme jmeVar2 = pmeVar.a;
            char[] cArr = jmeVar2.b;
            int i2 = 0;
            while (true) {
                if (i2 >= cArr.length) {
                    jmeVar = jmeVar2;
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
                        vrb.b("Cannot call upperCase() on a mixed-case alphabet");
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
                    jmeVar = new jme(jmeVar2.a.concat(".upperCase()"), cArr2);
                    byte[] bArr = jmeVar.g;
                    if (jmeVar2.h && !jmeVar.h) {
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
                                    vrb.b(pgf.a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                                    return null;
                                }
                                copyOf[i5] = b;
                            }
                        }
                        jmeVar = new jme(jmeVar.a.concat(".ignoreCase()"), jmeVar.b, copyOf, true);
                    }
                }
            }
            gneVar = jmeVar == jmeVar2 ? pmeVar : new pme(jmeVar);
            pmeVar.c = gneVar;
        }
        byte[] p = this.a.p();
        return jo4.x("h'", gneVar.c(p.length, p), "'");
    }

    @Override // mve
    public final int zza() {
        return mve.c((byte) 64);
    }
}
