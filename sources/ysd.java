// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ysd extends gaf {
    @Override // gaf
    public final ssd a(zxd zxdVar) {
        ssd ssdVar;
        ssd ssdVar2 = ssd.d;
        synchronized (zxdVar) {
            ssdVar = zxdVar.b;
            if (ssdVar != ssdVar2) {
                zxdVar.b = ssdVar2;
            }
        }
        return ssdVar;
    }

    @Override // gaf
    public final atd b(zxd zxdVar) {
        atd atdVar;
        atd atdVar2 = atd.c;
        synchronized (zxdVar) {
            atdVar = zxdVar.c;
            if (atdVar != atdVar2) {
                zxdVar.c = atdVar2;
            }
        }
        return atdVar;
    }

    @Override // gaf
    public final void c(atd atdVar, atd atdVar2) {
        atdVar.b = atdVar2;
    }

    @Override // gaf
    public final void d(atd atdVar, Thread thread) {
        atdVar.a = thread;
    }

    @Override // gaf
    public final boolean e(zxd zxdVar, ssd ssdVar, ssd ssdVar2) {
        synchronized (zxdVar) {
            if (zxdVar.b != ssdVar) {
                return false;
            }
            zxdVar.b = ssdVar2;
            return true;
        }
    }

    @Override // gaf
    public final boolean f(gtd gtdVar, Object obj, Object obj2) {
        synchronized (gtdVar) {
            if (gtdVar.a != obj) {
                return false;
            }
            gtdVar.a = obj2;
            return true;
        }
    }

    @Override // gaf
    public final boolean g(gtd gtdVar, atd atdVar, atd atdVar2) {
        synchronized (gtdVar) {
            if (gtdVar.c != atdVar) {
                return false;
            }
            gtdVar.c = atdVar2;
            return true;
        }
    }
}
