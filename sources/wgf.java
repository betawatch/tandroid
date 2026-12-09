// default package

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class wgf {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v6 */
    public static final nte a(cue cueVar) {
        try {
            nmc d = cueVar.d();
            if (d == null) {
                throw new kse("Parser being asked to parse an empty input stream");
            }
            try {
                byte b = d.b;
                byte b2 = d.a;
                ?? r6 = 0;
                if (b2 == Byte.MIN_VALUE) {
                    long a = cueVar.a();
                    if (a > 1000) {
                        throw new kse("Parser being asked to read a large CBOR array");
                    }
                    b(b, a);
                    nte[] nteVarArr = new nte[(int) a];
                    while (((long) r6) < a) {
                        nteVarArr[r6] = a(cueVar);
                        r6++;
                    }
                    return new sre(tvd.B(nteVarArr));
                }
                if (b2 != -96) {
                    if (b2 == -64) {
                        throw new kse("Tags are currently unsupported");
                    }
                    if (b2 == -32) {
                        return new xre(cueVar.e());
                    }
                    if (b2 == 0 || b2 == 32) {
                        long b3 = cueVar.b();
                        b(b, b3 > 0 ? b3 : ~b3);
                        return new pse(b3);
                    }
                    if (b2 == 64) {
                        cueVar.h((byte) 64);
                        byte[] j = cueVar.j();
                        int length = j.length;
                        b(b, length);
                        return new yre(loe.o(length, j));
                    }
                    if (b2 != 96) {
                        throw new kse("Unidentifiable major type: " + ((b2 >> 5) & 7));
                    }
                    cueVar.h((byte) 96);
                    String str = new String(cueVar.j(), StandardCharsets.UTF_8);
                    b(b, str.length());
                    return new cte(str);
                }
                long c = cueVar.c();
                if (c > 1000) {
                    throw new kse("Parser being asked to read a large CBOR map");
                }
                b(b, c);
                int i = (int) c;
                vec[] vecVarArr = new vec[i];
                nte nteVar = null;
                int i2 = 0;
                while (i2 < c) {
                    nte a2 = a(cueVar);
                    if (nteVar != null && a2.compareTo(nteVar) <= 0) {
                        throw new wm2("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + nteVar.toString() + "\nCurrent key: " + a2.toString());
                    }
                    vecVarArr[i2] = new vec(a2, a(cueVar), r6, (byte) 17);
                    i2++;
                    nteVar = a2;
                }
                TreeMap treeMap = new TreeMap();
                for (int i3 = 0; i3 < i; i3++) {
                    vec vecVar = vecVarArr[i3];
                    if (treeMap.containsKey((nte) vecVar.b)) {
                        throw new wm2("Attempted to add duplicate key to canonical CBOR Map.");
                    }
                    treeMap.put((nte) vecVar.b, (nte) vecVar.c);
                }
                return new yse(kxd.c(treeMap));
            } catch (IOException | RuntimeException e) {
                throw new kse(e);
            }
        } catch (IOException e2) {
            throw new kse(e2);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j < 24) {
                    throw new wm2(js8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
                }
                return;
            case 25:
                if (j < 256) {
                    throw new wm2(js8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new wm2(js8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new wm2(js8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
