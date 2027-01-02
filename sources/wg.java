// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wg implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ bf[] c;
    public final /* synthetic */ View d;
    public final /* synthetic */ EditTextBoldCursor e;
    public final /* synthetic */ Object f;

    public /* synthetic */ wg(EditTextBoldCursor editTextBoldCursor, int i, Object obj, bf[] bfVarArr, View view, byte b) {
        this.a = b;
        this.e = editTextBoldCursor;
        this.b = i;
        this.f = obj;
        this.c = bfVarArr;
        this.d = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        View view = this.d;
        bf[] bfVarArr = this.c;
        Object obj = this.f;
        int i2 = this.b;
        EditTextBoldCursor editTextBoldCursor = this.e;
        switch (b) {
            case 0:
                rk rkVar = (rk) editTextBoldCursor;
                fg7 fg7Var = (fg7) obj;
                if (i == 6) {
                    String obj2 = rkVar.getText().toString();
                    if (obj2.length() > i2) {
                        pm.E3(rkVar);
                    } else {
                        fg7Var.a(obj2);
                        bf bfVar = bfVarArr[0];
                        if (bfVar != null) {
                            bfVar.dismiss();
                        }
                        if (view != null) {
                            view.requestFocus();
                        }
                    }
                    break;
                }
                break;
            default:
                k51 k51Var = (k51) editTextBoldCursor;
                cib cibVar = (cib) obj;
                if (i == 6) {
                    String obj3 = k51Var.getText().toString();
                    if (obj3.length() > 32) {
                        pm.E3(k51Var);
                    } else {
                        r51 d = r51.d(i2);
                        cib c = d.c(cibVar.link);
                        if (c != null) {
                            dyb dybVar = new dyb();
                            dybVar.message = c.message;
                            dybVar.entities = c.entities;
                            dybVar.title = obj3;
                            d.b(c, dybVar, null);
                        }
                        bf bfVar2 = bfVarArr[0];
                        if (bfVar2 != null) {
                            bfVar2.dismiss();
                        }
                        if (bfVarArr[0] == n51.f) {
                            n51.f = null;
                        }
                        if (view != null) {
                            view.requestFocus();
                        }
                    }
                    break;
                }
                break;
        }
        return false;
    }
}
