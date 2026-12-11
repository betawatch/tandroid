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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yl3 extends xz5 {
    public zf9 e;
    public boolean f;
    public boolean g;
    public final zl3 h;
    public final /* synthetic */ am3 i;

    public yl3(am3 am3Var, zl3 zl3Var) {
        this.i = am3Var;
        this.h = zl3Var;
    }

    @Override // xz5
    public final int b(int i, int i2) {
        if (this.g) {
            return 0;
        }
        return super.b(i, i2);
    }

    @Override // xz5
    public final long d(RecyclerView recyclerView, int i, float f, float f2) {
        am3 am3Var;
        xh3 xh3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (xh3Var = (am3Var = this.i).Z0) != null) {
            am.g3(new fd(xh3Var, (byte) 1), this.h.y.e);
            am3Var.Z0 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0141, code lost:
    
        if (uma.m(r14) == 4) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x00e5, code lost:
    
        if (uma.m(r14) != 2) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00be, code lost:
    
        if (uma.m(r8) != 5) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f9, code lost:
    
        if (r14 == 1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001d, code lost:
    
        if (((org.telegram.ui.ActionBar.ActionBarLayout) r2).v() == false) goto L8;
     */
    @Override // xz5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(RecyclerView recyclerView, zf9 zf9Var) {
        iq5 iq5Var;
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
        iq5 iq5Var2;
        zl3 zl3Var = this.h;
        if (!zl3Var.y.k()) {
            am3 am3Var = this.i;
            iq5Var = ((e) am3Var).parentLayout;
            if (iq5Var != null) {
                iq5Var2 = ((e) am3Var).parentLayout;
            }
            if (!am3Var.H3.c() && am3Var.a3 == 0) {
                if (this.f && this.g) {
                    View view = zf9Var.a;
                    if (view instanceof xh3) {
                        ((xh3) view).w = true;
                    }
                    this.f = false;
                    return 0;
                }
                if (!am3Var.n2 && zl3Var.a() && am3Var.Y0 == null) {
                    View view2 = zf9Var.a;
                    if (view2 instanceof xh3) {
                        xh3 xh3Var = (xh3) view2;
                        long dialogId = xh3Var.getDialogId();
                        aVar = ((e) am3Var).actionBar;
                        if (aVar.D(null)) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) am3Var.getMessagesController().T.f(dialogId);
                            if (am3Var.a1 && dialog2 != null && am3Var.I3(dialog2) && !fi3.C(dialogId) && !am3Var.L3(zl3Var)) {
                                xh3 xh3Var2 = (xh3) zf9Var.a;
                                am3Var.Z0 = xh3Var2;
                                hxb.h(jwb.d6, am3Var.getResourceProvider(), xh3Var2);
                                this.g = false;
                                return xz5.m(3, 0);
                            }
                        } else {
                            int i9 = am3Var.T0;
                            try {
                                i9 = zl3Var.d.h;
                            } catch (Exception unused) {
                            }
                            ol3 ol3Var = am3Var.A0;
                            if (ol3Var != null && ol3Var.getVisibility() == 0) {
                                i8 = ((e) am3Var).currentAccount;
                            }
                            if (am3Var.e1) {
                                if (dialogId == am3Var.getUserConfig().n || dialogId == 777000 || i9 == 7 || i9 == 8) {
                                    i = ((e) am3Var).currentAccount;
                                }
                                if (am3Var.getMessagesController().G2(dialogId, false)) {
                                    int i10 = am3Var.getMessagesController().v2;
                                    int i11 = li7.w5;
                                }
                                if (am3Var.Y2 == 0) {
                                    i3 = ((e) am3Var).currentAccount;
                                    if (dialogId >= 0 || !ve2.Y(li7.s1(i3).M0(Long.valueOf(-dialogId)))) {
                                        i4 = ((e) am3Var).currentAccount;
                                        if (uma.m(i4) != 3) {
                                            i5 = ((e) am3Var).currentAccount;
                                            if (uma.m(i5) != 1) {
                                                i6 = ((e) am3Var).currentAccount;
                                                if (uma.m(i6) != 0) {
                                                    i7 = ((e) am3Var).currentAccount;
                                                }
                                            }
                                        }
                                    }
                                    if (!am3Var.H3.c()) {
                                        z = true;
                                        i2 = ((e) am3Var).currentAccount;
                                        if (uma.m(i2) == 1 && (dialog = (TLRPC.Dialog) am3Var.getMessagesController().T.f(dialogId)) != null && am3Var.I4(zl3Var, dialog) && am3Var.getMessagesController().s2(dialog)) {
                                            z = false;
                                        }
                                        this.g = false;
                                        this.f = !(z || fi3.C(xh3Var.getDialogId())) || (uma.l1 && fi3.C(xh3Var.getDialogId()));
                                        xh3Var.setSliding(true);
                                        return xz5.m(0, 4);
                                    }
                                }
                                z = false;
                                i2 = ((e) am3Var).currentAccount;
                                if (uma.m(i2) == 1) {
                                    z = false;
                                }
                                this.g = false;
                                this.f = !(z || fi3.C(xh3Var.getDialogId())) || (uma.l1 && fi3.C(xh3Var.getDialogId()));
                                xh3Var.setSliding(true);
                                return xz5.m(0, 4);
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    @Override // xz5
    public final float g(float f) {
        return 3500.0f;
    }

    @Override // xz5
    public final float h() {
        return 0.45f;
    }

    @Override // xz5
    public final float i(float f) {
        return Float.MAX_VALUE;
    }

    @Override // xz5
    public final boolean o(RecyclerView recyclerView, zf9 zf9Var, zf9 zf9Var2) {
        am3 am3Var = this.i;
        ArrayList arrayList = am3Var.c1;
        View view = zf9Var2.a;
        if (view instanceof xh3) {
            long dialogId = ((xh3) view).getDialogId();
            TLRPC.Dialog dialog = (TLRPC.Dialog) am3Var.getMessagesController().T.f(dialogId);
            if (dialog != null && am3Var.I3(dialog) && !fi3.C(dialogId)) {
                int b = zf9Var.b();
                int b2 = zf9Var2.b();
                zl3 zl3Var = this.h;
                if (zl3Var.a.getItemAnimator() == null) {
                    zl3Var.a.setItemAnimator(zl3Var.y);
                }
                fk3 fk3Var = zl3Var.d;
                am3 am3Var2 = fk3Var.S;
                int i = fk3Var.G;
                ArrayList o3 = am3Var2.o3(i, fk3Var.h, fk3Var.r, false);
                int H = fk3Var.H(b);
                int H2 = fk3Var.H(b2);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) o3.get(H);
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) o3.get(H2);
                int i2 = fk3Var.h;
                if (i2 == 7 || i2 == 8) {
                    LongSparseIntArray longSparseIntArray = li7.s1(i).N[fk3Var.h == 8 ? (char) 1 : (char) 0].j;
                    int i3 = longSparseIntArray.get(dialog2.id);
                    longSparseIntArray.put(dialog2.id, longSparseIntArray.get(dialog3.id));
                    longSparseIntArray.put(dialog3.id, i3);
                } else {
                    int i4 = dialog2.pinnedNum;
                    dialog2.pinnedNum = dialog3.pinnedNum;
                    dialog3.pinnedNum = i4;
                }
                Collections.swap(o3, H, H2);
                fk3Var.S(null);
                int i5 = am3Var.f0[0].s;
                if (i5 != 7 && i5 != 8) {
                    am3Var.b1 = true;
                    return true;
                }
                qh7 qh7Var = am3Var.getMessagesController().N[am3Var.f0[0].s == 8 ? (char) 1 : (char) 0];
                if (arrayList.contains(qh7Var)) {
                    return true;
                }
                arrayList.add(qh7Var);
                return true;
            }
        }
        return false;
    }

    @Override // xz5
    public final void q(zf9 zf9Var, int i) {
        if (zf9Var != null) {
            this.h.a.i1(false);
        }
        this.e = zf9Var;
        if (zf9Var != null) {
            View view = zf9Var.a;
            if (view instanceof xh3) {
                ((xh3) view).w = false;
            }
        }
    }

    @Override // xz5
    public final void r(zf9 zf9Var) {
        int i;
        am3 am3Var = this.i;
        if (zf9Var == null) {
            am3Var.Y0 = null;
            return;
        }
        xh3 xh3Var = (xh3) zf9Var.a;
        long dialogId = xh3Var.getDialogId();
        boolean C = fi3.C(dialogId);
        zl3 zl3Var = this.h;
        if (C) {
            wl3 wl3Var = zl3Var.a;
            int i2 = wl3.D3;
            wl3Var.J1(false, xh3Var);
            return;
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) am3Var.getMessagesController().T.f(dialogId);
        if (dialog == null) {
            return;
        }
        if (!am3Var.getMessagesController().G2(dialogId, false) && am3Var.Y2 == 0) {
            i = ((e) am3Var).currentAccount;
            if (uma.m(i) == 1) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(dialogId));
                am3Var.P2 = (dialog.unread_count > 0 || dialog.unread_mark) ? 1 : 0;
                am3Var.L4(arrayList, 101, true, false, null);
                return;
            }
        }
        if (ve2.Y(am3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Long.valueOf(dialogId));
            am3Var.L4(arrayList2, ru7.v1, true, false, null);
            return;
        }
        am3Var.Y0 = xh3Var;
        kr1 kr1Var = new kr1((Object) this, (Object) dialog, zl3Var.d.b(), zf9Var.b(), (byte) 4);
        am3Var.V4(true, true);
        if (Utilities.b.nextInt(1000) != 1) {
            kr1Var.run();
            return;
        }
        y18 y18Var = am3Var.X0;
        if (y18Var == null) {
            wl3 wl3Var2 = zl3Var.a;
            y18Var = new y18();
            y18Var.a = new Paint(1);
            Paint paint = new Paint(1);
            y18Var.b = paint;
            y18Var.e = 0L;
            y18Var.f = new RectF();
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(am.M(2.0f));
            y18Var.c = wl3Var2;
            am3Var.X0 = y18Var;
        }
        y18Var.d = kr1Var;
        y18Var.h = 0.0f;
        y18Var.g = 0.0f;
        y18Var.e = System.currentTimeMillis();
        y18Var.c.invalidate();
    }
}
