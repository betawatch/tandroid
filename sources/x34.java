// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class x34 implements View.OnClickListener {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ oo6 b;
    public final /* synthetic */ h6 c;

    public x34(h6 h6Var, boolean[] zArr, oo6 oo6Var) {
        this.c = h6Var;
        this.a = zArr;
        this.b = oo6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        a44 a44Var = (a44) this.c.b;
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        de[] deVarArr = {new de(3, null, a44Var.G.getContext())};
        TLRPC.TL_messages_getEmojiURL tL_messages_getEmojiURL = new TLRPC.TL_messages_getEmojiURL();
        a54 a54Var = a44Var.G;
        String str = a44Var.x;
        if (str == null) {
            str = a54Var.X0[0];
        }
        tL_messages_getEmojiURL.lang_code = str;
        bm.g3(new cl7((Object) this, (Object) deVarArr, ConnectionsManager.getInstance(a54Var.d1).sendRequest(tL_messages_getEmojiURL, new no0((Object) this, (Object) deVarArr, (Object) this.b, (byte) 23)), (byte) 24), 1000L);
    }
}
