// default package

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class vka extends ScrollSlidingTextTabStrip {
    public final /* synthetic */ yma q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vka(yma ymaVar, Context context, trb trbVar) {
        super(context, trbVar);
        this.q0 = ymaVar;
    }

    @Override // org.telegram.ui.Components.ScrollSlidingTextTabStrip
    public final int e(int i) {
        return this.q0.c1(i);
    }
}
