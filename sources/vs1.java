// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class vs1 implements z89 {
    public final /* synthetic */ ov1 a;

    public vs1(ov1 ov1Var) {
        this.a = ov1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
    
        if (r4 == null) goto L24;
     */
    @Override // z89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(View view, o99 o99Var, boolean z, boolean z2) {
        TLRPC.Document e;
        HashSet hashSet;
        int i;
        int i2;
        z77 z77Var;
        TLRPC.Message message;
        ov1 ov1Var = this.a;
        us1 us1Var = ov1Var.Qb;
        SparseArray[] sparseArrayArr = ov1Var.o6;
        if (us1Var != null) {
            if (ov1Var.a() == ov1Var.getUserConfig().e() && !ov1Var.getUserConfig().p()) {
                new op8((e) ov1Var, 24, true).show();
                ov1Var.L5(false);
                return;
            }
            boolean contains = ov1Var.Qb.getSelectedReactions().contains(o99Var);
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
                    z77 z77Var2 = (z77) sparseArrayArr[i3].valueAt(i6);
                    if (z77Var2.z2()) {
                        u77 u7 = ov1Var.u7(z77Var2);
                        if (u7 != null && !hashSet2.contains(Long.valueOf(u7.a))) {
                            hashSet2.add(Long.valueOf(u7.a));
                            z77Var2 = u7.c();
                        }
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        i6 = i2 + 1;
                        i3 = i;
                        hashSet2 = hashSet;
                    }
                    if (z77Var2.v2(o99Var) == contains) {
                        int i7 = i3;
                        z77Var = z77Var2;
                        i2 = i6;
                        i = i7;
                        hashSet = hashSet2;
                        ov1Var.wb(ov1Var.L6(z77Var2.e1(), false), z77Var, null, null, 0.0f, 0.0f, o99Var, false, false, false, true);
                        if (!contains) {
                            i5++;
                        }
                    } else {
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        z77Var = z77Var2;
                    }
                    if (z77Var.k != null) {
                        boolean z7 = ov1Var.D0.O;
                        if (z7) {
                            z77 z77Var3 = (z77) ov1Var.G6[0].get(z77Var.e1());
                            if (z77Var3 != null && (message = z77Var3.k) != null) {
                                message.reactions = z77Var.k.reactions;
                            }
                        } else if (!z7 && ov1Var.F3 != null) {
                            z5 = true;
                        }
                    }
                    if (ov1Var.D0.O && !z77Var.v2(ov1Var.F3)) {
                        u77 u72 = ov1Var.u7(z77Var);
                        if (u72 != null) {
                            ArrayList arrayList = u72.d;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                ov1Var.getMediaDataController().Q1(((z77) arrayList.get(i8)).e1());
                            }
                        } else {
                            ov1Var.getMediaDataController().Q1(z77Var.e1());
                        }
                        jg7 jg7Var = ov1Var.b4;
                        if (jg7Var != null) {
                            jg7Var.f();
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
                ov1Var.Rc(z4);
            }
            ov1Var.L5(true);
            if (i4 > 0) {
                long j = o99Var.g;
                int i9 = dgc.t0;
                if (j == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) nv6.d0(i9).r.get(o99Var.f);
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

    @Override // z89
    public final boolean k() {
        return true;
    }

    @Override // z89
    public final boolean l() {
        return false;
    }

    @Override // z89
    public final boolean t() {
        return false;
    }

    @Override // z89
    public final void r() {
    }

    @Override // z89
    public final void q(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
