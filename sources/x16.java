// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class x16 implements tc9, xia {
    public final Object a;

    public /* synthetic */ x16(Object obj) {
        this.a = obj;
    }

    public static x16 a(Object obj) {
        if (obj != null) {
            return new x16(obj);
        }
        ild.c("instance cannot be null");
        return null;
    }

    public final Object b() {
        if (n4e.b == null) {
            n4e.b = new p50();
        }
        synchronized (n4e.a) {
        }
        throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
    }

    @Override // uc9
    public final Object get() {
        return this.a;
    }
}
