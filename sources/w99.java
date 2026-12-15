// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class w99 implements TextView.OnEditorActionListener {
    public final /* synthetic */ s52 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ca9 c;
    public final /* synthetic */ TextView d;
    public final /* synthetic */ tv0 e;
    public final /* synthetic */ xmc f;
    public final /* synthetic */ de[] g;
    public final /* synthetic */ View h;

    public w99(s52 s52Var, int i, ca9 ca9Var, TextView textView, tv0 tv0Var, xmc xmcVar, de[] deVarArr, View view) {
        this.a = s52Var;
        this.b = i;
        this.c = ca9Var;
        this.d = textView;
        this.e = tv0Var;
        this.f = xmcVar;
        this.g = deVarArr;
        this.h = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        s52 s52Var = this.a;
        String obj = s52Var.getText().toString();
        if (obj.length() <= 0 || obj.length() > 32) {
            bm.C3(s52Var);
            return true;
        }
        da9 f = da9.f(this.b);
        ca9 ca9Var = this.c;
        int i2 = ca9Var == null ? -1 : ca9Var.a;
        ca9 d = f.d(obj);
        if (d != null && d.a != i2) {
            bm.C3(s52Var);
            this.d.setText(hi6.M0(2131752637, null));
            this.e.a(Boolean.TRUE);
            return true;
        }
        this.f.a(obj);
        de[] deVarArr = this.g;
        de deVar = deVarArr[0];
        if (deVar != null) {
            deVar.dismiss();
        }
        if (deVarArr[0] == z99.f) {
            z99.f = null;
        }
        View view = this.h;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
