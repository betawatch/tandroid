// default package

import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class wp5 extends hp5 {
    public rs7 a;
    public boolean b;

    @Override // hp5
    public final hp5 a(Object obj) {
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
            rs7 rs7Var = this.a;
            rs7 rs7Var2 = new rs7();
            rs7Var2.d(rs7Var.c);
            if (rs7Var.c != 0) {
                i2 = 0;
                while (i2 != -1) {
                    yye.j(i2, rs7Var.c);
                    Object obj2 = rs7Var.a[i2];
                    yye.j(i2, rs7Var.c);
                    rs7Var2.e(rs7Var.b[i2], obj2);
                    i2++;
                    if (i2 >= rs7Var.c) {
                    }
                }
                this.a = rs7Var2;
            }
            i2 = -1;
        }
        this.b = false;
        obj.getClass();
        rs7 rs7Var3 = this.a;
        rs7Var3.e(rs7Var3.b(obj) + i, obj);
    }
}
