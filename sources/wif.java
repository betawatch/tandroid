// default package

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class wif {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v6 */
    public static final mve a(bwe bweVar) {
        try {
            joc d = bweVar.d();
            if (d == null) {
                throw new jue("Parser being asked to parse an empty input stream");
            }
            try {
                byte b = d.b;
                byte b2 = d.a;
                ?? r6 = 0;
                if (b2 == Byte.MIN_VALUE) {
                    long a = bweVar.a();
                    if (a > 1000) {
                        throw new jue("Parser being asked to read a large CBOR array");
                    }
                    b(b, a);
                    mve[] mveVarArr = new mve[(int) a];
                    while (((long) r6) < a) {
                        mveVarArr[r6] = a(bweVar);
                        r6++;
                    }
                    return new rte(sxd.B(mveVarArr));
                }
                if (b2 != -96) {
                    if (b2 == -64) {
                        throw new jue("Tags are currently unsupported");
                    }
                    if (b2 == -32) {
                        return new wte(bweVar.e());
                    }
                    if (b2 == 0 || b2 == 32) {
                        long b3 = bweVar.b();
                        b(b, b3 > 0 ? b3 : ~b3);
                        return new oue(b3);
                    }
                    if (b2 == 64) {
                        bweVar.h((byte) 64);
                        byte[] j = bweVar.j();
                        int length = j.length;
                        b(b, length);
                        return new xte(kqe.o(length, j));
                    }
                    if (b2 != 96) {
                        throw new jue("Unidentifiable major type: " + ((b2 >> 5) & 7));
                    }
                    bweVar.h((byte) 96);
                    String str = new String(bweVar.j(), StandardCharsets.UTF_8);
                    b(b, str.length());
                    return new bve(str);
                }
                long c = bweVar.c();
                if (c > 1000) {
                    throw new jue("Parser being asked to read a large CBOR map");
                }
                b(b, c);
                int i = (int) c;
                ugc[] ugcVarArr = new ugc[i];
                mve mveVar = null;
                int i2 = 0;
                while (i2 < c) {
                    mve a2 = a(bweVar);
                    if (mveVar != null && a2.compareTo(mveVar) <= 0) {
                        throw new in2("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + mveVar.toString() + "\nCurrent key: " + a2.toString());
                    }
                    ugcVarArr[i2] = new ugc(a2, a(bweVar), r6, (byte) 17);
                    i2++;
                    mveVar = a2;
                }
                TreeMap treeMap = new TreeMap();
                for (int i3 = 0; i3 < i; i3++) {
                    ugc ugcVar = ugcVarArr[i3];
                    if (treeMap.containsKey((mve) ugcVar.b)) {
                        throw new in2("Attempted to add duplicate key to canonical CBOR Map.");
                    }
                    treeMap.put((mve) ugcVar.b, (mve) ugcVar.c);
                }
                return new xue(jzd.c(treeMap));
            } catch (IOException | RuntimeException e) {
                throw new jue(e);
            }
        } catch (IOException e2) {
            throw new jue(e2);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j < 24) {
                    throw new in2(ft8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
                }
                return;
            case 25:
                if (j < 256) {
                    throw new in2(ft8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new in2(ft8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new in2(ft8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
