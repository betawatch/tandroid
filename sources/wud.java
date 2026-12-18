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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class wud extends Fragment implements cf6 {
    public static final WeakHashMap b = new WeakHashMap();
    public final cu8 a = new cu8();

    @Override // cf6
    public final void a(String str, ye6 ye6Var) {
        this.a.a(str, ye6Var);
    }

    @Override // cf6
    public final ye6 b(Class cls, String str) {
        return (ye6) cls.cast(((Map) this.a.b).get(str));
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((ye6) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // cf6
    public final Activity e() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((ye6) it.next()).onActivityResult(i, i2, intent);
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
        cu8 cu8Var = this.a;
        cu8Var.a = (byte) 5;
        Iterator it = ((Map) cu8Var.b).values().iterator();
        while (it.hasNext()) {
            ((ye6) it.next()).onDestroy();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        cu8 cu8Var = this.a;
        cu8Var.a = (byte) 3;
        Iterator it = ((Map) cu8Var.b).values().iterator();
        while (it.hasNext()) {
            ((ye6) it.next()).onResume();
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
        cu8 cu8Var = this.a;
        cu8Var.a = (byte) 2;
        Iterator it = ((Map) cu8Var.b).values().iterator();
        while (it.hasNext()) {
            ((ye6) it.next()).onStart();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        cu8 cu8Var = this.a;
        cu8Var.a = (byte) 4;
        Iterator it = ((Map) cu8Var.b).values().iterator();
        while (it.hasNext()) {
            ((ye6) it.next()).onStop();
        }
    }
}
