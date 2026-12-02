// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class v82 implements x24 {
    public final /* synthetic */ w82 a;

    public v82(w82 w82Var) {
        this.a = w82Var;
    }

    @Override // x24
    public final boolean A() {
        return false;
    }

    @Override // x24
    public final long a() {
        return 0L;
    }

    @Override // x24
    public final boolean b() {
        return false;
    }

    @Override // x24
    public final boolean c() {
        return false;
    }

    @Override // x24
    public final int f() {
        return 0;
    }

    @Override // x24
    public final boolean h() {
        return false;
    }

    @Override // x24
    public final void j(int i) {
        xk9 focusedEditTextOrNull;
        w82 w82Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = w82Var.K.getFocusedEditTextOrNull()) != null) {
            w82Var.R = focusedEditTextOrNull;
            w82Var.S = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        w82Var.P = i != 0;
        w82Var.j0();
    }

    @Override // x24
    public final boolean k() {
        return false;
    }

    @Override // x24
    public final boolean l() {
        xk9 m0 = this.a.m0();
        if (m0 == null || m0.length() == 0) {
            return false;
        }
        m0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // x24
    public final void m(String str) {
        w82 w82Var = this.a;
        xk9 m0 = w82Var.m0();
        if (m0 != null) {
            int n0 = w82Var.n0(m0);
            try {
                CharSequence m = yw3.m(str, m0.getPaint().getFontMetricsInt(), false, null, 0);
                m0.setText(m0.getText().insert(n0, m));
                int length = n0 + m.length();
                m0.setSelection(length, length);
                if (m0 == w82Var.R) {
                    w82Var.S = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // x24
    public final float o() {
        return 0.0f;
    }

    @Override // x24
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        w82 w82Var = this.a;
        xk9 m0 = w82Var.m0();
        if (m0 != null) {
            int n0 = w82Var.n0(m0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                gm gmVar = document != null ? new gm(document, m0.getPaint().getFontMetricsInt()) : new gm(j, m0.getPaint().getFontMetricsInt());
                gmVar.cacheType = vl.f();
                spannableString.setSpan(gmVar, 0, spannableString.length(), 33);
                m0.setText(m0.getText().insert(n0, spannableString));
                int length = n0 + spannableString.length();
                m0.setSelection(length, length);
                if (m0 == w82Var.R) {
                    w82Var.S = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // x24
    public final boolean z() {
        return this.a.P;
    }

    @Override // x24
    public final void n() {
    }

    @Override // x24
    public final void p() {
    }

    @Override // x24
    public final void t() {
    }

    @Override // x24
    public final void v() {
    }

    @Override // x24
    public final void g(ibc ibcVar) {
    }

    @Override // x24
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // x24
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // x24
    public final void r(int i) {
    }

    @Override // x24
    public final void s(ArrayList arrayList) {
    }

    @Override // x24
    public final void y(long j) {
    }

    @Override // x24
    public final void e(Object obj, Object obj2) {
    }

    @Override // x24
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // x24
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // x24
    public final void x(View view, TLRPC.Document document, String str, Object obj, v77 v77Var, boolean z, int i) {
    }
}
