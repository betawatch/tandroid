// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class zf7 extends z71 {
    public final /* synthetic */ zg7 e;

    public zf7(zg7 zg7Var) {
        this.e = zg7Var;
    }

    @Override // z71
    public final boolean b(Object obj) {
        return true;
    }

    @Override // z71
    public final void e(int i, Object obj, jic jicVar) {
        this.e.getMessagesStorage().a.c(new vf7(i, (f) jicVar, (byte) 1));
    }

    @Override // z71
    public final void f(int i, Object obj, long j, y71 y71Var) {
        TLRPC.TL_messages_getAvailableEffects tL_messages_getAvailableEffects = new TLRPC.TL_messages_getAvailableEffects();
        tL_messages_getAvailableEffects.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_messages_getAvailableEffects, new wf7(y71Var, (byte) 1));
    }

    @Override // z71
    public final void g(int i, Object obj, Object obj2) {
        pj7.a0(i).a.c(new en3(i, obj2, (byte) 27));
    }

    @Override // z71
    public final void h(int i, long j) {
        this.e.Y3.edit().putLong("effects_last_" + i, j).apply();
    }
}
