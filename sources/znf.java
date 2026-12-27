// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class znf implements mj1 {
    public final s8f a;

    public znf(s8f s8fVar) {
        this.a = s8fVar;
    }

    @Override // mj1
    public final void a(mqf mqfVar) {
        g4h.i(mqfVar, "channel must not be null");
    }

    @Override // mj1
    public final void b(mqf mqfVar) {
        g4h.i(mqfVar, "channel must not be null");
    }

    @Override // mj1
    public final void c(mqf mqfVar) {
        g4h.i(mqfVar, "channel must not be null");
    }

    @Override // mj1
    public final void d(mqf mqfVar) {
        g4h.i(mqfVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && znf.class == obj.getClass() && this.a == ((znf) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
