// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class zec implements iz2, jz2 {
    public static final zec a = new zec();

    @Override // kz2
    public final Object fold(Object obj, bv4 bv4Var) {
        return bv4Var.invoke(obj, this);
    }

    @Override // kz2
    public final iz2 get(jz2 jz2Var) {
        return jke.a(this, jz2Var);
    }

    @Override // kz2
    public final kz2 minusKey(jz2 jz2Var) {
        return jke.b(this, jz2Var);
    }

    @Override // kz2
    public final kz2 plus(kz2 kz2Var) {
        return jke.c(this, kz2Var);
    }

    @Override // iz2
    public final jz2 getKey() {
        return this;
    }
}
