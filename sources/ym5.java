// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ym5 extends an9 {
    public bg2 c;
    public final int d;
    public ArrayList f;
    public mi5 h;
    public final rk5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public ym5(bg2 bg2Var, int i, rk5 rk5Var) {
        this.c = bg2Var;
        this.d = i;
        this.n = rk5Var;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return false;
    }

    public final void E(yk5 yk5Var, boolean z) {
        if (z) {
            if (yk5Var.getRenderer() == null) {
                yk5Var.setRenderer(rl5.c(this.f, this.h, null, null, yk5Var, yk5Var.getParticipant(), this.c, this.n));
            }
        } else if (yk5Var.getRenderer() != null) {
            yk5Var.getRenderer().setTabletGridView(null);
            yk5Var.setRenderer(null);
        }
    }

    public final int F() {
        bn9 bn9Var = this.n.e4;
        int size = this.e.size();
        return size <= 1 ? bn9Var.getMeasuredHeight() : size <= 4 ? bn9Var.getMeasuredHeight() / 2 : (int) (bn9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, mi5 mi5Var) {
        this.f = arrayList;
        this.h = mi5Var;
    }

    public final void H(bn9 bn9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < bn9Var.getChildCount(); i++) {
                View childAt = bn9Var.getChildAt(i);
                if (childAt instanceof yk5) {
                    yk5 yk5Var = (yk5) childAt;
                    if (yk5Var.getParticipant() != null) {
                        E(yk5Var, z);
                    }
                }
            }
        }
    }

    public final void I(bn9 bn9Var, boolean z) {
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
            h18.a(new c82(this, arrayList2, (byte) 4), true).c(this);
            cm.Y3(bn9Var);
        }
    }

    @Override // gn9
    public final int b() {
        return this.e.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r7 != 1) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(co9 co9Var, int i) {
        int i2;
        yk5 yk5Var = (yk5) co9Var.a;
        cg2 participant = yk5Var.getParticipant();
        ArrayList arrayList = this.e;
        cg2 cg2Var = (cg2) arrayList.get(i);
        TLRPC.GroupCallParticipant groupCallParticipant = ((cg2) arrayList.get(i)).a;
        int size = arrayList.size();
        if (size > 1 && size != 2) {
            i2 = 3;
            if (size == 3) {
                if (i != 0) {
                }
            }
            yk5Var.a = i2;
            yk5Var.b = this;
            if (yk5Var.getMeasuredHeight() != F()) {
                yk5Var.requestLayout();
            }
            k5.a(this.d);
            TLRPC.Peer peer = this.c.J;
            yk5Var.d = cg2Var;
            if (participant == null && !participant.equals(cg2Var) && yk5Var.e && yk5Var.getRenderer() != null) {
                E(yk5Var, false);
                E(yk5Var, true);
                return;
            } else {
                if (yk5Var.getRenderer() == null) {
                    yk5Var.getRenderer().j(true);
                    return;
                }
                return;
            }
        }
        i2 = 6;
        yk5Var.a = i2;
        yk5Var.b = this;
        if (yk5Var.getMeasuredHeight() != F()) {
        }
        k5.a(this.d);
        TLRPC.Peer peer2 = this.c.J;
        yk5Var.d = cg2Var;
        if (participant == null) {
        }
        if (yk5Var.getRenderer() == null) {
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        return new lm9(new lk5(this, viewGroup.getContext()));
    }
}
