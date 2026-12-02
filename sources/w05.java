// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class w05 extends yi9 {
    public final /* synthetic */ ViewTreeObserver d0;
    public final /* synthetic */ o05 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w05(long j, String str, long j2, stb stbVar, ViewTreeObserver viewTreeObserver, o05 o05Var) {
        super(j, str, j2, stbVar);
        this.d0 = viewTreeObserver;
        this.e0 = o05Var;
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
