// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vi2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wi2 b;

    public /* synthetic */ vi2(wi2 wi2Var, byte b) {
        this.a = b;
        this.b = wi2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wi2 wi2Var = this.b;
        switch (b) {
            case 0:
                xa xaVar = wi2Var.a;
                if (xaVar != null) {
                    xaVar.j3.O(true);
                    break;
                }
                break;
            default:
                xa xaVar2 = wi2Var.a;
                if (xaVar2 != null) {
                    xaVar2.j3.O(true);
                    break;
                }
                break;
        }
    }
}
