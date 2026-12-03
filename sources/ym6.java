// default package

import java.io.DataInputStream;
import java.io.EOFException;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ym6 extends zm6 {
    public final /* synthetic */ byte g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ym6(h61 h61Var, zm6 zm6Var, String str, byte b) {
        super(h61Var, zm6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, zm6 zm6Var) {
        zm6 zm6Var2 = (zm6) zm6Var.c;
        if (zm6Var2 != null) {
            h(stringBuffer, zm6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) zm6Var.d);
    }

    public final long i() {
        return ((w79) ((h61) this.b)).e();
    }

    public final boolean j() {
        ym6 ym6Var = (ym6) this.f;
        return (ym6Var != null ? ym6Var.i() : 0L) < i();
    }

    public final ym6 k(String str) {
        while (i() > 0) {
            ym6 c = c();
            if (((String) c.d).matches(str)) {
                return c;
            }
        }
        yt3.e("atom type mismatch, not found: ".concat(str));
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

    @Override // zm6
    public final String toString() {
        switch (this.g) {
            case 0:
                StringBuffer stringBuffer = new StringBuffer();
                h(stringBuffer, this);
                stringBuffer.append("[off=");
                long j = ((h61) ((zm6) this.c).b).b;
                h61 h61Var = (h61) this.b;
                stringBuffer.append(j - h61Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(h61Var.b);
                stringBuffer.append(",len=");
                w79 w79Var = (w79) h61Var;
                stringBuffer.append(w79Var.e() + w79Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return x07.p(new StringBuilder("mp4[pos="), ((h61) this.b).b, "]");
        }
    }
}
