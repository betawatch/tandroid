// default package

import java.nio.ByteBuffer;
import java.util.UUID;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class z5f {
    public static byte[] a(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length << 4) + 4;
        }
        ByteBuffer allocate = ByteBuffer.allocate(length);
        allocate.putInt(length);
        allocate.putInt(1886614376);
        allocate.putInt(uuidArr != null ? 16777216 : 0);
        allocate.putLong(uuid.getMostSignificantBits());
        allocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            allocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                allocate.putLong(uuid2.getMostSignificantBits());
                allocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr == null || bArr.length == 0) {
            allocate.putInt(0);
        } else {
            allocate.putInt(bArr.length);
            allocate.put(bArr);
        }
        return allocate.array();
    }

    public static t59 b(byte[] bArr) {
        UUID[] uuidArr;
        o58 o58Var = new o58(bArr);
        if (o58Var.c < 32) {
            return null;
        }
        o58Var.N(0);
        int a = o58Var.a();
        int m = o58Var.m();
        if (m != a) {
            hod.f("PsshAtomUtil", "Advertised atom size (" + m + ") does not match buffer size: " + a);
            return null;
        }
        int m2 = o58Var.m();
        if (m2 != 1886614376) {
            j10.p(m2, "Atom type is not pssh: ", "PsshAtomUtil");
            return null;
        }
        int e = i01.e(o58Var.m());
        if (e > 1) {
            j10.p(e, "Unsupported pssh version: ", "PsshAtomUtil");
            return null;
        }
        UUID uuid = new UUID(o58Var.u(), o58Var.u());
        if (e == 1) {
            int E = o58Var.E();
            uuidArr = new UUID[E];
            for (int i = 0; i < E; i++) {
                uuidArr[i] = new UUID(o58Var.u(), o58Var.u());
            }
        } else {
            uuidArr = null;
        }
        int E2 = o58Var.E();
        int a2 = o58Var.a();
        if (E2 == a2) {
            byte[] bArr2 = new byte[E2];
            o58Var.k(0, E2, bArr2);
            return new t59(uuid, e, bArr2, uuidArr);
        }
        hod.f("PsshAtomUtil", "Atom data size (" + E2 + ") does not match the bytes left: " + a2);
        return null;
    }

    public static byte[] c(UUID uuid, byte[] bArr) {
        t59 b = b(bArr);
        if (b == null) {
            return null;
        }
        UUID uuid2 = (UUID) b.c;
        if (uuid.equals(uuid2)) {
            return b.b;
        }
        hod.f("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + uuid2 + ".");
        return null;
    }
}
