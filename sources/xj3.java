// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xj3 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om3 b;

    public /* synthetic */ xj3(om3 om3Var, byte b) {
        this.a = b;
        this.b = om3Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = om3Var.K2;
                if (om3Var.getParentActivity() == null) {
                    break;
                } else {
                    boolean z = !arrayList.isEmpty();
                    boolean z2 = true;
                    for (int i = 0; i < arrayList.size(); i++) {
                        long longValue = ((Long) arrayList.get(i)).longValue();
                        if (z && longValue != om3Var.getUserConfig().e()) {
                            z = false;
                        }
                        if (si3.B(longValue)) {
                            z2 = false;
                        }
                        TLRPC.Chat M0 = om3Var.getMessagesController().M0(Long.valueOf(-longValue));
                        if (M0 != null && !bf2.B(M0)) {
                            z2 = false;
                        }
                    }
                    boolean z3 = om3Var.z3() && om3Var.G2();
                    if (z3) {
                        ArrayList arrayList2 = om3Var.F2;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                Object obj = arrayList2.get(i2);
                                i2++;
                                if (((wu6) obj).b()) {
                                    z3 = false;
                                }
                            }
                        }
                    }
                    ArrayList arrayList3 = om3Var.F2;
                    boolean z4 = arrayList3 != null && arrayList3.size() > 1;
                    v06 K = v06.K(om3Var, view);
                    K.l(R.drawable.msg_sendfile, ki6.M0(z4 ? 2131745269 : 2131745270, null), new nj3(om3Var, (byte) 22), z3);
                    K.b(R.drawable.input_notify_off, ki6.M0(2131745217, null), new nj3(om3Var, (byte) 23), false);
                    K.l(R.drawable.msg_calendar2, ki6.M0(z ? 2131745148 : 2131745499, null), new glc((byte) 15, om3Var, z), z2);
                    K.c0();
                    break;
                }
                break;
            case 1:
                om3 om3Var2 = this.b;
                om3Var2.L4(om3Var2.K2, uv7.o1, true, true, null);
                break;
            case 2:
                om3Var.F4(view);
                break;
            default:
                om3Var.getContactsController().B();
                om3Var.g5();
                break;
        }
        return true;
    }
}
