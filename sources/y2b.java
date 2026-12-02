// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y2b implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ ohc c;
    public final /* synthetic */ o51 d;
    public final /* synthetic */ EditTextBoldCursor e;
    public final /* synthetic */ yx0[] f;

    public /* synthetic */ y2b(boolean[] zArr, ohc ohcVar, o51 o51Var, EditTextBoldCursor editTextBoldCursor, yx0[] yx0VarArr) {
        this.b = zArr;
        this.c = ohcVar;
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
        ohc ohcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    o51Var.setLoading(true);
                    ohcVar.a(Long.valueOf(TextUtils.isEmpty(obj) ? 0L : Long.parseLong(obj)), new a3b(editTextBoldCursor, yx0VarArr, (byte) 2));
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    o51Var.setLoading(true);
                    ohcVar.a(0L, new qxa(zArr, editTextBoldCursor, yx0VarArr, (byte) 7));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ y2b(boolean[] zArr, ohc ohcVar, EditTextBoldCursor editTextBoldCursor, o51 o51Var, yx0[] yx0VarArr) {
        this.b = zArr;
        this.c = ohcVar;
        this.e = editTextBoldCursor;
        this.d = o51Var;
        this.f = yx0VarArr;
    }
}
