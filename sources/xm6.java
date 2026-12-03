// default package

import java.io.DataInputStream;
import java.io.EOFException;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class xm6 extends ym6 {
    public final /* synthetic */ byte g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xm6(g61 g61Var, ym6 ym6Var, String str, byte b) {
        super(g61Var, ym6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, ym6 ym6Var) {
        ym6 ym6Var2 = (ym6) ym6Var.c;
        if (ym6Var2 != null) {
            h(stringBuffer, ym6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) ym6Var.d);
    }

    public final long i() {
        return ((w79) ((g61) this.b)).e();
    }

    public final boolean j() {
        xm6 xm6Var = (xm6) this.f;
        return (xm6Var != null ? xm6Var.i() : 0L) < i();
    }

    public final xm6 k(String str) {
        while (i() > 0) {
            xm6 c = c();
            if (((String) c.d).matches(str)) {
                return c;
            }
        }
        xt3.e("atom type mismatch, not found: ".concat(str));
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

    @Override // ym6
    public final String toString() {
        switch (this.g) {
            case 0:
                StringBuffer stringBuffer = new StringBuffer();
                h(stringBuffer, this);
                stringBuffer.append("[off=");
                long j = ((g61) ((ym6) this.c).b).b;
                g61 g61Var = (g61) this.b;
                stringBuffer.append(j - g61Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(g61Var.b);
                stringBuffer.append(",len=");
                w79 w79Var = (w79) g61Var;
                stringBuffer.append(w79Var.e() + w79Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return ny6.p(new StringBuilder("mp4[pos="), ((g61) this.b).b, "]");
        }
    }
}
