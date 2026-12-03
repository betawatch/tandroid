// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zi3 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl3 b;

    public /* synthetic */ zi3(rl3 rl3Var, byte b) {
        this.a = b;
        this.b = rl3Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        rl3 rl3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = rl3Var.K2;
                if (rl3Var.getParentActivity() == null) {
                    break;
                } else {
                    boolean z = !arrayList.isEmpty();
                    boolean z2 = true;
                    for (int i = 0; i < arrayList.size(); i++) {
                        long longValue = ((Long) arrayList.get(i)).longValue();
                        if (z && longValue != rl3Var.getUserConfig().e()) {
                            z = false;
                        }
                        if (uh3.B(longValue)) {
                            z2 = false;
                        }
                        TLRPC.Chat M0 = rl3Var.getMessagesController().M0(Long.valueOf(-longValue));
                        if (M0 != null && !ne2.B(M0)) {
                            z2 = false;
                        }
                    }
                    boolean z3 = rl3Var.z3() && rl3Var.G2();
                    if (z3) {
                        ArrayList arrayList2 = rl3Var.F2;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                Object obj = arrayList2.get(i2);
                                i2++;
                                if (((ks6) obj).b()) {
                                    z3 = false;
                                }
                            }
                        }
                    }
                    ArrayList arrayList3 = rl3Var.F2;
                    boolean z4 = arrayList3 != null && arrayList3.size() > 1;
                    by5 K = by5.K(rl3Var, view);
                    K.l(R.drawable.msg_sendfile, of6.M0(z4 ? 2131745350 : 2131745351, null), new pi3(rl3Var, (byte) 22), z3);
                    K.b(R.drawable.input_notify_off, of6.M0(2131745298, null), new pi3(rl3Var, (byte) 23), false);
                    K.l(R.drawable.msg_calendar2, of6.M0(z ? 2131745229 : 2131745574, null), new wgc((byte) 15, rl3Var, z), z2);
                    K.c0();
                    break;
                }
                break;
            case 1:
                rl3 rl3Var2 = this.b;
                rl3Var2.K4(rl3Var2.K2, ds7.o1, true, true, null);
                break;
            case 2:
                rl3Var.E4(view);
                break;
            default:
                rl3Var.getContactsController().B();
                rl3Var.f5();
                break;
        }
        return true;
    }
}
