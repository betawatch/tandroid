// default package

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ys1 extends c97 {
    public final /* synthetic */ ov1 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ys1(ov1 ov1Var, Context context, ov1 ov1Var2, wl0 wl0Var, e87 e87Var, TLRPC.User user, TLRPC.Chat chat, int i, y87 y87Var, int i2, boolean z) {
        super(context, ov1Var2, wl0Var, e87Var, user, chat, i, y87Var, i2, z);
        this.I = ov1Var;
    }

    @Override // c97
    public final void b() {
        a87 a87Var;
        dv1 dv1Var;
        ov1 ov1Var = this.I;
        dv1 dv1Var2 = ov1Var.D5;
        if (dv1Var2 == null || (a87Var = dv1Var2.a) == null || !((dv1Var = ov1Var.x5.d) == null || dv1Var.a == null || a87Var.e1() == ov1Var.x5.d.a.e1())) {
            ov1Var.D5 = ov1Var.x5.d;
        }
    }

    @Override // c97
    public final void c(boolean z) {
        int i;
        boolean z2;
        c87 c87Var;
        a(false);
        ov1 ov1Var = this.I;
        e87 e87Var = ov1Var.x5;
        if (e87Var != null) {
            if (!z) {
                ov1Var.E5 = true;
            }
            c87 c87Var2 = e87Var.b;
            if (c87Var2 != null) {
                int size = c87Var2.e.size();
                i = 0;
                z2 = false;
                for (int i2 = 0; i2 < size; i2++) {
                    a87 a87Var = (a87) ov1Var.x5.b.e.get(i2);
                    if (a87Var.C4()) {
                        i = 3;
                    } else if (a87Var.S3()) {
                        if (i != 2) {
                            i = a87Var.Y3() ? 2 : 1;
                        }
                    } else if (a87Var.z3()) {
                        z2 = true;
                    }
                    ov1Var.o6[0].put(a87Var.e1(), a87Var);
                }
            } else {
                i = 0;
                z2 = false;
            }
            Bundle j = of4.j(3, "onlySelect", "dialogsType", true);
            j.putBoolean("quote", !z);
            boolean z3 = (z || (c87Var = ov1Var.x5.a) == null || c87Var.e.isEmpty() || ov1Var.x5.d != null) ? false : true;
            j.putBoolean("reply_to", z3);
            if (z3) {
                ov1Var.Va(j, (a87) ov1Var.x5.a.e.get(0));
            }
            j.putInt("hasPoll", i);
            j.putBoolean("hasInvoice", z2);
            c87 c87Var3 = ov1Var.x5.b;
            j.putInt("messagesCount", c87Var3 != null ? c87Var3.e.size() : 0);
            j.putBoolean("canSelectTopics", true);
            yk3 yk3Var = new yk3(j);
            yk3Var.E2 = ov1Var;
            ov1Var.presentFragment(yk3Var);
        }
    }
}
