// default package

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wm1 implements v49, te {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;
    public final /* synthetic */ n57 c;

    public /* synthetic */ wm1(ku1 ku1Var, n57 n57Var, byte b) {
        this.a = b;
        this.b = ku1Var;
        this.c = n57Var;
    }

    @Override // v49
    public final void g(long j, lfc lfcVar) {
        byte b = this.a;
        n57 n57Var = this.c;
        ku1 ku1Var = this.b;
        switch (b) {
            case 0:
                ku1Var.getClass();
                Bundle bundle = new Bundle();
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (lfcVar != null && lfcVar.reaction != null) {
                    bundle.putInt("report_reaction_message_id", n57Var.j1());
                    bundle.putLong("report_reaction_from_dialog_id", ku1Var.q6);
                }
                ku1Var.presentFragment(new ProfileActivity(bundle, null));
                ku1Var.T5(true);
                break;
            default:
                Bundle bundle2 = new Bundle();
                if (j > 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                if (lfcVar != null && lfcVar.reaction != null) {
                    bundle2.putInt("report_reaction_message_id", n57Var.j1());
                    bundle2.putLong("report_reaction_from_dialog_id", ku1Var.q6);
                }
                ku1Var.presentFragment(new ProfileActivity(bundle2, null));
                ku1Var.T5(true);
                break;
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        ku1 ku1Var = this.b;
        bf[] bfVarArr = {new bf(3, ku1Var.Na, ku1Var.getParentActivity())};
        d9e d9eVar = new d9e();
        n57 n57Var = this.c;
        bfc bfcVar = (bfc) n57Var.k.media;
        r1c r1cVar = new r1c();
        poc pocVar = new poc();
        r1cVar.poll = pocVar;
        aoc aocVar = bfcVar.poll;
        pocVar.id = aocVar.id;
        pocVar.question = aocVar.question;
        pocVar.answers = aocVar.answers;
        pocVar.closed = true;
        d9eVar.media = r1cVar;
        d9eVar.peer = ku1Var.getMessagesController().n1(ku1Var.q6);
        d9eVar.id = n57Var.j1();
        pm.i3(new hn1(ku1Var, bfVarArr, ku1Var.getConnectionsManager().sendRequest(d9eVar, new to0((Object) ku1Var, (Object) bfVarArr, (Object) d9eVar, (byte) 16)), (byte) 2), 500L);
    }
}
