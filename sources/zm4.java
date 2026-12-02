// default package

import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class zm4 {
    public final ko4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public long g;

    public zm4(ko4 ko4Var) {
        this.a = ko4Var;
    }

    public final void a() {
        if (this.f) {
            boolean z = this.b;
            ko4 ko4Var = this.a;
            if (z || this.c || this.d || !this.e) {
                io4 io4Var = ko4Var.b;
                if (io4Var.e()) {
                    io4Var.G = true;
                    io4Var.x.start();
                    io4Var.D.setEmpty();
                    return;
                }
                return;
            }
            View view = ko4Var.a;
            il0 il0Var = ko4Var.l;
            view.removeOnLayoutChangeListener(il0Var);
            ko4Var.a.addOnLayoutChangeListener(il0Var);
            ko4Var.c();
            this.g = System.currentTimeMillis();
        }
    }
}
