// default package

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class zbi {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v6 */
    public static final nlh a(cmh cmhVar) {
        try {
            edf e = cmhVar.e();
            if (e == null) {
                throw new kkh("Parser being asked to parse an empty input stream");
            }
            try {
                byte b = e.b;
                byte b2 = e.a;
                ?? r6 = 0;
                if (b2 == Byte.MIN_VALUE) {
                    long a = cmhVar.a();
                    if (a > 1000) {
                        throw new kkh("Parser being asked to read a large CBOR array");
                    }
                    b(b, a);
                    nlh[] nlhVarArr = new nlh[(int) a];
                    while (((long) r6) < a) {
                        nlhVarArr[r6] = a(cmhVar);
                        r6++;
                    }
                    return new sjh(xng.B(nlhVarArr));
                }
                if (b2 != -96) {
                    if (b2 == -64) {
                        throw new kkh("Tags are currently unsupported");
                    }
                    if (b2 == -32) {
                        return new xjh(cmhVar.f());
                    }
                    if (b2 == 0 || b2 == 32) {
                        long b3 = cmhVar.b();
                        b(b, b3 > 0 ? b3 : ~b3);
                        return new pkh(b3);
                    }
                    if (b2 == 64) {
                        cmhVar.l((byte) 64);
                        byte[] n = cmhVar.n();
                        int length = n.length;
                        b(b, length);
                        return new yjh(lgh.o(length, n));
                    }
                    if (b2 != 96) {
                        throw new kkh("Unidentifiable major type: " + ((b2 >> 5) & 7));
                    }
                    cmhVar.l((byte) 96);
                    String str = new String(cmhVar.n(), StandardCharsets.UTF_8);
                    b(b, str.length());
                    return new clh(str);
                }
                long d = cmhVar.d();
                if (d > 1000) {
                    throw new kkh("Parser being asked to read a large CBOR map");
                }
                b(b, d);
                int i = (int) d;
                uk9[] uk9VarArr = new uk9[i];
                nlh nlhVar = null;
                int i2 = 0;
                while (i2 < d) {
                    nlh a2 = a(cmhVar);
                    if (nlhVar != null && a2.compareTo(nlhVar) <= 0) {
                        throw new rm2("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + nlhVar.toString() + "\nCurrent key: " + a2.toString());
                    }
                    uk9VarArr[i2] = new uk9(a2, a(cmhVar), r6, (byte) 28);
                    i2++;
                    nlhVar = a2;
                }
                TreeMap treeMap = new TreeMap();
                for (int i3 = 0; i3 < i; i3++) {
                    uk9 uk9Var = uk9VarArr[i3];
                    if (treeMap.containsKey((nlh) uk9Var.b)) {
                        throw new rm2("Attempted to add duplicate key to canonical CBOR Map.");
                    }
                    treeMap.put((nlh) uk9Var.b, (nlh) uk9Var.c);
                }
                return new ykh(npg.c(treeMap));
            } catch (IOException | RuntimeException e2) {
                throw new kkh(e2);
            }
        } catch (IOException e3) {
            throw new kkh(e3);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j < 24) {
                    throw new rm2(nu8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
                }
                return;
            case 25:
                if (j < 256) {
                    throw new rm2(nu8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new rm2(nu8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new rm2(nu8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
