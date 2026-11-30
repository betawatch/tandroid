// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class yv7 extends lfb {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean e(b08 b08Var, byte[] bArr) {
        if (b08Var.a() < bArr.length) {
            return false;
        }
        int i = b08Var.b;
        byte[] bArr2 = new byte[bArr.length];
        b08Var.k(0, bArr.length, bArr2);
        b08Var.N(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // lfb
    public final long b(b08 b08Var) {
        byte[] bArr = b08Var.a;
        return (this.i * zxe.b(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0)) / 1000000;
    }

    @Override // lfb
    public final boolean c(b08 b08Var, long j, z9b z9bVar) {
        if (e(b08Var, o)) {
            byte[] copyOf = Arrays.copyOf(b08Var.a, b08Var.c);
            int i = copyOf[9] & 255;
            ArrayList a = zxe.a(copyOf);
            if (((ip4) z9bVar.b) == null) {
                hp4 hp4Var = new hp4();
                hp4Var.r = lh7.n("audio/ogg");
                hp4Var.s = lh7.n("audio/opus");
                hp4Var.M = i;
                hp4Var.O = 48000;
                hp4Var.v = a;
                z9bVar.b = new ip4(hp4Var);
                return true;
            }
        } else {
            boolean e = e(b08Var, p);
            ip4 ip4Var = (ip4) z9bVar.b;
            if (!e) {
                ip4Var.getClass();
                return false;
            }
            ip4Var.getClass();
            if (!this.n) {
                this.n = true;
                b08Var.O(8);
                ch7 a2 = grc.a(op5.r((String[]) r5f.b(b08Var, false, false).b));
                if (a2 != null) {
                    hp4 a3 = ((ip4) z9bVar.b).a();
                    a3.l = a2.b(((ip4) z9bVar.b).m);
                    z9bVar.b = new ip4(a3);
                    return true;
                }
            }
        }
        return true;
    }

    @Override // lfb
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = false;
        }
    }
}
