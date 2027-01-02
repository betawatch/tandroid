// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class y3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z3b b;
    public final /* synthetic */ nmc c;

    public /* synthetic */ y3b(z3b z3bVar, nmc nmcVar, byte b) {
        this.a = b;
        this.b = z3bVar;
        this.c = nmcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nmc nmcVar = this.c;
        z3b z3bVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < nmcVar.stories.size(); i++) {
                    z3bVar.l(pth.n(nmcVar.peer), nmcVar.stories.get(i));
                }
                break;
            default:
                z3bVar.g(pth.n(nmcVar.peer), nmcVar);
                break;
        }
    }
}
