// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class yyb {
    public static final /* synthetic */ long b = wx.a.objectFieldOffset(yyb.class.getDeclaredField("_size$volatile"));
    private volatile /* synthetic */ int _size$volatile;
    public h74[] a;

    public final void a(h74 h74Var) {
        h74Var.d((i74) this);
        h74[] h74VarArr = this.a;
        if (h74VarArr == null) {
            h74VarArr = new h74[4];
            this.a = h74VarArr;
        } else if (b() >= h74VarArr.length) {
            h74VarArr = (h74[]) Arrays.copyOf(h74VarArr, b() << 1);
            this.a = h74VarArr;
        }
        int b2 = b();
        wx.a.putIntVolatile(this, b, b2 + 1);
        h74VarArr[b2] = h74Var;
        h74Var.b = b2;
        e(b2);
    }

    public final int b() {
        return wx.a.getIntVolatile(this, b);
    }

    public final void c(h74 h74Var) {
        synchronized (this) {
            if (h74Var.b() != null) {
                d(h74Var.b);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
    
        if (r5.compareTo(r6) >= 0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final h74 d(int i) {
        Object[] objArr = this.a;
        objArr.getClass();
        wx.a.putIntVolatile(this, b, b() - 1);
        if (i < b()) {
            f(i, b());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                h74 h74Var = objArr[i];
                h74Var.getClass();
                Object obj = objArr[i2];
                obj.getClass();
                if (h74Var.compareTo(obj) < 0) {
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
        h74 h74Var2 = objArr[b()];
        h74Var2.getClass();
        h74Var2.d(null);
        h74Var2.b = -1;
        objArr[b()] = null;
        return h74Var2;
    }

    public final void e(int i) {
        while (i > 0) {
            h74[] h74VarArr = this.a;
            h74VarArr.getClass();
            int i2 = (i - 1) / 2;
            h74 h74Var = h74VarArr[i2];
            h74Var.getClass();
            h74 h74Var2 = h74VarArr[i];
            h74Var2.getClass();
            if (h74Var.compareTo(h74Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        h74[] h74VarArr = this.a;
        h74VarArr.getClass();
        h74 h74Var = h74VarArr[i2];
        h74Var.getClass();
        h74 h74Var2 = h74VarArr[i];
        h74Var2.getClass();
        h74VarArr[i] = h74Var;
        h74VarArr[i2] = h74Var2;
        h74Var.b = i;
        h74Var2.b = i2;
    }
}
