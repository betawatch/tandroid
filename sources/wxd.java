// default package

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class wxd extends gr4 implements j66 {
    public static final WeakHashMap m0 = new WeakHashMap();
    public final dj8 l0 = new dj8();

    @Override // gr4
    public final void A() {
        this.V = true;
        dj8 dj8Var = this.l0;
        dj8Var.a = (byte) 5;
        Iterator it = ((Map) dj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((f66) it.next()).onDestroy();
        }
    }

    @Override // gr4
    public final void F() {
        this.V = true;
        dj8 dj8Var = this.l0;
        dj8Var.a = (byte) 3;
        Iterator it = ((Map) dj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((f66) it.next()).onResume();
        }
    }

    @Override // gr4
    public final void G(Bundle bundle) {
        this.l0.c(bundle);
    }

    @Override // gr4
    public final void H() {
        this.V = true;
        dj8 dj8Var = this.l0;
        dj8Var.a = (byte) 2;
        Iterator it = ((Map) dj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((f66) it.next()).onStart();
        }
    }

    @Override // gr4
    public final void I() {
        this.V = true;
        dj8 dj8Var = this.l0;
        dj8Var.a = (byte) 4;
        Iterator it = ((Map) dj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((f66) it.next()).onStop();
        }
    }

    @Override // j66
    public final void a(String str, f66 f66Var) {
        this.l0.a(str, f66Var);
    }

    @Override // j66
    public final f66 b(Class cls, String str) {
        return (f66) cls.cast(((Map) this.l0.b).get(str));
    }

    @Override // gr4
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.l0.b).values().iterator();
        while (it.hasNext()) {
            ((f66) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // gr4
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        Iterator it = ((Map) this.l0.b).values().iterator();
        while (it.hasNext()) {
            ((f66) it.next()).onActivityResult(i, i2, intent);
        }
    }

    @Override // gr4
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.l0.b(bundle);
    }
}
