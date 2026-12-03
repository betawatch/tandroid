// default package

import java.io.DataInputStream;
import java.io.EOFException;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class ym6 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public ym6(g61 g61Var, ym6 ym6Var, String str) {
        this.a = (byte) 0;
        this.b = g61Var;
        this.c = ym6Var;
        this.d = str;
        this.e = new DataInputStream(g61Var);
    }

    public void a(bxd bxdVar) {
        bxdVar.v(this);
    }

    public final void b(ym6 ym6Var) {
        ym6Var.g();
        ym6Var.e(this);
        ym6 ym6Var2 = (ym6) this.d;
        if (ym6Var2 == null) {
            this.c = ym6Var;
            this.d = ym6Var;
        } else {
            ym6Var2.f = ym6Var;
            ym6Var.e = ym6Var2;
            this.d = ym6Var;
        }
    }

    public final xm6 c() {
        g61 g61Var = (g61) this.b;
        DataInputStream dataInputStream = (DataInputStream) this.e;
        xm6 xm6Var = (xm6) this.f;
        if (xm6Var != null) {
            while (xm6Var.i() > 0) {
                if (((w79) ((g61) xm6Var.b)).skip(xm6Var.i()) == 0) {
                    throw new EOFException("Cannot skip atom");
                }
            }
        }
        int readInt = dataInputStream.readInt();
        byte[] bArr = new byte[4];
        dataInputStream.readFully(bArr);
        xm6 xm6Var2 = new xm6(readInt == 1 ? new w79(g61Var, 16L, dataInputStream.readLong() - 16) : new w79(g61Var, 8L, readInt - 8), this, new String(bArr, "ISO8859_1"), (byte) 0);
        this.f = xm6Var2;
        return xm6Var2;
    }

    public final xm6 d(String str) {
        xm6 c = c();
        String str2 = (String) c.d;
        if (str2.matches(str)) {
            return c;
        }
        xt3.e(jg4.q("atom type mismatch, expected ", str, ", got ", str2));
        return null;
    }

    public void e(ym6 ym6Var) {
        this.b = ym6Var;
    }

    public String f() {
        return "";
    }

    public final void g() {
        ym6 ym6Var = (ym6) this.e;
        if (ym6Var != null) {
            ym6Var.f = (ym6) this.f;
        } else {
            ym6 ym6Var2 = (ym6) this.b;
            if (ym6Var2 != null) {
                ym6Var2.c = (ym6) this.f;
            }
        }
        ym6 ym6Var3 = (ym6) this.f;
        if (ym6Var3 != null) {
            ym6Var3.e = ym6Var;
        } else {
            ym6 ym6Var4 = (ym6) this.b;
            if (ym6Var4 != null) {
                ym6Var4.d = ym6Var;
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

    public ym6() {
        this.a = (byte) 1;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }
}
