// default package

import java.io.DataInputStream;
import java.io.EOFException;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class wm6 extends xm6 {
    public final /* synthetic */ byte g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wm6(g61 g61Var, xm6 xm6Var, String str, byte b) {
        super(g61Var, xm6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, xm6 xm6Var) {
        xm6 xm6Var2 = (xm6) xm6Var.c;
        if (xm6Var2 != null) {
            h(stringBuffer, xm6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) xm6Var.d);
    }

    public final long i() {
        return ((v79) ((g61) this.b)).e();
    }

    public final boolean j() {
        wm6 wm6Var = (wm6) this.f;
        return (wm6Var != null ? wm6Var.i() : 0L) < i();
    }

    public final wm6 k(String str) {
        while (i() > 0) {
            wm6 c = c();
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

    @Override // xm6
    public final String toString() {
        switch (this.g) {
            case 0:
                StringBuffer stringBuffer = new StringBuffer();
                h(stringBuffer, this);
                stringBuffer.append("[off=");
                long j = ((g61) ((xm6) this.c).b).b;
                g61 g61Var = (g61) this.b;
                stringBuffer.append(j - g61Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(g61Var.b);
                stringBuffer.append(",len=");
                v79 v79Var = (v79) g61Var;
                stringBuffer.append(v79Var.e() + v79Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return my6.p(new StringBuilder("mp4[pos="), ((g61) this.b).b, "]");
        }
    }
}
