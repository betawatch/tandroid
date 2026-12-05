// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z7b implements jd9, sa4 {
    public final /* synthetic */ c9b a;

    public /* synthetic */ z7b(c9b c9bVar) {
        this.a = c9bVar;
    }

    @Override // sa4
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        this.a.t0();
    }

    @Override // jd9
    public final boolean c(int i, View view) {
        final c9b c9bVar = this.a;
        qd[] qdVarArr = c9bVar.h0;
        h8b h8bVar = c9bVar.X;
        int i2 = h8bVar.J;
        final byte b = 0;
        final byte b2 = 1;
        if (i < i2 || i > h8bVar.K) {
            int i3 = h8bVar.V;
            if (i >= i3 && i <= h8bVar.W) {
                ((v8b) c9bVar.R.get(i - i3)).c(c9bVar.a, c9bVar, qdVarArr, true);
                return true;
            }
            int i4 = h8bVar.S;
            if (i >= i4 && i <= h8bVar.T) {
                ((v8b) c9bVar.P.get(i - i4)).c(c9bVar.a, c9bVar, qdVarArr, true);
                return true;
            }
            int i5 = h8bVar.Y;
            if (i >= i5 && i <= h8bVar.Z) {
                ((v8b) c9bVar.Q.get(i - i5)).c(c9bVar.a, c9bVar, qdVarArr, true);
                return true;
            }
        } else {
            final e97 e97Var = ((z8b) c9bVar.z0.get(i - i2)).b;
            if (!e97Var.x4()) {
                ny5 K = ny5.K(c9bVar, view);
                K.b(R.drawable.msg_stats, ag6.M0(2131743142, null), new Runnable() { // from class: y7b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        e97 e97Var2 = e97Var;
                        c9b c9bVar2 = c9bVar;
                        switch (b3) {
                            case 0:
                                c9bVar2.presentFragment(new nb7(e97Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", c9bVar2.b);
                                bundle.putInt("message_id", e97Var2.f1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                c9bVar2.presentFragment(new bw1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_msgbubble3, ag6.M0(2131743143, null), new Runnable() { // from class: y7b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        e97 e97Var2 = e97Var;
                        c9b c9bVar2 = c9bVar;
                        switch (b3) {
                            case 0:
                                c9bVar2.presentFragment(new nb7(e97Var2));
                                break;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", c9bVar2.b);
                                bundle.putInt("message_id", e97Var2.f1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                c9bVar2.presentFragment(new bw1(bundle), false);
                                break;
                        }
                    }
                }, false);
                K.Z(c9bVar.T.Z0(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // sa4
    public final void J(float f, int i) {
    }
}
