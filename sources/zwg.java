// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zwg extends xji {
    @Override // xji
    public final twg a(y1h y1hVar) {
        twg twgVar;
        twg twgVar2 = twg.d;
        synchronized (y1hVar) {
            twgVar = y1hVar.b;
            if (twgVar != twgVar2) {
                y1hVar.b = twgVar2;
            }
        }
        return twgVar;
    }

    @Override // xji
    public final bxg b(y1h y1hVar) {
        bxg bxgVar;
        bxg bxgVar2 = bxg.c;
        synchronized (y1hVar) {
            bxgVar = y1hVar.c;
            if (bxgVar != bxgVar2) {
                y1hVar.c = bxgVar2;
            }
        }
        return bxgVar;
    }

    @Override // xji
    public final void c(bxg bxgVar, bxg bxgVar2) {
        bxgVar.b = bxgVar2;
    }

    @Override // xji
    public final void d(bxg bxgVar, Thread thread) {
        bxgVar.a = thread;
    }

    @Override // xji
    public final boolean e(y1h y1hVar, twg twgVar, twg twgVar2) {
        synchronized (y1hVar) {
            if (y1hVar.b != twgVar) {
                return false;
            }
            y1hVar.b = twgVar2;
            return true;
        }
    }

    @Override // xji
    public final boolean f(hxg hxgVar, Object obj, Object obj2) {
        synchronized (hxgVar) {
            if (hxgVar.a != obj) {
                return false;
            }
            hxgVar.a = obj2;
            return true;
        }
    }

    @Override // xji
    public final boolean g(hxg hxgVar, bxg bxgVar, bxg bxgVar2) {
        synchronized (hxgVar) {
            if (hxgVar.c != bxgVar) {
                return false;
            }
            hxgVar.c = bxgVar2;
            return true;
        }
    }
}
