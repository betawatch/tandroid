// default package

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class wyd extends yr4 implements c76 {
    public static final WeakHashMap m0 = new WeakHashMap();
    public final uj8 l0 = new uj8();

    @Override // yr4
    public final void A() {
        this.V = true;
        uj8 uj8Var = this.l0;
        uj8Var.a = (byte) 5;
        Iterator it = ((Map) uj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((y66) it.next()).onDestroy();
        }
    }

    @Override // yr4
    public final void F() {
        this.V = true;
        uj8 uj8Var = this.l0;
        uj8Var.a = (byte) 3;
        Iterator it = ((Map) uj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((y66) it.next()).onResume();
        }
    }

    @Override // yr4
    public final void G(Bundle bundle) {
        this.l0.c(bundle);
    }

    @Override // yr4
    public final void H() {
        this.V = true;
        uj8 uj8Var = this.l0;
        uj8Var.a = (byte) 2;
        Iterator it = ((Map) uj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((y66) it.next()).onStart();
        }
    }

    @Override // yr4
    public final void I() {
        this.V = true;
        uj8 uj8Var = this.l0;
        uj8Var.a = (byte) 4;
        Iterator it = ((Map) uj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((y66) it.next()).onStop();
        }
    }

    @Override // c76
    public final void a(String str, y66 y66Var) {
        this.l0.a(str, y66Var);
    }

    @Override // c76
    public final y66 b(Class cls, String str) {
        return (y66) cls.cast(((Map) this.l0.b).get(str));
    }

    @Override // yr4
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.l0.b).values().iterator();
        while (it.hasNext()) {
            ((y66) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // yr4
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        Iterator it = ((Map) this.l0.b).values().iterator();
        while (it.hasNext()) {
            ((y66) it.next()).onActivityResult(i, i2, intent);
        }
    }

    @Override // yr4
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.l0.b(bundle);
    }
}
