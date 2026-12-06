// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class vq2 implements ak7, xj7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ut7 d;
    public final /* synthetic */ Object e;

    public /* synthetic */ vq2(wd wdVar, e eVar, int i, long j, boolean z) {
        this.d = wdVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override // xj7
    public final void i(boolean z) {
        xl3 xl3Var = (xl3) this.d;
        TLRPC.Chat chat = (TLRPC.Chat) this.e;
        xl3Var.Z3(this.a, this.b, chat, this.c, z);
    }

    @Override // ak7
    public final void run(long j) {
        wd wdVar = (wd) this.d;
        e eVar = (e) this.e;
        wdVar.dismiss();
        if (j == 0) {
            return;
        }
        qh7.s1(this.a).Z2(-j, this.b, false, this.c, new oz((Object) eVar, j, (byte) 1));
    }

    public /* synthetic */ vq2(xl3 xl3Var, int i, TLRPC.Chat chat, long j, boolean z) {
        this.d = xl3Var;
        this.a = i;
        this.e = chat;
        this.b = j;
        this.c = z;
    }
}
