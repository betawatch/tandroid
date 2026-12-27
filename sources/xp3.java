// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xp3 extends b76 {
    public pp9 e;
    public boolean f;
    public boolean g;
    public final yp3 h;
    public final /* synthetic */ zp3 i;

    public xp3(zp3 zp3Var, yp3 yp3Var) {
        this.i = zp3Var;
        this.h = yp3Var;
    }

    @Override // b76
    public final int b(int i, int i2) {
        if (this.g) {
            return 0;
        }
        return super.b(i, i2);
    }

    @Override // b76
    public final long d(RecyclerView recyclerView, int i, float f, float f2) {
        zp3 zp3Var;
        vl3 vl3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (vl3Var = (zp3Var = this.i).c1) != null) {
            an.i3(new he(vl3Var, (byte) 1), this.h.y.e);
            zp3Var.c1 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0141, code lost:
    
        if (pxa.m(r14) == 4) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x00e5, code lost:
    
        if (pxa.m(r14) != 2) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00be, code lost:
    
        if (pxa.m(r8) != 5) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f9, code lost:
    
        if (r14 == 1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001d, code lost:
    
        if (((org.telegram.ui.ActionBar.ActionBarLayout) r2).w() == false) goto L8;
     */
    @Override // b76
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(RecyclerView recyclerView, pp9 pp9Var) {
        yw5 yw5Var;
        a aVar;
        int i;
        boolean z;
        int i2;
        TLRPC.Dialog dialog;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        yw5 yw5Var2;
        yp3 yp3Var = this.h;
        if (!yp3Var.y.k()) {
            zp3 zp3Var = this.i;
            yw5Var = ((e) zp3Var).parentLayout;
            if (yw5Var != null) {
                yw5Var2 = ((e) zp3Var).parentLayout;
            }
            if (!zp3Var.K3.c() && zp3Var.d3 == 0) {
                if (this.f && this.g) {
                    View view = pp9Var.a;
                    if (view instanceof vl3) {
                        ((vl3) view).w = true;
                    }
                    this.f = false;
                    return 0;
                }
                if (!zp3Var.q2 && yp3Var.a() && zp3Var.b1 == null) {
                    View view2 = pp9Var.a;
                    if (view2 instanceof vl3) {
                        vl3 vl3Var = (vl3) view2;
                        long dialogId = vl3Var.getDialogId();
                        aVar = ((e) zp3Var).actionBar;
                        if (aVar.E(null)) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) zp3Var.getMessagesController().W.f(dialogId);
                            if (zp3Var.d1 && dialog2 != null && zp3Var.P3(dialog2) && !dm3.C(dialogId) && !zp3Var.S3(yp3Var)) {
                                vl3 vl3Var2 = (vl3) pp9Var.a;
                                zp3Var.c1 = vl3Var2;
                                qsd.h(ord.X5, zp3Var.getResourceProvider(), vl3Var2);
                                this.g = false;
                                return b76.m(3, 0);
                            }
                        } else {
                            int i9 = zp3Var.W0;
                            try {
                                i9 = yp3Var.d.h;
                            } catch (Exception unused) {
                            }
                            np3 np3Var = zp3Var.D0;
                            if (np3Var != null && np3Var.getVisibility() == 0) {
                                i8 = ((e) zp3Var).currentAccount;
                            }
                            if (zp3Var.h1) {
                                if (dialogId == zp3Var.getUserConfig().n || dialogId == 777000 || i9 == 7 || i9 == 8) {
                                    i = ((e) zp3Var).currentAccount;
                                }
                                if (zp3Var.getMessagesController().K2(dialogId, false)) {
                                    int i10 = zp3Var.getMessagesController().y2;
                                    int i11 = kq7.A5;
                                }
                                if (zp3Var.b3 == 0) {
                                    i3 = ((e) zp3Var).currentAccount;
                                    if (dialogId >= 0 || !yg2.Y(kq7.w1(i3).O0(Long.valueOf(-dialogId)))) {
                                        i4 = ((e) zp3Var).currentAccount;
                                        if (pxa.m(i4) != 3) {
                                            i5 = ((e) zp3Var).currentAccount;
                                            if (pxa.m(i5) != 1) {
                                                i6 = ((e) zp3Var).currentAccount;
                                                if (pxa.m(i6) != 0) {
                                                    i7 = ((e) zp3Var).currentAccount;
                                                }
                                            }
                                        }
                                    }
                                    if (!zp3Var.K3.c()) {
                                        z = true;
                                        i2 = ((e) zp3Var).currentAccount;
                                        if (pxa.m(i2) == 1 && (dialog = (TLRPC.Dialog) zp3Var.getMessagesController().W.f(dialogId)) != null && zp3Var.P4(yp3Var, dialog) && zp3Var.getMessagesController().w2(dialog)) {
                                            z = false;
                                        }
                                        this.g = false;
                                        this.f = !(z || dm3.C(vl3Var.getDialogId())) || (pxa.m1 && dm3.C(vl3Var.getDialogId()));
                                        vl3Var.setSliding(true);
                                        return b76.m(0, 4);
                                    }
                                }
                                z = false;
                                i2 = ((e) zp3Var).currentAccount;
                                if (pxa.m(i2) == 1) {
                                    z = false;
                                }
                                this.g = false;
                                this.f = !(z || dm3.C(vl3Var.getDialogId())) || (pxa.m1 && dm3.C(vl3Var.getDialogId()));
                                vl3Var.setSliding(true);
                                return b76.m(0, 4);
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    @Override // b76
    public final float g(float f) {
        return 3500.0f;
    }

    @Override // b76
    public final float h() {
        return 0.45f;
    }

    @Override // b76
    public final float i(float f) {
        return Float.MAX_VALUE;
    }

    @Override // b76
    public final boolean o(RecyclerView recyclerView, pp9 pp9Var, pp9 pp9Var2) {
        zp3 zp3Var = this.i;
        ArrayList arrayList = zp3Var.f1;
        View view = pp9Var2.a;
        if (view instanceof vl3) {
            long dialogId = ((vl3) view).getDialogId();
            TLRPC.Dialog dialog = (TLRPC.Dialog) zp3Var.getMessagesController().W.f(dialogId);
            if (dialog != null && zp3Var.P3(dialog) && !dm3.C(dialogId)) {
                int b = pp9Var.b();
                int b2 = pp9Var2.b();
                yp3 yp3Var = this.h;
                if (yp3Var.a.getItemAnimator() == null) {
                    yp3Var.a.setItemAnimator(yp3Var.y);
                }
                eo3 eo3Var = yp3Var.d;
                zp3 zp3Var2 = eo3Var.V;
                int i = eo3Var.J;
                ArrayList v3 = zp3Var2.v3(i, eo3Var.h, eo3Var.r, false);
                int H = eo3Var.H(b);
                int H2 = eo3Var.H(b2);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) v3.get(H);
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) v3.get(H2);
                int i2 = eo3Var.h;
                if (i2 == 7 || i2 == 8) {
                    LongSparseIntArray longSparseIntArray = kq7.w1(i).Q[eo3Var.h == 8 ? (char) 1 : (char) 0].j;
                    int i3 = longSparseIntArray.get(dialog2.id);
                    longSparseIntArray.put(dialog2.id, longSparseIntArray.get(dialog3.id));
                    longSparseIntArray.put(dialog3.id, i3);
                } else {
                    int i4 = dialog2.pinnedNum;
                    dialog2.pinnedNum = dialog3.pinnedNum;
                    dialog3.pinnedNum = i4;
                }
                Collections.swap(v3, H, H2);
                eo3Var.S(null);
                int i5 = zp3Var.i0[0].s;
                if (i5 != 7 && i5 != 8) {
                    zp3Var.e1 = true;
                    return true;
                }
                qp7 qp7Var = zp3Var.getMessagesController().Q[zp3Var.i0[0].s == 8 ? (char) 1 : (char) 0];
                if (arrayList.contains(qp7Var)) {
                    return true;
                }
                arrayList.add(qp7Var);
                return true;
            }
        }
        return false;
    }

    @Override // b76
    public final void q(pp9 pp9Var, int i) {
        if (pp9Var != null) {
            this.h.a.j1(false);
        }
        this.e = pp9Var;
        if (pp9Var != null) {
            View view = pp9Var.a;
            if (view instanceof vl3) {
                ((vl3) view).w = false;
            }
        }
    }

    @Override // b76
    public final void r(pp9 pp9Var) {
        int i;
        zp3 zp3Var = this.i;
        if (pp9Var == null) {
            zp3Var.b1 = null;
            return;
        }
        vl3 vl3Var = (vl3) pp9Var.a;
        long dialogId = vl3Var.getDialogId();
        boolean C = dm3.C(dialogId);
        yp3 yp3Var = this.h;
        if (C) {
            vp3 vp3Var = yp3Var.a;
            int i2 = vp3.F3;
            vp3Var.L1(false, vl3Var);
            return;
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) zp3Var.getMessagesController().W.f(dialogId);
        if (dialog == null) {
            return;
        }
        if (!zp3Var.getMessagesController().K2(dialogId, false) && zp3Var.b3 == 0) {
            i = ((e) zp3Var).currentAccount;
            if (pxa.m(i) == 1) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(dialogId));
                zp3Var.S2 = (dialog.unread_count > 0 || dialog.unread_mark) ? 1 : 0;
                zp3Var.S4(arrayList, 101, true, false, null);
                return;
            }
        }
        if (yg2.Y(zp3Var.getMessagesController().O0(Long.valueOf(-dialogId)))) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Long.valueOf(dialogId));
            zp3Var.S4(arrayList2, e38.v1, true, false, null);
            return;
        }
        zp3Var.b1 = vl3Var;
        us1 us1Var = new us1((Object) this, (Object) dialog, yp3Var.d.b(), pp9Var.b(), (byte) 4);
        zp3Var.c5(true, true);
        if (Utilities.b.nextInt(1000) != 1) {
            us1Var.run();
            return;
        }
        gb8 gb8Var = zp3Var.a1;
        if (gb8Var == null) {
            vp3 vp3Var2 = yp3Var.a;
            gb8Var = new gb8();
            gb8Var.a = new Paint(1);
            Paint paint = new Paint(1);
            gb8Var.b = paint;
            gb8Var.e = 0L;
            gb8Var.f = new RectF();
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(an.M(2.0f));
            gb8Var.c = vp3Var2;
            zp3Var.a1 = gb8Var;
        }
        gb8Var.d = us1Var;
        gb8Var.h = 0.0f;
        gb8Var.g = 0.0f;
        gb8Var.e = System.currentTimeMillis();
        gb8Var.c.invalidate();
    }
}
