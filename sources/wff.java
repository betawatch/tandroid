// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wff implements sw2, tw2 {
    public static final wff a = new wff();

    @Override // uw2
    public final Object fold(Object obj, bt4 bt4Var) {
        return bt4Var.invoke(obj, this);
    }

    @Override // uw2
    public final sw2 get(tw2 tw2Var) {
        return lqh.a(this, tw2Var);
    }

    @Override // uw2
    public final uw2 minusKey(tw2 tw2Var) {
        return lqh.b(this, tw2Var);
    }

    @Override // uw2
    public final uw2 plus(uw2 uw2Var) {
        return lqh.c(this, uw2Var);
    }

    @Override // sw2
    public final tw2 getKey() {
        return this;
    }
}
