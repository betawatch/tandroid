// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class yd7 extends b81 {
    public final /* synthetic */ ye7 e;

    public yd7(ye7 ye7Var) {
        this.e = ye7Var;
    }

    @Override // b81
    public final boolean b(Object obj) {
        return true;
    }

    @Override // b81
    public final void e(int i, Object obj, kfc kfcVar) {
        this.e.getMessagesStorage().a.c(new ud7(i, (f) kfcVar, (byte) 1));
    }

    @Override // b81
    public final void f(int i, Object obj, long j, a81 a81Var) {
        TLRPC.TL_messages_getAvailableEffects tL_messages_getAvailableEffects = new TLRPC.TL_messages_getAvailableEffects();
        tL_messages_getAvailableEffects.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_messages_getAvailableEffects, new vd7(a81Var, (byte) 1));
    }

    @Override // b81
    public final void g(int i, Object obj, Object obj2) {
        nh7.a0(i).a.c(new om3(i, obj2, (byte) 26));
    }

    @Override // b81
    public final void h(int i, long j) {
        this.e.Y3.edit().putLong("effects_last_" + i, j).apply();
    }
}
