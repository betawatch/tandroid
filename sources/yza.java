// default package

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class yza extends ScrollSlidingTextTabStrip {
    public final /* synthetic */ a2b u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yza(a2b a2bVar, Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.u0 = a2bVar;
    }

    @Override // org.telegram.ui.Components.ScrollSlidingTextTabStrip
    public final int f(int i) {
        return this.u0.i1(i);
    }
}
