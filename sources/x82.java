// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class x82 implements u24 {
    public final /* synthetic */ y82 a;

    public x82(y82 y82Var) {
        this.a = y82Var;
    }

    @Override // u24
    public final boolean A() {
        return false;
    }

    @Override // u24
    public final long a() {
        return 0L;
    }

    @Override // u24
    public final boolean b() {
        return false;
    }

    @Override // u24
    public final boolean c() {
        return false;
    }

    @Override // u24
    public final int f() {
        return 0;
    }

    @Override // u24
    public final boolean h() {
        return false;
    }

    @Override // u24
    public final void j(int i) {
        vi9 focusedEditTextOrNull;
        y82 y82Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = y82Var.r.getFocusedEditTextOrNull()) != null) {
            y82Var.G = focusedEditTextOrNull;
            y82Var.H = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        y82Var.E = i != 0;
        y82Var.R();
    }

    @Override // u24
    public final boolean k() {
        return false;
    }

    @Override // u24
    public final boolean l() {
        vi9 U = this.a.U();
        if (U == null || U.length() == 0) {
            return false;
        }
        U.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // u24
    public final void m(String str) {
        y82 y82Var = this.a;
        vi9 U = y82Var.U();
        if (U != null) {
            int V = y82Var.V(U);
            try {
                CharSequence m = uw3.m(str, U.getPaint().getFontMetricsInt(), false, null, 0);
                U.setText(U.getText().insert(V, m));
                int length = V + m.length();
                U.setSelection(length, length);
                if (U == y82Var.G) {
                    y82Var.H = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // u24
    public final float o() {
        return 0.0f;
    }

    @Override // u24
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        y82 y82Var = this.a;
        vi9 U = y82Var.U();
        if (U != null) {
            int V = y82Var.V(U);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                hn hnVar = document != null ? new hn(document, U.getPaint().getFontMetricsInt()) : new hn(j, U.getPaint().getFontMetricsInt());
                hnVar.cacheType = wm.f();
                spannableString.setSpan(hnVar, 0, spannableString.length(), 33);
                U.setText(U.getText().insert(V, spannableString));
                int length = V + spannableString.length();
                U.setSelection(length, length);
                if (U == y82Var.G) {
                    y82Var.H = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // u24
    public final boolean z() {
        return this.a.E;
    }

    @Override // u24
    public final void n() {
    }

    @Override // u24
    public final void p() {
    }

    @Override // u24
    public final void t() {
    }

    @Override // u24
    public final void v() {
    }

    @Override // u24
    public final void g(e9c e9cVar) {
    }

    @Override // u24
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // u24
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // u24
    public final void r(int i) {
    }

    @Override // u24
    public final void s(ArrayList arrayList) {
    }

    @Override // u24
    public final void y(long j) {
    }

    @Override // u24
    public final void e(Object obj, Object obj2) {
    }

    @Override // u24
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // u24
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // u24
    public final void x(View view, TLRPC.Document document, String str, Object obj, o67 o67Var, boolean z, int i) {
    }
}
