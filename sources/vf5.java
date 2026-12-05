// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class vf5 extends sd9 {
    public le2 c;
    public final int d;
    public ArrayList f;
    public ib5 h;
    public final nd5 n;
    public final ArrayList e = new ArrayList();
    public boolean r = false;

    public vf5(le2 le2Var, int i, nd5 nd5Var) {
        this.c = le2Var;
        this.d = i;
        this.n = nd5Var;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return false;
    }

    public final void E(ud5 ud5Var, boolean z) {
        if (z) {
            if (ud5Var.getRenderer() == null) {
                ud5Var.setRenderer(ne5.c(this.f, this.h, null, null, ud5Var, ud5Var.getParticipant(), this.c, this.n));
            }
        } else if (ud5Var.getRenderer() != null) {
            ud5Var.getRenderer().setTabletGridView(null);
            ud5Var.setRenderer(null);
        }
    }

    public final int F() {
        td9 td9Var = this.n.b4;
        int size = this.e.size();
        return size <= 1 ? td9Var.getMeasuredHeight() : size <= 4 ? td9Var.getMeasuredHeight() / 2 : (int) (td9Var.getMeasuredHeight() / 2.5f);
    }

    public final void G(ArrayList arrayList, ib5 ib5Var) {
        this.f = arrayList;
        this.h = ib5Var;
    }

    public final void H(td9 td9Var, boolean z, boolean z2) {
        this.r = z;
        if (z2) {
            for (int i = 0; i < td9Var.getChildCount(); i++) {
                View childAt = td9Var.getChildAt(i);
                if (childAt instanceof ud5) {
                    ud5 ud5Var = (ud5) childAt;
                    if (ud5Var.getParticipant() != null) {
                        E(ud5Var, z);
                    }
                }
            }
        }
    }

    public final void I(td9 td9Var, boolean z) {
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
            j48.a(new u62(this, arrayList2, (byte) 3), true).c(this);
            pl.X3(td9Var);
        }
    }

    @Override // yd9
    public final int b() {
        return this.e.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r7 != 1) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // yd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ue9 ue9Var, int i) {
        int i2;
        ud5 ud5Var = (ud5) ue9Var.a;
        me2 participant = ud5Var.getParticipant();
        ArrayList arrayList = this.e;
        me2 me2Var = (me2) arrayList.get(i);
        TLRPC.GroupCallParticipant groupCallParticipant = ((me2) arrayList.get(i)).a;
        int size = arrayList.size();
        if (size > 1 && size != 2) {
            i2 = 3;
            if (size == 3) {
                if (i != 0) {
                }
            }
            ud5Var.a = i2;
            ud5Var.b = this;
            if (ud5Var.getMeasuredHeight() != F()) {
                ud5Var.requestLayout();
            }
            k5.a(this.d);
            TLRPC.Peer peer = this.c.J;
            ud5Var.d = me2Var;
            if (participant == null && !participant.equals(me2Var) && ud5Var.e && ud5Var.getRenderer() != null) {
                E(ud5Var, false);
                E(ud5Var, true);
                return;
            } else {
                if (ud5Var.getRenderer() == null) {
                    ud5Var.getRenderer().j(true);
                    return;
                }
                return;
            }
        }
        i2 = 6;
        ud5Var.a = i2;
        ud5Var.b = this;
        if (ud5Var.getMeasuredHeight() != F()) {
        }
        k5.a(this.d);
        TLRPC.Peer peer2 = this.c.J;
        ud5Var.d = me2Var;
        if (participant == null) {
        }
        if (ud5Var.getRenderer() == null) {
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        return new dd9(new hd5(this, viewGroup.getContext()));
    }
}
