// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class v92 implements k84 {
    public final /* synthetic */ oa2 a;

    public v92(oa2 oa2Var) {
        this.a = oa2Var;
    }

    @Override // k84
    public final boolean A() {
        return false;
    }

    @Override // k84
    public final long a() {
        return 0L;
    }

    @Override // k84
    public final boolean b() {
        return false;
    }

    @Override // k84
    public final boolean d() {
        return false;
    }

    @Override // k84
    public final int f() {
        return 0;
    }

    @Override // k84
    public final boolean h() {
        return false;
    }

    @Override // k84
    public final void j(int i) {
        boolean z = i != 0;
        oa2 oa2Var = this.a;
        oa2Var.w1 = z;
        oa2Var.d.B2.requestLayout();
    }

    @Override // k84
    public final boolean k() {
        return false;
    }

    @Override // k84
    public final boolean l() {
        EditTextBoldCursor editField;
        vy8 vy8Var = this.a.v1;
        if (vy8Var == null || (editField = vy8Var.getEditField()) == null) {
            return false;
        }
        editField.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // k84
    public final void m(String str) {
        EditTextBoldCursor editField;
        vy8 vy8Var = this.a.v1;
        if (vy8Var == null || (editField = vy8Var.getEditField()) == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = p24.m(str, editField.getPaint().getFontMetricsInt(), false, null, 0);
            editField.setText(editField.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // k84
    public final void n() {
        oa2 oa2Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, oa2Var.c, oa2Var.getContext());
        String M0 = qo6.M0(2131751991, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(2131751992, null);
        alertDialog$Builder.j(qo6.M0(2131752022, null), new ue1(this, (byte) 20));
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        alertDialog$Builder.o();
    }

    @Override // k84
    public final float o() {
        return 0.0f;
    }

    @Override // k84
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        EditTextBoldCursor editField;
        vy8 vy8Var = this.a.v1;
        if (vy8Var == null || (editField = vy8Var.getEditField()) == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            ao aoVar = document != null ? new ao(document, editField.getPaint().getFontMetricsInt()) : new ao(j, editField.getPaint().getFontMetricsInt());
            aoVar.cacheType = 3;
            spannableString.setSpan(aoVar, 0, spannableString.length(), 33);
            editField.setText(editField.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // k84
    public final boolean z() {
        return this.a.w1;
    }

    @Override // k84
    public final void p() {
    }

    @Override // k84
    public final void t() {
    }

    @Override // k84
    public final void v() {
    }

    @Override // k84
    public final void g(nae naeVar) {
    }

    @Override // k84
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // k84
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // k84
    public final void r(int i) {
    }

    @Override // k84
    public final void s(ArrayList arrayList) {
    }

    @Override // k84
    public final void y(long j) {
    }

    @Override // k84
    public final void e(Object obj, Object obj2) {
    }

    @Override // k84
    public final void c(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // k84
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // k84
    public final void x(View view, TLRPC.Document document, String str, Object obj, rh7 rh7Var, boolean z, int i) {
    }
}
