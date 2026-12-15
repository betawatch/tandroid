// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class ygf {
    public ezd a(k4e k4eVar) {
        return (ezd) jzd.d.getAndSet(k4eVar, ezd.d);
    }

    public mzd b(k4e k4eVar) {
        return (mzd) jzd.c.getAndSet(k4eVar, mzd.c);
    }

    public void c(mzd mzdVar, mzd mzdVar2) {
        jzd.b.lazySet(mzdVar, mzdVar2);
    }

    public void d(mzd mzdVar, Thread thread) {
        jzd.a.lazySet(mzdVar, thread);
    }

    public boolean e(k4e k4eVar, ezd ezdVar, ezd ezdVar2) {
        return zgf.a(jzd.d, k4eVar, ezdVar, ezdVar2);
    }

    public boolean f(szd szdVar, Object obj, Object obj2) {
        return zgf.a(jzd.e, szdVar, obj, obj2);
    }

    public boolean g(szd szdVar, mzd mzdVar, mzd mzdVar2) {
        return zgf.a(jzd.c, szdVar, mzdVar, mzdVar2);
    }
}
