// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class wn5 extends no9 {
    public wg2 c;
    public final int d;
    public ArrayList f;
    public kj5 h;
    public final pl5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public wn5(wg2 wg2Var, int i, pl5 pl5Var) {
        this.c = wg2Var;
        this.d = i;
        this.n = pl5Var;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return false;
    }

    public final void E(wl5 wl5Var, boolean z) {
        if (z) {
            if (wl5Var.getRenderer() == null) {
                wl5Var.setRenderer(pm5.c(this.f, this.h, null, null, wl5Var, wl5Var.getParticipant(), this.c, this.n));
            }
        } else if (wl5Var.getRenderer() != null) {
            wl5Var.getRenderer().setTabletGridView(null);
            wl5Var.setRenderer(null);
        }
    }

    public final int F() {
        oo9 oo9Var = this.n.e4;
        int size = this.e.size();
        return size <= 1 ? oo9Var.getMeasuredHeight() : size <= 4 ? oo9Var.getMeasuredHeight() / 2 : (int) (oo9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, kj5 kj5Var) {
        this.f = arrayList;
        this.h = kj5Var;
    }

    public final void H(oo9 oo9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < oo9Var.getChildCount(); i++) {
                View childAt = oo9Var.getChildAt(i);
                if (childAt instanceof wl5) {
                    wl5 wl5Var = (wl5) childAt;
                    if (wl5Var.getParticipant() != null) {
                        E(wl5Var, z);
                    }
                }
            }
        }
    }

    public final void I(oo9 oo9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        if (!z) {
            arrayList.clear();
            arrayList.addAll(this.c.f);
            f();
        } else {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            arrayList.clear();
            arrayList.addAll(this.c.f);
            re8.a(new s82(this, arrayList2, (byte) 3), true).c(this);
            an.a4(oo9Var);
        }
    }

    @Override // to9
    public final int b() {
        return this.e.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r7 != 1) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pp9 pp9Var, int i) {
        int i2;
        wl5 wl5Var = (wl5) pp9Var.a;
        xg2 participant = wl5Var.getParticipant();
        ArrayList arrayList = this.e;
        xg2 xg2Var = (xg2) arrayList.get(i);
        TLRPC.GroupCallParticipant groupCallParticipant = ((xg2) arrayList.get(i)).a;
        int size = arrayList.size();
        if (size > 1 && size != 2) {
            i2 = 3;
            if (size == 3) {
                if (i != 0) {
                }
            }
            wl5Var.a = i2;
            wl5Var.b = this;
            if (wl5Var.getMeasuredHeight() != F()) {
                wl5Var.requestLayout();
            }
            k5.a(this.d);
            TLRPC.Peer peer = this.c.J;
            wl5Var.d = xg2Var;
            if (participant == null && !participant.equals(xg2Var) && wl5Var.e && wl5Var.getRenderer() != null) {
                E(wl5Var, false);
                E(wl5Var, true);
                return;
            } else {
                if (wl5Var.getRenderer() == null) {
                    wl5Var.getRenderer().j(true);
                    return;
                }
                return;
            }
        }
        i2 = 6;
        wl5Var.a = i2;
        wl5Var.b = this;
        if (wl5Var.getMeasuredHeight() != F()) {
        }
        k5.a(this.d);
        TLRPC.Peer peer2 = this.c.J;
        wl5Var.d = xg2Var;
        if (participant == null) {
        }
        if (wl5Var.getRenderer() == null) {
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        return new yn9(new jl5(this, viewGroup.getContext()));
    }
}
