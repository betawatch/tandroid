// default package

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class xxd extends fr4 implements i66 {
    public static final WeakHashMap m0 = new WeakHashMap();
    public final fj8 l0 = new fj8();

    @Override // fr4
    public final void A() {
        this.V = true;
        fj8 fj8Var = this.l0;
        fj8Var.a = (byte) 5;
        Iterator it = ((Map) fj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((e66) it.next()).onDestroy();
        }
    }

    @Override // fr4
    public final void F() {
        this.V = true;
        fj8 fj8Var = this.l0;
        fj8Var.a = (byte) 3;
        Iterator it = ((Map) fj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((e66) it.next()).onResume();
        }
    }

    @Override // fr4
    public final void G(Bundle bundle) {
        this.l0.c(bundle);
    }

    @Override // fr4
    public final void H() {
        this.V = true;
        fj8 fj8Var = this.l0;
        fj8Var.a = (byte) 2;
        Iterator it = ((Map) fj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((e66) it.next()).onStart();
        }
    }

    @Override // fr4
    public final void I() {
        this.V = true;
        fj8 fj8Var = this.l0;
        fj8Var.a = (byte) 4;
        Iterator it = ((Map) fj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((e66) it.next()).onStop();
        }
    }

    @Override // i66
    public final void a(String str, e66 e66Var) {
        this.l0.a(str, e66Var);
    }

    @Override // i66
    public final e66 b(Class cls, String str) {
        return (e66) cls.cast(((Map) this.l0.b).get(str));
    }

    @Override // fr4
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.l0.b).values().iterator();
        while (it.hasNext()) {
            ((e66) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // fr4
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        Iterator it = ((Map) this.l0.b).values().iterator();
        while (it.hasNext()) {
            ((e66) it.next()).onActivityResult(i, i2, intent);
        }
    }

    @Override // fr4
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.l0.b(bundle);
    }
}
