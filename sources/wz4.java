// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wz4 extends zd9 {
    public final /* synthetic */ ViewTreeObserver U;
    public final /* synthetic */ pz4 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wz4(long j, String str, long j2, ave aveVar, ViewTreeObserver viewTreeObserver, pz4 pz4Var) {
        super(j, str, j2, aveVar);
        this.U = viewTreeObserver;
        this.V = pz4Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        this.U.removeOnPreDrawListener(this.V);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        this.U.addOnPreDrawListener(this.V);
    }
}
