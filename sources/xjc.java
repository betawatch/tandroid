// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xjc implements ne9, pe9 {
    public final /* synthetic */ yjc a;

    public /* synthetic */ xjc(yjc yjcVar) {
        this.a = yjcVar;
    }

    @Override // ne9
    public final void c(float f, float f2, int i, View view) {
        long j;
        yjc yjcVar = this.a;
        ms0 ms0Var = yjcVar.U1;
        yn7 yn7Var = yjcVar.Q1;
        HashSet hashSet = yjcVar.X1;
        if (view instanceof btb) {
            lb5 lb5Var = yjcVar.n2;
            if (lb5Var != null) {
                lb5Var.run();
                yjcVar.dismiss();
                return;
            }
            return;
        }
        if (view instanceof vaa) {
            vaa vaaVar = (vaa) view;
            TLRPC.User user = vaaVar.getUser();
            TLRPC.Chat chat = vaaVar.getChat();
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
                qkc qkcVar = yjcVar.p2;
                if (qkcVar != null) {
                    mi2 mi2Var = yjcVar.T1;
                    if (mi2Var != null && mi2Var.a.q) {
                        z = true;
                    }
                    qkcVar.a(Boolean.valueOf(z), hashSet);
                    yjcVar.p2 = null;
                }
                yjcVar.dismiss();
                return;
            }
            boolean z2 = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                yjcVar.d2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == yjcVar.W0() + 1) {
                hashSet.remove(Long.valueOf(j));
                yjcVar.Y0();
                return;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z3 = !isEmpty;
            if (z2 != z3) {
                ms0Var.setVisibility(0);
                ms0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? am.M(12.0f) : 0.0f).setInterpolator(r63.h).setDuration(320L).withEndAction(isEmpty ? new sjc(yjcVar, b) : null).start();
                daa daaVar = yjcVar.f2;
                boolean z4 = !z3;
                if (daaVar.E != z4) {
                    daaVar.E = z4;
                    am.e0(daaVar.f, new baa(z4));
                }
            }
            yjcVar.T0();
            yn7Var.b(true, hashSet, new sjc(yjcVar, (byte) 2), null);
            yjcVar.b1(true, true);
            yjcVar.U0();
        }
    }

    @Override // ne9
    public final boolean o0(View view) {
        return false;
    }

    public /* synthetic */ xjc(yjc yjcVar, d83 d83Var, int i) {
        this.a = yjcVar;
    }

    @Override // pe9
    public final void g() {
    }

    @Override // pe9
    public final void n(float f) {
    }

    @Override // ne9
    public final void O(View view, float f, float f2) {
    }

    @Override // pe9
    public final boolean c(float f, float f2, int i, View view) {
        yjc yjcVar = this.a;
        ms0 ms0Var = yjcVar.U1;
        HashSet hashSet = yjcVar.X1;
        if (!(view instanceof vaa)) {
            return false;
        }
        vaa vaaVar = (vaa) view;
        TLRPC.User user = vaaVar.getUser();
        long j = user != null ? user.id : -vaaVar.getChat().id;
        boolean z = !hashSet.isEmpty();
        if (hashSet.contains(Long.valueOf(j))) {
            hashSet.remove(Long.valueOf(j));
        } else {
            hashSet.add(Long.valueOf(j));
            yjcVar.d2.put(Long.valueOf(j), user);
        }
        if (hashSet.size() == yjcVar.W0() + 1) {
            hashSet.remove(Long.valueOf(j));
            yjcVar.Y0();
            return true;
        }
        boolean isEmpty = hashSet.isEmpty();
        boolean z2 = !isEmpty;
        if (z != z2) {
            ms0Var.setVisibility(0);
            ms0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? am.M(12.0f) : 0.0f).setInterpolator(r63.h).setDuration(320L).withEndAction(isEmpty ? new sjc(yjcVar, (byte) 6) : null).start();
            daa daaVar = yjcVar.f2;
            boolean z3 = !z2;
            if (daaVar.E != z3) {
                daaVar.E = z3;
                am.e0(daaVar.f, new baa(z3));
            }
        }
        yjcVar.T0();
        yjcVar.Q1.b(true, hashSet, new sjc(yjcVar, (byte) 8), null);
        yjcVar.b1(true, true);
        yjcVar.U0();
        return true;
    }
}
