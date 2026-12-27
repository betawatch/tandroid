// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zk5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ al5 b;

    public /* synthetic */ zk5(al5 al5Var, byte b) {
        this.a = b;
        this.b = al5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        al5 al5Var = this.b;
        switch (b) {
            case 0:
                wb wbVar = al5Var.b;
                if (wbVar != null) {
                    wbVar.setVisibility(0);
                }
                an.i3(new zk5(al5Var, (byte) 2), 16L);
                break;
            case 1:
                wb wbVar2 = al5Var.b;
                if (wbVar2 != null) {
                    wbVar2.setVisibility(4);
                    break;
                }
                break;
            default:
                al5Var.b();
                break;
        }
    }
}
