// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class y7b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ EditTextBoldCursor b;
    public final /* synthetic */ dz0[] c;

    public /* synthetic */ y7b(dz0[] dz0VarArr, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 0;
        this.c = dz0VarArr;
        this.b = editTextBoldCursor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dz0[] dz0VarArr = this.c;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                dz0VarArr[0].s0(true);
                editTextBoldCursor.requestFocus();
                nm.h3(new k(editTextBoldCursor, (byte) 6));
                break;
            case 1:
                nm.x1(editTextBoldCursor);
                dz0VarArr[0].dismiss();
                break;
            default:
                nm.x1(editTextBoldCursor);
                dz0VarArr[0].dismiss();
                break;
        }
    }

    public /* synthetic */ y7b(EditTextBoldCursor editTextBoldCursor, dz0[] dz0VarArr, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
        this.c = dz0VarArr;
    }
}
