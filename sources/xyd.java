// default package

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class xyd extends zr4 implements d76 {
    public static final WeakHashMap m0 = new WeakHashMap();
    public final vj8 l0 = new vj8();

    @Override // zr4
    public final void A() {
        this.V = true;
        vj8 vj8Var = this.l0;
        vj8Var.a = (byte) 5;
        Iterator it = ((Map) vj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((z66) it.next()).onDestroy();
        }
    }

    @Override // zr4
    public final void F() {
        this.V = true;
        vj8 vj8Var = this.l0;
        vj8Var.a = (byte) 3;
        Iterator it = ((Map) vj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((z66) it.next()).onResume();
        }
    }

    @Override // zr4
    public final void G(Bundle bundle) {
        this.l0.c(bundle);
    }

    @Override // zr4
    public final void H() {
        this.V = true;
        vj8 vj8Var = this.l0;
        vj8Var.a = (byte) 2;
        Iterator it = ((Map) vj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((z66) it.next()).onStart();
        }
    }

    @Override // zr4
    public final void I() {
        this.V = true;
        vj8 vj8Var = this.l0;
        vj8Var.a = (byte) 4;
        Iterator it = ((Map) vj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((z66) it.next()).onStop();
        }
    }

    @Override // d76
    public final void a(String str, z66 z66Var) {
        this.l0.a(str, z66Var);
    }

    @Override // d76
    public final z66 b(Class cls, String str) {
        return (z66) cls.cast(((Map) this.l0.b).get(str));
    }

    @Override // zr4
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.l0.b).values().iterator();
        while (it.hasNext()) {
            ((z66) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // zr4
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        Iterator it = ((Map) this.l0.b).values().iterator();
        while (it.hasNext()) {
            ((z66) it.next()).onActivityResult(i, i2, intent);
        }
    }

    @Override // zr4
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.l0.b(bundle);
    }
}
