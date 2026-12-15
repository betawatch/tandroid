// default package

import android.util.SparseIntArray;
import java.util.Calendar;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zn0 implements my7, oc9, vd {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ zn0(int i, boolean[] zArr, TLRPC.Document document, int i2, boolean[] zArr2, xmc xmcVar) {
        this.a = i;
        this.c = zArr;
        this.d = document;
        this.b = i2;
        this.e = zArr2;
        this.f = xmcVar;
    }

    @Override // oc9
    public final void f(qc9 qc9Var, int i) {
        SparseIntArray sparseIntArray = (SparseIntArray) this.c;
        nsc nscVar = (nsc) this.d;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.e;
        int[] iArr = (int[]) this.f;
        int i2 = this.b + i;
        int i3 = this.a;
        sparseIntArray.put(i3, i2);
        if (nscVar.getCurrentItem() == i3) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], i2, true);
        }
    }

    @Override // my7
    public final void k(oy7 oy7Var, int i) {
        ej ejVar = (ej) this.c;
        fo0 fo0Var = (fo0) this.d;
        go0 go0Var = (go0) this.e;
        oy7 oy7Var2 = (oy7) this.f;
        try {
            ejVar.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (oy7Var.getTag() != null && oy7Var.getTag().equals("DAY")) {
            if (oy7Var.getValue() == oy7Var.getMinValue()) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(System.currentTimeMillis());
                int i2 = calendar.get(11);
                int i3 = (calendar.get(12) / 5) + 1;
                if (i3 > 11) {
                    if (i2 == 23) {
                        oy7Var.setMinValue(oy7Var.getMinValue() + 1);
                        fo0Var.setMinValue(0);
                    } else {
                        fo0Var.setMinValue(i2 + 1);
                    }
                    go0Var.setMinValue(0);
                } else {
                    fo0Var.setMinValue(i2);
                    go0Var.setMinValue(i3);
                }
            } else if (oy7Var.getValue() == oy7Var.getMaxValue()) {
                fo0Var.setMaxValue(this.a);
                go0Var.setMaxValue(Math.min(this.b / 5, 11));
            } else {
                fo0Var.setMinValue(0);
                go0Var.setMinValue(0);
                fo0Var.setMaxValue(23);
                go0Var.setMaxValue(11);
            }
        }
        if (oy7Var.getTag() != null && oy7Var.getTag().equals("HOUR") && oy7Var2.getValue() == oy7Var2.getMinValue()) {
            if (oy7Var.getValue() != oy7Var.getMinValue()) {
                go0Var.setMinValue(0);
                go0Var.setMaxValue(11);
                return;
            }
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(System.currentTimeMillis());
            int i4 = (calendar2.get(12) / 5) + 1;
            if (i4 > 11) {
                go0Var.setMinValue(0);
            } else {
                go0Var.setMinValue(i4);
            }
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        boolean[] zArr = (boolean[]) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        boolean[] zArr2 = (boolean[]) this.e;
        xmc xmcVar = (xmc) this.f;
        int i2 = this.a;
        if (!dlc.h(i2).p()) {
            new rt8((e) new rla(null), 12, false).show();
            return;
        }
        zArr[0] = true;
        TL_account.updateEmojiStatus updateemojistatus = new TL_account.updateEmojiStatus();
        TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
        tL_emojiStatus.document_id = document.id;
        int i3 = this.b;
        if (i3 > 0) {
            tL_emojiStatus.flags |= 1;
            tL_emojiStatus.until = ConnectionsManager.getInstance(i2).getCurrentTime() + i3;
        }
        updateemojistatus.emoji_status = tL_emojiStatus;
        ConnectionsManager.getInstance(i2).sendRequest(updateemojistatus, new fi(zArr2, xmcVar, i2, updateemojistatus, (byte) 8));
    }

    public /* synthetic */ zn0(ej ejVar, fo0 fo0Var, go0 go0Var, int i, int i2, oy7 oy7Var) {
        this.c = ejVar;
        this.d = fo0Var;
        this.e = go0Var;
        this.a = i;
        this.b = i2;
        this.f = oy7Var;
    }

    public /* synthetic */ zn0(SparseIntArray sparseIntArray, int i, int i2, nsc nscVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.c = sparseIntArray;
        this.a = i;
        this.b = i2;
        this.d = nscVar;
        this.e = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.f = iArr;
    }
}
