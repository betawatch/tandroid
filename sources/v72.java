// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class v72 implements v44 {
    public final /* synthetic */ o82 a;

    public v72(o82 o82Var) {
        this.a = o82Var;
    }

    @Override // v44
    public final boolean A() {
        return false;
    }

    @Override // v44
    public final long a() {
        return 0L;
    }

    @Override // v44
    public final boolean b() {
        return false;
    }

    @Override // v44
    public final int d() {
        return 0;
    }

    @Override // v44
    public final boolean e() {
        return false;
    }

    @Override // v44
    public final boolean g() {
        return false;
    }

    @Override // v44
    public final void h(int i) {
        boolean z = i != 0;
        o82 o82Var = this.a;
        o82Var.w1 = z;
        o82Var.d.B2.requestLayout();
    }

    @Override // v44
    public final boolean i() {
        return false;
    }

    @Override // v44
    public final boolean j() {
        EditTextBoldCursor editField;
        lq8 lq8Var = this.a.v1;
        if (lq8Var == null || (editField = lq8Var.getEditField()) == null) {
            return false;
        }
        editField.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // v44
    public final void k(String str) {
        EditTextBoldCursor editField;
        lq8 lq8Var = this.a.v1;
        if (lq8Var == null || (editField = lq8Var.getEditField()) == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = nz3.m(str, editField.getPaint().getFontMetricsInt(), false, null, 0);
            editField.setText(editField.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // v44
    public final void n() {
        o82 o82Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, o82Var.c, o82Var.getContext());
        String M0 = ki6.M0(2131751991, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(2131751992, null);
        alertDialog$Builder.j(ki6.M0(2131752022, null), new ld1(this, (byte) 20));
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        alertDialog$Builder.o();
    }

    @Override // v44
    public final float o() {
        return 0.0f;
    }

    @Override // v44
    public final void v(long j, TLRPC.Document document, String str, boolean z) {
        EditTextBoldCursor editField;
        lq8 lq8Var = this.a.v1;
        if (lq8Var == null || (editField = lq8Var.getEditField()) == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            nn nnVar = document != null ? new nn(document, editField.getPaint().getFontMetricsInt()) : new nn(j, editField.getPaint().getFontMetricsInt());
            nnVar.cacheType = 3;
            spannableString.setSpan(nnVar, 0, spannableString.length(), 33);
            editField.setText(editField.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // v44
    public final boolean y() {
        return this.a.w1;
    }

    @Override // v44
    public final void p() {
    }

    @Override // v44
    public final void s() {
    }

    @Override // v44
    public final void u() {
    }

    @Override // v44
    public final void f(g1f g1fVar) {
    }

    @Override // v44
    public final void m(rrc rrcVar) {
    }

    @Override // v44
    public final void q(int i) {
    }

    @Override // v44
    public final void r(ArrayList arrayList) {
    }

    @Override // v44
    public final void x(long j) {
    }

    @Override // v44
    public final void z(rrc rrcVar) {
    }

    @Override // v44
    public final void c(Object obj, Object obj2) {
    }

    @Override // v44
    public final void l(TLRPC.StickerSet stickerSet, x7c x7cVar, boolean z) {
    }

    @Override // v44
    public final void t(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // v44
    public final void w(View view, TLRPC.Document document, String str, Object obj, sa7 sa7Var, boolean z, int i) {
    }
}
