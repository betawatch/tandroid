// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class x9b extends gf6 {
    public final /* synthetic */ w9b V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x9b(w9b w9bVar, Context context, float f) {
        super(context, f);
        this.V = w9bVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        View view = (View) this.V.e;
        if (view != null) {
            view.invalidate();
        }
    }
}
