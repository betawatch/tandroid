// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class v9 implements v19, z5a {
    public final Object a;

    public /* synthetic */ v9(Object obj) {
        this.a = obj;
    }

    public static v9 a(Object obj) {
        if (obj != null) {
            return new v9(obj);
        }
        scg.i("instance cannot be null");
        return null;
    }

    public final Object b() {
        if (fsg.b == null) {
            fsg.b = new t50();
        }
        synchronized (fsg.a) {
        }
        throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
    }

    @Override // w19
    public final Object get() {
        return this.a;
    }
}
