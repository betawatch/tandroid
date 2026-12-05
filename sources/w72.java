// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class w72 implements t34 {
    public final /* synthetic */ o82 a;

    public w72(o82 o82Var) {
        this.a = o82Var;
    }

    @Override // t34
    public final boolean A() {
        return false;
    }

    @Override // t34
    public final long a() {
        return 0L;
    }

    @Override // t34
    public final boolean b() {
        return false;
    }

    @Override // t34
    public final boolean c() {
        return false;
    }

    @Override // t34
    public final int f() {
        return 0;
    }

    @Override // t34
    public final boolean h() {
        return false;
    }

    @Override // t34
    public final void j(int i) {
        boolean z = i != 0;
        o82 o82Var = this.a;
        o82Var.t1 = z;
        o82Var.d.y2.requestLayout();
    }

    @Override // t34
    public final boolean k() {
        return false;
    }

    @Override // t34
    public final boolean l() {
        EditTextBoldCursor editField;
        mo8 mo8Var = this.a.s1;
        if (mo8Var == null || (editField = mo8Var.getEditField()) == null) {
            return false;
        }
        editField.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // t34
    public final void m(String str) {
        EditTextBoldCursor editField;
        mo8 mo8Var = this.a.s1;
        if (mo8Var == null || (editField = mo8Var.getEditField()) == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = ux3.m(str, editField.getPaint().getFontMetricsInt(), false, null, 0);
            editField.setText(editField.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // t34
    public final void n() {
        o82 o82Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, o82Var.c, o82Var.getContext());
        String M0 = ag6.M0(2131752025, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = ag6.M0(2131752026, null);
        alertDialog$Builder.j(ag6.M0(2131752056, null), new se1(this, (byte) 19));
        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
        alertDialog$Builder.o();
    }

    @Override // t34
    public final float o() {
        return 0.0f;
    }

    @Override // t34
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        EditTextBoldCursor editField;
        mo8 mo8Var = this.a.s1;
        if (mo8Var == null || (editField = mo8Var.getEditField()) == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            pm pmVar = document != null ? new pm(document, editField.getPaint().getFontMetricsInt()) : new pm(j, editField.getPaint().getFontMetricsInt());
            pmVar.cacheType = 3;
            spannableString.setSpan(pmVar, 0, spannableString.length(), 33);
            editField.setText(editField.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // t34
    public final boolean z() {
        return this.a.t1;
    }

    @Override // t34
    public final void g(qdc qdcVar) {
    }

    @Override // t34
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // t34
    public final void p() {
    }

    @Override // t34
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // t34
    public final void r(int i) {
    }

    @Override // t34
    public final void s(ArrayList arrayList) {
    }

    @Override // t34
    public final void t() {
    }

    @Override // t34
    public final void v() {
    }

    @Override // t34
    public final void y(long j) {
    }

    @Override // t34
    public final void e(Object obj, Object obj2) {
    }

    @Override // t34
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // t34
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // t34
    public final void x(View view, TLRPC.Document document, String str, Object obj, a97 a97Var, boolean z, int i) {
    }
}
