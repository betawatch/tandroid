// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class zi9 implements y14 {
    public final /* synthetic */ gj9 a;

    public zi9(gj9 gj9Var) {
        this.a = gj9Var;
    }

    @Override // y14
    public final boolean A() {
        return false;
    }

    @Override // y14
    public final long a() {
        return 0L;
    }

    @Override // y14
    public final boolean b() {
        return false;
    }

    @Override // y14
    public final boolean c() {
        return false;
    }

    @Override // y14
    public final int f() {
        return 0;
    }

    @Override // y14
    public final boolean h() {
        return false;
    }

    @Override // y14
    public final void j(int i) {
        mi9 focusedEditTextOrNull;
        gj9 gj9Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = gj9Var.Q.getFocusedEditTextOrNull()) != null) {
            gj9Var.S0 = focusedEditTextOrNull;
            gj9Var.T0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        boolean z = i != 0;
        gj9Var.D0 = z;
        gj9Var.Z(z);
    }

    @Override // y14
    public final boolean k() {
        return false;
    }

    @Override // y14
    public final boolean l() {
        mi9 r0 = this.a.r0();
        if (r0 == null || r0.length() == 0) {
            return false;
        }
        r0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // y14
    public final void m(String str) {
        gj9 gj9Var = this.a;
        mi9 r0 = gj9Var.r0();
        if (r0 != null) {
            int s0 = gj9Var.s0(r0);
            try {
                CharSequence m = yv3.m(str, r0.getPaint().getFontMetricsInt(), false, null, 0);
                r0.setText(r0.getText().insert(s0, m));
                int length = s0 + m.length();
                r0.setSelection(length, length);
                if (r0 == gj9Var.S0) {
                    gj9Var.T0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // y14
    public final float o() {
        return 0.0f;
    }

    @Override // y14
    public final void s(ArrayList arrayList) {
        this.a.presentFragment(new StickersActivity(5, arrayList));
    }

    @Override // y14
    public final void v() {
        this.a.presentFragment(new StickersActivity(0, null));
    }

    @Override // y14
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        gj9 gj9Var = this.a;
        mi9 r0 = gj9Var.r0();
        if (r0 != null) {
            int s0 = gj9Var.s0(r0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                gm gmVar = document != null ? new gm(document, r0.getPaint().getFontMetricsInt()) : new gm(j, r0.getPaint().getFontMetricsInt());
                gmVar.cacheType = vl.f();
                spannableString.setSpan(gmVar, 0, spannableString.length(), 33);
                r0.setText(r0.getText().insert(s0, spannableString));
                int length = s0 + spannableString.length();
                r0.setSelection(length, length);
                if (r0 == gj9Var.S0) {
                    gj9Var.T0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // y14
    public final boolean z() {
        return this.a.D0;
    }

    @Override // y14
    public final void n() {
    }

    @Override // y14
    public final void p() {
    }

    @Override // y14
    public final void t() {
    }

    @Override // y14
    public final void g(t8c t8cVar) {
    }

    @Override // y14
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // y14
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // y14
    public final void r(int i) {
    }

    @Override // y14
    public final void y(long j) {
    }

    @Override // y14
    public final void e(Object obj, Object obj2) {
    }

    @Override // y14
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // y14
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // y14
    public final void x(View view, TLRPC.Document document, String str, Object obj, u57 u57Var, boolean z, int i) {
    }
}
