// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xq4 extends jqf {
    public static final kfi h = new kfi();
    public final boolean e;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public boolean f = false;
    public boolean g = false;

    public xq4(boolean z) {
        this.e = z;
    }

    @Override // jqf
    public final void b() {
        if (uq4.K(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f = true;
    }

    public final void c(sp4 sp4Var, boolean z) {
        if (uq4.K(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + sp4Var);
        }
        e(sp4Var.e, z);
    }

    public final void d(String str, boolean z) {
        if (uq4.K(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        e(str, z);
    }

    public final void e(String str, boolean z) {
        HashMap hashMap = this.c;
        xq4 xq4Var = (xq4) hashMap.get(str);
        if (xq4Var != null) {
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(xq4Var.c.keySet());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    xq4Var.d((String) obj, true);
                }
            }
            xq4Var.b();
            hashMap.remove(str);
        }
        HashMap hashMap2 = this.d;
        qqf qqfVar = (qqf) hashMap2.get(str);
        if (qqfVar != null) {
            qqfVar.a();
            hashMap2.remove(str);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xq4.class != obj.getClass()) {
            return false;
        }
        xq4 xq4Var = (xq4) obj;
        return this.b.equals(xq4Var.b) && this.c.equals(xq4Var.c) && this.d.equals(xq4Var.d);
    }

    public final void f(sp4 sp4Var) {
        if (this.g) {
            if (uq4.K(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.b.remove(sp4Var.e) == null || !uq4.K(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + sp4Var);
        }
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.b.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.d.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
