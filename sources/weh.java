// default package

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class weh {
    public static final xpg a(mqg mqgVar) {
        try {
            lhe e = mqgVar.e();
            if (e == null) {
                throw new uog("Parser being asked to parse an empty input stream");
            }
            try {
                byte b = e.b;
                byte b2 = e.a;
                int i = 0;
                if (b2 == Byte.MIN_VALUE) {
                    long a = mqgVar.a();
                    if (a > 1000) {
                        throw new uog("Parser being asked to read a large CBOR array");
                    }
                    b(b, a);
                    xpg[] xpgVarArr = new xpg[(int) a];
                    while (i < a) {
                        xpgVarArr[i] = a(mqgVar);
                        i++;
                    }
                    return new cog(gsf.B(xpgVarArr));
                }
                if (b2 != -96) {
                    if (b2 == -64) {
                        throw new uog("Tags are currently unsupported");
                    }
                    if (b2 == -32) {
                        return new hog(mqgVar.f());
                    }
                    if (b2 == 0 || b2 == 32) {
                        long b3 = mqgVar.b();
                        b(b, b3 > 0 ? b3 : ~b3);
                        return new zog(b3);
                    }
                    if (b2 == 64) {
                        mqgVar.l((byte) 64);
                        byte[] n = mqgVar.n();
                        int length = n.length;
                        b(b, length);
                        return new iog(vkg.o(length, n));
                    }
                    if (b2 != 96) {
                        throw new uog("Unidentifiable major type: " + ((b2 >> 5) & 7));
                    }
                    mqgVar.l((byte) 96);
                    String str = new String(mqgVar.n(), StandardCharsets.UTF_8);
                    b(b, str.length());
                    return new mpg(str);
                }
                long d = mqgVar.d();
                if (d > 1000) {
                    throw new uog("Parser being asked to read a large CBOR map");
                }
                b(b, d);
                int i2 = (int) d;
                m7b[] m7bVarArr = new m7b[i2];
                xpg xpgVar = null;
                int i3 = 0;
                while (i3 < d) {
                    xpg a2 = a(mqgVar);
                    if (xpgVar != null && a2.compareTo(xpgVar) <= 0) {
                        throw new ep2("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + xpgVar.toString() + "\nCurrent key: " + a2.toString());
                    }
                    m7bVarArr[i3] = new m7b(a2, a(mqgVar), (byte) 22);
                    i3++;
                    xpgVar = a2;
                }
                TreeMap treeMap = new TreeMap();
                while (i < i2) {
                    m7b m7bVar = m7bVarArr[i];
                    if (treeMap.containsKey((xpg) m7bVar.b)) {
                        throw new ep2("Attempted to add duplicate key to canonical CBOR Map.");
                    }
                    treeMap.put((xpg) m7bVar.b, (xpg) m7bVar.c);
                    i++;
                }
                return new ipg(xtf.c(treeMap));
            } catch (IOException | RuntimeException e2) {
                throw new uog(e2);
            }
        } catch (IOException e3) {
            throw new uog(e3);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j < 24) {
                    throw new ep2(g09.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
                }
                return;
            case 25:
                if (j < 256) {
                    throw new ep2(g09.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new ep2(g09.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new ep2(g09.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
