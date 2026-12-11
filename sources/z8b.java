// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class z8b implements oe9, za4 {
    public final /* synthetic */ cab a;

    public /* synthetic */ z8b(cab cabVar) {
        this.a = cabVar;
    }

    @Override // oe9
    public final boolean d(int i, View view) {
        final cab cabVar = this.a;
        ce[] ceVarArr = cabVar.h0;
        h9b h9bVar = cabVar.X;
        int i2 = h9bVar.J;
        final byte b = 0;
        final byte b2 = 1;
        if (i < i2 || i > h9bVar.K) {
            int i3 = h9bVar.V;
            if (i >= i3 && i <= h9bVar.W) {
                ((v9b) cabVar.R.get(i - i3)).c(cabVar.a, cabVar, ceVarArr, true);
                return true;
            }
            int i4 = h9bVar.S;
            if (i >= i4 && i <= h9bVar.T) {
                ((v9b) cabVar.P.get(i - i4)).c(cabVar.a, cabVar, ceVarArr, true);
                return true;
            }
            int i5 = h9bVar.Y;
            if (i >= i5 && i <= h9bVar.Z) {
                ((v9b) cabVar.Q.get(i - i5)).c(cabVar.a, cabVar, ceVarArr, true);
                return true;
            }
        } else {
            final ca7 ca7Var = ((z9b) cabVar.z0.get(i - i2)).b;
            if (!ca7Var.x4()) {
                uz5 K = uz5.K(cabVar, view);
                K.b(R.drawable.msg_stats, jh6.M0(2131743120, null), new Runnable() { // from class: y8b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        ca7 ca7Var2 = ca7Var;
                        cab cabVar2 = cabVar;
                        switch (b3) {
                            case 0:
                                cabVar2.presentFragment(new nc7(ca7Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", cabVar2.b);
                                bundle.putInt("message_id", ca7Var2.f1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                cabVar2.presentFragment(new hw1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_msgbubble3, jh6.M0(2131743121, null), new Runnable() { // from class: y8b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ca7 ca7Var2 = ca7Var;
                        cab cabVar2 = cabVar;
                        switch (b3) {
                            case 0:
                                cabVar2.presentFragment(new nc7(ca7Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", cabVar2.b);
                                bundle.putInt("message_id", ca7Var2.f1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                cabVar2.presentFragment(new hw1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.Z(cabVar.T.a1(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // za4
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        this.a.u0();
    }

    @Override // za4
    public final void I(float f, int i) {
    }
}
