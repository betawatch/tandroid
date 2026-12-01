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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class wk3 extends lx5 {
    public yc9 e;
    public boolean f;
    public boolean g;
    public final xk3 h;
    public final /* synthetic */ yk3 i;

    public wk3(yk3 yk3Var, xk3 xk3Var) {
        this.i = yk3Var;
        this.h = xk3Var;
    }

    @Override // lx5
    public final int b(int i, int i2) {
        if (this.g) {
            return 0;
        }
        return super.b(i, i2);
    }

    @Override // lx5
    public final long d(RecyclerView recyclerView, int i, float f, float f2) {
        yk3 yk3Var;
        tg3 tg3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (tg3Var = (yk3Var = this.i).Z0) != null) {
            gl.e3(new uc(tg3Var, (byte) 1), this.h.y.e);
            yk3Var.Z0 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0141, code lost:
    
        if (vja.m(r14) == 4) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x00e5, code lost:
    
        if (vja.m(r14) != 2) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00be, code lost:
    
        if (vja.m(r8) != 5) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f9, code lost:
    
        if (r14 == 1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001d, code lost:
    
        if (((org.telegram.ui.ActionBar.ActionBarLayout) r2).w() == false) goto L8;
     */
    @Override // lx5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(RecyclerView recyclerView, yc9 yc9Var) {
        xn5 xn5Var;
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
        xn5 xn5Var2;
        xk3 xk3Var = this.h;
        if (!xk3Var.y.k()) {
            yk3 yk3Var = this.i;
            xn5Var = ((e) yk3Var).parentLayout;
            if (xn5Var != null) {
                xn5Var2 = ((e) yk3Var).parentLayout;
            }
            if (!yk3Var.H3.c() && yk3Var.a3 == 0) {
                if (this.f && this.g) {
                    View view = yc9Var.a;
                    if (view instanceof tg3) {
                        ((tg3) view).x = true;
                    }
                    this.f = false;
                    return 0;
                }
                if (!yk3Var.n2 && xk3Var.a() && yk3Var.Y0 == null) {
                    View view2 = yc9Var.a;
                    if (view2 instanceof tg3) {
                        tg3 tg3Var = (tg3) view2;
                        long dialogId = tg3Var.getDialogId();
                        aVar = ((e) yk3Var).actionBar;
                        if (aVar.E(null)) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) yk3Var.getMessagesController().R.f(dialogId);
                            if (yk3Var.a1 && dialog2 != null && yk3Var.G3(dialog2) && !bh3.C(dialogId) && !yk3Var.J3(xk3Var)) {
                                tg3 tg3Var2 = (tg3) yc9Var.a;
                                yk3Var.Z0 = tg3Var2;
                                aub.h(ctb.d6, yk3Var.getResourceProvider(), tg3Var2);
                                this.g = false;
                                return lx5.m(3, 0);
                            }
                        } else {
                            int i9 = yk3Var.T0;
                            try {
                                i9 = xk3Var.d.h;
                            } catch (Exception unused) {
                            }
                            mk3 mk3Var = yk3Var.A0;
                            if (mk3Var != null && mk3Var.getVisibility() == 0) {
                                i8 = ((e) yk3Var).currentAccount;
                            }
                            if (yk3Var.e1) {
                                if (dialogId == yk3Var.getUserConfig().n || dialogId == 777000 || i9 == 7 || i9 == 8) {
                                    i = ((e) yk3Var).currentAccount;
                                }
                                if (yk3Var.getMessagesController().G2(dialogId, false)) {
                                    int i10 = yk3Var.getMessagesController().t2;
                                    int i11 = fg7.s5;
                                }
                                if (yk3Var.Y2 == 0) {
                                    i3 = ((e) yk3Var).currentAccount;
                                    if (dialogId >= 0 || !ae2.Y(fg7.s1(i3).M0(Long.valueOf(-dialogId)))) {
                                        i4 = ((e) yk3Var).currentAccount;
                                        if (vja.m(i4) != 3) {
                                            i5 = ((e) yk3Var).currentAccount;
                                            if (vja.m(i5) != 1) {
                                                i6 = ((e) yk3Var).currentAccount;
                                                if (vja.m(i6) != 0) {
                                                    i7 = ((e) yk3Var).currentAccount;
                                                }
                                            }
                                        }
                                    }
                                    if (!yk3Var.H3.c()) {
                                        z = true;
                                        i2 = ((e) yk3Var).currentAccount;
                                        if (vja.m(i2) == 1 && (dialog = (TLRPC.Dialog) yk3Var.getMessagesController().R.f(dialogId)) != null && yk3Var.G4(xk3Var, dialog) && yk3Var.getMessagesController().s2(dialog)) {
                                            z = false;
                                        }
                                        this.g = false;
                                        this.f = !(z || bh3.C(tg3Var.getDialogId())) || (vja.m1 && bh3.C(tg3Var.getDialogId()));
                                        tg3Var.setSliding(true);
                                        return lx5.m(0, 4);
                                    }
                                }
                                z = false;
                                i2 = ((e) yk3Var).currentAccount;
                                if (vja.m(i2) == 1) {
                                    z = false;
                                }
                                this.g = false;
                                this.f = !(z || bh3.C(tg3Var.getDialogId())) || (vja.m1 && bh3.C(tg3Var.getDialogId()));
                                tg3Var.setSliding(true);
                                return lx5.m(0, 4);
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    @Override // lx5
    public final float g(float f) {
        return 3500.0f;
    }

    @Override // lx5
    public final float h() {
        return 0.45f;
    }

    @Override // lx5
    public final float i(float f) {
        return Float.MAX_VALUE;
    }

    @Override // lx5
    public final boolean o(RecyclerView recyclerView, yc9 yc9Var, yc9 yc9Var2) {
        yk3 yk3Var = this.i;
        ArrayList arrayList = yk3Var.c1;
        View view = yc9Var2.a;
        if (view instanceof tg3) {
            long dialogId = ((tg3) view).getDialogId();
            TLRPC.Dialog dialog = (TLRPC.Dialog) yk3Var.getMessagesController().R.f(dialogId);
            if (dialog != null && yk3Var.G3(dialog) && !bh3.C(dialogId)) {
                int b = yc9Var.b();
                int b2 = yc9Var2.b();
                xk3 xk3Var = this.h;
                if (xk3Var.a.getItemAnimator() == null) {
                    xk3Var.a.setItemAnimator(xk3Var.y);
                }
                dj3 dj3Var = xk3Var.d;
                yk3 yk3Var2 = dj3Var.S;
                int i = dj3Var.G;
                ArrayList n3 = yk3Var2.n3(i, dj3Var.h, dj3Var.r, false);
                int H = dj3Var.H(b);
                int H2 = dj3Var.H(b2);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) n3.get(H);
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) n3.get(H2);
                int i2 = dj3Var.h;
                if (i2 == 7 || i2 == 8) {
                    LongSparseIntArray longSparseIntArray = fg7.s1(i).N[dj3Var.h == 8 ? (char) 1 : (char) 0].j;
                    int i3 = longSparseIntArray.get(dialog2.id);
                    longSparseIntArray.put(dialog2.id, longSparseIntArray.get(dialog3.id));
                    longSparseIntArray.put(dialog3.id, i3);
                } else {
                    int i4 = dialog2.pinnedNum;
                    dialog2.pinnedNum = dialog3.pinnedNum;
                    dialog3.pinnedNum = i4;
                }
                Collections.swap(n3, H, H2);
                dj3Var.S(null);
                int i5 = yk3Var.f0[0].s;
                if (i5 != 7 && i5 != 8) {
                    yk3Var.b1 = true;
                    return true;
                }
                lf7 lf7Var = yk3Var.getMessagesController().N[yk3Var.f0[0].s == 8 ? (char) 1 : (char) 0];
                if (arrayList.contains(lf7Var)) {
                    return true;
                }
                arrayList.add(lf7Var);
                return true;
            }
        }
        return false;
    }

    @Override // lx5
    public final void q(yc9 yc9Var, int i) {
        if (yc9Var != null) {
            this.h.a.i1(false);
        }
        this.e = yc9Var;
        if (yc9Var != null) {
            View view = yc9Var.a;
            if (view instanceof tg3) {
                ((tg3) view).x = false;
            }
        }
    }

    @Override // lx5
    public final void r(yc9 yc9Var) {
        int i;
        yk3 yk3Var = this.i;
        if (yc9Var == null) {
            yk3Var.Y0 = null;
            return;
        }
        tg3 tg3Var = (tg3) yc9Var.a;
        long dialogId = tg3Var.getDialogId();
        boolean C = bh3.C(dialogId);
        xk3 xk3Var = this.h;
        if (C) {
            uk3 uk3Var = xk3Var.a;
            int i2 = uk3.C3;
            uk3Var.I1(false, tg3Var);
            return;
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) yk3Var.getMessagesController().R.f(dialogId);
        if (dialog == null) {
            return;
        }
        if (!yk3Var.getMessagesController().G2(dialogId, false) && yk3Var.Y2 == 0) {
            i = ((e) yk3Var).currentAccount;
            if (vja.m(i) == 1) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(dialogId));
                yk3Var.P2 = (dialog.unread_count > 0 || dialog.unread_mark) ? 1 : 0;
                yk3Var.J4(arrayList, 101, true, false, null);
                return;
            }
        }
        if (ae2.Y(yk3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Long.valueOf(dialogId));
            yk3Var.J4(arrayList2, nr7.v1, true, false, null);
            return;
        }
        yk3Var.Y0 = tg3Var;
        oq1 oq1Var = new oq1((Object) this, (Object) dialog, xk3Var.d.b(), yc9Var.b(), (byte) 4);
        yk3Var.T4(true, true);
        if (Utilities.b.nextInt(1000) != 1) {
            oq1Var.run();
            return;
        }
        zy7 zy7Var = yk3Var.X0;
        if (zy7Var == null) {
            uk3 uk3Var2 = xk3Var.a;
            zy7Var = new zy7();
            zy7Var.a = new Paint(1);
            Paint paint = new Paint(1);
            zy7Var.b = paint;
            zy7Var.e = 0L;
            zy7Var.f = new RectF();
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(gl.M(2.0f));
            zy7Var.c = uk3Var2;
            yk3Var.X0 = zy7Var;
        }
        zy7Var.d = oq1Var;
        zy7Var.h = 0.0f;
        zy7Var.g = 0.0f;
        zy7Var.e = System.currentTimeMillis();
        zy7Var.c.invalidate();
    }
}
