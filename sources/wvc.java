// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class wvc implements i23 {
    public final wvc a;
    public final td3 b;

    public wvc(wvc wvcVar, td3 td3Var) {
        this.a = wvcVar;
        this.b = td3Var;
    }

    public final void a(td3 td3Var) {
        if (this.b == td3Var) {
            w5c.h("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
            return;
        }
        wvc wvcVar = this.a;
        if (wvcVar != null) {
            wvcVar.a(td3Var);
        }
    }

    @Override // k23
    public final Object fold(Object obj, q15 q15Var) {
        return q15Var.invoke(obj, this);
    }

    @Override // k23
    public final i23 get(j23 j23Var) {
        return t2f.a(this, j23Var);
    }

    @Override // i23
    public final j23 getKey() {
        return vrf.e;
    }

    @Override // k23
    public final k23 minusKey(j23 j23Var) {
        return t2f.b(this, j23Var);
    }

    @Override // k23
    public final k23 plus(k23 k23Var) {
        return t2f.c(this, k23Var);
    }
}
