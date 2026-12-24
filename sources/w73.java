// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class w73 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x73 b;
    public final /* synthetic */ v53 c;

    public /* synthetic */ w73(x73 x73Var, v53 v53Var, byte b) {
        this.a = b;
        this.b = x73Var;
        this.c = v53Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v53 v53Var = this.c;
        x73 x73Var = this.b;
        switch (b) {
            case 0:
                i73 i73Var = x73Var.f;
                if (i73Var != null) {
                    i73Var.b(v53Var);
                    return;
                } else {
                    q46.e("callback");
                    throw null;
                }
            case 1:
                i73 i73Var2 = x73Var.f;
                if (i73Var2 != null) {
                    i73Var2.b(v53Var);
                    return;
                } else {
                    q46.e("callback");
                    throw null;
                }
            default:
                i73 i73Var3 = x73Var.f;
                if (i73Var3 != null) {
                    i73Var3.b(v53Var);
                    return;
                } else {
                    q46.e("callback");
                    throw null;
                }
        }
    }
}
