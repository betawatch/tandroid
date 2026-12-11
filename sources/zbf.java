// default package

import java.nio.charset.StandardCharsets;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class zbf {
    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static tf8 b(o58 o58Var, boolean z, boolean z2) {
        if (z) {
            c(3, o58Var, false);
        }
        o58Var.y((int) o58Var.r(), StandardCharsets.UTF_8);
        long r = o58Var.r();
        String[] strArr = new String[(int) r];
        for (int i = 0; i < r; i++) {
            strArr[i] = o58Var.y((int) o58Var.r(), StandardCharsets.UTF_8);
        }
        if (z2 && (o58Var.A() & 1) == 0) {
            throw r58.a("framing bit expected to be set", null);
        }
        return new tf8(strArr, (byte) 29);
    }

    public static boolean c(int i, o58 o58Var, boolean z) {
        if (o58Var.a() < 7) {
            if (z) {
                return false;
            }
            throw r58.a("too short header: " + o58Var.a(), null);
        }
        if (o58Var.A() != i) {
            if (z) {
                return false;
            }
            throw r58.a("expected header type " + Integer.toHexString(i), null);
        }
        if (o58Var.A() == 118 && o58Var.A() == 111 && o58Var.A() == 114 && o58Var.A() == 98 && o58Var.A() == 105 && o58Var.A() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw r58.a("expected characters 'vorbis'", null);
    }
}
