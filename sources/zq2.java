// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zq2 implements tk7, qk7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ nu7 d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zq2(ce ceVar, e eVar, int i, long j, boolean z) {
        this.d = ceVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override // qk7
    public final void f(boolean z) {
        am3 am3Var = (am3) this.d;
        TLRPC.Chat chat = (TLRPC.Chat) this.e;
        am3Var.a4(this.a, this.b, chat, this.c, z);
    }

    @Override // tk7
    public final void run(long j) {
        ce ceVar = (ce) this.d;
        e eVar = (e) this.e;
        ceVar.dismiss();
        if (j == 0) {
            return;
        }
        li7.s1(this.a).Z2(-j, this.b, false, this.c, new sz((Object) eVar, j, (byte) 1));
    }

    public /* synthetic */ zq2(am3 am3Var, int i, TLRPC.Chat chat, long j, boolean z) {
        this.d = am3Var;
        this.a = i;
        this.e = chat;
        this.b = j;
        this.c = z;
    }
}
