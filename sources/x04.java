// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class x04 implements j84 {
    public final /* synthetic */ a14 a;

    public x04(a14 a14Var) {
        this.a = a14Var;
    }

    @Override // j84
    public final boolean A() {
        return false;
    }

    @Override // j84
    public final long a() {
        return 0L;
    }

    @Override // j84
    public final boolean b() {
        return false;
    }

    @Override // j84
    public final boolean d() {
        return false;
    }

    @Override // j84
    public final int f() {
        return 0;
    }

    @Override // j84
    public final boolean h() {
        return false;
    }

    @Override // j84
    public final void j(int i) {
        a14 a14Var = this.a;
        if (a14Var.b()) {
            a14Var.y = i != 0;
            a14Var.C();
            c5b c5bVar = a14Var.f;
            if (c5bVar != null) {
                c5bVar.K();
            }
        }
    }

    @Override // j84
    public final boolean k() {
        return false;
    }

    @Override // j84
    public final boolean l() {
        u04 u04Var = this.a.a;
        if (u04Var.length() == 0) {
            return false;
        }
        u04Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // j84
    public final void m(String str) {
        u04 u04Var = this.a.a;
        int selectionEnd = u04Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = o24.m(str, u04Var.getPaint().getFontMetricsInt(), false, null, 0);
            u04Var.setText(u04Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            u04Var.setSelection(length, length);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // j84
    public final void n() {
        a14 a14Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, a14Var.P, a14Var.getContext());
        String M0 = oo6.M0(2131751991, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = oo6.M0(2131751992, null);
        alertDialog$Builder.j(oo6.M0(2131752022, null), new tx3(this, (byte) 2));
        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
        e eVar = a14Var.h;
        if (eVar != null) {
            eVar.showDialog(dfVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    @Override // j84
    public final float o() {
        return 0.0f;
    }

    @Override // j84
    public final void p() {
        e eVar = this.a.h;
        if (eVar == null) {
            new w09((e) new hx0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new w09(eVar, 11, false));
        }
    }

    @Override // j84
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        a14 a14Var = this.a;
        u04 u04Var = a14Var.a;
        int selectionEnd = u04Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            ao aoVar = document != null ? new ao(document, u04Var.getPaint().getFontMetricsInt()) : new ao(j, u04Var.getPaint().getFontMetricsInt());
            aoVar.cacheType = a14Var.d.c;
            spannableString.setSpan(aoVar, 0, spannableString.length(), 33);
            u04Var.setText(u04Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            u04Var.setSelection(length, length);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // j84
    public final boolean z() {
        return this.a.y;
    }

    @Override // j84
    public final void t() {
    }

    @Override // j84
    public final void v() {
    }

    @Override // j84
    public final void g(b9e b9eVar) {
    }

    @Override // j84
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // j84
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // j84
    public final void r(int i) {
    }

    @Override // j84
    public final void s(ArrayList arrayList) {
    }

    @Override // j84
    public final void y(long j) {
    }

    @Override // j84
    public final void e(Object obj, Object obj2) {
    }

    @Override // j84
    public final void c(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // j84
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // j84
    public final void x(View view, TLRPC.Document document, String str, Object obj, dh7 dh7Var, boolean z, int i) {
    }
}
