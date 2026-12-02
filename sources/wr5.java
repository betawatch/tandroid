// default package

import j$.util.Objects;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class wr5 extends hr5 {
    public ev7 a;
    public boolean b;

    @Override // hr5
    public final hr5 a(Object obj) {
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
            ev7 ev7Var = this.a;
            ev7 ev7Var2 = new ev7();
            ev7Var2.d(ev7Var.c);
            if (ev7Var.c != 0) {
                i2 = 0;
                while (i2 != -1) {
                    y1f.j(i2, ev7Var.c);
                    Object obj2 = ev7Var.a[i2];
                    y1f.j(i2, ev7Var.c);
                    ev7Var2.e(ev7Var.b[i2], obj2);
                    i2++;
                    if (i2 >= ev7Var.c) {
                    }
                }
                this.a = ev7Var2;
            }
            i2 = -1;
        }
        this.b = false;
        obj.getClass();
        ev7 ev7Var3 = this.a;
        ev7Var3.e(ev7Var3.b(obj) + i, obj);
    }
}
