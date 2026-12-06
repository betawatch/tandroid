// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class w76 extends m76 {
    public cb4 a;
    public l76 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final z7b h;

    public w76(u76 u76Var) {
        new AtomicReference(null);
        this.a = new cb4();
        l76 l76Var = l76.b;
        this.b = l76Var;
        this.g = new ArrayList();
        this.c = new WeakReference(u76Var);
        this.h = new z7b(l76Var);
    }

    @Override // m76
    public final void a(t76 t76Var) {
        r76 ge3Var;
        Object obj;
        u76 u76Var;
        d("addObserver");
        l76 l76Var = this.b;
        l76 l76Var2 = l76.a;
        if (l76Var != l76Var2) {
            l76Var2 = l76.b;
        }
        v76 v76Var = new v76();
        HashMap hashMap = x76.a;
        boolean z = t76Var instanceof r76;
        boolean z2 = t76Var instanceof qz3;
        Object obj2 = null;
        byte b = 1;
        if (z && z2) {
            ge3Var = new ge3((qz3) t76Var, (r76) t76Var, r6);
        } else if (z2) {
            ge3Var = new ge3((qz3) t76Var, obj2, r6);
        } else if (z) {
            ge3Var = (r76) t76Var;
        } else {
            Class<?> cls = t76Var.getClass();
            if (x76.b(cls) == 2) {
                Object obj3 = x76.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() == 1) {
                    x76.a((Constructor) list.get(0), t76Var);
                    throw null;
                }
                int size = list.size();
                dy4[] dy4VarArr = new dy4[size];
                if (size > 0) {
                    x76.a((Constructor) list.get(0), t76Var);
                    throw null;
                }
                ge3Var = new yc9(dy4VarArr, b);
            } else {
                ge3Var = new ge3(t76Var);
            }
        }
        v76Var.b = ge3Var;
        v76Var.a = l76Var2;
        cb4 cb4Var = this.a;
        nz9 h = cb4Var.h(t76Var);
        if (h != null) {
            obj = h.b;
        } else {
            HashMap hashMap2 = cb4Var.e;
            nz9 nz9Var = new nz9(t76Var, v76Var);
            cb4Var.d++;
            nz9 nz9Var2 = cb4Var.b;
            if (nz9Var2 == null) {
                cb4Var.a = nz9Var;
                cb4Var.b = nz9Var;
            } else {
                nz9Var2.c = nz9Var;
                nz9Var.d = nz9Var2;
                cb4Var.b = nz9Var;
            }
            hashMap2.put(t76Var, nz9Var);
            obj = null;
        }
        if (((v76) obj) != null || (u76Var = (u76) this.c.get()) == null) {
            return;
        }
        r6 = (this.d != 0 || this.e) ? (byte) 1 : (byte) 0;
        l76 c = c(t76Var);
        this.d++;
        while (v76Var.a.compareTo(c) < 0 && this.a.e.containsKey(t76Var)) {
            l76 l76Var3 = v76Var.a;
            ArrayList arrayList = this.g;
            arrayList.add(l76Var3);
            i76 i76Var = k76.Companion;
            l76 l76Var4 = v76Var.a;
            i76Var.getClass();
            l76Var4.getClass();
            int ordinal = l76Var4.ordinal();
            k76 k76Var = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : k76.ON_RESUME : k76.ON_START : k76.ON_CREATE;
            if (k76Var == null) {
                ka5.o(v76Var.a, "no event up from ");
                return;
            } else {
                v76Var.a(u76Var, k76Var);
                arrayList.remove(arrayList.size() - 1);
                c = c(t76Var);
            }
        }
        if (r6 == 0) {
            g();
        }
        this.d--;
    }

    @Override // m76
    public final void b(t76 t76Var) {
        t76Var.getClass();
        d("removeObserver");
        this.a.i(t76Var);
    }

    public final l76 c(t76 t76Var) {
        HashMap hashMap = this.a.e;
        nz9 nz9Var = hashMap.containsKey(t76Var) ? ((nz9) hashMap.get(t76Var)).d : null;
        l76 l76Var = nz9Var != null ? ((v76) nz9Var.b).a : null;
        ArrayList arrayList = this.g;
        l76 l76Var2 = arrayList.isEmpty() ? null : (l76) f10.g(1, arrayList);
        l76 l76Var3 = this.b;
        if (l76Var == null || l76Var.compareTo(l76Var3) >= 0) {
            l76Var = l76Var3;
        }
        return (l76Var2 == null || l76Var2.compareTo(l76Var) >= 0) ? l76Var : l76Var2;
    }

    public final void d(String str) {
        ps.a().getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(xg4.y("Method ", str, " must be called on the main thread").toString());
        }
    }

    public final void e(k76 k76Var) {
        k76Var.getClass();
        d("handleLifecycleEvent");
        f(k76Var.a());
    }

    public final void f(l76 l76Var) {
        l76 l76Var2 = this.b;
        if (l76Var2 != l76Var) {
            l76 l76Var3 = l76.b;
            l76 l76Var4 = l76.a;
            if (l76Var2 == l76Var3 && l76Var == l76Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(l76Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = l76Var;
            if (this.e || this.d != 0) {
                this.f = true;
                return;
            }
            this.e = true;
            g();
            this.e = false;
            if (this.b == l76Var4) {
                this.a = new cb4();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0030, code lost:
    
        r11.f = false;
        r11.h.d(null, r11.b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        u76 u76Var = (u76) this.c.get();
        if (u76Var == null) {
            fpb.c("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (true) {
            cb4 cb4Var = this.a;
            if (cb4Var.d == 0) {
                break;
            }
            nz9 nz9Var = cb4Var.a;
            nz9Var.getClass();
            l76 l76Var = ((v76) nz9Var.b).a;
            nz9 nz9Var2 = this.a.b;
            nz9Var2.getClass();
            l76 l76Var2 = ((v76) nz9Var2.b).a;
            if (l76Var == l76Var2 && this.b == l76Var2) {
                break;
            }
            this.f = false;
            l76 l76Var3 = this.b;
            nz9 nz9Var3 = this.a.a;
            nz9Var3.getClass();
            int compareTo = l76Var3.compareTo(((v76) nz9Var3.b).a);
            ArrayList arrayList = this.g;
            if (compareTo < 0) {
                cb4 cb4Var2 = this.a;
                mz9 mz9Var = new mz9(cb4Var2.b, cb4Var2.a, (byte) 1);
                cb4Var2.c.put(mz9Var, Boolean.FALSE);
                while (mz9Var.hasNext() && !this.f) {
                    Map.Entry entry = (Map.Entry) mz9Var.next();
                    entry.getClass();
                    t76 t76Var = (t76) entry.getKey();
                    v76 v76Var = (v76) entry.getValue();
                    while (v76Var.a.compareTo(this.b) > 0 && !this.f && this.a.e.containsKey(t76Var)) {
                        i76 i76Var = k76.Companion;
                        l76 l76Var4 = v76Var.a;
                        i76Var.getClass();
                        l76Var4.getClass();
                        int ordinal = l76Var4.ordinal();
                        k76 k76Var = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : k76.ON_PAUSE : k76.ON_STOP : k76.ON_DESTROY;
                        if (k76Var == null) {
                            ka5.o(v76Var.a, "no event down from ");
                            return;
                        } else {
                            arrayList.add(k76Var.a());
                            v76Var.a(u76Var, k76Var);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
            nz9 nz9Var4 = this.a.b;
            if (!this.f && nz9Var4 != null && this.b.compareTo(((v76) nz9Var4.b).a) > 0) {
                cb4 cb4Var3 = this.a;
                oz9 oz9Var = new oz9(cb4Var3);
                cb4Var3.c.put(oz9Var, Boolean.FALSE);
                while (oz9Var.hasNext() && !this.f) {
                    Map.Entry entry2 = (Map.Entry) oz9Var.next();
                    t76 t76Var2 = (t76) entry2.getKey();
                    v76 v76Var2 = (v76) entry2.getValue();
                    while (v76Var2.a.compareTo(this.b) < 0 && !this.f && this.a.e.containsKey(t76Var2)) {
                        arrayList.add(v76Var2.a);
                        i76 i76Var2 = k76.Companion;
                        l76 l76Var5 = v76Var2.a;
                        i76Var2.getClass();
                        l76Var5.getClass();
                        int ordinal2 = l76Var5.ordinal();
                        k76 k76Var2 = ordinal2 != 1 ? ordinal2 != 2 ? ordinal2 != 3 ? null : k76.ON_RESUME : k76.ON_START : k76.ON_CREATE;
                        if (k76Var2 == null) {
                            ka5.o(v76Var2.a, "no event up from ");
                            return;
                        } else {
                            v76Var2.a(u76Var, k76Var2);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
        }
    }
}
