// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class x72 implements o44 {
    public final /* synthetic */ q82 a;

    public x72(q82 q82Var) {
        this.a = q82Var;
    }

    @Override // o44
    public final boolean A() {
        return false;
    }

    @Override // o44
    public final long a() {
        return 0L;
    }

    @Override // o44
    public final boolean b() {
        return false;
    }

    @Override // o44
    public final boolean c() {
        return false;
    }

    @Override // o44
    public final int f() {
        return 0;
    }

    @Override // o44
    public final boolean h() {
        return false;
    }

    @Override // o44
    public final void j(int i) {
        boolean z = i != 0;
        q82 q82Var = this.a;
        q82Var.t1 = z;
        q82Var.d.y2.requestLayout();
    }

    @Override // o44
    public final boolean k() {
        return false;
    }

    @Override // o44
    public final boolean l() {
        EditTextBoldCursor editField;
        ms8 ms8Var = this.a.s1;
        if (ms8Var == null || (editField = ms8Var.getEditField()) == null) {
            return false;
        }
        editField.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // o44
    public final void m(String str) {
        EditTextBoldCursor editField;
        ms8 ms8Var = this.a.s1;
        if (ms8Var == null || (editField = ms8Var.getEditField()) == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = sy3.m(str, editField.getPaint().getFontMetricsInt(), false, null, 0);
            editField.setText(editField.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // o44
    public final void n() {
        q82 q82Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, q82Var.c, q82Var.getContext());
        String M0 = wi6.M0(2131752024, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = wi6.M0(2131752025, null);
        alertDialog$Builder.j(wi6.M0(2131752055, null), new bf1(this, (byte) 18));
        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        alertDialog$Builder.o();
    }

    @Override // o44
    public final float o() {
        return 0.0f;
    }

    @Override // o44
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        EditTextBoldCursor editField;
        ms8 ms8Var = this.a.s1;
        if (ms8Var == null || (editField = ms8Var.getEditField()) == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            bn bnVar = document != null ? new bn(document, editField.getPaint().getFontMetricsInt()) : new bn(j, editField.getPaint().getFontMetricsInt());
            bnVar.cacheType = 3;
            spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
            editField.setText(editField.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // o44
    public final boolean z() {
        return this.a.t1;
    }

    @Override // o44
    public final void p() {
    }

    @Override // o44
    public final void t() {
    }

    @Override // o44
    public final void v() {
    }

    @Override // o44
    public final void g(djc djcVar) {
    }

    @Override // o44
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // o44
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // o44
    public final void r(int i) {
    }

    @Override // o44
    public final void s(ArrayList arrayList) {
    }

    @Override // o44
    public final void y(long j) {
    }

    @Override // o44
    public final void e(Object obj, Object obj2) {
    }

    @Override // o44
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // o44
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // o44
    public final void x(View view, TLRPC.Document document, String str, Object obj, bc7 bc7Var, boolean z, int i) {
    }
}
