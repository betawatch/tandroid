// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xgc implements jb9, lb9 {
    public final /* synthetic */ ygc a;

    public /* synthetic */ xgc(ygc ygcVar) {
        this.a = ygcVar;
    }

    @Override // jb9
    public final boolean f0(View view) {
        return false;
    }

    @Override // jb9
    public final void h(float f, float f2, int i, View view) {
        long j;
        ygc ygcVar = this.a;
        or0 or0Var = ygcVar.U1;
        yl7 yl7Var = ygcVar.Q1;
        HashSet hashSet = ygcVar.X1;
        if (view instanceof xpb) {
            w85 w85Var = ygcVar.n2;
            if (w85Var != null) {
                w85Var.run();
                ygcVar.dismiss();
                return;
            }
            return;
        }
        if (view instanceof a8a) {
            a8a a8aVar = (a8a) view;
            TLRPC.User user = a8aVar.getUser();
            TLRPC.Chat chat = a8aVar.getChat();
            if (user != null) {
                j = user.id;
            } else if (chat == null) {
                return;
            } else {
                j = -chat.id;
            }
            boolean z = false;
            byte b = 1;
            if (hashSet.isEmpty()) {
                hashSet.add(Long.valueOf(j));
                ohc ohcVar = ygcVar.p2;
                if (ohcVar != null) {
                    qh2 qh2Var = ygcVar.T1;
                    if (qh2Var != null && qh2Var.a.q) {
                        z = true;
                    }
                    ohcVar.a(Boolean.valueOf(z), hashSet);
                    ygcVar.p2 = null;
                }
                ygcVar.dismiss();
                return;
            }
            boolean z2 = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                ygcVar.d2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == ygcVar.W0() + 1) {
                hashSet.remove(Long.valueOf(j));
                ygcVar.Y0();
                return;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z3 = !isEmpty;
            if (z2 != z3) {
                or0Var.setVisibility(0);
                or0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? gl.M(12.0f) : 0.0f).setInterpolator(q53.h).setDuration(320L).withEndAction(isEmpty ? new sgc(ygcVar, b) : null).start();
                j7a j7aVar = ygcVar.f2;
                boolean z4 = !z3;
                if (j7aVar.E != z4) {
                    j7aVar.E = z4;
                    gl.e0(j7aVar.f, new h7a(z4));
                }
            }
            ygcVar.T0();
            yl7Var.b(true, hashSet, new sgc(ygcVar, (byte) 2), null);
            ygcVar.b1(true, true);
            ygcVar.U0();
        }
    }

    public /* synthetic */ xgc(ygc ygcVar, c73 c73Var, int i) {
        this.a = ygcVar;
    }

    @Override // lb9
    public final void g() {
    }

    @Override // lb9
    public final void l(float f) {
    }

    @Override // jb9
    public final void H(View view, float f, float f2) {
    }

    @Override // lb9
    public final boolean h(float f, float f2, int i, View view) {
        ygc ygcVar = this.a;
        or0 or0Var = ygcVar.U1;
        HashSet hashSet = ygcVar.X1;
        if (!(view instanceof a8a)) {
            return false;
        }
        a8a a8aVar = (a8a) view;
        TLRPC.User user = a8aVar.getUser();
        long j = user != null ? user.id : -a8aVar.getChat().id;
        boolean z = !hashSet.isEmpty();
        if (hashSet.contains(Long.valueOf(j))) {
            hashSet.remove(Long.valueOf(j));
        } else {
            hashSet.add(Long.valueOf(j));
            ygcVar.d2.put(Long.valueOf(j), user);
        }
        if (hashSet.size() == ygcVar.W0() + 1) {
            hashSet.remove(Long.valueOf(j));
            ygcVar.Y0();
            return true;
        }
        boolean isEmpty = hashSet.isEmpty();
        boolean z2 = !isEmpty;
        if (z != z2) {
            or0Var.setVisibility(0);
            or0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? gl.M(12.0f) : 0.0f).setInterpolator(q53.h).setDuration(320L).withEndAction(isEmpty ? new sgc(ygcVar, (byte) 6) : null).start();
            j7a j7aVar = ygcVar.f2;
            boolean z3 = !z2;
            if (j7aVar.E != z3) {
                j7aVar.E = z3;
                gl.e0(j7aVar.f, new h7a(z3));
            }
        }
        ygcVar.T0();
        ygcVar.Q1.b(true, hashSet, new sgc(ygcVar, (byte) 8), null);
        ygcVar.b1(true, true);
        ygcVar.U0();
        return true;
    }
}
