// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xm7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cn7 b;

    public /* synthetic */ xm7(cn7 cn7Var, byte b) {
        this.a = b;
        this.b = cn7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        cn7 cn7Var = this.b;
        switch (b) {
            case 0:
                bn7 bn7Var = cn7Var.h2;
                HashSet hashSet = cn7Var.U1;
                if (hashSet.size() != 0 && bn7Var != null) {
                    ArrayList arrayList = new ArrayList();
                    for (TLRPC.User user : cn7Var.Z1.values()) {
                        if (hashSet.contains(Long.valueOf(user.id))) {
                            arrayList.add(Long.valueOf(user.id));
                        }
                    }
                    bn7Var.a(arrayList);
                    cn7Var.dismiss();
                    break;
                }
                break;
            default:
                cn7Var.U1.clear();
                cn7Var.P1.d.b(true);
                cn7Var.W0(true, false);
                break;
        }
    }
}
