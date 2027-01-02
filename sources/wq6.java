// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class wq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut6 b;
    public final /* synthetic */ dsb c;

    public /* synthetic */ wq6(ut6 ut6Var, dsb dsbVar, byte b) {
        this.a = b;
        this.b = ut6Var;
        this.c = dsbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dsb dsbVar = this.c;
        ut6 ut6Var = this.b;
        switch (b) {
            case 0:
                try {
                    ut6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + dsbVar.id + "' AND type = 2").stepThis().dispose();
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                }
            default:
                try {
                    ut6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + dsbVar.id + "' AND type = 2").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    return;
                }
        }
    }
}
