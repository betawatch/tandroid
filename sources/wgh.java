// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class wgh {
    public slh a(ylh ylhVar) {
        slh slhVar;
        slh slhVar2 = slh.d;
        synchronized (ylhVar) {
            slhVar = ylhVar.b;
            if (slhVar != slhVar2) {
                ylhVar.b = slhVar2;
            }
        }
        return slhVar;
    }

    public wlh b(ylh ylhVar) {
        wlh wlhVar;
        wlh wlhVar2 = wlh.c;
        synchronized (ylhVar) {
            wlhVar = ylhVar.c;
            if (wlhVar != wlhVar2) {
                ylhVar.c = wlhVar2;
            }
        }
        return wlhVar;
    }

    public void c(wlh wlhVar, wlh wlhVar2) {
        wlhVar.b = wlhVar2;
    }

    public void d(wlh wlhVar, Thread thread) {
        wlhVar.a = thread;
    }

    public boolean e(ylh ylhVar, slh slhVar, slh slhVar2) {
        synchronized (ylhVar) {
            if (ylhVar.b != slhVar) {
                return false;
            }
            ylhVar.b = slhVar2;
            return true;
        }
    }

    public boolean f(ylh ylhVar, Object obj, Object obj2) {
        synchronized (ylhVar) {
            if (ylhVar.a != obj) {
                return false;
            }
            ylhVar.a = obj2;
            return true;
        }
    }

    public boolean g(ylh ylhVar, wlh wlhVar, wlh wlhVar2) {
        synchronized (ylhVar) {
            if (ylhVar.c != wlhVar) {
                return false;
            }
            ylhVar.c = wlhVar2;
            return true;
        }
    }
}
