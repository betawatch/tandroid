// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class x05 extends yi9 {
    public final /* synthetic */ ViewTreeObserver d0;
    public final /* synthetic */ p05 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x05(long j, String str, long j2, stb stbVar, ViewTreeObserver viewTreeObserver, p05 p05Var) {
        super(j, str, j2, stbVar);
        this.d0 = viewTreeObserver;
        this.e0 = p05Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        this.d0.removeOnPreDrawListener(this.e0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        this.d0.addOnPreDrawListener(this.e0);
    }
}
