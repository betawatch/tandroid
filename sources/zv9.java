// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zv9 implements TextView.OnEditorActionListener {
    public final /* synthetic */ k51 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ zpc c;
    public final /* synthetic */ bf[] d;
    public final /* synthetic */ View e;

    public zv9(k51 k51Var, int i, zpc zpcVar, bf[] bfVarArr, View view) {
        this.a = k51Var;
        this.b = i;
        this.c = zpcVar;
        this.d = bfVarArr;
        this.e = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        k51 k51Var = this.a;
        String obj = k51Var.getText().toString();
        if (obj.length() > 12) {
            pm.E3(k51Var);
            return true;
        }
        rd7.w1(this.b).B4(a69.e(this.c), obj);
        bf[] bfVarArr = this.d;
        bf bfVar = bfVarArr[0];
        if (bfVar != null) {
            bfVar.dismiss();
        }
        if (bfVarArr[0] == dw9.L) {
            dw9.L = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
