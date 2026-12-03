// default package

import java.io.DataInputStream;
import java.io.EOFException;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class zm6 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public zm6(h61 h61Var, zm6 zm6Var, String str) {
        this.a = (byte) 0;
        this.b = h61Var;
        this.c = zm6Var;
        this.d = str;
        this.e = new DataInputStream(h61Var);
    }

    public void a(axd axdVar) {
        axdVar.v(this);
    }

    public final void b(zm6 zm6Var) {
        zm6Var.g();
        zm6Var.e(this);
        zm6 zm6Var2 = (zm6) this.d;
        if (zm6Var2 == null) {
            this.c = zm6Var;
            this.d = zm6Var;
        } else {
            zm6Var2.f = zm6Var;
            zm6Var.e = zm6Var2;
            this.d = zm6Var;
        }
    }

    public final ym6 c() {
        h61 h61Var = (h61) this.b;
        DataInputStream dataInputStream = (DataInputStream) this.e;
        ym6 ym6Var = (ym6) this.f;
        if (ym6Var != null) {
            while (ym6Var.i() > 0) {
                if (((w79) ((h61) ym6Var.b)).skip(ym6Var.i()) == 0) {
                    throw new EOFException("Cannot skip atom");
                }
            }
        }
        int readInt = dataInputStream.readInt();
        byte[] bArr = new byte[4];
        dataInputStream.readFully(bArr);
        ym6 ym6Var2 = new ym6(readInt == 1 ? new w79(h61Var, 16L, dataInputStream.readLong() - 16) : new w79(h61Var, 8L, readInt - 8), this, new String(bArr, "ISO8859_1"), (byte) 0);
        this.f = ym6Var2;
        return ym6Var2;
    }

    public final ym6 d(String str) {
        ym6 c = c();
        String str2 = (String) c.d;
        if (str2.matches(str)) {
            return c;
        }
        yt3.e(en4.q("atom type mismatch, expected ", str, ", got ", str2));
        return null;
    }

    public void e(zm6 zm6Var) {
        this.b = zm6Var;
    }

    public String f() {
        return "";
    }

    public final void g() {
        zm6 zm6Var = (zm6) this.e;
        if (zm6Var != null) {
            zm6Var.f = (zm6) this.f;
        } else {
            zm6 zm6Var2 = (zm6) this.b;
            if (zm6Var2 != null) {
                zm6Var2.c = (zm6) this.f;
            }
        }
        zm6 zm6Var3 = (zm6) this.f;
        if (zm6Var3 != null) {
            zm6Var3.e = zm6Var;
        } else {
            zm6 zm6Var4 = (zm6) this.b;
            if (zm6Var4 != null) {
                zm6Var4.d = zm6Var;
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

    public zm6() {
        this.a = (byte) 1;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }
}
