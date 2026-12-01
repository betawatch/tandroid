// default package

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class ycf {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v6 */
    public static final bqe a(qqe qqeVar) {
        try {
            djc d = qqeVar.d();
            if (d == null) {
                throw new yoe("Parser being asked to parse an empty input stream");
            }
            try {
                byte b = d.b;
                byte b2 = d.a;
                ?? r6 = 0;
                if (b2 == Byte.MIN_VALUE) {
                    long a = qqeVar.a();
                    if (a > 1000) {
                        throw new yoe("Parser being asked to read a large CBOR array");
                    }
                    b(b, a);
                    bqe[] bqeVarArr = new bqe[(int) a];
                    while (((long) r6) < a) {
                        bqeVarArr[r6] = a(qqeVar);
                        r6++;
                    }
                    return new goe(hsd.B(bqeVarArr));
                }
                if (b2 != -96) {
                    if (b2 == -64) {
                        throw new yoe("Tags are currently unsupported");
                    }
                    if (b2 == -32) {
                        return new loe(qqeVar.e());
                    }
                    if (b2 == 0 || b2 == 32) {
                        long b3 = qqeVar.b();
                        b(b, b3 > 0 ? b3 : ~b3);
                        return new dpe(b3);
                    }
                    if (b2 == 64) {
                        qqeVar.h((byte) 64);
                        byte[] j = qqeVar.j();
                        int length = j.length;
                        b(b, length);
                        return new moe(zke.o(length, j));
                    }
                    if (b2 != 96) {
                        throw new yoe("Unidentifiable major type: " + ((b2 >> 5) & 7));
                    }
                    qqeVar.h((byte) 96);
                    String str = new String(qqeVar.j(), StandardCharsets.UTF_8);
                    b(b, str.length());
                    return new qpe(str);
                }
                long c = qqeVar.c();
                if (c > 1000) {
                    throw new yoe("Parser being asked to read a large CBOR map");
                }
                b(b, c);
                int i = (int) c;
                qob[] qobVarArr = new qob[i];
                bqe bqeVar = null;
                int i2 = 0;
                while (i2 < c) {
                    bqe a2 = a(qqeVar);
                    if (bqeVar != null && a2.compareTo(bqeVar) <= 0) {
                        throw new zl2("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + bqeVar.toString() + "\nCurrent key: " + a2.toString());
                    }
                    qobVarArr[i2] = new qob(a2, a(qqeVar), r6, (byte) 17);
                    i2++;
                    bqeVar = a2;
                }
                TreeMap treeMap = new TreeMap();
                for (int i3 = 0; i3 < i; i3++) {
                    qob qobVar = qobVarArr[i3];
                    if (treeMap.containsKey((bqe) qobVar.b)) {
                        throw new zl2("Attempted to add duplicate key to canonical CBOR Map.");
                    }
                    treeMap.put((bqe) qobVar.b, (bqe) qobVar.c);
                }
                return new mpe(ytd.c(treeMap));
            } catch (IOException | RuntimeException e) {
                throw new yoe(e);
            }
        } catch (IOException e2) {
            throw new yoe(e2);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j < 24) {
                    throw new zl2(zo8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
                }
                return;
            case 25:
                if (j < 256) {
                    throw new zl2(zo8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new zl2(zo8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new zl2(zo8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
