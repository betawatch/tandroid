// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xi3 implements hd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl3 b;

    public /* synthetic */ xi3(rl3 rl3Var, byte b) {
        this.a = b;
        this.b = rl3Var;
    }

    @Override // hd9
    public final void c(int i, View view) {
        byte b = this.a;
        rl3 rl3Var = this.b;
        switch (b) {
            case 0:
                Object obj = rl3Var.D0.y0.G(i).H;
                if (!(obj instanceof e97)) {
                    if (obj instanceof adb) {
                        adb adbVar = (adb) obj;
                        Bundle j = wx6.j(3, TeXSymbolParser.TYPE_ATTR);
                        j.putString("hashtag", adbVar.C);
                        j.putInt("storiesCount", adbVar.J);
                        rl3Var.presentFragment(new pq6(j, null));
                        break;
                    }
                } else {
                    e97 e97Var = (e97) obj;
                    Bundle bundle = new Bundle();
                    long B0 = e97.B0(e97Var.k);
                    TLRPC.Message message = e97Var.k;
                    if (B0 >= 0) {
                        bundle.putLong("user_id", e97.B0(message));
                    } else {
                        bundle.putLong("chat_id", -e97.B0(message));
                    }
                    bundle.putInt("message_id", e97Var.f1());
                    bw1 bw1Var = new bw1(bundle);
                    rl3.C3(bw1Var, e97Var);
                    rl3Var.presentFragment(bw1Var);
                    break;
                }
                break;
            default:
                rl3Var.c0.M0(true);
                ArrayList arrayList = rl3Var.c0.f3;
                rl3Var.B2(arrayList.isEmpty() ? xk4.k3[i] : (vk4) arrayList.get(i));
                break;
        }
    }
}
