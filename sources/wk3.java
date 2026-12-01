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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class wk3 extends kx5 {
    public zc9 e;
    public boolean f;
    public boolean g;
    public final xk3 h;
    public final /* synthetic */ yk3 i;

    public wk3(yk3 yk3Var, xk3 xk3Var) {
        this.i = yk3Var;
        this.h = xk3Var;
    }

    @Override // kx5
    public final int b(int i, int i2) {
        if (this.g) {
            return 0;
        }
        return super.b(i, i2);
    }

    @Override // kx5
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
    
        if (wja.m(r14) == 4) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x00e5, code lost:
    
        if (wja.m(r14) != 2) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00be, code lost:
    
        if (wja.m(r8) != 5) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f9, code lost:
    
        if (r14 == 1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001d, code lost:
    
        if (((org.telegram.ui.ActionBar.ActionBarLayout) r2).w() == false) goto L8;
     */
    @Override // kx5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(RecyclerView recyclerView, zc9 zc9Var) {
        wn5 wn5Var;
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
        wn5 wn5Var2;
        xk3 xk3Var = this.h;
        if (!xk3Var.y.k()) {
            yk3 yk3Var = this.i;
            wn5Var = ((e) yk3Var).parentLayout;
            if (wn5Var != null) {
                wn5Var2 = ((e) yk3Var).parentLayout;
            }
            if (!yk3Var.H3.c() && yk3Var.a3 == 0) {
                if (this.f && this.g) {
                    View view = zc9Var.a;
                    if (view instanceof tg3) {
                        ((tg3) view).x = true;
                    }
                    this.f = false;
                    return 0;
                }
                if (!yk3Var.n2 && xk3Var.a() && yk3Var.Y0 == null) {
                    View view2 = zc9Var.a;
                    if (view2 instanceof tg3) {
                        tg3 tg3Var = (tg3) view2;
                        long dialogId = tg3Var.getDialogId();
                        aVar = ((e) yk3Var).actionBar;
                        if (aVar.E(null)) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) yk3Var.getMessagesController().R.f(dialogId);
                            if (yk3Var.a1 && dialog2 != null && yk3Var.H3(dialog2) && !bh3.C(dialogId) && !yk3Var.K3(xk3Var)) {
                                tg3 tg3Var2 = (tg3) zc9Var.a;
                                yk3Var.Z0 = tg3Var2;
                                cub.h(etb.d6, yk3Var.getResourceProvider(), tg3Var2);
                                this.g = false;
                                return kx5.m(3, 0);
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
                                        if (wja.m(i4) != 3) {
                                            i5 = ((e) yk3Var).currentAccount;
                                            if (wja.m(i5) != 1) {
                                                i6 = ((e) yk3Var).currentAccount;
                                                if (wja.m(i6) != 0) {
                                                    i7 = ((e) yk3Var).currentAccount;
                                                }
                                            }
                                        }
                                    }
                                    if (!yk3Var.H3.c()) {
                                        z = true;
                                        i2 = ((e) yk3Var).currentAccount;
                                        if (wja.m(i2) == 1 && (dialog = (TLRPC.Dialog) yk3Var.getMessagesController().R.f(dialogId)) != null && yk3Var.H4(xk3Var, dialog) && yk3Var.getMessagesController().s2(dialog)) {
                                            z = false;
                                        }
                                        this.g = false;
                                        this.f = !(z || bh3.C(tg3Var.getDialogId())) || (wja.m1 && bh3.C(tg3Var.getDialogId()));
                                        tg3Var.setSliding(true);
                                        return kx5.m(0, 4);
                                    }
                                }
                                z = false;
                                i2 = ((e) yk3Var).currentAccount;
                                if (wja.m(i2) == 1) {
                                    z = false;
                                }
                                this.g = false;
                                this.f = !(z || bh3.C(tg3Var.getDialogId())) || (wja.m1 && bh3.C(tg3Var.getDialogId()));
                                tg3Var.setSliding(true);
                                return kx5.m(0, 4);
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    @Override // kx5
    public final float g(float f) {
        return 3500.0f;
    }

    @Override // kx5
    public final float h() {
        return 0.45f;
    }

    @Override // kx5
    public final float i(float f) {
        return Float.MAX_VALUE;
    }

    @Override // kx5
    public final boolean o(RecyclerView recyclerView, zc9 zc9Var, zc9 zc9Var2) {
        yk3 yk3Var = this.i;
        ArrayList arrayList = yk3Var.c1;
        View view = zc9Var2.a;
        if (view instanceof tg3) {
            long dialogId = ((tg3) view).getDialogId();
            TLRPC.Dialog dialog = (TLRPC.Dialog) yk3Var.getMessagesController().R.f(dialogId);
            if (dialog != null && yk3Var.H3(dialog) && !bh3.C(dialogId)) {
                int b = zc9Var.b();
                int b2 = zc9Var2.b();
                xk3 xk3Var = this.h;
                if (xk3Var.a.getItemAnimator() == null) {
                    xk3Var.a.setItemAnimator(xk3Var.y);
                }
                dj3 dj3Var = xk3Var.d;
                yk3 yk3Var2 = dj3Var.S;
                int i = dj3Var.G;
                ArrayList o3 = yk3Var2.o3(i, dj3Var.h, dj3Var.r, false);
                int H = dj3Var.H(b);
                int H2 = dj3Var.H(b2);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) o3.get(H);
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) o3.get(H2);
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
                Collections.swap(o3, H, H2);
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

    @Override // kx5
    public final void q(zc9 zc9Var, int i) {
        if (zc9Var != null) {
            this.h.a.i1(false);
        }
        this.e = zc9Var;
        if (zc9Var != null) {
            View view = zc9Var.a;
            if (view instanceof tg3) {
                ((tg3) view).x = false;
            }
        }
    }

    @Override // kx5
    public final void r(zc9 zc9Var) {
        int i;
        yk3 yk3Var = this.i;
        if (zc9Var == null) {
            yk3Var.Y0 = null;
            return;
        }
        tg3 tg3Var = (tg3) zc9Var.a;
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
            if (wja.m(i) == 1) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(dialogId));
                yk3Var.P2 = (dialog.unread_count > 0 || dialog.unread_mark) ? 1 : 0;
                yk3Var.K4(arrayList, 101, true, false, null);
                return;
            }
        }
        if (ae2.Y(yk3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Long.valueOf(dialogId));
            yk3Var.K4(arrayList2, or7.v1, true, false, null);
            return;
        }
        yk3Var.Y0 = tg3Var;
        oq1 oq1Var = new oq1((Object) this, (Object) dialog, xk3Var.d.b(), zc9Var.b(), (byte) 4);
        yk3Var.U4(true, true);
        if (Utilities.b.nextInt(1000) != 1) {
            oq1Var.run();
            return;
        }
        az7 az7Var = yk3Var.X0;
        if (az7Var == null) {
            uk3 uk3Var2 = xk3Var.a;
            az7Var = new az7();
            az7Var.a = new Paint(1);
            Paint paint = new Paint(1);
            az7Var.b = paint;
            az7Var.e = 0L;
            az7Var.f = new RectF();
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(gl.M(2.0f));
            az7Var.c = uk3Var2;
            yk3Var.X0 = az7Var;
        }
        az7Var.d = oq1Var;
        az7Var.h = 0.0f;
        az7Var.g = 0.0f;
        az7Var.e = System.currentTimeMillis();
        az7Var.c.invalidate();
    }
}
