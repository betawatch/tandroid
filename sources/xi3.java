// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xi3 implements zb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl3 b;

    public /* synthetic */ xi3(rl3 rl3Var, byte b) {
        this.a = b;
        this.b = rl3Var;
    }

    @Override // zb9
    public final void c(int i, View view) {
        byte b = this.a;
        rl3 rl3Var = this.b;
        switch (b) {
            case 0:
                Object obj = rl3Var.D0.y0.G(i).H;
                if (!(obj instanceof s87)) {
                    if (obj instanceof kbb) {
                        kbb kbbVar = (kbb) obj;
                        Bundle j = my6.j(3, TeXSymbolParser.TYPE_ATTR);
                        j.putString("hashtag", kbbVar.C);
                        j.putInt("storiesCount", kbbVar.J);
                        rl3Var.presentFragment(new cq6(j, null));
                        break;
                    }
                } else {
                    s87 s87Var = (s87) obj;
                    Bundle bundle = new Bundle();
                    long B0 = s87.B0(s87Var.k);
                    TLRPC.Message message = s87Var.k;
                    if (B0 >= 0) {
                        bundle.putLong("user_id", s87.B0(message));
                    } else {
                        bundle.putLong("chat_id", -s87.B0(message));
                    }
                    bundle.putInt("message_id", s87Var.e1());
                    bw1 bw1Var = new bw1(bundle);
                    rl3.C3(bw1Var, s87Var);
                    rl3Var.presentFragment(bw1Var);
                    break;
                }
                break;
            default:
                rl3Var.c0.M0(true);
                ArrayList arrayList = rl3Var.c0.f3;
                rl3Var.B2(arrayList.isEmpty() ? lk4.k3[i] : (jk4) arrayList.get(i));
                break;
        }
    }
}
