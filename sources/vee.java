// default package

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vee extends cy4 implements ig6 {
    public static final WeakHashMap p0 = new WeakHashMap();
    public final ou8 o0 = new ou8();

    @Override // cy4
    public final void A() {
        this.Y = true;
        ou8 ou8Var = this.o0;
        ou8Var.a = (byte) 5;
        Iterator it = ((Map) ou8Var.b).values().iterator();
        while (it.hasNext()) {
            ((eg6) it.next()).onDestroy();
        }
    }

    @Override // cy4
    public final void F() {
        this.Y = true;
        ou8 ou8Var = this.o0;
        ou8Var.a = (byte) 3;
        Iterator it = ((Map) ou8Var.b).values().iterator();
        while (it.hasNext()) {
            ((eg6) it.next()).onResume();
        }
    }

    @Override // cy4
    public final void G(Bundle bundle) {
        this.o0.c(bundle);
    }

    @Override // cy4
    public final void H() {
        this.Y = true;
        ou8 ou8Var = this.o0;
        ou8Var.a = (byte) 2;
        Iterator it = ((Map) ou8Var.b).values().iterator();
        while (it.hasNext()) {
            ((eg6) it.next()).onStart();
        }
    }

    @Override // cy4
    public final void I() {
        this.Y = true;
        ou8 ou8Var = this.o0;
        ou8Var.a = (byte) 4;
        Iterator it = ((Map) ou8Var.b).values().iterator();
        while (it.hasNext()) {
            ((eg6) it.next()).onStop();
        }
    }

    @Override // ig6
    public final void a(String str, eg6 eg6Var) {
        this.o0.a(str, eg6Var);
    }

    @Override // ig6
    public final eg6 b(Class cls, String str) {
        return (eg6) cls.cast(((Map) this.o0.b).get(str));
    }

    @Override // cy4
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.o0.b).values().iterator();
        while (it.hasNext()) {
            ((eg6) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // cy4
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        Iterator it = ((Map) this.o0.b).values().iterator();
        while (it.hasNext()) {
            ((eg6) it.next()).onActivityResult(i, i2, intent);
        }
    }

    @Override // cy4
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.o0.b(bundle);
    }
}
