// default package

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vxf extends xx4 implements bg6 {
    public static final WeakHashMap p0 = new WeakHashMap();
    public final ku8 o0 = new ku8();

    @Override // xx4
    public final void A() {
        this.Y = true;
        ku8 ku8Var = this.o0;
        ku8Var.a = (byte) 5;
        Iterator it = ((Map) ku8Var.b).values().iterator();
        while (it.hasNext()) {
            ((xf6) it.next()).onDestroy();
        }
    }

    @Override // xx4
    public final void F() {
        this.Y = true;
        ku8 ku8Var = this.o0;
        ku8Var.a = (byte) 3;
        Iterator it = ((Map) ku8Var.b).values().iterator();
        while (it.hasNext()) {
            ((xf6) it.next()).onResume();
        }
    }

    @Override // xx4
    public final void G(Bundle bundle) {
        this.o0.c(bundle);
    }

    @Override // xx4
    public final void H() {
        this.Y = true;
        ku8 ku8Var = this.o0;
        ku8Var.a = (byte) 2;
        Iterator it = ((Map) ku8Var.b).values().iterator();
        while (it.hasNext()) {
            ((xf6) it.next()).onStart();
        }
    }

    @Override // xx4
    public final void I() {
        this.Y = true;
        ku8 ku8Var = this.o0;
        ku8Var.a = (byte) 4;
        Iterator it = ((Map) ku8Var.b).values().iterator();
        while (it.hasNext()) {
            ((xf6) it.next()).onStop();
        }
    }

    @Override // bg6
    public final void a(String str, xf6 xf6Var) {
        this.o0.a(str, xf6Var);
    }

    @Override // bg6
    public final xf6 b(Class cls, String str) {
        return (xf6) cls.cast(((Map) this.o0.b).get(str));
    }

    @Override // xx4
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.o0.b).values().iterator();
        while (it.hasNext()) {
            ((xf6) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // xx4
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        Iterator it = ((Map) this.o0.b).values().iterator();
        while (it.hasNext()) {
            ((xf6) it.next()).onActivityResult(i, i2, intent);
        }
    }

    @Override // xx4
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.o0.b(bundle);
    }
}
