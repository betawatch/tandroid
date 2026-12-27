// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class xw9 implements j84 {
    public final /* synthetic */ fx9 a;

    public xw9(fx9 fx9Var) {
        this.a = fx9Var;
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
        jw9 focusedEditTextOrNull;
        fx9 fx9Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = fx9Var.T.getFocusedEditTextOrNull()) != null) {
            fx9Var.V0 = focusedEditTextOrNull;
            fx9Var.W0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        boolean z = i != 0;
        fx9Var.G0 = z;
        fx9Var.j0(z);
    }

    @Override // j84
    public final boolean k() {
        return false;
    }

    @Override // j84
    public final boolean l() {
        jw9 B0 = this.a.B0();
        if (B0 == null || B0.length() == 0) {
            return false;
        }
        B0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // j84
    public final void m(String str) {
        fx9 fx9Var = this.a;
        jw9 B0 = fx9Var.B0();
        if (B0 != null) {
            int C0 = fx9Var.C0(B0);
            try {
                CharSequence m = o24.m(str, B0.getPaint().getFontMetricsInt(), false, null, 0);
                B0.setText(B0.getText().insert(C0, m));
                int length = C0 + m.length();
                B0.setSelection(length, length);
                if (B0 == fx9Var.V0) {
                    fx9Var.W0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // j84
    public final float o() {
        return 0.0f;
    }

    @Override // j84
    public final void s(ArrayList arrayList) {
        this.a.presentFragment(new StickersActivity(5, arrayList));
    }

    @Override // j84
    public final void v() {
        this.a.presentFragment(new StickersActivity(0, null));
    }

    @Override // j84
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        fx9 fx9Var = this.a;
        jw9 B0 = fx9Var.B0();
        if (B0 != null) {
            int C0 = fx9Var.C0(B0);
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
                if (B0 == fx9Var.V0) {
                    fx9Var.W0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // j84
    public final boolean z() {
        return this.a.G0;
    }

    @Override // j84
    public final void n() {
    }

    @Override // j84
    public final void p() {
    }

    @Override // j84
    public final void t() {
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
