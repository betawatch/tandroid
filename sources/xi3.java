// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xi3 implements ac9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl3 b;

    public /* synthetic */ xi3(rl3 rl3Var, byte b) {
        this.a = b;
        this.b = rl3Var;
    }

    @Override // ac9
    public final void c(int i, View view) {
        byte b = this.a;
        rl3 rl3Var = this.b;
        switch (b) {
            case 0:
                Object obj = rl3Var.D0.y0.G(i).H;
                if (!(obj instanceof t87)) {
                    if (obj instanceof lbb) {
                        lbb lbbVar = (lbb) obj;
                        Bundle j = ny6.j(3, TeXSymbolParser.TYPE_ATTR);
                        j.putString("hashtag", lbbVar.C);
                        j.putInt("storiesCount", lbbVar.J);
                        rl3Var.presentFragment(new dq6(j, null));
                        break;
                    }
                } else {
                    t87 t87Var = (t87) obj;
                    Bundle bundle = new Bundle();
                    long B0 = t87.B0(t87Var.k);
                    TLRPC.Message message = t87Var.k;
                    if (B0 >= 0) {
                        bundle.putLong("user_id", t87.B0(message));
                    } else {
                        bundle.putLong("chat_id", -t87.B0(message));
                    }
                    bundle.putInt("message_id", t87Var.e1());
                    bw1 bw1Var = new bw1(bundle);
                    rl3.C3(bw1Var, t87Var);
                    rl3Var.presentFragment(bw1Var);
                    break;
                }
                break;
            default:
                rl3Var.c0.M0(true);
                ArrayList arrayList = rl3Var.c0.f3;
                rl3Var.B2(arrayList.isEmpty() ? mk4.k3[i] : (kk4) arrayList.get(i));
                break;
        }
    }
}
