// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wj3 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nm3 b;

    public /* synthetic */ wj3(nm3 nm3Var, byte b) {
        this.a = b;
        this.b = nm3Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        nm3 nm3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = nm3Var.K2;
                if (nm3Var.getParentActivity() == null) {
                    break;
                } else {
                    boolean z = !arrayList.isEmpty();
                    boolean z2 = true;
                    for (int i = 0; i < arrayList.size(); i++) {
                        long longValue = ((Long) arrayList.get(i)).longValue();
                        if (z && longValue != nm3Var.getUserConfig().e()) {
                            z = false;
                        }
                        if (ri3.B(longValue)) {
                            z2 = false;
                        }
                        TLRPC.Chat M0 = nm3Var.getMessagesController().M0(Long.valueOf(-longValue));
                        if (M0 != null && !bf2.B(M0)) {
                            z2 = false;
                        }
                    }
                    boolean z3 = nm3Var.z3() && nm3Var.G2();
                    if (z3) {
                        ArrayList arrayList2 = nm3Var.F2;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                Object obj = arrayList2.get(i2);
                                i2++;
                                if (((qu6) obj).b()) {
                                    z3 = false;
                                }
                            }
                        }
                    }
                    ArrayList arrayList3 = nm3Var.F2;
                    boolean z4 = arrayList3 != null && arrayList3.size() > 1;
                    q06 K = q06.K(nm3Var, view);
                    K.l(R.drawable.msg_sendfile, fi6.M0(z4 ? 2131745269 : 2131745270, null), new mj3(nm3Var, (byte) 22), z3);
                    K.b(R.drawable.input_notify_off, fi6.M0(2131745217, null), new mj3(nm3Var, (byte) 23), false);
                    K.l(R.drawable.msg_calendar2, fi6.M0(z ? 2131745148 : 2131745499, null), new vkc((byte) 15, nm3Var, z), z2);
                    K.c0();
                    break;
                }
                break;
            case 1:
                nm3 nm3Var2 = this.b;
                nm3Var2.L4(nm3Var2.K2, ov7.o1, true, true, null);
                break;
            case 2:
                nm3Var.F4(view);
                break;
            default:
                nm3Var.getContactsController().B();
                nm3Var.g5();
                break;
        }
        return true;
    }
}
