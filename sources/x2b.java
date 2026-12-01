// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x2b implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ lhc c;
    public final /* synthetic */ o51 d;
    public final /* synthetic */ EditTextBoldCursor e;
    public final /* synthetic */ yx0[] f;

    public /* synthetic */ x2b(boolean[] zArr, lhc lhcVar, o51 o51Var, EditTextBoldCursor editTextBoldCursor, yx0[] yx0VarArr) {
        this.b = zArr;
        this.c = lhcVar;
        this.d = o51Var;
        this.e = editTextBoldCursor;
        this.f = yx0VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        yx0[] yx0VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        o51 o51Var = this.d;
        lhc lhcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    o51Var.setLoading(true);
                    lhcVar.a(Long.valueOf(TextUtils.isEmpty(obj) ? 0L : Long.parseLong(obj)), new z2b(editTextBoldCursor, yx0VarArr, (byte) 2));
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    o51Var.setLoading(true);
                    lhcVar.a(0L, new pxa(zArr, editTextBoldCursor, yx0VarArr, (byte) 6));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ x2b(boolean[] zArr, lhc lhcVar, EditTextBoldCursor editTextBoldCursor, o51 o51Var, yx0[] yx0VarArr) {
        this.b = zArr;
        this.c = lhcVar;
        this.e = editTextBoldCursor;
        this.d = o51Var;
        this.f = yx0VarArr;
    }
}
