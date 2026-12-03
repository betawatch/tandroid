// default package

import java.io.DataInputStream;
import java.io.EOFException;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class xm6 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public xm6(g61 g61Var, xm6 xm6Var, String str) {
        this.a = (byte) 0;
        this.b = g61Var;
        this.c = xm6Var;
        this.d = str;
        this.e = new DataInputStream(g61Var);
    }

    public void a(axd axdVar) {
        axdVar.v(this);
    }

    public final void b(xm6 xm6Var) {
        xm6Var.g();
        xm6Var.e(this);
        xm6 xm6Var2 = (xm6) this.d;
        if (xm6Var2 == null) {
            this.c = xm6Var;
            this.d = xm6Var;
        } else {
            xm6Var2.f = xm6Var;
            xm6Var.e = xm6Var2;
            this.d = xm6Var;
        }
    }

    public final wm6 c() {
        g61 g61Var = (g61) this.b;
        DataInputStream dataInputStream = (DataInputStream) this.e;
        wm6 wm6Var = (wm6) this.f;
        if (wm6Var != null) {
            while (wm6Var.i() > 0) {
                if (((v79) ((g61) wm6Var.b)).skip(wm6Var.i()) == 0) {
                    throw new EOFException("Cannot skip atom");
                }
            }
        }
        int readInt = dataInputStream.readInt();
        byte[] bArr = new byte[4];
        dataInputStream.readFully(bArr);
        wm6 wm6Var2 = new wm6(readInt == 1 ? new v79(g61Var, 16L, dataInputStream.readLong() - 16) : new v79(g61Var, 8L, readInt - 8), this, new String(bArr, "ISO8859_1"), (byte) 0);
        this.f = wm6Var2;
        return wm6Var2;
    }

    public final wm6 d(String str) {
        wm6 c = c();
        String str2 = (String) c.d;
        if (str2.matches(str)) {
            return c;
        }
        xt3.e(ig4.q("atom type mismatch, expected ", str, ", got ", str2));
        return null;
    }

    public void e(xm6 xm6Var) {
        this.b = xm6Var;
    }

    public String f() {
        return "";
    }

    public final void g() {
        xm6 xm6Var = (xm6) this.e;
        if (xm6Var != null) {
            xm6Var.f = (xm6) this.f;
        } else {
            xm6 xm6Var2 = (xm6) this.b;
            if (xm6Var2 != null) {
                xm6Var2.c = (xm6) this.f;
            }
        }
        xm6 xm6Var3 = (xm6) this.f;
        if (xm6Var3 != null) {
            xm6Var3.e = xm6Var;
        } else {
            xm6 xm6Var4 = (xm6) this.b;
            if (xm6Var4 != null) {
                xm6Var4.d = xm6Var;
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

    public xm6() {
        this.a = (byte) 1;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }
}
