// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class yjc extends s68 {
    public final wu5 c;

    public yjc(String str, fi9 fi9Var) {
        super(str, null, false, 1);
        this.c = wu5.q(fi9Var);
    }

    @Override // s68, java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        wu5 wu5Var = this.c;
        if (wu5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + wu5Var;
    }
}
