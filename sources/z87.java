// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class z87 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd7 b;
    public final /* synthetic */ w8d c;

    public /* synthetic */ z87(rd7 rd7Var, w8d w8dVar, byte b) {
        this.a = b;
        this.b = rd7Var;
        this.c = w8dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w8d w8dVar = this.c;
        rd7 rd7Var = this.b;
        switch (b) {
            case 0:
                rd7Var.i3(w8dVar, rd7Var.p1, true, null);
                break;
            case 1:
                rd7Var.m1.remove(Long.valueOf(w8dVar.id));
                break;
            default:
                rd7Var.getContactsController().a(w8dVar);
                break;
        }
    }
}
