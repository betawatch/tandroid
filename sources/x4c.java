// default package

import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class x4c implements View.OnClickListener {
    public final /* synthetic */ r5c a;

    public x4c(r5c r5cVar) {
        this.a = r5cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        r5c r5cVar = this.a;
        if (r5cVar.N) {
            qj.g0(r5cVar, -r5cVar.a, null, r5cVar.f(), null, false, r5cVar.K, new ag1(this, (byte) 7), r5cVar.getResourceProvider());
            return;
        }
        r5cVar.getMessagesController().k(r5cVar.a, r5cVar.getUserConfig().f(), null, r5cVar, false, new ir4(r5cVar, (byte) 3), new s4c(r5cVar));
        es7.e().k(es7.L4, new Object[0]);
        r5cVar.S0(false);
    }
}
