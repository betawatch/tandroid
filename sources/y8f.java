// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class y8f {
    public mrd a(twd twdVar) {
        return (mrd) rrd.d.getAndSet(twdVar, mrd.d);
    }

    public urd b(twd twdVar) {
        return (urd) rrd.c.getAndSet(twdVar, urd.c);
    }

    public void c(urd urdVar, urd urdVar2) {
        rrd.b.lazySet(urdVar, urdVar2);
    }

    public void d(urd urdVar, Thread thread) {
        rrd.a.lazySet(urdVar, thread);
    }

    public boolean e(twd twdVar, mrd mrdVar, mrd mrdVar2) {
        return a9f.a(rrd.d, twdVar, mrdVar, mrdVar2);
    }

    public boolean f(asd asdVar, Object obj, Object obj2) {
        return a9f.a(rrd.e, asdVar, obj, obj2);
    }

    public boolean g(asd asdVar, urd urdVar, urd urdVar2) {
        return a9f.a(rrd.c, asdVar, urdVar, urdVar2);
    }
}
