// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
                ya yaVar = aj2Var.a;
                if (yaVar != null) {
                    yaVar.h3.O(true);
                    break;
                }
                break;
            default:
                ya yaVar2 = aj2Var.a;
                if (yaVar2 != null) {
                    yaVar2.h3.O(true);
                    break;
                }
                break;
        }
    }
}
