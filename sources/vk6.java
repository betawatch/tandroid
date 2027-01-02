// default package

import java.io.DataInputStream;
import java.io.EOFException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vk6 extends wk6 {
    public final /* synthetic */ byte g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vk6(k61 k61Var, wk6 wk6Var, String str, byte b) {
        super(k61Var, wk6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, wk6 wk6Var) {
        wk6 wk6Var2 = (wk6) wk6Var.c;
        if (wk6Var2 != null) {
            h(stringBuffer, wk6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) wk6Var.d);
    }

    public final long i() {
        return ((y39) ((k61) this.b)).f();
    }

    public final boolean j() {
        vk6 vk6Var = (vk6) this.f;
        return (vk6Var != null ? vk6Var.i() : 0L) < i();
    }

    public final vk6 k(String str) {
        while (i() > 0) {
            vk6 c = c();
            if (((String) c.d).matches(str)) {
                return c;
            }
        }
        ld6.o("atom type mismatch, not found: ".concat(str));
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

    @Override // wk6
    public final String toString() {
        switch (this.g) {
            case 0:
                StringBuffer stringBuffer = new StringBuffer();
                h(stringBuffer, this);
                stringBuffer.append("[off=");
                long j = ((k61) ((wk6) this.c).b).b;
                k61 k61Var = (k61) this.b;
                stringBuffer.append(j - k61Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(k61Var.b);
                stringBuffer.append(",len=");
                y39 y39Var = (y39) k61Var;
                stringBuffer.append(y39Var.f() + y39Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return tm6.s(new StringBuilder("mp4[pos="), ((k61) this.b).b, "]");
        }
    }
}
