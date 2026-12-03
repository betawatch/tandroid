// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yi3 implements ac9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sl3 b;

    public /* synthetic */ yi3(sl3 sl3Var, byte b) {
        this.a = b;
        this.b = sl3Var;
    }

    @Override // ac9
    public final void c(int i, View view) {
        byte b = this.a;
        sl3 sl3Var = this.b;
        switch (b) {
            case 0:
                Object obj = sl3Var.D0.y0.G(i).H;
                if (!(obj instanceof u87)) {
                    if (obj instanceof lbb) {
                        lbb lbbVar = (lbb) obj;
                        Bundle j = x07.j(3, TeXSymbolParser.TYPE_ATTR);
                        j.putString("hashtag", lbbVar.C);
                        j.putInt("storiesCount", lbbVar.J);
                        sl3Var.presentFragment(new eq6(j, null));
                        break;
                    }
                } else {
                    u87 u87Var = (u87) obj;
                    Bundle bundle = new Bundle();
                    long B0 = u87.B0(u87Var.k);
                    TLRPC.Message message = u87Var.k;
                    if (B0 >= 0) {
                        bundle.putLong("user_id", u87.B0(message));
                    } else {
                        bundle.putLong("chat_id", -u87.B0(message));
                    }
                    bundle.putInt("message_id", u87Var.f1());
                    cw1 cw1Var = new cw1(bundle);
                    sl3.C3(cw1Var, u87Var);
                    sl3Var.presentFragment(cw1Var);
                    break;
                }
                break;
            default:
                sl3Var.c0.M0(true);
                ArrayList arrayList = sl3Var.c0.f3;
                sl3Var.B2(arrayList.isEmpty() ? mk4.k3[i] : (kk4) arrayList.get(i));
                break;
        }
    }
}
