// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xh1 extends u0a {
    public final /* synthetic */ mi1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xh1(mi1 mi1Var, wh1 wh1Var) {
        super(wh1Var);
        this.e = mi1Var;
    }

    @Override // u0a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.U = null;
    }
}
