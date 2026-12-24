// default package

import android.util.SparseIntArray;
import java.util.Calendar;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_updateEmojiStatus;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xn0 implements sz7, ne9, vd {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ xn0(int i, boolean[] zArr, TLRPC.Document document, int i2, boolean[] zArr2, cqc cqcVar) {
        this.a = i;
        this.c = zArr;
        this.d = document;
        this.b = i2;
        this.e = zArr2;
        this.f = cqcVar;
    }

    @Override // sz7
    public final void e(uz7 uz7Var, int i) {
        ej ejVar = (ej) this.c;
        do0 do0Var = (do0) this.d;
        eo0 eo0Var = (eo0) this.e;
        uz7 uz7Var2 = (uz7) this.f;
        try {
            ejVar.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (uz7Var.getTag() != null && uz7Var.getTag().equals("DAY")) {
            if (uz7Var.getValue() == uz7Var.getMinValue()) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(System.currentTimeMillis());
                int i2 = calendar.get(11);
                int i3 = (calendar.get(12) / 5) + 1;
                if (i3 > 11) {
                    if (i2 == 23) {
                        uz7Var.setMinValue(uz7Var.getMinValue() + 1);
                        do0Var.setMinValue(0);
                    } else {
                        do0Var.setMinValue(i2 + 1);
                    }
                    eo0Var.setMinValue(0);
                } else {
                    do0Var.setMinValue(i2);
                    eo0Var.setMinValue(i3);
                }
            } else if (uz7Var.getValue() == uz7Var.getMaxValue()) {
                do0Var.setMaxValue(this.a);
                eo0Var.setMaxValue(Math.min(this.b / 5, 11));
            } else {
                do0Var.setMinValue(0);
                eo0Var.setMinValue(0);
                do0Var.setMaxValue(23);
                eo0Var.setMaxValue(11);
            }
        }
        if (uz7Var.getTag() != null && uz7Var.getTag().equals("HOUR") && uz7Var2.getValue() == uz7Var2.getMinValue()) {
            if (uz7Var.getValue() != uz7Var.getMinValue()) {
                eo0Var.setMinValue(0);
                eo0Var.setMaxValue(11);
                return;
            }
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(System.currentTimeMillis());
            int i4 = (calendar2.get(12) / 5) + 1;
            if (i4 > 11) {
                eo0Var.setMinValue(0);
            } else {
                eo0Var.setMinValue(i4);
            }
        }
    }

    @Override // ne9
    public final void i(pe9 pe9Var, int i) {
        SparseIntArray sparseIntArray = (SparseIntArray) this.c;
        yvc yvcVar = (yvc) this.d;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.e;
        int[] iArr = (int[]) this.f;
        int i2 = this.b + i;
        int i3 = this.a;
        sparseIntArray.put(i3, i2);
        if (yvcVar.getCurrentItem() == i3) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], i2, true);
        }
    }

    @Override // vd
    public final void u(de deVar, int i) {
        boolean[] zArr = (boolean[]) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        boolean[] zArr2 = (boolean[]) this.e;
        cqc cqcVar = (cqc) this.f;
        int i2 = this.a;
        if (!znc.h(i2).p()) {
            new lv8((e) new sna(null), 12, false).show();
            return;
        }
        zArr[0] = true;
        TLMethod_account_updateEmojiStatus tLMethod_account_updateEmojiStatus = new TLMethod_account_updateEmojiStatus();
        TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
        tL_emojiStatus.document_id = document.id;
        int i3 = this.b;
        if (i3 > 0) {
            tL_emojiStatus.flags |= 1;
            tL_emojiStatus.until = ConnectionsManager.getInstance(i2).getCurrentTime() + i3;
        }
        tLMethod_account_updateEmojiStatus.emoji_status = tL_emojiStatus;
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_updateEmojiStatus, new fi(zArr2, cqcVar, i2, tLMethod_account_updateEmojiStatus, (byte) 8));
    }

    public /* synthetic */ xn0(ej ejVar, do0 do0Var, eo0 eo0Var, int i, int i2, uz7 uz7Var) {
        this.c = ejVar;
        this.d = do0Var;
        this.e = eo0Var;
        this.a = i;
        this.b = i2;
        this.f = uz7Var;
    }

    public /* synthetic */ xn0(SparseIntArray sparseIntArray, int i, int i2, yvc yvcVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.c = sparseIntArray;
        this.a = i;
        this.b = i2;
        this.d = yvcVar;
        this.e = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.f = iArr;
    }
}
