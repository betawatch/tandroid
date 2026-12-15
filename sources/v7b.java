// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v7b implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ vmc c;
    public final /* synthetic */ o61 d;
    public final /* synthetic */ EditTextBoldCursor e;
    public final /* synthetic */ vy0[] f;

    public /* synthetic */ v7b(boolean[] zArr, vmc vmcVar, o61 o61Var, EditTextBoldCursor editTextBoldCursor, vy0[] vy0VarArr) {
        this.b = zArr;
        this.c = vmcVar;
        this.d = o61Var;
        this.e = editTextBoldCursor;
        this.f = vy0VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        vy0[] vy0VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        o61 o61Var = this.d;
        vmc vmcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    o61Var.setLoading(true);
                    vmcVar.a(Long.valueOf(TextUtils.isEmpty(obj) ? 0L : Long.parseLong(obj)), new x7b(editTextBoldCursor, vy0VarArr, (byte) 2));
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    o61Var.setLoading(true);
                    vmcVar.a(0L, new mza(zArr, editTextBoldCursor, vy0VarArr, (byte) 12));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ v7b(boolean[] zArr, vmc vmcVar, EditTextBoldCursor editTextBoldCursor, o61 o61Var, vy0[] vy0VarArr) {
        this.b = zArr;
        this.c = vmcVar;
        this.e = editTextBoldCursor;
        this.d = o61Var;
        this.f = vy0VarArr;
    }
}
