// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class x95 implements Runnable {
    public int a;
    public int b;
    public final /* synthetic */ mfa c;
    public final /* synthetic */ da5 d;

    public x95(da5 da5Var, mfa mfaVar) {
        this.d = da5Var;
        this.c = mfaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mfa mfaVar = this.c;
        int scrollX = mfaVar.getScrollX();
        int scrollY = mfaVar.getScrollY();
        da5 da5Var = this.d;
        da5Var.k = (scrollX - this.a) + da5Var.k;
        da5Var.l = (scrollY - this.b) + da5Var.l;
        this.a = scrollX;
        this.b = scrollY;
        da5Var.g++;
    }
}
