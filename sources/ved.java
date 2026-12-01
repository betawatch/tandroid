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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ved extends Fragment implements j66 {
    public static final WeakHashMap b = new WeakHashMap();
    public final dj8 a = new dj8();

    @Override // j66
    public final void a(String str, f66 f66Var) {
        this.a.a(str, f66Var);
    }

    @Override // j66
    public final f66 b(Class cls, String str) {
        return (f66) cls.cast(((Map) this.a.b).get(str));
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((f66) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // j66
    public final Activity e() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((f66) it.next()).onActivityResult(i, i2, intent);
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
        dj8 dj8Var = this.a;
        dj8Var.a = (byte) 5;
        Iterator it = ((Map) dj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((f66) it.next()).onDestroy();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        dj8 dj8Var = this.a;
        dj8Var.a = (byte) 3;
        Iterator it = ((Map) dj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((f66) it.next()).onResume();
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
        dj8 dj8Var = this.a;
        dj8Var.a = (byte) 2;
        Iterator it = ((Map) dj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((f66) it.next()).onStart();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        dj8 dj8Var = this.a;
        dj8Var.a = (byte) 4;
        Iterator it = ((Map) dj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((f66) it.next()).onStop();
        }
    }
}
