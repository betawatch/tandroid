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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class wed extends Fragment implements i66 {
    public static final WeakHashMap b = new WeakHashMap();
    public final fj8 a = new fj8();

    @Override // i66
    public final void a(String str, e66 e66Var) {
        this.a.a(str, e66Var);
    }

    @Override // i66
    public final e66 b(Class cls, String str) {
        return (e66) cls.cast(((Map) this.a.b).get(str));
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((e66) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // i66
    public final Activity e() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((e66) it.next()).onActivityResult(i, i2, intent);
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
        fj8 fj8Var = this.a;
        fj8Var.a = (byte) 5;
        Iterator it = ((Map) fj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((e66) it.next()).onDestroy();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        fj8 fj8Var = this.a;
        fj8Var.a = (byte) 3;
        Iterator it = ((Map) fj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((e66) it.next()).onResume();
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
        fj8 fj8Var = this.a;
        fj8Var.a = (byte) 2;
        Iterator it = ((Map) fj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((e66) it.next()).onStart();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        fj8 fj8Var = this.a;
        fj8Var.a = (byte) 4;
        Iterator it = ((Map) fj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((e66) it.next()).onStop();
        }
    }
}
