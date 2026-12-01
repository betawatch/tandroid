// default package

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class xcf {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v6 */
    public static final aqe a(pqe pqeVar) {
        try {
            ajc d = pqeVar.d();
            if (d == null) {
                throw new xoe("Parser being asked to parse an empty input stream");
            }
            try {
                byte b = d.b;
                byte b2 = d.a;
                ?? r6 = 0;
                if (b2 == Byte.MIN_VALUE) {
                    long a = pqeVar.a();
                    if (a > 1000) {
                        throw new xoe("Parser being asked to read a large CBOR array");
                    }
                    b(b, a);
                    aqe[] aqeVarArr = new aqe[(int) a];
                    while (((long) r6) < a) {
                        aqeVarArr[r6] = a(pqeVar);
                        r6++;
                    }
                    return new foe(gsd.B(aqeVarArr));
                }
                if (b2 != -96) {
                    if (b2 == -64) {
                        throw new xoe("Tags are currently unsupported");
                    }
                    if (b2 == -32) {
                        return new koe(pqeVar.e());
                    }
                    if (b2 == 0 || b2 == 32) {
                        long b3 = pqeVar.b();
                        b(b, b3 > 0 ? b3 : ~b3);
                        return new cpe(b3);
                    }
                    if (b2 == 64) {
                        pqeVar.h((byte) 64);
                        byte[] j = pqeVar.j();
                        int length = j.length;
                        b(b, length);
                        return new loe(yke.o(length, j));
                    }
                    if (b2 != 96) {
                        throw new xoe("Unidentifiable major type: " + ((b2 >> 5) & 7));
                    }
                    pqeVar.h((byte) 96);
                    String str = new String(pqeVar.j(), StandardCharsets.UTF_8);
                    b(b, str.length());
                    return new ppe(str);
                }
                long c = pqeVar.c();
                if (c > 1000) {
                    throw new xoe("Parser being asked to read a large CBOR map");
                }
                b(b, c);
                int i = (int) c;
                pob[] pobVarArr = new pob[i];
                aqe aqeVar = null;
                int i2 = 0;
                while (i2 < c) {
                    aqe a2 = a(pqeVar);
                    if (aqeVar != null && a2.compareTo(aqeVar) <= 0) {
                        throw new zl2("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + aqeVar.toString() + "\nCurrent key: " + a2.toString());
                    }
                    pobVarArr[i2] = new pob(a2, a(pqeVar), r6, (byte) 17);
                    i2++;
                    aqeVar = a2;
                }
                TreeMap treeMap = new TreeMap();
                for (int i3 = 0; i3 < i; i3++) {
                    pob pobVar = pobVarArr[i3];
                    if (treeMap.containsKey((aqe) pobVar.b)) {
                        throw new zl2("Attempted to add duplicate key to canonical CBOR Map.");
                    }
                    treeMap.put((aqe) pobVar.b, (aqe) pobVar.c);
                }
                return new lpe(xtd.c(treeMap));
            } catch (IOException | RuntimeException e) {
                throw new xoe(e);
            }
        } catch (IOException e2) {
            throw new xoe(e2);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j < 24) {
                    throw new zl2(yo8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
                }
                return;
            case 25:
                if (j < 256) {
                    throw new zl2(yo8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new zl2(yo8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new zl2(yo8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
