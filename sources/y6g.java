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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class y6g extends Fragment implements ba6 {
    public static final WeakHashMap b = new WeakHashMap();
    public final an8 a = new an8();

    @Override // ba6
    public final void a(String str, x96 x96Var) {
        this.a.a(str, x96Var);
    }

    @Override // ba6
    public final x96 b(Class cls, String str) {
        return (x96) cls.cast(((Map) this.a.b).get(str));
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((x96) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // ba6
    public final Activity e() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((x96) it.next()).onActivityResult(i, i2, intent);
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
        an8 an8Var = this.a;
        an8Var.a = (byte) 5;
        Iterator it = ((Map) an8Var.b).values().iterator();
        while (it.hasNext()) {
            ((x96) it.next()).onDestroy();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        an8 an8Var = this.a;
        an8Var.a = (byte) 3;
        Iterator it = ((Map) an8Var.b).values().iterator();
        while (it.hasNext()) {
            ((x96) it.next()).onResume();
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
        an8 an8Var = this.a;
        an8Var.a = (byte) 2;
        Iterator it = ((Map) an8Var.b).values().iterator();
        while (it.hasNext()) {
            ((x96) it.next()).onStart();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        an8 an8Var = this.a;
        an8Var.a = (byte) 4;
        Iterator it = ((Map) an8Var.b).values().iterator();
        while (it.hasNext()) {
            ((x96) it.next()).onStop();
        }
    }
}
