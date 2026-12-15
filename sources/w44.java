// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class w44 {
    public final ArrayList a = new ArrayList();
    public final /* synthetic */ o54 b;

    public w44(o54 o54Var) {
        this.b = o54Var;
    }

    public final void a(String str, boolean z) {
        o54 o54Var = this.b;
        int i = o54Var.d1;
        String x = io4.x("gif_search_", str, "_");
        if (z && o54Var.m0.containsKey(x)) {
            return;
        }
        String str2 = str;
        ek1 ek1Var = new ek1((Object) this, (Object) str2, z, (Object) x, (byte) 5);
        ArrayList arrayList = this.a;
        if (z) {
            arrayList.add(x);
            zl7.a0(i).N(x, ek1Var);
            return;
        }
        lj7 s1 = lj7.s1(i);
        TLObject c2 = s1.c2(s1.r3);
        if (c2 instanceof TLRPC.User) {
            arrayList.add(x);
            TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
            if (str2 == null) {
                str2 = "";
            }
            tL_messages_getInlineBotResults.query = str2;
            tL_messages_getInlineBotResults.bot = s1.q1((TLRPC.User) c2);
            tL_messages_getInlineBotResults.offset = "";
            tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getInlineBotResults, ek1Var, 2);
        }
    }
}
