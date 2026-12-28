// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ylg extends i4i {
    @Override // i4i
    public final slg a(wqg wqgVar) {
        slg slgVar;
        slg slgVar2 = slg.d;
        synchronized (wqgVar) {
            slgVar = wqgVar.b;
            if (slgVar != slgVar2) {
                wqgVar.b = slgVar2;
            }
        }
        return slgVar;
    }

    @Override // i4i
    public final amg b(wqg wqgVar) {
        amg amgVar;
        amg amgVar2 = amg.c;
        synchronized (wqgVar) {
            amgVar = wqgVar.c;
            if (amgVar != amgVar2) {
                wqgVar.c = amgVar2;
            }
        }
        return amgVar;
    }

    @Override // i4i
    public final void c(amg amgVar, amg amgVar2) {
        amgVar.b = amgVar2;
    }

    @Override // i4i
    public final void d(amg amgVar, Thread thread) {
        amgVar.a = thread;
    }

    @Override // i4i
    public final boolean e(wqg wqgVar, slg slgVar, slg slgVar2) {
        synchronized (wqgVar) {
            if (wqgVar.b != slgVar) {
                return false;
            }
            wqgVar.b = slgVar2;
            return true;
        }
    }

    @Override // i4i
    public final boolean f(gmg gmgVar, Object obj, Object obj2) {
        synchronized (gmgVar) {
            if (gmgVar.a != obj) {
                return false;
            }
            gmgVar.a = obj2;
            return true;
        }
    }

    @Override // i4i
    public final boolean g(gmg gmgVar, amg amgVar, amg amgVar2) {
        synchronized (gmgVar) {
            if (gmgVar.c != amgVar) {
                return false;
            }
            gmgVar.c = amgVar2;
            return true;
        }
    }
}
