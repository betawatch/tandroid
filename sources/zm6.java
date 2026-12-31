// default package

import java.io.DataInputStream;
import java.io.EOFException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zm6 extends an6 {
    public final /* synthetic */ byte g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zm6(q61 q61Var, an6 an6Var, String str, byte b) {
        super(q61Var, an6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, an6 an6Var) {
        an6 an6Var2 = (an6) an6Var.c;
        if (an6Var2 != null) {
            h(stringBuffer, an6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) an6Var.d);
    }

    public final long i() {
        return ((m79) ((q61) this.b)).f();
    }

    public final boolean j() {
        zm6 zm6Var = (zm6) this.f;
        return (zm6Var != null ? zm6Var.i() : 0L) < i();
    }

    public final zm6 k(String str) {
        while (i() > 0) {
            zm6 c = c();
            if (((String) c.d).matches(str)) {
                return c;
            }
        }
        qf6.o("atom type mismatch, not found: ".concat(str));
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

    @Override // an6
    public final String toString() {
        switch (this.g) {
            case 0:
                StringBuffer stringBuffer = new StringBuffer();
                h(stringBuffer, this);
                stringBuffer.append("[off=");
                long j = ((q61) ((an6) this.c).b).b;
                q61 q61Var = (q61) this.b;
                stringBuffer.append(j - q61Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(q61Var.b);
                stringBuffer.append(",len=");
                m79 m79Var = (m79) q61Var;
                stringBuffer.append(m79Var.f() + m79Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return zo6.r(new StringBuilder("mp4[pos="), ((q61) this.b).b, "]");
        }
    }
}
