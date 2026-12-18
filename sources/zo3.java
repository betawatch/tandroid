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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zo3 extends b66 {
    public co9 e;
    public boolean f;
    public boolean g;
    public final ap3 h;
    public final /* synthetic */ bp3 i;

    public zo3(bp3 bp3Var, ap3 ap3Var) {
        this.i = bp3Var;
        this.h = ap3Var;
    }

    @Override // b66
    public final int b(int i, int i2) {
        if (this.g) {
            return 0;
        }
        return super.b(i, i2);
    }

    @Override // b66
    public final long d(RecyclerView recyclerView, int i, float f, float f2) {
        bp3 bp3Var;
        yk3 yk3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (yk3Var = (bp3Var = this.i).c1) != null) {
            cm.g3(new gd(yk3Var, (byte) 1), this.h.y.e);
            bp3Var.c1 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0141, code lost:
    
        if (hwa.m(r14) == 4) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x00e5, code lost:
    
        if (hwa.m(r14) != 2) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00be, code lost:
    
        if (hwa.m(r8) != 5) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f9, code lost:
    
        if (r14 == 1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001d, code lost:
    
        if (((org.telegram.ui.ActionBar.ActionBarLayout) r2).v() == false) goto L8;
     */
    @Override // b66
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(RecyclerView recyclerView, co9 co9Var) {
        aw5 aw5Var;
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
        aw5 aw5Var2;
        ap3 ap3Var = this.h;
        if (!ap3Var.y.k()) {
            bp3 bp3Var = this.i;
            aw5Var = ((e) bp3Var).parentLayout;
            if (aw5Var != null) {
                aw5Var2 = ((e) bp3Var).parentLayout;
            }
            if (!bp3Var.K3.c() && bp3Var.d3 == 0) {
                if (this.f && this.g) {
                    View view = co9Var.a;
                    if (view instanceof yk3) {
                        ((yk3) view).w = true;
                    }
                    this.f = false;
                    return 0;
                }
                if (!bp3Var.q2 && ap3Var.a() && bp3Var.b1 == null) {
                    View view2 = co9Var.a;
                    if (view2 instanceof yk3) {
                        yk3 yk3Var = (yk3) view2;
                        long dialogId = yk3Var.getDialogId();
                        aVar = ((e) bp3Var).actionBar;
                        if (aVar.C(null)) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) bp3Var.getMessagesController().W.f(dialogId);
                            if (bp3Var.d1 && dialog2 != null && bp3Var.P3(dialog2) && !gl3.C(dialogId) && !bp3Var.S3(ap3Var)) {
                                yk3 yk3Var2 = (yk3) co9Var.a;
                                bp3Var.c1 = yk3Var2;
                                m7c.h(j6c.X5, bp3Var.getResourceProvider(), yk3Var2);
                                this.g = false;
                                return b66.m(3, 0);
                            }
                        } else {
                            int i9 = bp3Var.W0;
                            try {
                                i9 = ap3Var.d.h;
                            } catch (Exception unused) {
                            }
                            po3 po3Var = bp3Var.D0;
                            if (po3Var != null && po3Var.getVisibility() == 0) {
                                i8 = ((e) bp3Var).currentAccount;
                            }
                            if (bp3Var.h1) {
                                if (dialogId == bp3Var.getUserConfig().n || dialogId == 777000 || i9 == 7 || i9 == 8) {
                                    i = ((e) bp3Var).currentAccount;
                                }
                                if (bp3Var.getMessagesController().G2(dialogId, false)) {
                                    int i10 = bp3Var.getMessagesController().y2;
                                    int i11 = ep7.z5;
                                }
                                if (bp3Var.b3 == 0) {
                                    i3 = ((e) bp3Var).currentAccount;
                                    if (dialogId >= 0 || !dg2.Y(ep7.s1(i3).M0(Long.valueOf(-dialogId)))) {
                                        i4 = ((e) bp3Var).currentAccount;
                                        if (hwa.m(i4) != 3) {
                                            i5 = ((e) bp3Var).currentAccount;
                                            if (hwa.m(i5) != 1) {
                                                i6 = ((e) bp3Var).currentAccount;
                                                if (hwa.m(i6) != 0) {
                                                    i7 = ((e) bp3Var).currentAccount;
                                                }
                                            }
                                        }
                                    }
                                    if (!bp3Var.K3.c()) {
                                        z = true;
                                        i2 = ((e) bp3Var).currentAccount;
                                        if (hwa.m(i2) == 1 && (dialog = (TLRPC.Dialog) bp3Var.getMessagesController().W.f(dialogId)) != null && bp3Var.P4(ap3Var, dialog) && bp3Var.getMessagesController().s2(dialog)) {
                                            z = false;
                                        }
                                        this.g = false;
                                        this.f = !(z || gl3.C(yk3Var.getDialogId())) || (hwa.m1 && gl3.C(yk3Var.getDialogId()));
                                        yk3Var.setSliding(true);
                                        return b66.m(0, 4);
                                    }
                                }
                                z = false;
                                i2 = ((e) bp3Var).currentAccount;
                                if (hwa.m(i2) == 1) {
                                    z = false;
                                }
                                this.g = false;
                                this.f = !(z || gl3.C(yk3Var.getDialogId())) || (hwa.m1 && gl3.C(yk3Var.getDialogId()));
                                yk3Var.setSliding(true);
                                return b66.m(0, 4);
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    @Override // b66
    public final float g(float f) {
        return 3500.0f;
    }

    @Override // b66
    public final float h() {
        return 0.45f;
    }

    @Override // b66
    public final float i(float f) {
        return Float.MAX_VALUE;
    }

    @Override // b66
    public final boolean o(RecyclerView recyclerView, co9 co9Var, co9 co9Var2) {
        bp3 bp3Var = this.i;
        ArrayList arrayList = bp3Var.f1;
        View view = co9Var2.a;
        if (view instanceof yk3) {
            long dialogId = ((yk3) view).getDialogId();
            TLRPC.Dialog dialog = (TLRPC.Dialog) bp3Var.getMessagesController().W.f(dialogId);
            if (dialog != null && bp3Var.P3(dialog) && !gl3.C(dialogId)) {
                int b = co9Var.b();
                int b2 = co9Var2.b();
                ap3 ap3Var = this.h;
                if (ap3Var.a.getItemAnimator() == null) {
                    ap3Var.a.setItemAnimator(ap3Var.y);
                }
                gn3 gn3Var = ap3Var.d;
                bp3 bp3Var2 = gn3Var.V;
                int i = gn3Var.J;
                ArrayList v3 = bp3Var2.v3(i, gn3Var.h, gn3Var.r, false);
                int H = gn3Var.H(b);
                int H2 = gn3Var.H(b2);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) v3.get(H);
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) v3.get(H2);
                int i2 = gn3Var.h;
                if (i2 == 7 || i2 == 8) {
                    LongSparseIntArray longSparseIntArray = ep7.s1(i).Q[gn3Var.h == 8 ? (char) 1 : (char) 0].j;
                    int i3 = longSparseIntArray.get(dialog2.id);
                    longSparseIntArray.put(dialog2.id, longSparseIntArray.get(dialog3.id));
                    longSparseIntArray.put(dialog3.id, i3);
                } else {
                    int i4 = dialog2.pinnedNum;
                    dialog2.pinnedNum = dialog3.pinnedNum;
                    dialog3.pinnedNum = i4;
                }
                Collections.swap(v3, H, H2);
                gn3Var.S(null);
                int i5 = bp3Var.i0[0].s;
                if (i5 != 7 && i5 != 8) {
                    bp3Var.e1 = true;
                    return true;
                }
                ko7 ko7Var = bp3Var.getMessagesController().Q[bp3Var.i0[0].s == 8 ? (char) 1 : (char) 0];
                if (arrayList.contains(ko7Var)) {
                    return true;
                }
                arrayList.add(ko7Var);
                return true;
            }
        }
        return false;
    }

    @Override // b66
    public final void q(co9 co9Var, int i) {
        if (co9Var != null) {
            this.h.a.i1(false);
        }
        this.e = co9Var;
        if (co9Var != null) {
            View view = co9Var.a;
            if (view instanceof yk3) {
                ((yk3) view).w = false;
            }
        }
    }

    @Override // b66
    public final void r(co9 co9Var) {
        int i;
        bp3 bp3Var = this.i;
        if (co9Var == null) {
            bp3Var.b1 = null;
            return;
        }
        yk3 yk3Var = (yk3) co9Var.a;
        long dialogId = yk3Var.getDialogId();
        boolean C = gl3.C(dialogId);
        ap3 ap3Var = this.h;
        if (C) {
            xo3 xo3Var = ap3Var.a;
            int i2 = xo3.G3;
            xo3Var.J1(false, yk3Var);
            return;
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) bp3Var.getMessagesController().W.f(dialogId);
        if (dialog == null) {
            return;
        }
        if (!bp3Var.getMessagesController().G2(dialogId, false) && bp3Var.b3 == 0) {
            i = ((e) bp3Var).currentAccount;
            if (hwa.m(i) == 1) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(dialogId));
                bp3Var.S2 = (dialog.unread_count > 0 || dialog.unread_mark) ? 1 : 0;
                bp3Var.S4(arrayList, 101, true, false, null);
                return;
            }
        }
        if (dg2.Y(bp3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Long.valueOf(dialogId));
            bp3Var.S4(arrayList2, v18.v1, true, false, null);
            return;
        }
        bp3Var.b1 = yk3Var;
        cs1 cs1Var = new cs1((Object) this, (Object) dialog, ap3Var.d.b(), co9Var.b(), (byte) 4);
        bp3Var.c5(true, true);
        if (Utilities.b.nextInt(1000) != 1) {
            cs1Var.run();
            return;
        }
        v98 v98Var = bp3Var.a1;
        if (v98Var == null) {
            xo3 xo3Var2 = ap3Var.a;
            v98Var = new v98();
            v98Var.a = new Paint(1);
            Paint paint = new Paint(1);
            v98Var.b = paint;
            v98Var.e = 0L;
            v98Var.f = new RectF();
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(cm.M(2.0f));
            v98Var.c = xo3Var2;
            bp3Var.a1 = v98Var;
        }
        v98Var.d = cs1Var;
        v98Var.h = 0.0f;
        v98Var.g = 0.0f;
        v98Var.e = System.currentTimeMillis();
        v98Var.c.invalidate();
    }
}
