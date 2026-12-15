// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x7b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ EditTextBoldCursor b;
    public final /* synthetic */ vy0[] c;

    public /* synthetic */ x7b(vy0[] vy0VarArr, EditTextBoldCursor editTextBoldCursor) {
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

    public /* synthetic */ x7b(EditTextBoldCursor editTextBoldCursor, vy0[] vy0VarArr, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
        this.c = vy0VarArr;
    }
}
