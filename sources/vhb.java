// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vhb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fib b;

    public /* synthetic */ vhb(fib fibVar, byte b) {
        this.a = b;
        this.b = fibVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fib fibVar = this.b;
        switch (b) {
            case 0:
                fibVar.V = false;
                break;
            case 1:
                kib kibVar = fibVar.a0;
                e41.h(kibVar.c);
                super/*vy0*/.dismiss();
                break;
            case 2:
                fibVar.w.setLoading(false);
                kib kibVar2 = fibVar.a0;
                kibVar2.A0();
                kibVar2.h1.E(0);
                break;
            case 3:
                kib kibVar3 = fibVar.a0;
                kibVar3.C1 = 6;
                kibVar3.h1.E(1);
                break;
            case 4:
                fibVar.n.g(2);
                fibVar.f.forceLayout();
                fibVar.k();
                break;
            default:
                int i = fibVar.a;
                kib kibVar4 = fibVar.a0;
                if (i != 0) {
                    kibVar4.onBackPressed();
                    break;
                } else {
                    kibVar4.dismiss();
                    break;
                }
        }
    }
}
