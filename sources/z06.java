// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class z06 extends l06 {
    public c68 a;
    public boolean b;

    @Override // l06
    public final l06 a(Object obj) {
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
            c68 c68Var = this.a;
            c68 c68Var2 = new c68();
            c68Var2.d(c68Var.c);
            if (c68Var.c != 0) {
                i2 = 0;
                while (i2 != -1) {
                    v2h.j(i2, c68Var.c);
                    Object obj2 = c68Var.a[i2];
                    v2h.j(i2, c68Var.c);
                    c68Var2.e(c68Var.b[i2], obj2);
                    i2++;
                    if (i2 >= c68Var.c) {
                    }
                }
                this.a = c68Var2;
            }
            i2 = -1;
        }
        this.b = false;
        obj.getClass();
        c68 c68Var3 = this.a;
        c68Var3.e(c68Var3.b(obj) + i, obj);
    }
}
