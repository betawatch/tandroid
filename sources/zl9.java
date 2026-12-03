// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class zl9 implements s34 {
    public final /* synthetic */ gm9 a;

    public zl9(gm9 gm9Var) {
        this.a = gm9Var;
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
        ml9 focusedEditTextOrNull;
        gm9 gm9Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = gm9Var.Q.getFocusedEditTextOrNull()) != null) {
            gm9Var.S0 = focusedEditTextOrNull;
            gm9Var.T0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        boolean z = i != 0;
        gm9Var.D0 = z;
        gm9Var.b0(z);
    }

    @Override // s34
    public final boolean k() {
        return false;
    }

    @Override // s34
    public final boolean l() {
        ml9 t0 = this.a.t0();
        if (t0 == null || t0.length() == 0) {
            return false;
        }
        t0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // s34
    public final void m(String str) {
        gm9 gm9Var = this.a;
        ml9 t0 = gm9Var.t0();
        if (t0 != null) {
            int u0 = gm9Var.u0(t0);
            try {
                CharSequence m = sx3.m(str, t0.getPaint().getFontMetricsInt(), false, null, 0);
                t0.setText(t0.getText().insert(u0, m));
                int length = u0 + m.length();
                t0.setSelection(length, length);
                if (t0 == gm9Var.S0) {
                    gm9Var.T0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // s34
    public final float o() {
        return 0.0f;
    }

    @Override // s34
    public final void s(ArrayList arrayList) {
        this.a.presentFragment(new StickersActivity(5, arrayList));
    }

    @Override // s34
    public final void v() {
        this.a.presentFragment(new StickersActivity(0, null));
    }

    @Override // s34
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        gm9 gm9Var = this.a;
        ml9 t0 = gm9Var.t0();
        if (t0 != null) {
            int u0 = gm9Var.u0(t0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                om omVar = document != null ? new om(document, t0.getPaint().getFontMetricsInt()) : new om(j, t0.getPaint().getFontMetricsInt());
                omVar.cacheType = dm.f();
                spannableString.setSpan(omVar, 0, spannableString.length(), 33);
                t0.setText(t0.getText().insert(u0, spannableString));
                int length = u0 + spannableString.length();
                t0.setSelection(length, length);
                if (t0 == gm9Var.S0) {
                    gm9Var.T0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // s34
    public final boolean z() {
        return this.a.D0;
    }

    @Override // s34
    public final void n() {
    }

    @Override // s34
    public final void p() {
    }

    @Override // s34
    public final void t() {
    }

    @Override // s34
    public final void g(acc accVar) {
    }

    @Override // s34
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // s34
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // s34
    public final void r(int i) {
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
