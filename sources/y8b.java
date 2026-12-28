// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y8b implements af9, kc4 {
    public final /* synthetic */ z9b a;

    public /* synthetic */ y8b(z9b z9bVar) {
        this.a = z9bVar;
    }

    @Override // kc4
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        this.a.B0();
    }

    @Override // af9
    public final boolean f(int i, View view) {
        final z9b z9bVar = this.a;
        ze[] zeVarArr = z9bVar.k0;
        f9b f9bVar = z9bVar.a0;
        int i2 = f9bVar.M;
        final byte b = 0;
        final byte b2 = 1;
        if (i < i2 || i > f9bVar.N) {
            int i3 = f9bVar.Y;
            if (i >= i3 && i <= f9bVar.Z) {
                ((t9b) z9bVar.U.get(i - i3)).c(z9bVar.a, z9bVar, zeVarArr, true);
                return true;
            }
            int i4 = f9bVar.V;
            if (i >= i4 && i <= f9bVar.W) {
                ((t9b) z9bVar.S.get(i - i4)).c(z9bVar.a, z9bVar, zeVarArr, true);
                return true;
            }
            int i5 = f9bVar.b0;
            if (i >= i5 && i <= f9bVar.c0) {
                ((t9b) z9bVar.T.get(i - i5)).c(z9bVar.a, z9bVar, zeVarArr, true);
                return true;
            }
        } else {
            final xa7 xa7Var = ((x9b) z9bVar.C0.get(i - i2)).b;
            if (!xa7Var.J4()) {
                g16 K = g16.K(z9bVar, view);
                K.b(R.drawable.msg_stats, ki6.M0(2131742995, null), new Runnable() { // from class: x8b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        xa7 xa7Var2 = xa7Var;
                        z9b z9bVar2 = z9bVar;
                        switch (b3) {
                            case 0:
                                z9bVar2.presentFragment(new dd7(xa7Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", z9bVar2.b);
                                bundle.putInt("message_id", xa7Var2.j1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                z9bVar2.presentFragment(new yv1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_msgbubble3, ki6.M0(2131742996, null), new Runnable() { // from class: x8b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        xa7 xa7Var2 = xa7Var;
                        z9b z9bVar2 = z9bVar;
                        switch (b3) {
                            case 0:
                                z9bVar2.presentFragment(new dd7(xa7Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", z9bVar2.b);
                                bundle.putInt("message_id", xa7Var2.j1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                z9bVar2.presentFragment(new yv1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.Z(z9bVar.W.c1(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // kc4
    public final void a0(float f, int i) {
    }
}
