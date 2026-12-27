// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class wx9 implements k84 {
    public final /* synthetic */ ey9 a;

    public wx9(ey9 ey9Var) {
        this.a = ey9Var;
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
        ix9 focusedEditTextOrNull;
        ey9 ey9Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = ey9Var.T.getFocusedEditTextOrNull()) != null) {
            ey9Var.V0 = focusedEditTextOrNull;
            ey9Var.W0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        boolean z = i != 0;
        ey9Var.G0 = z;
        ey9Var.j0(z);
    }

    @Override // k84
    public final boolean k() {
        return false;
    }

    @Override // k84
    public final boolean l() {
        ix9 B0 = this.a.B0();
        if (B0 == null || B0.length() == 0) {
            return false;
        }
        B0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // k84
    public final void m(String str) {
        ey9 ey9Var = this.a;
        ix9 B0 = ey9Var.B0();
        if (B0 != null) {
            int C0 = ey9Var.C0(B0);
            try {
                CharSequence m = p24.m(str, B0.getPaint().getFontMetricsInt(), false, null, 0);
                B0.setText(B0.getText().insert(C0, m));
                int length = C0 + m.length();
                B0.setSelection(length, length);
                if (B0 == ey9Var.V0) {
                    ey9Var.W0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // k84
    public final float o() {
        return 0.0f;
    }

    @Override // k84
    public final void s(ArrayList arrayList) {
        this.a.presentFragment(new StickersActivity(5, arrayList));
    }

    @Override // k84
    public final void v() {
        this.a.presentFragment(new StickersActivity(0, null));
    }

    @Override // k84
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        ey9 ey9Var = this.a;
        ix9 B0 = ey9Var.B0();
        if (B0 != null) {
            int C0 = ey9Var.C0(B0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                ao aoVar = document != null ? new ao(document, B0.getPaint().getFontMetricsInt()) : new ao(j, B0.getPaint().getFontMetricsInt());
                aoVar.cacheType = pn.f();
                spannableString.setSpan(aoVar, 0, spannableString.length(), 33);
                B0.setText(B0.getText().insert(C0, spannableString));
                int length = C0 + spannableString.length();
                B0.setSelection(length, length);
                if (B0 == ey9Var.V0) {
                    ey9Var.W0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // k84
    public final boolean z() {
        return this.a.G0;
    }

    @Override // k84
    public final void n() {
    }

    @Override // k84
    public final void p() {
    }

    @Override // k84
    public final void t() {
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
