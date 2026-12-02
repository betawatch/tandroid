// default package

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public class yx9 implements Iterable {
    public vx9 a;
    public vx9 b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0047, code lost:
    
        if (r1.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004f, code lost:
    
        if (((ux9) r6).hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0051, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0052, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof yx9)) {
            return false;
        }
        yx9 yx9Var = (yx9) obj;
        if (this.d != yx9Var.d) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = yx9Var.iterator();
        while (true) {
            ux9 ux9Var = (ux9) it;
            if (!ux9Var.hasNext()) {
                break;
            }
            ux9 ux9Var2 = (ux9) it2;
            if (!ux9Var2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) ux9Var.next();
            Object next = ux9Var2.next();
            if (entry == null) {
                if (next != null) {
                    break;
                }
            } else if (!entry.equals(next)) {
                break;
            }
        }
        return false;
    }

    public vx9 h(Object obj) {
        vx9 vx9Var = this.a;
        while (vx9Var != null && !vx9Var.a.equals(obj)) {
            vx9Var = vx9Var.c;
        }
        return vx9Var;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            ux9 ux9Var = (ux9) it;
            if (!ux9Var.hasNext()) {
                return i;
            }
            i += ((Map.Entry) ux9Var.next()).hashCode();
        }
    }

    public Object i(Object obj) {
        vx9 h = h(obj);
        if (h == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((xx9) it.next()).a(h);
            }
        }
        vx9 vx9Var = h.d;
        vx9 vx9Var2 = h.c;
        if (vx9Var != null) {
            vx9Var.c = vx9Var2;
        } else {
            this.a = vx9Var2;
        }
        vx9 vx9Var3 = h.c;
        if (vx9Var3 != null) {
            vx9Var3.d = vx9Var;
        } else {
            this.b = vx9Var;
        }
        h.c = null;
        h.d = null;
        return h.b;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        ux9 ux9Var = new ux9(this.a, this.b, (byte) 0);
        this.c.put(ux9Var, Boolean.FALSE);
        return ux9Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            ux9 ux9Var = (ux9) it;
            if (!ux9Var.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) ux9Var.next()).toString());
            if (ux9Var.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
