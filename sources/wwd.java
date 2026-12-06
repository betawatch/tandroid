// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class wwd extends jef {
    @Override // jef
    public final qwd a(w1e w1eVar) {
        qwd qwdVar;
        qwd qwdVar2 = qwd.d;
        synchronized (w1eVar) {
            qwdVar = w1eVar.b;
            if (qwdVar != qwdVar2) {
                w1eVar.b = qwdVar2;
            }
        }
        return qwdVar;
    }

    @Override // jef
    public final ywd b(w1e w1eVar) {
        ywd ywdVar;
        ywd ywdVar2 = ywd.c;
        synchronized (w1eVar) {
            ywdVar = w1eVar.c;
            if (ywdVar != ywdVar2) {
                w1eVar.c = ywdVar2;
            }
        }
        return ywdVar;
    }

    @Override // jef
    public final void c(ywd ywdVar, ywd ywdVar2) {
        ywdVar.b = ywdVar2;
    }

    @Override // jef
    public final void d(ywd ywdVar, Thread thread) {
        ywdVar.a = thread;
    }

    @Override // jef
    public final boolean e(w1e w1eVar, qwd qwdVar, qwd qwdVar2) {
        synchronized (w1eVar) {
            if (w1eVar.b != qwdVar) {
                return false;
            }
            w1eVar.b = qwdVar2;
            return true;
        }
    }

    @Override // jef
    public final boolean f(exd exdVar, Object obj, Object obj2) {
        synchronized (exdVar) {
            if (exdVar.a != obj) {
                return false;
            }
            exdVar.a = obj2;
            return true;
        }
    }

    @Override // jef
    public final boolean g(exd exdVar, ywd ywdVar, ywd ywdVar2) {
        synchronized (exdVar) {
            if (exdVar.c != ywdVar) {
                return false;
            }
            exdVar.c = ywdVar2;
            return true;
        }
    }
}
