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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vl3 extends vy5 {
    public ef9 e;
    public boolean f;
    public boolean g;
    public final wl3 h;
    public final /* synthetic */ xl3 i;

    public vl3(xl3 xl3Var, wl3 wl3Var) {
        this.i = xl3Var;
        this.h = wl3Var;
    }

    @Override // vy5
    public final int b(int i, int i2) {
        if (this.g) {
            return 0;
        }
        return super.b(i, i2);
    }

    @Override // vy5
    public final long d(RecyclerView recyclerView, int i, float f, float f2) {
        xl3 xl3Var;
        sh3 sh3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (sh3Var = (xl3Var = this.i).Z0) != null) {
            ul.f3(new gd(sh3Var, (byte) 1), this.h.y.e);
            xl3Var.Z0 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0141, code lost:
    
        if (fma.m(r14) == 4) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x00e5, code lost:
    
        if (fma.m(r14) != 2) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00be, code lost:
    
        if (fma.m(r8) != 5) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f9, code lost:
    
        if (r14 == 1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001d, code lost:
    
        if (((org.telegram.ui.ActionBar.ActionBarLayout) r2).w() == false) goto L8;
     */
    @Override // vy5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(RecyclerView recyclerView, ef9 ef9Var) {
        fp5 fp5Var;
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
        fp5 fp5Var2;
        wl3 wl3Var = this.h;
        if (!wl3Var.y.k()) {
            xl3 xl3Var = this.i;
            fp5Var = ((e) xl3Var).parentLayout;
            if (fp5Var != null) {
                fp5Var2 = ((e) xl3Var).parentLayout;
            }
            if (!xl3Var.H3.c() && xl3Var.a3 == 0) {
                if (this.f && this.g) {
                    View view = ef9Var.a;
                    if (view instanceof sh3) {
                        ((sh3) view).w = true;
                    }
                    this.f = false;
                    return 0;
                }
                if (!xl3Var.n2 && wl3Var.a() && xl3Var.Y0 == null) {
                    View view2 = ef9Var.a;
                    if (view2 instanceof sh3) {
                        sh3 sh3Var = (sh3) view2;
                        long dialogId = sh3Var.getDialogId();
                        aVar = ((e) xl3Var).actionBar;
                        if (aVar.D(null)) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) xl3Var.getMessagesController().T.f(dialogId);
                            if (xl3Var.a1 && dialog2 != null && xl3Var.H3(dialog2) && !ai3.C(dialogId) && !xl3Var.K3(wl3Var)) {
                                sh3 sh3Var2 = (sh3) ef9Var.a;
                                xl3Var.Z0 = sh3Var2;
                                qwb.h(svb.d6, xl3Var.getResourceProvider(), sh3Var2);
                                this.g = false;
                                return vy5.m(3, 0);
                            }
                        } else {
                            int i9 = xl3Var.T0;
                            try {
                                i9 = wl3Var.d.h;
                            } catch (Exception unused) {
                            }
                            ll3 ll3Var = xl3Var.A0;
                            if (ll3Var != null && ll3Var.getVisibility() == 0) {
                                i8 = ((e) xl3Var).currentAccount;
                            }
                            if (xl3Var.e1) {
                                if (dialogId == xl3Var.getUserConfig().n || dialogId == 777000 || i9 == 7 || i9 == 8) {
                                    i = ((e) xl3Var).currentAccount;
                                }
                                if (xl3Var.getMessagesController().G2(dialogId, false)) {
                                    int i10 = xl3Var.getMessagesController().v2;
                                    int i11 = qh7.w5;
                                }
                                if (xl3Var.Y2 == 0) {
                                    i3 = ((e) xl3Var).currentAccount;
                                    if (dialogId >= 0 || !se2.Y(qh7.s1(i3).M0(Long.valueOf(-dialogId)))) {
                                        i4 = ((e) xl3Var).currentAccount;
                                        if (fma.m(i4) != 3) {
                                            i5 = ((e) xl3Var).currentAccount;
                                            if (fma.m(i5) != 1) {
                                                i6 = ((e) xl3Var).currentAccount;
                                                if (fma.m(i6) != 0) {
                                                    i7 = ((e) xl3Var).currentAccount;
                                                }
                                            }
                                        }
                                    }
                                    if (!xl3Var.H3.c()) {
                                        z = true;
                                        i2 = ((e) xl3Var).currentAccount;
                                        if (fma.m(i2) == 1 && (dialog = (TLRPC.Dialog) xl3Var.getMessagesController().T.f(dialogId)) != null && xl3Var.H4(wl3Var, dialog) && xl3Var.getMessagesController().s2(dialog)) {
                                            z = false;
                                        }
                                        this.g = false;
                                        this.f = !(z || ai3.C(sh3Var.getDialogId())) || (fma.l1 && ai3.C(sh3Var.getDialogId()));
                                        sh3Var.setSliding(true);
                                        return vy5.m(0, 4);
                                    }
                                }
                                z = false;
                                i2 = ((e) xl3Var).currentAccount;
                                if (fma.m(i2) == 1) {
                                    z = false;
                                }
                                this.g = false;
                                this.f = !(z || ai3.C(sh3Var.getDialogId())) || (fma.l1 && ai3.C(sh3Var.getDialogId()));
                                sh3Var.setSliding(true);
                                return vy5.m(0, 4);
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    @Override // vy5
    public final float g(float f) {
        return 3500.0f;
    }

    @Override // vy5
    public final float h() {
        return 0.45f;
    }

    @Override // vy5
    public final float i(float f) {
        return Float.MAX_VALUE;
    }

    @Override // vy5
    public final boolean o(RecyclerView recyclerView, ef9 ef9Var, ef9 ef9Var2) {
        xl3 xl3Var = this.i;
        ArrayList arrayList = xl3Var.c1;
        View view = ef9Var2.a;
        if (view instanceof sh3) {
            long dialogId = ((sh3) view).getDialogId();
            TLRPC.Dialog dialog = (TLRPC.Dialog) xl3Var.getMessagesController().T.f(dialogId);
            if (dialog != null && xl3Var.H3(dialog) && !ai3.C(dialogId)) {
                int b = ef9Var.b();
                int b2 = ef9Var2.b();
                wl3 wl3Var = this.h;
                if (wl3Var.a.getItemAnimator() == null) {
                    wl3Var.a.setItemAnimator(wl3Var.y);
                }
                ck3 ck3Var = wl3Var.d;
                xl3 xl3Var2 = ck3Var.S;
                int i = ck3Var.G;
                ArrayList n3 = xl3Var2.n3(i, ck3Var.h, ck3Var.r, false);
                int H = ck3Var.H(b);
                int H2 = ck3Var.H(b2);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) n3.get(H);
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) n3.get(H2);
                int i2 = ck3Var.h;
                if (i2 == 7 || i2 == 8) {
                    LongSparseIntArray longSparseIntArray = qh7.s1(i).N[ck3Var.h == 8 ? (char) 1 : (char) 0].j;
                    int i3 = longSparseIntArray.get(dialog2.id);
                    longSparseIntArray.put(dialog2.id, longSparseIntArray.get(dialog3.id));
                    longSparseIntArray.put(dialog3.id, i3);
                } else {
                    int i4 = dialog2.pinnedNum;
                    dialog2.pinnedNum = dialog3.pinnedNum;
                    dialog3.pinnedNum = i4;
                }
                Collections.swap(n3, H, H2);
                ck3Var.S(null);
                int i5 = xl3Var.f0[0].s;
                if (i5 != 7 && i5 != 8) {
                    xl3Var.b1 = true;
                    return true;
                }
                wg7 wg7Var = xl3Var.getMessagesController().N[xl3Var.f0[0].s == 8 ? (char) 1 : (char) 0];
                if (arrayList.contains(wg7Var)) {
                    return true;
                }
                arrayList.add(wg7Var);
                return true;
            }
        }
        return false;
    }

    @Override // vy5
    public final void q(ef9 ef9Var, int i) {
        if (ef9Var != null) {
            this.h.a.i1(false);
        }
        this.e = ef9Var;
        if (ef9Var != null) {
            View view = ef9Var.a;
            if (view instanceof sh3) {
                ((sh3) view).w = false;
            }
        }
    }

    @Override // vy5
    public final void r(ef9 ef9Var) {
        int i;
        xl3 xl3Var = this.i;
        if (ef9Var == null) {
            xl3Var.Y0 = null;
            return;
        }
        sh3 sh3Var = (sh3) ef9Var.a;
        long dialogId = sh3Var.getDialogId();
        boolean C = ai3.C(dialogId);
        wl3 wl3Var = this.h;
        if (C) {
            tl3 tl3Var = wl3Var.a;
            int i2 = tl3.D3;
            tl3Var.J1(false, sh3Var);
            return;
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) xl3Var.getMessagesController().T.f(dialogId);
        if (dialog == null) {
            return;
        }
        if (!xl3Var.getMessagesController().G2(dialogId, false) && xl3Var.Y2 == 0) {
            i = ((e) xl3Var).currentAccount;
            if (fma.m(i) == 1) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(dialogId));
                xl3Var.P2 = (dialog.unread_count > 0 || dialog.unread_mark) ? 1 : 0;
                xl3Var.K4(arrayList, 101, true, false, null);
                return;
            }
        }
        if (se2.Y(xl3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Long.valueOf(dialogId));
            xl3Var.K4(arrayList2, yt7.v1, true, false, null);
            return;
        }
        xl3Var.Y0 = sh3Var;
        hr1 hr1Var = new hr1((Object) this, (Object) dialog, wl3Var.d.b(), ef9Var.b(), (byte) 4);
        xl3Var.U4(true, true);
        if (Utilities.b.nextInt(1000) != 1) {
            hr1Var.run();
            return;
        }
        e18 e18Var = xl3Var.X0;
        if (e18Var == null) {
            tl3 tl3Var2 = wl3Var.a;
            e18Var = new e18();
            e18Var.a = new Paint(1);
            Paint paint = new Paint(1);
            e18Var.b = paint;
            e18Var.e = 0L;
            e18Var.f = new RectF();
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(ul.M(2.0f));
            e18Var.c = tl3Var2;
            xl3Var.X0 = e18Var;
        }
        e18Var.d = hr1Var;
        e18Var.h = 0.0f;
        e18Var.g = 0.0f;
        e18Var.e = System.currentTimeMillis();
        e18Var.c.invalidate();
    }
}
