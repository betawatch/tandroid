// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class zhb extends pm5 {
    public final /* synthetic */ hib a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zhb(hib hibVar, Context context) {
        super(context);
        this.a = hibVar;
    }

    @Override // pm5, android.view.View
    public final void invalidate() {
        super.invalidate();
        z30 z30Var = this.a.G0;
        if (z30Var != null) {
            z30Var.m();
        }
    }
}
