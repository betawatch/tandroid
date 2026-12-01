// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ EditTextBoldCursor b;
    public final /* synthetic */ yx0[] c;

    public /* synthetic */ z2b(yx0[] yx0VarArr, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 0;
        this.c = yx0VarArr;
        this.b = editTextBoldCursor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yx0[] yx0VarArr = this.c;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                yx0VarArr[0].r0(true);
                editTextBoldCursor.requestFocus();
                gl.d3(new l(editTextBoldCursor, (byte) 6));
                break;
            case 1:
                gl.u1(editTextBoldCursor);
                yx0VarArr[0].dismiss();
                break;
            default:
                gl.u1(editTextBoldCursor);
                yx0VarArr[0].dismiss();
                break;
        }
    }

    public /* synthetic */ z2b(EditTextBoldCursor editTextBoldCursor, yx0[] yx0VarArr, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
        this.c = yx0VarArr;
    }
}
