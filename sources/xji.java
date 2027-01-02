// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class xji {
    public twg a(y1h y1hVar) {
        return (twg) ywg.d.getAndSet(y1hVar, twg.d);
    }

    public bxg b(y1h y1hVar) {
        return (bxg) ywg.c.getAndSet(y1hVar, bxg.c);
    }

    public void c(bxg bxgVar, bxg bxgVar2) {
        ywg.b.lazySet(bxgVar, bxgVar2);
    }

    public void d(bxg bxgVar, Thread thread) {
        ywg.a.lazySet(bxgVar, thread);
    }

    public boolean e(y1h y1hVar, twg twgVar, twg twgVar2) {
        return yji.a(ywg.d, y1hVar, twgVar, twgVar2);
    }

    public boolean f(hxg hxgVar, Object obj, Object obj2) {
        return yji.a(ywg.e, hxgVar, obj, obj2);
    }

    public boolean g(hxg hxgVar, bxg bxgVar, bxg bxgVar2) {
        return yji.a(ywg.c, hxgVar, bxgVar, bxgVar2);
    }
}
