// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ws1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n57 b;

    public /* synthetic */ ws1(u6a u6aVar, n57 n57Var) {
        this.a = (byte) 2;
        this.b = n57Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a9c a9cVar;
        byte b = this.a;
        n57 n57Var = this.b;
        switch (b) {
            case 0:
                n57Var.q = false;
                break;
            case 1:
                l9f.f(n57Var);
                break;
            case 2:
                if (n57Var != null && (a9cVar = n57Var.k) != null) {
                    a9cVar.reqId = 0;
                    break;
                }
                break;
            case 3:
                l60 l60Var = (l60) eve.Y4.remove(n57Var);
                if (l60Var != null) {
                    l60Var.i = null;
                    break;
                }
                break;
            default:
                jq7.f(n57Var.K1).k(jq7.C1, n57Var);
                break;
        }
    }

    public /* synthetic */ ws1(n57 n57Var, byte b) {
        this.a = b;
        this.b = n57Var;
    }
}
