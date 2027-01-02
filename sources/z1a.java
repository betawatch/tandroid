// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class z1a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e2a b;

    public /* synthetic */ z1a(e2a e2aVar, byte b) {
        this.a = b;
        this.b = e2aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e2a e2aVar = this.b;
        switch (b) {
            case 0:
                e2aVar.Z0(true);
                break;
            case 1:
                e2aVar.e1(true, false);
                break;
            case 2:
                e2aVar.U0();
                break;
            case 3:
                e2aVar.e1(true, false);
                break;
            case 4:
                e2aVar.e1(true, false);
                break;
            case 5:
                e2aVar.e1(true, false);
                break;
            case 6:
                e2aVar.Y1.clear();
                e2aVar.Z1.clear();
                e2aVar.dismiss();
                break;
            default:
                e2aVar.dismiss();
                break;
        }
    }
}
