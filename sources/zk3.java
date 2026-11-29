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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class zk3 extends ew5 {
    public xa9 e;
    public boolean f;
    public boolean g;
    public final al3 h;
    public final /* synthetic */ bl3 i;

    public zk3(bl3 bl3Var, al3 al3Var) {
        this.i = bl3Var;
        this.h = al3Var;
    }

    @Override // ew5
    public final int b(int i, int i2) {
        if (this.g) {
            return 0;
        }
        return super.b(i, i2);
    }

    @Override // ew5
    public final long d(RecyclerView recyclerView, int i, float f, float f2) {
        bl3 bl3Var;
        xg3 xg3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (xg3Var = (bl3Var = this.i).Z0) != null) {
            hm.d3(new vd(xg3Var, (byte) 1), this.h.y.e);
            bl3Var.Z0 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0141, code lost:
    
        if (rha.m(r14) == 4) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x00e5, code lost:
    
        if (rha.m(r14) != 2) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00be, code lost:
    
        if (rha.m(r8) != 5) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f9, code lost:
    
        if (r14 == 1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001d, code lost:
    
        if (((org.telegram.ui.ActionBar.ActionBarLayout) r2).w() == false) goto L8;
     */
    @Override // ew5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(RecyclerView recyclerView, xa9 xa9Var) {
        qm5 qm5Var;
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
        qm5 qm5Var2;
        al3 al3Var = this.h;
        if (!al3Var.y.k()) {
            bl3 bl3Var = this.i;
            qm5Var = ((e) bl3Var).parentLayout;
            if (qm5Var != null) {
                qm5Var2 = ((e) bl3Var).parentLayout;
            }
            if (!bl3Var.H3.c() && bl3Var.a3 == 0) {
                if (this.f && this.g) {
                    View view = xa9Var.a;
                    if (view instanceof xg3) {
                        ((xg3) view).x = true;
                    }
                    this.f = false;
                    return 0;
                }
                if (!bl3Var.n2 && al3Var.a() && bl3Var.Y0 == null) {
                    View view2 = xa9Var.a;
                    if (view2 instanceof xg3) {
                        xg3 xg3Var = (xg3) view2;
                        long dialogId = xg3Var.getDialogId();
                        aVar = ((e) bl3Var).actionBar;
                        if (aVar.A(null)) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) bl3Var.getMessagesController().R.f(dialogId);
                            if (bl3Var.a1 && dialog2 != null && bl3Var.H3(dialog2) && !fh3.C(dialogId) && !bl3Var.K3(al3Var)) {
                                xg3 xg3Var2 = (xg3) xa9Var.a;
                                bl3Var.Z0 = xg3Var2;
                                asb.h(brb.d6, bl3Var.getResourceProvider(), xg3Var2);
                                this.g = false;
                                return ew5.m(3, 0);
                            }
                        } else {
                            int i9 = bl3Var.T0;
                            try {
                                i9 = al3Var.d.h;
                            } catch (Exception unused) {
                            }
                            ok3 ok3Var = bl3Var.A0;
                            if (ok3Var != null && ok3Var.getVisibility() == 0) {
                                i8 = ((e) bl3Var).currentAccount;
                            }
                            if (bl3Var.e1) {
                                if (dialogId == bl3Var.getUserConfig().n || dialogId == 777000 || i9 == 7 || i9 == 8) {
                                    i = ((e) bl3Var).currentAccount;
                                }
                                if (bl3Var.getMessagesController().H2(dialogId, false)) {
                                    int i10 = bl3Var.getMessagesController().t2;
                                    int i11 = ye7.t5;
                                }
                                if (bl3Var.Y2 == 0) {
                                    i3 = ((e) bl3Var).currentAccount;
                                    if (dialogId >= 0 || !de2.Y(ye7.t1(i3).N0(Long.valueOf(-dialogId)))) {
                                        i4 = ((e) bl3Var).currentAccount;
                                        if (rha.m(i4) != 3) {
                                            i5 = ((e) bl3Var).currentAccount;
                                            if (rha.m(i5) != 1) {
                                                i6 = ((e) bl3Var).currentAccount;
                                                if (rha.m(i6) != 0) {
                                                    i7 = ((e) bl3Var).currentAccount;
                                                }
                                            }
                                        }
                                    }
                                    if (!bl3Var.H3.c()) {
                                        z = true;
                                        i2 = ((e) bl3Var).currentAccount;
                                        if (rha.m(i2) == 1 && (dialog = (TLRPC.Dialog) bl3Var.getMessagesController().R.f(dialogId)) != null && bl3Var.H4(al3Var, dialog) && bl3Var.getMessagesController().t2(dialog)) {
                                            z = false;
                                        }
                                        this.g = false;
                                        this.f = !(z || fh3.C(xg3Var.getDialogId())) || (rha.m1 && fh3.C(xg3Var.getDialogId()));
                                        xg3Var.setSliding(true);
                                        return ew5.m(0, 4);
                                    }
                                }
                                z = false;
                                i2 = ((e) bl3Var).currentAccount;
                                if (rha.m(i2) == 1) {
                                    z = false;
                                }
                                this.g = false;
                                this.f = !(z || fh3.C(xg3Var.getDialogId())) || (rha.m1 && fh3.C(xg3Var.getDialogId()));
                                xg3Var.setSliding(true);
                                return ew5.m(0, 4);
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    @Override // ew5
    public final float g(float f) {
        return 3500.0f;
    }

    @Override // ew5
    public final float h() {
        return 0.45f;
    }

    @Override // ew5
    public final float i(float f) {
        return Float.MAX_VALUE;
    }

    @Override // ew5
    public final boolean o(RecyclerView recyclerView, xa9 xa9Var, xa9 xa9Var2) {
        bl3 bl3Var = this.i;
        ArrayList arrayList = bl3Var.c1;
        View view = xa9Var2.a;
        if (view instanceof xg3) {
            long dialogId = ((xg3) view).getDialogId();
            TLRPC.Dialog dialog = (TLRPC.Dialog) bl3Var.getMessagesController().R.f(dialogId);
            if (dialog != null && bl3Var.H3(dialog) && !fh3.C(dialogId)) {
                int b = xa9Var.b();
                int b2 = xa9Var2.b();
                al3 al3Var = this.h;
                if (al3Var.a.getItemAnimator() == null) {
                    al3Var.a.setItemAnimator(al3Var.y);
                }
                fj3 fj3Var = al3Var.d;
                bl3 bl3Var2 = fj3Var.S;
                int i = fj3Var.G;
                ArrayList o3 = bl3Var2.o3(i, fj3Var.h, fj3Var.r, false);
                int H = fj3Var.H(b);
                int H2 = fj3Var.H(b2);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) o3.get(H);
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) o3.get(H2);
                int i2 = fj3Var.h;
                if (i2 == 7 || i2 == 8) {
                    LongSparseIntArray longSparseIntArray = ye7.t1(i).N[fj3Var.h == 8 ? (char) 1 : (char) 0].j;
                    int i3 = longSparseIntArray.get(dialog2.id);
                    longSparseIntArray.put(dialog2.id, longSparseIntArray.get(dialog3.id));
                    longSparseIntArray.put(dialog3.id, i3);
                } else {
                    int i4 = dialog2.pinnedNum;
                    dialog2.pinnedNum = dialog3.pinnedNum;
                    dialog3.pinnedNum = i4;
                }
                Collections.swap(o3, H, H2);
                fj3Var.S(null);
                int i5 = bl3Var.f0[0].s;
                if (i5 != 7 && i5 != 8) {
                    bl3Var.b1 = true;
                    return true;
                }
                ee7 ee7Var = bl3Var.getMessagesController().N[bl3Var.f0[0].s == 8 ? (char) 1 : (char) 0];
                if (arrayList.contains(ee7Var)) {
                    return true;
                }
                arrayList.add(ee7Var);
                return true;
            }
        }
        return false;
    }

    @Override // ew5
    public final void q(xa9 xa9Var, int i) {
        if (xa9Var != null) {
            this.h.a.g1(false);
        }
        this.e = xa9Var;
        if (xa9Var != null) {
            View view = xa9Var.a;
            if (view instanceof xg3) {
                ((xg3) view).x = false;
            }
        }
    }

    @Override // ew5
    public final void r(xa9 xa9Var) {
        int i;
        bl3 bl3Var = this.i;
        if (xa9Var == null) {
            bl3Var.Y0 = null;
            return;
        }
        xg3 xg3Var = (xg3) xa9Var.a;
        long dialogId = xg3Var.getDialogId();
        boolean C = fh3.C(dialogId);
        al3 al3Var = this.h;
        if (C) {
            xk3 xk3Var = al3Var.a;
            int i2 = xk3.C3;
            xk3Var.E1(false, xg3Var);
            return;
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) bl3Var.getMessagesController().R.f(dialogId);
        if (dialog == null) {
            return;
        }
        if (!bl3Var.getMessagesController().H2(dialogId, false) && bl3Var.Y2 == 0) {
            i = ((e) bl3Var).currentAccount;
            if (rha.m(i) == 1) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(dialogId));
                bl3Var.P2 = (dialog.unread_count > 0 || dialog.unread_mark) ? 1 : 0;
                bl3Var.K4(arrayList, 101, true, false, null);
                return;
            }
        }
        if (de2.Y(bl3Var.getMessagesController().N0(Long.valueOf(-dialogId)))) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Long.valueOf(dialogId));
            bl3Var.K4(arrayList2, op7.v1, true, false, null);
            return;
        }
        bl3Var.Y0 = xg3Var;
        ar1 ar1Var = new ar1((Object) this, (Object) dialog, al3Var.d.b(), xa9Var.b(), (byte) 4);
        bl3Var.U4(true, true);
        if (Utilities.b.nextInt(1000) != 1) {
            ar1Var.run();
            return;
        }
        yw7 yw7Var = bl3Var.X0;
        if (yw7Var == null) {
            xk3 xk3Var2 = al3Var.a;
            yw7Var = new yw7();
            yw7Var.a = new Paint(1);
            Paint paint = new Paint(1);
            yw7Var.b = paint;
            yw7Var.e = 0L;
            yw7Var.f = new RectF();
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(hm.L(2.0f));
            yw7Var.c = xk3Var2;
            bl3Var.X0 = yw7Var;
        }
        yw7Var.d = ar1Var;
        yw7Var.h = 0.0f;
        yw7Var.g = 0.0f;
        yw7Var.e = System.currentTimeMillis();
        yw7Var.c.invalidate();
    }
}
