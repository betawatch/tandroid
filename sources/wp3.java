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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wp3 extends z66 {
    public qo9 e;
    public boolean f;
    public boolean g;
    public final xp3 h;
    public final /* synthetic */ yp3 i;

    public wp3(yp3 yp3Var, xp3 xp3Var) {
        this.i = yp3Var;
        this.h = xp3Var;
    }

    @Override // z66
    public final int b(int i, int i2) {
        if (this.g) {
            return 0;
        }
        return super.b(i, i2);
    }

    @Override // z66
    public final long d(RecyclerView recyclerView, int i, float f, float f2) {
        yp3 yp3Var;
        ul3 ul3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (ul3Var = (yp3Var = this.i).c1) != null) {
            an.i3(new he(ul3Var, (byte) 1), this.h.y.e);
            yp3Var.c1 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0141, code lost:
    
        if (pwa.m(r14) == 4) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x00e5, code lost:
    
        if (pwa.m(r14) != 2) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00be, code lost:
    
        if (pwa.m(r8) != 5) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f9, code lost:
    
        if (r14 == 1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001d, code lost:
    
        if (((org.telegram.ui.ActionBar.ActionBarLayout) r2).w() == false) goto L8;
     */
    @Override // z66
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(RecyclerView recyclerView, qo9 qo9Var) {
        ww5 ww5Var;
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
        ww5 ww5Var2;
        xp3 xp3Var = this.h;
        if (!xp3Var.y.k()) {
            yp3 yp3Var = this.i;
            ww5Var = ((e) yp3Var).parentLayout;
            if (ww5Var != null) {
                ww5Var2 = ((e) yp3Var).parentLayout;
            }
            if (!yp3Var.K3.c() && yp3Var.d3 == 0) {
                if (this.f && this.g) {
                    View view = qo9Var.a;
                    if (view instanceof ul3) {
                        ((ul3) view).w = true;
                    }
                    this.f = false;
                    return 0;
                }
                if (!yp3Var.q2 && xp3Var.a() && yp3Var.b1 == null) {
                    View view2 = qo9Var.a;
                    if (view2 instanceof ul3) {
                        ul3 ul3Var = (ul3) view2;
                        long dialogId = ul3Var.getDialogId();
                        aVar = ((e) yp3Var).actionBar;
                        if (aVar.E(null)) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) yp3Var.getMessagesController().W.f(dialogId);
                            if (yp3Var.d1 && dialog2 != null && yp3Var.P3(dialog2) && !cm3.C(dialogId) && !yp3Var.S3(xp3Var)) {
                                ul3 ul3Var2 = (ul3) qo9Var.a;
                                yp3Var.c1 = ul3Var2;
                                hrd.h(fqd.X5, yp3Var.getResourceProvider(), ul3Var2);
                                this.g = false;
                                return z66.m(3, 0);
                            }
                        } else {
                            int i9 = yp3Var.W0;
                            try {
                                i9 = xp3Var.d.h;
                            } catch (Exception unused) {
                            }
                            mp3 mp3Var = yp3Var.D0;
                            if (mp3Var != null && mp3Var.getVisibility() == 0) {
                                i8 = ((e) yp3Var).currentAccount;
                            }
                            if (yp3Var.h1) {
                                if (dialogId == yp3Var.getUserConfig().n || dialogId == 777000 || i9 == 7 || i9 == 8) {
                                    i = ((e) yp3Var).currentAccount;
                                }
                                if (yp3Var.getMessagesController().K2(dialogId, false)) {
                                    int i10 = yp3Var.getMessagesController().y2;
                                    int i11 = wp7.A5;
                                }
                                if (yp3Var.b3 == 0) {
                                    i3 = ((e) yp3Var).currentAccount;
                                    if (dialogId >= 0 || !xg2.Y(wp7.w1(i3).O0(Long.valueOf(-dialogId)))) {
                                        i4 = ((e) yp3Var).currentAccount;
                                        if (pwa.m(i4) != 3) {
                                            i5 = ((e) yp3Var).currentAccount;
                                            if (pwa.m(i5) != 1) {
                                                i6 = ((e) yp3Var).currentAccount;
                                                if (pwa.m(i6) != 0) {
                                                    i7 = ((e) yp3Var).currentAccount;
                                                }
                                            }
                                        }
                                    }
                                    if (!yp3Var.K3.c()) {
                                        z = true;
                                        i2 = ((e) yp3Var).currentAccount;
                                        if (pwa.m(i2) == 1 && (dialog = (TLRPC.Dialog) yp3Var.getMessagesController().W.f(dialogId)) != null && yp3Var.P4(xp3Var, dialog) && yp3Var.getMessagesController().w2(dialog)) {
                                            z = false;
                                        }
                                        this.g = false;
                                        this.f = !(z || cm3.C(ul3Var.getDialogId())) || (pwa.m1 && cm3.C(ul3Var.getDialogId()));
                                        ul3Var.setSliding(true);
                                        return z66.m(0, 4);
                                    }
                                }
                                z = false;
                                i2 = ((e) yp3Var).currentAccount;
                                if (pwa.m(i2) == 1) {
                                    z = false;
                                }
                                this.g = false;
                                this.f = !(z || cm3.C(ul3Var.getDialogId())) || (pwa.m1 && cm3.C(ul3Var.getDialogId()));
                                ul3Var.setSliding(true);
                                return z66.m(0, 4);
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    @Override // z66
    public final float g(float f) {
        return 3500.0f;
    }

    @Override // z66
    public final float h() {
        return 0.45f;
    }

    @Override // z66
    public final float i(float f) {
        return Float.MAX_VALUE;
    }

    @Override // z66
    public final boolean o(RecyclerView recyclerView, qo9 qo9Var, qo9 qo9Var2) {
        yp3 yp3Var = this.i;
        ArrayList arrayList = yp3Var.f1;
        View view = qo9Var2.a;
        if (view instanceof ul3) {
            long dialogId = ((ul3) view).getDialogId();
            TLRPC.Dialog dialog = (TLRPC.Dialog) yp3Var.getMessagesController().W.f(dialogId);
            if (dialog != null && yp3Var.P3(dialog) && !cm3.C(dialogId)) {
                int b = qo9Var.b();
                int b2 = qo9Var2.b();
                xp3 xp3Var = this.h;
                if (xp3Var.a.getItemAnimator() == null) {
                    xp3Var.a.setItemAnimator(xp3Var.y);
                }
                do3 do3Var = xp3Var.d;
                yp3 yp3Var2 = do3Var.V;
                int i = do3Var.J;
                ArrayList v3 = yp3Var2.v3(i, do3Var.h, do3Var.r, false);
                int H = do3Var.H(b);
                int H2 = do3Var.H(b2);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) v3.get(H);
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) v3.get(H2);
                int i2 = do3Var.h;
                if (i2 == 7 || i2 == 8) {
                    LongSparseIntArray longSparseIntArray = wp7.w1(i).Q[do3Var.h == 8 ? (char) 1 : (char) 0].j;
                    int i3 = longSparseIntArray.get(dialog2.id);
                    longSparseIntArray.put(dialog2.id, longSparseIntArray.get(dialog3.id));
                    longSparseIntArray.put(dialog3.id, i3);
                } else {
                    int i4 = dialog2.pinnedNum;
                    dialog2.pinnedNum = dialog3.pinnedNum;
                    dialog3.pinnedNum = i4;
                }
                Collections.swap(v3, H, H2);
                do3Var.S(null);
                int i5 = yp3Var.i0[0].s;
                if (i5 != 7 && i5 != 8) {
                    yp3Var.e1 = true;
                    return true;
                }
                cp7 cp7Var = yp3Var.getMessagesController().Q[yp3Var.i0[0].s == 8 ? (char) 1 : (char) 0];
                if (arrayList.contains(cp7Var)) {
                    return true;
                }
                arrayList.add(cp7Var);
                return true;
            }
        }
        return false;
    }

    @Override // z66
    public final void q(qo9 qo9Var, int i) {
        if (qo9Var != null) {
            this.h.a.j1(false);
        }
        this.e = qo9Var;
        if (qo9Var != null) {
            View view = qo9Var.a;
            if (view instanceof ul3) {
                ((ul3) view).w = false;
            }
        }
    }

    @Override // z66
    public final void r(qo9 qo9Var) {
        int i;
        yp3 yp3Var = this.i;
        if (qo9Var == null) {
            yp3Var.b1 = null;
            return;
        }
        ul3 ul3Var = (ul3) qo9Var.a;
        long dialogId = ul3Var.getDialogId();
        boolean C = cm3.C(dialogId);
        xp3 xp3Var = this.h;
        if (C) {
            up3 up3Var = xp3Var.a;
            int i2 = up3.F3;
            up3Var.L1(false, ul3Var);
            return;
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) yp3Var.getMessagesController().W.f(dialogId);
        if (dialog == null) {
            return;
        }
        if (!yp3Var.getMessagesController().K2(dialogId, false) && yp3Var.b3 == 0) {
            i = ((e) yp3Var).currentAccount;
            if (pwa.m(i) == 1) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(dialogId));
                yp3Var.S2 = (dialog.unread_count > 0 || dialog.unread_mark) ? 1 : 0;
                yp3Var.S4(arrayList, 101, true, false, null);
                return;
            }
        }
        if (xg2.Y(yp3Var.getMessagesController().O0(Long.valueOf(-dialogId)))) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Long.valueOf(dialogId));
            yp3Var.S4(arrayList2, q28.v1, true, false, null);
            return;
        }
        yp3Var.b1 = ul3Var;
        ts1 ts1Var = new ts1((Object) this, (Object) dialog, xp3Var.d.b(), qo9Var.b(), (byte) 4);
        yp3Var.c5(true, true);
        if (Utilities.b.nextInt(1000) != 1) {
            ts1Var.run();
            return;
        }
        ga8 ga8Var = yp3Var.a1;
        if (ga8Var == null) {
            up3 up3Var2 = xp3Var.a;
            ga8Var = new ga8();
            ga8Var.a = new Paint(1);
            Paint paint = new Paint(1);
            ga8Var.b = paint;
            ga8Var.e = 0L;
            ga8Var.f = new RectF();
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(an.M(2.0f));
            ga8Var.c = up3Var2;
            yp3Var.a1 = ga8Var;
        }
        ga8Var.d = ts1Var;
        ga8Var.h = 0.0f;
        ga8Var.g = 0.0f;
        ga8Var.e = System.currentTimeMillis();
        ga8Var.c.invalidate();
    }
}
