// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zi2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aj2 b;

    public /* synthetic */ zi2(aj2 aj2Var, byte b) {
        this.a = b;
        this.b = aj2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        aj2 aj2Var = this.b;
        switch (b) {
            case 0:
                za zaVar = aj2Var.a;
                if (zaVar != null) {
                    zaVar.h3.O(true);
                    break;
                }
                break;
            default:
                za zaVar2 = aj2Var.a;
                if (zaVar2 != null) {
                    zaVar2.h3.O(true);
                    break;
                }
                break;
        }
    }
}
