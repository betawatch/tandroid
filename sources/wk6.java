// default package

import java.io.DataInputStream;
import java.io.EOFException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class wk6 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public wk6(k61 k61Var, wk6 wk6Var, String str) {
        this.a = (byte) 0;
        this.b = k61Var;
        this.c = wk6Var;
        this.d = str;
        this.e = new DataInputStream(k61Var);
    }

    public void a(fzg fzgVar) {
        fzgVar.v(this);
    }

    public final void b(wk6 wk6Var) {
        wk6Var.g();
        wk6Var.e(this);
        wk6 wk6Var2 = (wk6) this.d;
        if (wk6Var2 == null) {
            this.c = wk6Var;
            this.d = wk6Var;
        } else {
            wk6Var2.f = wk6Var;
            wk6Var.e = wk6Var2;
            this.d = wk6Var;
        }
    }

    public final vk6 c() {
        k61 k61Var = (k61) this.b;
        DataInputStream dataInputStream = (DataInputStream) this.e;
        vk6 vk6Var = (vk6) this.f;
        if (vk6Var != null) {
            while (vk6Var.i() > 0) {
                if (((y39) ((k61) vk6Var.b)).skip(vk6Var.i()) == 0) {
                    throw new EOFException("Cannot skip atom");
                }
            }
        }
        int readInt = dataInputStream.readInt();
        byte[] bArr = new byte[4];
        dataInputStream.readFully(bArr);
        vk6 vk6Var2 = new vk6(readInt == 1 ? new y39(k61Var, 16L, dataInputStream.readLong() - 16) : new y39(k61Var, 8L, readInt - 8), this, new String(bArr, "ISO8859_1"), (byte) 0);
        this.f = vk6Var2;
        return vk6Var2;
    }

    public final vk6 d(String str) {
        vk6 c = c();
        String str2 = (String) c.d;
        if (str2.matches(str)) {
            return c;
        }
        ld6.o(tm6.q("atom type mismatch, expected ", str, ", got ", str2));
        return null;
    }

    public void e(wk6 wk6Var) {
        this.b = wk6Var;
    }

    public String f() {
        return "";
    }

    public final void g() {
        wk6 wk6Var = (wk6) this.e;
        if (wk6Var != null) {
            wk6Var.f = (wk6) this.f;
        } else {
            wk6 wk6Var2 = (wk6) this.b;
            if (wk6Var2 != null) {
                wk6Var2.c = (wk6) this.f;
            }
        }
        wk6 wk6Var3 = (wk6) this.f;
        if (wk6Var3 != null) {
            wk6Var3.e = wk6Var;
        } else {
            wk6 wk6Var4 = (wk6) this.b;
            if (wk6Var4 != null) {
                wk6Var4.d = wk6Var;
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

    public wk6() {
        this.a = (byte) 1;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }
}
