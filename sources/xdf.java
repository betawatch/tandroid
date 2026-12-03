// default package

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class xdf {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v6 */
    public static final zqe a(ore oreVar) {
        try {
            xjc d = oreVar.d();
            if (d == null) {
                throw new wpe("Parser being asked to parse an empty input stream");
            }
            try {
                byte b = d.b;
                byte b2 = d.a;
                ?? r6 = 0;
                if (b2 == Byte.MIN_VALUE) {
                    long a = oreVar.a();
                    if (a > 1000) {
                        throw new wpe("Parser being asked to read a large CBOR array");
                    }
                    b(b, a);
                    zqe[] zqeVarArr = new zqe[(int) a];
                    while (((long) r6) < a) {
                        zqeVarArr[r6] = a(oreVar);
                        r6++;
                    }
                    return new epe(gtd.B(zqeVarArr));
                }
                if (b2 != -96) {
                    if (b2 == -64) {
                        throw new wpe("Tags are currently unsupported");
                    }
                    if (b2 == -32) {
                        return new jpe(oreVar.e());
                    }
                    if (b2 == 0 || b2 == 32) {
                        long b3 = oreVar.b();
                        b(b, b3 > 0 ? b3 : ~b3);
                        return new bqe(b3);
                    }
                    if (b2 == 64) {
                        oreVar.h((byte) 64);
                        byte[] j = oreVar.j();
                        int length = j.length;
                        b(b, length);
                        return new kpe(xle.o(length, j));
                    }
                    if (b2 != 96) {
                        throw new wpe("Unidentifiable major type: " + ((b2 >> 5) & 7));
                    }
                    oreVar.h((byte) 96);
                    String str = new String(oreVar.j(), StandardCharsets.UTF_8);
                    b(b, str.length());
                    return new oqe(str);
                }
                long c = oreVar.c();
                if (c > 1000) {
                    throw new wpe("Parser being asked to read a large CBOR map");
                }
                b(b, c);
                int i = (int) c;
                qib[] qibVarArr = new qib[i];
                zqe zqeVar = null;
                int i2 = 0;
                while (i2 < c) {
                    zqe a2 = a(oreVar);
                    if (zqeVar != null && a2.compareTo(zqeVar) <= 0) {
                        throw new om2("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + zqeVar.toString() + "\nCurrent key: " + a2.toString());
                    }
                    qibVarArr[i2] = new qib(a2, a(oreVar), r6, (byte) 19);
                    i2++;
                    zqeVar = a2;
                }
                TreeMap treeMap = new TreeMap();
                for (int i3 = 0; i3 < i; i3++) {
                    qib qibVar = qibVarArr[i3];
                    if (treeMap.containsKey((zqe) qibVar.b)) {
                        throw new om2("Attempted to add duplicate key to canonical CBOR Map.");
                    }
                    treeMap.put((zqe) qibVar.b, (zqe) qibVar.c);
                }
                return new kqe(wud.c(treeMap));
            } catch (IOException | RuntimeException e) {
                throw new wpe(e);
            }
        } catch (IOException e2) {
            throw new wpe(e2);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j < 24) {
                    throw new om2(op8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
                }
                return;
            case 25:
                if (j < 256) {
                    throw new om2(op8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new om2(op8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new om2(op8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
