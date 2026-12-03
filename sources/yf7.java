// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class yf7 extends z71 {
    public final /* synthetic */ yg7 e;

    public yf7(yg7 yg7Var) {
        this.e = yg7Var;
    }

    @Override // z71
    public final boolean b(Object obj) {
        return true;
    }

    @Override // z71
    public final void e(int i, Object obj, iic iicVar) {
        this.e.getMessagesStorage().a.c(new uf7(i, (f) iicVar, (byte) 1));
    }

    @Override // z71
    public final void f(int i, Object obj, long j, y71 y71Var) {
        TLRPC.TL_messages_getAvailableEffects tL_messages_getAvailableEffects = new TLRPC.TL_messages_getAvailableEffects();
        tL_messages_getAvailableEffects.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_messages_getAvailableEffects, new vf7(y71Var, (byte) 1));
    }

    @Override // z71
    public final void g(int i, Object obj, Object obj2) {
        oj7.a0(i).a.c(new en3(i, obj2, (byte) 27));
    }

    @Override // z71
    public final void h(int i, long j) {
        this.e.Y3.edit().putLong("effects_last_" + i, j).apply();
    }
}
