// default package

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vz3 implements j74 {
    public final /* synthetic */ yz3 a;

    public vz3(yz3 yz3Var) {
        this.a = yz3Var;
    }

    @Override // j74
    public final boolean A() {
        return false;
    }

    @Override // j74
    public final long a() {
        return 0L;
    }

    @Override // j74
    public final boolean b() {
        return false;
    }

    @Override // j74
    public final boolean d() {
        return false;
    }

    @Override // j74
    public final int f() {
        return 0;
    }

    @Override // j74
    public final boolean h() {
        return false;
    }

    @Override // j74
    public final void j(int i) {
        yz3 yz3Var = this.a;
        if (yz3Var.b()) {
            yz3Var.y = i != 0;
            yz3Var.C();
            l4b l4bVar = yz3Var.f;
            if (l4bVar != null) {
                l4bVar.K();
            }
        }
    }

    @Override // j74
    public final boolean k() {
        return false;
    }

    @Override // j74
    public final boolean l() {
        sz3 sz3Var = this.a.a;
        if (sz3Var.length() == 0) {
            return false;
        }
        sz3Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // j74
    public final void m(String str) {
        sz3 sz3Var = this.a.a;
        int selectionEnd = sz3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = m14.m(str, sz3Var.getPaint().getFontMetricsInt(), false, null, 0);
            sz3Var.setText(sz3Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            sz3Var.setSelection(length, length);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // j74
    public final void n() {
        yz3 yz3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yz3Var.P, yz3Var.getContext());
        String M0 = on6.M0(2131752027, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.M0(2131752028, null);
        alertDialog$Builder.j(on6.M0(2131752058, null), new lz2(this, (byte) 29));
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        e eVar = yz3Var.h;
        if (eVar != null) {
            eVar.showDialog(eeVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    @Override // j74
    public final float o() {
        return 0.0f;
    }

    @Override // j74
    public final void p() {
        e eVar = this.a.h;
        if (eVar == null) {
            new m09((e) new nw0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new m09(eVar, 11, false));
        }
    }

    @Override // j74
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        yz3 yz3Var = this.a;
        sz3 sz3Var = yz3Var.a;
        int selectionEnd = sz3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            cn cnVar = document != null ? new cn(document, sz3Var.getPaint().getFontMetricsInt()) : new cn(j, sz3Var.getPaint().getFontMetricsInt());
            cnVar.cacheType = yz3Var.d.c;
            spannableString.setSpan(cnVar, 0, spannableString.length(), 33);
            sz3Var.setText(sz3Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            sz3Var.setSelection(length, length);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // j74
    public final boolean z() {
        return this.a.y;
    }

    @Override // j74
    public final void t() {
    }

    @Override // j74
    public final void v() {
    }

    @Override // j74
    public final void g(epc epcVar) {
    }

    @Override // j74
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // j74
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override // j74
    public final void r(int i) {
    }

    @Override // j74
    public final void s(ArrayList arrayList) {
    }

    @Override // j74
    public final void y(long j) {
    }

    @Override // j74
    public final void e(Object obj, Object obj2) {
    }

    @Override // j74
    public final void c(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // j74
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override // j74
    public final void x(View view, TLRPC.Document document, String str, Object obj, qg7 qg7Var, boolean z, int i) {
    }
}
