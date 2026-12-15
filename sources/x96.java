// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class x96 extends n96 {
    public tb4 a;
    public m96 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final dab h;

    public x96(v96 v96Var) {
        new AtomicReference(null);
        this.a = new tb4();
        m96 m96Var = m96.b;
        this.b = m96Var;
        this.g = new ArrayList();
        this.c = new WeakReference(v96Var);
        this.h = new dab(m96Var);
    }

    @Override // n96
    public final void a(u96 u96Var) {
        s96 xe3Var;
        Object obj;
        v96 v96Var;
        d("addObserver");
        m96 m96Var = this.b;
        m96 m96Var2 = m96.a;
        if (m96Var != m96Var2) {
            m96Var2 = m96.b;
        }
        w96 w96Var = new w96();
        HashMap hashMap = y96.a;
        boolean z = u96Var instanceof s96;
        boolean z2 = u96Var instanceof g04;
        Object obj2 = null;
        byte b = 1;
        if (z && z2) {
            xe3Var = new xe3((g04) u96Var, (s96) u96Var, r6);
        } else if (z2) {
            xe3Var = new xe3((g04) u96Var, obj2, r6);
        } else if (z) {
            xe3Var = (s96) u96Var;
        } else {
            Class<?> cls = u96Var.getClass();
            if (y96.b(cls) == 2) {
                Object obj3 = y96.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() == 1) {
                    y96.a((Constructor) list.get(0), u96Var);
                    throw null;
                }
                int size = list.size();
                ty4[] ty4VarArr = new ty4[size];
                if (size > 0) {
                    y96.a((Constructor) list.get(0), u96Var);
                    throw null;
                }
                xe3Var = new we9(ty4VarArr, b);
            } else {
                xe3Var = new xe3(u96Var);
            }
        }
        w96Var.b = xe3Var;
        w96Var.a = m96Var2;
        tb4 tb4Var = this.a;
        f1a h = tb4Var.h(u96Var);
        if (h != null) {
            obj = h.b;
        } else {
            HashMap hashMap2 = tb4Var.e;
            f1a f1aVar = new f1a(u96Var, w96Var);
            tb4Var.d++;
            f1a f1aVar2 = tb4Var.b;
            if (f1aVar2 == null) {
                tb4Var.a = f1aVar;
                tb4Var.b = f1aVar;
            } else {
                f1aVar2.c = f1aVar;
                f1aVar.d = f1aVar2;
                tb4Var.b = f1aVar;
            }
            hashMap2.put(u96Var, f1aVar);
            obj = null;
        }
        if (((w96) obj) != null || (v96Var = (v96) this.c.get()) == null) {
            return;
        }
        r6 = (this.d != 0 || this.e) ? (byte) 1 : (byte) 0;
        m96 c = c(u96Var);
        this.d++;
        while (w96Var.a.compareTo(c) < 0 && this.a.e.containsKey(u96Var)) {
            m96 m96Var3 = w96Var.a;
            ArrayList arrayList = this.g;
            arrayList.add(m96Var3);
            j96 j96Var = l96.Companion;
            m96 m96Var4 = w96Var.a;
            j96Var.getClass();
            m96Var4.getClass();
            int ordinal = m96Var4.ordinal();
            l96 l96Var = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : l96.ON_RESUME : l96.ON_START : l96.ON_CREATE;
            if (l96Var == null) {
                e95.q(w96Var.a, "no event up from ");
                return;
            } else {
                w96Var.a(v96Var, l96Var);
                arrayList.remove(arrayList.size() - 1);
                c = c(u96Var);
            }
        }
        if (r6 == 0) {
            g();
        }
        this.d--;
    }

    @Override // n96
    public final void b(u96 u96Var) {
        u96Var.getClass();
        d("removeObserver");
        this.a.i(u96Var);
    }

    public final m96 c(u96 u96Var) {
        HashMap hashMap = this.a.e;
        f1a f1aVar = hashMap.containsKey(u96Var) ? ((f1a) hashMap.get(u96Var)).d : null;
        m96 m96Var = f1aVar != null ? ((w96) f1aVar.b).a : null;
        ArrayList arrayList = this.g;
        m96 m96Var2 = arrayList.isEmpty() ? null : (m96) o40.h(1, arrayList);
        m96 m96Var3 = this.b;
        if (m96Var == null || m96Var.compareTo(m96Var3) >= 0) {
            m96Var = m96Var3;
        }
        return (m96Var2 == null || m96Var2.compareTo(m96Var) >= 0) ? m96Var : m96Var2;
    }

    public final void d(String str) {
        ws.a().getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(go4.x("Method ", str, " must be called on the main thread").toString());
        }
    }

    public final void e(l96 l96Var) {
        l96Var.getClass();
        d("handleLifecycleEvent");
        f(l96Var.a());
    }

    public final void f(m96 m96Var) {
        m96 m96Var2 = this.b;
        if (m96Var2 != m96Var) {
            m96 m96Var3 = m96.b;
            m96 m96Var4 = m96.a;
            if (m96Var2 == m96Var3 && m96Var == m96Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(m96Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = m96Var;
            if (this.e || this.d != 0) {
                this.f = true;
                return;
            }
            this.e = true;
            g();
            this.e = false;
            if (this.b == m96Var4) {
                this.a = new tb4();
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
        v96 v96Var = (v96) this.c.get();
        if (v96Var == null) {
            irb.b("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (true) {
            tb4 tb4Var = this.a;
            if (tb4Var.d == 0) {
                break;
            }
            f1a f1aVar = tb4Var.a;
            f1aVar.getClass();
            m96 m96Var = ((w96) f1aVar.b).a;
            f1a f1aVar2 = this.a.b;
            f1aVar2.getClass();
            m96 m96Var2 = ((w96) f1aVar2.b).a;
            if (m96Var == m96Var2 && this.b == m96Var2) {
                break;
            }
            this.f = false;
            m96 m96Var3 = this.b;
            f1a f1aVar3 = this.a.a;
            f1aVar3.getClass();
            int compareTo = m96Var3.compareTo(((w96) f1aVar3.b).a);
            ArrayList arrayList = this.g;
            if (compareTo < 0) {
                tb4 tb4Var2 = this.a;
                e1a e1aVar = new e1a(tb4Var2.b, tb4Var2.a, (byte) 1);
                tb4Var2.c.put(e1aVar, Boolean.FALSE);
                while (e1aVar.hasNext() && !this.f) {
                    Map.Entry entry = (Map.Entry) e1aVar.next();
                    entry.getClass();
                    u96 u96Var = (u96) entry.getKey();
                    w96 w96Var = (w96) entry.getValue();
                    while (w96Var.a.compareTo(this.b) > 0 && !this.f && this.a.e.containsKey(u96Var)) {
                        j96 j96Var = l96.Companion;
                        m96 m96Var4 = w96Var.a;
                        j96Var.getClass();
                        m96Var4.getClass();
                        int ordinal = m96Var4.ordinal();
                        l96 l96Var = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : l96.ON_PAUSE : l96.ON_STOP : l96.ON_DESTROY;
                        if (l96Var == null) {
                            e95.q(w96Var.a, "no event down from ");
                            return;
                        } else {
                            arrayList.add(l96Var.a());
                            w96Var.a(v96Var, l96Var);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
            f1a f1aVar4 = this.a.b;
            if (!this.f && f1aVar4 != null && this.b.compareTo(((w96) f1aVar4.b).a) > 0) {
                tb4 tb4Var3 = this.a;
                g1a g1aVar = new g1a(tb4Var3);
                tb4Var3.c.put(g1aVar, Boolean.FALSE);
                while (g1aVar.hasNext() && !this.f) {
                    Map.Entry entry2 = (Map.Entry) g1aVar.next();
                    u96 u96Var2 = (u96) entry2.getKey();
                    w96 w96Var2 = (w96) entry2.getValue();
                    while (w96Var2.a.compareTo(this.b) < 0 && !this.f && this.a.e.containsKey(u96Var2)) {
                        arrayList.add(w96Var2.a);
                        j96 j96Var2 = l96.Companion;
                        m96 m96Var5 = w96Var2.a;
                        j96Var2.getClass();
                        m96Var5.getClass();
                        int ordinal2 = m96Var5.ordinal();
                        l96 l96Var2 = ordinal2 != 1 ? ordinal2 != 2 ? ordinal2 != 3 ? null : l96.ON_RESUME : l96.ON_START : l96.ON_CREATE;
                        if (l96Var2 == null) {
                            e95.q(w96Var2.a, "no event up from ");
                            return;
                        } else {
                            w96Var2.a(v96Var, l96Var2);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
        }
    }
}
