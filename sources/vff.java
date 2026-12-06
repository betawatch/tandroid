// default package

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class vff {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v6 */
    public static final use a(jte jteVar) {
        try {
            tlc d = jteVar.d();
            if (d == null) {
                throw new rre("Parser being asked to parse an empty input stream");
            }
            try {
                byte b = d.b;
                byte b2 = d.a;
                ?? r6 = 0;
                if (b2 == Byte.MIN_VALUE) {
                    long a = jteVar.a();
                    if (a > 1000) {
                        throw new rre("Parser being asked to read a large CBOR array");
                    }
                    b(b, a);
                    use[] useVarArr = new use[(int) a];
                    while (((long) r6) < a) {
                        useVarArr[r6] = a(jteVar);
                        r6++;
                    }
                    return new zqe(bvd.B(useVarArr));
                }
                if (b2 != -96) {
                    if (b2 == -64) {
                        throw new rre("Tags are currently unsupported");
                    }
                    if (b2 == -32) {
                        return new ere(jteVar.e());
                    }
                    if (b2 == 0 || b2 == 32) {
                        long b3 = jteVar.b();
                        b(b, b3 > 0 ? b3 : ~b3);
                        return new wre(b3);
                    }
                    if (b2 == 64) {
                        jteVar.h((byte) 64);
                        byte[] j = jteVar.j();
                        int length = j.length;
                        b(b, length);
                        return new fre(sne.o(length, j));
                    }
                    if (b2 != 96) {
                        throw new rre("Unidentifiable major type: " + ((b2 >> 5) & 7));
                    }
                    jteVar.h((byte) 96);
                    String str = new String(jteVar.j(), StandardCharsets.UTF_8);
                    b(b, str.length());
                    return new jse(str);
                }
                long c = jteVar.c();
                if (c > 1000) {
                    throw new rre("Parser being asked to read a large CBOR map");
                }
                b(b, c);
                int i = (int) c;
                bec[] becVarArr = new bec[i];
                use useVar = null;
                int i2 = 0;
                while (i2 < c) {
                    use a2 = a(jteVar);
                    if (useVar != null && a2.compareTo(useVar) <= 0) {
                        throw new rm2("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + useVar.toString() + "\nCurrent key: " + a2.toString());
                    }
                    becVarArr[i2] = new bec(a2, a(jteVar), r6, (byte) 17);
                    i2++;
                    useVar = a2;
                }
                TreeMap treeMap = new TreeMap();
                for (int i3 = 0; i3 < i; i3++) {
                    bec becVar = becVarArr[i3];
                    if (treeMap.containsKey((use) becVar.b)) {
                        throw new rm2("Attempted to add duplicate key to canonical CBOR Map.");
                    }
                    treeMap.put((use) becVar.b, (use) becVar.c);
                }
                return new fse(rwd.c(treeMap));
            } catch (IOException | RuntimeException e) {
                throw new rre(e);
            }
        } catch (IOException e2) {
            throw new rre(e2);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j < 24) {
                    throw new rm2(er8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
                }
                return;
            case 25:
                if (j < 256) {
                    throw new rm2(er8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new rm2(er8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new rm2(er8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
