// default package

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class ydf {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v6 */
    public static final are a(pre preVar) {
        try {
            xjc d = preVar.d();
            if (d == null) {
                throw new xpe("Parser being asked to parse an empty input stream");
            }
            try {
                byte b = d.b;
                byte b2 = d.a;
                ?? r6 = 0;
                if (b2 == Byte.MIN_VALUE) {
                    long a = preVar.a();
                    if (a > 1000) {
                        throw new xpe("Parser being asked to read a large CBOR array");
                    }
                    b(b, a);
                    are[] areVarArr = new are[(int) a];
                    while (((long) r6) < a) {
                        areVarArr[r6] = a(preVar);
                        r6++;
                    }
                    return new fpe(htd.B(areVarArr));
                }
                if (b2 != -96) {
                    if (b2 == -64) {
                        throw new xpe("Tags are currently unsupported");
                    }
                    if (b2 == -32) {
                        return new kpe(preVar.e());
                    }
                    if (b2 == 0 || b2 == 32) {
                        long b3 = preVar.b();
                        b(b, b3 > 0 ? b3 : ~b3);
                        return new cqe(b3);
                    }
                    if (b2 == 64) {
                        preVar.h((byte) 64);
                        byte[] j = preVar.j();
                        int length = j.length;
                        b(b, length);
                        return new lpe(yle.o(length, j));
                    }
                    if (b2 != 96) {
                        throw new xpe("Unidentifiable major type: " + ((b2 >> 5) & 7));
                    }
                    preVar.h((byte) 96);
                    String str = new String(preVar.j(), StandardCharsets.UTF_8);
                    b(b, str.length());
                    return new pqe(str);
                }
                long c = preVar.c();
                if (c > 1000) {
                    throw new xpe("Parser being asked to read a large CBOR map");
                }
                b(b, c);
                int i = (int) c;
                qib[] qibVarArr = new qib[i];
                are areVar = null;
                int i2 = 0;
                while (i2 < c) {
                    are a2 = a(preVar);
                    if (areVar != null && a2.compareTo(areVar) <= 0) {
                        throw new nm2("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + areVar.toString() + "\nCurrent key: " + a2.toString());
                    }
                    qibVarArr[i2] = new qib(a2, a(preVar), r6, (byte) 19);
                    i2++;
                    areVar = a2;
                }
                TreeMap treeMap = new TreeMap();
                for (int i3 = 0; i3 < i; i3++) {
                    qib qibVar = qibVarArr[i3];
                    if (treeMap.containsKey((are) qibVar.b)) {
                        throw new nm2("Attempted to add duplicate key to canonical CBOR Map.");
                    }
                    treeMap.put((are) qibVar.b, (are) qibVar.c);
                }
                return new lqe(xud.c(treeMap));
            } catch (IOException | RuntimeException e) {
                throw new xpe(e);
            }
        } catch (IOException e2) {
            throw new xpe(e2);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j < 24) {
                    throw new nm2(op8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
                }
                return;
            case 25:
                if (j < 256) {
                    throw new nm2(op8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new nm2(op8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new nm2(op8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
