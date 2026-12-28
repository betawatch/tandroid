// default package

import java.io.DataInputStream;
import java.io.EOFException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class wp6 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public wp6(b71 b71Var, wp6 wp6Var, String str) {
        this.a = (byte) 0;
        this.b = b71Var;
        this.c = wp6Var;
        this.d = str;
        this.e = new DataInputStream(b71Var);
    }

    public void a(eog eogVar) {
        eogVar.v(this);
    }

    public final void b(wp6 wp6Var) {
        wp6Var.g();
        wp6Var.e(this);
        wp6 wp6Var2 = (wp6) this.d;
        if (wp6Var2 == null) {
            this.c = wp6Var;
            this.d = wp6Var;
        } else {
            wp6Var2.f = wp6Var;
            wp6Var.e = wp6Var2;
            this.d = wp6Var;
        }
    }

    public final vp6 c() {
        b71 b71Var = (b71) this.b;
        DataInputStream dataInputStream = (DataInputStream) this.e;
        vp6 vp6Var = (vp6) this.f;
        if (vp6Var != null) {
            while (vp6Var.i() > 0) {
                if (((bb9) ((b71) vp6Var.b)).skip(vp6Var.i()) == 0) {
                    throw new EOFException("Cannot skip atom");
                }
            }
        }
        int readInt = dataInputStream.readInt();
        byte[] bArr = new byte[4];
        dataInputStream.readFully(bArr);
        vp6 vp6Var2 = new vp6(readInt == 1 ? new bb9(b71Var, 16L, dataInputStream.readLong() - 16) : new bb9(b71Var, 8L, readInt - 8), this, new String(bArr, "ISO8859_1"), (byte) 0);
        this.f = vp6Var2;
        return vp6Var2;
    }

    public final vp6 d(String str) {
        vp6 c = c();
        String str2 = (String) c.d;
        if (str2.matches(str)) {
            return c;
        }
        as3.d(ss6.p("atom type mismatch, expected ", str, ", got ", str2));
        return null;
    }

    public void e(wp6 wp6Var) {
        this.b = wp6Var;
    }

    public String f() {
        return "";
    }

    public final void g() {
        wp6 wp6Var = (wp6) this.e;
        if (wp6Var != null) {
            wp6Var.f = (wp6) this.f;
        } else {
            wp6 wp6Var2 = (wp6) this.b;
            if (wp6Var2 != null) {
                wp6Var2.c = (wp6) this.f;
            }
        }
        wp6 wp6Var3 = (wp6) this.f;
        if (wp6Var3 != null) {
            wp6Var3.e = wp6Var;
        } else {
            wp6 wp6Var4 = (wp6) this.b;
            if (wp6Var4 != null) {
                wp6Var4.d = wp6Var;
            }
        }
        this.b = null;
        this.f = null;
        this.e = null;
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return getClass().getSimpleName() + "{" + f() + "}";
            default:
                return super.toString();
        }
    }

    public wp6() {
        this.a = (byte) 1;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }
}
