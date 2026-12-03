// default package

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class vfd extends Fragment implements c76 {
    public static final WeakHashMap b = new WeakHashMap();
    public final uj8 a = new uj8();

    @Override // c76
    public final void a(String str, y66 y66Var) {
        this.a.a(str, y66Var);
    }

    @Override // c76
    public final y66 b(Class cls, String str) {
        return (y66) cls.cast(((Map) this.a.b).get(str));
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((y66) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // c76
    public final Activity e() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((y66) it.next()).onActivityResult(i, i2, intent);
        }
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.a.b(bundle);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        uj8 uj8Var = this.a;
        uj8Var.a = (byte) 5;
        Iterator it = ((Map) uj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((y66) it.next()).onDestroy();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        uj8 uj8Var = this.a;
        uj8Var.a = (byte) 3;
        Iterator it = ((Map) uj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((y66) it.next()).onResume();
        }
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.a.c(bundle);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        uj8 uj8Var = this.a;
        uj8Var.a = (byte) 2;
        Iterator it = ((Map) uj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((y66) it.next()).onStart();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        uj8 uj8Var = this.a;
        uj8Var.a = (byte) 4;
        Iterator it = ((Map) uj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((y66) it.next()).onStop();
        }
    }
}
