// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class w7b implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ nbf c;
    public final /* synthetic */ w61 d;
    public final /* synthetic */ EditTextBoldCursor e;
    public final /* synthetic */ dz0[] f;

    public /* synthetic */ w7b(boolean[] zArr, nbf nbfVar, w61 w61Var, EditTextBoldCursor editTextBoldCursor, dz0[] dz0VarArr) {
        this.b = zArr;
        this.c = nbfVar;
        this.d = w61Var;
        this.e = editTextBoldCursor;
        this.f = dz0VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        dz0[] dz0VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        w61 w61Var = this.d;
        nbf nbfVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    w61Var.setLoading(true);
                    nbfVar.a(Long.valueOf(TextUtils.isEmpty(obj) ? 0L : Long.parseLong(obj)), new y7b(editTextBoldCursor, dz0VarArr, (byte) 2));
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    w61Var.setLoading(true);
                    nbfVar.a(0L, new uka(zArr, editTextBoldCursor, dz0VarArr, (byte) 23));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ w7b(boolean[] zArr, nbf nbfVar, EditTextBoldCursor editTextBoldCursor, w61 w61Var, dz0[] dz0VarArr) {
        this.b = zArr;
        this.c = nbfVar;
        this.e = editTextBoldCursor;
        this.d = w61Var;
        this.f = dz0VarArr;
    }
}
