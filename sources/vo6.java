// default package

import java.io.DataInputStream;
import java.io.EOFException;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class vo6 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public vo6(r61 r61Var, vo6 vo6Var, String str) {
        this.a = (byte) 0;
        this.b = r61Var;
        this.c = vo6Var;
        this.d = str;
        this.e = new DataInputStream(r61Var);
    }

    public void a(ozd ozdVar) {
        ozdVar.v(this);
    }

    public final void b(vo6 vo6Var) {
        vo6Var.g();
        vo6Var.e(this);
        vo6 vo6Var2 = (vo6) this.d;
        if (vo6Var2 == null) {
            this.c = vo6Var;
            this.d = vo6Var;
        } else {
            vo6Var2.f = vo6Var;
            vo6Var.e = vo6Var2;
            this.d = vo6Var;
        }
    }

    public final uo6 c() {
        r61 r61Var = (r61) this.b;
        DataInputStream dataInputStream = (DataInputStream) this.e;
        uo6 uo6Var = (uo6) this.f;
        if (uo6Var != null) {
            while (uo6Var.i() > 0) {
                if (((ta9) ((r61) uo6Var.b)).skip(uo6Var.i()) == 0) {
                    throw new EOFException("Cannot skip atom");
                }
            }
        }
        int readInt = dataInputStream.readInt();
        byte[] bArr = new byte[4];
        dataInputStream.readFully(bArr);
        uo6 uo6Var2 = new uo6(readInt == 1 ? new ta9(r61Var, 16L, dataInputStream.readLong() - 16) : new ta9(r61Var, 8L, readInt - 8), this, new String(bArr, "ISO8859_1"), (byte) 0);
        this.f = uo6Var2;
        return uo6Var2;
    }

    public final uo6 d(String str) {
        uo6 c = c();
        String str2 = (String) c.d;
        if (str2.matches(str)) {
            return c;
        }
        hu3.d(bh4.q("atom type mismatch, expected ", str, ", got ", str2));
        return null;
    }

    public void e(vo6 vo6Var) {
        this.b = vo6Var;
    }

    public String f() {
        return "";
    }

    public final void g() {
        vo6 vo6Var = (vo6) this.e;
        if (vo6Var != null) {
            vo6Var.f = (vo6) this.f;
        } else {
            vo6 vo6Var2 = (vo6) this.b;
            if (vo6Var2 != null) {
                vo6Var2.c = (vo6) this.f;
            }
        }
        vo6 vo6Var3 = (vo6) this.f;
        if (vo6Var3 != null) {
            vo6Var3.e = vo6Var;
        } else {
            vo6 vo6Var4 = (vo6) this.b;
            if (vo6Var4 != null) {
                vo6Var4.d = vo6Var;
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

    public vo6() {
        this.a = (byte) 1;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }
}
