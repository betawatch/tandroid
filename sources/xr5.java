// default package

import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class xr5 extends ir5 {
    public dv7 a;
    public boolean b;

    @Override // ir5
    public final ir5 a(Object obj) {
        c(1, obj);
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x001f, code lost:
    
        r3 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i, Object obj) {
        int i2;
        Objects.requireNonNull(this.a);
        if (i == 0) {
            return;
        }
        if (this.b) {
            dv7 dv7Var = this.a;
            dv7 dv7Var2 = new dv7();
            dv7Var2.d(dv7Var.c);
            if (dv7Var.c != 0) {
                i2 = 0;
                while (i2 != -1) {
                    x1f.j(i2, dv7Var.c);
                    Object obj2 = dv7Var.a[i2];
                    x1f.j(i2, dv7Var.c);
                    dv7Var2.e(dv7Var.b[i2], obj2);
                    i2++;
                    if (i2 >= dv7Var.c) {
                    }
                }
                this.a = dv7Var2;
            }
            i2 = -1;
        }
        this.b = false;
        obj.getClass();
        dv7 dv7Var3 = this.a;
        dv7Var3.e(dv7Var3.b(obj) + i, obj);
    }
}
