// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class xqa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;
    public final /* synthetic */ a61[] c;
    public final /* synthetic */ dsd d;
    public final /* synthetic */ String e;

    public /* synthetic */ xqa(p pVar, a61[] a61VarArr, dsd dsdVar, String str, byte b) {
        this.a = b;
        this.b = pVar;
        this.c = a61VarArr;
        this.d = dsdVar;
        this.e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.e;
        dsd dsdVar = this.d;
        a61[] a61VarArr = this.c;
        p pVar = this.b;
        switch (b) {
            case 0:
                pVar.a(a61VarArr[0], md6.a0(null, null, 2131749239, vj0.h().e(dsdVar.floor_price, dsdVar.currency), str));
                break;
            default:
                pVar.a(a61VarArr[0], md6.a0(null, null, 2131749247, vj0.h().e(dsdVar.average_price, dsdVar.currency), str));
                break;
        }
    }
}
