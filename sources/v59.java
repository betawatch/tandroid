// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class v59 implements TextView.OnEditorActionListener {
    public final /* synthetic */ q51 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ b69 c;
    public final /* synthetic */ TextView d;
    public final /* synthetic */ qv0 e;
    public final /* synthetic */ yjf f;
    public final /* synthetic */ bf[] g;
    public final /* synthetic */ View h;

    public v59(q51 q51Var, int i, b69 b69Var, TextView textView, qv0 qv0Var, yjf yjfVar, bf[] bfVarArr, View view) {
        this.a = q51Var;
        this.b = i;
        this.c = b69Var;
        this.d = textView;
        this.e = qv0Var;
        this.f = yjfVar;
        this.g = bfVarArr;
        this.h = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        q51 q51Var = this.a;
        String obj = q51Var.getText().toString();
        if (obj.length() <= 0 || obj.length() > 32) {
            pm.E3(q51Var);
            return true;
        }
        c69 f = c69.f(this.b);
        b69 b69Var = this.c;
        int i2 = b69Var == null ? -1 : b69Var.a;
        b69 d = f.d(obj);
        if (d != null && d.a != i2) {
            pm.E3(q51Var);
            this.d.setText(rf6.M0(2131752605, null));
            this.e.a(Boolean.TRUE);
            return true;
        }
        this.f.a(obj);
        bf[] bfVarArr = this.g;
        bf bfVar = bfVarArr[0];
        if (bfVar != null) {
            bfVar.dismiss();
        }
        if (bfVarArr[0] == y59.f) {
            y59.f = null;
        }
        View view = this.h;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
