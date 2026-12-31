// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class y5f implements View.OnClickListener {
    public final /* synthetic */ l6f a;

    public y5f(l6f l6fVar) {
        this.a = l6fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        l6f l6fVar = this.a;
        if (l6fVar.Q) {
            sk.g0(l6fVar, -l6fVar.a, null, l6fVar.g(), null, false, l6fVar.N, new bg1(this, (byte) 7), l6fVar.getResourceProvider());
            return;
        }
        l6fVar.getMessagesController().k(l6fVar.a, l6fVar.getUserConfig().f(), null, l6fVar, false, new vq4(l6fVar, (byte) 3), new t5f(l6fVar));
        ws7.e().k(ws7.R4, new Object[0]);
        l6fVar.a1(false);
    }
}
