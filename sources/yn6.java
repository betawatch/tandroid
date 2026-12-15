// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ho6 b;

    public /* synthetic */ yn6(ho6 ho6Var, byte b) {
        this.a = b;
        this.b = ho6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ho6 ho6Var = this.b;
        switch (b) {
            case 0:
                fo6 fo6Var = ho6Var.a;
                io6 io6Var = ho6Var.h0;
                fo6 fo6Var2 = ho6Var.b;
                if (fo6Var2 != null) {
                    if (io6Var.d0) {
                        fo6Var.clearFocus();
                        fo6Var2.clearFocus();
                    } else if (fo6Var.length() != 0) {
                        fo6Var2.requestFocus();
                        if (!ho6Var.U) {
                            fo6Var2.setSelection(fo6Var2.length());
                        }
                        io6Var.O1(fo6Var2);
                    } else {
                        fo6Var.requestFocus();
                        io6Var.O1(fo6Var);
                    }
                }
                if (io6Var.G == 0) {
                    ho6Var.s();
                    break;
                }
                break;
            case 1:
                ho6Var.postDelayed(new yn6(ho6Var, (byte) 2), 200L);
                break;
            case 2:
                ho6Var.h(null);
                break;
            case 3:
                ho6Var.t(true);
                break;
            default:
                ho6Var.h0.O1(ho6Var.b);
                break;
        }
    }
}
