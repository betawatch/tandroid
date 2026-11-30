// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class w2c implements View.OnClickListener {
    public final /* synthetic */ r3c a;

    public w2c(r3c r3cVar) {
        this.a = r3cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        r3c r3cVar = this.a;
        if (r3cVar.N) {
            jj.g0(r3cVar, -r3cVar.a, null, r3cVar.e(), null, false, r3cVar.K, new bf1(this, (byte) 7), r3cVar.getResourceProvider());
            return;
        }
        r3cVar.getMessagesController().k(r3cVar.a, r3cVar.getUserConfig().f(), null, r3cVar, false, new sp4(r3cVar, (byte) 3), new r2c(r3cVar));
        lq7.e().k(lq7.L4, new Object[0]);
        r3cVar.R0(false);
    }
}
