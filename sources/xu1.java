// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xu1 implements ul9 {
    public final /* synthetic */ rx1 a;

    public xu1(rx1 rx1Var) {
        this.a = rx1Var;
    }

    @Override // ul9
    public final boolean F0() {
        return false;
    }

    @Override // ul9
    public final boolean S() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
    
        if (r4 == null) goto L24;
     */
    @Override // ul9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(View view, jm9 jm9Var, boolean z, boolean z2) {
        TLRPC.Document e;
        HashSet hashSet;
        int i;
        int i2;
        vh7 vh7Var;
        TLRPC.Message message;
        rx1 rx1Var = this.a;
        wu1 wu1Var = rx1Var.fc;
        SparseArray[] sparseArrayArr = rx1Var.t6;
        if (wu1Var != null) {
            if (rx1Var.a() == rx1Var.getUserConfig().e() && !rx1Var.getUserConfig().p()) {
                new w19((e) rx1Var, 24, true).show();
                rx1Var.S5(false);
                return;
            }
            boolean contains = rx1Var.fc.getSelectedReactions().contains(jm9Var);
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
                    vh7 vh7Var2 = (vh7) sparseArrayArr[i3].valueAt(i6);
                    if (vh7Var2.J2()) {
                        qh7 D7 = rx1Var.D7(vh7Var2);
                        if (D7 != null && !hashSet2.contains(Long.valueOf(D7.a))) {
                            hashSet2.add(Long.valueOf(D7.a));
                            vh7Var2 = D7.c();
                        }
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        i6 = i2 + 1;
                        i3 = i;
                        hashSet2 = hashSet;
                    }
                    if (vh7Var2.E2(jm9Var) == contains) {
                        int i7 = i3;
                        vh7Var = vh7Var2;
                        i2 = i6;
                        i = i7;
                        hashSet = hashSet2;
                        rx1Var.Hb(rx1Var.U6(vh7Var2.i1(), false), vh7Var, null, null, 0.0f, 0.0f, jm9Var, false, false, false, true);
                        if (!contains) {
                            i5++;
                        }
                    } else {
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        vh7Var = vh7Var2;
                    }
                    if (vh7Var.k != null) {
                        boolean z7 = rx1Var.H0.R;
                        if (z7) {
                            vh7 vh7Var3 = (vh7) rx1Var.L6[0].get(vh7Var.i1());
                            if (vh7Var3 != null && (message = vh7Var3.k) != null) {
                                message.reactions = vh7Var.k.reactions;
                            }
                        } else if (!z7 && rx1Var.J3 != null) {
                            z5 = true;
                        }
                    }
                    if (rx1Var.H0.R && !vh7Var.E2(rx1Var.J3)) {
                        qh7 D72 = rx1Var.D7(vh7Var);
                        if (D72 != null) {
                            ArrayList arrayList = D72.d;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                rx1Var.getMediaDataController().R1(((vh7) arrayList.get(i8)).i1());
                            }
                        } else {
                            rx1Var.getMediaDataController().R1(vh7Var.i1());
                        }
                        oq7 oq7Var = rx1Var.f4;
                        if (oq7Var != null) {
                            oq7Var.f();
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
                rx1Var.kd(z4);
            }
            rx1Var.S5(true);
            if (i4 > 0) {
                long j = jm9Var.g;
                int i9 = mfe.w0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) q57.e0(i9).r.get(jm9Var.f);
                    if (tL_availableReaction == null) {
                        return;
                    } else {
                        e = tL_availableReaction.activate_animation;
                    }
                } else {
                    e = pn.e(i9, j);
                }
                if (e != null) {
                    x51.b0(rx1Var).y(i4, e, null).k(true);
                }
            }
        }
    }

    @Override // ul9
    public final boolean v() {
        return true;
    }

    @Override // ul9
    public final void x0() {
    }

    @Override // ul9
    public final void s0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
