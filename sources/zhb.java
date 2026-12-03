// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
