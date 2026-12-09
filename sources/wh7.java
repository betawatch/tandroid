// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class wh7 extends k81 {
    public final /* synthetic */ xi7 e;

    public wh7(xi7 xi7Var) {
        this.e = xi7Var;
    }

    @Override // k81
    public final boolean b(Object obj) {
        return true;
    }

    @Override // k81
    public final void e(int i, Object obj, zkc zkcVar) {
        this.e.getMessagesStorage().a.b(new sh7(i, (f) zkcVar, (byte) 1));
    }

    @Override // k81
    public final void f(int i, Object obj, long j, j81 j81Var) {
        TLRPC.TL_messages_getAvailableEffects tL_messages_getAvailableEffects = new TLRPC.TL_messages_getAvailableEffects();
        tL_messages_getAvailableEffects.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_messages_getAvailableEffects, new th7(j81Var, (byte) 1));
    }

    @Override // k81
    public final void g(int i, Object obj, Object obj2) {
        ml7.a0(i).a.b(new v23(i, obj2, (byte) 28));
    }

    @Override // k81
    public final void h(int i, long j) {
        this.e.a4.edit().putLong("effects_last_" + i, j).apply();
    }
}
