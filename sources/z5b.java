// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class z5b extends p76 {
    public final /* synthetic */ b6b x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z5b(b6b b6bVar, Context context, float f) {
        super(context, f);
        this.x0 = b6bVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        this.x0.d.invalidate();
        super.invalidate();
    }
}
