// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class w41 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x41 b;

    public /* synthetic */ w41(x41 x41Var, byte b) {
        this.a = b;
        this.b = x41Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x41 x41Var = this.b;
        switch (b) {
            case 0:
                x41Var.b();
                break;
            case 1:
                kwd kwdVar = new kwd();
                int i = x41Var.a;
                kwdVar.peer = rd7.w1(i).n1(x41Var.s);
                ConnectionsManager.getInstance(i).sendRequest(kwdVar, null);
                rd7.w1(i).c4.edit().remove("dialog_botid" + x41Var.s).remove("dialog_boturl" + x41Var.s).remove("dialog_botflags" + x41Var.s).apply();
                jq7.f(i).k(82, Long.valueOf(x41Var.s));
                y41.a(i).f = false;
                break;
            default:
                i4h.u(x41Var.getContext(), x41Var.y);
                break;
        }
    }
}
