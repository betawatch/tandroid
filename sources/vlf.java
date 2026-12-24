// default package

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class vlf {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v6 */
    public static final uye a(jze jzeVar) {
        try {
            mrc e = jzeVar.e();
            if (e == null) {
                throw new rxe("Parser being asked to parse an empty input stream");
            }
            try {
                byte b = e.b;
                byte b2 = e.a;
                ?? r6 = 0;
                if (b2 == Byte.MIN_VALUE) {
                    long a = jzeVar.a();
                    if (a > 1000) {
                        throw new rxe("Parser being asked to read a large CBOR array");
                    }
                    b(b, a);
                    uye[] uyeVarArr = new uye[(int) a];
                    while (((long) r6) < a) {
                        uyeVarArr[r6] = a(jzeVar);
                        r6++;
                    }
                    return new zwe(d1e.B(uyeVarArr));
                }
                if (b2 != -96) {
                    if (b2 == -64) {
                        throw new rxe("Tags are currently unsupported");
                    }
                    if (b2 == -32) {
                        return new exe(jzeVar.f());
                    }
                    if (b2 == 0 || b2 == 32) {
                        long b3 = jzeVar.b();
                        b(b, b3 > 0 ? b3 : ~b3);
                        return new wxe(b3);
                    }
                    if (b2 == 64) {
                        jzeVar.i((byte) 64);
                        byte[] k = jzeVar.k();
                        int length = k.length;
                        b(b, length);
                        return new fxe(ste.o(length, k));
                    }
                    if (b2 != 96) {
                        throw new rxe("Unidentifiable major type: " + ((b2 >> 5) & 7));
                    }
                    jzeVar.i((byte) 96);
                    String str = new String(jzeVar.k(), StandardCharsets.UTF_8);
                    b(b, str.length());
                    return new jye(str);
                }
                long d = jzeVar.d();
                if (d > 1000) {
                    throw new rxe("Parser being asked to read a large CBOR map");
                }
                b(b, d);
                int i = (int) d;
                zob[] zobVarArr = new zob[i];
                uye uyeVar = null;
                int i2 = 0;
                while (i2 < d) {
                    uye a2 = a(jzeVar);
                    if (uyeVar != null && a2.compareTo(uyeVar) <= 0) {
                        throw new gn2("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + uyeVar.toString() + "\nCurrent key: " + a2.toString());
                    }
                    zobVarArr[i2] = new zob(a2, a(jzeVar), r6, (byte) 19);
                    i2++;
                    uyeVar = a2;
                }
                TreeMap treeMap = new TreeMap();
                for (int i3 = 0; i3 < i; i3++) {
                    zob zobVar = zobVarArr[i3];
                    if (treeMap.containsKey((uye) zobVar.b)) {
                        throw new gn2("Attempted to add duplicate key to canonical CBOR Map.");
                    }
                    treeMap.put((uye) zobVar.b, (uye) zobVar.c);
                }
                return new fye(t2e.c(treeMap));
            } catch (IOException | RuntimeException e2) {
                throw new rxe(e2);
            }
        } catch (IOException e3) {
            throw new rxe(e3);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j < 24) {
                    throw new gn2(vu8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
                }
                return;
            case 25:
                if (j < 256) {
                    throw new gn2(vu8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new gn2(vu8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new gn2(vu8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
