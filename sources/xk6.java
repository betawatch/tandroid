// default package

import java.io.DataInputStream;
import java.io.EOFException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class xk6 extends yk6 {
    public final /* synthetic */ byte g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xk6(i61 i61Var, yk6 yk6Var, String str, byte b) {
        super(i61Var, yk6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, yk6 yk6Var) {
        yk6 yk6Var2 = (yk6) yk6Var.c;
        if (yk6Var2 != null) {
            h(stringBuffer, yk6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) yk6Var.d);
    }

    public final long i() {
        return ((b59) ((i61) this.b)).e();
    }

    public final boolean j() {
        xk6 xk6Var = (xk6) this.f;
        return (xk6Var != null ? xk6Var.i() : 0L) < i();
    }

    public final xk6 k(String str) {
        while (i() > 0) {
            xk6 c = c();
            if (((String) c.d).matches(str)) {
                return c;
            }
        }
        et3.d("atom type mismatch, not found: ".concat(str));
        return null;
    }

    public final short l() {
        return ((DataInputStream) this.e).readShort();
    }

    public final String m() {
        byte[] bArr = new byte[(int) i()];
        ((DataInputStream) this.e).readFully(bArr);
        String str = new String(bArr, "UTF-8");
        int indexOf = str.indexOf(0);
        return indexOf < 0 ? str : str.substring(0, indexOf);
    }

    public final void n(int i) {
        int i2 = 0;
        while (i2 < i) {
            int skipBytes = ((DataInputStream) this.e).skipBytes(i - i2);
            if (skipBytes <= 0) {
                throw new EOFException();
            }
            i2 += skipBytes;
        }
    }

    @Override // yk6
    public final String toString() {
        switch (this.g) {
            case 0:
                StringBuffer stringBuffer = new StringBuffer();
                h(stringBuffer, this);
                stringBuffer.append("[off=");
                long j = ((i61) ((yk6) this.c).b).b;
                i61 i61Var = (i61) this.b;
                stringBuffer.append(j - i61Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(i61Var.b);
                stringBuffer.append(",len=");
                b59 b59Var = (b59) i61Var;
                stringBuffer.append(b59Var.e() + b59Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return ow6.p(new StringBuilder("mp4[pos="), ((i61) this.b).b, "]");
        }
    }
}
