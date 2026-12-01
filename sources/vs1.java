// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class vs1 implements x89 {
    public final /* synthetic */ ov1 a;

    public vs1(ov1 ov1Var) {
        this.a = ov1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
    
        if (r4 == null) goto L24;
     */
    @Override // x89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(View view, m99 m99Var, boolean z, boolean z2) {
        TLRPC.Document e;
        HashSet hashSet;
        int i;
        int i2;
        a87 a87Var;
        TLRPC.Message message;
        ov1 ov1Var = this.a;
        us1 us1Var = ov1Var.Qb;
        SparseArray[] sparseArrayArr = ov1Var.o6;
        if (us1Var != null) {
            if (ov1Var.a() == ov1Var.getUserConfig().e() && !ov1Var.getUserConfig().p()) {
                new np8((e) ov1Var, 24, true).show();
                ov1Var.K5(false);
                return;
            }
            boolean contains = ov1Var.Qb.getSelectedReactions().contains(m99Var);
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
                    a87 a87Var2 = (a87) sparseArrayArr[i3].valueAt(i6);
                    if (a87Var2.z2()) {
                        v77 t7 = ov1Var.t7(a87Var2);
                        if (t7 != null && !hashSet2.contains(Long.valueOf(t7.a))) {
                            hashSet2.add(Long.valueOf(t7.a));
                            a87Var2 = t7.c();
                        }
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        i6 = i2 + 1;
                        i3 = i;
                        hashSet2 = hashSet;
                    }
                    if (a87Var2.v2(m99Var) == contains) {
                        int i7 = i3;
                        a87Var = a87Var2;
                        i2 = i6;
                        i = i7;
                        hashSet = hashSet2;
                        ov1Var.vb(ov1Var.K6(a87Var2.e1(), false), a87Var, null, null, 0.0f, 0.0f, m99Var, false, false, false, true);
                        if (!contains) {
                            i5++;
                        }
                    } else {
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        a87Var = a87Var2;
                    }
                    if (a87Var.k != null) {
                        boolean z7 = ov1Var.D0.O;
                        if (z7) {
                            a87 a87Var3 = (a87) ov1Var.G6[0].get(a87Var.e1());
                            if (a87Var3 != null && (message = a87Var3.k) != null) {
                                message.reactions = a87Var.k.reactions;
                            }
                        } else if (!z7 && ov1Var.F3 != null) {
                            z5 = true;
                        }
                    }
                    if (ov1Var.D0.O && !a87Var.v2(ov1Var.F3)) {
                        v77 t72 = ov1Var.t7(a87Var);
                        if (t72 != null) {
                            ArrayList arrayList = t72.d;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                ov1Var.getMediaDataController().Q1(((a87) arrayList.get(i8)).e1());
                            }
                        } else {
                            ov1Var.getMediaDataController().Q1(a87Var.e1());
                        }
                        kg7 kg7Var = ov1Var.b4;
                        if (kg7Var != null) {
                            kg7Var.f();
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
                ov1Var.Qc(z4);
            }
            ov1Var.K5(true);
            if (i4 > 0) {
                long j = m99Var.g;
                int i9 = bgc.t0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ov6.d0(i9).r.get(m99Var.f);
                    if (tL_availableReaction == null) {
                        return;
                    } else {
                        e = tL_availableReaction.activate_animation;
                    }
                } else {
                    e = vl.e(i9, j);
                }
                if (e != null) {
                    p31.b0(ov1Var).y(i4, e, null).k(true);
                }
            }
        }
    }

    @Override // x89
    public final boolean k() {
        return true;
    }

    @Override // x89
    public final boolean l() {
        return false;
    }

    @Override // x89
    public final boolean t() {
        return false;
    }

    @Override // x89
    public final void r() {
    }

    @Override // x89
    public final void q(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
