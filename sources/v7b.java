// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v7b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ EditTextBoldCursor b;
    public final /* synthetic */ vy0[] c;

    public /* synthetic */ v7b(vy0[] vy0VarArr, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 0;
        this.c = vy0VarArr;
        this.b = editTextBoldCursor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vy0[] vy0VarArr = this.c;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                vy0VarArr[0].r0(true);
                editTextBoldCursor.requestFocus();
                bm.f3(new l(editTextBoldCursor, (byte) 6));
                break;
            case 1:
                bm.w1(editTextBoldCursor);
                vy0VarArr[0].dismiss();
                break;
            default:
                bm.w1(editTextBoldCursor);
                vy0VarArr[0].dismiss();
                break;
        }
    }

    public /* synthetic */ v7b(EditTextBoldCursor editTextBoldCursor, vy0[] vy0VarArr, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
        this.c = vy0VarArr;
    }
}
