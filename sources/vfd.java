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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class vfd extends Fragment implements e76 {
    public static final WeakHashMap b = new WeakHashMap();
    public final vj8 a = new vj8();

    @Override // e76
    public final void a(String str, a76 a76Var) {
        this.a.a(str, a76Var);
    }

    @Override // e76
    public final a76 b(Class cls, String str) {
        return (a76) cls.cast(((Map) this.a.b).get(str));
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((a76) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // e76
    public final Activity e() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((a76) it.next()).onActivityResult(i, i2, intent);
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
        vj8 vj8Var = this.a;
        vj8Var.a = (byte) 5;
        Iterator it = ((Map) vj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((a76) it.next()).onDestroy();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        vj8 vj8Var = this.a;
        vj8Var.a = (byte) 3;
        Iterator it = ((Map) vj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((a76) it.next()).onResume();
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
        vj8 vj8Var = this.a;
        vj8Var.a = (byte) 2;
        Iterator it = ((Map) vj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((a76) it.next()).onStart();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        vj8 vj8Var = this.a;
        vj8Var.a = (byte) 4;
        Iterator it = ((Map) vj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((a76) it.next()).onStop();
        }
    }
}
