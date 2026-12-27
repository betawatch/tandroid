// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wu1 implements vk9 {
    public final /* synthetic */ qx1 a;

    public wu1(qx1 qx1Var) {
        this.a = qx1Var;
    }

    @Override // vk9
    public final boolean E0() {
        return false;
    }

    @Override // vk9
    public final boolean S() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
    
        if (r4 == null) goto L24;
     */
    @Override // vk9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(View view, kl9 kl9Var, boolean z, boolean z2) {
        TLRPC.Document e;
        HashSet hashSet;
        int i;
        int i2;
        hh7 hh7Var;
        TLRPC.Message message;
        qx1 qx1Var = this.a;
        vu1 vu1Var = qx1Var.fc;
        SparseArray[] sparseArrayArr = qx1Var.t6;
        if (vu1Var != null) {
            if (qx1Var.a() == qx1Var.getUserConfig().e() && !qx1Var.getUserConfig().p()) {
                new w09((e) qx1Var, 24, true).show();
                qx1Var.S5(false);
                return;
            }
            boolean contains = qx1Var.fc.getSelectedReactions().contains(kl9Var);
            HashSet hashSet2 = new HashSet();
            int i3 = 0;
            boolean z3 = false;
            boolean z4 = false;
            int i4 = 0;
            while (i3 < sparseArrayArr.length) {
                boolean z5 = z3;
                boolean z6 = z4;
                int i5 = i4;
                int i6 = 0;
                while (i6 < sparseArrayArr[i3].size()) {
                    hh7 hh7Var2 = (hh7) sparseArrayArr[i3].valueAt(i6);
                    if (hh7Var2.J2()) {
                        ch7 D7 = qx1Var.D7(hh7Var2);
                        if (D7 != null && !hashSet2.contains(Long.valueOf(D7.a))) {
                            hashSet2.add(Long.valueOf(D7.a));
                            hh7Var2 = D7.c();
                        }
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        i6 = i2 + 1;
                        i3 = i;
                        hashSet2 = hashSet;
                    }
                    if (hh7Var2.E2(kl9Var) == contains) {
                        int i7 = i3;
                        hh7Var = hh7Var2;
                        i2 = i6;
                        i = i7;
                        hashSet = hashSet2;
                        qx1Var.Hb(qx1Var.U6(hh7Var2.i1(), false), hh7Var, null, null, 0.0f, 0.0f, kl9Var, false, false, false, true);
                        if (!contains) {
                            i5++;
                        }
                    } else {
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        hh7Var = hh7Var2;
                    }
                    if (hh7Var.k != null) {
                        boolean z7 = qx1Var.H0.R;
                        if (z7) {
                            hh7 hh7Var3 = (hh7) qx1Var.L6[0].get(hh7Var.i1());
                            if (hh7Var3 != null && (message = hh7Var3.k) != null) {
                                message.reactions = hh7Var.k.reactions;
                            }
                        } else if (!z7 && qx1Var.J3 != null) {
                            z5 = true;
                        }
                    }
                    if (qx1Var.H0.R && !hh7Var.E2(qx1Var.J3)) {
                        ch7 D72 = qx1Var.D7(hh7Var);
                        if (D72 != null) {
                            ArrayList arrayList = D72.d;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                qx1Var.getMediaDataController().R1(((hh7) arrayList.get(i8)).i1());
                            }
                        } else {
                            qx1Var.getMediaDataController().R1(hh7Var.i1());
                        }
                        aq7 aq7Var = qx1Var.f4;
                        if (aq7Var != null) {
                            aq7Var.f();
                        }
                        z5 = true;
                        z6 = true;
                    }
                    i6 = i2 + 1;
                    i3 = i;
                    hashSet2 = hashSet;
                }
                i3++;
                z3 = z5;
                z4 = z6;
                i4 = i5;
            }
            if (z3) {
                qx1Var.kd(z4);
            }
            qx1Var.S5(true);
            if (i4 > 0) {
                long j = kl9Var.g;
                int i9 = aee.w0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) c57.e0(i9).r.get(kl9Var.f);
                    if (tL_availableReaction == null) {
                        return;
                    } else {
                        e = tL_availableReaction.activate_animation;
                    }
                } else {
                    e = pn.e(i9, j);
                }
                if (e != null) {
                    w51.b0(qx1Var).y(i4, e, null).k(true);
                }
            }
        }
    }

    @Override // vk9
    public final boolean v() {
        return true;
    }

    @Override // vk9
    public final void w0() {
    }

    @Override // vk9
    public final void r0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
