// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class x99 implements TextView.OnEditorActionListener {
    public final /* synthetic */ s52 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ da9 c;
    public final /* synthetic */ TextView d;
    public final /* synthetic */ tv0 e;
    public final /* synthetic */ zmc f;
    public final /* synthetic */ de[] g;
    public final /* synthetic */ View h;

    public x99(s52 s52Var, int i, da9 da9Var, TextView textView, tv0 tv0Var, zmc zmcVar, de[] deVarArr, View view) {
        this.a = s52Var;
        this.b = i;
        this.c = da9Var;
        this.d = textView;
        this.e = tv0Var;
        this.f = zmcVar;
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
        ea9 f = ea9.f(this.b);
        da9 da9Var = this.c;
        int i2 = da9Var == null ? -1 : da9Var.a;
        da9 d = f.d(obj);
        if (d != null && d.a != i2) {
            bm.C3(s52Var);
            this.d.setText(ii6.M0(2131752637, null));
            this.e.a(Boolean.TRUE);
            return true;
        }
        this.f.a(obj);
        de[] deVarArr = this.g;
        de deVar = deVarArr[0];
        if (deVar != null) {
            deVar.dismiss();
        }
        if (deVarArr[0] == aa9.f) {
            aa9.f = null;
        }
        View view = this.h;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
