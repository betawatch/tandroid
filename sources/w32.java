// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w32 implements bv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w32(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override // bv3
    public final void a(fya fyaVar, boolean z, float f, float f2) {
        byte b = this.a;
        float f3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                z32 z32Var = (z32) obj;
                z32Var.w = null;
                if (!z) {
                    z32Var.f = f3;
                    z32Var.c();
                    break;
                } else {
                    z32Var.h = f3;
                    break;
                }
            case 1:
                cz9 cz9Var = (cz9) obj;
                dz9 dz9Var = cz9Var.P;
                if (dz9Var.l0 == fyaVar) {
                    dz9Var.l0 = null;
                    if (!z) {
                        cz9Var.k(f3);
                        break;
                    }
                }
                break;
            default:
                gkb gkbVar = (gkb) obj;
                if (!z) {
                    gkbVar.N0.setTranslationY(f3);
                    gkbVar.N0.L = false;
                    gkbVar.p2 = null;
                    gkbVar.q2 = null;
                    break;
                }
                break;
        }
    }
}
