// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zlc implements tf9, vf9 {
    public final /* synthetic */ amc a;

    public /* synthetic */ zlc(amc amcVar) {
        this.a = amcVar;
    }

    @Override // tf9
    public final void g(float f, float f2, int i, View view) {
        long j;
        amc amcVar = this.a;
        ms0 ms0Var = amcVar.U1;
        yo7 yo7Var = amcVar.Q1;
        HashSet hashSet = amcVar.X1;
        if (view instanceof yub) {
            lc5 lc5Var = amcVar.n2;
            if (lc5Var != null) {
                lc5Var.run();
                amcVar.dismiss();
                return;
            }
            return;
        }
        if (view instanceof dca) {
            dca dcaVar = (dca) view;
            TLRPC.User user = dcaVar.getUser();
            TLRPC.Chat chat = dcaVar.getChat();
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
                smc smcVar = amcVar.p2;
                if (smcVar != null) {
                    yi2 yi2Var = amcVar.T1;
                    if (yi2Var != null && yi2Var.a.q) {
                        z = true;
                    }
                    smcVar.a(Boolean.valueOf(z), hashSet);
                    amcVar.p2 = null;
                }
                amcVar.dismiss();
                return;
            }
            boolean z2 = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                amcVar.d2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == amcVar.W0() + 1) {
                hashSet.remove(Long.valueOf(j));
                amcVar.Y0();
                return;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z3 = !isEmpty;
            if (z2 != z3) {
                ms0Var.setVisibility(0);
                ms0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? bm.M(12.0f) : 0.0f).setInterpolator(f73.h).setDuration(320L).withEndAction(isEmpty ? new ulc(amcVar, b) : null).start();
                mba mbaVar = amcVar.f2;
                boolean z4 = !z3;
                if (mbaVar.E != z4) {
                    mbaVar.E = z4;
                    bm.e0(mbaVar.f, new kba(z4));
                }
            }
            amcVar.T0();
            yo7Var.b(true, hashSet, new ulc(amcVar, (byte) 2), null);
            amcVar.b1(true, true);
            amcVar.U0();
        }
    }

    @Override // tf9
    public final boolean z(View view) {
        return false;
    }

    public /* synthetic */ zlc(amc amcVar, r83 r83Var, int i) {
        this.a = amcVar;
    }

    @Override // vf9
    public final void e() {
    }

    @Override // vf9
    public final void h(float f) {
    }

    @Override // tf9
    public final void l(View view, float f, float f2) {
    }

    @Override // vf9
    public final boolean g(float f, float f2, int i, View view) {
        amc amcVar = this.a;
        ms0 ms0Var = amcVar.U1;
        HashSet hashSet = amcVar.X1;
        if (!(view instanceof dca)) {
            return false;
        }
        dca dcaVar = (dca) view;
        TLRPC.User user = dcaVar.getUser();
        long j = user != null ? user.id : -dcaVar.getChat().id;
        boolean z = !hashSet.isEmpty();
        if (hashSet.contains(Long.valueOf(j))) {
            hashSet.remove(Long.valueOf(j));
        } else {
            hashSet.add(Long.valueOf(j));
            amcVar.d2.put(Long.valueOf(j), user);
        }
        if (hashSet.size() == amcVar.W0() + 1) {
            hashSet.remove(Long.valueOf(j));
            amcVar.Y0();
            return true;
        }
        boolean isEmpty = hashSet.isEmpty();
        boolean z2 = !isEmpty;
        if (z != z2) {
            ms0Var.setVisibility(0);
            ms0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? bm.M(12.0f) : 0.0f).setInterpolator(f73.h).setDuration(320L).withEndAction(isEmpty ? new ulc(amcVar, (byte) 6) : null).start();
            mba mbaVar = amcVar.f2;
            boolean z3 = !z2;
            if (mbaVar.E != z3) {
                mbaVar.E = z3;
                bm.e0(mbaVar.f, new kba(z3));
            }
        }
        amcVar.T0();
        amcVar.Q1.b(true, hashSet, new ulc(amcVar, (byte) 8), null);
        amcVar.b1(true, true);
        amcVar.U0();
        return true;
    }
}
