// default package

import java.math.BigInteger;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class x8i {
    public static byte[] a(BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length > 256) {
            byte[] bArr = new byte[256];
            System.arraycopy(byteArray, 1, bArr, 0, 256);
            return bArr;
        }
        if (byteArray.length >= 256) {
            return byteArray;
        }
        byte[] bArr2 = new byte[256];
        System.arraycopy(byteArray, 0, bArr2, 256 - byteArray.length, byteArray.length);
        for (int i = 0; i < 256 - byteArray.length; i++) {
            bArr2[i] = 0;
        }
        return bArr2;
    }

    public static byte[] b(byte[] bArr, slc slcVar) {
        byte[] bArr2 = slcVar.p;
        int i = slcVar.g;
        Pattern pattern = Utilities.a;
        if (!ConnectionsManager.native_isGoodPrime(bArr2, i)) {
            return null;
        }
        BigInteger valueOf = BigInteger.valueOf(slcVar.g);
        a(valueOf);
        return a(valueOf.modPow(new BigInteger(1, c(bArr, slcVar)), new BigInteger(1, slcVar.p)));
    }

    public static byte[] c(byte[] bArr, slc slcVar) {
        byte[] bArr2 = slcVar.salt1;
        byte[] r = Utilities.r(bArr2, bArr, bArr2);
        byte[] bArr3 = slcVar.salt2;
        byte[] m = Utilities.m(Utilities.r(bArr3, r, bArr3), slcVar.salt1);
        byte[] bArr4 = slcVar.salt2;
        return Utilities.r(bArr4, m, bArr4);
    }

    public static yyb d(byte[] bArr, long j, byte[] bArr2, slc slcVar) {
        if (bArr == null || bArr2 == null || bArr2.length == 0) {
            return null;
        }
        byte[] bArr3 = slcVar.p;
        int i = slcVar.g;
        Pattern pattern = Utilities.a;
        if (!ConnectionsManager.native_isGoodPrime(bArr3, i)) {
            return null;
        }
        BigInteger valueOf = BigInteger.valueOf(slcVar.g);
        byte[] a = a(valueOf);
        BigInteger bigInteger = new BigInteger(1, slcVar.p);
        BigInteger bigInteger2 = new BigInteger(1, Utilities.r(slcVar.p, a));
        BigInteger bigInteger3 = new BigInteger(1, bArr);
        byte[] bArr4 = new byte[256];
        Utilities.b.nextBytes(bArr4);
        BigInteger bigInteger4 = new BigInteger(1, bArr4);
        byte[] a2 = a(valueOf.modPow(bigInteger4, bigInteger));
        BigInteger bigInteger5 = new BigInteger(1, bArr2);
        BigInteger bigInteger6 = BigInteger.ZERO;
        if (bigInteger5.compareTo(bigInteger6) <= 0 || bigInteger5.compareTo(bigInteger) >= 0) {
            return null;
        }
        byte[] a3 = a(bigInteger5);
        BigInteger bigInteger7 = new BigInteger(1, Utilities.r(a2, a3));
        if (bigInteger7.compareTo(bigInteger6) == 0) {
            return null;
        }
        BigInteger subtract = bigInteger5.subtract(bigInteger2.multiply(valueOf.modPow(bigInteger3, bigInteger)).mod(bigInteger));
        if (subtract.compareTo(bigInteger6) < 0) {
            subtract = subtract.add(bigInteger);
        }
        if (!Utilities.x(subtract, bigInteger)) {
            return null;
        }
        byte[] o = Utilities.o(r1.length, a(subtract.modPow(bigInteger4.add(bigInteger7.multiply(bigInteger3)), bigInteger)), 0);
        byte[] p = Utilities.p(slcVar.p);
        byte[] o2 = Utilities.o(a.length, a, 0);
        for (int i2 = 0; i2 < p.length; i2++) {
            p[i2] = (byte) (o2[i2] ^ p[i2]);
        }
        yyb yybVar = new yyb();
        yybVar.M1 = Utilities.r(p, Utilities.p(slcVar.salt1), Utilities.p(slcVar.salt2), a2, a3, o);
        yybVar.A = a2;
        yybVar.srp_id = j;
        return yybVar;
    }
}
