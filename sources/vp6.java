// default package

import java.io.DataInputStream;
import java.io.EOFException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class vp6 extends wp6 {
    public final /* synthetic */ byte g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vp6(b71 b71Var, wp6 wp6Var, String str, byte b) {
        super(b71Var, wp6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, wp6 wp6Var) {
        wp6 wp6Var2 = (wp6) wp6Var.c;
        if (wp6Var2 != null) {
            h(stringBuffer, wp6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) wp6Var.d);
    }

    public final long i() {
        return ((bb9) ((b71) this.b)).f();
    }

    public final boolean j() {
        vp6 vp6Var = (vp6) this.f;
        return (vp6Var != null ? vp6Var.i() : 0L) < i();
    }

    public final vp6 k(String str) {
        while (i() > 0) {
            vp6 c = c();
            if (((String) c.d).matches(str)) {
                return c;
            }
        }
        as3.d("atom type mismatch, not found: ".concat(str));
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

    @Override // wp6
    public final String toString() {
        switch (this.g) {
            case 0:
                StringBuffer stringBuffer = new StringBuffer();
                h(stringBuffer, this);
                stringBuffer.append("[off=");
                long j = ((b71) ((wp6) this.c).b).b;
                b71 b71Var = (b71) this.b;
                stringBuffer.append(j - b71Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(b71Var.b);
                stringBuffer.append(",len=");
                bb9 bb9Var = (bb9) b71Var;
                stringBuffer.append(bb9Var.f() + bb9Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return ss6.r(new StringBuilder("mp4[pos="), ((b71) this.b).b, "]");
        }
    }
}
