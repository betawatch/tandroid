// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ypd implements zh1 {
    public final pmd a;

    public ypd(pmd pmdVar) {
        this.a = pmdVar;
    }

    @Override // zh1
    public final void a(lsd lsdVar) {
        o5f.i(lsdVar, "channel must not be null");
    }

    @Override // zh1
    public final void b(lsd lsdVar) {
        o5f.i(lsdVar, "channel must not be null");
    }

    @Override // zh1
    public final void c(lsd lsdVar) {
        o5f.i(lsdVar, "channel must not be null");
    }

    @Override // zh1
    public final void d(lsd lsdVar) {
        o5f.i(lsdVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && ypd.class == obj.getClass() && this.a == ((ypd) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
