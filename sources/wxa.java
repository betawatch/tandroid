// default package

import android.os.Bundle;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wxa extends ku1 {
    public final /* synthetic */ boolean je;
    public final /* synthetic */ fya ke;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wxa(fya fyaVar, Bundle bundle, boolean z) {
        super(bundle);
        this.ke = fyaVar;
        this.je = z;
    }

    @Override // ku1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.je) {
            return;
        }
        this.ke.show();
    }
}
