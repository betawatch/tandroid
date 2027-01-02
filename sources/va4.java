// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class va4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ db4 c;

    public /* synthetic */ va4(String str, db4 db4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = db4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        db4 db4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                ab4.h(str).b(db4Var);
                break;
            default:
                fb4 h = ab4.h(str);
                h.c();
                h.l = db4Var;
                h.d();
                break;
        }
    }
}
