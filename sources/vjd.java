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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class vjd extends Fragment implements t96 {
    public static final WeakHashMap b = new WeakHashMap();
    public final gn8 a = new gn8();

    @Override // t96
    public final void a(String str, p96 p96Var) {
        this.a.a(str, p96Var);
    }

    @Override // t96
    public final p96 b(Class cls, String str) {
        return (p96) cls.cast(((Map) this.a.b).get(str));
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((p96) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // t96
    public final Activity e() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((p96) it.next()).onActivityResult(i, i2, intent);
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
        gn8 gn8Var = this.a;
        gn8Var.a = (byte) 5;
        Iterator it = ((Map) gn8Var.b).values().iterator();
        while (it.hasNext()) {
            ((p96) it.next()).onDestroy();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        gn8 gn8Var = this.a;
        gn8Var.a = (byte) 3;
        Iterator it = ((Map) gn8Var.b).values().iterator();
        while (it.hasNext()) {
            ((p96) it.next()).onResume();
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
        gn8 gn8Var = this.a;
        gn8Var.a = (byte) 2;
        Iterator it = ((Map) gn8Var.b).values().iterator();
        while (it.hasNext()) {
            ((p96) it.next()).onStart();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        gn8 gn8Var = this.a;
        gn8Var.a = (byte) 4;
        Iterator it = ((Map) gn8Var.b).values().iterator();
        while (it.hasNext()) {
            ((p96) it.next()).onStop();
        }
    }
}
