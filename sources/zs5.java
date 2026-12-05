// default package

import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zs5 extends ks5 {
    public dx7 a;
    public boolean b;

    @Override // ks5
    public final ks5 a(Object obj) {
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
            dx7 dx7Var = this.a;
            dx7 dx7Var2 = new dx7();
            dx7Var2.d(dx7Var.c);
            if (dx7Var.c != 0) {
                i2 = 0;
                while (i2 != -1) {
                    q4f.j(i2, dx7Var.c);
                    Object obj2 = dx7Var.a[i2];
                    q4f.j(i2, dx7Var.c);
                    dx7Var2.e(dx7Var.b[i2], obj2);
                    i2++;
                    if (i2 >= dx7Var.c) {
                    }
                }
                this.a = dx7Var2;
            }
            i2 = -1;
        }
        this.b = false;
        obj.getClass();
        dx7 dx7Var3 = this.a;
        dx7Var3.e(dx7Var3.b(obj) + i, obj);
    }
}
