// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wi3 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jl3 b;

    public /* synthetic */ wi3(jl3 jl3Var, byte b) {
        this.a = b;
        this.b = jl3Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        jl3 jl3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = jl3Var.N2;
                if (jl3Var.getParentActivity() == null) {
                    break;
                } else {
                    boolean z = !arrayList.isEmpty();
                    boolean z2 = true;
                    for (int i = 0; i < arrayList.size(); i++) {
                        long longValue = ((Long) arrayList.get(i)).longValue();
                        if (z && longValue != jl3Var.getUserConfig().e()) {
                            z = false;
                        }
                        if (nth.B(longValue)) {
                            z2 = false;
                        }
                        iqb O0 = jl3Var.getMessagesController().O0(Long.valueOf(-longValue));
                        if (O0 != null && !gd2.B(O0)) {
                            z2 = false;
                        }
                    }
                    boolean z3 = jl3Var.G3() && jl3Var.N2();
                    if (z3) {
                        ArrayList arrayList2 = jl3Var.I2;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                Object obj = arrayList2.get(i2);
                                i2++;
                                if (((ds6) obj).b()) {
                                    z3 = false;
                                }
                            }
                        }
                    }
                    ArrayList arrayList3 = jl3Var.I2;
                    boolean z4 = arrayList3 != null && arrayList3.size() > 1;
                    wx5 K = wx5.K(jl3Var, view);
                    K.l(R.drawable.msg_sendfile, rf6.M0(z4 ? 2131745158 : 2131745159, null), new li3(jl3Var, (byte) 22), z3);
                    K.b(R.drawable.input_notify_off, rf6.M0(2131745106, null), new li3(jl3Var, (byte) 23), false);
                    K.l(R.drawable.msg_calendar2, rf6.M0(z ? 2131745037 : 2131745388, null), new yhf(jl3Var, z, (byte) 15), z2);
                    K.c0();
                    break;
                }
                break;
            case 1:
                jl3 jl3Var2 = this.b;
                jl3Var2.S4(jl3Var2.N2, ws7.o1, true, true, null);
                break;
            case 2:
                jl3Var.M4(view);
                break;
            default:
                jl3Var.getContactsController().B();
                jl3Var.o5();
                break;
        }
        return true;
    }
}
