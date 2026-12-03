// default package

import android.app.Activity;
import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vm8 implements s34 {
    public final /* synthetic */ bn8 a;

    public vm8(bn8 bn8Var) {
        this.a = bn8Var;
    }

    @Override // s34
    public final boolean A() {
        return false;
    }

    @Override // s34
    public final long a() {
        return 0L;
    }

    @Override // s34
    public final boolean b() {
        return false;
    }

    @Override // s34
    public final boolean c() {
        return false;
    }

    @Override // s34
    public final int f() {
        return 0;
    }

    @Override // s34
    public final boolean h() {
        return false;
    }

    @Override // s34
    public final void j(int i) {
        boolean z = i != 0;
        bn8 bn8Var = this.a;
        bn8Var.C0 = z;
        bn8Var.e.requestLayout();
    }

    @Override // s34
    public final boolean k() {
        return false;
    }

    @Override // s34
    public final boolean l() {
        EditTextBoldCursor editField = this.a.c0.getEditField();
        if (editField == null) {
            return false;
        }
        editField.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // s34
    public final void m(String str) {
        EditTextBoldCursor editField = this.a.c0.getEditField();
        if (editField == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = sx3.m(str, editField.getPaint().getFontMetricsInt(), false, null, 0);
            editField.setText(editField.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // s34
    public final void n() {
        rtb rtbVar;
        bn8 bn8Var = this.a;
        Activity parentActivity = bn8Var.getParentActivity();
        rtbVar = ((e) bn8Var).resourceProvider;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, parentActivity);
        String M0 = of6.M0(2131752025, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = of6.M0(2131752026, null);
        alertDialog$Builder.j(of6.M0(2131752056, null), new h48(this, (byte) 10));
        alertDialog$Builder.g(of6.M0(2131752562, null), null);
        alertDialog$Builder.o();
    }

    @Override // s34
    public final float o() {
        return 0.0f;
    }

    @Override // s34
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        bn8 bn8Var = this.a;
        EditTextBoldCursor editField = bn8Var.c0.getEditField();
        if (editField == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            om omVar = document != null ? new om(document, editField.getPaint().getFontMetricsInt()) : new om(j, editField.getPaint().getFontMetricsInt());
            omVar.cacheType = bn8Var.S.c;
            spannableString.setSpan(omVar, 0, spannableString.length(), 33);
            editField.setText(editField.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // s34
    public final boolean z() {
        return this.a.C0;
    }

    @Override // s34
    public final void g(acc accVar) {
    }

    @Override // s34
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // s34
    public final void p() {
    }

    @Override // s34
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // s34
    public final void r(int i) {
    }

    @Override // s34
    public final void s(ArrayList arrayList) {
    }

    @Override // s34
    public final void t() {
    }

    @Override // s34
    public final void v() {
    }

    @Override // s34
    public final void y(long j) {
    }

    @Override // s34
    public final void e(Object obj, Object obj2) {
    }

    @Override // s34
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // s34
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // s34
    public final void x(View view, TLRPC.Document document, String str, Object obj, o87 o87Var, boolean z, int i) {
    }
}
