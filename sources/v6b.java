// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class v6b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e7b b;

    public /* synthetic */ v6b(e7b e7bVar, byte b) {
        this.a = b;
        this.b = e7bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e7b e7bVar = this.b;
        switch (b) {
            case 0:
                e7bVar.b0 = false;
                break;
            case 1:
                j7b j7bVar = e7bVar.d0;
                w31.h(j7bVar.c);
                super/*ny0*/.dismiss();
                break;
            case 2:
                e7bVar.w.setLoading(false);
                j7b j7bVar2 = e7bVar.d0;
                j7bVar2.B0();
                j7bVar2.k1.E(0);
                break;
            case 3:
                j7b j7bVar3 = e7bVar.d0;
                j7bVar3.F1 = 6;
                j7bVar3.k1.E(1);
                break;
            case 4:
                e7bVar.n.g(2);
                e7bVar.f.forceLayout();
                e7bVar.k();
                break;
            default:
                int i = e7bVar.a;
                j7b j7bVar4 = e7bVar.d0;
                if (i != 0) {
                    j7bVar4.onBackPressed();
                    break;
                } else {
                    j7bVar4.dismiss();
                    break;
                }
        }
    }
}
