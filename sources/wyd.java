// default package

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class wyd extends as4 implements e76 {
    public static final WeakHashMap m0 = new WeakHashMap();
    public final vj8 l0 = new vj8();

    @Override // as4
    public final void A() {
        this.V = true;
        vj8 vj8Var = this.l0;
        vj8Var.a = (byte) 5;
        Iterator it = ((Map) vj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((a76) it.next()).onDestroy();
        }
    }

    @Override // as4
    public final void F() {
        this.V = true;
        vj8 vj8Var = this.l0;
        vj8Var.a = (byte) 3;
        Iterator it = ((Map) vj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((a76) it.next()).onResume();
        }
    }

    @Override // as4
    public final void G(Bundle bundle) {
        this.l0.c(bundle);
    }

    @Override // as4
    public final void H() {
        this.V = true;
        vj8 vj8Var = this.l0;
        vj8Var.a = (byte) 2;
        Iterator it = ((Map) vj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((a76) it.next()).onStart();
        }
    }

    @Override // as4
    public final void I() {
        this.V = true;
        vj8 vj8Var = this.l0;
        vj8Var.a = (byte) 4;
        Iterator it = ((Map) vj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((a76) it.next()).onStop();
        }
    }

    @Override // e76
    public final void a(String str, a76 a76Var) {
        this.l0.a(str, a76Var);
    }

    @Override // e76
    public final a76 b(Class cls, String str) {
        return (a76) cls.cast(((Map) this.l0.b).get(str));
    }

    @Override // as4
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.l0.b).values().iterator();
        while (it.hasNext()) {
            ((a76) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // as4
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        Iterator it = ((Map) this.l0.b).values().iterator();
        while (it.hasNext()) {
            ((a76) it.next()).onActivityResult(i, i2, intent);
        }
    }

    @Override // as4
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.l0.b(bundle);
    }
}
