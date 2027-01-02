// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vd9 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ yd9 b;
    public final /* synthetic */ kxc c;
    public final /* synthetic */ xjf[] d;

    public /* synthetic */ vd9(yd9 yd9Var, kxc kxcVar, xjf[] xjfVarArr) {
        this.b = yd9Var;
        this.c = kxcVar;
        this.d = xjfVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xjf[] xjfVarArr = this.d;
        kxc kxcVar = this.c;
        yd9 yd9Var = this.b;
        switch (b) {
            case 0:
                uo1 uo1Var = yd9Var.d2;
                if (uo1Var != null) {
                    xjfVarArr[0] = (xjf) uo1Var.a(kxcVar);
                }
                yd9Var.dismiss();
                break;
            default:
                yd9Var.S1.d.t(kxcVar);
                xjf xjfVar = xjfVarArr[0];
                if (xjfVar != null) {
                    xjfVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ vd9(yd9 yd9Var, xjf[] xjfVarArr, kxc kxcVar) {
        this.b = yd9Var;
        this.d = xjfVarArr;
        this.c = kxcVar;
    }
}
