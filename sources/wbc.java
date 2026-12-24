// default package

import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class wbc {
    public static final /* synthetic */ long b = ez.a.objectFieldOffset(wbc.class.getDeclaredField("_size$volatile"));
    private volatile /* synthetic */ int _size$volatile;
    public ec4[] a;

    public final void a(ec4 ec4Var) {
        ec4Var.d((fc4) this);
        ec4[] ec4VarArr = this.a;
        if (ec4VarArr == null) {
            ec4VarArr = new ec4[4];
            this.a = ec4VarArr;
        } else if (b() >= ec4VarArr.length) {
            ec4VarArr = (ec4[]) Arrays.copyOf(ec4VarArr, b() << 1);
            this.a = ec4VarArr;
        }
        int b2 = b();
        ez.a.putIntVolatile(this, b, b2 + 1);
        ec4VarArr[b2] = ec4Var;
        ec4Var.b = b2;
        e(b2);
    }

    public final int b() {
        return ez.a.getIntVolatile(this, b);
    }

    public final void c(ec4 ec4Var) {
        synchronized (this) {
            if (ec4Var.b() != null) {
                d(ec4Var.b);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
    
        if (r5.compareTo(r6) >= 0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ec4 d(int i) {
        Object[] objArr = this.a;
        objArr.getClass();
        ez.a.putIntVolatile(this, b, b() - 1);
        if (i < b()) {
            f(i, b());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                ec4 ec4Var = objArr[i];
                ec4Var.getClass();
                Object obj = objArr[i2];
                obj.getClass();
                if (ec4Var.compareTo(obj) < 0) {
                    f(i, i2);
                    e(i2);
                }
            }
            while (true) {
                int i3 = i << 1;
                int i4 = i3 + 1;
                if (i4 >= b()) {
                    break;
                }
                Object[] objArr2 = this.a;
                objArr2.getClass();
                int i5 = i3 + 2;
                if (i5 < b()) {
                    Comparable comparable = objArr2[i5];
                    comparable.getClass();
                    Object obj2 = objArr2[i4];
                    obj2.getClass();
                }
                i5 = i4;
                Comparable comparable2 = objArr2[i];
                comparable2.getClass();
                Comparable comparable3 = objArr2[i5];
                comparable3.getClass();
                if (comparable2.compareTo(comparable3) <= 0) {
                    break;
                }
                f(i, i5);
                i = i5;
            }
        }
        ec4 ec4Var2 = objArr[b()];
        ec4Var2.getClass();
        ec4Var2.d(null);
        ec4Var2.b = -1;
        objArr[b()] = null;
        return ec4Var2;
    }

    public final void e(int i) {
        while (i > 0) {
            ec4[] ec4VarArr = this.a;
            ec4VarArr.getClass();
            int i2 = (i - 1) / 2;
            ec4 ec4Var = ec4VarArr[i2];
            ec4Var.getClass();
            ec4 ec4Var2 = ec4VarArr[i];
            ec4Var2.getClass();
            if (ec4Var.compareTo(ec4Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        ec4[] ec4VarArr = this.a;
        ec4VarArr.getClass();
        ec4 ec4Var = ec4VarArr[i2];
        ec4Var.getClass();
        ec4 ec4Var2 = ec4VarArr[i];
        ec4Var2.getClass();
        ec4VarArr[i] = ec4Var;
        ec4VarArr[i2] = ec4Var2;
        ec4Var.b = i;
        ec4Var2.b = i2;
    }
}
