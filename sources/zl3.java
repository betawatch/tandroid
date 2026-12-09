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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zl3 extends zz5 {
    public ig9 e;
    public boolean f;
    public boolean g;
    public final am3 h;
    public final /* synthetic */ bm3 i;

    public zl3(bm3 bm3Var, am3 am3Var) {
        this.i = bm3Var;
        this.h = am3Var;
    }

    @Override // zz5
    public final int b(int i, int i2) {
        if (this.g) {
            return 0;
        }
        return super.b(i, i2);
    }

    @Override // zz5
    public final long d(RecyclerView recyclerView, int i, float f, float f2) {
        bm3 bm3Var;
        yh3 yh3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (yh3Var = (bm3Var = this.i).Z0) != null) {
            bm.g3(new gd(yh3Var, (byte) 1), this.h.y.e);
            bm3Var.Z0 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0141, code lost:
    
        if (bna.m(r14) == 4) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x00e5, code lost:
    
        if (bna.m(r14) != 2) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00be, code lost:
    
        if (bna.m(r8) != 5) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f9, code lost:
    
        if (r14 == 1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001d, code lost:
    
        if (((org.telegram.ui.ActionBar.ActionBarLayout) r2).w() == false) goto L8;
     */
    @Override // zz5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(RecyclerView recyclerView, ig9 ig9Var) {
        jq5 jq5Var;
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
        jq5 jq5Var2;
        am3 am3Var = this.h;
        if (!am3Var.y.k()) {
            bm3 bm3Var = this.i;
            jq5Var = ((e) bm3Var).parentLayout;
            if (jq5Var != null) {
                jq5Var2 = ((e) bm3Var).parentLayout;
            }
            if (!bm3Var.H3.c() && bm3Var.a3 == 0) {
                if (this.f && this.g) {
                    View view = ig9Var.a;
                    if (view instanceof yh3) {
                        ((yh3) view).w = true;
                    }
                    this.f = false;
                    return 0;
                }
                if (!bm3Var.n2 && am3Var.a() && bm3Var.Y0 == null) {
                    View view2 = ig9Var.a;
                    if (view2 instanceof yh3) {
                        yh3 yh3Var = (yh3) view2;
                        long dialogId = yh3Var.getDialogId();
                        aVar = ((e) bm3Var).actionBar;
                        if (aVar.E(null)) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) bm3Var.getMessagesController().T.f(dialogId);
                            if (bm3Var.a1 && dialog2 != null && bm3Var.H3(dialog2) && !gi3.C(dialogId) && !bm3Var.K3(am3Var)) {
                                yh3 yh3Var2 = (yh3) ig9Var.a;
                                bm3Var.Z0 = yh3Var2;
                                lxb.h(nwb.d6, bm3Var.getResourceProvider(), yh3Var2);
                                this.g = false;
                                return zz5.m(3, 0);
                            }
                        } else {
                            int i9 = bm3Var.T0;
                            try {
                                i9 = am3Var.d.h;
                            } catch (Exception unused) {
                            }
                            pl3 pl3Var = bm3Var.A0;
                            if (pl3Var != null && pl3Var.getVisibility() == 0) {
                                i8 = ((e) bm3Var).currentAccount;
                            }
                            if (bm3Var.e1) {
                                if (dialogId == bm3Var.getUserConfig().n || dialogId == 777000 || i9 == 7 || i9 == 8) {
                                    i = ((e) bm3Var).currentAccount;
                                }
                                if (bm3Var.getMessagesController().G2(dialogId, false)) {
                                    int i10 = bm3Var.getMessagesController().v2;
                                    int i11 = xi7.w5;
                                }
                                if (bm3Var.Y2 == 0) {
                                    i3 = ((e) bm3Var).currentAccount;
                                    if (dialogId >= 0 || !we2.Y(xi7.s1(i3).M0(Long.valueOf(-dialogId)))) {
                                        i4 = ((e) bm3Var).currentAccount;
                                        if (bna.m(i4) != 3) {
                                            i5 = ((e) bm3Var).currentAccount;
                                            if (bna.m(i5) != 1) {
                                                i6 = ((e) bm3Var).currentAccount;
                                                if (bna.m(i6) != 0) {
                                                    i7 = ((e) bm3Var).currentAccount;
                                                }
                                            }
                                        }
                                    }
                                    if (!bm3Var.H3.c()) {
                                        z = true;
                                        i2 = ((e) bm3Var).currentAccount;
                                        if (bna.m(i2) == 1 && (dialog = (TLRPC.Dialog) bm3Var.getMessagesController().T.f(dialogId)) != null && bm3Var.H4(am3Var, dialog) && bm3Var.getMessagesController().s2(dialog)) {
                                            z = false;
                                        }
                                        this.g = false;
                                        this.f = !(z || gi3.C(yh3Var.getDialogId())) || (bna.l1 && gi3.C(yh3Var.getDialogId()));
                                        yh3Var.setSliding(true);
                                        return zz5.m(0, 4);
                                    }
                                }
                                z = false;
                                i2 = ((e) bm3Var).currentAccount;
                                if (bna.m(i2) == 1) {
                                    z = false;
                                }
                                this.g = false;
                                this.f = !(z || gi3.C(yh3Var.getDialogId())) || (bna.l1 && gi3.C(yh3Var.getDialogId()));
                                yh3Var.setSliding(true);
                                return zz5.m(0, 4);
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    @Override // zz5
    public final float g(float f) {
        return 3500.0f;
    }

    @Override // zz5
    public final float h() {
        return 0.45f;
    }

    @Override // zz5
    public final float i(float f) {
        return Float.MAX_VALUE;
    }

    @Override // zz5
    public final boolean o(RecyclerView recyclerView, ig9 ig9Var, ig9 ig9Var2) {
        bm3 bm3Var = this.i;
        ArrayList arrayList = bm3Var.c1;
        View view = ig9Var2.a;
        if (view instanceof yh3) {
            long dialogId = ((yh3) view).getDialogId();
            TLRPC.Dialog dialog = (TLRPC.Dialog) bm3Var.getMessagesController().T.f(dialogId);
            if (dialog != null && bm3Var.H3(dialog) && !gi3.C(dialogId)) {
                int b = ig9Var.b();
                int b2 = ig9Var2.b();
                am3 am3Var = this.h;
                if (am3Var.a.getItemAnimator() == null) {
                    am3Var.a.setItemAnimator(am3Var.y);
                }
                gk3 gk3Var = am3Var.d;
                bm3 bm3Var2 = gk3Var.S;
                int i = gk3Var.G;
                ArrayList n3 = bm3Var2.n3(i, gk3Var.h, gk3Var.r, false);
                int H = gk3Var.H(b);
                int H2 = gk3Var.H(b2);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) n3.get(H);
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) n3.get(H2);
                int i2 = gk3Var.h;
                if (i2 == 7 || i2 == 8) {
                    LongSparseIntArray longSparseIntArray = xi7.s1(i).N[gk3Var.h == 8 ? (char) 1 : (char) 0].j;
                    int i3 = longSparseIntArray.get(dialog2.id);
                    longSparseIntArray.put(dialog2.id, longSparseIntArray.get(dialog3.id));
                    longSparseIntArray.put(dialog3.id, i3);
                } else {
                    int i4 = dialog2.pinnedNum;
                    dialog2.pinnedNum = dialog3.pinnedNum;
                    dialog3.pinnedNum = i4;
                }
                Collections.swap(n3, H, H2);
                gk3Var.S(null);
                int i5 = bm3Var.f0[0].s;
                if (i5 != 7 && i5 != 8) {
                    bm3Var.b1 = true;
                    return true;
                }
                di7 di7Var = bm3Var.getMessagesController().N[bm3Var.f0[0].s == 8 ? (char) 1 : (char) 0];
                if (arrayList.contains(di7Var)) {
                    return true;
                }
                arrayList.add(di7Var);
                return true;
            }
        }
        return false;
    }

    @Override // zz5
    public final void q(ig9 ig9Var, int i) {
        if (ig9Var != null) {
            this.h.a.i1(false);
        }
        this.e = ig9Var;
        if (ig9Var != null) {
            View view = ig9Var.a;
            if (view instanceof yh3) {
                ((yh3) view).w = false;
            }
        }
    }

    @Override // zz5
    public final void r(ig9 ig9Var) {
        int i;
        bm3 bm3Var = this.i;
        if (ig9Var == null) {
            bm3Var.Y0 = null;
            return;
        }
        yh3 yh3Var = (yh3) ig9Var.a;
        long dialogId = yh3Var.getDialogId();
        boolean C = gi3.C(dialogId);
        am3 am3Var = this.h;
        if (C) {
            xl3 xl3Var = am3Var.a;
            int i2 = xl3.D3;
            xl3Var.J1(false, yh3Var);
            return;
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) bm3Var.getMessagesController().T.f(dialogId);
        if (dialog == null) {
            return;
        }
        if (!bm3Var.getMessagesController().G2(dialogId, false) && bm3Var.Y2 == 0) {
            i = ((e) bm3Var).currentAccount;
            if (bna.m(i) == 1) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(dialogId));
                bm3Var.P2 = (dialog.unread_count > 0 || dialog.unread_mark) ? 1 : 0;
                bm3Var.K4(arrayList, 101, true, false, null);
                return;
            }
        }
        if (we2.Y(bm3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Long.valueOf(dialogId));
            bm3Var.K4(arrayList2, dv7.v1, true, false, null);
            return;
        }
        bm3Var.Y0 = yh3Var;
        mr1 mr1Var = new mr1((Object) this, (Object) dialog, am3Var.d.b(), ig9Var.b(), (byte) 4);
        bm3Var.U4(true, true);
        if (Utilities.b.nextInt(1000) != 1) {
            mr1Var.run();
            return;
        }
        j28 j28Var = bm3Var.X0;
        if (j28Var == null) {
            xl3 xl3Var2 = am3Var.a;
            j28Var = new j28();
            j28Var.a = new Paint(1);
            Paint paint = new Paint(1);
            j28Var.b = paint;
            j28Var.e = 0L;
            j28Var.f = new RectF();
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(bm.M(2.0f));
            j28Var.c = xl3Var2;
            bm3Var.X0 = j28Var;
        }
        j28Var.d = mr1Var;
        j28Var.h = 0.0f;
        j28Var.g = 0.0f;
        j28Var.e = System.currentTimeMillis();
        j28Var.c.invalidate();
    }
}
